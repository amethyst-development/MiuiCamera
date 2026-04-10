package org.apache.poi.xssf.streaming;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipOutputStream;
import org.apache.poi.ss.formula.udf.UDFFinder;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.CreationHelper;
import org.apache.poi.ss.usermodel.DataFormat;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.Name;
import org.apache.poi.ss.usermodel.PictureData;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

/* JADX INFO: loaded from: classes7.dex */
public class SXSSFWorkbook implements Workbook {
    public static final int DEFAULT_WINDOW_SIZE = 100;
    private boolean _compressTmpFiles;
    private int _randomAccessWindowSize;
    HashMap<SXSSFSheet, XSSFSheet> _sxFromXHash;
    XSSFWorkbook _wb;
    HashMap<XSSFSheet, SXSSFSheet> _xFromSxHash;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public SXSSFWorkbook() {
        this((XSSFWorkbook) null);
    }

    private static void copyStream(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[1024];
        while (true) {
            int i10 = inputStream.read(bArr);
            if (i10 < 0) {
                return;
            } else {
                outputStream.write(bArr, 0, i10);
            }
        }
    }

    private static void copyStreamAndInjectWorksheet(InputStream inputStream, OutputStream outputStream, InputStream inputStream2) throws IOException {
        InputStreamReader inputStreamReader = new InputStreamReader(inputStream, "UTF-8");
        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(outputStream, "UTF-8");
        int i10 = 10;
        boolean z4 = true;
        int i11 = 0;
        String str = "<sheetData";
        while (true) {
            int i12 = inputStreamReader.read();
            if (i12 == -1) {
                break;
            }
            if (i12 == str.charAt(i11)) {
                i11++;
                if (i11 != i10) {
                    continue;
                } else {
                    if (!"<sheetData".equals(str)) {
                        break;
                    }
                    int i13 = inputStreamReader.read();
                    if (i13 == -1) {
                        outputStreamWriter.write(str);
                        break;
                    }
                    if (i13 == 62) {
                        outputStreamWriter.write(str);
                        outputStreamWriter.write(i13);
                        i10 = 12;
                        i11 = 0;
                        z4 = false;
                        str = "</sheetData>";
                    } else {
                        if (i13 == 47) {
                            int i14 = inputStreamReader.read();
                            if (i14 == -1) {
                                outputStreamWriter.write(str);
                                break;
                            } else {
                                if (i14 == 62) {
                                    break;
                                }
                                outputStreamWriter.write(str);
                                outputStreamWriter.write(47);
                                outputStreamWriter.write(i14);
                            }
                        } else {
                            outputStreamWriter.write(str);
                            outputStreamWriter.write(47);
                            outputStreamWriter.write(i13);
                        }
                        i11 = 0;
                    }
                }
            } else {
                if (i11 > 0) {
                    outputStreamWriter.write(str, 0, i11);
                }
                if (i12 == str.charAt(0)) {
                    i11 = 1;
                } else {
                    outputStreamWriter.write(i12);
                    i11 = 0;
                }
            }
        }
        outputStreamWriter.flush();
        if (z4) {
            outputStreamWriter.write("<sheetData>\n");
            outputStreamWriter.flush();
        }
        copyStream(inputStream2, outputStream);
        outputStreamWriter.write("</sheetData>");
        outputStreamWriter.flush();
        while (true) {
            int i15 = inputStreamReader.read();
            if (i15 == -1) {
                outputStreamWriter.flush();
                return;
            }
            outputStreamWriter.write(i15);
        }
    }

    private XSSFSheet getSheetFromZipEntryName(String str) {
        for (XSSFSheet xSSFSheet : this._sxFromXHash.values()) {
            if (str.equals(xSSFSheet.getPackagePart().getPartName().getName().substring(1))) {
                return xSSFSheet;
            }
        }
        return null;
    }

