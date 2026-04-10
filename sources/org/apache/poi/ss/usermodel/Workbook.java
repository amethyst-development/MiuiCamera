package org.apache.poi.ss.usermodel;

import java.io.IOException;
import java.io.OutputStream;
import java.util.List;
import org.apache.poi.ss.formula.udf.UDFFinder;
import org.apache.poi.ss.usermodel.Row;

/* JADX INFO: loaded from: classes7.dex */
public interface Workbook {
    public static final int PICTURE_TYPE_DIB = 7;
    public static final int PICTURE_TYPE_EMF = 2;
    public static final int PICTURE_TYPE_JPEG = 5;
    public static final int PICTURE_TYPE_PICT = 4;
    public static final int PICTURE_TYPE_PNG = 6;
    public static final int PICTURE_TYPE_WMF = 3;
    public static final int SHEET_STATE_HIDDEN = 1;
    public static final int SHEET_STATE_VERY_HIDDEN = 2;
    public static final int SHEET_STATE_VISIBLE = 0;

    int addPicture(byte[] bArr, int i10);

    void addToolPack(UDFFinder uDFFinder);

    Sheet cloneSheet(int i10);

    CellStyle createCellStyle();

    DataFormat createDataFormat();

    Font createFont();

    Name createName();

    Sheet createSheet();

    Sheet createSheet(String str);

    Font findFont(short s9, short s10, short s11, String str, boolean z4, boolean z7, short s12, byte b);

    int getActiveSheetIndex();

    List<? extends PictureData> getAllPictures();

    CellStyle getCellStyleAt(short s9);

    CreationHelper getCreationHelper();

    int getFirstVisibleTab();

    Font getFontAt(short s9);

    boolean getForceFormulaRecalculation();

    Row.MissingCellPolicy getMissingCellPolicy();

    Name getName(String str);

    Name getNameAt(int i10);

    int getNameIndex(String str);

    short getNumCellStyles();

    short getNumberOfFonts();

    int getNumberOfNames();

    int getNumberOfSheets();

    String getPrintArea(int i10);

    Sheet getSheet(String str);

    Sheet getSheetAt(int i10);

    int getSheetIndex(String str);

    int getSheetIndex(Sheet sheet);

    String getSheetName(int i10);

    boolean isHidden();

    boolean isSheetHidden(int i10);

    boolean isSheetVeryHidden(int i10);

    void removeName(int i10);

    void removeName(String str);

    void removePrintArea(int i10);

    void removeSheetAt(int i10);

    void setActiveSheet(int i10);

    void setFirstVisibleTab(int i10);

    void setForceFormulaRecalculation(boolean z4);

    void setHidden(boolean z4);

    void setMissingCellPolicy(Row.MissingCellPolicy missingCellPolicy);

    void setPrintArea(int i10, int i11, int i12, int i13, int i14);

    void setPrintArea(int i10, String str);

    void setRepeatingRowsAndColumns(int i10, int i11, int i12, int i13, int i14);

    void setSelectedTab(int i10);

    void setSheetHidden(int i10, int i11);

    void setSheetHidden(int i10, boolean z4);

    void setSheetName(int i10, String str);

    void setSheetOrder(String str, int i10);

    void write(OutputStream outputStream) throws IOException;
}
