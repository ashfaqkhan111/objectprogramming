package frontend;

import backend.Book;
import backend.Borrowing;
import backend.DBHelper;
import backend.Member;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.time.LocalDate;
import java.util.ArrayList;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

public class LoanPanel extends JPanel implements UITheme.Refreshable {

    private JTextField txtIdBorrowing;
    private JTextField txtIdMember;
    private JTextField txtIdBook;
    private JTextField txtDateBorrow;
    private JTextField txtDateReturn;
    private JTextField txtSearch;
    private JLabel lblMemberName;
    private JLabel lblBookTitle;
    private JTable tblBorrowing;

    public LoanPanel() {
        initComponents();
        refreshData();
        emptyForm();
    }

    private void initComponents() {
        setLayout(new BorderLayout(0, 16));
        setBackground(UITheme.APP_BG);
        setBorder(BorderFactory.createEmptyBorder(20, 22, 20, 22));

        // Form Card
        JPanel formCard = UITheme.createCardPanel();
        formCard.setLayout(new BorderLayout(0, 12));
        formCard.add(UITheme.createSectionTitle("Borrowing & Return Transaction"), BorderLayout.NORTH);

        JPanel fields = new JPanel(new GridBagLayout());
        fields.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 0, 6, 10);
        gbc.anchor = GridBagConstraints.WEST;

        txtIdBorrowing = UITheme.createReadOnlyField(10);
        txtIdMember = UITheme.createTextField(10);
        txtIdBook = UITheme.createTextField(10);
        txtDateBorrow = UITheme.createTextField(14);
        txtDateReturn = UITheme.createTextField(14);

        JButton btnFindMember = UITheme.createSecondaryButton("Find");
        JButton btnFindBook = UITheme.createSecondaryButton("Find");
        btnFindMember.addActionListener(e -> findMember());
        btnFindBook.addActionListener(e -> findBook());
        txtIdMember.addActionListener(e -> findMember());
        txtIdBook.addActionListener(e -> findBook());

        lblMemberName = UITheme.createHintLabel("Enter Member ID and click Find");
        lblBookTitle = UITheme.createHintLabel("Enter Book ID and click Find");

        // Row 0: Loan ID
        gbc.gridx = 0; gbc.gridy = 0;
        fields.add(UITheme.createLabel("Loan ID"), gbc);
        gbc.gridx = 1;
        fields.add(txtIdBorrowing, gbc);

        // Row 1: Member ID + Find + Name
        gbc.gridx = 0; gbc.gridy = 1;
        fields.add(UITheme.createLabel("Member ID *"), gbc);
        gbc.gridx = 1;
        fields.add(txtIdMember, gbc);
        gbc.gridx = 2;
        fields.add(btnFindMember, gbc);
        gbc.gridx = 3; gbc.weightx = 1.0; gbc.fill = GridBagConstraints.HORIZONTAL;
        fields.add(lblMemberName, gbc);

        // Row 2: Book ID + Find + Title
        gbc.gridx = 0; gbc.gridy = 2; gbc.weightx = 0; gbc.fill = GridBagConstraints.NONE;
        fields.add(UITheme.createLabel("Book ID *"), gbc);
        gbc.gridx = 1;
        fields.add(txtIdBook, gbc);
        gbc.gridx = 2;
        fields.add(btnFindBook, gbc);
        gbc.gridx = 3; gbc.weightx = 1.0; gbc.fill = GridBagConstraints.HORIZONTAL;
        fields.add(lblBookTitle, gbc);

        // Row 3: Borrow Date
        gbc.gridx = 0; gbc.gridy = 3; gbc.weightx = 0; gbc.fill = GridBagConstraints.NONE;
        fields.add(UITheme.createLabel("Borrow Date *"), gbc);
        gbc.gridx = 1; gbc.gridwidth = 2; gbc.fill = GridBagConstraints.HORIZONTAL;
        fields.add(txtDateBorrow, gbc);
        gbc.gridx = 3; gbc.gridwidth = 1;
        fields.add(UITheme.createHintLabel("Format: YYYY-MM-DD (defaults to today)"), gbc);

        // Row 4: Return Date
        gbc.gridx = 0; gbc.gridy = 4; gbc.fill = GridBagConstraints.NONE;
        fields.add(UITheme.createLabel("Return Date"), gbc);
        gbc.gridx = 1; gbc.gridwidth = 2; gbc.fill = GridBagConstraints.HORIZONTAL;
        fields.add(txtDateReturn, gbc);
        gbc.gridx = 3; gbc.gridwidth = 1;
        fields.add(UITheme.createHintLabel("Leave blank if still borrowed (YYYY-MM-DD)"), gbc);

        formCard.add(fields, BorderLayout.CENTER);

