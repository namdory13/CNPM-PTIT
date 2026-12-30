package main.java.com.example.view;

import main.java.com.example.controller.RoomDAO;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import main.java.com.example.model.Room;

public class UpdateInfoFrm extends JFrame implements ActionListener {
    private JButton updateBtn, cancelBtn;
    private JTable roomTable;
    private DefaultTableModel roomTableModel;
    private Room room; // Assuming you have a Room model class

    public UpdateInfoFrm(Room roomToUpdate) {
        super("Update Room Information");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        this.room = roomToUpdate;

        // Create main panel with padding
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(new EmptyBorder(20, 20, 20, 20));

        // Create header panel
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(51, 102, 153));
        headerPanel.setLayout(new BorderLayout());
        headerPanel.setBorder(new EmptyBorder(15, 15, 15, 15));

        JLabel titleLabel = new JLabel("Cập nhật thông tin cơ bản của phòng");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titleLabel.setForeground(Color.WHITE);
        headerPanel.add(titleLabel, BorderLayout.CENTER);

        // Create table with three columns
        String[] columns = {"Field", "Old Info", "New Info"};
        Object[][] data = {
                {"Room ID", room.getRoomID(), room.getRoomID()}, // ID cannot be changed
                {"Room Name", room.getRoomName(), ""},
                {"Room Address", room.getRoomAddress(), ""},
                {"Room Cost", room.getRoomCost(), ""},
                {"Room State", room.getRoomState(), ""},
                {"Room Area", room.getRoomArea(), ""}
        };

        roomTableModel = new DefaultTableModel(data, columns) {
            @Override
            public boolean isCellEditable(int row, int column) {
                // Only the "New Info" column (column 2) is editable, and Room ID cannot be changed
                return column == 2 && row != 0;
            }
        };

        roomTable = new JTable(roomTableModel);
        roomTable.setRowHeight(30);
        roomTable.getColumnModel().getColumn(0).setPreferredWidth(100);
        roomTable.getColumnModel().getColumn(1).setPreferredWidth(150);
        roomTable.getColumnModel().getColumn(2).setPreferredWidth(150);

        // Create button panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));

        updateBtn = new JButton("Save");
        cancelBtn = new JButton("Cancel");

        // Style buttons
        updateBtn.setFont(new Font("Arial", Font.PLAIN, 14));
        updateBtn.setPreferredSize(new Dimension(100, 35));
        cancelBtn.setFont(new Font("Arial", Font.PLAIN, 14));
        cancelBtn.setPreferredSize(new Dimension(100, 35));

        updateBtn.addActionListener(this);
        cancelBtn.addActionListener(this);

        buttonPanel.add(updateBtn);
        buttonPanel.add(cancelBtn);

        // Add components to main panel
        mainPanel.add(headerPanel, BorderLayout.NORTH);
        mainPanel.add(new JScrollPane(roomTable), BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        // Add main panel to frame
        add(mainPanel);

        // Set frame properties
        setSize(800, 600);
        setLocationRelativeTo(null); // Center on screen
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == updateBtn) {
            if (validateAndUpdateRoom()) {
                showMessage("Cập nhật thông tin phòng thành công");
                new ManageRoomFrm();
                dispose();
            }
        } else if (e.getSource() == cancelBtn) {
            new ManageRoomFrm();
            dispose();
        }
    }

    private void showMessage(String msg) {
        JOptionPane.showMessageDialog(this, msg);
    }

    private boolean validateAndUpdateRoom() {
        if (roomTable.isEditing()) {
            roomTable.getCellEditor().stopCellEditing();
        }

        // Get the room ID (which cannot be changed)
        int roomID = Integer.parseInt(roomTableModel.getValueAt(0, 1).toString());

        // Get values from the "New Info" column
        String newRoomName = roomTableModel.getValueAt(1, 2).toString();
        String newRoomAddress = roomTableModel.getValueAt(2, 2).toString();
        String newRoomCostStr = roomTableModel.getValueAt(3, 2).toString();
        String newRoomState = roomTableModel.getValueAt(4, 2).toString();
        String newRoomAreaStr = roomTableModel.getValueAt(5, 2).toString();

        // Use old values if new values are empty
        if (newRoomName.isEmpty()) {
            newRoomName = roomTableModel.getValueAt(1, 1).toString();
        }

        if (newRoomAddress.isEmpty()) {
            newRoomAddress = roomTableModel.getValueAt(2, 1).toString();
        }

        float newRoomCost;
        try {
            if (newRoomCostStr.isEmpty()) {
                newRoomCost = Float.parseFloat(roomTableModel.getValueAt(3, 1).toString());
            } else {
                newRoomCost = Float.parseFloat(newRoomCostStr);
                if (newRoomCost < 0) {
                    showMessage("Room cost cannot be negative");
                    return false;
                }
            }
        } catch (NumberFormatException e) {
            showMessage("Room cost must be a valid number");
            return false;
        }

        if (newRoomState.isEmpty()) {
            newRoomState = roomTableModel.getValueAt(4, 1).toString();
        }

        float newRoomArea;
        try {
            if (newRoomAreaStr.isEmpty()) {
                newRoomArea = Float.parseFloat(roomTableModel.getValueAt(5, 1).toString());
            } else {
                newRoomArea = Float.parseFloat(newRoomAreaStr);
                if (newRoomArea <= 0) {
                    showMessage("Room area must be greater than zero");
                    return false;
                }
            }
        } catch (NumberFormatException e) {
            showMessage("Room area must be a valid number");
            return false;
        }

        // Update the room information in the database
        RoomDAO roomDAO = new RoomDAO();
        boolean result = roomDAO.updateRoomInfo(
                roomID,
                newRoomName,
                newRoomAddress,
                newRoomCost,
                newRoomState,
                newRoomArea
        );

        if (!result) {
            showMessage("Failed to update room information");
        }

        return result;
    }

}

