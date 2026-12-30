package main.java.com.example.view;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ManageRoomFrm extends JFrame implements ActionListener {
    private JButton addRoomBtn, deleteRoomBtn, updateRoomBtn;

    public ManageRoomFrm() {
        super("Quản lý danh sách phòng");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        // ==== MAIN PANEL ====
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBorder(new EmptyBorder(10, 10, 10, 10));
        mainPanel.setBackground(Color.WHITE);

        // ==== HEADER ====
        JLabel titleLabel = new JLabel("Quản lý danh sách phòng");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        titleLabel.setForeground(new Color(33, 93, 173));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        mainPanel.add(titleLabel, BorderLayout.NORTH);

        // ==== BUTTONS ====
        JPanel buttonPanel = new JPanel(new GridLayout(3, 1, 10, 10));
        buttonPanel.setBackground(Color.WHITE);
        buttonPanel.setBorder(new EmptyBorder(30, 30, 30, 30));

        addRoomBtn = createButton("Thêm phòng", new Color(40, 167, 69));
        deleteRoomBtn = createButton("️Xóa phòng", new Color(220, 53, 69));
        updateRoomBtn = createButton("️Cập nhật thông tin phòng", new Color(0, 123, 255));

        addRoomBtn.addActionListener(this);
        deleteRoomBtn.addActionListener(this);
        updateRoomBtn.addActionListener(this);

        buttonPanel.add(addRoomBtn);
        buttonPanel.add(deleteRoomBtn);
        buttonPanel.add(updateRoomBtn);

        mainPanel.add(buttonPanel, BorderLayout.CENTER);

        // ==== FRAME SETTINGS ====
        add(mainPanel);
        setSize(420, 320);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private JButton createButton(String text, Color bgColor) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        button.setFocusPainted(false);
        button.setBackground(bgColor);
        button.setForeground(Color.WHITE);
        button.setPreferredSize(new Dimension(160, 45));
        button.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        return button;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == updateRoomBtn) {
            this.setVisible(false);
            new SearchRoomFrm();
        } else if (e.getSource() == addRoomBtn) {
        } else if (e.getSource() == deleteRoomBtn) {
        }
    }
}

