package frontend;

import backend.Book;
import backend.Category;
import backend.DBHelper;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import javax.swing.BorderFactory;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

public class BookPanel extends JPanel implements UITheme.Refreshable {

    private JTextField txtIdBook;
    private JComboBox<Category> cmbCategory;
    private JTextField txtTitle;
    private JTextField txtPublisher;
    private JTextField txtAuthor;
    private JTextField txtSearch;
    private JTable tblBooks;

    public BookPanel() {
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
        formCard.add(UITheme.createSectionTitle("Book Details"), BorderLayout.NORTH);

        JPanel fields = new JPanel(new GridBagLayout());
        fields.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 0, 6, 12);
        gbc.anchor = GridBagConstraints.WEST;

        txtIdBook = UITheme.createReadOnlyField(10);
        cmbCategory = new JComboBox<>();
        UITheme.styleComboBox(cmbCategory);
        txtTitle = UITheme.createTextField(28);
        txtPublisher = UITheme.createTextField(24);
        txtAuthor = UITheme.createTextField(24);

        gbc.gridx = 0; gbc.gridy = 0; gbc.fill = GridBagConstraints.NONE; gbc.weightx = 0;
        fields.add(UITheme.createLabel("Book ID"), gbc);
        gbc.gridx = 1;
        fields.add(txtIdBook, gbc);

        gbc.gridx = 2; gbc.insets = new Insets(6, 20, 6, 12);
        fields.add(UITheme.createLabel("Category *"), gbc);
        gbc.gridx = 3; gbc.insets = new Insets(6, 0, 6, 0); gbc.fill = GridBagConstraints.HORIZONTAL; gbc.weightx = 1.0;
        fields.add(cmbCategory, gbc);

        gbc.gridx = 0; gbc.gridy = 1; gbc.insets = new Insets(6, 0, 6, 12); gbc.fill = GridBagConstraints.NONE; gbc.weightx = 0;
        fields.add(UITheme.createLabel("Title *"), gbc);
        gbc.gridx = 1; gbc.gridwidth = 3; gbc.fill = GridBagConstraints.HORIZONTAL; gbc.weightx = 1.0;
        fields.add(txtTitle, gbc);

