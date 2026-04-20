package org.example;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.*;

public class Main {

    private static CardLayout cardLayout;
    private static JPanel contentPanel;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Application");
            frame.setSize(900, 650);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLocationRelativeTo(null);
            frame.setLayout(new BorderLayout());

            // nav for side bar
            JPanel sidebar = new JPanel();
            sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
            sidebar.setBackground(new Color(30, 30, 30));
            sidebar.setPreferredSize(new Dimension(160, 0));
            sidebar.setBorder(new EmptyBorder(16, 8, 16, 8));

            String[] labels   = {"placeholder", "History", "Settings", "About"};
            String[] panelIds = {"placeholder", "history", "settings", "about"};

            for (int i = 0; i < labels.length; i++) {
                final String id = panelIds[i];
                JButton btn = createNavButton(labels[i]);
                btn.addActionListener(e -> cardLayout.show(contentPanel, id));
                sidebar.add(btn);
                sidebar.add(Box.createVerticalStrut(6));
            }

            // card panels
            cardLayout    = new CardLayout();
            contentPanel  = new JPanel(cardLayout);

            contentPanel.add(buildChatPanel(),     "chat");
            contentPanel.add(buildPlaceholder("History",  "History placeholder"),  "history");
            contentPanel.add(buildPlaceholder("Settings", "App settings placeholder."),             "settings");
            contentPanel.add(buildPlaceholder("About",    "placeholder"),        "about");

            cardLayout.show(contentPanel, "placeholder");

            frame.add(sidebar,       BorderLayout.WEST);
            frame.add(contentPanel,  BorderLayout.CENTER);
            frame.setVisible(true);
        });
    }

    // chat panel
    private static JPanel buildChatPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(245, 245, 245));

        // Message display area
        JTextArea messageArea = new JTextArea();
        messageArea.setEditable(false);
        messageArea.setLineWrap(true);
        messageArea.setWrapStyleWord(true);
        messageArea.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        messageArea.setBackground(new Color(245, 245, 245));
        messageArea.setForeground(new Color(30, 30, 30));
        messageArea.setBorder(new EmptyBorder(16, 16, 16, 16));
        messageArea.setText("PLACEHOLDER MESSAGE?\n\n");

        JScrollPane scrollPane = new JScrollPane(messageArea);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);

        // Input area
        JPanel inputPanel = new JPanel(new BorderLayout(8, 0));
        inputPanel.setBackground(Color.WHITE);
        inputPanel.setBorder(new EmptyBorder(12, 12, 12, 12));

        JTextField inputField = new JTextField();
        inputField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        inputField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200), 1, true),
                new EmptyBorder(8, 12, 8, 12)
        ));

        JButton sendButton = new JButton("Send");
        sendButton.setFont(new Font("Segoe UI", Font.BOLD, 13));
        sendButton.setBackground(new Color(50, 50, 200));
        sendButton.setForeground(Color.WHITE);
        sendButton.setFocusPainted(false);
        sendButton.setBorderPainted(false);
        sendButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        sendButton.setPreferredSize(new Dimension(80, 40));

        // Send action (shared by button click and Enter key)
        ActionListener sendAction = e -> {
            String text = inputField.getText().trim();
            if (text.isEmpty()) return;

            messageArea.append("You: " + text + "\n\n");
            inputField.setText("");

            // TODO: replace this stub with real API call
            messageArea.append("CHAT\n\n");

            // Auto-scroll to bottom
            messageArea.setCaretPosition(messageArea.getDocument().getLength());
        };

        sendButton.addActionListener(sendAction);
        inputField.addActionListener(sendAction); // Enter key sends

        inputPanel.add(inputField, BorderLayout.CENTER);
        inputPanel.add(sendButton, BorderLayout.EAST);

        panel.add(scrollPane,  BorderLayout.CENTER);
        panel.add(inputPanel,  BorderLayout.SOUTH);
        return panel;
    }

    // ── Placeholder panel ────────────────────────────────────────────────────
    private static JPanel buildPlaceholder(String title, String subtitle) {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(245, 245, 245));

        JPanel inner = new JPanel();
        inner.setLayout(new BoxLayout(inner, BoxLayout.Y_AXIS));
        inner.setOpaque(false);

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 22));
        titleLabel.setForeground(new Color(30, 30, 30));
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subLabel = new JLabel(subtitle);
        subLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subLabel.setForeground(new Color(130, 130, 130));
        subLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        inner.add(titleLabel);
        inner.add(Box.createVerticalStrut(8));
        inner.add(subLabel);

        panel.add(inner);
        return panel;
    }

    // ── Nav button factory ───────────────────────────────────────────────────
    private static JButton createNavButton(String label) {
        JButton btn = new JButton(label);
        btn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        btn.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        btn.setForeground(new Color(200, 200, 200));
        btn.setBackground(new Color(30, 30, 30));
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setHorizontalAlignment(SwingConstants.LEFT);
        btn.setBorder(new EmptyBorder(8, 12, 8, 12));

        btn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) { btn.setBackground(new Color(55, 55, 55)); }
            public void mouseExited(MouseEvent e)  { btn.setBackground(new Color(30, 30, 30)); }
        });

        return btn;
    }
}