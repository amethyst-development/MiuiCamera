package org.openxmlformats.schemas.drawingml.x2006.chart;

import A.M;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.net.URL;
import java.util.List;
import javax.xml.stream.XMLStreamReader;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlBeans;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.openxmlformats.schemas.drawingml.x2006.main.CTShapeProperties;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes6.dex */
public interface CTPlotArea extends XmlObject {
    public static final SchemaType type = (SchemaType) M.i(CTPlotArea.class, "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707", "ctplotarea106etype");

    public static final class Factory {
        private Factory() {
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static CTPlotArea newInstance() {
            return (CTPlotArea) XmlBeans.getContextTypeLoader().newInstance(CTPlotArea.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, CTPlotArea.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static CTPlotArea parse(File file) throws XmlException, IOException {
            return (CTPlotArea) XmlBeans.getContextTypeLoader().parse(file, CTPlotArea.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static CTPlotArea newInstance(XmlOptions xmlOptions) {
            return (CTPlotArea) XmlBeans.getContextTypeLoader().newInstance(CTPlotArea.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, CTPlotArea.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static CTPlotArea parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTPlotArea) XmlBeans.getContextTypeLoader().parse(file, CTPlotArea.type, xmlOptions);
        }

        public static CTPlotArea parse(InputStream inputStream) throws XmlException, IOException {
            return (CTPlotArea) XmlBeans.getContextTypeLoader().parse(inputStream, CTPlotArea.type, (XmlOptions) null);
        }

        public static CTPlotArea parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTPlotArea) XmlBeans.getContextTypeLoader().parse(inputStream, CTPlotArea.type, xmlOptions);
        }

        public static CTPlotArea parse(Reader reader) throws XmlException, IOException {
            return (CTPlotArea) XmlBeans.getContextTypeLoader().parse(reader, CTPlotArea.type, (XmlOptions) null);
        }

        public static CTPlotArea parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTPlotArea) XmlBeans.getContextTypeLoader().parse(reader, CTPlotArea.type, xmlOptions);
        }

        public static CTPlotArea parse(String str) throws XmlException {
            return (CTPlotArea) XmlBeans.getContextTypeLoader().parse(str, CTPlotArea.type, (XmlOptions) null);
        }

        public static CTPlotArea parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (CTPlotArea) XmlBeans.getContextTypeLoader().parse(str, CTPlotArea.type, xmlOptions);
        }

        public static CTPlotArea parse(URL url) throws XmlException, IOException {
            return (CTPlotArea) XmlBeans.getContextTypeLoader().parse(url, CTPlotArea.type, (XmlOptions) null);
        }

