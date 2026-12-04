package frontend;

import backend.Category;
import java.awt.EventQueue;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import javax.swing.GroupLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.LayoutStyle;
import javax.swing.WindowConstants;
import javax.swing.table.DefaultTableModel;

public class FrmCategory extends JFrame {

    private JLabel lblIdCategory;
    private JLabel lblName;
    private JLabel lblDescription;
    private JTextField txtIdCategory;
    private JTextField txtName;
    private JTextField txtDescription;
    private JButton btnSave;
    private JButton btnNewAddUp;
    private JButton btnDelete;
    private JTextField txtSearch;
    private JButton btnSearch;
    private JScrollPane jScrollPane1;
    private JTable tblCategory;

    public FrmCategory() {
        initComponents();
        showData();
        emptyForm();
    }

    public void emptyForm() {
        txtIdCategory.setText("0");
        txtName.setText("");
        txtDescription.setText("");
    }

    public void showData() {
        String[] columns = {"ID", "Name", "Description"};
        ArrayList<Category> list = new Category().getAll();
        Object[] rowData = new Object[3];

        tblCategory.setModel(new DefaultTableModel(new Object[][] {}, columns));

        for (Category cat : list) {
            rowData[0] = cat.getIdCategory();
            rowData[1] = cat.getName();
            rowData[2] = cat.getDescription();

            ((DefaultTableModel) tblCategory.getModel()).addRow(rowData);
        }
    }

    public void search(String keyword) {
        String[] columns = {"ID", "Name", "Description"};
        ArrayList<Category> list = new Category().search(keyword);
        Object[] rowData = new Object[3];

        tblCategory.setModel(new DefaultTableModel(new Object[][] {}, columns));

        for (Category cat : list) {
            rowData[0] = cat.getIdCategory();
            rowData[1] = cat.getName();
            rowData[2] = cat.getDescription();

            ((DefaultTableModel) tblCategory.getModel()).addRow(rowData);
        }
    }

    private void initComponents() {
        lblIdCategory = new JLabel("Category ID");
        lblName = new JLabel("Category Name");
        lblDescription = new JLabel("Description");

        txtIdCategory = new JTextField();
        txtIdCategory.setEnabled(false);
        txtName = new JTextField();
        txtDescription = new JTextField();

        btnSave = new JButton("Save");
        btnNewAddUp = new JButton("Add New");
        btnDelete = new JButton("Delete");
        txtSearch = new JTextField();
        btnSearch = new JButton("Search");

        tblCategory = new JTable();
        jScrollPane1 = new JScrollPane(tblCategory);

        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setTitle("Category Form");

        btnSave.addActionListener(evt -> btnSaveActionPerformed());
        btnDelete.addActionListener(evt -> btnDeleteActionPerformed());
        btnNewAddUp.addActionListener(evt -> btnNewAddUpActionPerformed());
        btnSearch.addActionListener(evt -> btnSearchActionPerformed());

        tblCategory.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent evt) {
                tblCategoryMouseClicked();
            }
        });

        GroupLayout layout = new GroupLayout(getContentPane());
        getContentPane().setLayout(layout);

        layout.setHorizontalGroup(
            layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(18, 18, 18)
                    .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                        .addComponent(jScrollPane1, GroupLayout.DEFAULT_SIZE, 460, Short.MAX_VALUE)
                        .addGroup(layout.createSequentialGroup()
                            .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                                .addComponent(lblIdCategory)
                                .addComponent(lblName)
                                .addComponent(lblDescription))
                            .addGap(24, 24, 24)
                            .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                                .addComponent(txtIdCategory, GroupLayout.PREFERRED_SIZE, 100, GroupLayout.PREFERRED_SIZE)
                                .addComponent(txtName, GroupLayout.PREFERRED_SIZE, 220, GroupLayout.PREFERRED_SIZE)
                                .addComponent(txtDescription, GroupLayout.PREFERRED_SIZE, 220, GroupLayout.PREFERRED_SIZE)))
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
                        .addComponent(lblIdCategory)
                        .addComponent(txtIdCategory, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
                    .addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED)
                    .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                        .addComponent(lblName)
                        .addComponent(txtName, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
                    .addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED)
                    .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                        .addComponent(lblDescription)
                        .addComponent(txtDescription, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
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
        Category cat = new Category();
        cat.setIdCategory(Integer.parseInt(txtIdCategory.getText()));
        cat.setName(txtName.getText());
        cat.setDescription(txtDescription.getText());
        cat.save();
        txtIdCategory.setText(Integer.toString(cat.getIdCategory()));
        showData();
    }

    private void btnDeleteActionPerformed() {
        DefaultTableModel model = (DefaultTableModel) tblCategory.getModel();
        int row = tblCategory.getSelectedRow();
        if (row == -1) {
            return;
        }

        Category cat = new Category().getById(Integer.parseInt(model.getValueAt(row, 0).toString()));
        cat.delete();
        emptyForm();
        showData();
    }

    private void btnNewAddUpActionPerformed() {
        emptyForm();
    }

    private void btnSearchActionPerformed() {
        search(txtSearch.getText());
    }

    private void tblCategoryMouseClicked() {
        DefaultTableModel model = (DefaultTableModel) tblCategory.getModel();
        int row = tblCategory.getSelectedRow();
        if (row == -1) {
            return;
        }

        txtIdCategory.setText(model.getValueAt(row, 0).toString());
        txtName.setText(model.getValueAt(row, 1).toString());
        txtDescription.setText(model.getValueAt(row, 2).toString());
    }

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> new FrmCategory().setVisible(true));
    }
}
