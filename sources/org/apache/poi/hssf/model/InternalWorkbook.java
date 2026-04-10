package org.apache.poi.hssf.model;

import A.B2;
import A.C0644w3;
import A.O;
import A.W;
import A.X;
import K2.j;
import androidx.concurrent.futures.a;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.arcsoft.camera.wideselfie.ArcWideSelfieDef;
import java.security.AccessControlException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.apache.poi.ddf.EscherBSERecord;
import org.apache.poi.ddf.EscherBoolProperty;
import org.apache.poi.ddf.EscherContainerRecord;
import org.apache.poi.ddf.EscherDgRecord;
import org.apache.poi.ddf.EscherDggRecord;
import org.apache.poi.ddf.EscherOptRecord;
import org.apache.poi.ddf.EscherProperties;
import org.apache.poi.ddf.EscherRGBProperty;
import org.apache.poi.ddf.EscherRecord;
import org.apache.poi.ddf.EscherSimpleProperty;
import org.apache.poi.ddf.EscherSpRecord;
import org.apache.poi.ddf.EscherSplitMenuColorsRecord;
import org.apache.poi.hssf.record.BOFRecord;
import org.apache.poi.hssf.record.BackupRecord;
import org.apache.poi.hssf.record.BookBoolRecord;
import org.apache.poi.hssf.record.BoundSheetRecord;
import org.apache.poi.hssf.record.CodepageRecord;
import org.apache.poi.hssf.record.CountryRecord;
import org.apache.poi.hssf.record.DSFRecord;
import org.apache.poi.hssf.record.DateWindow1904Record;
import org.apache.poi.hssf.record.DrawingGroupRecord;
import org.apache.poi.hssf.record.EOFRecord;
import org.apache.poi.hssf.record.EscherAggregate;
import org.apache.poi.hssf.record.ExtSSTRecord;
import org.apache.poi.hssf.record.ExtendedFormatRecord;
import org.apache.poi.hssf.record.FileSharingRecord;
import org.apache.poi.hssf.record.FnGroupCountRecord;
import org.apache.poi.hssf.record.FontRecord;
import org.apache.poi.hssf.record.FormatRecord;
import org.apache.poi.hssf.record.HideObjRecord;
import org.apache.poi.hssf.record.HyperlinkRecord;
import org.apache.poi.hssf.record.InterfaceEndRecord;
import org.apache.poi.hssf.record.InterfaceHdrRecord;
import org.apache.poi.hssf.record.MMSRecord;
import org.apache.poi.hssf.record.NameCommentRecord;
import org.apache.poi.hssf.record.NameRecord;
import org.apache.poi.hssf.record.PaletteRecord;
import org.apache.poi.hssf.record.PasswordRecord;
import org.apache.poi.hssf.record.PasswordRev4Record;
import org.apache.poi.hssf.record.PrecisionRecord;
import org.apache.poi.hssf.record.ProtectRecord;
import org.apache.poi.hssf.record.ProtectionRev4Record;
import org.apache.poi.hssf.record.RecalcIdRecord;
import org.apache.poi.hssf.record.Record;
import org.apache.poi.hssf.record.RefreshAllRecord;
import org.apache.poi.hssf.record.SSTRecord;
import org.apache.poi.hssf.record.StyleRecord;
import org.apache.poi.hssf.record.TabIdRecord;
import org.apache.poi.hssf.record.UseSelFSRecord;
import org.apache.poi.hssf.record.WindowOneRecord;
import org.apache.poi.hssf.record.WindowProtectRecord;
import org.apache.poi.hssf.record.WriteAccessRecord;
import org.apache.poi.hssf.record.WriteProtectRecord;
import org.apache.poi.hssf.record.common.UnicodeString;
import org.apache.poi.hssf.usermodel.HSSFFont;
import org.apache.poi.hssf.usermodel.HSSFShape;
import org.apache.poi.ss.formula.EvaluationWorkbook;
import org.apache.poi.ss.formula.FormulaShifter;
import org.apache.poi.ss.formula.ptg.Area3DPtg;
import org.apache.poi.ss.formula.ptg.NameXPtg;
import org.apache.poi.ss.formula.ptg.OperandPtg;
import org.apache.poi.ss.formula.ptg.Ptg;
import org.apache.poi.ss.formula.ptg.Ref3DPtg;
import org.apache.poi.ss.formula.udf.UDFFinder;
import org.apache.poi.ss.usermodel.BuiltinFormats;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.util.Internal;
import org.apache.poi.util.POILogFactory;
import org.apache.poi.util.POILogger;

/* JADX INFO: loaded from: classes7.dex */
@Internal
public final class InternalWorkbook {
    private static final short CODEPAGE = 1200;
    private static final int DEBUG = 1;
    private static final int MAX_SENSITIVE_SHEET_NAME_LEN = 31;
    private static final POILogger log = POILogFactory.getLogger(InternalWorkbook.class);
    private DrawingManager2 drawingManager;
    private FileSharingRecord fileShare;
    private LinkTable linkTable;
    protected SSTRecord sst;
    private WindowOneRecord windowOne;
    private WriteAccessRecord writeAccess;
    private WriteProtectRecord writeProtect;
    private final WorkbookRecordList records = new WorkbookRecordList();
    private final List<BoundSheetRecord> boundsheets = new ArrayList();
    private final List<FormatRecord> formats = new ArrayList();
    private final List<HyperlinkRecord> hyperlinks = new ArrayList();
    private int numxfs = 0;
    private int numfonts = 0;
    private int maxformatid = -1;
    private boolean uses1904datewindowing = false;
    private List<EscherBSERecord> escherBSERecords = new ArrayList();
    private final Map<String, NameCommentRecord> commentRecords = new LinkedHashMap();

    private InternalWorkbook() {
    }

    private void checkSheets(int i10) {
        if (this.boundsheets.size() <= i10) {
            if (this.boundsheets.size() + 1 <= i10) {
                throw new RuntimeException("Sheet number out of bounds!");
            }
            BoundSheetRecord boundSheetRecordCreateBoundSheet = createBoundSheet(i10);
            WorkbookRecordList workbookRecordList = this.records;
            workbookRecordList.add(workbookRecordList.getBspos() + 1, boundSheetRecordCreateBoundSheet);
            WorkbookRecordList workbookRecordList2 = this.records;
            workbookRecordList2.setBspos(workbookRecordList2.getBspos() + 1);
            this.boundsheets.add(boundSheetRecordCreateBoundSheet);
            getOrCreateLinkTable().checkExternSheet(i10);
            fixTabIdRecord();
        }
    }

    private static BOFRecord createBOF() {
        BOFRecord bOFRecord = new BOFRecord();
        bOFRecord.setVersion(BOFRecord.VERSION);
        bOFRecord.setType(5);
        bOFRecord.setBuild(BOFRecord.BUILD);
        bOFRecord.setBuildYear(BOFRecord.BUILD_YEAR);
        bOFRecord.setHistoryBitMask(65);
        bOFRecord.setRequiredVersion(6);
        return bOFRecord;
    }

    private static BackupRecord createBackup() {
        BackupRecord backupRecord = new BackupRecord();
        backupRecord.setBackup((short) 0);
        return backupRecord;
    }

    private static BookBoolRecord createBookBool() {
        BookBoolRecord bookBoolRecord = new BookBoolRecord();
        bookBoolRecord.setSaveLinkValues((short) 0);
        return bookBoolRecord;
    }

    private static BoundSheetRecord createBoundSheet(int i10) {
        return new BoundSheetRecord("Sheet" + (i10 + 1));
    }

    private static CodepageRecord createCodepage() {
        CodepageRecord codepageRecord = new CodepageRecord();
        codepageRecord.setCodepage((short) 1200);
        return codepageRecord;
    }

    private static CountryRecord createCountry() {
        CountryRecord countryRecord = new CountryRecord();
        countryRecord.setDefaultCountry((short) 1);
        if (Locale.getDefault().toString().equals("ru_RU")) {
            countryRecord.setCurrentCountry((short) 7);
        } else {
            countryRecord.setCurrentCountry((short) 1);
        }
        return countryRecord;
    }

    private static DSFRecord createDSF() {
        return new DSFRecord(false);
    }

