package org.apache.poi.xssf.streaming;

import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.Writer;
import java.util.Iterator;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.FormulaError;
import org.apache.poi.ss.util.CellReference;

/* JADX INFO: loaded from: classes7.dex */
public class SheetDataWriter {
    private final File _fd;
    int _lowestIndexOfFlushedRows;
    int _numberOfCellsOfLastFlushedRow;
    int _numberOfFlushedRows;
    private final Writer _out;
    private boolean _rowContainedNullCells = false;
    private int _rownum;

    public SheetDataWriter() throws IOException {
        File fileCreateTempFile = createTempFile();
        this._fd = fileCreateTempFile;
        this._out = createWriter(fileCreateTempFile);
    }

    public void beginRow(int i10, SXSSFRow sXSSFRow) throws IOException {
        this._out.write("<row r=\"" + (i10 + 1) + "\"");
        if (sXSSFRow.hasCustomHeight()) {
            this._out.write(" customHeight=\"true\"  ht=\"" + sXSSFRow.getHeightInPoints() + "\"");
        }
        if (sXSSFRow.getZeroHeight()) {
            this._out.write(" hidden=\"true\"");
        }
        if (sXSSFRow.isFormatted()) {
            this._out.write(" s=\"" + ((int) sXSSFRow._style) + "\"");
            this._out.write(" customFormat=\"1\"");
        }
        if (sXSSFRow.getOutlineLevel() != 0) {
            this._out.write(" outlineLevel=\"" + sXSSFRow.getOutlineLevel() + "\"");
        }
        this._out.write(">\n");
        this._rownum = i10;
        this._rowContainedNullCells = false;
    }

    public void close() throws IOException {
        this._out.flush();
        this._out.close();
    }

    public File createTempFile() throws IOException {
        return File.createTempFile("poi-sxssf-sheet", ".xml");
    }

    public Writer createWriter(File file) throws IOException {
        return new BufferedWriter(new FileWriter(file));
    }

    public boolean dispose() {
        try {
            this._out.close();
            return this._fd.delete();
        } catch (IOException unused) {
            return false;
        }
    }

    public void endRow() throws IOException {
        this._out.write("</row>\n");
    }

    public void finalize() throws Throwable {
        this._fd.delete();
    }

    public int getLowestIndexOfFlushedRows() {
        return this._lowestIndexOfFlushedRows;
    }

    public int getNumberOfCellsOfLastFlushedRow() {
        return this._numberOfCellsOfLastFlushedRow;
    }

    public int getNumberOfFlushedRows() {
        return this._numberOfFlushedRows;
    }

    public File getTempFile() {
        return this._fd;
    }

    public InputStream getWorksheetXMLInputStream() throws IOException {
        return new FileInputStream(getTempFile());
    }

    public boolean hasLeadingTrailingSpaces(String str) {
        if (str == null || str.length() <= 0) {
            return false;
        }
        return Character.isWhitespace(str.charAt(0)) || Character.isWhitespace(str.charAt(str.length() - 1));
    }

