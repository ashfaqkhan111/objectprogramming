package frontend;

import backend.DBHelper;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.UIManager;
import javax.swing.WindowConstants;

public class FrmMain extends JFrame {

    private CardLayout cardLayout;
    private JPanel contentPanel;
    private JLabel lblPageTitle;
    private JLabel lblPageSubtitle;

    private final Map<String, UITheme.Refreshable> panels = new LinkedHashMap<>();
    private final Map<String, JButton> navButtons = new LinkedHashMap<>();
    private final Map<String, String[]> pageMeta = new LinkedHashMap<>();
    private String currentRoute = "DASHBOARD";

    public FrmMain() {
        DBHelper.openConnection();
        initComponents();
        navigateTo("DASHBOARD");
    }

    private void initComponents() {
        setTitle("Library Management System - Final Exam");
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(1020, 680));
        setPreferredSize(new Dimension(1120, 740));

        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(UITheme.APP_BG);

        // Left Sidebar
        JPanel sidebar = createSidebar();
        root.add(sidebar, BorderLayout.WEST);

        // Right Main Area (Header + CardLayout Content)
        JPanel rightContainer = new JPanel(new BorderLayout());
        rightContainer.setBackground(UITheme.APP_BG);

        JPanel header = createHeaderBar();
        rightContainer.add(header, BorderLayout.NORTH);

        cardLayout = new CardLayout();
        contentPanel = new JPanel(cardLayout);
        contentPanel.setBackground(UITheme.APP_BG);

        registerView("DASHBOARD", "Dashboard", "Library overview and recent borrowing activity",
                new DashboardPanel(this::navigateTo));
        registerView("CATEGORY", "Categories", "Add, edit, search, and delete book categories",
                new CategoryPanel());
        registerView("MEMBER", "Members", "Manage registered library members",
                new MemberPanel());
        registerView("BOOK", "Books", "Manage book catalog and category assignments",
                new BookPanel());
        registerView("LOAN", "Loans & Returns", "Record book borrowings and mark books returned",
                new LoanPanel());

        rightContainer.add(contentPanel, BorderLayout.CENTER);
        root.add(rightContainer, BorderLayout.CENTER);

