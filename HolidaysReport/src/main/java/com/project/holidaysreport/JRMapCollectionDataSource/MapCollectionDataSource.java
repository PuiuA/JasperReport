package com.project.holidaysreport.JRMapCollectionDataSource;

import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.data.JRMapCollectionDataSource;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MapCollectionDataSource {
    public static void MapCollection() throws JRException {
        String filePath = "C:\\Users\\crme291\\IdeaProjects\\holidaysreport\\src\\main\\resources\\templates\\holidaysreport2.jrxml";
        JasperReport jasperReport = JasperCompileManager.compileReport(filePath);
        List<Map<String,?>> holidays = new ArrayList<>();
        Map<String,Object> row1 = new HashMap<>();
        row1.put("country","Italia");
        row1.put("name","Capodanno");
        row1.put("date","01/01/2021");
        Map<String,Object> row2 = new HashMap<>();
        row2.put("country","Italia");
        row2.put("name","Epifania");
        row2.put("date","06/01/2021");
        Map<String,Object> row3 = new HashMap<>();
        row3.put("country","Italia");
        row3.put("name","Pasqua");
        row3.put("date","05/04/2021");
        holidays.add(row1);
        holidays.add(row2);
        holidays.add(row3);

        JRMapCollectionDataSource ds = new JRMapCollectionDataSource(holidays);

        Map<String, Object> parameters = new HashMap<>();
        parameters.put("REPORT_DATA_SOURCE", ds);

        JasperPrint print = JasperFillManager.fillReport(jasperReport, parameters, new JREmptyDataSource());

        JasperExportManager.exportReportToPdfFile(print, "C:\\Users\\crme291\\IdeaProjects\\holidaysreport\\src\\main\\resources\\static\\holidaysreport-map.pdf");
        System.out.println("Generated PDF file with JRMapCollectionDataSource");
    }
    public static void main(String[] args) throws JRException {
        String filePath = "C:\\Users\\crme291\\IdeaProjects\\holidaysreport\\src\\main\\resources\\templates\\holidaysreport2.jrxml";
        JasperReport jasperReport = JasperCompileManager.compileReport(filePath);
         List<Map<String,?>> holidays = new ArrayList<>();
         Map<String,Object> row1 = new HashMap<>();
         row1.put("country","Italia");
         row1.put("name","Capodanno");
         row1.put("date","01/01/2021");
         Map<String,Object> row2 = new HashMap<>();
         row2.put("country","Italia");
         row2.put("name","Epifania");
         row2.put("date","06/01/2021");
         Map<String,Object> row3 = new HashMap<>();
         row3.put("country","Italia");
         row3.put("name","Pasqua");
         row3.put("date","05/04/2021");
         holidays.add(row1);
         holidays.add(row2);
         holidays.add(row3);

         JRMapCollectionDataSource ds = new JRMapCollectionDataSource(holidays);

        Map<String, Object> parameters = new HashMap<>();
        parameters.put("REPORT_DATA_SOURCE", ds);

        JasperPrint print = JasperFillManager.fillReport(jasperReport, parameters, new JREmptyDataSource());

        JasperExportManager.exportReportToPdfFile(print, "C:\\Users\\crme291\\IdeaProjects\\holidaysreport\\src\\main\\resources\\static\\holidaysreport-map.pdf");
        System.out.println("Generated PDF file with JRMapCollectionDataSource");
    }
}
