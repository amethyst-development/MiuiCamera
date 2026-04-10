package org.apache.poi.hwpf.dev;

import A.C0594m2;
import A.N;
import A.N2;
import A.Q;
import A3.H2;
import androidx.exifinterface.media.ExifInterface;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import org.apache.poi.util.Internal;
import org.apache.xmlbeans.XmlErrorCodes;

/* JADX INFO: loaded from: classes7.dex */
@Internal
public class FieldIterator {
    protected int offset;

    public String calcSize(int i10, String str, String str2, String str3) {
        return str3.startsWith("custom:") ? Q.e(" + ", RecordUtil.getFieldName(i10, str, 0), ".getSize()") : "var".equals(str2) ? Q.e(" +  ( ", RecordUtil.getFieldName(i10, str, 0), ".length() *2)") : "varword".equals(str2) ? Q.e(" + ", RecordUtil.getFieldName(i10, str, 0), ".length * 2 + 2") : N2.g(" + ", str2);
    }

    public String fillDecoder(String str, String str2) {
        String strH;
        if (str2.equals("short[]")) {
            strH = "LittleEndian.getShortArray( data, 0x" + Integer.toHexString(this.offset) + " + offset, " + str + " )";
        } else if (str2.equals("byte[]")) {
            strH = "LittleEndian.getByteArray( data, 0x" + Integer.toHexString(this.offset) + " + offset," + str + " )";
        } else {
            strH = str2.equals("BorderCode") ? C0594m2.h(new StringBuilder("new BorderCode( data, 0x"), " + offset )", this.offset) : str2.equals("Colorref") ? C0594m2.h(new StringBuilder("new Colorref( data, 0x"), " + offset )", this.offset) : str2.equals("DateAndTime") ? C0594m2.h(new StringBuilder("new DateAndTime( data, 0x"), " + offset )", this.offset) : str2.equals("Grfhic") ? C0594m2.h(new StringBuilder("new Grfhic( data, 0x"), " + offset )", this.offset) : str.equals(ExifInterface.GPS_MEASUREMENT_2D) ? C0594m2.h(new StringBuilder("LittleEndian.getShort( data, 0x"), " + offset )", this.offset) : str.equals("4") ? str2.equals(XmlErrorCodes.LONG) ? C0594m2.h(new StringBuilder("LittleEndian.getUInt( data, 0x"), " + offset )", this.offset) : C0594m2.h(new StringBuilder("LittleEndian.getInt( data, 0x"), " + offset )", this.offset) : str.equals(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE) ? str2.equals("short") ? C0594m2.h(new StringBuilder("LittleEndian.getUByte( data, 0x"), " + offset )", this.offset) : (str2.equals(XmlErrorCodes.INT) || str2.equals(XmlErrorCodes.LONG)) ? C0594m2.h(new StringBuilder("LittleEndian.getUnsignedByte( data, 0x"), " + offset )", this.offset) : C0594m2.h(new StringBuilder("data[ 0x"), " + offset ]", this.offset) : str2.equals(XmlErrorCodes.DOUBLE) ? C0594m2.h(new StringBuilder("LittleEndian.getDouble(data, 0x"), " + offset )", this.offset) : "";
        }
        try {
            this.offset += Integer.parseInt(str);
        } catch (NumberFormatException unused) {
        }
        return strH;
    }

    public String serialiseEncoder(int i10, String str, String str2, String str3) {
        String strH;
        String fieldName = RecordUtil.getFieldName(i10, str, 0);
        if (str3.equals("short[]")) {
            strH = "LittleEndian.putShortArray( data, 0x" + Integer.toHexString(this.offset) + " + offset, " + fieldName + " );";
        } else if (str3.equals("byte[]")) {
            StringBuilder sbI = N.i("System.arraycopy( ", fieldName, ", 0, data, 0x");
            sbI.append(Integer.toHexString(this.offset));
            sbI.append(" + offset, ");
            sbI.append(fieldName);
            sbI.append(".length );");
            strH = sbI.toString();
        } else if (str3.equals("BorderCode") || str3.equals("Colorref") || str3.equals("DateAndTime") || str3.equals("Grfhic")) {
            strH = C0594m2.h(H2.i(fieldName, ".serialize( data, 0x"), " + offset );", this.offset);
        } else if (str2.equals(ExifInterface.GPS_MEASUREMENT_2D)) {
            if (str3.equals("short")) {
                strH = "LittleEndian.putShort( data, 0x" + Integer.toHexString(this.offset) + " + offset, " + fieldName + " );";
            } else if (str3.equals(XmlErrorCodes.INT)) {
                strH = "LittleEndian.putUShort( data, 0x" + Integer.toHexString(this.offset) + " + offset, " + fieldName + " );";
            } else {
                strH = "LittleEndian.putShort( data, 0x" + Integer.toHexString(this.offset) + " + offset, (short)" + fieldName + " );";
            }
        } else if (str2.equals("4")) {
            if (str3.equals(XmlErrorCodes.LONG)) {
                strH = "LittleEndian.putUInt( data, 0x" + Integer.toHexString(this.offset) + " + offset, " + fieldName + " );";
            } else {
                strH = "LittleEndian.putInt( data, 0x" + Integer.toHexString(this.offset) + " + offset, " + fieldName + " );";
            }
        } else if (str2.equals(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE)) {
            if (str3.equals("byte")) {
                strH = "data[ 0x" + Integer.toHexString(this.offset) + " + offset ] = " + fieldName + ";";
            } else {
                strH = "LittleEndian.putUByte( data, 0x" + Integer.toHexString(this.offset) + " + offset, " + fieldName + " );";
            }
        } else if (str3.equals(XmlErrorCodes.DOUBLE)) {
            strH = "LittleEndian.putDouble(data, 0x" + Integer.toHexString(this.offset) + " + offset, " + fieldName + " );";
        } else {
            strH = "";
        }
        try {
            this.offset += Integer.parseInt(str2);
        } catch (NumberFormatException unused) {
        }
        return strH;
    }
}
