package frontend;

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
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

public class CategoryPanel extends JPanel implements UITheme.Refreshable {

    private JTextField txtIdCategory;
    private JTextField txtName;
    private JTextField txtDescription;
    private JTextField txtSearch;
    private JTable tblCategory;

    public CategoryPanel() {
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
        formCard.add(UITheme.createSectionTitle("Category Details"), BorderLayout.NORTH);

        JPanel fields = new JPanel(new GridBagLayout());
        fields.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 0, 6, 12);
        gbc.anchor = GridBagConstraints.WEST;

        txtIdCategory = UITheme.createReadOnlyField(10);
        txtName = UITheme.createTextField(24);
        txtDescription = UITheme.createTextField(32);

        gbc.gridx = 0; gbc.gridy = 0; gbc.fill = GridBagConstraints.NONE; gbc.weightx = 0;
        fields.add(UITheme.createLabel("Category ID"), gbc);
        gbc.gridx = 1;
        fields.add(txtIdCategory, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        fields.add(UITheme.createLabel("Category Name *"), gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL; gbc.weightx = 1.0;
        fields.add(txtName, gbc);

        gbc.gridx = 0; gbc.gridy = 2; gbc.fill = GridBagConstraints.NONE; gbc.weightx = 0;
        fields.add(UITheme.createLabel("Description"), gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL; gbc.weightx = 1.0;
        fields.add(txtDescription, gbc);

        formCard.add(fields, BorderLayout.CENTER);

        JPanel actions = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 4));
        actions.setOpaque(false);

        JButton btnSave = UITheme.createPrimaryButton("Save");
        JButton btnNew = UITheme.createSecondaryButton("Add New / Clear");
        JButton btnDelete = UITheme.createDangerButton("Delete");

        btnSave.addActionListener(e -> saveCategory());
        btnNew.addActionListener(e -> emptyForm());
        btnDelete.addActionListener(e -> deleteCategory());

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
        searchBar.add(UITheme.createSectionTitle("Category List"), BorderLayout.WEST);

        JPanel searchControls = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        searchControls.setOpaque(false);
        txtSearch = UITheme.createTextField(20);
        txtSearch.addActionListener(e -> searchCategories(txtSearch.getText()));
        JButton btnSearch = UITheme.createPrimaryButton("Search");
        btnSearch.addActionListener(e -> searchCategories(txtSearch.getText()));
        JButton btnReset = UITheme.createSecondaryButton("Reset");
        btnReset.addActionListener(e -> {
            txtSearch.setText("");
            showData();
        });

        searchControls.add(txtSearch);
        searchControls.add(btnSearch);
        searchControls.add(btnReset);
        searchBar.add(searchControls, BorderLayout.EAST);

        tblCategory = new JTable();
        tblCategory.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent evt) {
                populateFormFromSelection();
            }
        });

        tableCard.add(searchBar, BorderLayout.NORTH);
        tableCard.add(UITheme.wrapTable(tblCategory), BorderLayout.CENTER);

        add(tableCard, BorderLayout.CENTER);
    }

    public void emptyForm() {
        txtIdCategory.setText("0");
        txtName.setText("");
        txtDescription.setText("");
        tblCategory.clearSelection();
        txtName.requestFocusInWindow();
    }

    public void showData() {
        populateTable(new Category().getAll());
    }

    public void searchCategories(String keyword) {
        populateTable(new Category().search(keyword.trim()));
    }

    private void populateTable(ArrayList<Category> list) {
        String[] columns = {"ID", "Category Name", "Description"};
        DefaultTableModel model = UITheme.createNonEditableModel(columns);

        for (Category cat : list) {
            model.addRow(new Object[] {
                cat.getIdCategory(),
                cat.getName(),
                cat.getDescription()
            });
        }

        tblCategory.setModel(model);
        tblCategory.getColumnModel().getColumn(0).setMaxWidth(80);
    }

    private void saveCategory() {
        String name = txtName.getText().trim();
        String description = txtDescription.getText().trim();

        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Category name is required.", "Validation", JOptionPane.WARNING_MESSAGE);
            txtName.requestFocusInWindow();
            return;
        }

        Category cat = new Category();
        cat.setIdCategory(Integer.parseInt(txtIdCategory.getText()));
        cat.setName(name);
        cat.setDescription(description);

        if (cat.save()) {
            txtIdCategory.setText(Integer.toString(cat.getIdCategory()));
            showData();
            JOptionPane.showMessageDialog(this, "Category saved successfully.", "Success", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this, "Failed to save category:\n" + DBHelper.getLastError(),
                    "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void deleteCategory() {
        int row = tblCategory.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Please select a category to delete.", "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to delete this category?",
                "Confirm Delete", JOptionPane.YES_NO_OPTION);
        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        int id = Integer.parseInt(tblCategory.getValueAt(row, 0).toString());
        Category cat = new Category().getById(id);

        if (cat.delete()) {
            emptyForm();
            showData();
            JOptionPane.showMessageDialog(this, "Category deleted successfully.", "Deleted", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this,
                    "Could not delete this category (it may still be used by existing books).\n" + DBHelper.getLastError(),
                    "Delete Failed", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void populateFormFromSelection() {
        int row = tblCategory.getSelectedRow();
        if (row == -1) {
            return;
        }

        txtIdCategory.setText(tblCategory.getValueAt(row, 0).toString());
        txtName.setText(tblCategory.getValueAt(row, 1).toString());
        Object desc = tblCategory.getValueAt(row, 2);
        txtDescription.setText(desc != null ? desc.toString() : "");
    }

    @Override
    public void refreshData() {
        txtSearch.setText("");
        showData();
    }
}
