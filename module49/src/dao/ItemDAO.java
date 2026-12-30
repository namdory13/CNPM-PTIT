package dao;

import model.Item;

import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ItemDAO {
    private Connection dbCon;

    public ItemDAO() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            dbCon = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/module49", "root", "duynam132004"
            );
        } catch (Exception e) {
            System.out.println("Error connecting to database: " + e.getMessage());
            e.printStackTrace();
        }
    }
    public Connection getConnection() {
        return dbCon;
    }
    public List<Item> getItemsSoldInPeriod(Date from, Date to) throws SQLException {
        List<Item> items = new ArrayList<>();
        Map<Integer,Item> itemsSold = new HashMap<>();
        String sql = "SELECT i.id, i.name, i.unitPrice, SUM(b.quantity) AS totalQty, SUM(b.totalPrice) AS totalRevenue " +
                "FROM tblitem i JOIN tblbuyitemwithticket b ON i.id = b.itemID " +
                "JOIN tblinvoiceticket inv ON b.invoiceTicketID = inv.id " +
                "WHERE b.invoiceTicketID IS NOT NULL AND inv.date BETWEEN ? AND ? " +
                "GROUP BY i.id, i.name, i.unitPrice";

        try(PreparedStatement stmt = dbCon.prepareStatement(sql)){
            stmt.setDate(1, new java.sql.Date(from.getTime()));
            stmt.setDate(2, new java.sql.Date(to.getTime()));
            try(ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Item item = new Item(rs.getInt("id"), rs.getString("name"), rs.getFloat("unitPrice"), rs.getInt("totalQty"), rs.getFloat("totalRevenue"));
                    itemsSold.put(rs.getInt("id"), item);
                }
            }
        }


        String sql2 = "SELECT i.id, i.name, i.unitPrice, SUM(b.quantity) AS totalQty, SUM(b.totalPrice) AS totalRevenue " +
                "FROM tblitem i JOIN tblbuyitemwithoutticket b ON i.id = b.itemID " +
                "JOIN tblinvoiceitemwithoutticket inv ON b.invoiceItemWithoutTicketID = inv.id " +
                "WHERE b.invoiceItemWithoutTicketID IS NOT NULL AND inv.date BETWEEN ? AND ? " +
                "GROUP BY i.id, i.name, i.unitPrice";

        try(PreparedStatement stmt = dbCon.prepareStatement(sql2)) {
            stmt.setDate(1, new java.sql.Date(from.getTime()));
            stmt.setDate(2, new java.sql.Date(to.getTime()));
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    int id = rs.getInt("id");
                    String name = rs.getString("name");
                    float unitPrice = rs.getFloat("unitPrice");
                    int qty = rs.getInt("totalQty");
                    float revenue = rs.getFloat("totalRevenue");

                    if (itemsSold.containsKey(id)) {
                        Item stat = itemsSold.get(id);
                        int newQty = stat.getQuantitySold() + qty;
                        float newRevenue = stat.getTotalRevenue() + revenue;
                        itemsSold.put(id, new Item(id, name, unitPrice, newQty, newRevenue));
                    } else {
                        itemsSold.put(id, new Item(id, name, unitPrice, qty, revenue));
                    }
                }
            }
        }
        items.addAll(itemsSold.values());
        return items;
    }
    public List<Item> getItemsSaleDetailInPeriod(Date from, Date to) throws SQLException {
        List<Item> saleDetail = new ArrayList<>();
        String sql = "SELECT i.id, i.name, i.unitPrice, b.quantity AS totalQty, b.totalPrice AS totalRevenue, inv.date " +
                "FROM tblitem i JOIN tblbuyitemwithticket b ON i.id = b.itemID " +
                "JOIN tblinvoiceticket inv ON b.invoiceTicketID = inv.id " +
                "WHERE b.invoiceTicketID IS NOT NULL AND inv.date BETWEEN ? AND ?";

        try(PreparedStatement stmt = dbCon.prepareStatement(sql)){
            stmt.setDate(1, new java.sql.Date(from.getTime()));
            stmt.setDate(2, new java.sql.Date(to.getTime()));
            try(ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Item item = new Item(rs.getInt("id"), rs.getString("name"), rs.getFloat("unitPrice"), rs.getInt("totalQty"), rs.getFloat("totalRevenue"));
                    item.setNgay(rs.getString("date"));
                    saleDetail.add(item);
                }
            }
        }


        String sql2 = "SELECT i.id, i.name, i.unitPrice, b.quantity AS totalQty, b.totalPrice AS totalRevenue, inv.date " +
                "FROM tblitem i JOIN tblbuyitemwithoutticket b ON i.id = b.itemID " +
                "JOIN tblinvoiceitemwithoutticket inv ON b.invoiceItemWithoutTicketID = inv.id " +
                "WHERE b.invoiceItemWithoutTicketID IS NOT NULL AND inv.date BETWEEN ? AND ?";

        try(PreparedStatement stmt = dbCon.prepareStatement(sql2)) {
            stmt.setDate(1, new java.sql.Date(from.getTime()));
            stmt.setDate(2, new java.sql.Date(to.getTime()));
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Item item = new Item(rs.getInt("id"), rs.getString("name"), rs.getFloat("unitPrice"), rs.getInt("totalQty"), rs.getFloat("totalRevenue"));
                    item.setNgay(rs.getString("date"));
                    saleDetail.add(item);

                }
            }
        }
        return saleDetail;
    }
}