        gbc.gridwidth = 1;
        gbc.gridx = 0; gbc.gridy = 2; gbc.fill = GridBagConstraints.NONE; gbc.weightx = 0;
        fields.add(UITheme.createLabel("Author"), gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL; gbc.weightx = 0.5;
        fields.add(txtAuthor, gbc);

        gbc.gridx = 2; gbc.insets = new Insets(6, 20, 6, 12); gbc.fill = GridBagConstraints.NONE; gbc.weightx = 0;
        fields.add(UITheme.createLabel("Publisher"), gbc);
        gbc.gridx = 3; gbc.insets = new Insets(6, 0, 6, 0); gbc.fill = GridBagConstraints.HORIZONTAL; gbc.weightx = 0.5;
        fields.add(txtPublisher, gbc);

        formCard.add(fields, BorderLayout.CENTER);

        JPanel actions = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 4));
        actions.setOpaque(false);

        JButton btnSave = UITheme.createPrimaryButton("Save");
        JButton btnNew = UITheme.createSecondaryButton("Add New / Clear");
        JButton btnDelete = UITheme.createDangerButton("Delete");

        btnSave.addActionListener(e -> saveBook());
        btnNew.addActionListener(e -> emptyForm());
        btnDelete.addActionListener(e -> deleteBook());

        actions.add(btnSave);
        actions.add(btnNew);
        actions.add(btnDelete);
        formCard.add(actions, BorderLayout.SOUTH);

        add(formCard, BorderLayout.NORTH);

        // Table Card
        JPanel tableCard = UITheme.createCardPanel();
        tableCard.setLayout(new BorderLayout(0, 12));

        JPanel searchBar = new JPanel(new BorderLayout(10, 0));
        searchBar.setOpaque(false);
        searchBar.add(UITheme.createSectionTitle("Book Catalog"), BorderLayout.WEST);

        JPanel searchControls = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        searchControls.setOpaque(false);
        txtSearch = UITheme.createTextField(20);
        txtSearch.addActionListener(e -> searchBooks(txtSearch.getText()));
        JButton btnSearch = UITheme.createPrimaryButton("Search");
        btnSearch.addActionListener(e -> searchBooks(txtSearch.getText()));
        JButton btnReset = UITheme.createSecondaryButton("Reset");
        btnReset.addActionListener(e -> {
            txtSearch.setText("");
            showData();
        });

        searchControls.add(txtSearch);
        searchControls.add(btnSearch);
        searchControls.add(btnReset);
        searchBar.add(searchControls, BorderLayout.EAST);

        tblBooks = new JTable();
        tblBooks.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent evt) {
                populateFormFromSelection();
            }
        });

        tableCard.add(searchBar, BorderLayout.NORTH);
        tableCard.add(UITheme.wrapTable(tblBooks), BorderLayout.CENTER);

        add(tableCard, BorderLayout.CENTER);
    }

    public void emptyForm() {
        txtIdBook.setText("0");
        if (cmbCategory.getItemCount() > 0) {
            cmbCategory.setSelectedIndex(0);
        }
        txtTitle.setText("");
        txtAuthor.setText("");
        txtPublisher.setText("");
        tblBooks.clearSelection();
        txtTitle.requestFocusInWindow();
    }

    public void showCmbCategory() {
        Category selected = (Category) cmbCategory.getSelectedItem();
        ArrayList<Category> categories = new Category().getAll();
        cmbCategory.setModel(new DefaultComboBoxModel<>(categories.toArray(new Category[0])));
        if (selected != null && categories.contains(selected)) {
            cmbCategory.setSelectedItem(selected);
        }
    }

    public void showData() {
        populateTable(new Book().getAll());
    }

    public void searchBooks(String keyword) {
        populateTable(new Book().search(keyword.trim()));
    }

    private void populateTable(ArrayList<Book> list) {
        String[] columns = {"ID", "Category", "Title", "Author", "Publisher"};
        DefaultTableModel model = UITheme.createNonEditableModel(columns);

        for (Book book : list) {
            model.addRow(new Object[] {
                book.getIdBook(),
                book.getCategory().getName(),
                book.getTitle(),
                book.getAuthor(),
                book.getPublisher()
            });
        }

        tblBooks.setModel(model);
        tblBooks.getColumnModel().getColumn(0).setMaxWidth(80);
    }

    private void saveBook() {
        Category selectedCategory = (Category) cmbCategory.getSelectedItem();
        String title = txtTitle.getText().trim();
        String author = txtAuthor.getText().trim();
        String publisher = txtPublisher.getText().trim();

        if (selectedCategory == null) {
            JOptionPane.showMessageDialog(this, "Please create and select a category first.",
                    "Validation", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (title.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Book title is required.", "Validation", JOptionPane.WARNING_MESSAGE);
            txtTitle.requestFocusInWindow();
            return;
        }

        Book book = new Book();
        book.setIdBook(Integer.parseInt(txtIdBook.getText()));
        book.setCategory(selectedCategory);
        book.setTitle(title);
        book.setAuthor(author);
        book.setPublisher(publisher);

        if (book.save()) {
            txtIdBook.setText(Integer.toString(book.getIdBook()));
            showData();
            JOptionPane.showMessageDialog(this, "Book saved successfully.", "Success", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this, "Failed to save book:\n" + DBHelper.getLastError(),
                    "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void deleteBook() {
        int row = tblBooks.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Please select a book to delete.", "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to delete this book?",
                "Confirm Delete", JOptionPane.YES_NO_OPTION);
        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        int id = Integer.parseInt(tblBooks.getValueAt(row, 0).toString());
        Book book = new Book().getById(id);

        if (book.delete()) {
            emptyForm();
            showData();
            JOptionPane.showMessageDialog(this, "Book deleted successfully.", "Deleted", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this,
                    "Could not delete this book (it may be referenced by borrowing records).\n" + DBHelper.getLastError(),
                    "Delete Failed", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void populateFormFromSelection() {
        int row = tblBooks.getSelectedRow();
        if (row == -1) {
            return;
        }

        int id = Integer.parseInt(tblBooks.getValueAt(row, 0).toString());
        Book book = new Book().getById(id);

        txtIdBook.setText(String.valueOf(book.getIdBook()));
        cmbCategory.getModel().setSelectedItem(book.getCategory());
        txtTitle.setText(book.getTitle());
        txtPublisher.setText(book.getPublisher());
        txtAuthor.setText(book.getAuthor());
    }

    @Override
    public void refreshData() {
        txtSearch.setText("");
        showCmbCategory();
        showData();
    }
}
