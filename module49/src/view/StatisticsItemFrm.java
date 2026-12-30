package view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import model.Item;
import dao.ItemDAO;

public class StatisticsItemFrm extends JFrame {
    private JButton btnTimeInput;
    private JLabel lblSelectedPeriod;
    private JTable table;
    private DefaultTableModel tableModel;
    private ItemDAO itemDAO;

    public StatisticsItemFrm() {
        setTitle("Statistics of items sold with revenue");
        setSize(800, 400);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());
        setLocationRelativeTo(null);

        btnTimeInput = new JButton("Nhập khoảng thời gian");
        lblSelectedPeriod = new JLabel("Chưa chọn khoảng thời gian");
        lblSelectedPeriod.setFont(new Font("Times New Roman", Font.PLAIN, 14));

        JPanel topPanel = new JPanel();
        topPanel.setLayout(new BoxLayout(topPanel, BoxLayout.Y_AXIS));

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        btnPanel.add(btnTimeInput);
        topPanel.add(btnPanel);

        JPanel labelPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        labelPanel.add(lblSelectedPeriod);
        topPanel.add(labelPanel);

        add(topPanel, BorderLayout.NORTH);

        tableModel = new DefaultTableModel(new String[]{"ID", "Tên hàng", "Số lượng", "Tổng tiền"}, 0);
        table = new JTable(tableModel);
        add(new JScrollPane(table), BorderLayout.CENTER);

        itemDAO = new ItemDAO();

        btnTimeInput.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new TimeFrm(StatisticsItemFrm.this).setVisible(true);

            }
        });

    }

    public void showItemSoldInPeriod(String from, String to) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        try {
            LocalDate fromLocalDate = LocalDate.parse(from, formatter);
            LocalDate toLocalDate = LocalDate.parse(to, formatter);

            java.sql.Date sqlFrom = java.sql.Date.valueOf(fromLocalDate);
            java.sql.Date sqlTo = java.sql.Date.valueOf(toLocalDate);

            List<Item> items = itemDAO.getItemsSoldInPeriod(sqlFrom, sqlTo);
            if (items == null || items.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Không có sản phẩm nào được bán trong khoảng thời gian đã chọn.",
                        "Thông báo",
                        JOptionPane.INFORMATION_MESSAGE);
                lblSelectedPeriod.setText("Chưa chọn khoảng thời gian");
                tableModel.setRowCount(0);
                return;
            }
            lblSelectedPeriod.setText("Khoảng thời gian đã chọn: " + from + " đến " + to);
            items.sort((i1, i2) -> Double.compare(i2.getTotalRevenue(), i1.getTotalRevenue()));
            List <Item> saleItems = itemDAO.getItemsSaleDetailInPeriod(sqlFrom, sqlTo);
            saleItems.sort(Comparator.comparing(i -> LocalDate.parse(i.getNgay(), formatter)));

            tableModel.setRowCount(0);

            for (Item item : items) {
                tableModel.addRow(new Object[]{item.getId(), item.getName(), item.getQuantitySold(), item.getTotalRevenue()});
            }
            table.addMouseListener(new MouseAdapter() {
                public void mouseClicked(MouseEvent e) {
                    int row = table.getSelectedRow();
                    int itemId = (int) tableModel.getValueAt(row, 0);
                    List <Item> itemDetail=new ArrayList<>();
                    for (Item item: saleItems ) {
                        if (item.getId() == itemId) {
                            itemDetail.add(item);
                        }
                    }
                    new SaleDetailFrm(itemDetail).setVisible(true);
                    }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

}
