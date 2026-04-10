package com.iqiyi.android.qigsaw.core.common;

import Mf.f;
import android.annotation.SuppressLint;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.security.MessageDigest;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: classes3.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class FileUtil {
    private static final String TAG = "Split.FileUtil";

    private FileUtil() {
    }

    @SuppressLint({"NewApi"})
    public static void closeQuietly(Object obj) {
        if (obj == null) {
            return;
        }
        try {
            if (obj instanceof Closeable) {
                ((Closeable) obj).close();
            } else if (obj instanceof AutoCloseable) {
                ((AutoCloseable) obj).close();
            } else {
                if (!(obj instanceof ZipFile)) {
                    throw new IllegalArgumentException("obj: " + obj + " cannot be closed.");
                }
                ((ZipFile) obj).close();
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void copyFile(InputStream inputStream, OutputStream outputStream) throws IOException {
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(outputStream);
        try {
            byte[] bArr = new byte[16384];
            while (true) {
                int i10 = bufferedInputStream.read(bArr);
                if (i10 == -1) {
                    bufferedOutputStream.flush();
                    closeQuietly(inputStream);
                    closeQuietly(outputStream);
                    return;
                }
                bufferedOutputStream.write(bArr, 0, i10);
            }
        } catch (Throwable th2) {
            closeQuietly(inputStream);
            closeQuietly(outputStream);
            throw th2;
        }
    }

    public static void createFileSafely(@NonNull File file) throws IOException {
        if (file.exists()) {
            return;
        }
        Exception e = null;
        int i10 = 0;
        boolean z4 = false;
        while (i10 < 3 && !z4) {
            i10++;
            try {
                if (!file.createNewFile()) {
                    SplitLog.w(TAG, "File %s already exists", file.getAbsolutePath());
                }
                z4 = true;
            } catch (Exception e2) {
                e = e2;
                z4 = false;
            }
        }
        if (!z4) {
            throw new IOException(f.e(file, new StringBuilder("Failed to create file ")), e);
        }
        SplitLog.v(TAG, f.e(file, new StringBuilder("Succeed to create file ")), new Object[0]);
    }

    public static synchronized void createFileSafelyLock(@NonNull File file, File file2) throws IOException {
        if (file.exists()) {
            return;
        }
        try {
            try {
                FileLockHelper fileLock = FileLockHelper.getFileLock(file2);
                try {
                    createFileSafely(file);
                    if (file2 != null) {
                        closeQuietly(fileLock);
                    }
                } catch (IOException unused) {
                    throw new IOException("Failed to create file " + file.getAbsolutePath());
                }
            } catch (IOException unused2) {
                throw new IOException("Failed to lock file " + file2.getAbsolutePath());
            }
        } catch (Throwable th2) {
            if (file2 != null) {
                closeQuietly(null);
            }
            throw th2;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean deleteDir(File file) {
        return deleteDir(file, true);
    }

    public static boolean deleteFileSafely(@NonNull File file) {
        if (!file.exists()) {
            return true;
        }
        int i10 = 0;
        boolean z4 = false;
        while (i10 < 3 && !z4) {
            i10++;
            if (file.delete()) {
                z4 = true;
            }
        }
        SplitLog.d(TAG, f.e(file, new StringBuilder("%s to delete file: ")), z4 ? "Succeed" : "Failed");
        return z4;
    }

    public static synchronized boolean deleteFileSafelyLock(@NonNull File file, File file2) throws IOException {
        if (!file.exists()) {
            return true;
        }
        FileLockHelper fileLock = null;
        try {
            try {
                fileLock = FileLockHelper.getFileLock(file2);
                return deleteFileSafely(file);
            } catch (IOException unused) {
                throw new IOException("Failed to lock file " + file2.getAbsolutePath());
            }
        } finally {
            if (file2 != null) {
                closeQuietly(fileLock);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String getMD5(File file) throws Throwable {
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2 = null;
        if (file != null && file.exists()) {
            try {
                fileInputStream = new FileInputStream(file);
            } catch (Exception unused) {
                fileInputStream = null;
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                String md5 = getMD5(fileInputStream);
                closeQuietly(fileInputStream);
                return md5;
            } catch (Exception unused2) {
                closeQuietly(fileInputStream);
                return null;
            } catch (Throwable th3) {
                th = th3;
                fileInputStream2 = fileInputStream;
                closeQuietly(fileInputStream2);
                throw th;
            }
        }
        return null;
    }

    public static boolean isLegalFile(File file) {
        return file != null && file.exists() && file.canRead() && file.isFile() && file.length() > 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static boolean deleteDir(File file, boolean z4) {
        File[] fileArrListFiles;
        if (file == null || !file.exists()) {
            return false;
        }
        if (file.isFile()) {
            deleteFileSafely(file);
            return true;
        }
        if (!file.isDirectory() || (fileArrListFiles = file.listFiles()) == null) {
            return true;
        }
        for (File file2 : fileArrListFiles) {
            deleteDir(file2);
        }
        if (!z4) {
            return true;
        }
        deleteFileSafely(file);
        return true;
    }

    public static String getMD5(InputStream inputStream) {
        int i10;
        if (inputStream == null) {
            return null;
        }
        try {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            StringBuilder sb2 = new StringBuilder(32);
            byte[] bArr = new byte[102400];
            while (true) {
                int i11 = bufferedInputStream.read(bArr);
                if (i11 == -1) {
                    break;
                }
                messageDigest.update(bArr, 0, i11);
            }
            for (byte b : messageDigest.digest()) {
                sb2.append(Integer.toString((b & 255) + 256, 16).substring(1));
            }
            return sb2.toString();
        } catch (Exception unused) {
            return null;
        }
    }

    public static boolean deleteDir(File file, String str) {
        File[] fileArrListFiles;
        if (file == null || !file.exists()) {
            return false;
        }
        if (file.isFile()) {
            deleteFileSafely(file);
            return true;
        }
        if (!file.isDirectory() || (fileArrListFiles = file.listFiles()) == null) {
            return true;
        }
        for (File file2 : fileArrListFiles) {
            if (!file2.getName().equals(str)) {
                deleteDir(file2);
            }
        }
        return true;
    }

    public static void copyFile(File file, File file2) throws IOException {
        file2.setReadOnly();
        copyFile(new FileInputStream(file), new FileOutputStream(file2));
    }
}
