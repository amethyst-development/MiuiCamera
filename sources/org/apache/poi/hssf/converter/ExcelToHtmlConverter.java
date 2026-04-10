package org.apache.poi.hssf.converter;

import A3.H2;
import androidx.constraintlayout.core.a;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.io.File;
import java.io.FileWriter;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import org.apache.poi.hpsf.SummaryInformation;
import org.apache.poi.hssf.usermodel.HSSFCell;
import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFFont;
import org.apache.poi.hssf.usermodel.HSSFRichTextString;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.hwpf.converter.HtmlDocumentFacade;
import org.apache.poi.ss.formula.eval.ErrorEval;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.util.POILogFactory;
import org.apache.poi.util.POILogger;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes7.dex */
public class ExcelToHtmlConverter extends AbstractExcelConverter {
    private static final POILogger logger = POILogFactory.getLogger(ExcelToHtmlConverter.class);
    private final HtmlDocumentFacade htmlDocumentFacade;
    private String cssClassContainerCell = null;
    private String cssClassContainerDiv = null;
    private String cssClassPrefixCell = "c";
    private String cssClassPrefixDiv = "d";
    private String cssClassPrefixRow = "r";
    private String cssClassPrefixTable = "t";
    private Map<Short, String> excelStyleToClass = new LinkedHashMap();
    private boolean useDivsToSpan = false;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ExcelToHtmlConverter(Document document) {
        this.htmlDocumentFacade = new HtmlDocumentFacade(document);
    }

    private void buildStyle_border(HSSFWorkbook hSSFWorkbook, StringBuilder sb2, String str, short s9, short s10) {
        if (s9 == 0) {
            return;
        }
        StringBuilder sb3 = new StringBuilder();
        sb3.append(AbstractExcelUtils.getBorderWidth(s9));
        sb3.append(' ');
        sb3.append(AbstractExcelUtils.getBorderStyle(s9));
        HSSFColor color = hSSFWorkbook.getCustomPalette().getColor(s10);
        if (color != null) {
            sb3.append(' ');
            sb3.append(AbstractExcelUtils.getColor(color));
        }
        sb2.append("border-" + str + ":" + ((Object) sb3) + ";");
    }

