package frontend;

import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.SwingConstants;
import javax.swing.border.Border;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;

public final class UITheme {

    // Palette (CSS-style design tokens)
    public static final Color SIDEBAR_BG = new Color(30, 41, 59);       // #1E293B
    public static final Color SIDEBAR_HOVER = new Color(51, 65, 85);    // #334155
    public static final Color SIDEBAR_ACTIVE = new Color(37, 99, 235);  // #2563EB
    public static final Color SIDEBAR_TEXT = new Color(241, 245, 249);  // #F1F5F9
    public static final Color SIDEBAR_MUTED = new Color(148, 163, 184); // #94A3B8

    public static final Color APP_BG = new Color(241, 245, 249);        // #F1F5F9
    public static final Color CARD_BG = Color.WHITE;
    public static final Color BORDER_COLOR = new Color(226, 232, 240);  // #E2E8F0
    public static final Color INPUT_BORDER = new Color(203, 213, 225);  // #CBD5E1
    public static final Color INPUT_DISABLED = new Color(248, 250, 252);// #F8FAFC

    public static final Color TEXT_PRIMARY = new Color(15, 23, 42);     // #0F172A
    public static final Color TEXT_SECONDARY = new Color(71, 85, 105);  // #475569

    public static final Color PRIMARY = new Color(37, 99, 235);         // #2563EB
    public static final Color PRIMARY_HOVER = new Color(29, 78, 216);   // #1D4ED8
    public static final Color SUCCESS = new Color(22, 163, 74);         // #16A34A
    public static final Color SUCCESS_HOVER = new Color(21, 128, 61);   // #15803D
    public static final Color DANGER = new Color(220, 38, 38);          // #DC2626
    public static final Color DANGER_HOVER = new Color(185, 28, 28);    // #B91C1C
    public static final Color SECONDARY = new Color(100, 116, 139);     // #64748B
    public static final Color SECONDARY_HOVER = new Color(71, 85, 105); // #475569
    public static final Color WARNING = new Color(217, 119, 6);         // #D97706
    public static final Color ACCENT_PURPLE = new Color(124, 58, 237);  // #7C3AED

    public static final Color TABLE_HEADER_BG = new Color(248, 250, 252);
    public static final Color TABLE_ALT_ROW = new Color(248, 250, 252);
    public static final Color TABLE_SELECT_BG = new Color(219, 234, 254);
    public static final Color TABLE_SELECT_FG = new Color(30, 58, 138);

    // Typography
    public static final Font FONT_TITLE = new Font("SansSerif", Font.BOLD, 22);
    public static final Font FONT_SUBTITLE = new Font("SansSerif", Font.BOLD, 15);
    public static final Font FONT_LABEL = new Font("SansSerif", Font.BOLD, 13);
    public static final Font FONT_BODY = new Font("SansSerif", Font.PLAIN, 13);
    public static final Font FONT_SMALL = new Font("SansSerif", Font.PLAIN, 12);
    public static final Font FONT_BUTTON = new Font("SansSerif", Font.BOLD, 13);
    public static final Font FONT_STAT_NUM = new Font("SansSerif", Font.BOLD, 30);

    private UITheme() {
    }

    public interface Refreshable {
        void refreshData();
    }

