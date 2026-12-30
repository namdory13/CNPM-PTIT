package main.java.com.example.view;

import main.java.com.example.controller.RoomDAO;
import main.java.com.example.model.Room;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;
import java.awt.*;
import java.util.List;

public class ShowRoomFrm extends JFrame {
    private JTable roomTable;
    private DefaultTableModel tableModel;
    private JButton backBtn;
    private SearchRoomFrm parentFrame;
    private List<Room> roomList;
    private String headerText;

    public ShowRoomFrm(SearchRoomFrm parent, String searchQuery) {
        super("Danh sách phòng");
        this.parentFrame = parent;
        this.roomList = RoomDAO.searchRooms(searchQuery);
        this.headerText = "Kết quả tìm kiếm: " + searchQuery;
        initComponents();
    }

    public ShowRoomFrm(List<Room> rooms) {
        super("Danh sách phòng");
        this.roomList = rooms;
        this.parentFrame = null;
        this.headerText = "Danh sách phòng hiện có";
        initComponents();
    }

    private void initComponents() {
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(false);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBorder(new EmptyBorder(20, 20, 20, 20));
        mainPanel.setBackground(Color.WHITE);

        // Header
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(new Color(33, 93, 173));
        headerPanel.setBorder(new EmptyBorder(15, 15, 15, 15));

        JLabel titleLabel = new JLabel(headerText);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        titleLabel.setForeground(Color.WHITE);
        headerPanel.add(titleLabel, BorderLayout.CENTER);

        // Table Panel
        JPanel tablePanel = new JPanel(new BorderLayout());
        tablePanel.setBackground(Color.WHITE);
        tablePanel.setBorder(new EmptyBorder(15, 0, 15, 0));

        String[] columnNames = {"ID", "Tên phòng", "Thao tác"};

        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        roomTable = new JTable(tableModel);
        roomTable.setRowHeight(40);
        roomTable.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        roomTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
        roomTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        // Căn giữa các cột trừ "Thao tác"
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER);
        roomTable.getColumnModel().getColumn(0).setCellRenderer(centerRenderer);
        roomTable.getColumnModel().getColumn(1).setCellRenderer(centerRenderer);

        // Set width cho từng cột
        roomTable.getColumnModel().getColumn(0).setPreferredWidth(50);
        roomTable.getColumnModel().getColumn(1).setPreferredWidth(100);
        roomTable.getColumnModel().getColumn(2).setPreferredWidth(750);

        // Gắn ButtonRenderer cho cột thao tác
        TableColumn actionColumn = roomTable.getColumnModel().getColumn(2);
        actionColumn.setCellRenderer(new ButtonRenderer());

        // Xử lý click
        roomTable.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                int row = evt.getY() / roomTable.getRowHeight();
                int col = roomTable.getColumnModel().getColumnIndexAtX(evt.getX());

                if (row < roomTable.getRowCount() && col == 2) {
                    int xInCell = evt.getX() - roomTable.getCellRect(row, col, false).x;
                    int buttonWidth = roomTable.getColumnModel().getColumn(col).getWidth() / 3;
                    int buttonIndex = xInCell / buttonWidth;

                    Room selectedRoom = roomList.get(row);

                    if (buttonIndex == 0) {
                        JOptionPane.showMessageDialog(ShowRoomFrm.this,
                                "Chức năng Thêm chưa được cài đặt.",
                                "Thông báo",
                                JOptionPane.INFORMATION_MESSAGE);
                    } else if (buttonIndex == 1) {
                        JOptionPane.showMessageDialog(ShowRoomFrm.this,
                                "Chức năng Xoá chưa được cài đặt.",
                                "Thông báo",
                                JOptionPane.INFORMATION_MESSAGE);
                    } else if (buttonIndex == 2) {
                        new UpdateInfoFrm(selectedRoom);
                        dispose();
                    }
                }
            }
        });

        populateTable();

        JScrollPane scrollPane = new JScrollPane(roomTable);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        tablePanel.add(scrollPane, BorderLayout.CENTER);

        // Footer
        JPanel footerPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        footerPanel.setBackground(Color.WHITE);

        backBtn = createButton("Quay lại", new Color(220, 53, 69));
        backBtn.addActionListener(e -> {
            new ManageRoomFrm();
            dispose();
        });
        footerPanel.add(backBtn);

        // Gộp giao diện
        mainPanel.add(headerPanel, BorderLayout.NORTH);
        mainPanel.add(tablePanel, BorderLayout.CENTER);
        mainPanel.add(footerPanel, BorderLayout.SOUTH);

        add(mainPanel);
        setSize(900, 600);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void populateTable() {
        tableModel.setRowCount(0);
        for (Room room : roomList) {
            tableModel.addRow(new Object[]{
                    room.getRoomID(),
                    room.getRoomName(),
                    "Thao tác"  // giá trị giả để renderer xử lý hiển thị nút
            });
        }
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

    private class ButtonRenderer extends DefaultTableCellRenderer {
        @Override
        public Component getTableCellRendererComponent(JTable table, Object value,
                                                       boolean isSelected, boolean hasFocus, int row, int column) {
            JPanel panel = new JPanel(new GridLayout(1, 3, 5, 0));
            panel.setBackground(isSelected ? table.getSelectionBackground() : table.getBackground());

            JButton addBtn = createCellButton("Cập nhật thiết bị", new Color(40, 167, 69));
            JButton deleteBtn = createCellButton("Cập nhật dịch vụ", new Color(220, 53, 69));
            JButton updateBtn = createCellButton("Cập nhật TT cơ bản", new Color(56, 132, 255));

            panel.add(addBtn);
            panel.add(deleteBtn);
            panel.add(updateBtn);

            return panel;
        }

        private JButton createCellButton(String text, Color color) {
            JButton button = new JButton(text);
            button.setFont(new Font("Segoe UI", Font.PLAIN, 12));
            button.setBackground(color);
            button.setForeground(Color.WHITE);
            button.setBorderPainted(false);
            button.setFocusPainted(false);
            return button;
        }
    }
}