    public void outputQuotedString(String str) throws IOException {
        if (str == null || str.length() == 0) {
            return;
        }
        char[] charArray = str.toCharArray();
        int length = str.length();
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            char c6 = charArray[i11];
            if (c6 == '\t') {
                if (i11 > i10) {
                    this._out.write(charArray, i10, i11 - i10);
                }
                this._out.write("&#x9;");
            } else if (c6 == '\n' || c6 == '\r') {
                if (i11 > i10) {
                    this._out.write(charArray, i10, i11 - i10);
                }
                this._out.write("&#xa;");
            } else {
                if (c6 == '\"') {
                    if (i11 > i10) {
                        this._out.write(charArray, i10, i11 - i10);
                    }
                    i10 = i11 + 1;
                    this._out.write("&quot;");
                } else if (c6 == '&') {
                    if (i11 > i10) {
                        this._out.write(charArray, i10, i11 - i10);
                    }
                    i10 = i11 + 1;
                    this._out.write("&amp;");
                } else if (c6 == '<') {
                    if (i11 > i10) {
                        this._out.write(charArray, i10, i11 - i10);
                    }
                    i10 = i11 + 1;
                    this._out.write("&lt;");
                } else if (c6 == '>') {
                    if (i11 > i10) {
                        this._out.write(charArray, i10, i11 - i10);
                    }
                    i10 = i11 + 1;
                    this._out.write("&gt;");
                } else if (c6 == 160) {
                    if (i11 > i10) {
                        this._out.write(charArray, i10, i11 - i10);
                    }
                    this._out.write("&#xa0;");
                } else if (c6 < ' ' || Character.isLowSurrogate(c6) || Character.isHighSurrogate(c6) || (65534 <= c6 && c6 <= 65535)) {
                    if (i11 > i10) {
                        this._out.write(charArray, i10, i11 - i10);
                    }
                    this._out.write(63);
                } else if (c6 > 127) {
                    if (i11 > i10) {
                        this._out.write(charArray, i10, i11 - i10);
                    }
                    i10 = i11 + 1;
                    this._out.write("&#");
                    this._out.write(String.valueOf((int) c6));
                    this._out.write(";");
                }
            }
            i10 = i11 + 1;
        }
        if (i10 < length) {
            this._out.write(charArray, i10, length - i10);
        }
    }

    public void writeCell(int i10, Cell cell) throws IOException {
        if (cell == null) {
            this._rowContainedNullCells = true;
            return;
        }
        String asString = new CellReference(this._rownum, i10).formatAsString();
        this._out.write("<c r=\"" + asString + "\"");
        CellStyle cellStyle = cell.getCellStyle();
        if (cellStyle.getIndex() != 0) {
            this._out.write(" s=\"" + ((int) cellStyle.getIndex()) + "\"");
        }
        int cellType = cell.getCellType();
        if (cellType == 0) {
            this._out.write(" t=\"n\">");
            this._out.write("<v>" + cell.getNumericCellValue() + "</v>");
        } else if (cellType == 1) {
            this._out.write(" t=\"inlineStr\">");
            this._out.write("<is><t");
            if (hasLeadingTrailingSpaces(cell.getStringCellValue())) {
                this._out.write(" xml:space=\"preserve\"");
            }
            this._out.write(">");
            outputQuotedString(cell.getStringCellValue());
            this._out.write("</t></is>");
        } else if (cellType == 2) {
            this._out.write(">");
            this._out.write("<f>");
            outputQuotedString(cell.getCellFormula());
            this._out.write("</f>");
            if (cell.getCachedFormulaResultType() == 0) {
                double numericCellValue = cell.getNumericCellValue();
                if (!Double.isNaN(numericCellValue)) {
                    this._out.write("<v>" + numericCellValue + "</v>");
                }
            }
        } else if (cellType == 3) {
            this._out.write(">");
        } else if (cellType == 4) {
            this._out.write(" t=\"b\">");
            Writer writer = this._out;
            StringBuilder sb2 = new StringBuilder("<v>");
            sb2.append(cell.getBooleanCellValue() ? IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE : SessionDescription.SUPPORTED_SDP_VERSION);
            sb2.append("</v>");
            writer.write(sb2.toString());
        } else {
            if (cellType != 5) {
                throw new RuntimeException("Huh?");
            }
            FormulaError formulaErrorForInt = FormulaError.forInt(cell.getErrorCellValue());
            this._out.write(" t=\"e\">");
            this._out.write("<v>" + formulaErrorForInt.getString() + "</v>");
        }
        this._out.write("</c>");
    }

    public void writeRow(int i10, SXSSFRow sXSSFRow) throws IOException {
        if (this._numberOfFlushedRows == 0) {
            this._lowestIndexOfFlushedRows = i10;
        }
        this._numberOfCellsOfLastFlushedRow = sXSSFRow.getLastCellNum();
        this._numberOfFlushedRows++;
        beginRow(i10, sXSSFRow);
        Iterator<Cell> itAllCellsIterator = sXSSFRow.allCellsIterator();
        int i11 = 0;
        while (itAllCellsIterator.hasNext()) {
            writeCell(i11, itAllCellsIterator.next());
            i11++;
        }
        endRow();
    }
}
