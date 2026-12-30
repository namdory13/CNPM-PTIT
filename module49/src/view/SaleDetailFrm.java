package view;

import model.Item;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class SaleDetailFrm extends JFrame {
    private JTable salesDetail;
    private DefaultTableModel tableModel;
    private JButton btnBack;

    public SaleDetailFrm(List<Item> items) {
        setTitle("Details of item sales ");
        setSize(1000, 400);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());
        setLocationRelativeTo(null);

        tableModel = new DefaultTableModel(new String[]{ "Thời gian","Đơn giá", "Số lượng", "Tổng tiền"}, 0);
        salesDetail = new JTable(tableModel);
        add(new JScrollPane(salesDetail), BorderLayout.CENTER);
        tableModel.setRowCount(0);
        for (Item item : items) {
            tableModel.addRow(new Object[]{item.getNgay(), item.getUnitPrice(), item.getQuantitySold(), item.getTotalRevenue()});
        }
        btnBack = new JButton("Quay lại");
        add(btnBack, BorderLayout.SOUTH);
        btnBack.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });

    }
}
