package org.apache.poi.hslf.util;

import java.util.Date;
import java.util.GregorianCalendar;
import org.apache.poi.util.LittleEndian;

/* JADX INFO: loaded from: classes7.dex */
public final class SystemTimeUtils {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static Date getDate(byte[] bArr) {
        return getDate(bArr, 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void storeDate(Date date, byte[] bArr) {
        storeDate(date, bArr, 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static Date getDate(byte[] bArr, int i10) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.set(1, LittleEndian.getShort(bArr, i10));
        gregorianCalendar.set(2, LittleEndian.getShort(bArr, i10 + 2) - 1);
        gregorianCalendar.set(5, LittleEndian.getShort(bArr, i10 + 6));
        gregorianCalendar.set(11, LittleEndian.getShort(bArr, i10 + 8));
        gregorianCalendar.set(12, LittleEndian.getShort(bArr, i10 + 10));
        gregorianCalendar.set(13, LittleEndian.getShort(bArr, i10 + 12));
        gregorianCalendar.set(14, LittleEndian.getShort(bArr, i10 + 14));
        return gregorianCalendar.getTime();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static void storeDate(Date date, byte[] bArr, int i10) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.setTime(date);
        LittleEndian.putShort(bArr, i10, (short) gregorianCalendar.get(1));
        LittleEndian.putShort(bArr, i10 + 2, (short) (gregorianCalendar.get(2) + 1));
        LittleEndian.putShort(bArr, i10 + 4, (short) (gregorianCalendar.get(7) - 1));
        LittleEndian.putShort(bArr, i10 + 6, (short) gregorianCalendar.get(5));
        LittleEndian.putShort(bArr, i10 + 8, (short) gregorianCalendar.get(11));
        LittleEndian.putShort(bArr, i10 + 10, (short) gregorianCalendar.get(12));
        LittleEndian.putShort(bArr, i10 + 12, (short) gregorianCalendar.get(13));
        LittleEndian.putShort(bArr, i10 + 14, (short) gregorianCalendar.get(14));
    }
}
