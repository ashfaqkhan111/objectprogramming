package frontend;

import backend.Member;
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

public class FrmMember extends JFrame {

    private JLabel lblIdMember;
    private JLabel lblName;
    private JLabel lblAddress;
    private JLabel lblPhone;
    private JTextField txtIdMember;
    private JTextField txtName;
    private JTextField txtAddress;
    private JTextField txtPhone;
    private JButton btnSave;
    private JButton btnNewAddUp;
    private JButton btnDelete;
    private JTextField txtSearch;
    private JButton btnSearch;
    private JScrollPane jScrollPane1;
    private JTable tblMember;

    public FrmMember() {
        initComponents();
        showData();
        emptyForm();
    }

    public void emptyForm() {
        txtIdMember.setText("0");
        txtName.setText("");
        txtAddress.setText("");
        txtPhone.setText("");
    }

    public void showData() {
        String[] columns = {"ID", "Name", "Address", "Phone"};
        ArrayList<Member> list = new Member().getAll();
        Object[] rowData = new Object[4];

        tblMember.setModel(new DefaultTableModel(new Object[][] {}, columns));

        for (Member mem : list) {
            rowData[0] = mem.getIdMember();
            rowData[1] = mem.getName();
            rowData[2] = mem.getAddress();
            rowData[3] = mem.getPhone();

            ((DefaultTableModel) tblMember.getModel()).addRow(rowData);
        }
    }

    public void search(String keyword) {
        String[] columns = {"ID", "Name", "Address", "Phone"};
        ArrayList<Member> list = new Member().search(keyword);
        Object[] rowData = new Object[4];

        tblMember.setModel(new DefaultTableModel(new Object[][] {}, columns));

        for (Member mem : list) {
            rowData[0] = mem.getIdMember();
            rowData[1] = mem.getName();
            rowData[2] = mem.getAddress();
            rowData[3] = mem.getPhone();

            ((DefaultTableModel) tblMember.getModel()).addRow(rowData);
        }
    }

    private void initComponents() {
        lblIdMember = new JLabel("Member ID");
        lblName = new JLabel("Member Name");
        lblAddress = new JLabel("Address");
        lblPhone = new JLabel("Phone");

        txtIdMember = new JTextField();
        txtIdMember.setEnabled(false);
        txtName = new JTextField();
        txtAddress = new JTextField();
        txtPhone = new JTextField();

        btnSave = new JButton("Save");
        btnNewAddUp = new JButton("Add New");
        btnDelete = new JButton("Delete");
        txtSearch = new JTextField();
        btnSearch = new JButton("Search");

        tblMember = new JTable();
        jScrollPane1 = new JScrollPane(tblMember);

        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setTitle("Member Form");

        btnSave.addActionListener(evt -> btnSaveActionPerformed());
        btnDelete.addActionListener(evt -> btnDeleteActionPerformed());
        btnNewAddUp.addActionListener(evt -> btnNewAddUpActionPerformed());
        btnSearch.addActionListener(evt -> btnSearchActionPerformed());

        tblMember.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent evt) {
                tblMemberMouseClicked();
            }
        });

        GroupLayout layout = new GroupLayout(getContentPane());
        getContentPane().setLayout(layout);

        layout.setHorizontalGroup(
            layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(18, 18, 18)
                    .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                        .addComponent(jScrollPane1, GroupLayout.DEFAULT_SIZE, 480, Short.MAX_VALUE)
                        .addGroup(layout.createSequentialGroup()
                            .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                                .addComponent(lblIdMember)
                                .addComponent(lblName)
                                .addComponent(lblAddress)
                                .addComponent(lblPhone))
                            .addGap(24, 24, 24)
                            .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                                .addComponent(txtIdMember, GroupLayout.PREFERRED_SIZE, 100, GroupLayout.PREFERRED_SIZE)
                                .addComponent(txtName, GroupLayout.PREFERRED_SIZE, 220, GroupLayout.PREFERRED_SIZE)
                                .addComponent(txtAddress, GroupLayout.PREFERRED_SIZE, 220, GroupLayout.PREFERRED_SIZE)
                                .addComponent(txtPhone, GroupLayout.PREFERRED_SIZE, 220, GroupLayout.PREFERRED_SIZE)))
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
                        .addComponent(lblIdMember)
                        .addComponent(txtIdMember, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
                    .addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED)
                    .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                        .addComponent(lblName)
                        .addComponent(txtName, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
                    .addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED)
                    .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                        .addComponent(lblAddress)
                        .addComponent(txtAddress, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
                    .addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED)
                    .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                        .addComponent(lblPhone)
                        .addComponent(txtPhone, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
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
        Member mem = new Member();
        mem.setIdMember(Integer.parseInt(txtIdMember.getText()));
        mem.setName(txtName.getText());
        mem.setAddress(txtAddress.getText());
        mem.setPhone(txtPhone.getText());
        mem.save();
        txtIdMember.setText(Integer.toString(mem.getIdMember()));
        showData();
    }

    private void btnDeleteActionPerformed() {
        DefaultTableModel model = (DefaultTableModel) tblMember.getModel();
        int row = tblMember.getSelectedRow();
        if (row == -1) {
            return;
        }

        Member mem = new Member().getById(Integer.parseInt(model.getValueAt(row, 0).toString()));
        mem.delete();
        emptyForm();
        showData();
    }

    private void btnNewAddUpActionPerformed() {
        emptyForm();
    }

    private void btnSearchActionPerformed() {
        search(txtSearch.getText());
    }

    private void tblMemberMouseClicked() {
        DefaultTableModel model = (DefaultTableModel) tblMember.getModel();
        int row = tblMember.getSelectedRow();
        if (row == -1) {
            return;
        }

        txtIdMember.setText(model.getValueAt(row, 0).toString());
        txtName.setText(model.getValueAt(row, 1).toString());
        txtAddress.setText(model.getValueAt(row, 2).toString());
        txtPhone.setText(model.getValueAt(row, 3).toString());
    }

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> new FrmMember().setVisible(true));
    }
}
