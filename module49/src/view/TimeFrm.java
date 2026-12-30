package view;

import javax.swing.*;
import java.awt.event.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class TimeFrm extends JFrame {
    private JTextField txtFrom;
    private JTextField txtTo;
    private JButton btnSubmit;
    private StatisticsItemFrm parent;

    public TimeFrm(StatisticsItemFrm parent) {
        this.parent = parent;

        setTitle("Chọn thời gian");
        setSize(300, 150);
        setLayout(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        JLabel lblFrom = new JLabel("Từ ngày (yyyy-mm-dd):");
        lblFrom.setBounds(20, 10, 150, 25);
        add(lblFrom);

        txtFrom = new JTextField();
        txtFrom.setBounds(160, 10, 100, 25);
        add(txtFrom);

        JLabel lblTo = new JLabel("Đến ngày (yyyy-mm-dd):");
        lblTo.setBounds(20, 40, 150, 25);
        add(lblTo);

        txtTo = new JTextField();
        txtTo.setBounds(160, 40, 100, 25);
        add(txtTo);

        btnSubmit = new JButton("OK");
        btnSubmit.setBounds(100, 80, 80, 25);
        add(btnSubmit);

        btnSubmit.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String from = txtFrom.getText().trim();
                String to = txtTo.getText().trim();
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

                try {
                    LocalDate fromDate = LocalDate.parse(from, formatter);
                    LocalDate toDate = LocalDate.parse(to, formatter);

                    if (fromDate.isAfter(toDate)) {
                        JOptionPane.showMessageDialog(TimeFrm.this,
                                "Thời gian bắt đầu không được sau thời gian kết thúc!",
                                "Lỗi thời gian",
                                JOptionPane.ERROR_MESSAGE);
                        return;
                    }

                    parent.showItemSoldInPeriod(from, to);
                    dispose();

                } catch (DateTimeParseException ex) {
                    JOptionPane.showMessageDialog(TimeFrm.this,
                            "Định dạng ngày không hợp lệ. Vui lòng dùng yyyy-MM-dd.",
                            "Lỗi định dạng ngày",
                            JOptionPane.ERROR_MESSAGE);
                }
            }
        });
    }
}