    private static DateWindow1904Record createDateWindow1904() {
        DateWindow1904Record dateWindow1904Record = new DateWindow1904Record();
        dateWindow1904Record.setWindowing((short) 0);
        return dateWindow1904Record;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private static ExtendedFormatRecord createExtendedFormat(int i10) {
        ExtendedFormatRecord extendedFormatRecord = new ExtendedFormatRecord();
        switch (i10) {
            case 0:
                a.i(extendedFormatRecord, (short) 0, (short) 0, (short) -11, (short) 32);
                B2.j(extendedFormatRecord, (short) 0, (short) 0, (short) 0, (short) 0);
                extendedFormatRecord.setFillPaletteOptions((short) 8384);
                return extendedFormatRecord;
            case 1:
                a.i(extendedFormatRecord, (short) 1, (short) 0, (short) -11, (short) 32);
                B2.j(extendedFormatRecord, (short) -3072, (short) 0, (short) 0, (short) 0);
                extendedFormatRecord.setFillPaletteOptions((short) 8384);
                return extendedFormatRecord;
            case 2:
                a.i(extendedFormatRecord, (short) 1, (short) 0, (short) -11, (short) 32);
                B2.j(extendedFormatRecord, (short) -3072, (short) 0, (short) 0, (short) 0);
                extendedFormatRecord.setFillPaletteOptions((short) 8384);
                return extendedFormatRecord;
            case 3:
                a.i(extendedFormatRecord, (short) 2, (short) 0, (short) -11, (short) 32);
                B2.j(extendedFormatRecord, (short) -3072, (short) 0, (short) 0, (short) 0);
                extendedFormatRecord.setFillPaletteOptions((short) 8384);
                return extendedFormatRecord;
            case 4:
                a.i(extendedFormatRecord, (short) 2, (short) 0, (short) -11, (short) 32);
                B2.j(extendedFormatRecord, (short) -3072, (short) 0, (short) 0, (short) 0);
                extendedFormatRecord.setFillPaletteOptions((short) 8384);
                return extendedFormatRecord;
            case 5:
                a.i(extendedFormatRecord, (short) 0, (short) 0, (short) -11, (short) 32);
                B2.j(extendedFormatRecord, (short) -3072, (short) 0, (short) 0, (short) 0);
                extendedFormatRecord.setFillPaletteOptions((short) 8384);
                return extendedFormatRecord;
            case 6:
                a.i(extendedFormatRecord, (short) 0, (short) 0, (short) -11, (short) 32);
                B2.j(extendedFormatRecord, (short) -3072, (short) 0, (short) 0, (short) 0);
                extendedFormatRecord.setFillPaletteOptions((short) 8384);
                return extendedFormatRecord;
            case 7:
                a.i(extendedFormatRecord, (short) 0, (short) 0, (short) -11, (short) 32);
                B2.j(extendedFormatRecord, (short) -3072, (short) 0, (short) 0, (short) 0);
                extendedFormatRecord.setFillPaletteOptions((short) 8384);
                return extendedFormatRecord;
            case 8:
                a.i(extendedFormatRecord, (short) 0, (short) 0, (short) -11, (short) 32);
                B2.j(extendedFormatRecord, (short) -3072, (short) 0, (short) 0, (short) 0);
                extendedFormatRecord.setFillPaletteOptions((short) 8384);
                return extendedFormatRecord;
            case 9:
                a.i(extendedFormatRecord, (short) 0, (short) 0, (short) -11, (short) 32);
                B2.j(extendedFormatRecord, (short) -3072, (short) 0, (short) 0, (short) 0);
                extendedFormatRecord.setFillPaletteOptions((short) 8384);
                return extendedFormatRecord;
            case 10:
                a.i(extendedFormatRecord, (short) 0, (short) 0, (short) -11, (short) 32);
                B2.j(extendedFormatRecord, (short) -3072, (short) 0, (short) 0, (short) 0);
                extendedFormatRecord.setFillPaletteOptions((short) 8384);
                return extendedFormatRecord;
            case 11:
                a.i(extendedFormatRecord, (short) 0, (short) 0, (short) -11, (short) 32);
                B2.j(extendedFormatRecord, (short) -3072, (short) 0, (short) 0, (short) 0);
                extendedFormatRecord.setFillPaletteOptions((short) 8384);
                return extendedFormatRecord;
            case 12:
                a.i(extendedFormatRecord, (short) 0, (short) 0, (short) -11, (short) 32);
                B2.j(extendedFormatRecord, (short) -3072, (short) 0, (short) 0, (short) 0);
                extendedFormatRecord.setFillPaletteOptions((short) 8384);
                return extendedFormatRecord;
            case 13:
                a.i(extendedFormatRecord, (short) 0, (short) 0, (short) -11, (short) 32);
                B2.j(extendedFormatRecord, (short) -3072, (short) 0, (short) 0, (short) 0);
                extendedFormatRecord.setFillPaletteOptions((short) 8384);
                return extendedFormatRecord;
            case 14:
                a.i(extendedFormatRecord, (short) 0, (short) 0, (short) -11, (short) 32);
                B2.j(extendedFormatRecord, (short) -3072, (short) 0, (short) 0, (short) 0);
                extendedFormatRecord.setFillPaletteOptions((short) 8384);
                return extendedFormatRecord;
            case 15:
                a.i(extendedFormatRecord, (short) 0, (short) 0, (short) 1, (short) 32);
                B2.j(extendedFormatRecord, (short) 0, (short) 0, (short) 0, (short) 0);
                extendedFormatRecord.setFillPaletteOptions((short) 8384);
                return extendedFormatRecord;
            case 16:
                a.i(extendedFormatRecord, (short) 1, (short) 43, (short) -11, (short) 32);
                B2.j(extendedFormatRecord, (short) -2048, (short) 0, (short) 0, (short) 0);
                extendedFormatRecord.setFillPaletteOptions((short) 8384);
                return extendedFormatRecord;
            case 17:
                a.i(extendedFormatRecord, (short) 1, (short) 41, (short) -11, (short) 32);
                B2.j(extendedFormatRecord, (short) -2048, (short) 0, (short) 0, (short) 0);
                extendedFormatRecord.setFillPaletteOptions((short) 8384);
                return extendedFormatRecord;
            case 18:
                a.i(extendedFormatRecord, (short) 1, (short) 44, (short) -11, (short) 32);
                B2.j(extendedFormatRecord, (short) -2048, (short) 0, (short) 0, (short) 0);
                extendedFormatRecord.setFillPaletteOptions((short) 8384);
                return extendedFormatRecord;
            case 19:
                a.i(extendedFormatRecord, (short) 1, (short) 42, (short) -11, (short) 32);
                B2.j(extendedFormatRecord, (short) -2048, (short) 0, (short) 0, (short) 0);
                extendedFormatRecord.setFillPaletteOptions((short) 8384);
                return extendedFormatRecord;
            case 20:
                a.i(extendedFormatRecord, (short) 1, (short) 9, (short) -11, (short) 32);
                B2.j(extendedFormatRecord, (short) -2048, (short) 0, (short) 0, (short) 0);
                extendedFormatRecord.setFillPaletteOptions((short) 8384);
                return extendedFormatRecord;
            case 21:
                a.i(extendedFormatRecord, (short) 5, (short) 0, (short) 1, (short) 32);
                B2.j(extendedFormatRecord, (short) 2048, (short) 0, (short) 0, (short) 0);
                extendedFormatRecord.setFillPaletteOptions((short) 8384);
                return extendedFormatRecord;
            case 22:
                a.i(extendedFormatRecord, (short) 6, (short) 0, (short) 1, (short) 32);
                B2.j(extendedFormatRecord, (short) 23552, (short) 0, (short) 0, (short) 0);
                extendedFormatRecord.setFillPaletteOptions((short) 8384);
                return extendedFormatRecord;
            case 23:
                a.i(extendedFormatRecord, (short) 0, (short) 49, (short) 1, (short) 32);
                B2.j(extendedFormatRecord, (short) 23552, (short) 0, (short) 0, (short) 0);
                extendedFormatRecord.setFillPaletteOptions((short) 8384);
                return extendedFormatRecord;
            case 24:
                a.i(extendedFormatRecord, (short) 0, (short) 8, (short) 1, (short) 32);
                B2.j(extendedFormatRecord, (short) 23552, (short) 0, (short) 0, (short) 0);
                extendedFormatRecord.setFillPaletteOptions((short) 8384);
                return extendedFormatRecord;
            case 25:
                a.i(extendedFormatRecord, (short) 6, (short) 8, (short) 1, (short) 32);
                B2.j(extendedFormatRecord, (short) 23552, (short) 0, (short) 0, (short) 0);
                extendedFormatRecord.setFillPaletteOptions((short) 8384);
                return extendedFormatRecord;
            default:
                return extendedFormatRecord;
        }
    }

    private static ExtSSTRecord createExtendedSST() {
        ExtSSTRecord extSSTRecord = new ExtSSTRecord();
        extSSTRecord.setNumStringsPerBucket((short) 8);
        return extSSTRecord;
    }

    private static FnGroupCountRecord createFnGroupCount() {
        FnGroupCountRecord fnGroupCountRecord = new FnGroupCountRecord();
        fnGroupCountRecord.setCount((short) 14);
        return fnGroupCountRecord;
    }

    private static FontRecord createFont() {
        FontRecord fontRecord = new FontRecord();
        fontRecord.setFontHeight(EscherAggregate.ST_ACTIONBUTTONMOVIE);
        fontRecord.setAttributes((short) 0);
        fontRecord.setColorPaletteIndex(Font.COLOR_NORMAL);
        fontRecord.setBoldWeight((short) 400);
        fontRecord.setFontName(HSSFFont.FONT_ARIAL);
        return fontRecord;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static FormatRecord createFormat(int i10) {
        switch (i10) {
            case 0:
                return new FormatRecord(5, BuiltinFormats.getBuiltinFormat(5));
            case 1:
                return new FormatRecord(6, BuiltinFormats.getBuiltinFormat(6));
            case 2:
                return new FormatRecord(7, BuiltinFormats.getBuiltinFormat(7));
            case 3:
                return new FormatRecord(8, BuiltinFormats.getBuiltinFormat(8));
            case 4:
                return new FormatRecord(42, BuiltinFormats.getBuiltinFormat(42));
            case 5:
                return new FormatRecord(41, BuiltinFormats.getBuiltinFormat(41));
            case 6:
                return new FormatRecord(44, BuiltinFormats.getBuiltinFormat(44));
            case 7:
                return new FormatRecord(43, BuiltinFormats.getBuiltinFormat(43));
            default:
                throw new IllegalArgumentException(C0644w3.i("Unexpected id ", i10));
        }
    }

    private static HideObjRecord createHideObj() {
        HideObjRecord hideObjRecord = new HideObjRecord();
        hideObjRecord.setHideObj((short) 0);
        return hideObjRecord;
    }

    private static MMSRecord createMMS() {
        MMSRecord mMSRecord = new MMSRecord();
        mMSRecord.setAddMenuCount((byte) 0);
        mMSRecord.setDelMenuCount((byte) 0);
        return mMSRecord;
    }

    private static PaletteRecord createPalette() {
        return new PaletteRecord();
    }

    private static PasswordRecord createPassword() {
        return new PasswordRecord(0);
    }

    private static PasswordRev4Record createPasswordRev4() {
        return new PasswordRev4Record(0);
    }

    private static PrecisionRecord createPrecision() {
        PrecisionRecord precisionRecord = new PrecisionRecord();
        precisionRecord.setFullPrecision(true);
        return precisionRecord;
    }

    private static ProtectRecord createProtect() {
        return new ProtectRecord(false);
    }

    private static ProtectionRev4Record createProtectionRev4() {
        return new ProtectionRev4Record(false);
    }

    private static RefreshAllRecord createRefreshAll() {
        return new RefreshAllRecord(false);
    }

    private static StyleRecord createStyle(int i10) {
        StyleRecord styleRecord = new StyleRecord();
        if (i10 == 0) {
            styleRecord.setXFIndex(16);
            styleRecord.setBuiltinStyle(3);
            styleRecord.setOutlineStyleLevel(-1);
        } else if (i10 == 1) {
            styleRecord.setXFIndex(17);
            styleRecord.setBuiltinStyle(6);
            styleRecord.setOutlineStyleLevel(-1);
        } else if (i10 == 2) {
            styleRecord.setXFIndex(18);
            styleRecord.setBuiltinStyle(4);
            styleRecord.setOutlineStyleLevel(-1);
        } else if (i10 == 3) {
            styleRecord.setXFIndex(19);
            styleRecord.setBuiltinStyle(7);
            styleRecord.setOutlineStyleLevel(-1);
        } else if (i10 == 4) {
            styleRecord.setXFIndex(0);
            styleRecord.setBuiltinStyle(0);
            styleRecord.setOutlineStyleLevel(-1);
        } else if (i10 == 5) {
            styleRecord.setXFIndex(20);
            styleRecord.setBuiltinStyle(5);
            styleRecord.setOutlineStyleLevel(-1);
        }
        return styleRecord;
    }

    private static TabIdRecord createTabId() {
        return new TabIdRecord();
    }

    private static UseSelFSRecord createUseSelFS() {
        return new UseSelFSRecord(false);
    }

    private static WindowOneRecord createWindowOne() {
        WindowOneRecord windowOneRecord = new WindowOneRecord();
        windowOneRecord.setHorizontalHold((short) 360);
        windowOneRecord.setVerticalHold((short) 270);
        windowOneRecord.setWidth((short) 14940);
        windowOneRecord.setHeight((short) 9150);
        windowOneRecord.setOptions((short) 56);
        windowOneRecord.setActiveSheetIndex(0);
        windowOneRecord.setFirstVisibleTab(0);
        windowOneRecord.setNumSelectedTabs((short) 1);
        windowOneRecord.setTabWidthRatio((short) 600);
        return windowOneRecord;
    }

    private static WindowProtectRecord createWindowProtect() {
        return new WindowProtectRecord(false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:100:0x0208, code lost:
    
        if (r0.windowOne != null) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x020a, code lost:
    
        r0.windowOne = createWindowOne();
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x0210, code lost:
    
        r9 = org.apache.poi.hssf.model.InternalWorkbook.log;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x0216, code lost:
    
        if (r9.check(1) == false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x0218, code lost:
    
        r9.log(1, "exit create workbook from existing file function");
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x021d, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x01eb, code lost:
    
        if (r4 >= r9.size()) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x01ed, code lost:
    
        r2 = r9.get(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x01f9, code lost:
    
        if (r2.getSid() == 440) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x01fc, code lost:
    
        r0.hyperlinks.add((org.apache.poi.hssf.record.HyperlinkRecord) r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0203, code lost:
    
        r4 = r4 + 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static InternalWorkbook createWorkbook(List<Record> list) {
        POILogger pOILogger = log;
        if (pOILogger.check(1)) {
            pOILogger.log(1, "Workbook (readfile) created with reclen=", Integer.valueOf(list.size()));
        }
        InternalWorkbook internalWorkbook = new InternalWorkbook();
        ArrayList arrayList = new ArrayList(list.size() / 3);
        internalWorkbook.records.setRecords(arrayList);
        int recordCount = 0;
        while (true) {
            if (recordCount < list.size()) {
                Record record = list.get(recordCount);
                if (record.getSid() == 10) {
                    arrayList.add(record);
                    POILogger pOILogger2 = log;
                    if (pOILogger2.check(1)) {
                        W.k("found workbook eof record at ", recordCount, pOILogger2, 1);
                    }
                } else {
                    switch (record.getSid()) {
                        case 18:
                            POILogger pOILogger3 = log;
                            if (pOILogger3.check(1)) {
                                W.k("found protect record at ", recordCount, pOILogger3, 1);
                            }
                            internalWorkbook.records.setProtpos(recordCount);
                            break;
                        case 23:
                            throw new RuntimeException("Extern sheet is part of LinkTable");
                        case 24:
                        case 430:
                            POILogger pOILogger4 = log;
                            if (pOILogger4.check(1)) {
                                W.k("found SupBook record at ", recordCount, pOILogger4, 1);
                            }
                            LinkTable linkTable = new LinkTable(list, recordCount, internalWorkbook.records, internalWorkbook.commentRecords);
                            internalWorkbook.linkTable = linkTable;
                            recordCount += linkTable.getRecordCount() - 1;
                            continue;
                            recordCount++;
                            break;
                        case 34:
                            POILogger pOILogger5 = log;
                            if (pOILogger5.check(1)) {
                                W.k("found datewindow1904 record at ", recordCount, pOILogger5, 1);
                            }
                            internalWorkbook.uses1904datewindowing = ((DateWindow1904Record) record).getWindowing() == 1;
                            break;
                        case 49:
                            POILogger pOILogger6 = log;
                            if (pOILogger6.check(1)) {
                                W.k("found font record at ", recordCount, pOILogger6, 1);
                            }
                            internalWorkbook.records.setFontpos(recordCount);
                            internalWorkbook.numfonts++;
                            break;
                        case 61:
                            POILogger pOILogger7 = log;
                            if (pOILogger7.check(1)) {
                                W.k("found WindowOneRecord at ", recordCount, pOILogger7, 1);
                            }
                            internalWorkbook.windowOne = (WindowOneRecord) record;
                            break;
                        case 64:
                            POILogger pOILogger8 = log;
                            if (pOILogger8.check(1)) {
                                W.k("found backup record at ", recordCount, pOILogger8, 1);
                            }
                            internalWorkbook.records.setBackuppos(recordCount);
                            break;
                        case 91:
                            POILogger pOILogger9 = log;
                            if (pOILogger9.check(1)) {
                                W.k("found FileSharing at ", recordCount, pOILogger9, 1);
                            }
                            internalWorkbook.fileShare = (FileSharingRecord) record;
                            break;
                        case 92:
                            POILogger pOILogger10 = log;
                            if (pOILogger10.check(1)) {
                                W.k("found WriteAccess at ", recordCount, pOILogger10, 1);
                            }
                            internalWorkbook.writeAccess = (WriteAccessRecord) record;
                            break;
                        case 133:
                            POILogger pOILogger11 = log;
                            if (pOILogger11.check(1)) {
                                W.k("found boundsheet record at ", recordCount, pOILogger11, 1);
                            }
                            internalWorkbook.boundsheets.add((BoundSheetRecord) record);
                            internalWorkbook.records.setBspos(recordCount);
                            break;
                        case 134:
                            POILogger pOILogger12 = log;
                            if (pOILogger12.check(1)) {
                                W.k("found WriteProtect at ", recordCount, pOILogger12, 1);
                            }
                            internalWorkbook.writeProtect = (WriteProtectRecord) record;
                            break;
                        case 146:
                            POILogger pOILogger13 = log;
                            if (pOILogger13.check(1)) {
                                W.k("found palette record at ", recordCount, pOILogger13, 1);
                            }
                            internalWorkbook.records.setPalettepos(recordCount);
                            break;
                        case 224:
                            POILogger pOILogger14 = log;
                            if (pOILogger14.check(1)) {
                                W.k("found XF record at ", recordCount, pOILogger14, 1);
                            }
                            internalWorkbook.records.setXfpos(recordCount);
                            internalWorkbook.numxfs++;
                            break;
                        case 252:
                            POILogger pOILogger15 = log;
                            if (pOILogger15.check(1)) {
                                W.k("found sst record at ", recordCount, pOILogger15, 1);
                            }
                            internalWorkbook.sst = (SSTRecord) record;
                            break;
                        case TypedValues.AttributesType.TYPE_EASING /* 317 */:
                            POILogger pOILogger16 = log;
                            if (pOILogger16.check(1)) {
                                W.k("found tabid record at ", recordCount, pOILogger16, 1);
                            }
                            internalWorkbook.records.setTabpos(recordCount);
                            break;
                        case 1054:
                            POILogger pOILogger17 = log;
                            if (pOILogger17.check(1)) {
                                W.k("found format record at ", recordCount, pOILogger17, 1);
                            }
                            FormatRecord formatRecord = (FormatRecord) record;
                            internalWorkbook.formats.add(formatRecord);
                            internalWorkbook.maxformatid = internalWorkbook.maxformatid >= formatRecord.getIndexCode() ? internalWorkbook.maxformatid : formatRecord.getIndexCode();
                            break;
                        case 2196:
                            NameCommentRecord nameCommentRecord = (NameCommentRecord) record;
                            POILogger pOILogger18 = log;
                            if (pOILogger18.check(1)) {
                                W.k("found NameComment at ", recordCount, pOILogger18, 1);
                            }
                            internalWorkbook.commentRecords.put(nameCommentRecord.getNameText(), nameCommentRecord);
                            break;
                    }
                    arrayList.add(record);
                    recordCount++;
                }
            }
        }
    }

    private static WriteAccessRecord createWriteAccess() {
        WriteAccessRecord writeAccessRecord = new WriteAccessRecord();
        try {
            String property = System.getProperty("user.name");
            if (property == null) {
                property = "POI";
            }
            writeAccessRecord.setUsername(property);
        } catch (AccessControlException unused) {
            writeAccessRecord.setUsername("POI");
        }
        return writeAccessRecord;
    }

    private int fixTabIdRecord() {
        WorkbookRecordList workbookRecordList = this.records;
        TabIdRecord tabIdRecord = (TabIdRecord) workbookRecordList.get(workbookRecordList.getTabpos());
        int recordSize = tabIdRecord.getRecordSize();
        int size = this.boundsheets.size();
        short[] sArr = new short[size];
        for (short s9 = 0; s9 < size; s9 = (short) (s9 + 1)) {
            sArr[s9] = s9;
        }
        tabIdRecord.setTabIdArray(sArr);
        return tabIdRecord.getRecordSize() - recordSize;
    }

    private BoundSheetRecord getBoundSheetRec(int i10) {
        return this.boundsheets.get(i10);
    }

    private LinkTable getOrCreateLinkTable() {
        if (this.linkTable == null) {
            this.linkTable = new LinkTable((short) getNumSheets(), this.records);
        }
        return this.linkTable;
    }

    public int addBSERecord(EscherBSERecord escherBSERecord) {
        EscherContainerRecord escherContainerRecord;
        createDrawingGroup();
        this.escherBSERecords.add(escherBSERecord);
        EscherContainerRecord escherContainerRecord2 = (EscherContainerRecord) ((DrawingGroupRecord) getRecords().get(findFirstRecordLocBySid(DrawingGroupRecord.sid))).getEscherRecord(0);
        if (escherContainerRecord2.getChild(1).getRecordId() == -4095) {
            escherContainerRecord = (EscherContainerRecord) escherContainerRecord2.getChild(1);
        } else {
            EscherContainerRecord escherContainerRecord3 = new EscherContainerRecord();
            escherContainerRecord3.setRecordId(EscherContainerRecord.BSTORE_CONTAINER);
            List<EscherRecord> childRecords = escherContainerRecord2.getChildRecords();
            childRecords.add(1, escherContainerRecord3);
            escherContainerRecord2.setChildRecords(childRecords);
            escherContainerRecord = escherContainerRecord3;
        }
        escherContainerRecord.setOptions((short) ((this.escherBSERecords.size() << 4) | 15));
        escherContainerRecord.addChildRecord(escherBSERecord);
        return this.escherBSERecords.size();
    }

    public NameRecord addName(NameRecord nameRecord) {
        getOrCreateLinkTable().addName(nameRecord);
        return nameRecord;
    }

    public int addSSTString(UnicodeString unicodeString) {
        POILogger pOILogger = log;
        if (pOILogger.check(1)) {
            pOILogger.log(1, "insert to sst string='", unicodeString);
        }
        if (this.sst == null) {
            insertSST();
        }
        return this.sst.addString(unicodeString);
    }

    public boolean changeExternalReference(String str, String str2) {
        return this.linkTable.changeExternalReference(str, str2);
    }

    public short checkExternSheet(int i10) {
        return (short) getOrCreateLinkTable().checkExternSheet(i10);
    }

    public void cloneDrawings(InternalSheet internalSheet) {
        EscherContainerRecord escherContainer;
        EscherSimpleProperty escherSimpleProperty;
        findDrawingGroup();
        DrawingManager2 drawingManager2 = this.drawingManager;
        if (drawingManager2 == null || internalSheet.aggregateDrawingRecords(drawingManager2, false) == -1 || (escherContainer = ((EscherAggregate) internalSheet.findFirstRecordBySid(EscherAggregate.sid)).getEscherContainer()) == null) {
            return;
        }
        EscherDggRecord dgg = this.drawingManager.getDgg();
        short sFindNewDrawingGroupId = this.drawingManager.findNewDrawingGroupId();
        dgg.addCluster(sFindNewDrawingGroupId, 0);
        dgg.setDrawingsSaved(dgg.getDrawingsSaved() + 1);
        Iterator<EscherRecord> childIterator = escherContainer.getChildIterator();
        EscherDgRecord escherDgRecord = null;
        while (childIterator.hasNext()) {
            EscherRecord next = childIterator.next();
            if (next instanceof EscherDgRecord) {
                EscherDgRecord escherDgRecord2 = (EscherDgRecord) next;
                escherDgRecord2.setOptions((short) (sFindNewDrawingGroupId << 4));
                escherDgRecord = escherDgRecord2;
            } else if (next instanceof EscherContainerRecord) {
                Iterator<EscherRecord> it = ((EscherContainerRecord) next).getChildRecords().iterator();
                while (it.hasNext()) {
                    for (EscherRecord escherRecord : ((EscherContainerRecord) it.next()).getChildRecords()) {
                        short recordId = escherRecord.getRecordId();
                        if (recordId == -4086) {
                            int iAllocateShapeId = this.drawingManager.allocateShapeId(sFindNewDrawingGroupId, escherDgRecord);
                            escherDgRecord.setNumShapes(escherDgRecord.getNumShapes() - 1);
                            ((EscherSpRecord) escherRecord).setShapeId(iAllocateShapeId);
                        } else if (recordId == -4085 && (escherSimpleProperty = (EscherSimpleProperty) ((EscherOptRecord) escherRecord).lookup(ArcWideSelfieDef.MAsvlOffScreen.ASVL_PAF_RGB16_B5G5R5T)) != null) {
                            EscherBSERecord bSERecord = getBSERecord(escherSimpleProperty.getPropertyValue());
                            bSERecord.setRef(bSERecord.getRef() + 1);
                        }
                    }
                }
            }
        }
    }

    public NameRecord cloneFilter(int i10, int i11) {
        NameRecord nameRecord = getNameRecord(i10);
        short sCheckExternSheet = checkExternSheet(i11);
        Ptg[] nameDefinition = nameRecord.getNameDefinition();
        for (int i12 = 0; i12 < nameDefinition.length; i12++) {
            Ptg ptg = nameDefinition[i12];
            if (ptg instanceof Area3DPtg) {
                Area3DPtg area3DPtg = (Area3DPtg) ((OperandPtg) ptg).copy();
                area3DPtg.setExternSheetIndex(sCheckExternSheet);
                nameDefinition[i12] = area3DPtg;
            } else if (ptg instanceof Ref3DPtg) {
                Ref3DPtg ref3DPtg = (Ref3DPtg) ((OperandPtg) ptg).copy();
                ref3DPtg.setExternSheetIndex(sCheckExternSheet);
                nameDefinition[i12] = ref3DPtg;
            }
        }
        NameRecord nameRecordCreateBuiltInName = createBuiltInName((byte) 13, i11 + 1);
        nameRecordCreateBuiltInName.setNameDefinition(nameDefinition);
        nameRecordCreateBuiltInName.setHidden(true);
        return nameRecordCreateBuiltInName;
    }

    public NameRecord createBuiltInName(byte b, int i10) {
        if (i10 < 0 || i10 + 1 > 32767) {
            throw new IllegalArgumentException(j.g(i10, "Sheet number [", "]is not valid "));
        }
        NameRecord nameRecord = new NameRecord(b, i10);
        if (this.linkTable.nameAlreadyExists(nameRecord)) {
            throw new RuntimeException(X.g(b, i10, "Builtin (", ") already exists for sheet (", ")"));
        }
        addName(nameRecord);
        return nameRecord;
    }

    public ExtendedFormatRecord createCellXF() {
        ExtendedFormatRecord extendedFormatRecordCreateExtendedFormat = createExtendedFormat();
        WorkbookRecordList workbookRecordList = this.records;
        workbookRecordList.add(workbookRecordList.getXfpos() + 1, extendedFormatRecordCreateExtendedFormat);
        WorkbookRecordList workbookRecordList2 = this.records;
        workbookRecordList2.setXfpos(workbookRecordList2.getXfpos() + 1);
        this.numxfs++;
        return extendedFormatRecordCreateExtendedFormat;
    }

    public void createDrawingGroup() {
        EscherContainerRecord escherContainerRecord;
        if (this.drawingManager == null) {
            EscherContainerRecord escherContainerRecord2 = new EscherContainerRecord();
            EscherDggRecord escherDggRecord = new EscherDggRecord();
            EscherOptRecord escherOptRecord = new EscherOptRecord();
            EscherSplitMenuColorsRecord escherSplitMenuColorsRecord = new EscherSplitMenuColorsRecord();
            escherContainerRecord2.setRecordId(EscherContainerRecord.DGG_CONTAINER);
            escherContainerRecord2.setOptions((short) 15);
            escherDggRecord.setRecordId(EscherDggRecord.RECORD_ID);
            escherDggRecord.setOptions((short) 0);
            escherDggRecord.setShapeIdMax(1024);
            escherDggRecord.setNumShapesSaved(0);
            escherDggRecord.setDrawingsSaved(0);
            escherDggRecord.setFileIdClusters(new EscherDggRecord.FileIdCluster[0]);
            this.drawingManager = new DrawingManager2(escherDggRecord);
            if (this.escherBSERecords.size() > 0) {
                escherContainerRecord = new EscherContainerRecord();
                escherContainerRecord.setRecordId(EscherContainerRecord.BSTORE_CONTAINER);
                escherContainerRecord.setOptions((short) (15 | (this.escherBSERecords.size() << 4)));
                Iterator<EscherBSERecord> it = this.escherBSERecords.iterator();
                while (it.hasNext()) {
                    escherContainerRecord.addChildRecord(it.next());
                }
            } else {
                escherContainerRecord = null;
            }
            escherOptRecord.setRecordId(EscherOptRecord.RECORD_ID);
            escherOptRecord.setOptions((short) 51);
            escherOptRecord.addEscherProperty(new EscherBoolProperty((short) 191, 524296));
            escherOptRecord.addEscherProperty(new EscherRGBProperty(EscherProperties.FILL__FILLCOLOR, 134217793));
            escherOptRecord.addEscherProperty(new EscherRGBProperty(EscherProperties.LINESTYLE__COLOR, HSSFShape.LINESTYLE__COLOR_DEFAULT));
            escherSplitMenuColorsRecord.setRecordId(EscherSplitMenuColorsRecord.RECORD_ID);
            escherSplitMenuColorsRecord.setOptions((short) 64);
            escherSplitMenuColorsRecord.setColor1(134217741);
            escherSplitMenuColorsRecord.setColor2(134217740);
            escherSplitMenuColorsRecord.setColor3(134217751);
            escherSplitMenuColorsRecord.setColor4(268435703);
            escherContainerRecord2.addChildRecord(escherDggRecord);
            if (escherContainerRecord != null) {
                escherContainerRecord2.addChildRecord(escherContainerRecord);
            }
            escherContainerRecord2.addChildRecord(escherOptRecord);
            escherContainerRecord2.addChildRecord(escherSplitMenuColorsRecord);
            int iFindFirstRecordLocBySid = findFirstRecordLocBySid(DrawingGroupRecord.sid);
            if (iFindFirstRecordLocBySid != -1) {
                DrawingGroupRecord drawingGroupRecord = new DrawingGroupRecord();
                drawingGroupRecord.addEscherRecord(escherContainerRecord2);
                getRecords().set(iFindFirstRecordLocBySid, drawingGroupRecord);
            } else {
                DrawingGroupRecord drawingGroupRecord2 = new DrawingGroupRecord();
                drawingGroupRecord2.addEscherRecord(escherContainerRecord2);
                getRecords().add(findFirstRecordLocBySid((short) 140) + 1, drawingGroupRecord2);
            }
        }
    }

    public NameRecord createName() {
        return addName(new NameRecord());
    }

    public FontRecord createNewFont() {
        FontRecord fontRecordCreateFont = createFont();
        WorkbookRecordList workbookRecordList = this.records;
        workbookRecordList.add(workbookRecordList.getFontpos() + 1, fontRecordCreateFont);
        WorkbookRecordList workbookRecordList2 = this.records;
        workbookRecordList2.setFontpos(workbookRecordList2.getFontpos() + 1);
        this.numfonts++;
        return fontRecordCreateFont;
    }

    public StyleRecord createStyleRecord(int i10) {
        StyleRecord styleRecord = new StyleRecord();
        styleRecord.setXFIndex(i10);
        int i11 = -1;
        for (int xfpos = this.records.getXfpos(); xfpos < this.records.size() && i11 == -1; xfpos++) {
            Record record = this.records.get(xfpos);
            if (!(record instanceof ExtendedFormatRecord) && !(record instanceof StyleRecord)) {
                i11 = xfpos;
            }
        }
        if (i11 == -1) {
            throw new IllegalStateException("No XF Records found!");
        }
        this.records.add(i11, styleRecord);
        return styleRecord;
    }

    public boolean doesContainsSheetName(String str, int i10) {
        if (str.length() > 31) {
            str = str.substring(0, 31);
        }
        for (int i11 = 0; i11 < this.boundsheets.size(); i11++) {
            BoundSheetRecord boundSheetRec = getBoundSheetRec(i11);
            if (i10 != i11) {
                String sheetname = boundSheetRec.getSheetname();
                if (sheetname.length() > 31) {
                    sheetname = sheetname.substring(0, 31);
                }
                if (str.equalsIgnoreCase(sheetname)) {
                    return true;
                }
            }
        }
        return false;
    }

    public DrawingManager2 findDrawingGroup() {
        DrawingManager2 drawingManager2 = this.drawingManager;
        if (drawingManager2 != null) {
            return drawingManager2;
        }
        Iterator<Record> it = this.records.iterator();
        while (true) {
            EscherDggRecord escherDggRecord = null;
            if (!it.hasNext()) {
                int iFindFirstRecordLocBySid = findFirstRecordLocBySid(DrawingGroupRecord.sid);
                if (iFindFirstRecordLocBySid != -1) {
                    EscherContainerRecord escherContainerRecord = null;
                    for (EscherRecord escherRecord : ((DrawingGroupRecord) this.records.get(iFindFirstRecordLocBySid)).getEscherRecords()) {
                        if (escherRecord instanceof EscherDggRecord) {
                            escherDggRecord = (EscherDggRecord) escherRecord;
                        } else if (escherRecord.getRecordId() == -4095) {
                            escherContainerRecord = (EscherContainerRecord) escherRecord;
                        }
                    }
                    if (escherDggRecord != null) {
                        this.drawingManager = new DrawingManager2(escherDggRecord);
                        if (escherContainerRecord != null) {
                            for (EscherRecord escherRecord2 : escherContainerRecord.getChildRecords()) {
                                if (escherRecord2 instanceof EscherBSERecord) {
                                    this.escherBSERecords.add((EscherBSERecord) escherRecord2);
                                }
                            }
                        }
                    }
                }
                return this.drawingManager;
            }
            Record next = it.next();
            if (next instanceof DrawingGroupRecord) {
                DrawingGroupRecord drawingGroupRecord = (DrawingGroupRecord) next;
                drawingGroupRecord.processChildRecords();
                EscherContainerRecord escherContainer = drawingGroupRecord.getEscherContainer();
                if (escherContainer == null) {
                    continue;
                } else {
                    Iterator<EscherRecord> childIterator = escherContainer.getChildIterator();
                    EscherContainerRecord escherContainerRecord2 = null;
                    while (childIterator.hasNext()) {
                        EscherRecord next2 = childIterator.next();
                        if (next2 instanceof EscherDggRecord) {
                            escherDggRecord = (EscherDggRecord) next2;
                        } else if (next2.getRecordId() == -4095) {
                            escherContainerRecord2 = (EscherContainerRecord) next2;
                        }
                    }
                    if (escherDggRecord != null) {
                        this.drawingManager = new DrawingManager2(escherDggRecord);
                        if (escherContainerRecord2 != null) {
                            for (EscherRecord escherRecord3 : escherContainerRecord2.getChildRecords()) {
                                if (escherRecord3 instanceof EscherBSERecord) {
                                    this.escherBSERecords.add((EscherBSERecord) escherRecord3);
                                }
                            }
                        }
                        return this.drawingManager;
                    }
                }
            }
        }
    }

    public Record findFirstRecordBySid(short s9) {
        for (Record record : this.records) {
            if (record.getSid() == s9) {
                return record;
            }
        }
        return null;
    }

    public int findFirstRecordLocBySid(short s9) {
        Iterator<Record> it = this.records.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            if (it.next().getSid() == s9) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    public Record findNextRecordBySid(short s9, int i10) {
        int i11 = 0;
        for (Record record : this.records) {
            if (record.getSid() == s9) {
                int i12 = i11 + 1;
                if (i11 == i10) {
                    return record;
                }
                i11 = i12;
            }
        }
        return null;
    }

    public String findSheetNameFromExternSheet(int i10) {
        int indexToInternalSheet = this.linkTable.getIndexToInternalSheet(i10);
        return (indexToInternalSheet >= 0 && indexToInternalSheet < this.boundsheets.size()) ? getSheetName(indexToInternalSheet) : "";
    }

    public EscherBSERecord getBSERecord(int i10) {
        return this.escherBSERecords.get(i10 - 1);
    }

    public BackupRecord getBackupRecord() {
        WorkbookRecordList workbookRecordList = this.records;
        return (BackupRecord) workbookRecordList.get(workbookRecordList.getBackuppos());
    }

    public PaletteRecord getCustomPalette() {
        int palettepos = this.records.getPalettepos();
        if (palettepos == -1) {
            PaletteRecord paletteRecordCreatePalette = createPalette();
            this.records.add(1, paletteRecordCreatePalette);
            this.records.setPalettepos(1);
            return paletteRecordCreatePalette;
        }
        Record record = this.records.get(palettepos);
        if (record instanceof PaletteRecord) {
            return (PaletteRecord) record;
        }
        throw new RuntimeException("InternalError: Expected PaletteRecord but got a '" + record + "'");
    }

    public DrawingManager2 getDrawingManager() {
        return this.drawingManager;
    }

    public ExtendedFormatRecord getExFormatAt(int i10) {
        return (ExtendedFormatRecord) this.records.get((this.records.getXfpos() - (this.numxfs - 1)) + i10);
    }

    public EvaluationWorkbook.ExternalName getExternalName(int i10, int i11) {
        String strResolveNameXText = this.linkTable.resolveNameXText(i10, i11);
        if (strResolveNameXText == null) {
            return null;
        }
        return new EvaluationWorkbook.ExternalName(strResolveNameXText, i11, this.linkTable.resolveNameXIx(i10, i11));
    }

    public EvaluationWorkbook.ExternalSheet getExternalSheet(int i10) {
        String[] externalBookAndSheetName = this.linkTable.getExternalBookAndSheetName(i10);
        if (externalBookAndSheetName == null) {
            return null;
        }
        return new EvaluationWorkbook.ExternalSheet(externalBookAndSheetName[0], externalBookAndSheetName[1]);
    }

    public int getExternalSheetIndex(String str, String str2) {
        return getOrCreateLinkTable().getExternalSheetIndex(str, str2);
    }

    public FileSharingRecord getFileSharing() {
        if (this.fileShare == null) {
            this.fileShare = new FileSharingRecord();
            int i10 = 0;
            while (i10 < this.records.size() && !(this.records.get(i10) instanceof WriteAccessRecord)) {
                i10++;
            }
            this.records.add(i10 + 1, this.fileShare);
        }
        return this.fileShare;
    }

    public int getFontIndex(FontRecord fontRecord) {
        int i10 = 0;
        while (i10 <= this.numfonts) {
            WorkbookRecordList workbookRecordList = this.records;
            if (((FontRecord) workbookRecordList.get((workbookRecordList.getFontpos() - (this.numfonts - 1)) + i10)) == fontRecord) {
                return i10 > 3 ? i10 + 1 : i10;
            }
            i10++;
        }
        throw new IllegalArgumentException("Could not find that font!");
    }

    public FontRecord getFontRecordAt(int i10) {
        int i11 = i10 > 4 ? i10 - 1 : i10;
        if (i11 > this.numfonts - 1) {
            throw new ArrayIndexOutOfBoundsException(O.c(new StringBuilder("There are only "), this.numfonts, i10, " font records, you asked for "));
        }
        WorkbookRecordList workbookRecordList = this.records;
        return (FontRecord) workbookRecordList.get((workbookRecordList.getFontpos() - (this.numfonts - 1)) + i11);
    }

    public short getFormat(String str, boolean z4) {
        int iCreateFormat;
        Iterator<FormatRecord> it = this.formats.iterator();
        while (true) {
            if (it.hasNext()) {
                FormatRecord next = it.next();
                if (next.getFormatString().equals(str)) {
                    iCreateFormat = next.getIndexCode();
                    break;
                }
            } else {
                if (!z4) {
                    return (short) -1;
                }
                iCreateFormat = createFormat(str);
            }
        }
        return (short) iCreateFormat;
    }

    public List<FormatRecord> getFormats() {
        return this.formats;
    }

    public List<HyperlinkRecord> getHyperlinks() {
        return this.hyperlinks;
    }

    public NameCommentRecord getNameCommentRecord(NameRecord nameRecord) {
        return this.commentRecords.get(nameRecord.getNameText());
    }

    public NameRecord getNameRecord(int i10) {
        return this.linkTable.getNameRecord(i10);
    }

    public NameXPtg getNameXPtg(String str, UDFFinder uDFFinder) {
        LinkTable orCreateLinkTable = getOrCreateLinkTable();
        NameXPtg nameXPtg = orCreateLinkTable.getNameXPtg(str);
        return (nameXPtg != null || uDFFinder.findFunction(str) == null) ? nameXPtg : orCreateLinkTable.addNameXPtg(str);
    }

    public int getNumExFormats() {
        POILogger pOILogger = log;
        if (pOILogger.check(1)) {
            pOILogger.log(1, "getXF=", Integer.valueOf(this.numxfs));
        }
        return this.numxfs;
    }

    public int getNumNames() {
        LinkTable linkTable = this.linkTable;
        if (linkTable == null) {
            return 0;
        }
        return linkTable.getNumNames();
    }

    public int getNumRecords() {
        return this.records.size();
    }

    public int getNumSheets() {
        POILogger pOILogger = log;
        if (pOILogger.check(1)) {
            pOILogger.log(1, "getNumSheets=", Integer.valueOf(this.boundsheets.size()));
        }
        return this.boundsheets.size();
    }

    public int getNumberOfFontRecords() {
        return this.numfonts;
    }

    public RecalcIdRecord getRecalcId() {
        RecalcIdRecord recalcIdRecord = (RecalcIdRecord) findFirstRecordBySid((short) 449);
        if (recalcIdRecord != null) {
            return recalcIdRecord;
        }
        RecalcIdRecord recalcIdRecord2 = new RecalcIdRecord();
        this.records.add(findFirstRecordLocBySid((short) 140) + 1, recalcIdRecord2);
        return recalcIdRecord2;
    }

    public List<Record> getRecords() {
        return this.records.getRecords();
    }

    public UnicodeString getSSTString(int i10) {
        if (this.sst == null) {
            insertSST();
        }
        UnicodeString string = this.sst.getString(i10);
        POILogger pOILogger = log;
        if (pOILogger.check(1)) {
            pOILogger.log(1, "Returning SST for index=", Integer.valueOf(i10), " String= ", string);
        }
        return string;
    }

    public int getSheetIndex(String str) {
        for (int i10 = 0; i10 < this.boundsheets.size(); i10++) {
            if (getSheetName(i10).equalsIgnoreCase(str)) {
                return i10;
            }
        }
        return -1;
    }

    public int getSheetIndexFromExternSheetIndex(int i10) {
        return this.linkTable.getSheetIndexFromExternSheetIndex(i10);
    }

    public String getSheetName(int i10) {
        return getBoundSheetRec(i10).getSheetname();
    }

    public int getSize() {
        SSTRecord sSTRecord = null;
        int recordSize = 0;
        for (int i10 = 0; i10 < this.records.size(); i10++) {
            Record record = this.records.get(i10);
            if (record instanceof SSTRecord) {
                sSTRecord = (SSTRecord) record;
            }
            recordSize = ((record.getSid() != 255 || sSTRecord == null) ? record.getRecordSize() : sSTRecord.calcExtSSTRecordSize()) + recordSize;
        }
        return recordSize;
    }

    public NameRecord getSpecificBuiltinRecord(byte b, int i10) {
        return getOrCreateLinkTable().getSpecificBuiltinRecord(b, i10);
    }

    public StyleRecord getStyleRecord(int i10) {
        for (int xfpos = this.records.getXfpos(); xfpos < this.records.size(); xfpos++) {
            Record record = this.records.get(xfpos);
            if (!(record instanceof ExtendedFormatRecord) && (record instanceof StyleRecord)) {
                StyleRecord styleRecord = (StyleRecord) record;
                if (styleRecord.getXFIndex() == i10) {
                    return styleRecord;
                }
            }
        }
        return null;
    }

    public WindowOneRecord getWindowOne() {
        return this.windowOne;
    }

    public WriteAccessRecord getWriteAccess() {
        if (this.writeAccess == null) {
            this.writeAccess = createWriteAccess();
            int i10 = 0;
            while (i10 < this.records.size() && !(this.records.get(i10) instanceof InterfaceEndRecord)) {
                i10++;
            }
            this.records.add(i10 + 1, this.writeAccess);
        }
        return this.writeAccess;
    }

    public WriteProtectRecord getWriteProtect() {
        if (this.writeProtect == null) {
            this.writeProtect = new WriteProtectRecord();
            int i10 = 0;
            while (i10 < this.records.size() && !(this.records.get(i10) instanceof BOFRecord)) {
                i10++;
            }
            this.records.add(i10 + 1, this.writeProtect);
        }
        return this.writeProtect;
    }

    public void insertSST() {
        POILogger pOILogger = log;
        if (pOILogger.check(1)) {
            pOILogger.log(1, "creating new SST via insertSST!");
        }
        this.sst = new SSTRecord();
        WorkbookRecordList workbookRecordList = this.records;
        workbookRecordList.add(workbookRecordList.size() - 1, createExtendedSST());
        this.records.add(r0.size() - 2, this.sst);
    }

    public boolean isSheetHidden(int i10) {
        return getBoundSheetRec(i10).isHidden();
    }

    public boolean isSheetVeryHidden(int i10) {
        return getBoundSheetRec(i10).isVeryHidden();
    }

    public boolean isUsing1904DateWindowing() {
        return this.uses1904datewindowing;
    }

    public boolean isWriteProtected() {
        return this.fileShare != null && getFileSharing().getReadOnly() == 1;
    }

    public void preSerialize() {
        if (this.records.getTabpos() > 0) {
            WorkbookRecordList workbookRecordList = this.records;
            if (((TabIdRecord) workbookRecordList.get(workbookRecordList.getTabpos()))._tabids.length < this.boundsheets.size()) {
                fixTabIdRecord();
            }
        }
    }

    public void removeBuiltinRecord(byte b, int i10) {
        this.linkTable.removeBuiltinRecord(b, i10);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void removeExFormatRecord(ExtendedFormatRecord extendedFormatRecord) {
        this.records.remove(extendedFormatRecord);
        this.numxfs--;
    }

    public void removeFontRecord(FontRecord fontRecord) {
        this.records.remove(fontRecord);
        this.numfonts--;
    }

    public void removeName(int i10) {
        if (this.linkTable.getNumNames() > i10) {
            this.records.remove(findFirstRecordLocBySid((short) 24) + i10);
            this.linkTable.removeName(i10);
        }
    }

    public void removeSheet(int i10) {
        if (this.boundsheets.size() > i10) {
            WorkbookRecordList workbookRecordList = this.records;
            workbookRecordList.remove((workbookRecordList.getBspos() - (this.boundsheets.size() - 1)) + i10);
            this.boundsheets.remove(i10);
            fixTabIdRecord();
        }
        int i11 = i10 + 1;
        for (int i12 = 0; i12 < getNumNames(); i12++) {
            NameRecord nameRecord = getNameRecord(i12);
            if (nameRecord.getSheetNumber() == i11) {
                nameRecord.setSheetNumber(0);
            } else if (nameRecord.getSheetNumber() > i11) {
                nameRecord.setSheetNumber(nameRecord.getSheetNumber() - 1);
            }
        }
    }

    public String resolveNameXText(int i10, int i11) {
        return this.linkTable.resolveNameXText(i10, i11);
    }

    public int serialize(int i10, byte[] bArr) {
        int iSerialize;
        POILogger pOILogger = log;
        if (pOILogger.check(1)) {
            pOILogger.log(1, "Serializing Workbook with offsets");
        }
        SSTRecord sSTRecord = null;
        int i11 = 0;
        int i12 = 0;
        boolean z4 = false;
        for (int i13 = 0; i13 < this.records.size(); i13++) {
            Record recordCreateExtSSTRecord = this.records.get(i13);
            if (recordCreateExtSSTRecord instanceof SSTRecord) {
                sSTRecord = (SSTRecord) recordCreateExtSSTRecord;
                i12 = i11;
            }
            if (recordCreateExtSSTRecord.getSid() == 255 && sSTRecord != null) {
                recordCreateExtSSTRecord = sSTRecord.createExtSSTRecord(i12 + i10);
            }
            if (!(recordCreateExtSSTRecord instanceof BoundSheetRecord)) {
                iSerialize = recordCreateExtSSTRecord.serialize(i11 + i10, bArr);
            } else if (z4) {
                iSerialize = 0;
            } else {
                iSerialize = 0;
                for (int i14 = 0; i14 < this.boundsheets.size(); i14++) {
                    iSerialize += getBoundSheetRec(i14).serialize(i11 + i10 + iSerialize, bArr);
                }
                z4 = true;
            }
            i11 += iSerialize;
        }
        POILogger pOILogger2 = log;
        if (pOILogger2.check(1)) {
            pOILogger2.log(1, "Exiting serialize workbook");
        }
        return i11;
    }

    public void setSheetBof(int i10, int i11) {
        POILogger pOILogger = log;
        if (pOILogger.check(1)) {
            pOILogger.log(1, "setting bof for sheetnum =", Integer.valueOf(i10), " at pos=", Integer.valueOf(i11));
        }
        checkSheets(i10);
        getBoundSheetRec(i10).setPositionOfBof(i11);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setSheetHidden(int i10, boolean z4) {
        getBoundSheetRec(i10).setHidden(z4);
    }

    public void setSheetName(int i10, String str) {
        checkSheets(i10);
        if (str.length() > 31) {
            str = str.substring(0, 31);
        }
        this.boundsheets.get(i10).setSheetname(str);
    }

    public void setSheetOrder(String str, int i10) {
        int sheetIndex = getSheetIndex(str);
        List<BoundSheetRecord> list = this.boundsheets;
        list.add(i10, list.remove(sheetIndex));
    }

    public void unwriteProtectWorkbook() {
        this.records.remove(this.fileShare);
        this.records.remove(this.writeProtect);
        this.fileShare = null;
        this.writeProtect = null;
    }

    public void updateNameCommentRecordCache(NameCommentRecord nameCommentRecord) {
        if (this.commentRecords.containsValue(nameCommentRecord)) {
            Iterator<Map.Entry<String, NameCommentRecord>> it = this.commentRecords.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry<String, NameCommentRecord> next = it.next();
                if (next.getValue().equals(nameCommentRecord)) {
                    this.commentRecords.remove(next.getKey());
                    break;
                }
            }
        }
        this.commentRecords.put(nameCommentRecord.getNameText(), nameCommentRecord);
    }

    public void updateNamesAfterCellShift(FormulaShifter formulaShifter) {
        for (int i10 = 0; i10 < getNumNames(); i10++) {
            NameRecord nameRecord = getNameRecord(i10);
            Ptg[] nameDefinition = nameRecord.getNameDefinition();
            if (formulaShifter.adjustFormula(nameDefinition, nameRecord.getSheetNumber())) {
                nameRecord.setNameDefinition(nameDefinition);
            }
        }
    }

    public void writeProtectWorkbook(String str, String str2) {
        FileSharingRecord fileSharing = getFileSharing();
        WriteAccessRecord writeAccess = getWriteAccess();
        getWriteProtect();
        fileSharing.setReadOnly((short) 1);
        fileSharing.setPassword(FileSharingRecord.hashPassword(str));
        fileSharing.setUsername(str2);
        writeAccess.setUsername(str2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void setSheetHidden(int i10, int i11) {
        boolean z4;
        BoundSheetRecord boundSheetRec = getBoundSheetRec(i10);
        boolean z7 = false;
        if (i11 == 0) {
            z4 = false;
        } else {
            z4 = true;
            if (i11 == 1) {
                z4 = false;
                z7 = true;
            } else if (i11 != 2) {
                throw new IllegalArgumentException(j.g(i11, "Invalid hidden flag ", " given, must be 0, 1 or 2"));
            }
        }
        boundSheetRec.setHidden(z7);
        boundSheetRec.setVeryHidden(z4);
    }

    public void removeExFormatRecord(int i10) {
        this.records.remove((this.records.getXfpos() - (this.numxfs - 1)) + i10);
        this.numxfs--;
    }

    public int createFormat(String str) {
        int i10 = this.maxformatid;
        int i11 = i10 >= 164 ? i10 + 1 : 164;
        this.maxformatid = i11;
        FormatRecord formatRecord = new FormatRecord(i11, str);
        int i12 = 0;
        while (i12 < this.records.size() && this.records.get(i12).getSid() != 1054) {
            i12++;
        }
        int size = this.formats.size() + i12;
        this.formats.add(formatRecord);
        this.records.add(size, formatRecord);
        return this.maxformatid;
    }

    public static InternalWorkbook createWorkbook() {
        POILogger pOILogger = log;
        if (pOILogger.check(1)) {
            pOILogger.log(1, "creating new workbook from scratch");
        }
        InternalWorkbook internalWorkbook = new InternalWorkbook();
        ArrayList arrayList = new ArrayList(30);
        internalWorkbook.records.setRecords(arrayList);
        List<FormatRecord> list = internalWorkbook.formats;
        arrayList.add(createBOF());
        arrayList.add(new InterfaceHdrRecord(1200));
        arrayList.add(createMMS());
        arrayList.add(InterfaceEndRecord.instance);
        arrayList.add(createWriteAccess());
        arrayList.add(createCodepage());
        arrayList.add(createDSF());
        arrayList.add(createTabId());
        internalWorkbook.records.setTabpos(arrayList.size() - 1);
        arrayList.add(createFnGroupCount());
        arrayList.add(createWindowProtect());
        arrayList.add(createProtect());
        internalWorkbook.records.setProtpos(arrayList.size() - 1);
        arrayList.add(createPassword());
        arrayList.add(createProtectionRev4());
        arrayList.add(createPasswordRev4());
        WindowOneRecord windowOneRecordCreateWindowOne = createWindowOne();
        internalWorkbook.windowOne = windowOneRecordCreateWindowOne;
        arrayList.add(windowOneRecordCreateWindowOne);
        arrayList.add(createBackup());
        internalWorkbook.records.setBackuppos(arrayList.size() - 1);
        arrayList.add(createHideObj());
        arrayList.add(createDateWindow1904());
        arrayList.add(createPrecision());
        arrayList.add(createRefreshAll());
        arrayList.add(createBookBool());
        arrayList.add(createFont());
        arrayList.add(createFont());
        arrayList.add(createFont());
        arrayList.add(createFont());
        internalWorkbook.records.setFontpos(arrayList.size() - 1);
        internalWorkbook.numfonts = 4;
        for (int i10 = 0; i10 <= 7; i10++) {
            FormatRecord formatRecordCreateFormat = createFormat(i10);
            internalWorkbook.maxformatid = internalWorkbook.maxformatid >= formatRecordCreateFormat.getIndexCode() ? internalWorkbook.maxformatid : formatRecordCreateFormat.getIndexCode();
            list.add(formatRecordCreateFormat);
            arrayList.add(formatRecordCreateFormat);
        }
        for (int i11 = 0; i11 < 21; i11++) {
            arrayList.add(createExtendedFormat(i11));
            internalWorkbook.numxfs++;
        }
        internalWorkbook.records.setXfpos(arrayList.size() - 1);
        for (int i12 = 0; i12 < 6; i12++) {
            arrayList.add(createStyle(i12));
        }
        arrayList.add(createUseSelFS());
        BoundSheetRecord boundSheetRecordCreateBoundSheet = createBoundSheet(0);
        arrayList.add(boundSheetRecordCreateBoundSheet);
        internalWorkbook.boundsheets.add(boundSheetRecordCreateBoundSheet);
        internalWorkbook.records.setBspos(arrayList.size() - 1);
        arrayList.add(createCountry());
        internalWorkbook.getOrCreateLinkTable().checkExternSheet(0);
        SSTRecord sSTRecord = new SSTRecord();
        internalWorkbook.sst = sSTRecord;
        arrayList.add(sSTRecord);
        arrayList.add(createExtendedSST());
        arrayList.add(EOFRecord.instance);
        POILogger pOILogger2 = log;
        if (pOILogger2.check(1)) {
            pOILogger2.log(1, "exit create new workbook from scratch");
        }
        return internalWorkbook;
    }

    private static ExtendedFormatRecord createExtendedFormat() {
        ExtendedFormatRecord extendedFormatRecord = new ExtendedFormatRecord();
        extendedFormatRecord.setFontIndex((short) 0);
        extendedFormatRecord.setFormatIndex((short) 0);
        extendedFormatRecord.setCellOptions((short) 1);
        extendedFormatRecord.setAlignmentOptions((short) 32);
        extendedFormatRecord.setIndentionOptions((short) 0);
        extendedFormatRecord.setBorderOptions((short) 0);
        extendedFormatRecord.setPaletteOptions((short) 0);
        extendedFormatRecord.setAdtlPaletteOptions((short) 0);
        extendedFormatRecord.setFillPaletteOptions((short) 8384);
        extendedFormatRecord.setTopBorderPaletteIdx((short) 8);
        extendedFormatRecord.setBottomBorderPaletteIdx((short) 8);
        extendedFormatRecord.setLeftBorderPaletteIdx((short) 8);
        extendedFormatRecord.setRightBorderPaletteIdx((short) 8);
        return extendedFormatRecord;
    }
}
