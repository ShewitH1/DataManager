package com.pluralsight.DAO;

import com.pluralsight.Model.Product;
import jdk.jfr.Category;

import javax.sql.DataSource;
import java.sql.*;
import java.util.List;

public class ProductDao {
    private  DataSource dataSource;

    // ensures a class is created with all required dependencies, making it safer, cleaner, and easier to test
    public ProductDao(DataSource dataSource) {
        this.dataSource = dataSource;
    }


    public List<Product> getAllProducts(){

        return null;
    }

    public Product getProduct(int productid){
        return null;
    }

    public Product add (Product product){

        return null;
    }

    public void update(Category category){

    }

    public void delete(int categoryId){

    }

    //CRUD EXAMPLE
    public static void insertIntoDirect(DataSource dataSource){
        String query = """
                insert into products
                (productname, unitprice, unitsinstock)
                values (?, ?, ?);
                """;

        //  don't use RESULTSET when INSERT/UPDATE/DELETE, only use for SELECT
        try(Connection connection = dataSource.getConnection();
            PreparedStatement statement = connection.prepareStatement(query);){


            statement.setString(1, "Bread");
            statement.setString(2, "2.99");
            statement.setString(3, "5");

            //execute the query
            int rows = statement.executeUpdate();

            //confirm the update
            System.out.printf("Rows updated %d\n", rows);



        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


    // CRUD example(s) again
    public void insertIntoDirect2(){

        //query
        String query = """
                insert into products (productname, unitprice, unitsinstock) values (?,?,?)
                """;

        try(Connection connection = dataSource.getConnection();
            PreparedStatement statement = connection.prepareStatement(query, Statement.RETURN_GENERATED_KEYS);
            //suppose to have resultset if this was a select query
        ){
            // fills in the '?' placeholder
            statement.setString(1, "stranger things pizza");
            statement.setString(2, "10.00");
            statement.setString(3, "20");

            System.out.println(statement.executeUpdate());

            //  Getting the result containing the primary key(s)
            try(ResultSet resultSet_key = statement.getGeneratedKeys()){
                while(resultSet_key.next()){
                    System.out.printf("%d key was added \n", resultSet_key.getLong(1));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

    }

    // follows the same process: create a datasource
    // create a preparedstatement
    // set the query parameters
    // set values for what is required to update

    public void updateRecord(){

        String query = """
                UPDATE products
                SET productname = ?
                WHERE productid = ?
                """;

        try(Connection connection = dataSource.getConnection();
        PreparedStatement statement = connection.prepareStatement(query)){

            statement.setString(1, "Hawkins Indiana 1986");
            statement.setLong(2, 83);

            int row = statement.executeUpdate();

            System.out.printf("rows updated %d\n", row);


        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    public void deleteRecord(){

        String query = """
                DELETE FROM products
                WHERE productid = ?
                """;

        try(Connection connection = dataSource.getConnection();
        PreparedStatement statement = connection.prepareStatement(query)){

            statement.setLong(1,82);
            int rows = statement.executeUpdate();

            System.out.printf("Rows delete %d\n", rows);

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }


}
