package com.faceunity.toolbox.utils;

import android.content.Context;
import com.faceunity.toolbox.file.FUFileUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: classes2.dex */
public class FUMD5Utils {
    protected char[] hexDigits = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    protected MessageDigest messagedigest;

    public FUMD5Utils() {
        this.messagedigest = null;
        try {
            this.messagedigest = MessageDigest.getInstance("MD5");
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
        }
    }

    private void appendHexPair(byte b, StringBuffer stringBuffer) {
        char[] cArr = this.hexDigits;
        char c6 = cArr[(b & 240) >> 4];
        char c10 = cArr[b & 15];
        stringBuffer.append(c6);
        stringBuffer.append(c10);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private String bufferToHex(byte[] bArr) {
        return bufferToHex(bArr, 0, bArr.length);
    }

    public boolean compareTwoFile(Context context, String str, String str2) {
        return getFileMD5String(context, str).equals(getFileMD5String(context, str2));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public String getFileMD5String(Context context, String str) {
        InputStream inputStreamByPath = FUFileUtils.readInputStreamByPath(context, str);
        try {
            try {
                try {
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int i10 = inputStreamByPath.read(bArr);
                        if (i10 <= 0) {
                            break;
                        }
                        this.messagedigest.update(bArr, 0, i10);
                    }
                    inputStreamByPath.close();
                } catch (IOException e) {
                    e.printStackTrace();
                    if (inputStreamByPath != null) {
                        inputStreamByPath.close();
                    }
                    return bufferToHex(this.messagedigest.digest());
                }
            } catch (Throwable th2) {
                if (inputStreamByPath != null) {
                    try {
                        inputStreamByPath.close();
                    } catch (IOException e2) {
                        e2.printStackTrace();
                    }
                }
                throw th2;
            }
        } catch (IOException e4) {
            e4.printStackTrace();
        }
        return bufferToHex(this.messagedigest.digest());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    private String bufferToHex(byte[] bArr, int i10, int i11) {
        StringBuffer stringBuffer = new StringBuffer(i11 * 2);
        int i12 = i11 + i10;
        while (i10 < i12) {
            appendHexPair(bArr[i10], stringBuffer);
            i10++;
        }
        return stringBuffer.toString();
    }

    public String getFileMD5String(File file) throws IOException {
        FileInputStream fileInputStream = new FileInputStream(file);
        byte[] bArr = new byte[1024];
        while (true) {
            int i10 = fileInputStream.read(bArr);
            if (i10 > 0) {
                this.messagedigest.update(bArr, 0, i10);
            } else {
                fileInputStream.close();
                return bufferToHex(this.messagedigest.digest());
            }
        }
    }

    public String getFileMD5String(InputStream inputStream) throws IOException {
        byte[] bArr = new byte[1024];
        while (true) {
            int i10 = inputStream.read(bArr);
            if (i10 > 0) {
                this.messagedigest.update(bArr, 0, i10);
            } else {
                inputStream.close();
                return bufferToHex(this.messagedigest.digest());
            }
        }
    }
}
