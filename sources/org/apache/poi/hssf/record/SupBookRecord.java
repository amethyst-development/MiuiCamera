package org.apache.poi.hssf.record;

import A.C0542c0;
import A.C0594m2;
import org.apache.poi.util.LittleEndianOutput;
import org.apache.poi.util.POILogFactory;
import org.apache.poi.util.POILogger;
import org.apache.poi.util.StringUtil;

/* JADX INFO: loaded from: classes7.dex */
public final class SupBookRecord extends StandardRecord {
    protected static final char CH_ALT_STARTUP_DIR = 7;
    protected static final char CH_DOWN_DIR = 3;
    protected static final char CH_LIB_DIR = '\b';
    protected static final char CH_LONG_VOLUME = 5;
    protected static final char CH_SAME_VOLUME = 2;
    protected static final char CH_STARTUP_DIR = 6;
    protected static final char CH_UP_DIR = 4;
    protected static final char CH_VOLUME = 1;
    private static final short SMALL_RECORD_SIZE = 4;
    private static final short TAG_ADD_IN_FUNCTIONS = 14849;
    private static final short TAG_INTERNAL_REFERENCES = 1025;
    public static final short sid = 430;
    private boolean _isAddInFunctions;
    private short field_1_number_of_sheets;
    private String field_2_encoded_url;
    private String[] field_3_sheet_names;
    private static final POILogger logger = POILogFactory.getLogger(SupBookRecord.class);
    protected static final String PATH_SEPERATOR = System.getProperty("file.separator");

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private SupBookRecord(boolean z4, short s9) {
        this.field_1_number_of_sheets = s9;
        this.field_2_encoded_url = null;
        this.field_3_sheet_names = null;
        this._isAddInFunctions = z4;
    }

    public static SupBookRecord createAddInFunctions() {
        return new SupBookRecord(true, (short) 1);
    }

    public static SupBookRecord createExternalReferences(String str, String[] strArr) {
        return new SupBookRecord(str, strArr);
    }

    public static SupBookRecord createInternalReferences(short s9) {
        return new SupBookRecord(false, s9);
    }

    private static String decodeFileName(String str) {
        StringBuilder sb2 = new StringBuilder();
        int i10 = 1;
        while (i10 < str.length()) {
            char cCharAt = str.charAt(i10);
            switch (cCharAt) {
                case 1:
                    i10++;
                    char cCharAt2 = str.charAt(i10);
                    if (cCharAt2 != '@') {
                        sb2.append(cCharAt2);
                        sb2.append(":");
                    } else {
                        sb2.append("\\\\");
                    }
                    break;
                case 2:
                    sb2.append(PATH_SEPERATOR);
                    break;
                case 3:
                    sb2.append(PATH_SEPERATOR);
                    break;
                case 4:
                    sb2.append("..");
                    sb2.append(PATH_SEPERATOR);
                    break;
                case 5:
                    logger.log(5, "Found unexpected key: ChLongVolume - IGNORING");
                    break;
                case 6:
                case 7:
                case '\b':
                    logger.log(5, "EXCEL.EXE path unkown - using this directoy instead: .");
                    sb2.append(".");
                    sb2.append(PATH_SEPERATOR);
                    break;
                default:
                    sb2.append(cCharAt);
                    break;
            }
            i10++;
        }
        return sb2.toString();
    }

    @Override // org.apache.poi.hssf.record.StandardRecord
    public int getDataSize() {
        if (!isExternalReferences()) {
            return 4;
        }
        int encodedSize = StringUtil.getEncodedSize(this.field_2_encoded_url) + 2;
        int i10 = 0;
        while (true) {
            String[] strArr = this.field_3_sheet_names;
            if (i10 >= strArr.length) {
                return encodedSize;
            }
            encodedSize += StringUtil.getEncodedSize(strArr[i10]);
            i10++;
        }
    }

    public short getNumberOfSheets() {
        return this.field_1_number_of_sheets;
    }

