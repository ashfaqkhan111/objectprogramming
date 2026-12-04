package frontend;

import backend.Book;
import backend.Category;
import java.awt.EventQueue;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import javax.swing.DefaultComboBoxModel;
import javax.swing.GroupLayout;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.LayoutStyle;
import javax.swing.WindowConstants;
import javax.swing.table.DefaultTableModel;

public class FrmBook extends JFrame {

    private JLabel lblIdBook;
    private JLabel lblCategory;
    private JLabel lblTitle;
    private JLabel lblPublisher;
    private JLabel lblAuthor;
    private JTextField txtIdBook;
    private JComboBox<Category> cmbCategory;
    private JTextField txtTitle;
    private JTextField txtPublisher;
    private JTextField txtAuthor;
    private JButton btnSave;
    private JButton btnNewAddUp;
    private JButton btnDelete;
    private JTextField txtSearch;
    private JButton btnSearch;
    private JScrollPane jScrollPane1;
    private JTable tblBooks;

    public FrmBook() {
        initComponents();
        showData();
        showCmbCategory();
        emptyForm();
    }

    public void emptyForm() {
        txtIdBook.setText("0");
        if (cmbCategory.getItemCount() > 0) {
            cmbCategory.setSelectedIndex(0);
        }
        txtTitle.setText("");
        txtAuthor.setText("");
        txtPublisher.setText("");
    }

    public void showData() {
        String[] columns = {"ID", "Category", "Title", "Author", "Publisher"};
        ArrayList<Book> list = new Book().getAll();
        Object[] rowData = new Object[5];

        tblBooks.setModel(new DefaultTableModel(new Object[][] {}, columns));

        for (int i = 0; i < list.size(); i++) {
            rowData[0] = list.get(i).getIdBook();
            rowData[1] = list.get(i).getCategory().getName();
            rowData[2] = list.get(i).getTitle();
            rowData[3] = list.get(i).getAuthor();
            rowData[4] = list.get(i).getPublisher();

            ((DefaultTableModel) tblBooks.getModel()).addRow(rowData);
        }
    }

    public void search(String keyword) {
        String[] columns = {"ID", "Category", "Title", "Author", "Publisher"};
        ArrayList<Book> list = new Book().search(keyword);
        Object[] rowData = new Object[5];

        tblBooks.setModel(new DefaultTableModel(new Object[][] {}, columns));

        for (Book book : list) {
            rowData[0] = book.getIdBook();
            rowData[1] = book.getCategory().getName();
            rowData[2] = book.getTitle();
            rowData[3] = book.getAuthor();
            rowData[4] = book.getPublisher();

            ((DefaultTableModel) tblBooks.getModel()).addRow(rowData);
        }
    }

    public void showCmbCategory() {
        cmbCategory.setModel(new DefaultComboBoxModel<>(new Category().getAll().toArray(new Category[0])));
    }

