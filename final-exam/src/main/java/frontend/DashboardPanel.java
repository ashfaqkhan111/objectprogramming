package frontend;

import backend.Book;
import backend.Borrowing;
import backend.Category;
import backend.Member;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.util.ArrayList;
import java.util.function.Consumer;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

public class DashboardPanel extends JPanel implements UITheme.Refreshable {

    private final Consumer<String> navigator;

    private JLabel lblCategoriesCount;
    private JLabel lblMembersCount;
    private JLabel lblBooksCount;
    private JLabel lblActiveLoansCount;
    private JTable tblRecentLoans;

    public DashboardPanel(Consumer<String> navigator) {
        this.navigator = navigator;
        initComponents();
        refreshData();
    }

    private void initComponents() {
        setLayout(new BorderLayout(0, 18));
        setBackground(UITheme.APP_BG);
        setBorder(BorderFactory.createEmptyBorder(20, 22, 20, 22));

        // Top stats cards
        JPanel statsGrid = new JPanel(new GridLayout(1, 4, 16, 0));
        statsGrid.setOpaque(false);

        lblCategoriesCount = new JLabel("0");
        lblMembersCount = new JLabel("0");
        lblBooksCount = new JLabel("0");
        lblActiveLoansCount = new JLabel("0");

        statsGrid.add(createStatCard("Total Categories", lblCategoriesCount, UITheme.PRIMARY, "CATEGORY"));
        statsGrid.add(createStatCard("Total Members", lblMembersCount, UITheme.ACCENT_PURPLE, "MEMBER"));
        statsGrid.add(createStatCard("Total Books", lblBooksCount, UITheme.SUCCESS, "BOOK"));
        statsGrid.add(createStatCard("Active Loans", lblActiveLoansCount, UITheme.WARNING, "LOAN"));

        add(statsGrid, BorderLayout.NORTH);

        // Center: Recent Loans card
        JPanel recentCard = UITheme.createCardPanel();
        recentCard.setLayout(new BorderLayout(0, 12));

        JPanel recentHeader = new JPanel(new BorderLayout());
        recentHeader.setOpaque(false);
        recentHeader.add(UITheme.createSectionTitle("Recent Borrowing Activity"), BorderLayout.WEST);

        JButton btnManageLoans = UITheme.createPrimaryButton("Manage Loans");
        btnManageLoans.addActionListener(e -> navigator.accept("LOAN"));
        recentHeader.add(btnManageLoans, BorderLayout.EAST);

        tblRecentLoans = new JTable();
        recentCard.add(recentHeader, BorderLayout.NORTH);
        recentCard.add(UITheme.wrapTable(tblRecentLoans), BorderLayout.CENTER);

        add(recentCard, BorderLayout.CENTER);

        // Bottom: Quick Actions bar
        JPanel quickCard = UITheme.createCardPanel();
        quickCard.setLayout(new BorderLayout(12, 0));
        quickCard.add(UITheme.createSectionTitle("Quick Navigation"), BorderLayout.WEST);

        JPanel btnGroup = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        btnGroup.setOpaque(false);

        JButton btnCat = UITheme.createSecondaryButton("Add Category");
        btnCat.addActionListener(e -> navigator.accept("CATEGORY"));
        JButton btnMem = UITheme.createSecondaryButton("Add Member");
        btnMem.addActionListener(e -> navigator.accept("MEMBER"));
        JButton btnBook = UITheme.createSecondaryButton("Add Book");
        btnBook.addActionListener(e -> navigator.accept("BOOK"));
        JButton btnLoan = UITheme.createSuccessButton("New Loan");
        btnLoan.addActionListener(e -> navigator.accept("LOAN"));

        btnGroup.add(btnCat);
        btnGroup.add(btnMem);
        btnGroup.add(btnBook);
        btnGroup.add(btnLoan);
        quickCard.add(btnGroup, BorderLayout.EAST);

        add(quickCard, BorderLayout.SOUTH);
    }

    private JPanel createStatCard(String title, JLabel valueLabel, Color accentColor, String targetRoute) {
        JPanel card = new JPanel(new BorderLayout(0, 8));
        card.setBackground(UITheme.CARD_BG);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(4, 1, 1, 1, accentColor),
                BorderFactory.createEmptyBorder(14, 16, 14, 16)
        ));

        JPanel textStack = new JPanel();
        textStack.setLayout(new BoxLayout(textStack, BoxLayout.Y_AXIS));
        textStack.setOpaque(false);

        JLabel titleLbl = new JLabel(title);
        titleLbl.setFont(UITheme.FONT_SMALL);
        titleLbl.setForeground(UITheme.TEXT_SECONDARY);

        valueLabel.setFont(UITheme.FONT_STAT_NUM);
        valueLabel.setForeground(UITheme.TEXT_PRIMARY);

        textStack.add(titleLbl);
        textStack.add(Box.createVerticalStrut(6));
        textStack.add(valueLabel);

        JButton openBtn = UITheme.createButton("Open", accentColor, accentColor.darker());
        openBtn.setBorder(BorderFactory.createEmptyBorder(5, 12, 5, 12));
        openBtn.addActionListener(e -> navigator.accept(targetRoute));

        JPanel footer = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
        footer.setOpaque(false);
        footer.add(openBtn);

        card.add(textStack, BorderLayout.CENTER);
        card.add(footer, BorderLayout.SOUTH);
        return card;
    }

    @Override
    public void refreshData() {
        lblCategoriesCount.setText(String.valueOf(Category.count()));
        lblMembersCount.setText(String.valueOf(Member.count()));
        lblBooksCount.setText(String.valueOf(Book.count()));
        lblActiveLoansCount.setText(String.valueOf(Borrowing.countActive()));

        String[] columns = {"ID", "Member", "Book", "Borrow Date", "Return Date", "Status"};
        DefaultTableModel model = UITheme.createNonEditableModel(columns);
        ArrayList<Borrowing> list = new Borrowing().getAll();

        int limit = Math.min(list.size(), 10);
        for (int i = 0; i < limit; i++) {
            Borrowing loan = list.get(i);
            model.addRow(new Object[] {
                loan.getIdBorrowing(),
                loan.getMember().getName(),
                loan.getBook().getTitle(),
                loan.getDateBorrow(),
                loan.isReturned() ? loan.getDateReturn() : "-",
                loan.getStatus()
            });
        }

        tblRecentLoans.setModel(model);
        applyStatusRenderer();
    }

    private void applyStatusRenderer() {
        if (tblRecentLoans.getColumnCount() > 5) {
            tblRecentLoans.getColumnModel().getColumn(5).setCellRenderer(new DefaultTableCellRenderer() {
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
}
