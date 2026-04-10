package org.apache.poi.hpsf;

import A.C0644w3;
import com.google.android.exoplayer2.C;
import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.util.LinkedList;
import java.util.List;
import org.apache.poi.util.POILogFactory;
import org.apache.poi.util.POILogger;

/* JADX INFO: loaded from: classes7.dex */
public class VariantSupport extends Variant {
    protected static List<Long> unsupportedMessage;
    private static POILogger logger = POILogFactory.getLogger(VariantSupport.class);
    private static boolean logUnsupportedTypes = false;
    public static final int[] SUPPORTED_TYPES = {0, 2, 3, 20, 5, 64, 30, 31, 71, 11};

    public static String codepageToEncoding(int i10) throws UnsupportedEncodingException {
        if (i10 <= 0) {
            throw new UnsupportedEncodingException(C0644w3.i("Codepage number may not be ", i10));
        }
        if (i10 == 1200) {
            return C.UTF16_NAME;
        }
        if (i10 == 1201) {
            return "UTF-16BE";
        }
        if (i10 == 10081) {
            return "MacTurkish";
        }
        if (i10 == 10082) {
            return "MacCroatian";
        }
        switch (i10) {
            case 37:
                return "cp037";
            case Constants.CP_SJIS /* 932 */:
                return "SJIS";
            case Constants.CP_GBK /* 936 */:
                return "GBK";
            case Constants.CP_MS949 /* 949 */:
                return "ms949";
            case Constants.CP_JOHAB /* 1361 */:
                return "johab";
            case Constants.CP_MAC_ROMANIA /* 10010 */:
                return "MacRomania";
            case Constants.CP_MAC_UKRAINE /* 10017 */:
                return "MacUkraine";
            case Constants.CP_MAC_THAI /* 10021 */:
                return "MacThai";
            case Constants.CP_MAC_CENTRAL_EUROPE /* 10029 */:
                return "MacCentralEurope";
            case Constants.CP_MAC_ICELAND /* 10079 */:
                return "MacIceland";
            case Constants.CP_US_ACSII /* 20127 */:
                return C.ASCII_NAME;
            case Constants.CP_KOI8_R /* 20866 */:
                return "KOI8-R";
            case Constants.CP_ISO_2022_KR /* 50225 */:
                return "ISO-2022-KR";
            case Constants.CP_EUC_JP /* 51932 */:
                return "EUC-JP";
            case Constants.CP_EUC_KR /* 51949 */:
                return "EUC-KR";
            case Constants.CP_GB2312 /* 52936 */:
                return "GB2312";
            case Constants.CP_GB18030 /* 54936 */:
                return "GB18030";
            default:
                switch (i10) {
                    case Constants.CP_WINDOWS_1250 /* 1250 */:
                        return "windows-1250";
                    case Constants.CP_WINDOWS_1251 /* 1251 */:
                        return "windows-1251";
                    case Constants.CP_WINDOWS_1252 /* 1252 */:
                        return "windows-1252";
                    case Constants.CP_WINDOWS_1253 /* 1253 */:
                        return "windows-1253";
                    case Constants.CP_WINDOWS_1254 /* 1254 */:
                        return "windows-1254";
                    case Constants.CP_WINDOWS_1255 /* 1255 */:
                        return "windows-1255";
                    case Constants.CP_WINDOWS_1256 /* 1256 */:
                        return "windows-1256";
                    case Constants.CP_WINDOWS_1257 /* 1257 */:
                        return "windows-1257";
                    case Constants.CP_WINDOWS_1258 /* 1258 */:
                        return "windows-1258";
                    default:
                        switch (i10) {
                            case 10000:
                                return "MacRoman";
                            case 10001:
                                return "SJIS";
                            case 10002:
                                return "Big5";
                            case 10003:
                                return "EUC-KR";
                            case 10004:
                                return "MacArabic";
                            case 10005:
                                return "MacHebrew";
                            case 10006:
                                return "MacGreek";
                            case 10007:
                                return "MacCyrillic";
                            case 10008:
                                return "EUC_CN";
                            default:
                                switch (i10) {
                                    case Constants.CP_ISO_8859_1 /* 28591 */:
                                        return C.ISO88591_NAME;
                                    case Constants.CP_ISO_8859_2 /* 28592 */:
                                        return "ISO-8859-2";
                                    case Constants.CP_ISO_8859_3 /* 28593 */:
                                        return "ISO-8859-3";
                                    case Constants.CP_ISO_8859_4 /* 28594 */:
                                        return "ISO-8859-4";
                                    case Constants.CP_ISO_8859_5 /* 28595 */:
                                        return "ISO-8859-5";
                                    case Constants.CP_ISO_8859_6 /* 28596 */:
                                        return "ISO-8859-6";
                                    case Constants.CP_ISO_8859_7 /* 28597 */:
                                        return "ISO-8859-7";
                                    case Constants.CP_ISO_8859_8 /* 28598 */:
                                        return "ISO-8859-8";
                                    case Constants.CP_ISO_8859_9 /* 28599 */:
                                        return "ISO-8859-9";
                                    default:
                                        switch (i10) {
                                            case Constants.CP_ISO_2022_JP1 /* 50220 */:
                                            case Constants.CP_ISO_2022_JP2 /* 50221 */:
                                            case Constants.CP_ISO_2022_JP3 /* 50222 */:
                                                return "ISO-2022-JP";
                                            default:
                                                switch (i10) {
                                                    case Constants.CP_US_ASCII2 /* 65000 */:
                                                        return C.ASCII_NAME;
                                                    case Constants.CP_UTF8 /* 65001 */:
                                                        return "UTF-8";
                                                    default:
                                                        return C0644w3.i("cp", i10);
                                                }
                                        }
                                }
                        }
                }
        }
    }

