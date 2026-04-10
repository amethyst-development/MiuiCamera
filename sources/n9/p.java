package n9;

import A.N;
import A.N2;
import A.P;
import A.Q;
import Eg.C0833f;
import Eg.J;
import L0.C0919k;
import L0.U;
import af.C1192i;
import android.os.ParcelFileDescriptor;
import android.os.SharedMemory;
import com.android.camera.log.Log;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.iqiyi.android.qigsaw.core.common.SplitConstants;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.SimpleFileVisitor;
import java.nio.file.attribute.BasicFileAttributes;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import kotlin.jvm.internal.Lambda;
import o9.C3101a;
import vendor.xiaomi.hardware.misys.common.Ashmem;

/* JADX INFO: loaded from: classes4.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f26723a;

    public static final class a extends Lambda implements lf.l<Byte, CharSequence> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f26724a = new a(1);

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.l
        public final CharSequence invoke(Byte b) {
            return String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b.byteValue())}, 1));
        }
    }

    public static final class b extends SimpleFileVisitor<Path> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Path f26725a;
        public final /* synthetic */ ZipOutputStream b;

        public b(Path path, ZipOutputStream zipOutputStream) {
            this.f26725a = path;
            this.b = zipOutputStream;
        }

        @Override // java.nio.file.SimpleFileVisitor, java.nio.file.FileVisitor
        public final FileVisitResult preVisitDirectory(Object obj, BasicFileAttributes attrs) throws IOException {
            Path dir = (Path) obj;
            kotlin.jvm.internal.l.f(dir, "dir");
            kotlin.jvm.internal.l.f(attrs, "attrs");
            Path path = this.f26725a;
            if (!dir.equals(path)) {
                ZipEntry zipEntry = new ZipEntry(Cg.m.N(path.relativize(dir).toString(), "\\", "/").concat("/"));
                ZipOutputStream zipOutputStream = this.b;
                zipOutputStream.putNextEntry(zipEntry);
                zipOutputStream.closeEntry();
            }
            return FileVisitResult.CONTINUE;
        }

        @Override // java.nio.file.SimpleFileVisitor, java.nio.file.FileVisitor
        public final FileVisitResult visitFile(Object obj, BasicFileAttributes attrs) throws IOException {
            Path file = (Path) obj;
            kotlin.jvm.internal.l.f(file, "file");
            kotlin.jvm.internal.l.f(attrs, "attrs");
            if (Cg.m.H(file.getFileName().toString(), SplitConstants.DOT_ZIP, false)) {
                return FileVisitResult.CONTINUE;
            }
            ZipEntry zipEntry = new ZipEntry(Cg.m.N(this.f26725a.relativize(file).toString(), "\\", "/"));
            ZipOutputStream zipOutputStream = this.b;
            zipOutputStream.putNextEntry(zipEntry);
            Files.copy(file, zipOutputStream);
            zipOutputStream.closeEntry();
            return FileVisitResult.CONTINUE;
        }
    }

    public static void a(String dirPath) {
        File[] fileArrListFiles;
        kotlin.jvm.internal.l.f(dirPath, "dirPath");
        File file = new File(dirPath);
        if (!file.exists() || !file.isDirectory() || (fileArrListFiles = file.listFiles()) == null || fileArrListFiles.length == 0) {
            return;
        }
        for (File file2 : fileArrListFiles) {
            if (file2.isFile()) {
                file2.delete();
            }
        }
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[GOTO]}, finally: {[GOTO, THROW, INVOKE, MOVE_EXCEPTION, THROW, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    public static void b(String originPath, String targetPath, String dataName) {
        FileOutputStream fileOutputStream;
        byte[] bArr;
        kotlin.jvm.internal.l.f(originPath, "originPath");
        kotlin.jvm.internal.l.f(targetPath, "targetPath");
        kotlin.jvm.internal.l.f(dataName, "dataName");
        File file = new File(originPath);
        File file2 = new File(targetPath, dataName);
        try {
            if (!file2.getParentFile().exists()) {
                file2.getParentFile().mkdirs();
            }
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                fileOutputStream = new FileOutputStream(file2);
                try {
                    bArr = new byte[1024];
                } finally {
                }
            } finally {
            }
            while (true) {
                int i10 = fileInputStream.read(bArr);
                if (i10 <= 0) {
                    We.s sVar = We.s.f9920a;
                    J.b(fileOutputStream, null);
                    J.b(fileInputStream, null);
                    return;
                }
                fileOutputStream.write(bArr, 0, i10);
            }
        } catch (IOException e) {
            Log.w("FileUtil", "copyDefaultDataToCurrentDir->IOException: " + e, new Object[0]);
        }
    }

    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r12v2, resolved type: java.security.MessageDigest */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0262 A[ADDED_TO_REGION, EDGE_INSN: B:150:0x0262->B:112:0x0262 BREAK  A[LOOP:2: B:91:0x01de->B:111:0x025f], REMOVE, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01e4  */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void c(Path path, Path path2) throws Throwable {
        File[] fileArr;
        String str;
        Pattern pattern;
        int i10;
        int iN;
        byte[] bArr;
        String str2;
        int i11;
        int i12;
        int i13;
        byte[] bArrV;
        Path path3 = path2;
        File file = path.toFile();
        String str3 = "FileUtil";
        ?? r52 = 0;
        if (!file.exists() || !file.isDirectory()) {
            Log.d("FileUtil", "copyDir: Invalid directory path: " + path, new Object[0]);
            return;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            Pattern patternCompile = Pattern.compile("^mivi_\\d+\\.json$");
            kotlin.jvm.internal.l.e(patternCompile, "compile(...)");
            int length = fileArrListFiles.length;
            int i14 = 0;
            while (i14 < length) {
                File file2 = fileArrListFiles[i14];
                if (file2.isDirectory()) {
                    Path vendorDst = path3.resolve(file2.getName());
                    kotlin.jvm.internal.l.e(vendorDst, "vendorDst");
                    f(vendorDst);
                    Path path4 = file2.toPath();
                    kotlin.jvm.internal.l.e(path4, "file.toPath()");
                    c(path4, vendorDst);
                } else {
                    String name = file2.getName();
                    kotlin.jvm.internal.l.e(name, "file.name");
                    if (!patternCompile.matcher(name).matches()) {
                        String name2 = file2.getName();
                        kotlin.jvm.internal.l.e(name2, "file.name");
                        if (Cg.p.Q(name2, "force", r52) || !Ra.a.b(path2.toString(), file2.getName())) {
                            File file3 = new File(path3.resolve(file2.getName()).toString());
                            Path path5 = file2.toPath();
                            kotlin.jvm.internal.l.e(path5, "file.toPath()");
                            Path path6 = file3.toPath();
                            kotlin.jvm.internal.l.e(path6, "dstFile.toPath()");
                            d(path5, path6);
                            byte[] bArr2 = new byte[4096];
                            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                            FileInputStream fileInputStream = new FileInputStream(file2);
                            try {
                                for (int i15 = fileInputStream.read(bArr2); i15 != -1; i15 = fileInputStream.read(bArr2)) {
                                    messageDigest.update(bArr2, r52, i15);
                                }
                                We.s sVar = We.s.f9920a;
                                J.b(fileInputStream, null);
                                byte[] bArrDigest = messageDigest.digest();
                                kotlin.jvm.internal.l.e(bArrDigest, "md.digest()");
                                String strM = Xe.k.M(bArrDigest, "", null, null, q.f26726a, 30);
                                String string = path2.toString();
                                String name3 = file2.getName();
                                if (Ra.a.f8262a == null) {
                                    Ra.a.d();
                                }
                                if (Ra.a.f8262a == null) {
                                    android.util.Log.e("MiSysProxyV2", "Unable to load IMiSysImpl!");
                                    fileArr = fileArrListFiles;
                                    str = str3;
                                    pattern = patternCompile;
                                    i10 = length;
                                } else {
                                    try {
                                        pattern = patternCompile;
                                        i10 = length;
                                        try {
                                            iN = (int) Ra.a.f8262a.n(string, name3);
                                        } catch (Exception e) {
                                            e = e;
                                            fileArr = fileArrListFiles;
                                            str = str3;
                                        }
                                    } catch (Exception e2) {
                                        e = e2;
                                        fileArr = fileArrListFiles;
                                        str = str3;
                                        pattern = patternCompile;
                                        i10 = length;
                                    }
                                    if (iN <= 0) {
                                        android.util.Log.e("MiSysProxyV2", "File size is error: " + iN);
                                        fileArr = fileArrListFiles;
                                        str = str3;
                                    } else {
                                        SharedMemory sharedMemoryCreate = SharedMemory.create("my_shm", iN);
                                        fileArr = fileArrListFiles;
                                        try {
                                            Method declaredMethod = SharedMemory.class.getDeclaredMethod("getFdDup", null);
                                            declaredMethod.setAccessible(true);
                                            ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) declaredMethod.invoke(sharedMemoryCreate, null);
                                            if (parcelFileDescriptor == null || parcelFileDescriptor.getFileDescriptor() == null) {
                                                str = str3;
                                                android.util.Log.e("MiSysProxyV2", "Failed to get pfd");
                                                if (sharedMemoryCreate != null) {
                                                    sharedMemoryCreate.close();
                                                }
                                            } else {
                                                try {
                                                    Ashmem ashmem = new Ashmem();
                                                    ashmem.f29443a = parcelFileDescriptor;
                                                    str = str3;
                                                    try {
                                                        ashmem.b = iN;
                                                        Ra.a.f8262a.m0(ashmem, string, name3);
                                                        bArr = new byte[iN];
                                                        sharedMemoryCreate.mapReadWrite().get(bArr);
                                                        try {
                                                            parcelFileDescriptor.close();
                                                            try {
                                                                sharedMemoryCreate.close();
                                                            } catch (Exception e4) {
                                                                e = e4;
                                                                android.util.Log.w("MiSysProxyV2", e);
                                                                bArr = null;
                                                                String strH = h(bArr);
                                                                str2 = str;
                                                                Log.d(str2, N.g("src MD5: ", strM, ", dst MD5: ", strH), new Object[0]);
                                                                i11 = 0;
                                                                while (true) {
                                                                    i12 = i11 + 1;
                                                                    if (i11 < 5) {
                                                                    }
                                                                    i11 = i12;
                                                                }
                                                                i13 = 1;
                                                                i14 += i13;
                                                                path3 = path2;
                                                                str3 = str2;
                                                                patternCompile = pattern;
                                                                length = i10;
                                                                fileArrListFiles = fileArr;
                                                                r52 = 0;
                                                            }
                                                            String strH2 = h(bArr);
                                                            str2 = str;
                                                            Log.d(str2, N.g("src MD5: ", strM, ", dst MD5: ", strH2), new Object[0]);
                                                            i11 = 0;
                                                            while (true) {
                                                                i12 = i11 + 1;
                                                                if (i11 < 5 || kotlin.jvm.internal.l.a(strM, strH2)) {
                                                                    break;
                                                                }
                                                                StringBuilder sbG = P.g("src MD5: ", strM, ", dst MD5: ", strH2, ", dst file is error! retry index: ");
                                                                sbG.append(i12);
                                                                Log.d(str2, sbG.toString(), new Object[0]);
                                                                Path path7 = file2.toPath();
                                                                kotlin.jvm.internal.l.e(path7, "file.toPath()");
                                                                Path path8 = file3.toPath();
                                                                kotlin.jvm.internal.l.e(path8, "dstFile.toPath()");
                                                                d(path7, path8);
                                                                String string2 = path2.toString();
                                                                String name4 = file2.getName();
                                                                if (Ra.a.f8262a == null) {
                                                                    Ra.a.d();
                                                                }
                                                                if (Ra.a.f8262a == null) {
                                                                    android.util.Log.e("MiSysProxyV2", "Unable to load IMiSysImpl!");
                                                                } else {
                                                                    try {
                                                                        bArrV = Ra.a.f8262a.v(string2, name4);
                                                                    } catch (Exception e7) {
                                                                        android.util.Log.w("MiSysProxyV2", "MiSys read failed, please check permissions: \n" + e7);
                                                                        bArrV = null;
                                                                    }
                                                                    strH2 = h(bArrV);
                                                                    if (i12 != 5 && !kotlin.jvm.internal.l.a(strM, strH2)) {
                                                                        Ra.a.a(path2.toString(), file2.getName());
                                                                        Log.e(str2, "copyFile: copy file failed!", new Object[0]);
                                                                    }
                                                                    i11 = i12;
                                                                }
                                                                bArrV = null;
                                                                strH2 = h(bArrV);
                                                                if (i12 != 5) {
                                                                }
                                                                i11 = i12;
                                                            }
                                                            i13 = 1;
                                                        } catch (Throwable th2) {
                                                            th = th2;
                                                            Throwable th3 = th;
                                                            if (sharedMemoryCreate != null) {
                                                                try {
                                                                    sharedMemoryCreate.close();
                                                                } catch (Throwable th4) {
                                                                    th3.addSuppressed(th4);
                                                                }
                                                            }
                                                            throw th3;
                                                        }
                                                    } catch (Throwable th5) {
                                                        th = th5;
                                                        Throwable th6 = th;
                                                        try {
                                                            parcelFileDescriptor.close();
                                                        } catch (Throwable th7) {
                                                            th6.addSuppressed(th7);
                                                        }
                                                        throw th6;
                                                    }
                                                } catch (Throwable th8) {
                                                    th = th8;
                                                    str = str3;
                                                }
                                            }
                                        } catch (Throwable th9) {
                                            th = th9;
                                            str = str3;
                                        }
                                    }
                                }
                                bArr = null;
                                String strH22 = h(bArr);
                                str2 = str;
                                Log.d(str2, N.g("src MD5: ", strM, ", dst MD5: ", strH22), new Object[0]);
                                i11 = 0;
                                while (true) {
                                    i12 = i11 + 1;
                                    if (i11 < 5) {
                                        break;
                                    }
                                    break;
                                    break;
                                    i11 = i12;
                                }
                                i13 = 1;
                            } catch (Throwable th10) {
                                try {
                                    throw th10;
                                } catch (Throwable th11) {
                                    J.b(fileInputStream, th10);
                                    throw th11;
                                }
                            }
                        }
                    }
                    i14 += i13;
                    path3 = path2;
                    str3 = str2;
                    patternCompile = pattern;
                    length = i10;
                    fileArrListFiles = fileArr;
                    r52 = 0;
                }
                fileArr = fileArrListFiles;
                pattern = patternCompile;
                i10 = length;
                i13 = 1;
                str2 = str3;
                i14 += i13;
                path3 = path2;
                str3 = str2;
                patternCompile = pattern;
                length = i10;
                fileArrListFiles = fileArr;
                r52 = 0;
            }
        }
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[INVOKE, MOVE_EXCEPTION, INVOKE, MOVE_EXCEPTION] complete} */
    public static void d(Path path, Path path2) {
        if (f26723a) {
            Log.d("FileUtil", "copyFile: srcFile: " + path + " dstFile: " + path2, new Object[0]);
            if (!path.toFile().exists()) {
                Log.d("FileUtil", "copyFile: Invalid file path: " + path, new Object[0]);
                return;
            }
            String string = path.getParent().toString();
            String string2 = path.getFileName().toString();
            String string3 = path2.getParent().toString();
            String string4 = path2.getFileName().toString();
            if (Ra.a.f8262a == null) {
                Ra.a.d();
            }
            if (Ra.a.f8262a == null) {
                android.util.Log.e("MiSysProxyV2", "Unable to load IMiSysImpl!");
                return;
            }
            File file = new File(string + '/' + string2);
            if (!file.exists()) {
                android.util.Log.e("MiSysProxyV2", "Source file does not exist: " + file.getAbsolutePath());
                return;
            }
            int length = (int) file.length();
            try {
                SharedMemory sharedMemoryCreate = SharedMemory.create("my_shm", length);
                try {
                    FileInputStream fileInputStream = new FileInputStream(file);
                    try {
                        FileChannel channel = fileInputStream.getChannel();
                        try {
                            ByteBuffer byteBufferMapReadWrite = sharedMemoryCreate.mapReadWrite();
                            channel.read(byteBufferMapReadWrite);
                            Method declaredMethod = SharedMemory.class.getDeclaredMethod("getFdDup", null);
                            declaredMethod.setAccessible(true);
                            ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) declaredMethod.invoke(sharedMemoryCreate, null);
                            if (parcelFileDescriptor == null || parcelFileDescriptor.getFileDescriptor() == null) {
                                android.util.Log.e("MiSysProxyV2", "Failed to get pfd");
                                channel.close();
                                fileInputStream.close();
                            } else {
                                try {
                                    Ashmem ashmem = new Ashmem();
                                    ashmem.f29443a = parcelFileDescriptor;
                                    long j10 = length;
                                    ashmem.b = j10;
                                    Ra.a.f8262a.b(ashmem, string3, string4, j10);
                                    SharedMemory.unmap(byteBufferMapReadWrite);
                                    parcelFileDescriptor.close();
                                    channel.close();
                                    fileInputStream.close();
                                } finally {
                                }
                            }
                            sharedMemoryCreate.close();
                        } finally {
                        }
                    } finally {
                    }
                } finally {
                }
            } catch (Exception e) {
                android.util.Log.w("MiSysProxyV2", e);
            }
        }
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[GOTO]}, finally: {[GOTO, THROW, INVOKE, MOVE_EXCEPTION, THROW, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    public static void e(String originPath, String targetPath, String dataName) {
        FileOutputStream fileOutputStream;
        byte[] bArr;
        kotlin.jvm.internal.l.f(originPath, "originPath");
        kotlin.jvm.internal.l.f(targetPath, "targetPath");
        kotlin.jvm.internal.l.f(dataName, "dataName");
        File file = new File(originPath, dataName);
        File file2 = new File(targetPath, dataName);
        try {
            if (!file2.getParentFile().exists()) {
                file2.getParentFile().mkdirs();
            }
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                fileOutputStream = new FileOutputStream(file2);
                try {
                    bArr = new byte[1024];
                } finally {
                }
            } finally {
            }
            while (true) {
                int i10 = fileInputStream.read(bArr);
                if (i10 <= 0) {
                    We.s sVar = We.s.f9920a;
                    J.b(fileOutputStream, null);
                    J.b(fileInputStream, null);
                    return;
                }
                fileOutputStream.write(bArr, 0, i10);
            }
        } catch (IOException e) {
            Log.w("FileUtil", "copyUserDataToCurrentDir->IOException: " + e, new Object[0]);
        }
    }

    public static void f(Path path) {
        if (!f26723a || Ra.a.b(path.getParent().toString(), path.getFileName().toString())) {
            return;
        }
        Log.e("FileUtil", "createDir: " + path, new Object[0]);
        String string = path.getParent().toString();
        String string2 = path.getFileName().toString();
        if (Ra.a.f8262a == null) {
            Ra.a.d();
        }
        if (Ra.a.f8262a == null) {
            android.util.Log.e("MiSysProxyV2", "Unable to load IMiSysImpl!");
            return;
        }
        try {
            Ra.a.f8262a.I(string, string2);
        } catch (Exception e) {
            android.util.Log.w("MiSysProxyV2", e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:97:0x0116 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList g(File file, ArrayList arrayList, boolean z4) throws Throwable {
        File[] fileArr;
        int i10;
        int i11;
        File[] fileArr2;
        int i12;
        int i13;
        com.xiaomi.cam.watermark.b bVar;
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList2 = new ArrayList();
        int i14 = 0;
        if (file == null || !file.exists() || !file.isDirectory()) {
            Log.d("FileUtil", "initWatermarks: is null " + (file == null) + ", exist " + (file != null ? Boolean.valueOf(file.exists()) : null) + ", isDirectory " + (file != null ? Boolean.valueOf(file.isDirectory()) : null), new Object[0]);
            return arrayList2;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return arrayList2;
        }
        Arrays.sort(fileArrListFiles, Comparator.comparing(new O1.d(j.f26714a, 3)));
        Log.d("FileUtil", N2.g("group list ", Xe.k.N(fileArrListFiles, ", ", null, null, k.f26715a, 30)), new Object[0]);
        int length = fileArrListFiles.length;
        int i15 = 0;
        while (i15 < length) {
            File file2 = fileArrListFiles[i15];
            if (file2.isDirectory()) {
                try {
                    Path path = file2.toPath();
                    kotlin.jvm.internal.l.e(path, "groupFolder.toPath()");
                    C3009B c3009b = new C3009B(path);
                    ArrayList arrayList3 = c3009b.b;
                    File[] fileArrListFiles2 = file2.listFiles();
                    if (fileArrListFiles2 == null) {
                        Log.d("FileUtil", Q.e("initWatermarks: ", file2.getName(), "  list file is null"), new Object[i14]);
                        i11 = i14;
                        fileArr = fileArrListFiles;
                        i10 = length;
                    } else {
                        fileArr = fileArrListFiles;
                        Arrays.sort(fileArrListFiles2, Comparator.comparing(new C0919k(l.f26716a, 4)));
                        Log.d("FileUtil", N2.g("watermark list ", Xe.k.N(fileArrListFiles2, ", ", null, null, m.f26717a, 30)), new Object[0]);
                        int length2 = fileArrListFiles2.length;
                        int i16 = 0;
                        while (i16 < length2) {
                            File file3 = fileArrListFiles2[i16];
                            if (file3.isDirectory()) {
                                fileArr2 = fileArrListFiles2;
                                try {
                                    Path path2 = file3.toPath();
                                    kotlin.jvm.internal.l.e(path2, "watermarkFolder.toPath()");
                                    if (arrayList == null) {
                                        i12 = length2;
                                        i13 = length;
                                        bVar = null;
                                        if (bVar == null) {
                                            try {
                                                if (kotlin.jvm.internal.l.a(file3.getName(), IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE)) {
                                                    Path path3 = file3.toPath();
                                                    kotlin.jvm.internal.l.e(path3, "watermarkFolder.toPath()");
                                                    bVar = new C3101a(path3, z4);
                                                } else {
                                                    Path path4 = file3.toPath();
                                                    kotlin.jvm.internal.l.e(path4, "watermarkFolder.toPath()");
                                                    bVar = new com.xiaomi.cam.watermark.b(path4, z4);
                                                }
                                            } catch (Exception unused) {
                                                Log.d("FileUtil", Q.e("initWatermarks: ", file3.getName(), "  load failed, skip!!"), new Object[0]);
                                            }
                                        }
                                        bVar.e = c3009b;
                                        arrayList3.add(bVar);
                                    } else {
                                        Iterator it = arrayList.iterator();
                                        while (it.hasNext()) {
                                            i12 = length2;
                                            try {
                                                Iterator it2 = ((C3009B) it.next()).b.iterator();
                                                while (it2.hasNext()) {
                                                    Iterator it3 = it2;
                                                    bVar = (com.xiaomi.cam.watermark.b) it2.next();
                                                    i13 = length;
                                                    if (bVar.f18246a.equals(path2)) {
                                                        break;
                                                    }
                                                    length = i13;
                                                    it2 = it3;
                                                }
                                                length2 = i12;
                                            } catch (Exception unused2) {
                                                i13 = length;
                                                Log.d("FileUtil", Q.e("initWatermarks: ", file3.getName(), "  load failed, skip!!"), new Object[0]);
                                                i16++;
                                                fileArrListFiles2 = fileArr2;
                                                length = i13;
                                                length2 = i12;
                                            }
                                        }
                                        i12 = length2;
                                        i13 = length;
                                        bVar = null;
                                        if (bVar == null) {
                                        }
                                        bVar.e = c3009b;
                                        arrayList3.add(bVar);
                                    }
                                } catch (Exception unused3) {
                                    i12 = length2;
                                }
                            } else {
                                fileArr2 = fileArrListFiles2;
                                i12 = length2;
                                i13 = length;
                            }
                            i16++;
                            fileArrListFiles2 = fileArr2;
                            length = i13;
                            length2 = i12;
                        }
                        i10 = length;
                        if (!arrayList3.isEmpty()) {
                            arrayList2.add(c3009b);
                        }
                        i11 = 0;
                    }
                } catch (Exception unused4) {
                    fileArr = fileArrListFiles;
                    i10 = length;
                    i11 = 0;
                    Log.d("FileUtil", Q.e("initWatermarks: ", file2.getName(), "  load failed, skip!!"), new Object[0]);
                }
            } else {
                i11 = i14;
                fileArr = fileArrListFiles;
                i10 = length;
            }
            i15++;
            fileArrListFiles = fileArr;
            i14 = i11;
            length = i10;
        }
        Log.d("FileUtil", V1.A.d(System.currentTimeMillis() - jCurrentTimeMillis, "initCost 1: ", " ms"), new Object[i14]);
        try {
            C0833f.c(C1192i.f10857a, new n(arrayList2, null));
        } catch (Exception e) {
            e.printStackTrace();
        }
        Iterator it4 = arrayList2.iterator();
        while (it4.hasNext()) {
            ((C3009B) it4.next()).b.removeIf(new U(o.f26722a, 4));
        }
        Iterator it5 = arrayList2.iterator();
        while (it5.hasNext()) {
            ArrayList arrayList4 = ((C3009B) it5.next()).b;
            if (arrayList4.size() > 1) {
                Xe.q.M(arrayList4, new C3010C());
            }
        }
        if (arrayList2.size() > 1) {
            Xe.q.M(arrayList2, new com.xiaomi.microfilm.vlog.vv.u(1));
        }
        Log.d("FileUtil", V1.A.d(System.currentTimeMillis() - jCurrentTimeMillis, "initCost 2: ", " ms"), new Object[0]);
        return arrayList2;
    }

    public static String h(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            Log.w("FileUtil", "md5OfByteArray: Invalid data", new Object[0]);
            return "";
        }
        byte[] digest = MessageDigest.getInstance("MD5").digest(bArr);
        kotlin.jvm.internal.l.e(digest, "digest");
        return Xe.k.M(digest, "", null, null, a.f26724a, 30);
    }

    public static LinkedHashMap i(String str) {
        List listH0 = Cg.p.h0(str, new String[]{";"}, 0, 6);
        int iH = Xe.F.H(Xe.m.y(listH0, 10));
        if (iH < 16) {
            iH = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iH);
        Iterator it = listH0.iterator();
        while (it.hasNext()) {
            List listH02 = Cg.p.h0((String) it.next(), new String[]{"="}, 2, 2);
            linkedHashMap.put((String) listH02.get(0), (String) listH02.get(1));
        }
        return linkedHashMap;
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    public static byte[] j(Path path) {
        if (!Files.exists(path, new LinkOption[0]) || !Files.isDirectory(path, new LinkOption[0])) {
            Log.d("FileUtil", "ZipDirectoryToBytes: Path must be an existing directory", new Object[0]);
            return new byte[0];
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            ZipOutputStream zipOutputStream = new ZipOutputStream(byteArrayOutputStream);
            try {
                Files.walkFileTree(path, new b(path, zipOutputStream));
                zipOutputStream.finish();
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                kotlin.jvm.internal.l.e(byteArray, "baos.toByteArray()");
                J.b(zipOutputStream, null);
                J.b(byteArrayOutputStream, null);
                return byteArray;
            } finally {
            }
        } finally {
        }
    }
}
