package org.apache.poi.hssf.usermodel;

import A.C0644w3;
import A.P;
import A.S;
import A.X;
import A3.H2;
import Mf.f;
import com.xiaomi.onetrack.util.ab;
import java.io.ByteArrayInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import org.apache.poi.POIDocument;
import org.apache.poi.ddf.EscherBSERecord;
import org.apache.poi.ddf.EscherBitmapBlip;
import org.apache.poi.ddf.EscherBlipRecord;
import org.apache.poi.ddf.EscherRecord;
import org.apache.poi.hssf.OldExcelFormatException;
import org.apache.poi.hssf.model.HSSFFormulaParser;
import org.apache.poi.hssf.model.InternalSheet;
import org.apache.poi.hssf.model.InternalWorkbook;
import org.apache.poi.hssf.model.RecordStream;
import org.apache.poi.hssf.record.AbstractEscherHolderRecord;
import org.apache.poi.hssf.record.DrawingGroupRecord;
import org.apache.poi.hssf.record.LabelRecord;
import org.apache.poi.hssf.record.LabelSSTRecord;
import org.apache.poi.hssf.record.NameRecord;
import org.apache.poi.hssf.record.RecalcIdRecord;
import org.apache.poi.hssf.record.Record;
import org.apache.poi.hssf.record.RecordFactory;
import org.apache.poi.hssf.record.UnknownRecord;
import org.apache.poi.hssf.record.aggregates.RecordAggregate;
import org.apache.poi.hssf.record.common.UnicodeString;
import org.apache.poi.hssf.util.CellReference;
import org.apache.poi.poifs.filesystem.DirectoryNode;
import org.apache.poi.poifs.filesystem.POIFSFileSystem;
import org.apache.poi.ss.formula.FormulaShifter;
import org.apache.poi.ss.formula.SheetNameFormatter;
import org.apache.poi.ss.formula.udf.AggregatingUDFFinder;
import org.apache.poi.ss.formula.udf.UDFFinder;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.ss.util.WorkbookUtil;
import org.apache.poi.util.POILogFactory;
import org.apache.poi.util.POILogger;

/* JADX INFO: loaded from: classes7.dex */
public final class HSSFWorkbook extends POIDocument implements Workbook {
    private static final int DEBUG = 1;
    public static final int INITIAL_CAPACITY = 3;
    private static final int MAX_STYLES = 4030;
    protected List<HSSFSheet> _sheets;
    private UDFFinder _udfFinder;
    private Hashtable fonts;
    private HSSFDataFormat formatter;
    private Row.MissingCellPolicy missingCellPolicy;
    private ArrayList<HSSFName> names;
    private boolean preserveNodes;
    private InternalWorkbook workbook;
    private static final Pattern COMMA_PATTERN = Pattern.compile(ab.b);
    private static POILogger log = POILogFactory.getLogger(HSSFWorkbook.class);
    private static final String[] WORKBOOK_DIR_ENTRY_NAMES = {"Workbook", "WORKBOOK"};

    public static final class SheetRecordCollector implements RecordAggregate.RecordVisitor {
        private int _totalSize = 0;
        private List _list = new ArrayList(128);

        public int getTotalSize() {
            return this._totalSize;
        }

        public int serialize(int i10, byte[] bArr) {
            int size = this._list.size();
            int iSerialize = 0;
            for (int i11 = 0; i11 < size; i11++) {
                iSerialize += ((Record) this._list.get(i11)).serialize(i10 + iSerialize, bArr);
            }
            return iSerialize;
        }

