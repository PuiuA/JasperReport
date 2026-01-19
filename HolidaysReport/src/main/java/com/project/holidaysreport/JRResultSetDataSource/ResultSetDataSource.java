package com.project.holidaysreport.JRResultSetDataSource;

import net.sf.jasperreports.engine.*;

import java.sql.*;
import java.util.HashMap;

public class ResultSetDataSource {
    public static void ResultSet() throws JRException, SQLException {
        Connection conn = DriverManager.getConnection("jdbc:h2:mem:mydb://localhost:3306/h2-console", "sa", "s");
        Statement stmt = conn.createStatement();

        String createTable ="CREATE TABLE holidays( country VARCHAR(30), date VARCHAR(30), name VARCHAR(30));";
        stmt.executeUpdate(createTable);

        stmt.execute("INSERT INTO holidays(country,date,name) VALUES " +
                "('Italia','01/01/2021','Capodanno')," +
                "('Italia','06/01/2021','Epifania')," +
                "('Moldavia','01/01/2021','Anul Nou')," +
                "('Moldavia','07/01/2021','Craciun')") ;

        ResultSet rs = stmt.executeQuery("SELECT * FROM holidays");

        String filePath = "C:\\Users\\crme291\\IdeaProjects\\holidaysreport\\src\\main\\resources\\templates\\holidaysreport2.jrxml";
        JasperReport jasperReport = JasperCompileManager.compileReport(filePath);
        JRResultSetDataSource ds = new JRResultSetDataSource(rs);
        HashMap<String,Object> parameters = new HashMap<>();
        parameters.put("REPORT_DATA_SOURCE", ds);

        JasperPrint print = JasperFillManager.fillReport(jasperReport, parameters, new JREmptyDataSource());

        JasperExportManager.exportReportToPdfFile(print, "C:\\Users\\crme291\\IdeaProjects\\holidaysreport\\src\\main\\resources\\static\\holidaysreport-resultset.pdf");
        System.out.println("Generated PDF file with JRResultSetDataSource");
    }
    public static void main(String[] args) throws SQLException, JRException, ClassNotFoundException {

        Connection conn = DriverManager.getConnection("jdbc:h2:mem:mydb://localhost:3306/h2-console", "sa", "s");
        Statement stmt = conn.createStatement();

        String createTable ="CREATE TABLE holidays( country VARCHAR(30), date VARCHAR(30), name VARCHAR(30));";
        stmt.executeUpdate(createTable);

        stmt.execute("INSERT INTO holidays(country,date,name) VALUES " +
                "('Italia','01/01/2021','Capodanno')," +
                "('Italia','06/01/2021','Epifania')," +
                "('Moldavia','01/01/2021','Anul Nou')," +
                "('Moldavia','07/01/2021','Craciun')") ;

        ResultSet rs = stmt.executeQuery("SELECT * FROM holidays");

        String filePath = "C:\\Users\\crme291\\IdeaProjects\\holidaysreport\\src\\main\\resources\\templates\\holidaysreport2.jrxml";
        JasperReport jasperReport = JasperCompileManager.compileReport(filePath);
        JRResultSetDataSource ds = new JRResultSetDataSource(rs);
        HashMap<String,Object> parameters = new HashMap<>();
        parameters.put("REPORT_DATA_SOURCE", ds);

        JasperPrint print = JasperFillManager.fillReport(jasperReport, parameters, new JREmptyDataSource());

        JasperExportManager.exportReportToPdfFile(print, "C:\\Users\\crme291\\IdeaProjects\\holidaysreport\\src\\main\\resources\\static\\holidaysreport-resultset.pdf");
        System.out.println("Generated PDF file with JRResultSetDataSource");
    }
}
