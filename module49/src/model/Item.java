package model;

public class Item {
    private int id;
    private String name;
    private float unitPrice;
    private int quantitySold;
    private float totalRevenue;
    private String ngay;

    public Item() {}

    public Item(int id, String name, float unitPrice, int quantitySold, float totalRevenue) {
        this.id = id;
        this.name = name;
        this.unitPrice = unitPrice;
        this.quantitySold = quantitySold;
        this.totalRevenue = totalRevenue;
        this.ngay = "";
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public float getUnitPrice() { return unitPrice; }
    public int getQuantitySold() { return quantitySold; }
    public float getTotalRevenue() { return totalRevenue; }
    public String getNgay() { return ngay; }

    public void setId(int id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setUnitPrice(float unitPrice) { this.unitPrice = unitPrice; }
    public void setQuantitySold(int quantitySold) { this.quantitySold = quantitySold; }
    public void setTotalRevenue(float totalRevenue) { this.totalRevenue = totalRevenue; }
    public void setNgay(String ngay) { this.ngay = ngay; }
}

