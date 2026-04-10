package org.apache.poi.hssf.converter;

import A.C0644w3;
import A.N2;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.io.File;
import java.io.FileWriter;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Iterator;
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
import org.apache.poi.hwpf.converter.FoDocumentFacade;
import org.apache.poi.hwpf.converter.FontReplacer;
import org.apache.poi.ss.formula.eval.ErrorEval;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.ss.util.CellUtil;
import org.apache.poi.util.POILogFactory;
import org.apache.poi.util.POILogger;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.Text;

/* JADX INFO: loaded from: classes7.dex */
public class ExcelToFoConverter extends AbstractExcelConverter {
    private static final float CM_PER_INCH = 2.54f;
    private static final float DPI = 72.0f;
    private static final float PAPER_A4_HEIGHT_INCHES = 11.574803f;
    private static final float PAPER_A4_WIDTH_INCHES = 8.267716f;
    private static final POILogger logger = POILogFactory.getLogger(ExcelToFoConverter.class);
    private final FoDocumentFacade foDocumentFacade;
    private float pageMarginInches = 0.4f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ExcelToFoConverter(Document document) {
        this.foDocumentFacade = new FoDocumentFacade(document);
    }

    public static void main(String[] strArr) {
        if (strArr.length < 2) {
            System.err.println("Usage: ExcelToFoConverter <inputFile.xls> <saveTo.xml>");
            return;
        }
        PrintStream printStream = System.out;
        printStream.println("Converting " + strArr[0]);
        printStream.println("Saving output to " + strArr[1]);
        try {
            Document documentProcess = ExcelToHtmlConverter.process(new File(strArr[0]));
            FileWriter fileWriter = new FileWriter(strArr[1]);
            DOMSource dOMSource = new DOMSource(documentProcess);
            StreamResult streamResult = new StreamResult(fileWriter);
            Transformer transformerNewTransformer = TransformerFactory.newInstance().newTransformer();
            transformerNewTransformer.setOutputProperty(OutputKeys.ENCODING, "UTF-8");
            transformerNewTransformer.setOutputProperty(OutputKeys.INDENT, "no");
            transformerNewTransformer.setOutputProperty("method", "xml");
            transformerNewTransformer.transform(dOMSource, streamResult);
            fileWriter.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static Document process(File file) throws Exception {
        HSSFWorkbook hSSFWorkbookLoadXls = AbstractExcelUtils.loadXls(file);
        ExcelToFoConverter excelToFoConverter = new ExcelToFoConverter(DocumentBuilderFactory.newInstance().newDocumentBuilder().newDocument());
        excelToFoConverter.processWorkbook(hSSFWorkbookLoadXls);
        return excelToFoConverter.getDocument();
    }

    private void setBlockProperties(Element element, FontReplacer.Triplet triplet) {
        if (triplet.bold) {
            element.setAttribute("font-weight", TtmlNode.BOLD);
        }
        if (triplet.italic) {
            element.setAttribute("font-style", TtmlNode.ITALIC);
        }
        if (AbstractExcelUtils.isNotEmpty(triplet.fontName)) {
            element.setAttribute("font-family", triplet.fontName);
        }
    }

    public String createPageMaster(float f10, String str) {
        float f11;
        float pageMarginInches = (getPageMarginInches() * 2.0f) + f10;
        if (pageMarginInches < PAPER_A4_WIDTH_INCHES) {
            f11 = PAPER_A4_HEIGHT_INCHES;
            pageMarginInches = 8.267716f;
        } else {
            f11 = pageMarginInches * 0.7142857f;
        }
        float pageMarginInches2 = getPageMarginInches();
        float pageMarginInches3 = getPageMarginInches();
        float pageMarginInches4 = getPageMarginInches();
        float pageMarginInches5 = getPageMarginInches();
        Element elementAddSimplePageMaster = this.foDocumentFacade.addSimplePageMaster(str);
        elementAddSimplePageMaster.setAttribute("page-height", f11 + "in");
        elementAddSimplePageMaster.setAttribute("page-width", pageMarginInches + "in");
        this.foDocumentFacade.addRegionBody(elementAddSimplePageMaster).setAttribute("margin", pageMarginInches4 + "in " + pageMarginInches3 + "in " + pageMarginInches5 + "in " + pageMarginInches2 + "in");
        return str;
    }

    @Override // org.apache.poi.hssf.converter.AbstractExcelConverter
    public Document getDocument() {
        return this.foDocumentFacade.getDocument();
    }

    public float getPageMarginInches() {
        return this.pageMarginInches;
    }

    public boolean isEmptyStyle(CellStyle cellStyle) {
        return cellStyle.getFillPattern() == 0 && cellStyle.getBorderTop() == 0 && cellStyle.getBorderRight() == 0 && cellStyle.getBorderBottom() == 0 && cellStyle.getBorderLeft() == 0;
    }

    public boolean processCell(HSSFWorkbook hSSFWorkbook, HSSFCell hSSFCell, Element element, int i10, int i11, float f10) {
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
        boolean z4 = (zIsEmpty || cellStyle.getWrapText()) ? false : true;
        boolean zIsEmptyStyle = isEmptyStyle(cellStyle);
        if (!zIsEmptyStyle && zIsEmpty) {
            cellValue = " ";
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
        Text textCreateText = this.foDocumentFacade.createText(cellValue);
        Element elementCreateBlock = this.foDocumentFacade.createBlock();
        if (z4) {
            elementCreateBlock.setAttribute("absolute-position", "fixed");
            elementCreateBlock.setAttribute(TtmlNode.LEFT, "0px");
            elementCreateBlock.setAttribute("top", "0px");
            elementCreateBlock.setAttribute("bottom", "0px");
            elementCreateBlock.setAttribute("min-width", i10 + "px");
            if (i11 != Integer.MAX_VALUE) {
                elementCreateBlock.setAttribute("max-width", i11 + "px");
            }
            elementCreateBlock.setAttribute("overflow", CellUtil.HIDDEN);
            elementCreateBlock.setAttribute("height", f10 + "pt");
            elementCreateBlock.setAttribute("keep-together.within-line", "always");
            elementCreateBlock.setAttribute("wrap-option", "no-wrap");
        }
        processCellStyle(hSSFWorkbook, hSSFCell.getCellStyle(), element, elementCreateBlock);
        elementCreateBlock.appendChild(textCreateText);
        element.appendChild(elementCreateBlock);
        return AbstractExcelUtils.isEmpty(cellValue) && zIsEmptyStyle;
    }

    public void processCellStyle(HSSFWorkbook hSSFWorkbook, HSSFCellStyle hSSFCellStyle, Element element, Element element2) {
        element2.setAttribute("white-space-collapse", "false");
        String align = AbstractExcelUtils.getAlign(hSSFCellStyle.getAlignment());
        if (AbstractExcelUtils.isNotEmpty(align)) {
            element2.setAttribute("text-align", align);
        }
        if (hSSFCellStyle.getFillPattern() != 0) {
            if (hSSFCellStyle.getFillPattern() == 1) {
                HSSFColor fillForegroundColorColor = hSSFCellStyle.getFillForegroundColorColor();
                if (fillForegroundColorColor != null) {
                    element.setAttribute("background-color", AbstractExcelUtils.getColor(fillForegroundColorColor));
                }
            } else {
                HSSFColor fillBackgroundColorColor = hSSFCellStyle.getFillBackgroundColorColor();
                if (fillBackgroundColorColor != null) {
                    element.setAttribute("background-color", AbstractExcelUtils.getColor(fillBackgroundColorColor));
                }
            }
        }
        processCellStyleBorder(hSSFWorkbook, element, "top", hSSFCellStyle.getBorderTop(), hSSFCellStyle.getTopBorderColor());
        processCellStyleBorder(hSSFWorkbook, element, TtmlNode.RIGHT, hSSFCellStyle.getBorderRight(), hSSFCellStyle.getRightBorderColor());
        processCellStyleBorder(hSSFWorkbook, element, "bottom", hSSFCellStyle.getBorderBottom(), hSSFCellStyle.getBottomBorderColor());
        processCellStyleBorder(hSSFWorkbook, element, TtmlNode.LEFT, hSSFCellStyle.getBorderLeft(), hSSFCellStyle.getLeftBorderColor());
        processCellStyleFont(hSSFWorkbook, element2, hSSFCellStyle.getFont(hSSFWorkbook));
    }

    public void processCellStyleBorder(HSSFWorkbook hSSFWorkbook, Element element, String str, short s9, short s10) {
        if (s9 == 0) {
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(AbstractExcelUtils.getBorderWidth(s9));
        HSSFColor color = hSSFWorkbook.getCustomPalette().getColor(s10);
        if (color != null) {
            sb2.append(' ');
            sb2.append(AbstractExcelUtils.getColor(color));
            sb2.append(' ');
            sb2.append(AbstractExcelUtils.getBorderStyle(s9));
        }
        element.setAttribute(N2.g("border-", str), sb2.toString());
    }

    public void processCellStyleFont(HSSFWorkbook hSSFWorkbook, Element element, HSSFFont hSSFFont) {
        FontReplacer.Triplet triplet = new FontReplacer.Triplet();
        triplet.fontName = hSSFFont.getFontName();
        short boldweight = hSSFFont.getBoldweight();
        if (boldweight == 400) {
            triplet.bold = false;
        } else if (boldweight == 700) {
            triplet.bold = true;
        }
        if (hSSFFont.getItalic()) {
            triplet.italic = true;
        }
        getFontReplacer().update(triplet);
        setBlockProperties(element, triplet);
        HSSFColor color = hSSFWorkbook.getCustomPalette().getColor(hSSFFont.getColor());
        if (color != null) {
            element.setAttribute("color", AbstractExcelUtils.getColor(color));
        }
        if (hSSFFont.getFontHeightInPoints() != 0) {
            element.setAttribute("font-size", ((int) hSSFFont.getFontHeightInPoints()) + "pt");
        }
    }

    public void processColumnHeaders(HSSFSheet hSSFSheet, int i10, Element element) {
        Node nodeCreateTableHeader = this.foDocumentFacade.createTableHeader();
        Node nodeCreateTableRow = this.foDocumentFacade.createTableRow();
        if (isOutputRowNumbers()) {
            Node nodeCreateTableCell = this.foDocumentFacade.createTableCell();
            nodeCreateTableCell.appendChild(this.foDocumentFacade.createBlock());
            nodeCreateTableRow.appendChild(nodeCreateTableCell);
        }
        for (int i11 = 0; i11 < i10; i11++) {
            if (isOutputHiddenColumns() || !hSSFSheet.isColumnHidden(i11)) {
                Node nodeCreateTableCell2 = this.foDocumentFacade.createTableCell();
                Element elementCreateBlock = this.foDocumentFacade.createBlock();
                elementCreateBlock.setAttribute("text-align", TtmlNode.CENTER);
                elementCreateBlock.setAttribute("font-weight", TtmlNode.BOLD);
                elementCreateBlock.appendChild(this.foDocumentFacade.createText(getColumnName(i11)));
                nodeCreateTableCell2.appendChild(elementCreateBlock);
                nodeCreateTableRow.appendChild(nodeCreateTableCell2);
            }
        }
        nodeCreateTableHeader.appendChild(nodeCreateTableRow);
        element.appendChild(nodeCreateTableHeader);
    }

    public float processColumnWidths(HSSFSheet hSSFSheet, int i10, Element element) {
        float f10 = 0.0f;
        if (isOutputRowNumbers()) {
            float defaultColumnWidth = AbstractExcelConverter.getDefaultColumnWidth(hSSFSheet) / DPI;
            Element elementCreateTableColumn = this.foDocumentFacade.createTableColumn();
            elementCreateTableColumn.setAttribute("column-width", defaultColumnWidth + "in");
            element.appendChild(elementCreateTableColumn);
            f10 = 0.0f + defaultColumnWidth;
        }
        for (int i11 = 0; i11 < i10; i11++) {
            if (isOutputHiddenColumns() || !hSSFSheet.isColumnHidden(i11)) {
                float columnWidth = AbstractExcelConverter.getColumnWidth(hSSFSheet, i11) / DPI;
                Element elementCreateTableColumn2 = this.foDocumentFacade.createTableColumn();
                elementCreateTableColumn2.setAttribute("column-width", columnWidth + "in");
                element.appendChild(elementCreateTableColumn2);
                f10 += columnWidth;
            }
        }
        element.setAttribute("width", f10 + "in");
        return f10;
    }

    public void processDocumentInformation(SummaryInformation summaryInformation) {
        if (AbstractExcelUtils.isNotEmpty(summaryInformation.getTitle())) {
            this.foDocumentFacade.setTitle(summaryInformation.getTitle());
        }
        if (AbstractExcelUtils.isNotEmpty(summaryInformation.getAuthor())) {
            this.foDocumentFacade.setCreator(summaryInformation.getAuthor());
        }
        if (AbstractExcelUtils.isNotEmpty(summaryInformation.getKeywords())) {
            this.foDocumentFacade.setKeywords(summaryInformation.getKeywords());
        }
        if (AbstractExcelUtils.isNotEmpty(summaryInformation.getComments())) {
            this.foDocumentFacade.setDescription(summaryInformation.getComments());
        }
    }

    public int processRow(HSSFWorkbook hSSFWorkbook, CellRangeAddress[][] cellRangeAddressArr, HSSFRow hSSFRow, Element element) {
        CellRangeAddress mergedRange;
        Element element2;
        HSSFRow hSSFRow2 = hSSFRow;
        HSSFSheet sheet = hSSFRow.getSheet();
        short lastCellNum = hSSFRow.getLastCellNum();
        if (lastCellNum <= 0) {
            return 0;
        }
        ArrayList arrayList = new ArrayList(lastCellNum);
        if (isOutputRowNumbers()) {
            arrayList.add(processRowNumber(hSSFRow2));
        }
        int i10 = 0;
        int i11 = 0;
        while (true) {
            boolean zProcessCell = true;
            if (i10 >= lastCellNum) {
                return i11 + 1;
            }
            if ((isOutputHiddenColumns() || !sheet.isColumnHidden(i10)) && ((mergedRange = AbstractExcelUtils.getMergedRange(cellRangeAddressArr, hSSFRow.getRowNum(), i10)) == null || (mergedRange.getFirstColumn() == i10 && mergedRange.getFirstRow() == hSSFRow.getRowNum()))) {
                HSSFCell cell = hSSFRow2.getCell(i10);
                int columnWidth = AbstractExcelConverter.getColumnWidth(sheet, i10);
                int i12 = i10 + 1;
                while (true) {
                    if (i12 >= lastCellNum) {
                        columnWidth = Integer.MAX_VALUE;
                        break;
                    }
                    if (isOutputHiddenColumns() || !sheet.isColumnHidden(i12)) {
                        if (hSSFRow2.getCell(i12) != null && !isTextEmpty(hSSFRow2.getCell(i12))) {
                            break;
                        }
                        columnWidth = AbstractExcelConverter.getColumnWidth(sheet, i12) + columnWidth;
                    }
                    i12++;
                }
                int i13 = columnWidth;
                Element elementCreateTableCell = this.foDocumentFacade.createTableCell();
                if (mergedRange != null) {
                    if (mergedRange.getFirstColumn() != mergedRange.getLastColumn()) {
                        elementCreateTableCell.setAttribute("number-columns-spanned", String.valueOf((mergedRange.getLastColumn() - mergedRange.getFirstColumn()) + 1));
                    }
                    if (mergedRange.getFirstRow() != mergedRange.getLastRow()) {
                        elementCreateTableCell.setAttribute("number-rows-spanned", String.valueOf((mergedRange.getLastRow() - mergedRange.getFirstRow()) + 1));
                    }
                }
                if (cell != null) {
                    element2 = elementCreateTableCell;
                    zProcessCell = processCell(hSSFWorkbook, cell, elementCreateTableCell, AbstractExcelConverter.getColumnWidth(sheet, i10), i13, hSSFRow.getHeight() / 20.0f);
                } else {
                    element2 = elementCreateTableCell;
                    element2.appendChild(this.foDocumentFacade.createBlock());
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
                    i11 = i10;
                }
            }
            i10++;
            hSSFRow2 = hSSFRow;
        }
    }

    public Element processRowNumber(HSSFRow hSSFRow) {
        Element elementCreateTableCell = this.foDocumentFacade.createTableCell();
        Element elementCreateBlock = this.foDocumentFacade.createBlock();
        elementCreateBlock.setAttribute("text-align", TtmlNode.RIGHT);
        elementCreateBlock.setAttribute("font-weight", TtmlNode.BOLD);
        elementCreateBlock.appendChild(this.foDocumentFacade.createText(getRowName(hSSFRow)));
        elementCreateTableCell.appendChild(elementCreateBlock);
        return elementCreateTableCell;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public float processSheet(HSSFWorkbook hSSFWorkbook, HSSFSheet hSSFSheet, Element element) {
        int physicalNumberOfRows = hSSFSheet.getPhysicalNumberOfRows();
        if (physicalNumberOfRows <= 0) {
            return 0.0f;
        }
        processSheetName(hSSFSheet, element);
        Element elementCreateTable = this.foDocumentFacade.createTable();
        elementCreateTable.setAttribute("table-layout", "fixed");
        Node nodeCreateTableBody = this.foDocumentFacade.createTableBody();
        CellRangeAddress[][] cellRangeAddressArrBuildMergedRangesMap = ExcelToHtmlUtils.buildMergedRangesMap(hSSFSheet);
        ArrayList arrayList = new ArrayList(physicalNumberOfRows);
        int iMax = 1;
        for (int firstRowNum = hSSFSheet.getFirstRowNum(); firstRowNum <= hSSFSheet.getLastRowNum(); firstRowNum++) {
            HSSFRow row = hSSFSheet.getRow(firstRowNum);
            if (row != null && (isOutputHiddenRows() || !row.getZeroHeight())) {
                Element elementCreateTableRow = this.foDocumentFacade.createTableRow();
                elementCreateTableRow.setAttribute("height", (row.getHeight() / 20.0f) + "pt");
                int iProcessRow = processRow(hSSFWorkbook, cellRangeAddressArrBuildMergedRangesMap, row, elementCreateTableRow);
                if (elementCreateTableRow.getChildNodes().getLength() == 0) {
                    Node nodeCreateTableCell = this.foDocumentFacade.createTableCell();
                    nodeCreateTableCell.appendChild(this.foDocumentFacade.createBlock());
                    elementCreateTableRow.appendChild(nodeCreateTableCell);
                }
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
        float fProcessColumnWidths = processColumnWidths(hSSFSheet, iMax, elementCreateTable);
        if (isOutputColumnHeaders()) {
            processColumnHeaders(hSSFSheet, iMax, elementCreateTable);
        }
        elementCreateTable.appendChild(nodeCreateTableBody);
        element.appendChild(elementCreateTable);
        return fProcessColumnWidths;
    }

    public void processSheetName(HSSFSheet hSSFSheet, Element element) {
        Element elementCreateBlock = this.foDocumentFacade.createBlock();
        FontReplacer.Triplet triplet = new FontReplacer.Triplet();
        triplet.bold = true;
        triplet.italic = false;
        triplet.fontName = HSSFFont.FONT_ARIAL;
        getFontReplacer().update(triplet);
        setBlockProperties(elementCreateBlock, triplet);
        elementCreateBlock.setAttribute("font-size", "200%");
        Element elementCreateInline = this.foDocumentFacade.createInline();
        elementCreateInline.appendChild(this.foDocumentFacade.createText(hSSFSheet.getSheetName()));
        elementCreateBlock.appendChild(elementCreateInline);
        element.appendChild(elementCreateBlock);
        Element elementCreateBlock2 = this.foDocumentFacade.createBlock();
        elementCreateBlock2.appendChild(this.foDocumentFacade.createInline());
        element.appendChild(elementCreateBlock2);
    }

    public void processWorkbook(HSSFWorkbook hSSFWorkbook) {
        SummaryInformation summaryInformation = hSSFWorkbook.getSummaryInformation();
        if (summaryInformation != null) {
            processDocumentInformation(summaryInformation);
        }
        for (int i10 = 0; i10 < hSSFWorkbook.getNumberOfSheets(); i10++) {
            processSheet(hSSFWorkbook, i10);
        }
    }

    public void setPageMarginInches(float f10) {
        this.pageMarginInches = f10;
    }

    public ExcelToFoConverter(FoDocumentFacade foDocumentFacade) {
        this.foDocumentFacade = foDocumentFacade;
    }

    public boolean processSheet(HSSFWorkbook hSSFWorkbook, int i10) {
        String strI = C0644w3.i("sheet-", i10);
        Element elementCreatePageSequence = this.foDocumentFacade.createPageSequence(strI);
        float fProcessSheet = processSheet(hSSFWorkbook, hSSFWorkbook.getSheetAt(i10), this.foDocumentFacade.addFlowToPageSequence(elementCreatePageSequence, "xsl-region-body"));
        if (fProcessSheet == 0.0f) {
            return false;
        }
        createPageMaster(fProcessSheet, strI);
        this.foDocumentFacade.addPageSequence(elementCreatePageSequence);
        return true;
    }
}
