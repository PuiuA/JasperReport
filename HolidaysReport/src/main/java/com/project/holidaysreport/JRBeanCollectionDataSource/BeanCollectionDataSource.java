package com.project.holidaysreport.JRBeanCollectionDataSource;

import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class BeanCollectionDataSource {
    public static void BeanCollection () throws JRException {
        String filePath = "C:\\Users\\crme291\\IdeaProjects\\holidaysreport\\src\\main\\resources\\templates\\holidaysreport-javabean.jrxml";
        JasperReport jasperReport = JasperCompileManager.compileReport(filePath);

        List<Holiday> holidays = List.of(
                new Holiday("Italia","01/01/2021","Capodanno"),
                new Holiday("Italia","06/01/2021","Epifania"),
                new Holiday("Italia","04/04/2021","Pasqua"),
                new Holiday("Moldavia","01/01/2021","Anul Nou"),
                new Holiday("Moldavia","07/01/2021","Craciun"),
                new Holiday("Moldavia","08/01/2021","A doua zi de Craciun")
                );
        JRBeanCollectionDataSource ds = new JRBeanCollectionDataSource(holidays);

        Map<String, Object> parameters = new HashMap<String, Object>();
        parameters.put("holidaysDataBeanCollection", ds);

        JasperPrint print = JasperFillManager.fillReport(jasperReport, parameters, new JREmptyDataSource());

        JasperExportManager.exportReportToPdfFile(print, "C:\\Users\\crme291\\IdeaProjects\\holidaysreport\\src\\main\\resources\\static\\holidaysreport-javabean.pdf");
        System.out.println("Generated PDF file");
    }
    public static void main(String[] args) throws JRException {
        String filePath = "C:\\Users\\crme291\\IdeaProjects\\holidaysreport\\src\\main\\resources\\templates\\holidaysreport2.jrxml";
        JasperReport jasperReport = JasperCompileManager.compileReport(filePath);

        List<Holiday> holidays = List.of(
                new Holiday("Italia","01/01/2021","Capodanno"),
                new Holiday("Italia","06/01/2021","Epifania"),
                new Holiday("Italia","04/04/2021","Pasqua"),
                new Holiday("Moldavia","01/01/2021","Anul Nou"),
                new Holiday("Moldavia","07/01/2021","Craciun"),
                new Holiday("Moldavia","08/01/2021","A doua zi de Craciun")
        );
        JRBeanCollectionDataSource ds = new JRBeanCollectionDataSource(holidays);

        Map<String, Object> parameters = new HashMap<String, Object>();
        parameters.put("REPORT_DATA_SOURCE", ds);

        JasperPrint print = JasperFillManager.fillReport(jasperReport, parameters, ds);

        JasperExportManager.exportReportToPdfFile(print, "C:\\Users\\crme291\\IdeaProjects\\holidaysreport\\src\\main\\resources\\static\\holidaysreport-javabean.pdf");
        System.out.println("Generated PDF file with JRBeanCollectionDataSource");
    }

}
