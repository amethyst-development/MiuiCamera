package Xb;

import hf.C2712j;
import io.reactivex.ObservableEmitter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipInputStream;
import java.util.zip.ZipOutputStream;

/* JADX INFO: loaded from: classes5.dex */
public final class J {
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    public static final void a(ZipFile zipFile, File file, L2.i iVar) throws IOException {
        file.mkdirs();
        Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
        kotlin.jvm.internal.l.e(enumerationEntries, "entries(...)");
        Iterator it = ((Bg.a) Bg.q.x(new Xe.n(enumerationEntries))).iterator();
        long j10 = 0;
        long size = 0;
        while (it.hasNext()) {
            size += ((ZipEntry) it.next()).getSize();
        }
        Enumeration<? extends ZipEntry> enumerationEntries2 = zipFile.entries();
        kotlin.jvm.internal.l.e(enumerationEntries2, "entries(...)");
        for (ZipEntry zipEntry : (Bg.a) Bg.q.x(new Xe.n(enumerationEntries2))) {
            String name = zipEntry.getName();
            kotlin.jvm.internal.l.e(name, "getName(...)");
            if (Cg.p.Q(name, "../", false)) {
                throw new IOException("unsafe path ../");
            }
            String name2 = zipEntry.getName();
            kotlin.jvm.internal.l.e(name2, "getName(...)");
            File fileN = C2712j.N(file, name2);
            C2712j.I(fileN);
            if (zipEntry.isDirectory()) {
                fileN.mkdirs();
            } else {
                t.k(fileN);
                FileOutputStream fileOutputStream = new FileOutputStream(fileN);
                try {
                    InputStream inputStream = zipFile.getInputStream(zipEntry);
                    kotlin.jvm.internal.l.e(inputStream, "getInputStream(...)");
                    long jG = Ae.b.g(inputStream, fileOutputStream, 8192);
                    Eg.J.b(fileOutputStream, null);
                    j10 += jG;
                    if (iVar != null) {
                        ((ObservableEmitter) iVar.f4636a).onNext(Integer.valueOf((int) ((j10 / size) * ((long) 100))));
                    }
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        Eg.J.b(fileOutputStream, th2);
                        throw th3;
                    }
                }
            }
        }
        if (iVar != null) {
            ((ObservableEmitter) iVar.f4636a).onNext(100);
        }
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    public static final void b(ZipInputStream zipInputStream, File file) throws IOException {
        file.mkdirs();
        while (true) {
            ZipEntry nextEntry = zipInputStream.getNextEntry();
            if (nextEntry == null) {
                return;
            }
            String name = nextEntry.getName();
            kotlin.jvm.internal.l.e(name, "getName(...)");
            if (Cg.p.Q(name, "../", false)) {
                throw new IOException("unsafe path ../");
            }
            String name2 = nextEntry.getName();
            kotlin.jvm.internal.l.e(name2, "getName(...)");
            File fileN = C2712j.N(file, name2);
            C2712j.I(fileN);
            if (nextEntry.isDirectory()) {
                fileN.mkdirs();
            } else {
                t.k(fileN);
                FileOutputStream fileOutputStream = new FileOutputStream(fileN);
                try {
                    Ae.b.g(zipInputStream, fileOutputStream, 8192);
                    Eg.J.b(fileOutputStream, null);
                } finally {
                }
            }
        }
    }

    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    public static final void c(ZipOutputStream zipOutputStream, File file) throws IOException {
        File[] fileArrListFiles;
        if (!file.isDirectory()) {
            zipOutputStream.putNextEntry(new ZipEntry(file.getName()));
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                Ae.b.g(fileInputStream, zipOutputStream, 8192);
                Eg.J.b(fileInputStream, null);
                zipOutputStream.closeEntry();
                return;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    Eg.J.b(fileInputStream, th2);
                    throw th3;
                }
            }
        }
        File file2 = file.isDirectory() ? file : null;
        if (file2 == null || (fileArrListFiles = file2.listFiles()) == null || fileArrListFiles.length <= 0) {
            zipOutputStream.putNextEntry(new ZipEntry(androidx.concurrent.futures.a.g(file.getName(), File.separator)));
            zipOutputStream.closeEntry();
            return;
        }
        File[] fileArrListFiles2 = file.listFiles();
        if (fileArrListFiles2 != null) {
            for (File file3 : fileArrListFiles2) {
                kotlin.jvm.internal.l.c(file3);
                c(zipOutputStream, file3);
            }
        }
    }
}