        JPanel actions = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 4));
        actions.setOpaque(false);

        JButton btnSave = UITheme.createPrimaryButton("Save Loan");
        JButton btnMarkReturned = UITheme.createSuccessButton("Mark Returned (Today)");
        JButton btnNew = UITheme.createSecondaryButton("Add New / Clear");
        JButton btnDelete = UITheme.createDangerButton("Delete");

        btnSave.addActionListener(e -> saveLoan());
        btnMarkReturned.addActionListener(e -> markSelectedReturned());
        btnNew.addActionListener(e -> emptyForm());
        btnDelete.addActionListener(e -> deleteLoan());

        actions.add(btnSave);
        actions.add(btnMarkReturned);
        actions.add(btnNew);
        actions.add(btnDelete);
        formCard.add(actions, BorderLayout.SOUTH);

        add(formCard, BorderLayout.NORTH);

        // Table Card
        JPanel tableCard = UITheme.createCardPanel();
        tableCard.setLayout(new BorderLayout(0, 12));

        JPanel searchBar = new JPanel(new BorderLayout(10, 0));
        searchBar.setOpaque(false);
        searchBar.add(UITheme.createSectionTitle("Borrowing Records"), BorderLayout.WEST);

        JPanel searchControls = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        searchControls.setOpaque(false);
        txtSearch = UITheme.createTextField(20);
        txtSearch.addActionListener(e -> searchLoans(txtSearch.getText()));
        JButton btnSearch = UITheme.createPrimaryButton("Search");
        btnSearch.addActionListener(e -> searchLoans(txtSearch.getText()));
        JButton btnReset = UITheme.createSecondaryButton("Reset");
        btnReset.addActionListener(e -> {
            txtSearch.setText("");
            showData();
        });

        searchControls.add(txtSearch);
        searchControls.add(btnSearch);
        searchControls.add(btnReset);
        searchBar.add(searchControls, BorderLayout.EAST);

        tblBorrowing = new JTable();
        tblBorrowing.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent evt) {
                populateFormFromSelection();
            }
        });

        tableCard.add(searchBar, BorderLayout.NORTH);
        tableCard.add(UITheme.wrapTable(tblBorrowing), BorderLayout.CENTER);

        add(tableCard, BorderLayout.CENTER);
    }

    public void emptyForm() {
        txtIdBorrowing.setText("0");
        txtIdMember.setText("");
        lblMemberName.setText("Enter Member ID and click Find");
        lblMemberName.setForeground(UITheme.TEXT_SECONDARY);
        txtIdBook.setText("");
        lblBookTitle.setText("Enter Book ID and click Find");
        lblBookTitle.setForeground(UITheme.TEXT_SECONDARY);
        txtDateBorrow.setText(LocalDate.now().toString());
        txtDateReturn.setText("");
        tblBorrowing.clearSelection();
        txtIdMember.requestFocusInWindow();
    }

    public void showData() {
        populateTable(new Borrowing().getAll());
    }

    public void searchLoans(String keyword) {
        populateTable(new Borrowing().search(keyword.trim()));
    }

    private void populateTable(ArrayList<Borrowing> list) {
        String[] columns = {"ID", "Member", "Book", "Borrow Date", "Return Date", "Status"};
        DefaultTableModel model = UITheme.createNonEditableModel(columns);

        for (Borrowing loan : list) {
            model.addRow(new Object[] {
                loan.getIdBorrowing(),
                loan.getMember().getName(),
                loan.getBook().getTitle(),
                loan.getDateBorrow(),
                loan.isReturned() ? loan.getDateReturn() : "-",
                loan.getStatus()
            });
        }

        tblBorrowing.setModel(model);
        tblBorrowing.getColumnModel().getColumn(0).setMaxWidth(70);
        applyStatusRenderer();
    }

    private void applyStatusRenderer() {
        if (tblBorrowing.getColumnCount() > 5) {
            tblBorrowing.getColumnModel().getColumn(5).setCellRenderer(new DefaultTableCellRenderer() {
                @Override
                public Component getTableCellRendererComponent(JTable tbl, Object value,
                        boolean isSelected, boolean hasFocus, int row, int col) {
                    Component c = super.getTableCellRendererComponent(tbl, value, isSelected, hasFocus, row, col);
                    setHorizontalAlignment(SwingConstants.CENTER);
                    setFont(UITheme.FONT_LABEL);
                    if (!isSelected) {
                        c.setBackground(row % 2 == 0 ? Color.WHITE : UITheme.TABLE_ALT_ROW);
                        String status = value != null ? value.toString() : "";
                        c.setForeground("Returned".equals(status) ? UITheme.SUCCESS : UITheme.WARNING);
                    }
                    return c;
                }
            });
        }
    }

    private void findMember() {
        try {
            int memberId = Integer.parseInt(txtIdMember.getText().trim());
            Member member = new Member().getById(memberId);
            if (member.getIdMember() != 0) {
                lblMemberName.setText(member.getName() + " (" + member.getPhone() + ")");
                lblMemberName.setForeground(UITheme.SUCCESS);
            } else {
                lblMemberName.setText("Member not found");
                lblMemberName.setForeground(UITheme.DANGER);
            }
        } catch (NumberFormatException e) {
            lblMemberName.setText("Invalid Member ID");
            lblMemberName.setForeground(UITheme.DANGER);
        }
    }

    private void findBook() {
        try {
            int bookId = Integer.parseInt(txtIdBook.getText().trim());
            Book book = new Book().getById(bookId);
            if (book.getIdBook() != 0) {
                lblBookTitle.setText(book.getTitle() + " - " + book.getAuthor());
                lblBookTitle.setForeground(UITheme.SUCCESS);
            } else {
                lblBookTitle.setText("Book not found");
                lblBookTitle.setForeground(UITheme.DANGER);
            }
        } catch (NumberFormatException e) {
            lblBookTitle.setText("Invalid Book ID");
            lblBookTitle.setForeground(UITheme.DANGER);
        }
    }

    private void saveLoan() {
        try {
            int memberId = Integer.parseInt(txtIdMember.getText().trim());
            int bookId = Integer.parseInt(txtIdBook.getText().trim());
            String borrowDate = txtDateBorrow.getText().trim();
            String returnDate = txtDateReturn.getText().trim();

            if (borrowDate.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Borrow Date is required (YYYY-MM-DD).",
                        "Validation", JOptionPane.WARNING_MESSAGE);
                return;
            }

            Member member = new Member().getById(memberId);
            if (member.getIdMember() == 0) {
                JOptionPane.showMessageDialog(this, "Member ID not found.", "Validation", JOptionPane.WARNING_MESSAGE);
                return;
            }

            Book book = new Book().getById(bookId);
            if (book.getIdBook() == 0) {
                JOptionPane.showMessageDialog(this, "Book ID not found.", "Validation", JOptionPane.WARNING_MESSAGE);
                return;
            }

            Borrowing loan = new Borrowing();
            loan.setIdBorrowing(Integer.parseInt(txtIdBorrowing.getText()));
            loan.setMember(member);
            loan.setBook(book);
            loan.setDateBorrow(borrowDate);
            loan.setDateReturn(returnDate);

            if (loan.save()) {
                txtIdBorrowing.setText(Integer.toString(loan.getIdBorrowing()));
                lblMemberName.setText(member.getName());
                lblMemberName.setForeground(UITheme.SUCCESS);
                lblBookTitle.setText(book.getTitle());
                lblBookTitle.setForeground(UITheme.SUCCESS);
                showData();
                JOptionPane.showMessageDialog(this, "Borrowing record saved.", "Success", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, "Failed to save borrowing record:\n" + DBHelper.getLastError(),
                        "Database Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter valid numeric Member ID and Book ID.",
                    "Validation", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void markSelectedReturned() {
        int row = tblBorrowing.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Please select a borrowing record to mark as returned.",
                    "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int id = Integer.parseInt(tblBorrowing.getValueAt(row, 0).toString());
        Borrowing loan = new Borrowing().getById(id);
        if (loan.isReturned()) {
            JOptionPane.showMessageDialog(this, "This book has already been marked as returned on " + loan.getDateReturn() + ".",
                    "Already Returned", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        String today = LocalDate.now().toString();
        if (loan.markReturned(today)) {
            txtDateReturn.setText(today);
            showData();
            JOptionPane.showMessageDialog(this, "Book marked as returned (" + today + ").",
                    "Returned", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this, "Failed to update return date:\n" + DBHelper.getLastError(),
                    "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void deleteLoan() {
        int row = tblBorrowing.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Please select a borrowing record to delete.",
                    "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to delete this borrowing record?",
                "Confirm Delete", JOptionPane.YES_NO_OPTION);
        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        int id = Integer.parseInt(tblBorrowing.getValueAt(row, 0).toString());
        Borrowing loan = new Borrowing().getById(id);

        if (loan.delete()) {
            emptyForm();
            showData();
            JOptionPane.showMessageDialog(this, "Borrowing record deleted.", "Deleted", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this, "Failed to delete borrowing record:\n" + DBHelper.getLastError(),
                    "Delete Failed", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void populateFormFromSelection() {
        int row = tblBorrowing.getSelectedRow();
        if (row == -1) {
            return;
        }

        int id = Integer.parseInt(tblBorrowing.getValueAt(row, 0).toString());
        Borrowing loan = new Borrowing().getById(id);

        txtIdBorrowing.setText(String.valueOf(loan.getIdBorrowing()));
        txtIdMember.setText(String.valueOf(loan.getMember().getIdMember()));
        lblMemberName.setText(loan.getMember().getName());
        lblMemberName.setForeground(UITheme.SUCCESS);
        txtIdBook.setText(String.valueOf(loan.getBook().getIdBook()));
        lblBookTitle.setText(loan.getBook().getTitle());
        lblBookTitle.setForeground(UITheme.SUCCESS);
        txtDateBorrow.setText(loan.getDateBorrow() != null ? loan.getDateBorrow() : "");
        txtDateReturn.setText(loan.getDateReturn() != null ? loan.getDateReturn() : "");
    }

    @Override
    public void refreshData() {
        txtSearch.setText("");
        showData();
    }
}
