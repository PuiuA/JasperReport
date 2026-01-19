package com.project.holidaysreport;

import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.data.JRXmlDataSource;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.io.File;

@SpringBootApplication
public class HolidaysReportApplication {

	public static void main(String[] args) throws JRException {
        SpringApplication.run(HolidaysReportApplication.class, args);

//        String filePath = "C:\\Users\\crme291\\IdeaProjects\\holidaysreport\\src\\main\\resources\\templates\\holidaysreport.jrxml";
//        JasperReport report = JasperCompileManager.compileReport(filePath);
//        JasperPrint print = JasperFillManager.fillReport(report,null,new JRXmlDataSource(new File("C:\\Users\\crme291\\Downloads\\MyDataBase.xml"),"/Year-2021/holydays"));
//        JasperExportManager.exportReportToPdfFile(print,"C:\\Users\\crme291\\IdeaProjects\\holidaysreport\\src\\main\\resources\\static\\holidaysreport.pdf");
//        System.out.println("Generated JasperReport successfully");
    }

}
