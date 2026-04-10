package org.apache.poi.util;

import A.Q;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes7.dex */
public class HexRead {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static byte[] readData(String str) throws IOException {
        FileInputStream fileInputStream = new FileInputStream(new File(str));
        try {
            return readData(fileInputStream, -1);
        } finally {
            fileInputStream.close();
        }
    }

    public static byte[] readFromString(String str) {
        try {
            return readData(new ByteArrayInputStream(str.getBytes()), -1);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private static void readToEOL(InputStream inputStream) throws IOException {
        int i10 = inputStream.read();
        while (i10 != -1 && i10 != 10 && i10 != 13) {
            i10 = inputStream.read();
        }
    }

    public static byte[] readData(InputStream inputStream, String str) throws IOException {
        try {
            StringBuffer stringBuffer = new StringBuffer();
            int i10 = inputStream.read();
            boolean z4 = false;
            while (i10 != -1) {
                if (i10 == 10 || i10 == 13) {
                    stringBuffer = new StringBuffer();
                } else {
                    if (i10 == 91) {
                        z4 = true;
                    } else if (i10 != 93) {
                        if (z4) {
                            stringBuffer.append((char) i10);
                        }
                    } else {
                        if (stringBuffer.toString().equals(str)) {
                            byte[] data = readData(inputStream, 91);
                            inputStream.close();
                            return data;
                        }
                        stringBuffer = new StringBuffer();
                    }
                    i10 = inputStream.read();
                }
                z4 = false;
                i10 = inputStream.read();
            }
            inputStream.close();
            throw new IOException(Q.e("Section '", str, "' not found"));
        } catch (Throwable th2) {
            inputStream.close();
            throw th2;
        }
    }

    public static byte[] readData(String str, String str2) throws IOException {
        return readData(new FileInputStream(new File(str)), str2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x0009, code lost:
    
        continue;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:13:0x001a. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:14:0x001d. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:15:0x0020. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0036 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0009 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:5:0x000b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static byte[] readData(InputStream inputStream, int i10) throws IOException {
        int i11;
        ArrayList arrayList = new ArrayList();
        boolean z4 = false;
        byte b = 0;
        while (true) {
            int i12 = b;
            while (!z4) {
                int i13 = inputStream.read();
                if (i13 != i10) {
                    if (i13 == -1) {
                        z4 = true;
                    } else if (i13 != 35) {
                        switch (i13) {
                            case 48:
                            case 49:
                            case 50:
                            case 51:
                            case 52:
                            case 53:
                            case 54:
                            case 55:
                            case 56:
                            case 57:
                                b = (byte) (((byte) (b << 4)) + ((byte) (i13 - 48)));
                                i12++;
                                if (i12 == 2) {
                                    arrayList.add(Byte.valueOf(b));
                                    b = 0;
                                }
                                break;
                            default:
                                switch (i13) {
                                    case 65:
                                    case 66:
                                    case 67:
                                    case 68:
                                    case 69:
                                    case 70:
                                        i11 = 65;
                                        b = (byte) (((byte) (b << 4)) + ((byte) ((i13 + 10) - i11)));
                                        i12++;
                                        if (i12 != 2) {
                                            arrayList.add(Byte.valueOf(b));
                                            b = 0;
                                        }
                                        break;
                                    default:
                                        switch (i13) {
                                            case 97:
                                            case 98:
                                            case 99:
                                            case 100:
                                            case 101:
                                            case 102:
                                                i11 = 97;
                                                b = (byte) (((byte) (b << 4)) + ((byte) ((i13 + 10) - i11)));
                                                i12++;
                                                if (i12 != 2) {
                                                }
                                                break;
                                        }
                                        break;
                                }
                                break;
                        }
                        while (!z4) {
                        }
                    } else {
                        readToEOL(inputStream);
                    }
                }
            }
        }
        Byte[] bArr = (Byte[]) arrayList.toArray(new Byte[0]);
        byte[] bArr2 = new byte[bArr.length];
        for (int i14 = 0; i14 < bArr.length; i14++) {
            bArr2[i14] = bArr[i14].byteValue();
        }
        return bArr2;
    }
}