    public static boolean isLogUnsupportedTypes() {
        return logUnsupportedTypes;
    }

    public static Object read(byte[] bArr, int i10, int i11, long j10, int i12) throws ReadingNotSupportedException, UnsupportedEncodingException {
        int i13 = (int) j10;
        TypedPropertyValue typedPropertyValue = new TypedPropertyValue(i13, (Object) null);
        try {
            int value = typedPropertyValue.readValue(bArr, i10);
            if (i13 != 0 && i13 != 5) {
                if (i13 == 11) {
                    return Boolean.valueOf(((VariantBool) typedPropertyValue.getValue()).getValue());
                }
                if (i13 != 20) {
                    if (i13 == 64) {
                        Filetime filetime = (Filetime) typedPropertyValue.getValue();
                        return Util.filetimeToDate((int) filetime.getHigh(), (int) filetime.getLow());
                    }
                    if (i13 == 71) {
                        return ((ClipboardData) typedPropertyValue.getValue()).toByteArray();
                    }
                    if (i13 == 2) {
                        return Integer.valueOf(((Short) typedPropertyValue.getValue()).intValue());
                    }
                    if (i13 != 3) {
                        if (i13 == 30) {
                            return ((CodePageString) typedPropertyValue.getValue()).getJavaValue(i12);
                        }
                        if (i13 == 31) {
                            return ((UnicodeString) typedPropertyValue.getValue()).toJavaString();
                        }
                        byte[] bArr2 = new byte[value];
                        System.arraycopy(bArr, i10, bArr2, 0, value);
                        throw new ReadingNotSupportedException(j10, bArr2);
                    }
                }
            }
            return typedPropertyValue.getValue();
        } catch (UnsupportedOperationException unused) {
            int iMin = Math.min(i11, bArr.length - i10);
            byte[] bArr3 = new byte[iMin];
            System.arraycopy(bArr, i10, bArr3, 0, iMin);
            throw new ReadingNotSupportedException(j10, bArr3);
        }
    }

    public static void setLogUnsupportedTypes(boolean z4) {
        logUnsupportedTypes = z4;
    }

