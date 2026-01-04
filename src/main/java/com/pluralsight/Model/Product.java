package com.pluralsight.Model;

public class Product {

    private int productid;
    private String productname;
    private int unitprice;
    private String unitsinstock;

    public Product(int productid, String productname, int unitprice, String unitsinstock) {
        this.productid = productid;
        this.productname = productname;
        this.unitprice = unitprice;
        this.unitsinstock = unitsinstock;
    }

    public int getProductid() {
        return productid;
    }

    public void setProductid(int productid) {
        this.productid = productid;
    }

    public String getProductname() {
        return productname;
    }

    public void setProductname(String productname) {
        this.productname = productname;
    }

    public int getUnitprice() {
        return unitprice;
    }

    public void setUnitprice(int unitprice) {
        this.unitprice = unitprice;
    }

    public String getUnitsinstock() {
        return unitsinstock;
    }

    public void setUnitsinstock(String unitsinstock) {
        this.unitsinstock = unitsinstock;
    }

    @Override
    public String toString() {
        return String.format(
                "%-10d %30s %10d %10s %n",
                productid,
                productname,
                unitprice,
                unitsinstock
        );
    }


}


