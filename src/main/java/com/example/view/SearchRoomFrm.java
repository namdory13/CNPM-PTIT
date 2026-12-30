package main.java.com.example.view;

import main.java.com.example.controller.RoomDAO;
import main.java.com.example.model.Room;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;


public class SearchRoomFrm extends JFrame implements ActionListener {

    public void setParentFrame(ManageRoomFrm parent) {
        this.parentFrame = parent;
    }


    private JTextField searchField;
    private JButton searchBtn, backBtn;
    private ManageRoomFrm parentFrame;

    public SearchRoomFrm() {
        super("Tim kiếm phòng");

        this.parentFrame = null;
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(false);

        // ==== MAIN PANEL ====
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());
        mainPanel.setBorder(new EmptyBorder(20, 20, 20, 20));
        mainPanel.setBackground(Color.WHITE);

        // ==== HEADER ====
        JLabel titleLabel = new JLabel("Tìm kiếm phòng");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        titleLabel.setForeground(new Color(33, 93, 173));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        mainPanel.add(titleLabel, BorderLayout.NORTH);

        // ==== SEARCH PANEL ====
        JPanel searchPanel = new JPanel();
        searchPanel.setLayout(new GridBagLayout());
        searchPanel.setBackground(Color.WHITE);
        searchPanel.setBorder(new EmptyBorder(30, 20, 30, 20));
        GridBagConstraints gbc = new GridBagConstraints();

        JLabel searchLabel = new JLabel("Nhập tên phòng:");
        searchLabel.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        searchField = new JTextField(20);
        searchField.setFont(new Font("Segoe UI", Font.PLAIN, 15));

        searchBtn = createButton("Tìm kiếm", new Color(56, 132, 255));
        searchBtn.addActionListener(this);

        gbc.insets = new Insets(5, 5, 10, 5);
        gbc.gridx = 0; gbc.gridy = 0; gbc.anchor = GridBagConstraints.WEST;
        searchPanel.add(searchLabel, gbc);

        gbc.gridy = 1; gbc.fill = GridBagConstraints.HORIZONTAL;
        searchPanel.add(searchField, gbc);

        gbc.gridy = 2; gbc.fill = GridBagConstraints.NONE; gbc.anchor = GridBagConstraints.CENTER;
        searchPanel.add(searchBtn, gbc);

        // ==== BACK BUTTON PANEL ====
        JPanel footerPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        footerPanel.setBackground(Color.WHITE);
        backBtn = createButton("Quay lại", new Color(220, 53, 69));
        backBtn.addActionListener(this);
//        footerPanel.add(backBtn);

        // ==== ADD TO FRAME ====
        mainPanel.add(searchPanel, BorderLayout.CENTER);
        mainPanel.add(footerPanel, BorderLayout.SOUTH);
        add(mainPanel);

        // ==== FRAME SETTINGS ====
        setSize(420, 300);
        setLocationRelativeTo(null); // center on screen
        setVisible(true);
    }

    private JButton createButton(String text, Color bgColor) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        button.setFocusPainted(false);
        button.setBackground(bgColor);
        button.setForeground(Color.WHITE);
        button.setPreferredSize(new Dimension(120, 35));
        button.setBorder(BorderFactory.createEmptyBorder(5, 15, 5, 15));
        return button;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == searchBtn) {
            String searchText = searchField.getText().trim();
            if (searchText.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Vui lòng nhập tên phòng để tìm kiếm!", "Cảnh báo", JOptionPane.WARNING_MESSAGE);
                return;
            }

            RoomDAO dao = new RoomDAO();
            List<Room> rooms;

            rooms = dao.searchRooms(searchText);

            if (rooms.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Không tìm thấy phòng nào khớp!", "Kết quả tìm kiếm", JOptionPane.INFORMATION_MESSAGE);
            } else {
                // Ẩn cửa sổ tìm kiếm hiện tại
                this.setVisible(false);

                // Gọi ShowRoomFrm để hiển thị kết quả
                ShowRoomFrm showRoomFrm = new ShowRoomFrm(rooms);
                showRoomFrm.setVisible(true);

                // Optionally: set lại parent nếu muốn quay về sau
            }
        }

        if (e.getSource() == backBtn) {
            new ManageRoomFrm();
            dispose();
        }


    }
}