    public static JPanel createCardPanel() {
        JPanel card = new JPanel();
        card.setBackground(CARD_BG);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER_COLOR, 1),
                BorderFactory.createEmptyBorder(16, 18, 16, 18)
        ));
        return card;
    }

    public static JLabel createLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(FONT_LABEL);
        label.setForeground(TEXT_PRIMARY);
        return label;
    }

    public static JLabel createSectionTitle(String text) {
        JLabel label = new JLabel(text);
        label.setFont(FONT_SUBTITLE);
        label.setForeground(TEXT_PRIMARY);
        return label;
    }

    public static JLabel createHintLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(FONT_SMALL);
        label.setForeground(TEXT_SECONDARY);
        return label;
    }

    public static JTextField createTextField(int columns) {
        JTextField field = new JTextField(columns);
        styleTextField(field, true);
        return field;
    }

    public static JTextField createReadOnlyField(int columns) {
        JTextField field = new JTextField(columns);
        field.setEnabled(false);
        styleTextField(field, false);
        return field;
    }

    public static void styleTextField(JTextField field, boolean editable) {
        field.setFont(FONT_BODY);
        field.setForeground(TEXT_PRIMARY);
        field.setDisabledTextColor(TEXT_SECONDARY);
        field.setBackground(editable ? Color.WHITE : INPUT_DISABLED);
        field.setPreferredSize(new Dimension(field.getPreferredSize().width, 34));
        Border border = BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(INPUT_BORDER, 1),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)
        );
        field.setBorder(border);
    }

    public static <T> void styleComboBox(JComboBox<T> combo) {
        combo.setFont(FONT_BODY);
        combo.setBackground(Color.WHITE);
        combo.setForeground(TEXT_PRIMARY);
        combo.setPreferredSize(new Dimension(220, 34));
    }

    public static JButton createButton(String text, Color bg, Color hoverBg) {
        JButton btn = new JButton(text);
        btn.setFont(FONT_BUTTON);
        btn.setBackground(bg);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setOpaque(true);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));

        btn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                if (btn.isEnabled()) {
                    btn.setBackground(hoverBg);
                }
            }

            @Override
            public void mouseExited(MouseEvent e) {
                btn.setBackground(bg);
            }
        });
        return btn;
    }

    public static JButton createPrimaryButton(String text) {
        return createButton(text, PRIMARY, PRIMARY_HOVER);
    }

    public static JButton createSuccessButton(String text) {
        return createButton(text, SUCCESS, SUCCESS_HOVER);
    }

    public static JButton createDangerButton(String text) {
        return createButton(text, DANGER, DANGER_HOVER);
    }

    public static JButton createSecondaryButton(String text) {
        return createButton(text, SECONDARY, SECONDARY_HOVER);
    }

    public static DefaultTableModel createNonEditableModel(String[] columns) {
        return new DefaultTableModel(new Object[][] {}, columns) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
    }

    public static JScrollPane wrapTable(JTable table) {
        styleTable(table);
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createLineBorder(BORDER_COLOR, 1));
        scrollPane.getViewport().setBackground(Color.WHITE);
        return scrollPane;
    }

    public static void styleTable(JTable table) {
        table.setFont(FONT_BODY);
        table.setForeground(TEXT_PRIMARY);
        table.setRowHeight(32);
        table.setShowHorizontalLines(true);
        table.setShowVerticalLines(false);
        table.setGridColor(BORDER_COLOR);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setSelectionBackground(TABLE_SELECT_BG);
        table.setSelectionForeground(TABLE_SELECT_FG);
        table.setFillsViewportHeight(true);

        JTableHeader header = table.getTableHeader();
        header.setFont(FONT_LABEL);
        header.setBackground(TABLE_HEADER_BG);
        header.setForeground(TEXT_SECONDARY);
        header.setPreferredSize(new Dimension(header.getPreferredSize().width, 36));
        header.setReorderingAllowed(false);

        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable tbl, Object value,
                    boolean isSelected, boolean hasFocus, int row, int col) {
                Component c = super.getTableCellRendererComponent(tbl, value, isSelected, hasFocus, row, col);
                setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10));
                if (!isSelected) {
                    c.setBackground(row % 2 == 0 ? Color.WHITE : TABLE_ALT_ROW);
                    c.setForeground(TEXT_PRIMARY);
                }
                if (col == 0) {
                    setHorizontalAlignment(SwingConstants.CENTER);
                } else {
                    setHorizontalAlignment(SwingConstants.LEFT);
                }
                return c;
            }
        });
    }
}
