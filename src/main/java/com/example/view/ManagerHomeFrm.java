package main.java.com.example.view;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ManagerHomeFrm extends JFrame implements ActionListener {
    private JButton manageRoomsBtn;

    public ManagerHomeFrm() {
        super("Quản lý danh sách phòng");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        // ===== MAIN PANEL =====
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(Color.WHITE);
        mainPanel.setBorder(new EmptyBorder(20, 20, 20, 20));

        // ===== CENTER PANEL with BUTTON =====
        JPanel centerPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 40));
        centerPanel.setBackground(Color.WHITE);

        manageRoomsBtn = new JButton("Quản lý danh sách phòng");
        manageRoomsBtn.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        manageRoomsBtn.setPreferredSize(new Dimension(200, 45));
        manageRoomsBtn.setFocusPainted(false);
        manageRoomsBtn.setBackground(new Color(0, 123, 255));
        manageRoomsBtn.setForeground(Color.WHITE);
        manageRoomsBtn.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        manageRoomsBtn.addActionListener(this);

        centerPanel.add(manageRoomsBtn);
        mainPanel.add(centerPanel, BorderLayout.CENTER);

        // ===== FINAL FRAME SETUP =====
        add(mainPanel);
        setSize(500, 280);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == manageRoomsBtn) {
            new ManageRoomFrm();
            dispose();
        }
    }
}
