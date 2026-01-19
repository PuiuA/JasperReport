package com.company;

import net.sf.dynamicreports.jasper.builder.JasperReportBuilder;
import net.sf.dynamicreports.report.base.expression.AbstractSimpleExpression;
import net.sf.dynamicreports.report.builder.DynamicReports;
import net.sf.dynamicreports.report.builder.chart.BarChartBuilder;
import net.sf.dynamicreports.report.builder.column.TextColumnBuilder;
import net.sf.dynamicreports.report.definition.ReportParameters;
import net.sf.dynamicreports.report.exception.DRException;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.data.JRXmlDataSource;


import static net.sf.dynamicreports.report.builder.DynamicReports.*;

public class ReportBarChart {
    public ReportBarChart() throws JRException {
        build();
    }
    private void build() throws JRException {
        JRXmlDataSource dataSource = new JRXmlDataSource(getClass()
                .getResourceAsStream("/MyDataBase.xml"),"/Year-2021/holydays");
        JasperReportBuilder report = DynamicReports.report();

        TextColumnBuilder<String> country = col.column("Country","COUNTRY", String.class);

        BarChartBuilder barchart = cht.barChart()
                .setTitle("Holydays Report")
                .setCategory(new MonthExpression())
                .series(
                        cht.serie(new NameExpression()).setSeries(country)
                )
                .setCategoryAxisFormat(
                        cht.axisFormat().setLabel("Country")
                ).setShowValues(true);
        try{
            report
                    .setDataSource(dataSource)
                    .pageHeader(
                            cmp.horizontalList(
                                    cmp.text("Holidays").setStyle(stl.style()
                                            .setFontSize(20)
                                            .bold()
                                            .setTopPadding(70)),
                                    cmp.image(getClass().getResource("/cedacri.png"))))
                    .fields(
                            field("DATE",String.class),
                            field("COUNTRY",String.class),
                            field("NAME",String.class)
                    )
                    .summary(barchart)
                    .show();
        }catch (DRException e){
            throw new RuntimeException(e.getMessage());
        }

    }
    private static class NameExpression extends AbstractSimpleExpression<Integer> {
        @Override
        public Integer evaluate(ReportParameters reportParameters){
            return 1;
        }
    }
    private static class MonthExpression extends AbstractSimpleExpression<String> {
        @Override
        public String evaluate(ReportParameters reportParameters) {
            String date = reportParameters.getValue("DATE");
            String month = date.substring(3, 5);
            return switch (month) {
                case "01"->"January";
                case "02"->"February";
                case "03"->"March";
                case "04"->"April";
                case "05"->"May";
                case "06"->"June";
                case "07"->"July";
                case "08"->"August";
                case "09"->"September";
                case "10"->"October";
                case "11"->"November";
                case "12" ->"December";
                default -> null;
            };
        }
    }
}