    public static int write(OutputStream outputStream, long j10, Object obj, int i10) throws IOException, WritingNotSupportedException {
        int iWriteUIntToStream;
        int i11 = (int) j10;
        if (i11 == 0) {
            iWriteUIntToStream = TypeWriter.writeUIntToStream(outputStream, 0L);
        } else if (i11 != 5) {
            iWriteUIntToStream = 2;
            if (i11 != 11) {
                if (i11 == 20) {
                    iWriteUIntToStream = TypeWriter.writeToStream(outputStream, ((Long) obj).longValue());
                } else if (i11 == 64) {
                    long jDateToFileTime = Util.dateToFileTime((java.util.Date) obj);
                    iWriteUIntToStream = new Filetime((int) (jDateToFileTime & 4294967295L), (int) ((jDateToFileTime >> 32) & 4294967295L)).write(outputStream);
                } else if (i11 == 71) {
                    byte[] bArr = (byte[]) obj;
                    outputStream.write(bArr);
                    iWriteUIntToStream = bArr.length;
                } else if (i11 == 2) {
                    iWriteUIntToStream = TypeWriter.writeToStream(outputStream, ((Integer) obj).shortValue());
                } else if (i11 == 3) {
                    if (!(obj instanceof Integer)) {
                        throw new ClassCastException("Could not cast an object to " + Integer.class.toString() + ": " + obj.getClass().toString() + ", " + obj.toString());
                    }
                    iWriteUIntToStream = TypeWriter.writeToStream(outputStream, ((Integer) obj).intValue());
                } else if (i11 == 30) {
                    iWriteUIntToStream = new CodePageString((String) obj, i10).write(outputStream);
                } else if (i11 == 31) {
                    int iWriteUIntToStream2 = TypeWriter.writeUIntToStream(outputStream, r8.length() + 1);
                    char[] charArray = ((String) obj).toCharArray();
                    for (char c6 : charArray) {
                        outputStream.write((byte) (c6 & 255));
                        outputStream.write((byte) ((65280 & c6) >> 8));
                        iWriteUIntToStream2 += 2;
                    }
                    outputStream.write(0);
                    outputStream.write(0);
                    iWriteUIntToStream = 2 + iWriteUIntToStream2;
                } else {
                    if (!(obj instanceof byte[])) {
                        throw new WritingNotSupportedException(j10, obj);
                    }
                    byte[] bArr2 = (byte[]) obj;
                    outputStream.write(bArr2);
                    iWriteUIntToStream = bArr2.length;
                    writeUnsupportedTypeMessage(new WritingNotSupportedException(j10, obj));
                }
            } else if (((Boolean) obj).booleanValue()) {
                outputStream.write(255);
                outputStream.write(255);
            } else {
                outputStream.write(0);
                outputStream.write(0);
            }
        } else {
            iWriteUIntToStream = TypeWriter.writeToStream(outputStream, ((Double) obj).doubleValue());
        }
        while ((iWriteUIntToStream & 3) != 0) {
            outputStream.write(0);
            iWriteUIntToStream++;
        }
        return iWriteUIntToStream;
    }

    public static void writeUnsupportedTypeMessage(UnsupportedVariantTypeException unsupportedVariantTypeException) {
        if (isLogUnsupportedTypes()) {
            if (unsupportedMessage == null) {
                unsupportedMessage = new LinkedList();
            }
            Long lValueOf = Long.valueOf(unsupportedVariantTypeException.getVariantType());
            if (unsupportedMessage.contains(lValueOf)) {
                return;
            }
            logger.log(7, unsupportedVariantTypeException.getMessage());
            unsupportedMessage.add(lValueOf);
        }
    }

    public boolean isSupportedType(int i10) {
        int i11 = 0;
        while (true) {
            int[] iArr = SUPPORTED_TYPES;
            if (i11 >= iArr.length) {
                return false;
            }
            if (i10 == iArr[i11]) {
                return true;
            }
            i11++;
        }
    }
}
