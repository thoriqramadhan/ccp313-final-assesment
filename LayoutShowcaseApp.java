import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class LayoutShowcaseApp extends JFrame implements ActionListener {

    private CardLayout cardLayout;
    private JPanel cardPanel;
    private JButton btnPanelA, btnPanelB;

    public LayoutShowcaseApp() {
        setTitle("Layout Showcase");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(500, 380);
        setLocationRelativeTo(null);
        setMinimumSize(new Dimension(400, 300));

        // Main frame uses BorderLayout (default)
        setLayout(new BorderLayout());

        // --- CARD PANEL (switches between Panel A and B) ---
        cardLayout = new CardLayout();
        cardPanel = new JPanel(cardLayout);
        cardPanel.add(buildPanelA(), "PanelA");
        cardPanel.add(buildPanelB(), "PanelB");
        add(cardPanel, BorderLayout.CENTER);

        // --- BOTTOM BUTTON BAR ---
        JPanel bottomBar = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        btnPanelA = new JButton("Switch to Panel A");
        btnPanelB = new JButton("Switch to Panel B");
        btnPanelA.addActionListener(this);
        btnPanelB.addActionListener(this);
        bottomBar.add(btnPanelA);
        bottomBar.add(btnPanelB);
        add(bottomBar, BorderLayout.SOUTH);

        cardLayout.show(cardPanel, "PanelA");
        setVisible(true);
    }

    // Panel A — GridLayout: form-style grid
    private JPanel buildPanelA() {
        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));

        JLabel title = new JLabel("Panel A — GridLayout (3x2)", SwingConstants.CENTER);
        title.setFont(new Font("SansSerif", Font.BOLD, 14));
        title.setBorder(BorderFactory.createEmptyBorder(0, 0, 12, 0));
        wrapper.add(title, BorderLayout.NORTH);

        JPanel grid = new JPanel(new GridLayout(3, 2, 10, 10));
        grid.add(new JLabel("Full Name:"));
        grid.add(new JTextField());
        grid.add(new JLabel("Student ID:"));
        grid.add(new JTextField());
        grid.add(new JLabel("Email:"));
        grid.add(new JTextField());
        wrapper.add(grid, BorderLayout.CENTER);

        return wrapper;
    }

    // Panel B — BorderLayout: classic region-based layout
    private JPanel buildPanelB() {
        JPanel wrapper = new JPanel(new BorderLayout(10, 10));
        wrapper.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));

        JLabel title = new JLabel("Panel B — BorderLayout (5 regions)", SwingConstants.CENTER);
        title.setFont(new Font("SansSerif", Font.BOLD, 14));
        wrapper.add(title, BorderLayout.NORTH);

        JTextArea center = new JTextArea("CENTER\n\nMain content area.\nExpands when resized.");
        center.setLineWrap(true);
        center.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        wrapper.add(center, BorderLayout.CENTER);

        wrapper.add(makeRegionLabel("WEST", new Color(173, 216, 230)), BorderLayout.WEST);
        wrapper.add(makeRegionLabel("EAST", new Color(144, 238, 144)), BorderLayout.EAST);
        wrapper.add(makeRegionLabel("SOUTH — status bar", new Color(255, 255, 153)), BorderLayout.SOUTH);

        return wrapper;
    }

    private JLabel makeRegionLabel(String text, Color bg) {
        JLabel lbl = new JLabel(text, SwingConstants.CENTER);
        lbl.setOpaque(true);
        lbl.setBackground(bg);
        lbl.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        lbl.setPreferredSize(new Dimension(80, 40));
        return lbl;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnPanelA) {
            cardLayout.show(cardPanel, "PanelA");
        } else if (e.getSource() == btnPanelB) {
            cardLayout.show(cardPanel, "PanelB");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LayoutShowcaseApp());
    }
}
