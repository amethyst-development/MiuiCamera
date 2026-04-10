package org.apache.poi.ss.format;

import androidx.exifinterface.media.ExifInterface;
import java.util.Formatter;

/* JADX INFO: loaded from: classes7.dex */
public class CellGeneralFormatter extends CellFormatter {
    public CellGeneralFormatter() {
        super("General");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:38:? A[RETURN, SYNTHETIC] */
    @Override // org.apache.poi.ss.format.CellFormatter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void formatValue(StringBuffer stringBuffer, Object obj) {
        String str;
        boolean z4;
        if (!(obj instanceof Number)) {
            if (obj instanceof Boolean) {
                stringBuffer.append(obj.toString().toUpperCase());
                return;
            } else {
                stringBuffer.append(obj.toString());
                return;
            }
        }
        double dDoubleValue = ((Number) obj).doubleValue();
        if (dDoubleValue == 0.0d) {
            stringBuffer.append('0');
            return;
        }
        double dLog10 = Math.log10(Math.abs(dDoubleValue));
        if (dLog10 > 10.0d || dLog10 < -9.0d) {
            str = "%1.5E";
        } else {
            if (((long) dDoubleValue) == dDoubleValue) {
                str = "%1.0f";
                z4 = false;
                new Formatter(stringBuffer).format(CellFormatter.LOCALE, str, obj);
                if (z4) {
                    return;
                }
                int iLastIndexOf = (str.endsWith(ExifInterface.LONGITUDE_EAST) ? stringBuffer.lastIndexOf(ExifInterface.LONGITUDE_EAST) : stringBuffer.length()) - 1;
                while (stringBuffer.charAt(iLastIndexOf) == '0') {
                    stringBuffer.deleteCharAt(iLastIndexOf);
                    iLastIndexOf--;
                }
                if (stringBuffer.charAt(iLastIndexOf) == '.') {
                    stringBuffer.deleteCharAt(iLastIndexOf);
                    return;
                }
                return;
            }
            str = "%1.9f";
        }
        z4 = true;
        new Formatter(stringBuffer).format(CellFormatter.LOCALE, str, obj);
        if (z4) {
        }
    }

    @Override // org.apache.poi.ss.format.CellFormatter
    public void simpleValue(StringBuffer stringBuffer, Object obj) {
        formatValue(stringBuffer, obj);
    }
}
