package com.pluralsight;

import com.pluralsight.DAO.ProductDao;
import org.apache.commons.dbcp2.BasicDataSource;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    private static String database = "northwind";
    private static String URL = "jdbc:mysql://localhost:3306/" + database;

    public static void main(String[] args) {
        BasicDataSource dataSource = new BasicDataSource();
        NorthwindDataManager dataManager = new NorthwindDataManager(dataSource);
        ProductDao productDao = new ProductDao(dataSource);


        //get username and password
        String username = args[0];
        String password = args[1];


        //configure datasource and set username, url, password
        dataSource.setUrl(URL);
        dataSource.setUsername(username);
        dataSource.setPassword(password);


        //call the method
        System.out.println(dataManager.getAllProduct());
        System.out.println();
        System.out.println("-----------------------------");
        System.out.println(dataManager.getAllSuppliers());

        System.out.println("-----------------------------");
        //productDao.deleteRecord();

    }
}