    public String[] getSheetNames() {
        return (String[]) this.field_3_sheet_names.clone();
    }

    @Override // org.apache.poi.hssf.record.Record
    public short getSid() {
        return sid;
    }

    public String getURL() {
        String str = this.field_2_encoded_url;
        char cCharAt = str.charAt(0);
        return cCharAt != 0 ? cCharAt != 1 ? cCharAt != 2 ? str : str.substring(1) : decodeFileName(str) : str.substring(1);
    }

    public boolean isAddInFunctions() {
        return this.field_3_sheet_names == null && this._isAddInFunctions;
    }

    public boolean isExternalReferences() {
        return this.field_3_sheet_names != null;
    }

    public boolean isInternalReferences() {
        return this.field_3_sheet_names == null && !this._isAddInFunctions;
    }

    @Override // org.apache.poi.hssf.record.StandardRecord
    public void serialize(LittleEndianOutput littleEndianOutput) {
        littleEndianOutput.writeShort(this.field_1_number_of_sheets);
        if (!isExternalReferences()) {
            littleEndianOutput.writeShort(this._isAddInFunctions ? 14849 : 1025);
            return;
        }
        StringUtil.writeUnicodeString(littleEndianOutput, this.field_2_encoded_url);
        int i10 = 0;
        while (true) {
            String[] strArr = this.field_3_sheet_names;
            if (i10 >= strArr.length) {
                return;
            }
            StringUtil.writeUnicodeString(littleEndianOutput, strArr[i10]);
            i10++;
        }
    }

    public void setNumberOfSheets(short s9) {
        this.field_1_number_of_sheets = s9;
    }

    public void setURL(String str) {
        this.field_2_encoded_url = this.field_2_encoded_url.substring(0, 1) + str;
    }

    @Override // org.apache.poi.hssf.record.Record
    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(SupBookRecord.class.getName());
        stringBuffer.append(" [SUPBOOK ");
        if (isExternalReferences()) {
            stringBuffer.append("External References nSheets=");
            stringBuffer.append((int) this.field_1_number_of_sheets);
            stringBuffer.append(" url=");
            stringBuffer.append(this.field_2_encoded_url);
        } else if (this._isAddInFunctions) {
            stringBuffer.append("Add-In Functions");
        } else {
            stringBuffer.append("Internal References  nSheets= ");
            stringBuffer.append((int) this.field_1_number_of_sheets);
        }
        stringBuffer.append("]");
        return stringBuffer.toString();
    }

    public SupBookRecord(String str, String[] strArr) {
        this.field_1_number_of_sheets = (short) strArr.length;
        this.field_2_encoded_url = str;
        this.field_3_sheet_names = strArr;
        this._isAddInFunctions = false;
    }

    public SupBookRecord(RecordInputStream recordInputStream) {
        int iRemaining = recordInputStream.remaining();
        this.field_1_number_of_sheets = recordInputStream.readShort();
        if (iRemaining > 4) {
            this._isAddInFunctions = false;
            this.field_2_encoded_url = recordInputStream.readString();
            int i10 = this.field_1_number_of_sheets;
            String[] strArr = new String[i10];
            for (int i11 = 0; i11 < i10; i11++) {
                strArr[i11] = recordInputStream.readString();
            }
            this.field_3_sheet_names = strArr;
            return;
        }
        this.field_2_encoded_url = null;
        this.field_3_sheet_names = null;
        short s9 = recordInputStream.readShort();
        if (s9 == 1025) {
            this._isAddInFunctions = false;
        } else {
            if (s9 == 14849) {
                this._isAddInFunctions = true;
                if (this.field_1_number_of_sheets != 1) {
                    throw new RuntimeException(C0542c0.k(new StringBuilder("Expected 0x0001 for number of sheets field in 'Add-In Functions' but got ("), ")", this.field_1_number_of_sheets));
                }
                return;
            }
            throw new RuntimeException(C0594m2.h(new StringBuilder("invalid EXTERNALBOOK code ("), ")", s9));
        }
    }
}