    private void injectData(File file, OutputStream outputStream) throws IOException {
        ZipFile zipFile = new ZipFile(file);
        try {
            ZipOutputStream zipOutputStream = new ZipOutputStream(outputStream);
            try {
                Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
                while (enumerationEntries.hasMoreElements()) {
                    ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
                    zipOutputStream.putNextEntry(new ZipEntry(zipEntryNextElement.getName()));
                    InputStream inputStream = zipFile.getInputStream(zipEntryNextElement);
                    XSSFSheet sheetFromZipEntryName = getSheetFromZipEntryName(zipEntryNextElement.getName());
                    if (sheetFromZipEntryName != null) {
                        InputStream worksheetXMLInputStream = getSXSSFSheet(sheetFromZipEntryName).getWorksheetXMLInputStream();
                        try {
                            copyStreamAndInjectWorksheet(inputStream, zipOutputStream, worksheetXMLInputStream);
                            worksheetXMLInputStream.close();
                        } finally {
                        }
                    } else {
                        copyStream(inputStream, zipOutputStream);
                    }
                    inputStream.close();
                }
                zipOutputStream.close();
            } catch (Throwable th2) {
                zipOutputStream.close();
                throw th2;
            }
        } finally {
            zipFile.close();
        }
    }

    private void setRandomAccessWindowSize(int i10) {
        if (i10 == 0 || i10 < -1) {
            throw new IllegalArgumentException("rowAccessWindowSize must be greater than 0 or -1");
        }
        this._randomAccessWindowSize = i10;
    }

    @Override // org.apache.poi.ss.usermodel.Workbook
    public int addPicture(byte[] bArr, int i10) {
        return this._wb.addPicture(bArr, i10);
    }

    @Override // org.apache.poi.ss.usermodel.Workbook
    public void addToolPack(UDFFinder uDFFinder) {
        this._wb.addToolPack(uDFFinder);
    }

    @Override // org.apache.poi.ss.usermodel.Workbook
    public Sheet cloneSheet(int i10) {
        throw new RuntimeException("NotImplemented");
    }

