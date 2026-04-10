package Z2;

import A.Q;
import Eg.J;
import We.s;
import android.os.AsyncTask;
import android.text.TextUtils;
import com.android.camera.log.Log;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Enumeration;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
public final class d extends AsyncTask<Void, Void, Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f10420a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public V2.b f10421c;
    public String d;

    /* JADX DEBUG: Another duplicated slice has different insns count: {[GOTO]}, finally: {[GOTO, THROW, INVOKE, MOVE_EXCEPTION, THROW, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:110:0x01a4 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:112:0x01a6 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:141:0x014f */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX DEBUG: Incorrect finally slice size: {[GOTO] complete}, expected: {[GOTO, THROW, INVOKE, MOVE_EXCEPTION, THROW, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object[]] */
    /* JADX DEBUG: Multi-variable search result rejected for r15v13, resolved type: java.lang.String */
    /* JADX DEBUG: Multi-variable search result rejected for r15v14, resolved type: java.lang.String */
    /* JADX DEBUG: Multi-variable search result rejected for r15v15, resolved type: java.lang.String */
    /* JADX DEBUG: Multi-variable search result rejected for r15v3, resolved type: java.lang.String */
    /* JADX DEBUG: Multi-variable search result rejected for r15v4, resolved type: java.lang.String */
    /* JADX DEBUG: Multi-variable search result rejected for r15v5, resolved type: java.lang.String */
    /* JADX DEBUG: Multi-variable search result rejected for r15v8, resolved type: java.lang.String */
    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.os.AsyncTask
    public final Boolean doInBackground(Void[] voidArr) throws Throwable {
        ZipFile zipFile;
        File parentFile;
        ZipFile zipFile2;
        File parentFile2;
        if (isCancelled()) {
            return Boolean.FALSE;
        }
        String zipPath = this.f10420a;
        boolean z4 = true;
        ZipFile zipFile3 = null;
        ZipFile zipFile4 = null;
        if (!"zip".equals(this.d)) {
            if (!"mtz".equals(this.d)) {
                return Boolean.FALSE;
            }
            if (TextUtils.isEmpty(this.b)) {
                this.b = zipPath.replace(".mtz", ".ttf");
            }
            String str = this.b;
            try {
                try {
                    zipFile = new ZipFile(zipPath);
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Exception e) {
                e = e;
            }
            try {
                Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
                while (enumerationEntries.hasMoreElements()) {
                    ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
                    if (zipEntryNextElement.getName().endsWith("ttf")) {
                        File file = new File(str);
                        if (file.exists()) {
                            file.delete();
                        }
                        Ih.b.a(zipFile.getInputStream(zipEntryNextElement), file);
                    }
                }
                try {
                    zipFile.close();
                } catch (IOException e2) {
                    Log.e("MtzDecompressUtils", "extractTTF: ", e2);
                }
                File file2 = new File(zipPath);
                boolean zExists = file2.exists();
                zipFile3 = enumerationEntries;
                zipPath = zExists;
                if (zExists) {
                    file2.delete();
                    zipFile3 = enumerationEntries;
                    zipPath = zExists;
                }
            } catch (Exception e4) {
                e = e4;
                zipFile4 = zipFile;
                Log.e("MtzDecompressUtils", "extract ttf failed, error: %s", e.getMessage());
                if (zipFile4 != null) {
                    try {
                        zipFile4.close();
                    } catch (IOException e7) {
                        Log.e("MtzDecompressUtils", "extractTTF: ", e7);
                    }
                }
                File file3 = new File(zipPath);
                boolean zExists2 = file3.exists();
                if (zExists2) {
                    file3.delete();
                }
                z4 = false;
                zipFile3 = zipFile4;
                zipPath = zExists2;
            } catch (Throwable th3) {
                th = th3;
                zipFile3 = zipFile;
                if (zipFile3 != null) {
                    try {
                        zipFile3.close();
                    } catch (IOException e10) {
                        Log.e("MtzDecompressUtils", "extractTTF: ", e10);
                    }
                }
                File file4 = new File(zipPath);
                if (!file4.exists()) {
                    throw th;
                }
                file4.delete();
                throw th;
            }
            return Boolean.valueOf(z4);
        }
        l.f(zipPath, "zipPath");
        File file5 = new File(zipPath);
        if (file5.exists()) {
            try {
                parentFile = file5.getParentFile();
                zipFile2 = new ZipFile(zipPath);
            } catch (Throwable th4) {
                Log.e("UnZipUtils", "unzip " + zipPath + " error. ", th4);
            }
            try {
                Enumeration<? extends ZipEntry> enumerationEntries2 = zipFile2.entries();
                while (enumerationEntries2.hasMoreElements()) {
                    ZipEntry zipEntryNextElement2 = enumerationEntries2.nextElement();
                    File file6 = new File(parentFile, zipEntryNextElement2.getName());
                    if (zipEntryNextElement2.isDirectory()) {
                        if (!file6.exists()) {
                            file6.mkdirs();
                        }
                    } else if (file6.isHidden()) {
                        Log.w("UnZipUtils", "skip unzip, file: " + file6.getName() + " is hidden", new Object[0]);
                    } else {
                        File parentFile3 = file6.getParentFile();
                        if (parentFile3 != null && !parentFile3.exists() && (parentFile2 = file6.getParentFile()) != null) {
                            parentFile2.mkdirs();
                        }
                        InputStream inputStream = zipFile2.getInputStream(zipEntryNextElement2);
                        try {
                            BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
                            try {
                                FileOutputStream fileOutputStream = new FileOutputStream(file6);
                                try {
                                    BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(fileOutputStream);
                                    try {
                                        byte[] bArr = new byte[8192];
                                        while (true) {
                                            int i10 = bufferedInputStream.read(bArr, 0, 8192);
                                            if (i10 == -1) {
                                                break;
                                            }
                                            bufferedOutputStream.write(bArr, 0, i10);
                                        }
                                        s sVar = s.f9920a;
                                        J.b(bufferedOutputStream, null);
                                        J.b(fileOutputStream, null);
                                        J.b(bufferedInputStream, null);
                                        J.b(inputStream, null);
                                    } finally {
                                    }
                                } finally {
                                }
                            } finally {
                            }
                        } finally {
                        }
                    }
                }
                s sVar2 = s.f9920a;
                J.b(zipFile2, null);
                return Boolean.valueOf(z4);
            } catch (Throwable th5) {
                try {
                    throw th5;
                } catch (Throwable th6) {
                    J.b(zipFile2, th5);
                    throw th6;
                }
            }
        }
        Log.d("UnZipUtils", Q.e("file ", zipPath, " not exists"), new Object[0]);
        z4 = false;
        return Boolean.valueOf(z4);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // android.os.AsyncTask
    public final void onPostExecute(Boolean bool) {
        Boolean bool2 = bool;
        if (this.f10421c == null) {
            return;
        }
        boolean z4 = !isCancelled() && bool2.booleanValue();
        V2.b bVar = this.f10421c;
        bVar.getClass();
        W2.d dVar = (W2.d) bVar.f8950a;
        String str = (String) bVar.b;
        if (z4) {
            dVar.a(str);
        } else {
            dVar.b(str);
        }
    }
}