        public static CTPlotArea parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTPlotArea) XmlBeans.getContextTypeLoader().parse(url, CTPlotArea.type, xmlOptions);
        }

        public static CTPlotArea parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTPlotArea) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, CTPlotArea.type, (XmlOptions) null);
        }

        public static CTPlotArea parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTPlotArea) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, CTPlotArea.type, xmlOptions);
        }

        public static CTPlotArea parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (CTPlotArea) XmlBeans.getContextTypeLoader().parse(xMLInputStream, CTPlotArea.type, (XmlOptions) null);
        }

        public static CTPlotArea parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (CTPlotArea) XmlBeans.getContextTypeLoader().parse(xMLInputStream, CTPlotArea.type, xmlOptions);
        }

        public static CTPlotArea parse(Node node) throws XmlException {
            return (CTPlotArea) XmlBeans.getContextTypeLoader().parse(node, CTPlotArea.type, (XmlOptions) null);
        }

        public static CTPlotArea parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTPlotArea) XmlBeans.getContextTypeLoader().parse(node, CTPlotArea.type, xmlOptions);
        }
    }

    CTArea3DChart addNewArea3DChart();

    CTAreaChart addNewAreaChart();

    CTBar3DChart addNewBar3DChart();

    CTBarChart addNewBarChart();

    CTBubbleChart addNewBubbleChart();

    CTCatAx addNewCatAx();

    CTDTable addNewDTable();

    CTDateAx addNewDateAx();

    CTDoughnutChart addNewDoughnutChart();

    CTExtensionList addNewExtLst();

    CTLayout addNewLayout();

    CTLine3DChart addNewLine3DChart();

    CTLineChart addNewLineChart();

    CTOfPieChart addNewOfPieChart();

    CTPie3DChart addNewPie3DChart();

    CTPieChart addNewPieChart();

    CTRadarChart addNewRadarChart();

    CTScatterChart addNewScatterChart();

    CTSerAx addNewSerAx();

    CTShapeProperties addNewSpPr();

    CTStockChart addNewStockChart();

    CTSurface3DChart addNewSurface3DChart();

    CTSurfaceChart addNewSurfaceChart();

    CTValAx addNewValAx();

    CTArea3DChart getArea3DChartArray(int i10);

    CTArea3DChart[] getArea3DChartArray();

    List<CTArea3DChart> getArea3DChartList();

    CTAreaChart getAreaChartArray(int i10);

    CTAreaChart[] getAreaChartArray();

    List<CTAreaChart> getAreaChartList();

    CTBar3DChart getBar3DChartArray(int i10);

    CTBar3DChart[] getBar3DChartArray();

    List<CTBar3DChart> getBar3DChartList();

    CTBarChart getBarChartArray(int i10);

    CTBarChart[] getBarChartArray();

    List<CTBarChart> getBarChartList();

    CTBubbleChart getBubbleChartArray(int i10);

    CTBubbleChart[] getBubbleChartArray();

    List<CTBubbleChart> getBubbleChartList();

    CTCatAx getCatAxArray(int i10);

    CTCatAx[] getCatAxArray();

    List<CTCatAx> getCatAxList();

    CTDTable getDTable();

    CTDateAx getDateAxArray(int i10);

    CTDateAx[] getDateAxArray();

    List<CTDateAx> getDateAxList();

    CTDoughnutChart getDoughnutChartArray(int i10);

    CTDoughnutChart[] getDoughnutChartArray();

    List<CTDoughnutChart> getDoughnutChartList();

    CTExtensionList getExtLst();

    CTLayout getLayout();

    CTLine3DChart getLine3DChartArray(int i10);

    CTLine3DChart[] getLine3DChartArray();

    List<CTLine3DChart> getLine3DChartList();

    CTLineChart getLineChartArray(int i10);

    CTLineChart[] getLineChartArray();

    List<CTLineChart> getLineChartList();

    CTOfPieChart getOfPieChartArray(int i10);

    CTOfPieChart[] getOfPieChartArray();

    List<CTOfPieChart> getOfPieChartList();

    CTPie3DChart getPie3DChartArray(int i10);

    CTPie3DChart[] getPie3DChartArray();

    List<CTPie3DChart> getPie3DChartList();

    CTPieChart getPieChartArray(int i10);

    CTPieChart[] getPieChartArray();

    List<CTPieChart> getPieChartList();

    CTRadarChart getRadarChartArray(int i10);

    CTRadarChart[] getRadarChartArray();

    List<CTRadarChart> getRadarChartList();

    CTScatterChart getScatterChartArray(int i10);

    CTScatterChart[] getScatterChartArray();

    List<CTScatterChart> getScatterChartList();

    CTSerAx getSerAxArray(int i10);

    CTSerAx[] getSerAxArray();

    List<CTSerAx> getSerAxList();

    CTShapeProperties getSpPr();

    CTStockChart getStockChartArray(int i10);

    CTStockChart[] getStockChartArray();

    List<CTStockChart> getStockChartList();

    CTSurface3DChart getSurface3DChartArray(int i10);

    CTSurface3DChart[] getSurface3DChartArray();

    List<CTSurface3DChart> getSurface3DChartList();

    CTSurfaceChart getSurfaceChartArray(int i10);

    CTSurfaceChart[] getSurfaceChartArray();

    List<CTSurfaceChart> getSurfaceChartList();

    CTValAx getValAxArray(int i10);

    CTValAx[] getValAxArray();

    List<CTValAx> getValAxList();

    CTArea3DChart insertNewArea3DChart(int i10);

    CTAreaChart insertNewAreaChart(int i10);

    CTBar3DChart insertNewBar3DChart(int i10);

    CTBarChart insertNewBarChart(int i10);

    CTBubbleChart insertNewBubbleChart(int i10);

    CTCatAx insertNewCatAx(int i10);

    CTDateAx insertNewDateAx(int i10);

    CTDoughnutChart insertNewDoughnutChart(int i10);

    CTLine3DChart insertNewLine3DChart(int i10);

    CTLineChart insertNewLineChart(int i10);

    CTOfPieChart insertNewOfPieChart(int i10);

    CTPie3DChart insertNewPie3DChart(int i10);

    CTPieChart insertNewPieChart(int i10);

    CTRadarChart insertNewRadarChart(int i10);

    CTScatterChart insertNewScatterChart(int i10);

    CTSerAx insertNewSerAx(int i10);

    CTStockChart insertNewStockChart(int i10);

    CTSurface3DChart insertNewSurface3DChart(int i10);

    CTSurfaceChart insertNewSurfaceChart(int i10);

    CTValAx insertNewValAx(int i10);

    boolean isSetDTable();

    boolean isSetExtLst();

    boolean isSetLayout();

    boolean isSetSpPr();

    void removeArea3DChart(int i10);

    void removeAreaChart(int i10);

    void removeBar3DChart(int i10);

    void removeBarChart(int i10);

    void removeBubbleChart(int i10);

    void removeCatAx(int i10);

    void removeDateAx(int i10);

    void removeDoughnutChart(int i10);

    void removeLine3DChart(int i10);

    void removeLineChart(int i10);

    void removeOfPieChart(int i10);

    void removePie3DChart(int i10);

    void removePieChart(int i10);

    void removeRadarChart(int i10);

    void removeScatterChart(int i10);

    void removeSerAx(int i10);

    void removeStockChart(int i10);

    void removeSurface3DChart(int i10);

    void removeSurfaceChart(int i10);

    void removeValAx(int i10);

    void setArea3DChartArray(int i10, CTArea3DChart cTArea3DChart);

    void setArea3DChartArray(CTArea3DChart[] cTArea3DChartArr);

    void setAreaChartArray(int i10, CTAreaChart cTAreaChart);

    void setAreaChartArray(CTAreaChart[] cTAreaChartArr);

    void setBar3DChartArray(int i10, CTBar3DChart cTBar3DChart);

    void setBar3DChartArray(CTBar3DChart[] cTBar3DChartArr);

    void setBarChartArray(int i10, CTBarChart cTBarChart);

    void setBarChartArray(CTBarChart[] cTBarChartArr);

    void setBubbleChartArray(int i10, CTBubbleChart cTBubbleChart);

    void setBubbleChartArray(CTBubbleChart[] cTBubbleChartArr);

    void setCatAxArray(int i10, CTCatAx cTCatAx);

    void setCatAxArray(CTCatAx[] cTCatAxArr);

    void setDTable(CTDTable cTDTable);

    void setDateAxArray(int i10, CTDateAx cTDateAx);

    void setDateAxArray(CTDateAx[] cTDateAxArr);

    void setDoughnutChartArray(int i10, CTDoughnutChart cTDoughnutChart);

    void setDoughnutChartArray(CTDoughnutChart[] cTDoughnutChartArr);

    void setExtLst(CTExtensionList cTExtensionList);

    void setLayout(CTLayout cTLayout);

    void setLine3DChartArray(int i10, CTLine3DChart cTLine3DChart);

    void setLine3DChartArray(CTLine3DChart[] cTLine3DChartArr);

    void setLineChartArray(int i10, CTLineChart cTLineChart);

    void setLineChartArray(CTLineChart[] cTLineChartArr);

    void setOfPieChartArray(int i10, CTOfPieChart cTOfPieChart);

    void setOfPieChartArray(CTOfPieChart[] cTOfPieChartArr);

    void setPie3DChartArray(int i10, CTPie3DChart cTPie3DChart);

    void setPie3DChartArray(CTPie3DChart[] cTPie3DChartArr);

    void setPieChartArray(int i10, CTPieChart cTPieChart);

    void setPieChartArray(CTPieChart[] cTPieChartArr);

    void setRadarChartArray(int i10, CTRadarChart cTRadarChart);

    void setRadarChartArray(CTRadarChart[] cTRadarChartArr);

    void setScatterChartArray(int i10, CTScatterChart cTScatterChart);

    void setScatterChartArray(CTScatterChart[] cTScatterChartArr);

    void setSerAxArray(int i10, CTSerAx cTSerAx);

    void setSerAxArray(CTSerAx[] cTSerAxArr);

    void setSpPr(CTShapeProperties cTShapeProperties);

    void setStockChartArray(int i10, CTStockChart cTStockChart);

    void setStockChartArray(CTStockChart[] cTStockChartArr);

    void setSurface3DChartArray(int i10, CTSurface3DChart cTSurface3DChart);

    void setSurface3DChartArray(CTSurface3DChart[] cTSurface3DChartArr);

    void setSurfaceChartArray(int i10, CTSurfaceChart cTSurfaceChart);

    void setSurfaceChartArray(CTSurfaceChart[] cTSurfaceChartArr);

    void setValAxArray(int i10, CTValAx cTValAx);

    void setValAxArray(CTValAx[] cTValAxArr);

    int sizeOfArea3DChartArray();

    int sizeOfAreaChartArray();

    int sizeOfBar3DChartArray();

    int sizeOfBarChartArray();

    int sizeOfBubbleChartArray();

    int sizeOfCatAxArray();

    int sizeOfDateAxArray();

    int sizeOfDoughnutChartArray();

    int sizeOfLine3DChartArray();

    int sizeOfLineChartArray();

    int sizeOfOfPieChartArray();

    int sizeOfPie3DChartArray();

    int sizeOfPieChartArray();

    int sizeOfRadarChartArray();

    int sizeOfScatterChartArray();

    int sizeOfSerAxArray();

    int sizeOfStockChartArray();

    int sizeOfSurface3DChartArray();

    int sizeOfSurfaceChartArray();

    int sizeOfValAxArray();

    void unsetDTable();

    void unsetExtLst();

    void unsetLayout();

    void unsetSpPr();
}