    public static void main(String[] strArr) {
        if (strArr.length < 2) {
            System.err.println("Usage: ExcelToHtmlConverter <inputFile.xls> <saveTo.html>");
            return;
        }
        PrintStream printStream = System.out;
        printStream.println("Converting " + strArr[0]);
        printStream.println("Saving output to " + strArr[1]);
        try {
            Document documentProcess = process(new File(strArr[0]));
            FileWriter fileWriter = new FileWriter(strArr[1]);
            DOMSource dOMSource = new DOMSource(documentProcess);
            StreamResult streamResult = new StreamResult(fileWriter);
            Transformer transformerNewTransformer = TransformerFactory.newInstance().newTransformer();
            transformerNewTransformer.setOutputProperty(OutputKeys.ENCODING, "UTF-8");
            transformerNewTransformer.setOutputProperty(OutputKeys.INDENT, "no");
            transformerNewTransformer.setOutputProperty("method", "html");
            transformerNewTransformer.transform(dOMSource, streamResult);
            fileWriter.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static Document process(File file) throws Exception {
        HSSFWorkbook hSSFWorkbookLoadXls = AbstractExcelUtils.loadXls(file);
        ExcelToHtmlConverter excelToHtmlConverter = new ExcelToHtmlConverter(DocumentBuilderFactory.newInstance().newDocumentBuilder().newDocument());
        excelToHtmlConverter.processWorkbook(hSSFWorkbookLoadXls);
        return excelToHtmlConverter.getDocument();
    }

    public String buildStyle(HSSFWorkbook hSSFWorkbook, HSSFCellStyle hSSFCellStyle) {
        StringBuilder sbG = a.g("white-space:pre-wrap;");
        ExcelToHtmlUtils.appendAlign(sbG, hSSFCellStyle.getAlignment());
        if (hSSFCellStyle.getFillPattern() != 0) {
            if (hSSFCellStyle.getFillPattern() == 1) {
                HSSFColor fillForegroundColorColor = hSSFCellStyle.getFillForegroundColorColor();
                if (fillForegroundColorColor != null) {
                    sbG.append("background-color:" + AbstractExcelUtils.getColor(fillForegroundColorColor) + ";");
                }
            } else {
                HSSFColor fillBackgroundColorColor = hSSFCellStyle.getFillBackgroundColorColor();
                if (fillBackgroundColorColor != null) {
                    sbG.append("background-color:" + AbstractExcelUtils.getColor(fillBackgroundColorColor) + ";");
                }
            }
        }
        buildStyle_border(hSSFWorkbook, sbG, "top", hSSFCellStyle.getBorderTop(), hSSFCellStyle.getTopBorderColor());
        buildStyle_border(hSSFWorkbook, sbG, TtmlNode.RIGHT, hSSFCellStyle.getBorderRight(), hSSFCellStyle.getRightBorderColor());
        buildStyle_border(hSSFWorkbook, sbG, "bottom", hSSFCellStyle.getBorderBottom(), hSSFCellStyle.getBottomBorderColor());
        buildStyle_border(hSSFWorkbook, sbG, TtmlNode.LEFT, hSSFCellStyle.getBorderLeft(), hSSFCellStyle.getLeftBorderColor());
        buildStyle_font(hSSFWorkbook, sbG, hSSFCellStyle.getFont(hSSFWorkbook));
        return sbG.toString();
    }

    public void buildStyle_font(HSSFWorkbook hSSFWorkbook, StringBuilder sb2, HSSFFont hSSFFont) {
        if (hSSFFont.getBoldweight() == 700) {
            sb2.append("font-weight:bold;");
        }
        HSSFColor color = hSSFWorkbook.getCustomPalette().getColor(hSSFFont.getColor());
        if (color != null) {
            sb2.append("color: " + AbstractExcelUtils.getColor(color) + "; ");
        }
        if (hSSFFont.getFontHeightInPoints() != 0) {
            sb2.append("font-size:" + ((int) hSSFFont.getFontHeightInPoints()) + "pt;");
        }
        if (hSSFFont.getItalic()) {
            sb2.append("font-style:italic;");
        }
    }

    public String getCssClassPrefixCell() {
        return this.cssClassPrefixCell;
    }

    public String getCssClassPrefixDiv() {
        return this.cssClassPrefixDiv;
    }

    public String getCssClassPrefixRow() {
        return this.cssClassPrefixRow;
    }

    public String getCssClassPrefixTable() {
        return this.cssClassPrefixTable;
    }

    @Override // org.apache.poi.hssf.converter.AbstractExcelConverter
    public Document getDocument() {
        return this.htmlDocumentFacade.getDocument();
    }

    public String getStyleClassName(HSSFWorkbook hSSFWorkbook, HSSFCellStyle hSSFCellStyle) {
        Short shValueOf = Short.valueOf(hSSFCellStyle.getIndex());
        String str = this.excelStyleToClass.get(shValueOf);
        if (str != null) {
            return str;
        }
        String orCreateCssClass = this.htmlDocumentFacade.getOrCreateCssClass(this.cssClassPrefixCell, buildStyle(hSSFWorkbook, hSSFCellStyle));
        this.excelStyleToClass.put(shValueOf, orCreateCssClass);
        return orCreateCssClass;
    }

    public boolean isUseDivsToSpan() {
        return this.useDivsToSpan;
    }

    public boolean processCell(HSSFCell hSSFCell, Element element, int i10, int i11, float f10) {
        String cellValue;
        HSSFCellStyle cellStyle = hSSFCell.getCellStyle();
        int cellType = hSSFCell.getCellType();
        if (cellType == 0) {
            cellValue = this._formatter.formatCellValue(hSSFCell);
        } else if (cellType != 1) {
            cellValue = "";
            if (cellType == 2) {
                int cachedFormulaResultType = hSSFCell.getCachedFormulaResultType();
                if (cachedFormulaResultType == 0) {
                    cellValue = cellStyle == null ? String.valueOf(hSSFCell.getNumericCellValue()) : this._formatter.formatRawCellContents(hSSFCell.getNumericCellValue(), cellStyle.getDataFormat(), cellStyle.getDataFormatString());
                } else if (cachedFormulaResultType == 1) {
                    HSSFRichTextString richStringCellValue = hSSFCell.getRichStringCellValue();
                    if (richStringCellValue != null && richStringCellValue.length() > 0) {
                        cellValue = richStringCellValue.toString();
                    }
                } else if (cachedFormulaResultType == 4) {
                    cellValue = String.valueOf(hSSFCell.getBooleanCellValue());
                } else if (cachedFormulaResultType != 5) {
                    logger.log(5, "Unexpected cell cachedFormulaResultType (" + hSSFCell.getCachedFormulaResultType() + ")");
                } else {
                    cellValue = ErrorEval.getText(hSSFCell.getErrorCellValue());
                }
            } else if (cellType != 3) {
                if (cellType == 4) {
                    cellValue = String.valueOf(hSSFCell.getBooleanCellValue());
                } else {
                    if (cellType != 5) {
                        logger.log(5, "Unexpected cell type (" + hSSFCell.getCellType() + ")");
                        return true;
                    }
                    cellValue = ErrorEval.getText(hSSFCell.getErrorCellValue());
                }
            }
        } else {
            cellValue = hSSFCell.getRichStringCellValue().getString();
        }
        boolean zIsEmpty = AbstractExcelUtils.isEmpty(cellValue);
        boolean z4 = (zIsEmpty || !isUseDivsToSpan() || cellStyle.getWrapText()) ? false : true;
        short index = cellStyle.getIndex();
        if (index != 0) {
            String styleClassName = getStyleClassName(hSSFCell.getRow().getSheet().getWorkbook(), cellStyle);
            if (z4) {
                StringBuilder sbI = H2.i(styleClassName, " ");
                sbI.append(this.cssClassContainerCell);
                element.setAttribute("class", sbI.toString());
            } else {
                element.setAttribute("class", styleClassName);
            }
            if (zIsEmpty) {
                cellValue = " ";
            }
        }
        if (isOutputLeadingSpacesAsNonBreaking() && cellValue.startsWith(" ")) {
            StringBuilder sb2 = new StringBuilder();
            for (int i12 = 0; i12 < cellValue.length() && cellValue.charAt(i12) == ' '; i12++) {
                sb2.append((char) 160);
            }
            if (cellValue.length() != sb2.length()) {
                sb2.append(cellValue.substring(sb2.length()));
            }
            cellValue = sb2.toString();
        }
        Node nodeCreateText = this.htmlDocumentFacade.createText(cellValue);
        if (z4) {
            Element elementCreateBlock = this.htmlDocumentFacade.createBlock();
            elementCreateBlock.setAttribute("class", this.cssClassContainerDiv);
            Element elementCreateBlock2 = this.htmlDocumentFacade.createBlock();
            StringBuilder sb3 = new StringBuilder();
            sb3.append("position:absolute;min-width:");
            sb3.append(i10);
            sb3.append("px;");
            if (i11 != Integer.MAX_VALUE) {
                sb3.append("max-width:");
                sb3.append(i11);
                sb3.append("px;");
            }
            sb3.append("overflow:hidden;max-height:");
            sb3.append(f10);
            sb3.append("pt;white-space:nowrap;");
            ExcelToHtmlUtils.appendAlign(sb3, cellStyle.getAlignment());
            this.htmlDocumentFacade.addStyleClass(elementCreateBlock, this.cssClassPrefixDiv, sb3.toString());
            elementCreateBlock2.appendChild(nodeCreateText);
            elementCreateBlock.appendChild(elementCreateBlock2);
            element.appendChild(elementCreateBlock);
        } else {
            element.appendChild(nodeCreateText);
        }
        return AbstractExcelUtils.isEmpty(cellValue) && index == 0;
    }

    public void processColumnHeaders(HSSFSheet hSSFSheet, int i10, Element element) {
        Element elementCreateTableHeader = this.htmlDocumentFacade.createTableHeader();
        element.appendChild(elementCreateTableHeader);
        Element elementCreateTableRow = this.htmlDocumentFacade.createTableRow();
        if (isOutputRowNumbers()) {
            elementCreateTableRow.appendChild(this.htmlDocumentFacade.createTableHeaderCell());
        }
        for (int i11 = 0; i11 < i10; i11++) {
            if (isOutputHiddenColumns() || !hSSFSheet.isColumnHidden(i11)) {
                Element elementCreateTableHeaderCell = this.htmlDocumentFacade.createTableHeaderCell();
                elementCreateTableHeaderCell.appendChild(this.htmlDocumentFacade.createText(getColumnName(i11)));
                elementCreateTableRow.appendChild(elementCreateTableHeaderCell);
            }
        }
        elementCreateTableHeader.appendChild(elementCreateTableRow);
    }

    public void processColumnWidths(HSSFSheet hSSFSheet, int i10, Element element) {
        Node nodeCreateTableColumnGroup = this.htmlDocumentFacade.createTableColumnGroup();
        if (isOutputRowNumbers()) {
            nodeCreateTableColumnGroup.appendChild(this.htmlDocumentFacade.createTableColumn());
        }
        for (int i11 = 0; i11 < i10; i11++) {
            if (isOutputHiddenColumns() || !hSSFSheet.isColumnHidden(i11)) {
                Element elementCreateTableColumn = this.htmlDocumentFacade.createTableColumn();
                elementCreateTableColumn.setAttribute("width", String.valueOf(AbstractExcelConverter.getColumnWidth(hSSFSheet, i11)));
                nodeCreateTableColumnGroup.appendChild(elementCreateTableColumn);
            }
        }
        element.appendChild(nodeCreateTableColumnGroup);
    }

    public void processDocumentInformation(SummaryInformation summaryInformation) {
        if (AbstractExcelUtils.isNotEmpty(summaryInformation.getTitle())) {
            this.htmlDocumentFacade.setTitle(summaryInformation.getTitle());
        }
        if (AbstractExcelUtils.isNotEmpty(summaryInformation.getAuthor())) {
            this.htmlDocumentFacade.addAuthor(summaryInformation.getAuthor());
        }
        if (AbstractExcelUtils.isNotEmpty(summaryInformation.getKeywords())) {
            this.htmlDocumentFacade.addKeywords(summaryInformation.getKeywords());
        }
        if (AbstractExcelUtils.isNotEmpty(summaryInformation.getComments())) {
            this.htmlDocumentFacade.addDescription(summaryInformation.getComments());
        }
    }

    public int processRow(CellRangeAddress[][] cellRangeAddressArr, HSSFRow hSSFRow, Element element) {
        CellRangeAddress mergedRange;
        int i10;
        Element element2;
        ExcelToHtmlConverter excelToHtmlConverter = this;
        HSSFSheet sheet = hSSFRow.getSheet();
        short lastCellNum = hSSFRow.getLastCellNum();
        int i11 = 0;
        if (lastCellNum <= 0) {
            return 0;
        }
        ArrayList arrayList = new ArrayList(lastCellNum);
        if (isOutputRowNumbers()) {
            Element elementCreateTableHeaderCell = excelToHtmlConverter.htmlDocumentFacade.createTableHeaderCell();
            excelToHtmlConverter.processRowNumber(hSSFRow, elementCreateTableHeaderCell);
            arrayList.add(elementCreateTableHeaderCell);
        }
        int i12 = 0;
        int i13 = 0;
        while (true) {
            boolean zProcessCell = true;
            if (i12 >= lastCellNum) {
                return i13 + 1;
            }
            if ((isOutputHiddenColumns() || !sheet.isColumnHidden(i12)) && ((mergedRange = AbstractExcelUtils.getMergedRange(cellRangeAddressArr, hSSFRow.getRowNum(), i12)) == null || (mergedRange.getFirstColumn() == i12 && mergedRange.getFirstRow() == hSSFRow.getRowNum()))) {
                HSSFCell cell = hSSFRow.getCell(i12);
                if (isUseDivsToSpan()) {
                    int columnWidth = AbstractExcelConverter.getColumnWidth(sheet, i12);
                    int i14 = i12 + 1;
                    while (true) {
                        if (i14 >= lastCellNum) {
                            columnWidth = Integer.MAX_VALUE;
                            break;
                        }
                        if (isOutputHiddenColumns() || !sheet.isColumnHidden(i14)) {
                            if (hSSFRow.getCell(i14) != null && !excelToHtmlConverter.isTextEmpty(hSSFRow.getCell(i14))) {
                                break;
                            }
                            columnWidth = AbstractExcelConverter.getColumnWidth(sheet, i14) + columnWidth;
                        }
                        i14++;
                    }
                    i10 = columnWidth;
                } else {
                    i10 = i11;
                }
                Element elementCreateTableCell = excelToHtmlConverter.htmlDocumentFacade.createTableCell();
                if (mergedRange != null) {
                    if (mergedRange.getFirstColumn() != mergedRange.getLastColumn()) {
                        elementCreateTableCell.setAttribute("colspan", String.valueOf((mergedRange.getLastColumn() - mergedRange.getFirstColumn()) + 1));
                    }
                    if (mergedRange.getFirstRow() != mergedRange.getLastRow()) {
                        elementCreateTableCell.setAttribute("rowspan", String.valueOf((mergedRange.getLastRow() - mergedRange.getFirstRow()) + 1));
                    }
                }
                if (cell != null) {
                    element2 = elementCreateTableCell;
                    zProcessCell = processCell(cell, elementCreateTableCell, AbstractExcelConverter.getColumnWidth(sheet, i12), i10, hSSFRow.getHeight() / 20.0f);
                } else {
                    element2 = elementCreateTableCell;
                }
                if (zProcessCell) {
                    arrayList.add(element2);
                } else {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        element.appendChild((Element) it.next());
                    }
                    arrayList.clear();
                    element.appendChild(element2);
                    i13 = i12;
                }
            }
            i12++;
            i11 = 0;
            excelToHtmlConverter = this;
        }
    }

    public void processRowNumber(HSSFRow hSSFRow, Element element) {
        element.setAttribute("class", "rownumber");
        element.appendChild(this.htmlDocumentFacade.createText(getRowName(hSSFRow)));
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void processSheet(HSSFSheet hSSFSheet) {
        processSheetHeader(this.htmlDocumentFacade.getBody(), hSSFSheet);
        int physicalNumberOfRows = hSSFSheet.getPhysicalNumberOfRows();
        if (physicalNumberOfRows <= 0) {
            return;
        }
        Element elementCreateTable = this.htmlDocumentFacade.createTable();
        this.htmlDocumentFacade.addStyleClass(elementCreateTable, this.cssClassPrefixTable, "border-collapse:collapse;border-spacing:0;");
        Node nodeCreateTableBody = this.htmlDocumentFacade.createTableBody();
        CellRangeAddress[][] cellRangeAddressArrBuildMergedRangesMap = ExcelToHtmlUtils.buildMergedRangesMap(hSSFSheet);
        ArrayList arrayList = new ArrayList(physicalNumberOfRows);
        int iMax = 1;
        for (int firstRowNum = hSSFSheet.getFirstRowNum(); firstRowNum <= hSSFSheet.getLastRowNum(); firstRowNum++) {
            HSSFRow row = hSSFSheet.getRow(firstRowNum);
            if (row != null && (isOutputHiddenRows() || !row.getZeroHeight())) {
                Element elementCreateTableRow = this.htmlDocumentFacade.createTableRow();
                this.htmlDocumentFacade.addStyleClass(elementCreateTableRow, this.cssClassPrefixRow, "height:" + (row.getHeight() / 20.0f) + "pt;");
                int iProcessRow = processRow(cellRangeAddressArrBuildMergedRangesMap, row, elementCreateTableRow);
                if (iProcessRow == 0) {
                    arrayList.add(elementCreateTableRow);
                } else {
                    if (!arrayList.isEmpty()) {
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            nodeCreateTableBody.appendChild((Element) it.next());
                        }
                        arrayList.clear();
                    }
                    nodeCreateTableBody.appendChild(elementCreateTableRow);
                }
                iMax = Math.max(iMax, iProcessRow);
            }
        }
        processColumnWidths(hSSFSheet, iMax, elementCreateTable);
        if (isOutputColumnHeaders()) {
            processColumnHeaders(hSSFSheet, iMax, elementCreateTable);
        }
        elementCreateTable.appendChild(nodeCreateTableBody);
        this.htmlDocumentFacade.getBody().appendChild(elementCreateTable);
    }

    public void processSheetHeader(Element element, HSSFSheet hSSFSheet) {
        Element elementCreateHeader2 = this.htmlDocumentFacade.createHeader2();
        elementCreateHeader2.appendChild(this.htmlDocumentFacade.createText(hSSFSheet.getSheetName()));
        element.appendChild(elementCreateHeader2);
    }

    public void processWorkbook(HSSFWorkbook hSSFWorkbook) {
        SummaryInformation summaryInformation = hSSFWorkbook.getSummaryInformation();
        if (summaryInformation != null) {
            processDocumentInformation(summaryInformation);
        }
        if (isUseDivsToSpan()) {
            this.cssClassContainerCell = this.htmlDocumentFacade.getOrCreateCssClass(this.cssClassPrefixCell, "padding:0;margin:0;align:left;vertical-align:top;");
            this.cssClassContainerDiv = this.htmlDocumentFacade.getOrCreateCssClass(this.cssClassPrefixDiv, "position:relative;");
        }
        for (int i10 = 0; i10 < hSSFWorkbook.getNumberOfSheets(); i10++) {
            processSheet(hSSFWorkbook.getSheetAt(i10));
        }
        this.htmlDocumentFacade.updateStylesheet();
    }

    public void setCssClassPrefixCell(String str) {
        this.cssClassPrefixCell = str;
    }

    public void setCssClassPrefixDiv(String str) {
        this.cssClassPrefixDiv = str;
    }

    public void setCssClassPrefixRow(String str) {
        this.cssClassPrefixRow = str;
    }

    public void setCssClassPrefixTable(String str) {
        this.cssClassPrefixTable = str;
    }

    public void setUseDivsToSpan(boolean z4) {
        this.useDivsToSpan = z4;
    }

    public ExcelToHtmlConverter(HtmlDocumentFacade htmlDocumentFacade) {
        this.htmlDocumentFacade = htmlDocumentFacade;
    }
}
