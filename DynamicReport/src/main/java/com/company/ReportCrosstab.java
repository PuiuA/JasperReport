package com.company;

import net.sf.dynamicreports.jasper.builder.JasperReportBuilder;
import net.sf.dynamicreports.report.base.expression.AbstractSimpleExpression;
import net.sf.dynamicreports.report.builder.DynamicReports;
import net.sf.dynamicreports.report.builder.crosstab.CrosstabBuilder;

import net.sf.dynamicreports.report.builder.crosstab.CrosstabColumnGroupBuilder;
import net.sf.dynamicreports.report.builder.crosstab.CrosstabMeasureBuilder;
import net.sf.dynamicreports.report.builder.crosstab.CrosstabRowGroupBuilder;
import net.sf.dynamicreports.report.builder.style.StyleBuilder;
import net.sf.dynamicreports.report.constant.Calculation;
import net.sf.dynamicreports.report.constant.HorizontalTextAlignment;
import net.sf.dynamicreports.report.constant.OrderType;
import net.sf.dynamicreports.report.definition.ReportParameters;
import net.sf.dynamicreports.report.exception.DRException;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.data.JRXmlDataSource;

import static net.sf.dynamicreports.report.builder.DynamicReports.*;

public class ReportCrosstab  {
    public ReportCrosstab() throws JRException{
        build();
    }

    private void build() throws JRException {
        JRXmlDataSource dataSource = new JRXmlDataSource(getClass().getResourceAsStream("/MyDataBase.xml"),"/Year-2021/holydays");
        JasperReportBuilder report = DynamicReports.report();
        StyleBuilder borderWithAlignStyle = stl.style()
                .setHorizontalTextAlignment(HorizontalTextAlignment.CENTER)
                .setBorder(stl.penThin());

        CrosstabRowGroupBuilder<String> rowGroup = ctab.rowGroup(new CountryExpression())
                .setHeaderStyle(stl.style(borderWithAlignStyle));
        CrosstabRowGroupBuilder<String> rowGroupSecond = ctab.rowGroup(new CountryExpression())
                .setHeaderStyle(stl.style().setHorizontalTextAlignment(HorizontalTextAlignment.CENTER));

        CrosstabColumnGroupBuilder<Integer> columnGroup = ctab.columnGroup(new DateExpression())
                .setHeaderStyle(stl.style(borderWithAlignStyle))
                .setOrderType(OrderType.ASCENDING);
        CrosstabColumnGroupBuilder<Integer> columnGroupSecond = ctab.columnGroup(new DateExpression())
                .setHeaderStyle(stl.style().setHorizontalTextAlignment(HorizontalTextAlignment.CENTER))
                .setOrderType(OrderType.ASCENDING);

        CrosstabMeasureBuilder<Object> measure = ctab.measure("","NAME",String.class,Calculation.COUNT)
                .setTitleStyle(stl.style().setFontSize(0))
                .setStyle(stl.style(borderWithAlignStyle).setPadding(0));
        CrosstabMeasureBuilder<Object> measureSecond =ctab.measure("","NAME",String.class,Calculation.COUNT)
                .setTitleStyle(stl.style().setFontSize(0))
                .setStyle(stl.style().setPadding(0).setHorizontalTextAlignment(HorizontalTextAlignment.CENTER));

        CrosstabBuilder crosstab = ctab.crosstab()
                .setCellWidth(30)
                .setStyle(stl.style().setBorder(stl.penThin()))
                .rowGroups(rowGroup.setHeaderWidth(50).setShowTotal(false))
                .columnGroups(columnGroup.setTotalHeaderWidth(30).setShowTotal(false))
                .measures(measure);
        CrosstabBuilder crosstab2 = ctab.crosstab()
                .setCellWidth(30)
                .rowGroups(rowGroupSecond.setHeaderWidth(50))
                .columnGroups(columnGroupSecond.setTotalHeaderWidth(30))
                .measures(measureSecond);
        try {
            report
                    .setDataSource(dataSource)
                    .fields(
                            field("DATE",String.class),
                            field("COUNTRY",String.class),
                            field("NAME",String.class)
                    )
                    .pageHeader(
                    cmp.horizontalList(
                            cmp.text("Holidays").setStyle(stl.style().setFontSize(20).bold().setTopPadding(70)),
                            cmp.image(getClass().getResource("/cedacri.png"))))

                    .summary(
                            cmp.verticalList(
                                    crosstab,crosstab2
                            ).setGap(30)
                    )
                    .show();
        }catch (DRException e){
            throw new RuntimeException(e);
        }
    }
    private static class CountryExpression extends AbstractSimpleExpression<String> {
        @Override
        public String evaluate(ReportParameters reportParameters){
            String country = reportParameters.getValue("COUNTRY");
            return country.equals("Italia")?"ITA":"MDA";
        }
    }

    private static class DateExpression extends AbstractSimpleExpression<Integer> {
        @Override
        public Integer evaluate(ReportParameters reportParameters){
            String date = reportParameters.getValue("DATE");
            String month = date.substring(3,5);
            return Integer.valueOf(month);
        }
    }

}