        setContentPane(root);
        pack();
        setLocationRelativeTo(null);
    }

    private JPanel createSidebar() {
        JPanel sidebar = new JPanel(new BorderLayout());
        sidebar.setBackground(UITheme.SIDEBAR_BG);
        sidebar.setPreferredSize(new Dimension(230, 0));

        // Brand Header
        JPanel brand = new JPanel();
        brand.setLayout(new BoxLayout(brand, BoxLayout.Y_AXIS));
        brand.setBackground(UITheme.SIDEBAR_BG);
        brand.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, UITheme.SIDEBAR_HOVER),
                BorderFactory.createEmptyBorder(22, 20, 20, 20)
        ));

        JLabel appTitle = new JLabel("Library Manager");
        appTitle.setFont(new Font("SansSerif", Font.BOLD, 19));
        appTitle.setForeground(Color.WHITE);

        JLabel appSub = new JLabel("Final Exam Edition");
        appSub.setFont(UITheme.FONT_SMALL);
        appSub.setForeground(UITheme.SIDEBAR_MUTED);

        brand.add(appTitle);
        brand.add(Box.createVerticalStrut(4));
        brand.add(appSub);
        sidebar.add(brand, BorderLayout.NORTH);

        // Nav Menu
        JPanel navList = new JPanel();
        navList.setLayout(new BoxLayout(navList, BoxLayout.Y_AXIS));
        navList.setBackground(UITheme.SIDEBAR_BG);
        navList.setBorder(BorderFactory.createEmptyBorder(16, 12, 16, 12));

        addNavItem(navList, "DASHBOARD", "  Dashboard");
        addNavItem(navList, "CATEGORY", "  Categories");
        addNavItem(navList, "MEMBER", "  Members");
        addNavItem(navList, "BOOK", "  Books");
        addNavItem(navList, "LOAN", "  Loans & Returns");

        sidebar.add(navList, BorderLayout.CENTER);

        // Footer
        JPanel footer = new JPanel(new BorderLayout());
        footer.setBackground(UITheme.SIDEBAR_BG);
        footer.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(1, 0, 0, 0, UITheme.SIDEBAR_HOVER),
                BorderFactory.createEmptyBorder(14, 20, 14, 20)
        ));

        JLabel dbStatus = new JLabel("Database: dbperpus");
        dbStatus.setFont(UITheme.FONT_SMALL);
        dbStatus.setForeground(UITheme.SIDEBAR_MUTED);
        footer.add(dbStatus, BorderLayout.WEST);

        sidebar.add(footer, BorderLayout.SOUTH);
        return sidebar;
    }

    private void addNavItem(JPanel container, String route, String label) {
        JButton btn = new JButton(label);
        btn.setFont(new Font("SansSerif", Font.BOLD, 14));
        btn.setForeground(UITheme.SIDEBAR_TEXT);
        btn.setBackground(UITheme.SIDEBAR_BG);
        btn.setHorizontalAlignment(SwingConstants.LEFT);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setOpaque(true);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 44));
        btn.setPreferredSize(new Dimension(206, 44));
        btn.setBorder(BorderFactory.createEmptyBorder(10, 14, 10, 14));

        btn.addActionListener(e -> navigateTo(route));
        btn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                if (!route.equals(currentRoute)) {
                    btn.setBackground(UITheme.SIDEBAR_HOVER);
                }
            }

            @Override
            public void mouseExited(MouseEvent e) {
                if (!route.equals(currentRoute)) {
                    btn.setBackground(UITheme.SIDEBAR_BG);
                }
            }
        });

        navButtons.put(route, btn);
        container.add(btn);
        container.add(Box.createVerticalStrut(6));
    }

    private JPanel createHeaderBar() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(Color.WHITE);
        header.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, UITheme.BORDER_COLOR),
                BorderFactory.createEmptyBorder(14, 22, 14, 22)
        ));

        JPanel titles = new JPanel();
        titles.setLayout(new BoxLayout(titles, BoxLayout.Y_AXIS));
        titles.setOpaque(false);

        lblPageTitle = new JLabel("Dashboard");
        lblPageTitle.setFont(UITheme.FONT_TITLE);
        lblPageTitle.setForeground(UITheme.TEXT_PRIMARY);

        lblPageSubtitle = new JLabel("Library overview");
        lblPageSubtitle.setFont(UITheme.FONT_SMALL);
        lblPageSubtitle.setForeground(UITheme.TEXT_SECONDARY);

        titles.add(lblPageTitle);
        titles.add(Box.createVerticalStrut(2));
        titles.add(lblPageSubtitle);

        JButton btnRefresh = UITheme.createSecondaryButton("Refresh");
        btnRefresh.addActionListener(e -> {
            UITheme.Refreshable active = panels.get(currentRoute);
            if (active != null) {
                active.refreshData();
            }
        });

        header.add(titles, BorderLayout.WEST);
        header.add(btnRefresh, BorderLayout.EAST);
        return header;
    }

    private void registerView(String route, String title, String subtitle, JPanel panel) {
        pageMeta.put(route, new String[] {title, subtitle});
        contentPanel.add(panel, route);
        if (panel instanceof UITheme.Refreshable) {
            panels.put(route, (UITheme.Refreshable) panel);
        }
    }

    public void navigateTo(String route) {
        currentRoute = route;
        cardLayout.show(contentPanel, route);

        String[] meta = pageMeta.get(route);
        if (meta != null) {
            lblPageTitle.setText(meta[0]);
            lblPageSubtitle.setText(meta[1]);
        }

        for (Map.Entry<String, JButton> entry : navButtons.entrySet()) {
            boolean active = entry.getKey().equals(route);
            JButton btn = entry.getValue();
            btn.setBackground(active ? UITheme.SIDEBAR_ACTIVE : UITheme.SIDEBAR_BG);
            btn.setForeground(active ? Color.WHITE : UITheme.SIDEBAR_TEXT);
        }

        UITheme.Refreshable view = panels.get(route);
        if (view != null) {
            view.refreshData();
        }
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
        } catch (Exception ignored) {
        }

        EventQueue.invokeLater(() -> new FrmMain().setVisible(true));
    }
}