        @Override // org.apache.poi.hssf.record.aggregates.RecordAggregate.RecordVisitor
        public void visitRecord(Record record) {
            this._list.add(record);
            this._totalSize = record.getRecordSize() + this._totalSize;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public HSSFWorkbook() {
        this(InternalWorkbook.createWorkbook());
    }

    private void convertLabelRecords(List list, int i10) {
        if (log.check(1)) {
            log.log(1, "convertLabelRecords called");
        }
        while (i10 < list.size()) {
            Record record = (Record) list.get(i10);
            if (record.getSid() == 516) {
                LabelRecord labelRecord = (LabelRecord) record;
                list.remove(i10);
                LabelSSTRecord labelSSTRecord = new LabelSSTRecord();
                int iAddSSTString = this.workbook.addSSTString(new UnicodeString(labelRecord.getValue()));
                labelSSTRecord.setRow(labelRecord.getRow());
                labelSSTRecord.setColumn(labelRecord.getColumn());
                labelSSTRecord.setXFIndex(labelRecord.getXFIndex());
                labelSSTRecord.setSSTIndex(iAddSSTString);
                list.add(i10, labelSSTRecord);
            }
            i10++;
        }
        if (log.check(1)) {
            log.log(1, "convertLabelRecords exit");
        }
    }

    public static HSSFWorkbook create(InternalWorkbook internalWorkbook) {
        return new HSSFWorkbook(internalWorkbook);
    }

    private HSSFSheet[] getSheets() {
        HSSFSheet[] hSSFSheetArr = new HSSFSheet[this._sheets.size()];
        this._sheets.toArray(hSSFSheetArr);
        return hSSFSheetArr;
    }

    private String getUniqueSheetName(String str) {
        int i10;
        String strF;
        int iLastIndexOf = str.lastIndexOf(40);
        if (iLastIndexOf <= 0 || !str.endsWith(")")) {
            i10 = 2;
        } else {
            try {
                i10 = Integer.parseInt(S.i(str, 1, iLastIndexOf + 1).trim()) + 1;
                try {
                    str = str.substring(0, iLastIndexOf).trim();
                } catch (NumberFormatException unused) {
                }
            } catch (NumberFormatException unused2) {
                i10 = 2;
            }
        }
        while (true) {
            int i11 = i10 + 1;
            String string = Integer.toString(i10);
            if (string.length() + str.length() + 2 < 31) {
                strF = str + " (" + string + ")";
            } else {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(str.substring(0, 29 - string.length()));
                strF = P.f(sb2, "(", string, ")");
            }
            if (this.workbook.getSheetIndex(strF) == -1) {
                return strF;
            }
            i10 = i11;
        }
    }

    private static String getWorkbookDirEntryName(DirectoryNode directoryNode) {
        for (String str : WORKBOOK_DIR_ENTRY_NAMES) {
            try {
                directoryNode.getEntry(str);
                return str;
            } catch (FileNotFoundException unused) {
            }
        }
        try {
            directoryNode.getEntry("Book");
            throw new OldExcelFormatException("The supplied spreadsheet seems to be Excel 5.0/7.0 (BIFF5) format. POI only supports BIFF8 format (from Excel versions 97/2000/XP/2003)");
        } catch (FileNotFoundException unused2) {
            throw new IllegalArgumentException("The supplied POIFSFileSystem does not contain a BIFF8 'Workbook' entry. Is it really an excel file?");
        }
    }

    private void searchForPictures(List<EscherRecord> list, List<HSSFPictureData> list2) {
        EscherBlipRecord blipRecord;
        for (EscherRecord escherRecord : list) {
            if ((escherRecord instanceof EscherBSERecord) && (blipRecord = ((EscherBSERecord) escherRecord).getBlipRecord()) != null) {
                list2.add(new HSSFPictureData(blipRecord));
            }
            searchForPictures(escherRecord.getChildRecords(), list2);
        }
    }

    private void setPropertiesFromWorkbook(InternalWorkbook internalWorkbook) {
        this.workbook = internalWorkbook;
    }

    private void validateSheetIndex(int i10) {
        int size = this._sheets.size() - 1;
        if (i10 < 0 || i10 > size) {
            throw new IllegalArgumentException(X.g(i10, size, "Sheet index (", ") is out of range (0..", ")"));
        }
    }

    @Override // org.apache.poi.ss.usermodel.Workbook
    public int addPicture(byte[] bArr, int i10) {
        initDrawings();
        try {
            byte[] bArrDigest = MessageDigest.getInstance("MD5").digest(bArr);
            EscherBitmapBlip escherBitmapBlip = new EscherBitmapBlip();
            escherBitmapBlip.setRecordId((short) (i10 - 4072));
            switch (i10) {
                case 2:
                    escherBitmapBlip.setOptions((short) 15680);
                    break;
                case 3:
                    escherBitmapBlip.setOptions((short) 8544);
                    break;
                case 4:
                    escherBitmapBlip.setOptions((short) 21536);
                    break;
                case 5:
                    escherBitmapBlip.setOptions(HSSFPictureData.MSOBI_JPEG);
                    break;
                case 6:
                    escherBitmapBlip.setOptions(HSSFPictureData.MSOBI_PNG);
                    break;
                case 7:
                    escherBitmapBlip.setOptions(HSSFPictureData.MSOBI_DIB);
                    break;
            }
            escherBitmapBlip.setUID(bArrDigest);
            escherBitmapBlip.setMarker((byte) -1);
            escherBitmapBlip.setPictureData(bArr);
            EscherBSERecord escherBSERecord = new EscherBSERecord();
            escherBSERecord.setRecordId(EscherBSERecord.RECORD_ID);
            escherBSERecord.setOptions((short) ((i10 << 4) | 2));
            byte b = (byte) i10;
            escherBSERecord.setBlipTypeMacOS(b);
            escherBSERecord.setBlipTypeWin32(b);
            escherBSERecord.setUid(bArrDigest);
            escherBSERecord.setTag((short) 255);
            escherBSERecord.setSize(bArr.length + 25);
            escherBSERecord.setRef(0);
            escherBSERecord.setOffset(0);
            escherBSERecord.setBlipRecord(escherBitmapBlip);
            return this.workbook.addBSERecord(escherBSERecord);
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    public int addSSTString(String str) {
        return this.workbook.addSSTString(new UnicodeString(str));
    }

    @Override // org.apache.poi.ss.usermodel.Workbook
    public void addToolPack(UDFFinder uDFFinder) {
        ((AggregatingUDFFinder) this._udfFinder).add(uDFFinder);
    }

    public boolean changeExternalReference(String str, String str2) {
        return this.workbook.changeExternalReference(str, str2);
    }

    public HSSFName createBuiltInName(byte b, int i10) {
        HSSFName hSSFName = new HSSFName(this, this.workbook.createBuiltInName(b, i10 + 1), null);
        this.names.add(hSSFName);
        return hSSFName;
    }

    public void dumpDrawingGroupRecords(boolean z4) {
        DrawingGroupRecord drawingGroupRecord = (DrawingGroupRecord) this.workbook.findFirstRecordBySid(DrawingGroupRecord.sid);
        drawingGroupRecord.decode();
        List<EscherRecord> escherRecords = drawingGroupRecord.getEscherRecords();
        PrintWriter printWriter = new PrintWriter(System.out);
        for (EscherRecord escherRecord : escherRecords) {
            if (z4) {
                System.out.println(escherRecord.toString());
            } else {
                escherRecord.display(printWriter, 0);
            }
        }
        printWriter.flush();
    }

    public int findExistingBuiltinNameRecordIdx(int i10, byte b) {
        for (int i11 = 0; i11 < this.names.size(); i11++) {
            NameRecord nameRecord = this.workbook.getNameRecord(i11);
            if (nameRecord == null) {
                throw new RuntimeException("Unable to find all defined names to iterate over");
            }
            if (nameRecord.isBuiltInName() && nameRecord.getBuiltInName() == b && nameRecord.getSheetNumber() - 1 == i10) {
                return i11;
            }
        }
        return -1;
    }

    public String findSheetNameFromExternSheet(int i10) {
        return this.workbook.findSheetNameFromExternSheet(i10);
    }

    @Override // org.apache.poi.ss.usermodel.Workbook
    public int getActiveSheetIndex() {
        return this.workbook.getWindowOne().getActiveSheetIndex();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public List<HSSFObjectData> getAllEmbeddedObjects() {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < getNumberOfSheets(); i10++) {
            getAllEmbeddedObjects(getSheetAt(i10), arrayList);
        }
        return arrayList;
    }

    @Override // org.apache.poi.ss.usermodel.Workbook
    public List<HSSFPictureData> getAllPictures() {
        ArrayList arrayList = new ArrayList();
        for (Record record : this.workbook.getRecords()) {
            if (record instanceof AbstractEscherHolderRecord) {
                AbstractEscherHolderRecord abstractEscherHolderRecord = (AbstractEscherHolderRecord) record;
                abstractEscherHolderRecord.decode();
                searchForPictures(abstractEscherHolderRecord.getEscherRecords(), arrayList);
            }
        }
        return arrayList;
    }

    public boolean getBackupFlag() {
        return this.workbook.getBackupRecord().getBackup() != 0;
    }

    public HSSFName getBuiltInName(byte b, int i10) {
        int iFindExistingBuiltinNameRecordIdx = findExistingBuiltinNameRecordIdx(i10, b);
        if (iFindExistingBuiltinNameRecordIdx < 0) {
            return null;
        }
        return this.names.get(iFindExistingBuiltinNameRecordIdx);
    }

    public byte[] getBytes() {
        if (log.check(1)) {
            log.log(1, "HSSFWorkbook.getBytes()");
        }
        HSSFSheet[] sheets = getSheets();
        int length = sheets.length;
        this.workbook.preSerialize();
        for (int i10 = 0; i10 < length; i10++) {
            sheets[i10].getSheet().preSerialize();
            sheets[i10].preSerialize();
        }
        int size = this.workbook.getSize();
        SheetRecordCollector[] sheetRecordCollectorArr = new SheetRecordCollector[length];
        for (int i11 = 0; i11 < length; i11++) {
            this.workbook.setSheetBof(i11, size);
            SheetRecordCollector sheetRecordCollector = new SheetRecordCollector();
            sheets[i11].getSheet().visitContainedRecords(sheetRecordCollector, size);
            size += sheetRecordCollector.getTotalSize();
            sheetRecordCollectorArr[i11] = sheetRecordCollector;
        }
        byte[] bArr = new byte[size];
        int iSerialize = this.workbook.serialize(0, bArr);
        for (int i12 = 0; i12 < length; i12++) {
            SheetRecordCollector sheetRecordCollector2 = sheetRecordCollectorArr[i12];
            int iSerialize2 = sheetRecordCollector2.serialize(iSerialize, bArr);
            if (iSerialize2 != sheetRecordCollector2.getTotalSize()) {
                throw new IllegalStateException(C0644w3.k(f.g(iSerialize2, "Actual serialized sheet size (", ") differs from pre-calculated size ("), sheetRecordCollector2.getTotalSize(), ") for sheet (", i12, ")"));
            }
            iSerialize += iSerialize2;
        }
        return bArr;
    }

    public HSSFPalette getCustomPalette() {
        return new HSSFPalette(this.workbook.getCustomPalette());
    }

    public short getDisplayedTab() {
        return (short) getFirstVisibleTab();
    }

    public int getExternalSheetIndex(int i10) {
        return this.workbook.checkExternSheet(i10);
    }

    @Override // org.apache.poi.ss.usermodel.Workbook
    public int getFirstVisibleTab() {
        return this.workbook.getWindowOne().getFirstVisibleTab();
    }

    @Override // org.apache.poi.ss.usermodel.Workbook
    public boolean getForceFormulaRecalculation() {
        RecalcIdRecord recalcIdRecord = (RecalcIdRecord) getWorkbook().findFirstRecordBySid((short) 449);
        return (recalcIdRecord == null || recalcIdRecord.getEngineId() == 0) ? false : true;
    }

    @Override // org.apache.poi.ss.usermodel.Workbook
    public Row.MissingCellPolicy getMissingCellPolicy() {
        return this.missingCellPolicy;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.apache.poi.ss.usermodel.Workbook
    public int getNameIndex(String str) {
        for (int i10 = 0; i10 < this.names.size(); i10++) {
            if (getNameName(i10).equalsIgnoreCase(str)) {
                return i10;
            }
        }
        return -1;
    }

    public String getNameName(int i10) {
        return getNameAt(i10).getNameName();
    }

    public NameRecord getNameRecord(int i10) {
        return getWorkbook().getNameRecord(i10);
    }

    @Override // org.apache.poi.ss.usermodel.Workbook
    public short getNumCellStyles() {
        return (short) this.workbook.getNumExFormats();
    }

    @Override // org.apache.poi.ss.usermodel.Workbook
    public short getNumberOfFonts() {
        return (short) this.workbook.getNumberOfFontRecords();
    }

    @Override // org.apache.poi.ss.usermodel.Workbook
    public int getNumberOfNames() {
        return this.names.size();
    }

    @Override // org.apache.poi.ss.usermodel.Workbook
    public int getNumberOfSheets() {
        return this._sheets.size();
    }

    @Override // org.apache.poi.ss.usermodel.Workbook
    public String getPrintArea(int i10) {
        NameRecord specificBuiltinRecord = this.workbook.getSpecificBuiltinRecord((byte) 6, i10 + 1);
        if (specificBuiltinRecord == null) {
            return null;
        }
        return HSSFFormulaParser.toFormulaString(this, specificBuiltinRecord.getNameDefinition());
    }

    public DirectoryNode getRootDirectory() {
        return this.directory;
    }

    public String getSSTString(int i10) {
        return this.workbook.getSSTString(i10).getString();
    }

    public short getSelectedTab() {
        return (short) getActiveSheetIndex();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.apache.poi.ss.usermodel.Workbook
    public int getSheetIndex(String str) {
        return this.workbook.getSheetIndex(str);
    }

    public int getSheetIndexFromExternSheetIndex(int i10) {
        return this.workbook.getSheetIndexFromExternSheetIndex(i10);
    }

    @Override // org.apache.poi.ss.usermodel.Workbook
    public String getSheetName(int i10) {
        validateSheetIndex(i10);
        return this.workbook.getSheetName(i10);
    }

    public UDFFinder getUDFFinder() {
        return this._udfFinder;
    }

    public InternalWorkbook getWorkbook() {
        return this.workbook;
    }

    public void initDrawings() {
        if (this.workbook.findDrawingGroup() == null) {
            this.workbook.createDrawingGroup();
            return;
        }
        for (int i10 = 0; i10 < getNumberOfSheets(); i10++) {
            getSheetAt(i10).getDrawingPatriarch();
        }
    }

    public void insertChartRecord() {
        this.workbook.getRecords().add(this.workbook.findFirstRecordLocBySid((short) 252), new UnknownRecord(235, new byte[]{15, 0, 0, -16, 82, 0, 0, 0, 0, 0, 6, -16, 24, 0, 0, 0, 1, 8, 0, 0, 2, 0, 0, 0, 2, 0, 0, 0, 1, 0, 0, 0, 1, 0, 0, 0, 3, 0, 0, 0, 51, 0, 11, -16, 18, 0, 0, 0, -65, 0, 8, 0, 8, 0, -127, 1, 9, 0, 0, 8, -64, 1, 64, 0, 0, 8, 64, 0, 30, -15, 16, 0, 0, 0, 13, 0, 0, 8, 12, 0, 0, 8, 23, 0, 0, 8, -9, 0, 0, 16}));
    }

    @Override // org.apache.poi.ss.usermodel.Workbook
    public boolean isHidden() {
        return this.workbook.getWindowOne().getHidden();
    }

    @Override // org.apache.poi.ss.usermodel.Workbook
    public boolean isSheetHidden(int i10) {
        validateSheetIndex(i10);
        return this.workbook.isSheetHidden(i10);
    }

    @Override // org.apache.poi.ss.usermodel.Workbook
    public boolean isSheetVeryHidden(int i10) {
        validateSheetIndex(i10);
        return this.workbook.isSheetVeryHidden(i10);
    }

    public boolean isWriteProtected() {
        return this.workbook.isWriteProtected();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.apache.poi.ss.usermodel.Workbook
    public void removeName(int i10) {
        this.names.remove(i10);
        this.workbook.removeName(i10);
    }

    @Override // org.apache.poi.ss.usermodel.Workbook
    public void removePrintArea(int i10) {
        getWorkbook().removeBuiltinRecord((byte) 6, i10 + 1);
    }

    @Override // org.apache.poi.ss.usermodel.Workbook
    public void removeSheetAt(int i10) {
        validateSheetIndex(i10);
        boolean zIsActive = getSheetAt(i10).isActive();
        boolean zIsSelected = getSheetAt(i10).isSelected();
        this._sheets.remove(i10);
        this.workbook.removeSheet(i10);
        int size = this._sheets.size();
        if (size < 1) {
            return;
        }
        if (i10 >= size) {
            i10 = size - 1;
        }
        if (zIsActive) {
            setActiveSheet(i10);
        }
        if (zIsSelected) {
            for (int i11 = 0; i11 < size; i11++) {
                if (getSheetAt(i11).isSelected()) {
                    return;
                }
            }
            setSelectedTab(i10);
        }
    }

    public void resetFontCache() {
        this.fonts = new Hashtable();
    }

    public String resolveNameXText(int i10, int i11) {
        return this.workbook.resolveNameXText(i10, i11);
    }

    @Override // org.apache.poi.ss.usermodel.Workbook
    public void setActiveSheet(int i10) {
        validateSheetIndex(i10);
        int size = this._sheets.size();
        int i11 = 0;
        while (i11 < size) {
            getSheetAt(i11).setActive(i11 == i10);
            i11++;
        }
        this.workbook.getWindowOne().setActiveSheetIndex(i10);
    }

    public void setBackupFlag(boolean z4) {
        this.workbook.getBackupRecord().setBackup(z4 ? (short) 1 : (short) 0);
    }

    public void setDisplayedTab(short s9) {
        setFirstVisibleTab(s9);
    }

    @Override // org.apache.poi.ss.usermodel.Workbook
    public void setFirstVisibleTab(int i10) {
        this.workbook.getWindowOne().setFirstVisibleTab(i10);
    }

    @Override // org.apache.poi.ss.usermodel.Workbook
    public void setForceFormulaRecalculation(boolean z4) {
        getWorkbook().getRecalcId().setEngineId(0);
    }

    @Override // org.apache.poi.ss.usermodel.Workbook
    public void setHidden(boolean z4) {
        this.workbook.getWindowOne().setHidden(z4);
    }

    @Override // org.apache.poi.ss.usermodel.Workbook
    public void setMissingCellPolicy(Row.MissingCellPolicy missingCellPolicy) {
        this.missingCellPolicy = missingCellPolicy;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.apache.poi.ss.usermodel.Workbook
    public void setPrintArea(int i10, String str) {
        int i11 = i10 + 1;
        NameRecord specificBuiltinRecord = this.workbook.getSpecificBuiltinRecord((byte) 6, i11);
        if (specificBuiltinRecord == null) {
            specificBuiltinRecord = this.workbook.createBuiltInName((byte) 6, i11);
        }
        String[] strArrSplit = COMMA_PATTERN.split(str);
        StringBuffer stringBuffer = new StringBuffer(32);
        for (int i12 = 0; i12 < strArrSplit.length; i12++) {
            if (i12 > 0) {
                stringBuffer.append(ab.b);
            }
            SheetNameFormatter.appendFormat(stringBuffer, getSheetName(i10));
            stringBuffer.append("!");
            stringBuffer.append(strArrSplit[i12]);
        }
        specificBuiltinRecord.setNameDefinition(HSSFFormulaParser.parse(stringBuffer.toString(), this, 4, i10));
    }

    @Override // org.apache.poi.ss.usermodel.Workbook
    public void setRepeatingRowsAndColumns(int i10, int i11, int i12, int i13, int i14) {
        HSSFSheet sheetAt = getSheetAt(i10);
        CellRangeAddress cellRangeAddress = i13 != -1 ? new CellRangeAddress(i13, i14, -1, -1) : null;
        CellRangeAddress cellRangeAddress2 = i11 != -1 ? new CellRangeAddress(-1, -1, i11, i12) : null;
        sheetAt.setRepeatingRows(cellRangeAddress);
        sheetAt.setRepeatingColumns(cellRangeAddress2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.apache.poi.ss.usermodel.Workbook
    public void setSelectedTab(int i10) {
        validateSheetIndex(i10);
        int size = this._sheets.size();
        int i11 = 0;
        while (true) {
            boolean z4 = true;
            if (i11 >= size) {
                this.workbook.getWindowOne().setNumSelectedTabs((short) 1);
                return;
            }
            HSSFSheet sheetAt = getSheetAt(i11);
            if (i11 != i10) {
                z4 = false;
            }
            sheetAt.setSelected(z4);
            i11++;
        }
    }

    public void setSelectedTabs(int[] iArr) {
        boolean z4;
        for (int i10 : iArr) {
            validateSheetIndex(i10);
        }
        int size = this._sheets.size();
        for (int i11 = 0; i11 < size; i11++) {
            int i12 = 0;
            while (true) {
                if (i12 >= iArr.length) {
                    z4 = false;
                    break;
                } else {
                    if (iArr[i12] == i11) {
                        z4 = true;
                        break;
                    }
                    i12++;
                }
            }
            getSheetAt(i11).setSelected(z4);
        }
        this.workbook.getWindowOne().setNumSelectedTabs((short) iArr.length);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.apache.poi.ss.usermodel.Workbook
    public void setSheetHidden(int i10, boolean z4) {
        validateSheetIndex(i10);
        this.workbook.setSheetHidden(i10, z4);
    }

    @Override // org.apache.poi.ss.usermodel.Workbook
    public void setSheetName(int i10, String str) {
        if (str == null) {
            throw new IllegalArgumentException("sheetName must not be null");
        }
        if (this.workbook.doesContainsSheetName(str, i10)) {
            throw new IllegalArgumentException("The workbook already contains a sheet with this name");
        }
        validateSheetIndex(i10);
        this.workbook.setSheetName(i10, str);
    }

    @Override // org.apache.poi.ss.usermodel.Workbook
    public void setSheetOrder(String str, int i10) {
        int sheetIndex = getSheetIndex(str);
        List<HSSFSheet> list = this._sheets;
        list.add(i10, list.remove(sheetIndex));
        this.workbook.setSheetOrder(str, i10);
        FormulaShifter formulaShifterCreateForSheetShift = FormulaShifter.createForSheetShift(sheetIndex, i10);
        Iterator<HSSFSheet> it = this._sheets.iterator();
        while (it.hasNext()) {
            it.next().getSheet().updateFormulasAfterCellShift(formulaShifterCreateForSheetShift, -1);
        }
        this.workbook.updateNamesAfterCellShift(formulaShifterCreateForSheetShift);
    }

    public void unwriteProtectWorkbook() {
        this.workbook.unwriteProtectWorkbook();
    }

    @Override // org.apache.poi.POIDocument
    public void write(OutputStream outputStream) throws IOException {
        byte[] bytes = getBytes();
        POIFSFileSystem pOIFSFileSystem = new POIFSFileSystem();
        ArrayList arrayList = new ArrayList(1);
        pOIFSFileSystem.createDocument(new ByteArrayInputStream(bytes), "Workbook");
        writeProperties(pOIFSFileSystem, arrayList);
        if (this.preserveNodes) {
            arrayList.add("Workbook");
            arrayList.add("WORKBOOK");
            copyNodes(this.directory, pOIFSFileSystem.getRoot(), arrayList);
            pOIFSFileSystem.getRoot().setStorageClsid(this.directory.getStorageClsid());
        }
        pOIFSFileSystem.writeFilesystem(outputStream);
    }

    public void writeProtectWorkbook(String str, String str2) {
        this.workbook.writeProtectWorkbook(str, str2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    private HSSFWorkbook(InternalWorkbook internalWorkbook) {
        super((DirectoryNode) null);
        this.missingCellPolicy = Row.RETURN_NULL_AND_BLANK;
        this._udfFinder = UDFFinder.DEFAULT;
        this.workbook = internalWorkbook;
        this._sheets = new ArrayList(3);
        this.names = new ArrayList<>(3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: cloneSheet(I)Lorg/apache/poi/ss/usermodel/Sheet; */
    @Override // org.apache.poi.ss.usermodel.Workbook
    public HSSFSheet cloneSheet(int i10) {
        validateSheetIndex(i10);
        HSSFSheet hSSFSheet = this._sheets.get(i10);
        String sheetName = this.workbook.getSheetName(i10);
        HSSFSheet hSSFSheetCloneSheet = hSSFSheet.cloneSheet(this);
        hSSFSheetCloneSheet.setSelected(false);
        hSSFSheetCloneSheet.setActive(false);
        String uniqueSheetName = getUniqueSheetName(sheetName);
        int size = this._sheets.size();
        this._sheets.add(hSSFSheetCloneSheet);
        this.workbook.setSheetName(size, uniqueSheetName);
        int iFindExistingBuiltinNameRecordIdx = findExistingBuiltinNameRecordIdx(i10, (byte) 13);
        if (iFindExistingBuiltinNameRecordIdx != -1) {
            this.names.add(new HSSFName(this, this.workbook.cloneFilter(iFindExistingBuiltinNameRecordIdx, size)));
        }
        return hSSFSheetCloneSheet;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: createCellStyle()Lorg/apache/poi/ss/usermodel/CellStyle; */
    @Override // org.apache.poi.ss.usermodel.Workbook
    public HSSFCellStyle createCellStyle() {
        if (this.workbook.getNumExFormats() == MAX_STYLES) {
            throw new IllegalStateException("The maximum number of cell styles was exceeded. You can define up to 4000 styles in a .xls workbook");
        }
        return new HSSFCellStyle((short) (getNumCellStyles() - 1), this.workbook.createCellXF(), this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: createDataFormat()Lorg/apache/poi/ss/usermodel/DataFormat; */
    @Override // org.apache.poi.ss.usermodel.Workbook
    public HSSFDataFormat createDataFormat() {
        if (this.formatter == null) {
            this.formatter = new HSSFDataFormat(this.workbook);
        }
        return this.formatter;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: createFont()Lorg/apache/poi/ss/usermodel/Font; */
    @Override // org.apache.poi.ss.usermodel.Workbook
    public HSSFFont createFont() {
        this.workbook.createNewFont();
        short numberOfFonts = (short) (getNumberOfFonts() - 1);
        if (numberOfFonts > 3) {
            numberOfFonts = (short) (numberOfFonts + 1);
        }
        if (numberOfFonts != Short.MAX_VALUE) {
            return getFontAt(numberOfFonts);
        }
        throw new IllegalArgumentException("Maximum number of fonts was exceeded");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: createName()Lorg/apache/poi/ss/usermodel/Name; */
    @Override // org.apache.poi.ss.usermodel.Workbook
    public HSSFName createName() {
        HSSFName hSSFName = new HSSFName(this, this.workbook.createName());
        this.names.add(hSSFName);
        return hSSFName;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: findFont(SSSLjava/lang/String;ZZSB)Lorg/apache/poi/ss/usermodel/Font; */
    @Override // org.apache.poi.ss.usermodel.Workbook
    public HSSFFont findFont(short s9, short s10, short s11, String str, boolean z4, boolean z7, short s12, byte b) {
        for (short s13 = 0; s13 <= getNumberOfFonts(); s13 = (short) (s13 + 1)) {
            if (s13 != 4) {
                HSSFFont fontAt = getFontAt(s13);
                if (fontAt.getBoldweight() == s9 && fontAt.getColor() == s10 && fontAt.getFontHeight() == s11 && fontAt.getFontName().equals(str) && fontAt.getItalic() == z4 && fontAt.getStrikeout() == z7 && fontAt.getTypeOffset() == s12 && fontAt.getUnderline() == b) {
                    return fontAt;
                }
            }
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: getCellStyleAt(S)Lorg/apache/poi/ss/usermodel/CellStyle; */
    @Override // org.apache.poi.ss.usermodel.Workbook
    public HSSFCellStyle getCellStyleAt(short s9) {
        return new HSSFCellStyle(s9, this.workbook.getExFormatAt(s9), this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: getCreationHelper()Lorg/apache/poi/ss/usermodel/CreationHelper; */
    @Override // org.apache.poi.ss.usermodel.Workbook
    public HSSFCreationHelper getCreationHelper() {
        return new HSSFCreationHelper(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: getFontAt(S)Lorg/apache/poi/ss/usermodel/Font; */
    @Override // org.apache.poi.ss.usermodel.Workbook
    public HSSFFont getFontAt(short s9) {
        if (this.fonts == null) {
            this.fonts = new Hashtable();
        }
        Short shValueOf = Short.valueOf(s9);
        if (this.fonts.containsKey(shValueOf)) {
            return (HSSFFont) this.fonts.get(shValueOf);
        }
        HSSFFont hSSFFont = new HSSFFont(s9, this.workbook.getFontRecordAt(s9));
        this.fonts.put(shValueOf, hSSFFont);
        return hSSFFont;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: getName(Ljava/lang/String;)Lorg/apache/poi/ss/usermodel/Name; */
    @Override // org.apache.poi.ss.usermodel.Workbook
    public HSSFName getName(String str) {
        int nameIndex = getNameIndex(str);
        if (nameIndex < 0) {
            return null;
        }
        return this.names.get(nameIndex);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: getNameAt(I)Lorg/apache/poi/ss/usermodel/Name; */
    @Override // org.apache.poi.ss.usermodel.Workbook
    public HSSFName getNameAt(int i10) {
        int size = this.names.size();
        if (size < 1) {
            throw new IllegalStateException("There are no defined names in this workbook");
        }
        if (i10 >= 0 && i10 <= size) {
            return this.names.get(i10);
        }
        StringBuilder sbG = f.g(i10, "Specified name index ", " is outside the allowable range (0..");
        sbG.append(size - 1);
        sbG.append(").");
        throw new IllegalArgumentException(sbG.toString());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: getSheet(Ljava/lang/String;)Lorg/apache/poi/ss/usermodel/Sheet; */
    @Override // org.apache.poi.ss.usermodel.Workbook
    public HSSFSheet getSheet(String str) {
        HSSFSheet hSSFSheet = null;
        for (int i10 = 0; i10 < this._sheets.size(); i10++) {
            if (this.workbook.getSheetName(i10).equalsIgnoreCase(str)) {
                hSSFSheet = this._sheets.get(i10);
            }
        }
        return hSSFSheet;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: getSheetAt(I)Lorg/apache/poi/ss/usermodel/Sheet; */
    @Override // org.apache.poi.ss.usermodel.Workbook
    public HSSFSheet getSheetAt(int i10) {
        validateSheetIndex(i10);
        return this._sheets.get(i10);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // org.apache.poi.ss.usermodel.Workbook
    public int getSheetIndex(Sheet sheet) {
        for (int i10 = 0; i10 < this._sheets.size(); i10++) {
            if (this._sheets.get(i10) == sheet) {
                return i10;
            }
        }
        return -1;
    }

    /* JADX DEBUG: Method merged with bridge method: createSheet()Lorg/apache/poi/ss/usermodel/Sheet; */
    @Override // org.apache.poi.ss.usermodel.Workbook
    public HSSFSheet createSheet() {
        HSSFSheet hSSFSheet = new HSSFSheet(this);
        this._sheets.add(hSSFSheet);
        this.workbook.setSheetName(this._sheets.size() - 1, "Sheet" + (this._sheets.size() - 1));
        boolean z4 = this._sheets.size() == 1;
        hSSFSheet.setSelected(z4);
        hSSFSheet.setActive(z4);
        return hSSFSheet;
    }

    @Override // org.apache.poi.ss.usermodel.Workbook
    public void removeName(String str) {
        removeName(getNameIndex(str));
    }

    @Override // org.apache.poi.ss.usermodel.Workbook
    public void setSheetHidden(int i10, int i11) {
        validateSheetIndex(i10);
        WorkbookUtil.validateSheetState(i11);
        this.workbook.setSheetHidden(i10, i11);
    }

    private void getAllEmbeddedObjects(HSSFSheet hSSFSheet, List<HSSFObjectData> list) {
        HSSFPatriarch drawingPatriarch = hSSFSheet.getDrawingPatriarch();
        if (drawingPatriarch == null) {
            return;
        }
        for (HSSFShape hSSFShape : drawingPatriarch.getChildren()) {
            if (hSSFShape instanceof HSSFObjectData) {
                list.add((HSSFObjectData) hSSFShape);
            }
        }
    }

    public int getNameIndex(HSSFName hSSFName) {
        for (int i10 = 0; i10 < this.names.size(); i10++) {
            if (hSSFName == this.names.get(i10)) {
                return i10;
            }
        }
        return -1;
    }

    public void removeName(HSSFName hSSFName) {
        removeName(getNameIndex(hSSFName));
    }

    public void setSelectedTab(short s9) {
        setSelectedTab((int) s9);
    }

    public HSSFWorkbook(POIFSFileSystem pOIFSFileSystem) throws IOException {
        this(pOIFSFileSystem, true);
    }

    public HSSFWorkbook(POIFSFileSystem pOIFSFileSystem, boolean z4) throws IOException {
        this(pOIFSFileSystem.getRoot(), pOIFSFileSystem, z4);
    }

    /* JADX DEBUG: Method merged with bridge method: createSheet(Ljava/lang/String;)Lorg/apache/poi/ss/usermodel/Sheet; */
    @Override // org.apache.poi.ss.usermodel.Workbook
    public HSSFSheet createSheet(String str) {
        if (str != null) {
            if (!this.workbook.doesContainsSheetName(str, this._sheets.size())) {
                HSSFSheet hSSFSheet = new HSSFSheet(this);
                this.workbook.setSheetName(this._sheets.size(), str);
                this._sheets.add(hSSFSheet);
                boolean z4 = this._sheets.size() == 1;
                hSSFSheet.setSelected(z4);
                hSSFSheet.setActive(z4);
                return hSSFSheet;
            }
            throw new IllegalArgumentException("The workbook already contains a sheet of this name");
        }
        throw new IllegalArgumentException("sheetName must not be null");
    }

    public HSSFWorkbook(DirectoryNode directoryNode, POIFSFileSystem pOIFSFileSystem, boolean z4) throws IOException {
        this(directoryNode, z4);
    }

    public HSSFWorkbook(DirectoryNode directoryNode, boolean z4) throws IOException {
        super(directoryNode);
        this.missingCellPolicy = Row.RETURN_NULL_AND_BLANK;
        this._udfFinder = UDFFinder.DEFAULT;
        String workbookDirEntryName = getWorkbookDirEntryName(directoryNode);
        this.preserveNodes = z4;
        if (!z4) {
            this.directory = null;
        }
        this._sheets = new ArrayList(3);
        this.names = new ArrayList<>(3);
        List<Record> listCreateRecords = RecordFactory.createRecords(directoryNode.createDocumentInputStream(workbookDirEntryName));
        InternalWorkbook internalWorkbookCreateWorkbook = InternalWorkbook.createWorkbook(listCreateRecords);
        this.workbook = internalWorkbookCreateWorkbook;
        setPropertiesFromWorkbook(internalWorkbookCreateWorkbook);
        int numRecords = this.workbook.getNumRecords();
        convertLabelRecords(listCreateRecords, numRecords);
        RecordStream recordStream = new RecordStream(listCreateRecords, numRecords);
        while (recordStream.hasNext()) {
            this._sheets.add(new HSSFSheet(this, InternalSheet.createSheet(recordStream)));
        }
        for (int i10 = 0; i10 < this.workbook.getNumNames(); i10++) {
            NameRecord nameRecord = this.workbook.getNameRecord(i10);
            this.names.add(new HSSFName(this, nameRecord, this.workbook.getNameCommentRecord(nameRecord)));
        }
    }

    @Override // org.apache.poi.ss.usermodel.Workbook
    public void setPrintArea(int i10, int i11, int i12, int i13, int i14) {
        String asString = new CellReference(i13, i11, true, true).formatAsString();
        CellReference cellReference = new CellReference(i14, i12, true, true);
        StringBuilder sbI = H2.i(asString, ":");
        sbI.append(cellReference.formatAsString());
        setPrintArea(i10, sbI.toString());
    }

    public HSSFWorkbook(InputStream inputStream) throws IOException {
        this(inputStream, true);
    }

    public HSSFWorkbook(InputStream inputStream, boolean z4) throws IOException {
        this(new POIFSFileSystem(inputStream), z4);
    }
}
