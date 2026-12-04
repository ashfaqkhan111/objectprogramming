package frontend;

import backend.Book;
import backend.Borrowing;
import backend.Member;
import java.awt.EventQueue;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import javax.swing.GroupLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.LayoutStyle;
import javax.swing.WindowConstants;
import javax.swing.table.DefaultTableModel;

public class FrmLoan extends JFrame {

    private JLabel lblId;
    private JLabel lblIdMember;
    private JLabel lblIdBook;
    private JLabel lblDateBorrow;
    private JLabel lblDateReturn;
    private JLabel lblMemberName;
    private JLabel lblBookTitle;
    private JLabel lblBorrowFormat;
    private JLabel lblReturnFormat;
    private JTextField txtIdBorrowing;
    private JTextField txtIdMember;
    private JTextField txtIdBook;
    private JTextField txtDateBorrow;
    private JTextField txtDateReturn;
    private JButton btnSearchMember;
    private JButton btnSearchBook;
    private JButton btnSave;
    private JButton btnNewAddUp;
    private JButton btnDelete;
    private JScrollPane jScrollPane1;
    private JTable tblBorrowing;

    public FrmLoan() {
        initComponents();
        showData();
        emptyForm();
    }

    public void emptyForm() {
        txtIdBorrowing.setText("0");
        txtIdMember.setText("");
        lblMemberName.setText("Member Name");
        txtIdBook.setText("");
        lblBookTitle.setText("Book Title");
        txtDateBorrow.setText("");
        txtDateReturn.setText("");
    }

    public void showData() {
        String[] columns = {"ID", "Member", "Book", "Borrow Date", "Return Date"};
        ArrayList<Borrowing> list = new Borrowing().getAll();
        Object[] rowData = new Object[5];

        tblBorrowing.setModel(new DefaultTableModel(new Object[][] {}, columns));

        for (Borrowing loan : list) {
            rowData[0] = loan.getIdBorrowing();
            rowData[1] = loan.getMember().getName();
            rowData[2] = loan.getBook().getTitle();
            rowData[3] = loan.getDateBorrow();
            rowData[4] = loan.getDateReturn() != null ? loan.getDateReturn() : "";

            ((DefaultTableModel) tblBorrowing.getModel()).addRow(rowData);
        }
    }

