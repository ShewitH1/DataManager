package com.pluralsight.Model;

public class Supplier {

    private int supplierid;
    private String companyname;
    private String contactname;

    public Supplier(int supplierid, String companyname, String contactname) {
        this.supplierid = supplierid;
        this.companyname = companyname;
        this.contactname = contactname;
    }

    public int getSupplierid() {
        return supplierid;
    }

    public void setSupplierid(int supplierid) {
        this.supplierid = supplierid;
    }

    public String getCompanyname() {
        return companyname;
    }

    public void setCompanyname(String companyname) {
        this.companyname = companyname;
    }

    public String getContactname() {
        return contactname;
    }

    public void setContactname(String contactname) {
        this.contactname = contactname;
    }

    @Override
    public String toString() {
        return "Supplier{" +
                "supplierid=" + supplierid +
                ", companyname='" + companyname + '\'' +
                ", contactname='" + contactname + '\'' +
                '}';
    }
}
