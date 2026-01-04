package com.pluralsight;

import com.pluralsight.Model.Product;
import com.pluralsight.Model.Supplier;

import javax.sql.DataSource;
import javax.xml.transform.Result;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
//import java.util.function.Supplier;


public class NorthwindDataManager {

    private DataSource dataSource;

    public NorthwindDataManager(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    //  in real world java you are supposed to do this instead of a void method
    public List<Supplier> getAllSuppliers(){


        List<Supplier> suppliers = new ArrayList<>();

        String query = "select supplierid, companyname, contactname, contacttitle from suppliers";

        try(Connection connection = dataSource.getConnection();
        PreparedStatement statement = connection.prepareStatement(query);
        ResultSet resultSet = statement.executeQuery()){

            while(resultSet.next()){
                int supplierid = resultSet.getInt("supplierid");
                String companyname = resultSet.getString("companyname");
                String contactname = resultSet.getString("contactname");

                Supplier supplier = new Supplier(supplierid, companyname, contactname);

                suppliers.add(supplier);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return suppliers;
    }

    public List<Product> getAllProduct(){

        List<Product> products = new ArrayList<>();

        String query = "select productid, productname, unitprice, unitsinstock from products";

        try(Connection connection = dataSource.getConnection();
        PreparedStatement statement = connection.prepareStatement(query);
        ResultSet resultSet = statement.executeQuery()){

            while (resultSet.next()){
                int productid = resultSet.getInt("productid");
                String productname = resultSet.getString("productname");
                int unitprice = resultSet.getInt("unitprice");
                String unitsinstock = resultSet.getString("unitsinstock");

                Product product = new Product(productid, productname, unitprice, unitsinstock);
                products.add(product);

            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return products;

    }

    public List<Product> getProductsInPriceRange(float min, float max){

        return null;
    }
}
