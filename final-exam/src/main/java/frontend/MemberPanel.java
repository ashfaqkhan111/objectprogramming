package frontend;

import backend.DBHelper;
import backend.Member;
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

public class MemberPanel extends JPanel implements UITheme.Refreshable {

    private JTextField txtIdMember;
    private JTextField txtName;
    private JTextField txtAddress;
    private JTextField txtPhone;
    private JTextField txtSearch;
    private JTable tblMember;

    public MemberPanel() {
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
        formCard.add(UITheme.createSectionTitle("Member Details"), BorderLayout.NORTH);

        JPanel fields = new JPanel(new GridBagLayout());
        fields.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 0, 6, 12);
        gbc.anchor = GridBagConstraints.WEST;

        txtIdMember = UITheme.createReadOnlyField(10);
        txtName = UITheme.createTextField(24);
        txtAddress = UITheme.createTextField(32);
        txtPhone = UITheme.createTextField(18);

        gbc.gridx = 0; gbc.gridy = 0; gbc.fill = GridBagConstraints.NONE; gbc.weightx = 0;
        fields.add(UITheme.createLabel("Member ID"), gbc);
        gbc.gridx = 1;
        fields.add(txtIdMember, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        fields.add(UITheme.createLabel("Full Name *"), gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL; gbc.weightx = 1.0;
        fields.add(txtName, gbc);

        gbc.gridx = 0; gbc.gridy = 2; gbc.fill = GridBagConstraints.NONE; gbc.weightx = 0;
        fields.add(UITheme.createLabel("Address"), gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL; gbc.weightx = 1.0;
        fields.add(txtAddress, gbc);

        gbc.gridx = 0; gbc.gridy = 3; gbc.fill = GridBagConstraints.NONE; gbc.weightx = 0;
        fields.add(UITheme.createLabel("Phone"), gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL; gbc.weightx = 1.0;
        fields.add(txtPhone, gbc);

        formCard.add(fields, BorderLayout.CENTER);

        JPanel actions = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 4));
        actions.setOpaque(false);

        JButton btnSave = UITheme.createPrimaryButton("Save");
        JButton btnNew = UITheme.createSecondaryButton("Add New / Clear");
        JButton btnDelete = UITheme.createDangerButton("Delete");

        btnSave.addActionListener(e -> saveMember());
        btnNew.addActionListener(e -> emptyForm());
        btnDelete.addActionListener(e -> deleteMember());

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
        searchBar.add(UITheme.createSectionTitle("Member Directory"), BorderLayout.WEST);

        JPanel searchControls = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        searchControls.setOpaque(false);
        txtSearch = UITheme.createTextField(20);
        txtSearch.addActionListener(e -> searchMembers(txtSearch.getText()));
        JButton btnSearch = UITheme.createPrimaryButton("Search");
        btnSearch.addActionListener(e -> searchMembers(txtSearch.getText()));
        JButton btnReset = UITheme.createSecondaryButton("Reset");
        btnReset.addActionListener(e -> {
            txtSearch.setText("");
            showData();
        });

        searchControls.add(txtSearch);
        searchControls.add(btnSearch);
        searchControls.add(btnReset);
        searchBar.add(searchControls, BorderLayout.EAST);

        tblMember = new JTable();
        tblMember.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent evt) {
                populateFormFromSelection();
            }
        });

        tableCard.add(searchBar, BorderLayout.NORTH);
        tableCard.add(UITheme.wrapTable(tblMember), BorderLayout.CENTER);

        add(tableCard, BorderLayout.CENTER);
    }

    public void emptyForm() {
        txtIdMember.setText("0");
        txtName.setText("");
        txtAddress.setText("");
        txtPhone.setText("");
        tblMember.clearSelection();
        txtName.requestFocusInWindow();
    }

    public void showData() {
        populateTable(new Member().getAll());
    }

    public void searchMembers(String keyword) {
        populateTable(new Member().search(keyword.trim()));
    }

    private void populateTable(ArrayList<Member> list) {
        String[] columns = {"ID", "Name", "Address", "Phone"};
        DefaultTableModel model = UITheme.createNonEditableModel(columns);

        for (Member mem : list) {
            model.addRow(new Object[] {
                mem.getIdMember(),
                mem.getName(),
                mem.getAddress(),
                mem.getPhone()
            });
        }

        tblMember.setModel(model);
        tblMember.getColumnModel().getColumn(0).setMaxWidth(80);
    }

    private void saveMember() {
        String name = txtName.getText().trim();
        String address = txtAddress.getText().trim();
        String phone = txtPhone.getText().trim();

        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Member name is required.", "Validation", JOptionPane.WARNING_MESSAGE);
            txtName.requestFocusInWindow();
            return;
        }

        Member mem = new Member();
        mem.setIdMember(Integer.parseInt(txtIdMember.getText()));
        mem.setName(name);
        mem.setAddress(address);
        mem.setPhone(phone);

        if (mem.save()) {
            txtIdMember.setText(Integer.toString(mem.getIdMember()));
            showData();
            JOptionPane.showMessageDialog(this, "Member saved successfully.", "Success", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this, "Failed to save member:\n" + DBHelper.getLastError(),
                    "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void deleteMember() {
        int row = tblMember.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Please select a member to delete.", "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to delete this member?",
                "Confirm Delete", JOptionPane.YES_NO_OPTION);
        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        int id = Integer.parseInt(tblMember.getValueAt(row, 0).toString());
        Member mem = new Member().getById(id);

        if (mem.delete()) {
            emptyForm();
            showData();
            JOptionPane.showMessageDialog(this, "Member deleted successfully.", "Deleted", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this,
                    "Could not delete this member (they may have existing borrowing records).\n" + DBHelper.getLastError(),
                    "Delete Failed", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void populateFormFromSelection() {
        int row = tblMember.getSelectedRow();
        if (row == -1) {
            return;
        }

        txtIdMember.setText(tblMember.getValueAt(row, 0).toString());
        txtName.setText(tblMember.getValueAt(row, 1).toString());
        Object addr = tblMember.getValueAt(row, 2);
        Object phone = tblMember.getValueAt(row, 3);
        txtAddress.setText(addr != null ? addr.toString() : "");
        txtPhone.setText(phone != null ? phone.toString() : "");
    }

    @Override
    public void refreshData() {
        txtSearch.setText("");
        showData();
    }
}
