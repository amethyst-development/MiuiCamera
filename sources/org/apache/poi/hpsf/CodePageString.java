package org.apache.poi.hpsf;

import A.C0644w3;
import androidx.concurrent.futures.a;
import com.google.android.exoplayer2.C;
import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import org.apache.poi.util.Internal;
import org.apache.poi.util.LittleEndian;
import org.apache.poi.util.POILogFactory;
import org.apache.poi.util.POILogger;

/* JADX INFO: loaded from: classes7.dex */
@Internal
class CodePageString {
    private static final POILogger logger = POILogFactory.getLogger(CodePageString.class);
    private byte[] _value;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public CodePageString(byte[] bArr, int i10) {
        int i11 = LittleEndian.getInt(bArr, i10);
        int i12 = i10 + 4;
        byte[] byteArray = LittleEndian.getByteArray(bArr, i12, i11);
        this._value = byteArray;
        if (byteArray[i11 - 1] != 0) {
            logger.log(5, "CodePageString started at offset #" + i12 + " is not NULL-terminated");
        }
    }

    private static String codepageToEncoding(int i10) throws UnsupportedEncodingException {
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

    public String getJavaValue(int i10) throws UnsupportedEncodingException {
        String str = i10 == -1 ? new String(this._value) : new String(this._value, codepageToEncoding(i10));
        int iIndexOf = str.indexOf(0);
        if (iIndexOf == -1) {
            logger.log(5, "String terminator (\\0) for CodePageString property value not found.Continue without trimming and hope for the best.");
            return str;
        }
        if (iIndexOf != str.length() - 1) {
            logger.log(5, "String terminator (\\0) for CodePageString property value occured before the end of string. Trimming and hope for the best.");
        }
        return str.substring(0, iIndexOf);
    }

    public int getSize() {
        return this._value.length + 4;
    }

    public void setJavaValue(String str, int i10) throws UnsupportedEncodingException {
        if (i10 != -1) {
            this._value = a.g(str, "\u0000").getBytes(codepageToEncoding(i10));
            return;
        }
        this._value = (str + "\u0000").getBytes();
    }

    public int write(OutputStream outputStream) throws IOException {
        LittleEndian.putInt(this._value.length, outputStream);
        outputStream.write(this._value);
        return this._value.length + 4;
    }

    public CodePageString(String str, int i10) throws UnsupportedEncodingException {
        setJavaValue(str, i10);
    }
}
