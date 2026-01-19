package com.company;

import net.sf.dynamicreports.report.builder.column.TextColumnBuilder;
import net.sf.dynamicreports.report.builder.style.StyleBuilder;
import net.sf.dynamicreports.report.constant.VerticalTextAlignment;
import net.sf.dynamicreports.report.exception.DRException;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.data.JRXmlDataSource;

import java.awt.*;

import static net.sf.dynamicreports.report.builder.DynamicReports.*;

public class ReportTable {
    public ReportTable() throws JRException {
        build();
    }
    private void build() throws JRException {
        JRXmlDataSource dataSource = new JRXmlDataSource(getClass().getResourceAsStream("/MyDataBase.xml"),"/Year-2021/holydays");
        StyleBuilder columnStyle = stl.style()
                .setBorder(stl.pen().setLineWidth(1.2f))
                .setPadding(stl.padding(4))
                .setVerticalTextAlignment(VerticalTextAlignment.MIDDLE);
        StyleBuilder columnTitleStyle = stl.style(columnStyle).setPadding(stl.padding(8))
                .bold().setFontSize(10).setBackgroundColor(Color.LIGHT_GRAY);
        TextColumnBuilder<String> column1 = col.column("country","COUNTRY", type.stringType()).setWidth(45);
        TextColumnBuilder<String> column2 = col.column("name", "NAME", type.stringType());
        TextColumnBuilder<String> column3 = col.column("date","DATE",type.stringType());
        try{
            report()
                    .pageHeader(
                            cmp.horizontalList(
                                    cmp.text("Holidays").setStyle(stl.style().setFontSize(20).bold().setTopPadding(70)),
                                    cmp.image(getClass().getResource("/cedacri.png"))))
                    .columns(column1, column2, column3)
                    .setColumnStyle(columnStyle)
                    .setColumnTitleStyle(columnTitleStyle)
                    .setDataSource(dataSource)
                    .sortBy(column3,column2,column1)
                    .show();
        } catch (DRException e) {
            throw new RuntimeException(e);
        }
    }
}
