package view;
import javax.swing.*;
import java.awt.event.*;
import java.util.*;

public class RevenueStatisticsFrm extends JFrame {
    private JButton btnStatisticItem;
    private JButton btnStatisticTicket;

    public RevenueStatisticsFrm() {
        setTitle("Revenue Statistics");
        setSize(400, 150);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);
        setLocationRelativeTo(null);
        btnStatisticItem = new JButton("Statistics of items sold with revenue");
        btnStatisticItem.setBounds(70 , 20, 250, 30);
        add(btnStatisticItem);

        btnStatisticTicket = new JButton("Ticket sales revenue");
        btnStatisticTicket.setBounds(70, 60, 250, 30);
        add(btnStatisticTicket);

        btnStatisticItem.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new StatisticsItemFrm().setVisible(true);
            }
        });
    }
}
