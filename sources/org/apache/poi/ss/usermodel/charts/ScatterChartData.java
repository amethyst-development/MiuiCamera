package org.apache.poi.ss.usermodel.charts;

import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public interface ScatterChartData extends ChartData {
    ScatterChartSerie addSerie(ChartDataSource<?> chartDataSource, ChartDataSource<? extends Number> chartDataSource2);

    List<? extends ScatterChartSerie> getSeries();
}
