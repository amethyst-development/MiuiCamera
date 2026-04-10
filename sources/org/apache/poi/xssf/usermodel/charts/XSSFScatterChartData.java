package org.apache.poi.xssf.usermodel.charts;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.apache.poi.ss.usermodel.Chart;
import org.apache.poi.ss.usermodel.charts.ChartAxis;
import org.apache.poi.ss.usermodel.charts.ChartDataSource;
import org.apache.poi.ss.usermodel.charts.ScatterChartData;
import org.apache.poi.ss.usermodel.charts.ScatterChartSerie;
import org.apache.poi.xssf.usermodel.XSSFChart;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTScatterChart;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTScatterSer;
import org.openxmlformats.schemas.drawingml.x2006.chart.STScatterStyle;

/* JADX INFO: loaded from: classes7.dex */
public class XSSFScatterChartData implements ScatterChartData {
    private List<Serie> series = new ArrayList();

    public static class Serie implements ScatterChartSerie {

        /* JADX INFO: renamed from: id, reason: collision with root package name */
        private int f27294id;
        private int order;
        private ChartDataSource<?> xs;
        private ChartDataSource<? extends Number> ys;

        public Serie(int i10, int i11, ChartDataSource<?> chartDataSource, ChartDataSource<? extends Number> chartDataSource2) {
            this.f27294id = i10;
            this.order = i11;
            this.xs = chartDataSource;
            this.ys = chartDataSource2;
        }

        public void addToChart(CTScatterChart cTScatterChart) {
            CTScatterSer cTScatterSerAddNewSer = cTScatterChart.addNewSer();
            cTScatterSerAddNewSer.addNewIdx().setVal(this.f27294id);
            cTScatterSerAddNewSer.addNewOrder().setVal(this.order);
            XSSFChartUtil.buildAxDataSource(cTScatterSerAddNewSer.addNewXVal(), this.xs);
            XSSFChartUtil.buildNumDataSource(cTScatterSerAddNewSer.addNewYVal(), this.ys);
        }

        @Override // org.apache.poi.ss.usermodel.charts.ScatterChartSerie
        public ChartDataSource<?> getXValues() {
            return this.xs;
        }

        @Override // org.apache.poi.ss.usermodel.charts.ScatterChartSerie
        public ChartDataSource<? extends Number> getYValues() {
            return this.ys;
        }
    }

    private void addStyle(CTScatterChart cTScatterChart) {
        cTScatterChart.addNewScatterStyle().setVal(STScatterStyle.LINE_MARKER);
    }

    @Override // org.apache.poi.ss.usermodel.charts.ScatterChartData
    public ScatterChartSerie addSerie(ChartDataSource<?> chartDataSource, ChartDataSource<? extends Number> chartDataSource2) {
        if (!chartDataSource2.isNumeric()) {
            throw new IllegalArgumentException("Y axis data source must be numeric.");
        }
        int size = this.series.size();
        Serie serie = new Serie(size, size, chartDataSource, chartDataSource2);
        this.series.add(serie);
        return serie;
    }

    @Override // org.apache.poi.ss.usermodel.charts.ChartData
    public void fillChart(Chart chart, ChartAxis... chartAxisArr) {
        if (!(chart instanceof XSSFChart)) {
            throw new IllegalArgumentException("Chart must be instance of XSSFChart");
        }
        CTScatterChart cTScatterChartAddNewScatterChart = ((XSSFChart) chart).getCTChart().getPlotArea().addNewScatterChart();
        addStyle(cTScatterChartAddNewScatterChart);
        Iterator<Serie> it = this.series.iterator();
        while (it.hasNext()) {
            it.next().addToChart(cTScatterChartAddNewScatterChart);
        }
        for (ChartAxis chartAxis : chartAxisArr) {
            cTScatterChartAddNewScatterChart.addNewAxId().setVal(chartAxis.getId());
        }
    }

    @Override // org.apache.poi.ss.usermodel.charts.ScatterChartData
    public List<? extends Serie> getSeries() {
        return this.series;
    }
}
