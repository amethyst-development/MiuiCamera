package org.apache.poi.xssf.extractor;

import java.io.IOException;
import java.io.PrintStream;
import java.util.Iterator;
import java.util.Locale;
import org.apache.poi.POIXMLTextExtractor;
import org.apache.poi.openxml4j.exceptions.OpenXML4JException;
import org.apache.poi.openxml4j.opc.OPCPackage;
import org.apache.poi.ss.extractor.ExcelExtractor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Comment;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.HeaderFooter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRelation;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.apache.xmlbeans.XmlException;

/* JADX INFO: loaded from: classes7.dex */
public class XSSFExcelExtractor extends POIXMLTextExtractor implements ExcelExtractor {
    public static final XSSFRelation[] SUPPORTED_TYPES = {XSSFRelation.WORKBOOK, XSSFRelation.MACRO_TEMPLATE_WORKBOOK, XSSFRelation.MACRO_ADDIN_WORKBOOK, XSSFRelation.TEMPLATE_WORKBOOK, XSSFRelation.MACROS_WORKBOOK};
    private boolean formulasNotResults;
    private boolean includeCellComments;
    private boolean includeHeadersFooters;
    private boolean includeSheetNames;
    private Locale locale;
    private XSSFWorkbook workbook;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public XSSFExcelExtractor(String str) throws XmlException, OpenXML4JException, IOException {
        this(new XSSFWorkbook(str));
    }

    private String extractHeaderFooter(HeaderFooter headerFooter) {
        return org.apache.poi.hssf.extractor.ExcelExtractor._extractHeaderFooter(headerFooter);
    }

    private void handleNonStringCell(StringBuffer stringBuffer, Cell cell, DataFormatter dataFormatter) {
        int cellType = cell.getCellType();
        if (cellType == 2) {
            cellType = cell.getCachedFormulaResultType();
        }
        if (cellType == 0) {
            CellStyle cellStyle = cell.getCellStyle();
            if (cellStyle.getDataFormatString() != null) {
                stringBuffer.append(dataFormatter.formatRawCellContents(cell.getNumericCellValue(), cellStyle.getDataFormat(), cellStyle.getDataFormatString()));
                return;
            }
        }
        stringBuffer.append(((XSSFCell) cell).getRawValue());
    }

    private void handleStringCell(StringBuffer stringBuffer, Cell cell) {
        stringBuffer.append(cell.getRichStringCellValue().getString());
    }

    public static void main(String[] strArr) throws Exception {
        if (strArr.length < 1) {
            PrintStream printStream = System.err;
            printStream.println("Use:");
            printStream.println("  XSSFExcelExtractor <filename.xlsx>");
            System.exit(1);
        }
        System.out.println(new XSSFExcelExtractor(strArr[0]).getText());
    }

    @Override // org.apache.poi.POITextExtractor
    public String getText() {
        DataFormatter dataFormatter = this.locale == null ? new DataFormatter() : new DataFormatter(this.locale);
        StringBuffer stringBuffer = new StringBuffer();
        for (int i10 = 0; i10 < this.workbook.getNumberOfSheets(); i10++) {
            XSSFSheet sheetAt = this.workbook.getSheetAt(i10);
            if (this.includeSheetNames) {
                stringBuffer.append(this.workbook.getSheetName(i10));
                stringBuffer.append("\n");
            }
            if (this.includeHeadersFooters) {
                stringBuffer.append(extractHeaderFooter(sheetAt.getFirstHeader()));
                stringBuffer.append(extractHeaderFooter(sheetAt.getOddHeader()));
                stringBuffer.append(extractHeaderFooter(sheetAt.getEvenHeader()));
            }
            Iterator<Row> it = sheetAt.iterator();
            while (it.hasNext()) {
                Iterator<Cell> itCellIterator = it.next().cellIterator();
                while (itCellIterator.hasNext()) {
                    Cell next = itCellIterator.next();
                    if (next.getCellType() == 2) {
                        if (this.formulasNotResults) {
                            stringBuffer.append(next.getCellFormula());
                        } else if (next.getCachedFormulaResultType() == 1) {
                            handleStringCell(stringBuffer, next);
                        } else {
                            handleNonStringCell(stringBuffer, next, dataFormatter);
                        }
                    } else if (next.getCellType() == 1) {
                        handleStringCell(stringBuffer, next);
                    } else {
                        handleNonStringCell(stringBuffer, next, dataFormatter);
                    }
                    Comment cellComment = next.getCellComment();
                    if (this.includeCellComments && cellComment != null) {
                        String strReplace = cellComment.getString().getString().replace('\n', ' ');
                        stringBuffer.append(" Comment by ");
                        stringBuffer.append(cellComment.getAuthor());
                        stringBuffer.append(": ");
                        stringBuffer.append(strReplace);
                    }
                    if (itCellIterator.hasNext()) {
                        stringBuffer.append("\t");
                    }
                }
                stringBuffer.append("\n");
            }
            if (this.includeHeadersFooters) {
                stringBuffer.append(extractHeaderFooter(sheetAt.getFirstFooter()));
                stringBuffer.append(extractHeaderFooter(sheetAt.getOddFooter()));
                stringBuffer.append(extractHeaderFooter(sheetAt.getEvenFooter()));
            }
        }
        return stringBuffer.toString();
    }

    @Override // org.apache.poi.ss.extractor.ExcelExtractor
    public void setFormulasNotResults(boolean z4) {
        this.formulasNotResults = z4;
    }

    @Override // org.apache.poi.ss.extractor.ExcelExtractor
    public void setIncludeCellComments(boolean z4) {
        this.includeCellComments = z4;
    }

    public void setIncludeHeadersFooters(boolean z4) {
        this.includeHeadersFooters = z4;
    }

    @Override // org.apache.poi.ss.extractor.ExcelExtractor
    public void setIncludeSheetNames(boolean z4) {
        this.includeSheetNames = z4;
    }

    public void setLocale(Locale locale) {
        this.locale = locale;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public XSSFExcelExtractor(OPCPackage oPCPackage) throws XmlException, OpenXML4JException, IOException {
        this(new XSSFWorkbook(oPCPackage));
    }

    public XSSFExcelExtractor(XSSFWorkbook xSSFWorkbook) {
        super(xSSFWorkbook);
        this.includeSheetNames = true;
        this.formulasNotResults = false;
        this.includeCellComments = false;
        this.includeHeadersFooters = true;
        this.workbook = xSSFWorkbook;
    }
}
