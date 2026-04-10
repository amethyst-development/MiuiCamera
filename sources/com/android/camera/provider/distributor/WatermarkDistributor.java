package com.android.camera.provider.distributor;

import A.P;
import Ae.b;
import Bg.l;
import Eg.J;
import We.k;
import We.s;
import android.content.ContentProvider;
import android.content.Context;
import android.os.Bundle;
import android.os.MemoryFile;
import android.os.ParcelFileDescriptor;
import androidx.annotation.Keep;
import androidx.core.app.NotificationCompat;
import com.android.camera.log.Log;
import ga.c;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.nio.file.Path;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import kotlin.Metadata;
import n9.C3012E;

/* JADX INFO: loaded from: classes2.dex */
@Keep
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\b\u0007\u0018\u0000 \"2\u00020\u0001:\u0001\"B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\tH\u0016J\n\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0002J\u0014\u0010\u0010\u001a\u0004\u0018\u00010\t2\b\u0010\r\u001a\u0004\u0018\u00010\tH\u0002J \u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000fH\u0002J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J \u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\u0018\u0010\u001f\u001a\u00020\u001a2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u000e\u0010 \u001a\b\u0012\u0004\u0012\u00020\u000b0!H\u0016R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/android/camera/provider/distributor/WatermarkDistributor;", "Lcom/xiaomi/camera/distribution/Distributor;", "<init>", "()V", "context", "Landroid/content/Context;", "contentProvider", "Landroid/content/ContentProvider;", NotificationCompat.CATEGORY_CALL, "Landroid/os/Bundle;", "method", "", "arg", "extras", "getRootDir", "Ljava/io/File;", WatermarkDistributor.METHOD_GET_WATERMARK_SRC_ZIP, "hitTarget", "wmName", "wmNum", "rootDir", "getPfdFromMemoryFile", "Landroid/os/ParcelFileDescriptor;", "memoryFile", "Landroid/os/MemoryFile;", "addFileToZip", "", "file", "baseDir", "zipOut", "Ljava/util/zip/ZipOutputStream;", "create", "methods", "", "Companion", "app_globalRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class WatermarkDistributor implements c {
    private static final String KEY_WATERMARK_NUM = "key_watermark_num";
    private static final String KEY_WATERMARK_ZIP_DESC = "zip_descriptor";
    private static final String KEY_WATERMARK_ZIP_LENGTH = "zip_length";
    private static final String METHOD_GET_WATERMARK_SRC_ZIP = "getWatermarkSrcZip";
    private static final String TAG = "WatermarkDistributor";
    private ContentProvider contentProvider;
    private Context context;
    private static final List<String> ignoreDirList = l.q("userData");

    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    private final void addFileToZip(File file, File baseDir, ZipOutputStream zipOut) throws IOException {
        String path = baseDir.toURI().relativize(file.toURI()).getPath();
        if (!file.isDirectory()) {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                zipOut.putNextEntry(new ZipEntry(path));
                b.g(fileInputStream, zipOut, 8192);
                zipOut.closeEntry();
                s sVar = s.f9920a;
                J.b(fileInputStream, null);
                return;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    J.b(fileInputStream, th2);
                    throw th3;
                }
            }
        }
        if (ignoreDirList.contains(file.getName())) {
            return;
        }
        kotlin.jvm.internal.l.c(path);
        if (path.length() > 0) {
            zipOut.putNextEntry(new ZipEntry(path.concat("/")));
            zipOut.closeEntry();
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                kotlin.jvm.internal.l.c(file2);
                addFileToZip(file2, baseDir, zipOut);
            }
        }
    }

    private final ParcelFileDescriptor getPfdFromMemoryFile(MemoryFile memoryFile) throws IllegalAccessException, IOException, InvocationTargetException {
        Object objInvoke = MemoryFile.class.getDeclaredMethod("getFileDescriptor", null).invoke(memoryFile, null);
        kotlin.jvm.internal.l.d(objInvoke, "null cannot be cast to non-null type java.io.FileDescriptor");
        ParcelFileDescriptor parcelFileDescriptorDup = ParcelFileDescriptor.dup((FileDescriptor) objInvoke);
        kotlin.jvm.internal.l.e(parcelFileDescriptorDup, "dup(...)");
        return parcelFileDescriptorDup;
    }

    private final File getRootDir() {
        try {
            C3012E c3012e = C3012E.f26691a;
            Path path = C3012E.f26697j;
            if (path != null) {
                return path.toFile();
            }
            kotlin.jvm.internal.l.n("workingPath");
            throw null;
        } catch (Throwable th2) {
            Throwable thA = k.a(We.l.a(th2));
            if (thA != null) {
                Log.e(TAG, "getRootDir: fail with - " + thA, new Object[0]);
            }
            return null;
        }
    }

    private final Bundle getWatermarkSrcZip(Bundle extras) {
        String string = extras != null ? extras.getString(KEY_WATERMARK_NUM) : null;
        File rootDir = getRootDir();
        Log.d(TAG, "getWatermarkSrcZip: keyWatermarkNum=" + string + ", rootDir=" + rootDir, new Object[0]);
        if (string == null || rootDir == null) {
            Log.e(TAG, "getWatermarkSrcZip: requirements not satisfied, return.", new Object[0]);
            return null;
        }
        File[] fileArrListFiles = rootDir.listFiles();
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                if (file.isDirectory()) {
                    File file2 = new File(file, string);
                    if (file2.exists() && file2.isDirectory()) {
                        try {
                            return this.hitTarget(file, file2, rootDir);
                        } catch (Throwable th2) {
                            Throwable thA = k.a(We.l.a(th2));
                            if (thA != null) {
                                Log.e(TAG, "getWatermarkSrcZip: exception occur: " + thA, new Object[0]);
                                return null;
                            }
                        }
                    }
                }
            }
        }
        return null;
    }

    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    private final Bundle hitTarget(File wmName, File wmNum, File rootDir) throws IllegalAccessException, IOException, InvocationTargetException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ZipOutputStream zipOutputStream = new ZipOutputStream(new BufferedOutputStream(byteArrayOutputStream));
        try {
            addFileToZip(wmNum, rootDir, zipOutputStream);
            File[] fileArrListFiles = wmName.listFiles();
            if (fileArrListFiles != null) {
                for (File file : fileArrListFiles) {
                    if (file.isFile()) {
                        addFileToZip(file, rootDir, zipOutputStream);
                    }
                }
                s sVar = s.f9920a;
            }
            J.b(zipOutputStream, null);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            int length = byteArray.length;
            MemoryFile memoryFile = new MemoryFile("watermarks", length);
            memoryFile.writeBytes(byteArray, 0, 0, length);
            memoryFile.allowPurging(false);
            ParcelFileDescriptor pfdFromMemoryFile = getPfdFromMemoryFile(memoryFile);
            memoryFile.close();
            Log.d(TAG, "getWatermarkSrcZip: pfd=" + pfdFromMemoryFile + ", fileLength=" + length, new Object[0]);
            Bundle bundle = new Bundle();
            bundle.putInt(KEY_WATERMARK_ZIP_LENGTH, length);
            bundle.putParcelable(KEY_WATERMARK_ZIP_DESC, pfdFromMemoryFile);
            return bundle;
        } finally {
        }
    }

    @Override // ga.c
    public Bundle call(String method, String arg, Bundle extras) {
        kotlin.jvm.internal.l.f(method, "method");
        if (this.context == null) {
            Log.e(TAG, "call: context is null, return.", new Object[0]);
            return null;
        }
        StringBuilder sbG = P.g("call: method=", method, ", arg=", arg, ", extras=");
        sbG.append(extras);
        Log.d(TAG, sbG.toString(), new Object[0]);
        if (method.equals(METHOD_GET_WATERMARK_SRC_ZIP)) {
            return getWatermarkSrcZip(extras);
        }
        return null;
    }

    @Override // ga.c
    public void create(Context context, ContentProvider contentProvider) {
        kotlin.jvm.internal.l.f(context, "context");
        kotlin.jvm.internal.l.f(contentProvider, "contentProvider");
        Log.d(TAG, "create", new Object[0]);
        this.context = context;
        this.contentProvider = contentProvider;
    }

    @Override // ga.c
    public List<String> methods() {
        return l.q(METHOD_GET_WATERMARK_SRC_ZIP);
    }
}