    private void initComponents() {
        lblId = new JLabel("ID");
        lblIdMember = new JLabel("Member ID");
        lblIdBook = new JLabel("Book ID");
        lblDateBorrow = new JLabel("Borrow Date");
        lblDateReturn = new JLabel("Return Date");

        txtIdBorrowing = new JTextField();
        txtIdBorrowing.setEnabled(false);
        txtIdMember = new JTextField();
        txtIdBook = new JTextField();
        txtDateBorrow = new JTextField();
        txtDateReturn = new JTextField();

        btnSearchMember = new JButton("Search");
        btnSearchBook = new JButton("Search");

        lblMemberName = new JLabel("Member Name");
        lblBookTitle = new JLabel("Book Title");
        lblBorrowFormat = new JLabel("Format: YYYY/MM/DD");
        lblReturnFormat = new JLabel("Format: YYYY/MM/DD");

        btnSave = new JButton("Save");
        btnNewAddUp = new JButton("Add New");
        btnDelete = new JButton("Delete");

        tblBorrowing = new JTable();
        jScrollPane1 = new JScrollPane(tblBorrowing);

        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setTitle("Loan Form");

        btnSearchMember.addActionListener(evt -> btnSearchMemberActionPerformed());
        btnSearchBook.addActionListener(evt -> btnSearchBookActionPerformed());
        btnSave.addActionListener(evt -> btnSaveActionPerformed());
        btnNewAddUp.addActionListener(evt -> btnNewAddUpActionPerformed());
        btnDelete.addActionListener(evt -> btnDeleteActionPerformed());

        tblBorrowing.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent evt) {
                tblBorrowingMouseClicked();
            }
        });

        GroupLayout layout = new GroupLayout(getContentPane());
        getContentPane().setLayout(layout);

        layout.setHorizontalGroup(
            layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(18, 18, 18)
                    .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                        .addComponent(jScrollPane1, GroupLayout.DEFAULT_SIZE, 520, Short.MAX_VALUE)
                        .addGroup(layout.createSequentialGroup()
                            .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                                .addComponent(lblId)
                                .addComponent(lblIdMember)
                                .addComponent(lblIdBook)
                                .addComponent(lblDateBorrow)
                                .addComponent(lblDateReturn))
                            .addGap(24, 24, 24)
                            .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                                .addComponent(txtIdBorrowing, GroupLayout.PREFERRED_SIZE, 90, GroupLayout.PREFERRED_SIZE)
                                .addGroup(layout.createSequentialGroup()
                                    .addComponent(txtIdMember, GroupLayout.PREFERRED_SIZE, 90, GroupLayout.PREFERRED_SIZE)
                                    .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                                    .addComponent(btnSearchMember)
                                    .addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED)
                                    .addComponent(lblMemberName))
                                .addGroup(layout.createSequentialGroup()
                                    .addComponent(txtIdBook, GroupLayout.PREFERRED_SIZE, 90, GroupLayout.PREFERRED_SIZE)
                                    .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                                    .addComponent(btnSearchBook)
                                    .addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED)
                                    .addComponent(lblBookTitle))
                                .addGroup(layout.createSequentialGroup()
                                    .addComponent(txtDateBorrow, GroupLayout.PREFERRED_SIZE, 175, GroupLayout.PREFERRED_SIZE)
                                    .addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED)
                                    .addComponent(lblBorrowFormat))
                                .addGroup(layout.createSequentialGroup()
                                    .addComponent(txtDateReturn, GroupLayout.PREFERRED_SIZE, 175, GroupLayout.PREFERRED_SIZE)
                                    .addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED)
                                    .addComponent(lblReturnFormat))))
                        .addComponent(btnSave)
                        .addGroup(layout.createSequentialGroup()
                            .addComponent(btnNewAddUp)
                            .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(btnDelete)))
                    .addGap(18, 18, 18))
        );

        layout.setVerticalGroup(
            layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(18, 18, 18)
                    .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                        .addComponent(lblId)
                        .addComponent(txtIdBorrowing, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
                    .addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED)
                    .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                        .addComponent(lblIdMember)
                        .addComponent(txtIdMember, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnSearchMember)
                        .addComponent(lblMemberName))
                    .addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED)
                    .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                        .addComponent(lblIdBook)
                        .addComponent(txtIdBook, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnSearchBook)
                        .addComponent(lblBookTitle))
                    .addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED)
                    .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                        .addComponent(lblDateBorrow)
                        .addComponent(txtDateBorrow, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                        .addComponent(lblBorrowFormat))
                    .addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED)
                    .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                        .addComponent(lblDateReturn)
                        .addComponent(txtDateReturn, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                        .addComponent(lblReturnFormat))
                    .addGap(18, 18, 18)
                    .addComponent(btnSave)
                    .addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED)
                    .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                        .addComponent(btnNewAddUp)
                        .addComponent(btnDelete))
                    .addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED)
                    .addComponent(jScrollPane1, GroupLayout.DEFAULT_SIZE, 200, Short.MAX_VALUE)
                    .addGap(18, 18, 18))
        );

        pack();
        setLocationRelativeTo(null);
    }

    private void btnSearchMemberActionPerformed() {
        try {
            int memberId = Integer.parseInt(txtIdMember.getText().trim());
            Member member = new Member().getById(memberId);
            if (member.getIdMember() != 0) {
                lblMemberName.setText(member.getName());
            } else {
                lblMemberName.setText("Member not found");
            }
        } catch (NumberFormatException e) {
            lblMemberName.setText("Invalid Member ID");
        }
    }

    private void btnSearchBookActionPerformed() {
        try {
            int bookId = Integer.parseInt(txtIdBook.getText().trim());
            Book book = new Book().getById(bookId);
            if (book.getIdBook() != 0) {
                lblBookTitle.setText(book.getTitle());
            } else {
                lblBookTitle.setText("Book not found");
            }
        } catch (NumberFormatException e) {
            lblBookTitle.setText("Invalid Book ID");
        }
    }

    private void btnSaveActionPerformed() {
        try {
            int memberId = Integer.parseInt(txtIdMember.getText().trim());
            int bookId = Integer.parseInt(txtIdBook.getText().trim());

            Member member = new Member().getById(memberId);
            Book book = new Book().getById(bookId);

            if (member.getIdMember() == 0) {
                JOptionPane.showMessageDialog(this, "Member ID not found!");
                return;
            }
            if (book.getIdBook() == 0) {
                JOptionPane.showMessageDialog(this, "Book ID not found!");
                return;
            }

            Borrowing loan = new Borrowing();
            loan.setIdBorrowing(Integer.parseInt(txtIdBorrowing.getText()));
            loan.setMember(member);
            loan.setBook(book);
            loan.setDateBorrow(txtDateBorrow.getText().trim());
            loan.setDateReturn(txtDateReturn.getText().trim());
            loan.save();

            txtIdBorrowing.setText(Integer.toString(loan.getIdBorrowing()));
            lblMemberName.setText(member.getName());
            lblBookTitle.setText(book.getTitle());
            showData();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter valid numeric Member ID and Book ID.");
        }
    }

    private void btnDeleteActionPerformed() {
        DefaultTableModel model = (DefaultTableModel) tblBorrowing.getModel();
        int row = tblBorrowing.getSelectedRow();
        if (row == -1) {
            return;
        }

        Borrowing loan = new Borrowing().getById(Integer.parseInt(model.getValueAt(row, 0).toString()));
        loan.delete();
        emptyForm();
        showData();
    }

    private void btnNewAddUpActionPerformed() {
        emptyForm();
    }

    private void tblBorrowingMouseClicked() {
        DefaultTableModel model = (DefaultTableModel) tblBorrowing.getModel();
        int row = tblBorrowing.getSelectedRow();
        if (row == -1) {
            return;
        }

        Borrowing loan = new Borrowing().getById(Integer.parseInt(model.getValueAt(row, 0).toString()));

        txtIdBorrowing.setText(String.valueOf(loan.getIdBorrowing()));
        txtIdMember.setText(String.valueOf(loan.getMember().getIdMember()));
        lblMemberName.setText(loan.getMember().getName());
        txtIdBook.setText(String.valueOf(loan.getBook().getIdBook()));
        lblBookTitle.setText(loan.getBook().getTitle());
        txtDateBorrow.setText(loan.getDateBorrow() != null ? loan.getDateBorrow() : "");
        txtDateReturn.setText(loan.getDateReturn() != null ? loan.getDateReturn() : "");
    }

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> new FrmLoan().setVisible(true));
    }
}