    private void initComponents() {
        lblIdBook = new JLabel("Book ID");
        lblCategory = new JLabel("Category");
        lblTitle = new JLabel("Title");
        lblPublisher = new JLabel("Publisher");
        lblAuthor = new JLabel("Author");

        txtIdBook = new JTextField();
        txtIdBook.setEnabled(false);
        cmbCategory = new JComboBox<>();
        txtTitle = new JTextField();
        txtPublisher = new JTextField();
        txtAuthor = new JTextField();

        btnSave = new JButton("Save");
        btnNewAddUp = new JButton("Add New");
        btnDelete = new JButton("Delete");
        txtSearch = new JTextField();
        btnSearch = new JButton("Search");

        tblBooks = new JTable();
        jScrollPane1 = new JScrollPane(tblBooks);

        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setTitle("Book Form");

        btnSave.addActionListener(evt -> btnSaveActionPerformed());
        btnDelete.addActionListener(evt -> btnDeleteActionPerformed());
        btnNewAddUp.addActionListener(evt -> btnNewAddUpActionPerformed());
        btnSearch.addActionListener(evt -> btnSearchActionPerformed());

        tblBooks.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent evt) {
                tblBooksMouseClicked();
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
                                .addComponent(lblIdBook)
                                .addComponent(lblCategory)
                                .addComponent(lblTitle)
                                .addComponent(lblPublisher)
                                .addComponent(lblAuthor))
                            .addGap(24, 24, 24)
                            .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                                .addComponent(txtIdBook, GroupLayout.PREFERRED_SIZE, 100, GroupLayout.PREFERRED_SIZE)
                                .addComponent(cmbCategory, GroupLayout.PREFERRED_SIZE, 180, GroupLayout.PREFERRED_SIZE)
                                .addComponent(txtTitle)
                                .addComponent(txtPublisher, GroupLayout.PREFERRED_SIZE, 200, GroupLayout.PREFERRED_SIZE)
                                .addComponent(txtAuthor, GroupLayout.PREFERRED_SIZE, 200, GroupLayout.PREFERRED_SIZE)))
                        .addComponent(btnSave)
                        .addGroup(layout.createSequentialGroup()
                            .addComponent(btnNewAddUp)
                            .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(btnDelete)
                            .addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED)
                            .addComponent(txtSearch)
                            .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(btnSearch)))
                    .addGap(18, 18, 18))
        );

        layout.setVerticalGroup(
            layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(18, 18, 18)
                    .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                        .addComponent(lblIdBook)
                        .addComponent(txtIdBook, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
                    .addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED)
                    .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                        .addComponent(lblCategory)
                        .addComponent(cmbCategory, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
                    .addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED)
                    .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                        .addComponent(lblTitle)
                        .addComponent(txtTitle, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
                    .addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED)
                    .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                        .addComponent(lblPublisher)
                        .addComponent(txtPublisher, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
                    .addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED)
                    .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                        .addComponent(lblAuthor)
                        .addComponent(txtAuthor, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
                    .addGap(18, 18, 18)
                    .addComponent(btnSave)
                    .addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED)
                    .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                        .addComponent(btnNewAddUp)
                        .addComponent(btnDelete)
                        .addComponent(txtSearch, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnSearch))
                    .addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED)
                    .addComponent(jScrollPane1, GroupLayout.DEFAULT_SIZE, 200, Short.MAX_VALUE)
                    .addGap(18, 18, 18))
        );

        pack();
        setLocationRelativeTo(null);
    }

    private void btnSaveActionPerformed() {
        Book book = new Book();
        book.setIdBook(Integer.parseInt(txtIdBook.getText()));
        book.setCategory((Category) cmbCategory.getSelectedItem());
        book.setTitle(txtTitle.getText());
        book.setAuthor(txtAuthor.getText());
        book.setPublisher(txtPublisher.getText());
        book.save();

        txtIdBook.setText(Integer.toString(book.getIdBook()));
        showData();
    }

    private void btnDeleteActionPerformed() {
        DefaultTableModel model = (DefaultTableModel) tblBooks.getModel();
        int row = tblBooks.getSelectedRow();
        if (row == -1) {
            return;
        }

        Book book = new Book().getById(Integer.parseInt(model.getValueAt(row, 0).toString()));
        book.delete();
        emptyForm();
        showData();
    }

    private void btnNewAddUpActionPerformed() {
        emptyForm();
    }

    private void btnSearchActionPerformed() {
        search(txtSearch.getText());
    }

    private void tblBooksMouseClicked() {
        DefaultTableModel model = (DefaultTableModel) tblBooks.getModel();
        int row = tblBooks.getSelectedRow();
        if (row == -1) {
            return;
        }

        Book book = new Book().getById(Integer.parseInt(model.getValueAt(row, 0).toString()));

        txtIdBook.setText(String.valueOf(book.getIdBook()));
        cmbCategory.getModel().setSelectedItem(book.getCategory());
        txtTitle.setText(book.getTitle());
        txtPublisher.setText(book.getPublisher());
        txtAuthor.setText(book.getAuthor());
    }

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> new FrmBook().setVisible(true));
    }
}