    public SXSSFSheet createAndRegisterSXSSFSheet(XSSFSheet xSSFSheet) {
        try {
            SXSSFSheet sXSSFSheet = new SXSSFSheet(this, xSSFSheet);
            registerSheetMapping(sXSSFSheet, xSSFSheet);
            return sXSSFSheet;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override // org.apache.poi.ss.usermodel.Workbook
    public CellStyle createCellStyle() {
        return this._wb.createCellStyle();
    }

    @Override // org.apache.poi.ss.usermodel.Workbook
    public DataFormat createDataFormat() {
        return this._wb.createDataFormat();
    }

    @Override // org.apache.poi.ss.usermodel.Workbook
    public Font createFont() {
        return this._wb.createFont();
    }

    @Override // org.apache.poi.ss.usermodel.Workbook
    public Name createName() {
        return this._wb.createName();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.apache.poi.ss.usermodel.Workbook
    public Sheet createSheet() {
        return createAndRegisterSXSSFSheet(this._wb.createSheet());
    }

    public SheetDataWriter createSheetDataWriter() throws IOException {
        return this._compressTmpFiles ? new GZIPSheetDataWriter() : new SheetDataWriter();
    }

    public void deregisterSheetMapping(XSSFSheet xSSFSheet) {
        this._sxFromXHash.remove(getSXSSFSheet(xSSFSheet));
        this._xFromSxHash.remove(xSSFSheet);
    }

    public boolean dispose() {
        Iterator<SXSSFSheet> it = this._sxFromXHash.keySet().iterator();
        while (true) {
            boolean z4 = true;
            while (it.hasNext()) {
                if (!it.next().dispose() || !z4) {
                    z4 = false;
                }
            }
            return z4;
        }
    }

    @Override // org.apache.poi.ss.usermodel.Workbook
    public Font findFont(short s9, short s10, short s11, String str, boolean z4, boolean z7, short s12, byte b) {
        return this._wb.findFont(s9, s10, s11, str, z4, z7, s12, b);
    }

    @Override // org.apache.poi.ss.usermodel.Workbook
    public int getActiveSheetIndex() {
        return this._wb.getActiveSheetIndex();
    }

    @Override // org.apache.poi.ss.usermodel.Workbook
    public List<? extends PictureData> getAllPictures() {
        return this._wb.getAllPictures();
    }

    @Override // org.apache.poi.ss.usermodel.Workbook
    public CellStyle getCellStyleAt(short s9) {
        return this._wb.getCellStyleAt(s9);
    }

    @Override // org.apache.poi.ss.usermodel.Workbook
    public CreationHelper getCreationHelper() {
        return this._wb.getCreationHelper();
    }

    @Override // org.apache.poi.ss.usermodel.Workbook
    public int getFirstVisibleTab() {
        return this._wb.getFirstVisibleTab();
    }

    @Override // org.apache.poi.ss.usermodel.Workbook
    public Font getFontAt(short s9) {
        return this._wb.getFontAt(s9);
    }

    @Override // org.apache.poi.ss.usermodel.Workbook
    public boolean getForceFormulaRecalculation() {
        return this._wb.getForceFormulaRecalculation();
    }

    @Override // org.apache.poi.ss.usermodel.Workbook
    public Row.MissingCellPolicy getMissingCellPolicy() {
        return this._wb.getMissingCellPolicy();
    }

    @Override // org.apache.poi.ss.usermodel.Workbook
    public Name getName(String str) {
        return this._wb.getName(str);
    }

    @Override // org.apache.poi.ss.usermodel.Workbook
    public Name getNameAt(int i10) {
        return this._wb.getNameAt(i10);
    }

    @Override // org.apache.poi.ss.usermodel.Workbook
    public int getNameIndex(String str) {
        return this._wb.getNameIndex(str);
    }

    @Override // org.apache.poi.ss.usermodel.Workbook
    public short getNumCellStyles() {
        return this._wb.getNumCellStyles();
    }

    @Override // org.apache.poi.ss.usermodel.Workbook
    public short getNumberOfFonts() {
        return this._wb.getNumberOfFonts();
    }

    @Override // org.apache.poi.ss.usermodel.Workbook
    public int getNumberOfNames() {
        return this._wb.getNumberOfNames();
    }

    @Override // org.apache.poi.ss.usermodel.Workbook
    public int getNumberOfSheets() {
        return this._wb.getNumberOfSheets();
    }

    @Override // org.apache.poi.ss.usermodel.Workbook
    public String getPrintArea(int i10) {
        return this._wb.getPrintArea(i10);
    }

    public int getRandomAccessWindowSize() {
        return this._randomAccessWindowSize;
    }

    public SXSSFSheet getSXSSFSheet(XSSFSheet xSSFSheet) {
        return this._xFromSxHash.get(xSSFSheet);
    }

    @Override // org.apache.poi.ss.usermodel.Workbook
    public Sheet getSheet(String str) {
        return getSXSSFSheet(this._wb.getSheet(str));
    }

    @Override // org.apache.poi.ss.usermodel.Workbook
    public Sheet getSheetAt(int i10) {
        return getSXSSFSheet(this._wb.getSheetAt(i10));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.apache.poi.ss.usermodel.Workbook
    public int getSheetIndex(String str) {
        return this._wb.getSheetIndex(str);
    }

    @Override // org.apache.poi.ss.usermodel.Workbook
    public String getSheetName(int i10) {
        return this._wb.getSheetName(i10);
    }

    public XSSFSheet getXSSFSheet(SXSSFSheet sXSSFSheet) {
        return this._sxFromXHash.get(sXSSFSheet);
    }

    public XSSFWorkbook getXSSFWorkbook() {
        return this._wb;
    }

    @Override // org.apache.poi.ss.usermodel.Workbook
    public boolean isHidden() {
        return this._wb.isHidden();
    }

    @Override // org.apache.poi.ss.usermodel.Workbook
    public boolean isSheetHidden(int i10) {
        return this._wb.isSheetHidden(i10);
    }

    @Override // org.apache.poi.ss.usermodel.Workbook
    public boolean isSheetVeryHidden(int i10) {
        return this._wb.isSheetVeryHidden(i10);
    }

    public void registerSheetMapping(SXSSFSheet sXSSFSheet, XSSFSheet xSSFSheet) {
        this._sxFromXHash.put(sXSSFSheet, xSSFSheet);
        this._xFromSxHash.put(xSSFSheet, sXSSFSheet);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.apache.poi.ss.usermodel.Workbook
    public void removeName(int i10) {
        this._wb.removeName(i10);
    }

    @Override // org.apache.poi.ss.usermodel.Workbook
    public void removePrintArea(int i10) {
        this._wb.removePrintArea(i10);
    }

    @Override // org.apache.poi.ss.usermodel.Workbook
    public void removeSheetAt(int i10) {
        XSSFSheet sheetAt = this._wb.getSheetAt(i10);
        this._wb.removeSheetAt(i10);
        deregisterSheetMapping(sheetAt);
    }

    @Override // org.apache.poi.ss.usermodel.Workbook
    public void setActiveSheet(int i10) {
        this._wb.setActiveSheet(i10);
    }

    public void setCompressTempFiles(boolean z4) {
        this._compressTmpFiles = z4;
    }

    @Override // org.apache.poi.ss.usermodel.Workbook
    public void setFirstVisibleTab(int i10) {
        this._wb.setFirstVisibleTab(i10);
    }

    @Override // org.apache.poi.ss.usermodel.Workbook
    public void setForceFormulaRecalculation(boolean z4) {
        this._wb.setForceFormulaRecalculation(z4);
    }

    @Override // org.apache.poi.ss.usermodel.Workbook
    public void setHidden(boolean z4) {
        this._wb.setHidden(z4);
    }

    @Override // org.apache.poi.ss.usermodel.Workbook
    public void setMissingCellPolicy(Row.MissingCellPolicy missingCellPolicy) {
        this._wb.setMissingCellPolicy(missingCellPolicy);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.apache.poi.ss.usermodel.Workbook
    public void setPrintArea(int i10, String str) {
        this._wb.setPrintArea(i10, str);
    }

    @Override // org.apache.poi.ss.usermodel.Workbook
    public void setRepeatingRowsAndColumns(int i10, int i11, int i12, int i13, int i14) {
        this._wb.setRepeatingRowsAndColumns(i10, i11, i12, i13, i14);
    }

    @Override // org.apache.poi.ss.usermodel.Workbook
    public void setSelectedTab(int i10) {
        this._wb.setSelectedTab(i10);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.apache.poi.ss.usermodel.Workbook
    public void setSheetHidden(int i10, boolean z4) {
        this._wb.setSheetHidden(i10, z4);
    }

    @Override // org.apache.poi.ss.usermodel.Workbook
    public void setSheetName(int i10, String str) {
        this._wb.setSheetName(i10, str);
    }

    @Override // org.apache.poi.ss.usermodel.Workbook
    public void setSheetOrder(String str, int i10) {
        this._wb.setSheetOrder(str, i10);
    }

    @Override // org.apache.poi.ss.usermodel.Workbook
    public void write(OutputStream outputStream) throws IOException {
        Iterator<SXSSFSheet> it = this._xFromSxHash.values().iterator();
        while (it.hasNext()) {
            it.next().flushRows();
        }
        File fileCreateTempFile = File.createTempFile("poi-sxssf-template", ".xlsx");
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
            try {
                this._wb.write(fileOutputStream);
                fileOutputStream.close();
                injectData(fileCreateTempFile, outputStream);
            } catch (Throwable th2) {
                fileOutputStream.close();
                throw th2;
            }
        } finally {
            fileCreateTempFile.delete();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public SXSSFWorkbook(XSSFWorkbook xSSFWorkbook) {
        this(xSSFWorkbook, 100);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // org.apache.poi.ss.usermodel.Workbook
    public Sheet createSheet(String str) {
        return createAndRegisterSXSSFSheet(this._wb.createSheet(str));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // org.apache.poi.ss.usermodel.Workbook
    public int getSheetIndex(Sheet sheet) {
        return this._wb.getSheetIndex(getXSSFSheet((SXSSFSheet) sheet));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // org.apache.poi.ss.usermodel.Workbook
    public void removeName(String str) {
        this._wb.removeName(str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // org.apache.poi.ss.usermodel.Workbook
    public void setPrintArea(int i10, int i11, int i12, int i13, int i14) {
        this._wb.setPrintArea(i10, i11, i12, i13, i14);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // org.apache.poi.ss.usermodel.Workbook
    public void setSheetHidden(int i10, int i11) {
        this._wb.setSheetHidden(i10, i11);
    }

    public SXSSFWorkbook(XSSFWorkbook xSSFWorkbook, int i10) {
        this(xSSFWorkbook, i10, false);
    }

    public SXSSFWorkbook(XSSFWorkbook xSSFWorkbook, int i10, boolean z4) {
        this._sxFromXHash = new HashMap<>();
        this._xFromSxHash = new HashMap<>();
        this._randomAccessWindowSize = 100;
        this._compressTmpFiles = false;
        setRandomAccessWindowSize(i10);
        setCompressTempFiles(z4);
        if (xSSFWorkbook == null) {
            this._wb = new XSSFWorkbook();
            return;
        }
        this._wb = xSSFWorkbook;
        for (int i11 = 0; i11 < this._wb.getNumberOfSheets(); i11++) {
            createAndRegisterSXSSFSheet(this._wb.getSheetAt(i11));
        }
    }

    public SXSSFWorkbook(int i10) {
        this(null, i10);
    }
}
