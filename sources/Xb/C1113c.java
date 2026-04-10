package Xb;

import A.N;
import A.N2;
import We.k;
import android.annotation.SuppressLint;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Size;
import com.android.camera.log.Log;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.attribute.FileAttribute;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import java.util.zip.ZipInputStream;

/* JADX INFO: renamed from: Xb.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C1113c {
    public static final void a(Object[] objArr, r rVar) {
        kotlin.jvm.internal.l.f(objArr, "<this>");
        for (Object obj : objArr) {
            if (obj != null) {
                rVar.apply(obj);
            }
        }
    }

    public static final void b(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
                We.s sVar = We.s.f9920a;
            } catch (Throwable th2) {
                We.l.a(th2);
            }
        }
    }

    public static final boolean c(String str, Object[] objArr) {
        int i10;
        if (objArr != null) {
            int length = objArr.length;
            i10 = 0;
            while (i10 < length) {
                if (kotlin.jvm.internal.l.a(objArr[i10], str)) {
                    break;
                }
                i10++;
            }
            i10 = -1;
        } else {
            i10 = -1;
        }
        return i10 != -1;
    }

    public static final boolean d(int[] iArr, int i10) {
        int i11;
        if (iArr != null) {
            int length = iArr.length;
            i11 = 0;
            while (i11 < length) {
                if (iArr[i11] == i10) {
                    break;
                }
                i11++;
            }
            i11 = -1;
        } else {
            i11 = -1;
        }
        return i11 != -1;
    }

    public static final boolean e(Context context, String assetFile, String dstFile) {
        Object objA;
        r rVar = B.f10104a;
        kotlin.jvm.internal.l.f(context, "<this>");
        kotlin.jvm.internal.l.f(assetFile, "assetFile");
        kotlin.jvm.internal.l.f(dstFile, "dstFile");
        try {
            InputStream inputStreamOpen = context.getAssets().open(assetFile);
            kotlin.jvm.internal.l.e(inputStreamOpen, "open(...)");
            File file = new File(dstFile);
            t.k(file);
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            Closeable[] closeableArr = {inputStreamOpen, fileOutputStream};
            try {
                long jG = Ae.b.g(inputStreamOpen, fileOutputStream, 8192);
                a(closeableArr, rVar);
                objA = Long.valueOf(jG);
            } catch (Throwable th2) {
                a(closeableArr, rVar);
                throw th2;
            }
        } catch (Throwable th3) {
            objA = We.l.a(th3);
        }
        Throwable thA = We.k.a(objA);
        if (thA != null) {
            Log.e("ResourceUtils", N2.g("copyAssetFile: ", thA.getMessage()), new Object[0]);
        }
        return !(objA instanceof k.a);
    }

    public static final boolean f(Context context, String assetsFile, String exportedDir) {
        Object objA;
        kotlin.jvm.internal.l.f(context, "<this>");
        kotlin.jvm.internal.l.f(assetsFile, "assetsFile");
        kotlin.jvm.internal.l.f(exportedDir, "exportedDir");
        try {
            String[] list = context.getAssets().list(assetsFile);
            kotlin.jvm.internal.l.c(list);
            boolean zE = true;
            if (!(list.length == 0)) {
                Path path = Paths.get(exportedDir, (String[]) Arrays.copyOf(new String[]{assetsFile}, 1));
                kotlin.jvm.internal.l.e(path, "get(...)");
                kotlin.jvm.internal.l.e(Files.createDirectories(path, (FileAttribute[]) Arrays.copyOf(new FileAttribute[0], 0)), "createDirectories(...)");
                int length = list.length;
                int i10 = 0;
                while (true) {
                    if (i10 >= length) {
                        break;
                    }
                    String str = list[i10];
                    kotlin.jvm.internal.l.c(str);
                    Path path2 = Paths.get(assetsFile, (String[]) Arrays.copyOf(new String[]{str}, 1));
                    kotlin.jvm.internal.l.e(path2, "get(...)");
                    if (!f(context, path2.toString(), exportedDir)) {
                        zE = false;
                        break;
                    }
                    i10++;
                }
            } else {
                Path path3 = Paths.get(exportedDir, (String[]) Arrays.copyOf(new String[]{assetsFile}, 1));
                kotlin.jvm.internal.l.e(path3, "get(...)");
                zE = e(context, assetsFile, path3.toString());
            }
            objA = Boolean.valueOf(zE);
        } catch (Throwable th2) {
            objA = We.l.a(th2);
        }
        Throwable thA = We.k.a(objA);
        if (thA != null) {
            Log.e("ResourceUtils", N2.g("copyAssets: ", thA.getMessage()), new Object[0]);
        }
        Boolean bool = Boolean.FALSE;
        if (objA instanceof k.a) {
            objA = bool;
        }
        return ((Boolean) objA).booleanValue();
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    public static final long g(lf.l lVar) {
        Object objA;
        try {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            try {
                lVar.invoke(mediaMetadataRetriever);
                String strExtractMetadata = mediaMetadataRetriever.extractMetadata(9);
                objA = strExtractMetadata != null ? Long.valueOf(Long.parseLong(strExtractMetadata)) : null;
                Eh.a.b(mediaMetadataRetriever, null);
            } finally {
            }
        } catch (Throwable th2) {
            objA = We.l.a(th2);
        }
        Throwable thA = We.k.a(objA);
        if (thA != null) {
            Log.e("ResourceUtils", N2.g("getMediaDuration: ", thA.getMessage()), new Object[0]);
        }
        Long l8 = (Long) (objA instanceof k.a ? null : objA);
        if (l8 != null) {
            return l8.longValue();
        }
        return 0L;
    }

    public static final Size h(ContentValues contentValues) {
        kotlin.jvm.internal.l.f(contentValues, "contentValues");
        String asString = contentValues.getAsString("resolution");
        if (asString == null) {
            return null;
        }
        if (asString.length() <= 0 || !Cg.p.Q(asString, "x", false)) {
            asString = null;
        }
        if (asString == null) {
            return null;
        }
        List listH0 = Cg.p.h0(asString, new String[]{"x"}, 0, 6);
        ArrayList arrayList = new ArrayList(Xe.m.y(listH0, 10));
        Iterator it = listH0.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(Integer.parseInt((String) it.next())));
        }
        return new Size(((Number) arrayList.get(0)).intValue(), ((Number) arrayList.get(1)).intValue());
    }

    @SuppressLint({"ClassSimpleName"})
    public static final boolean i(ContentResolver contentResolver, Uri uri) throws Exception {
        kotlin.jvm.internal.l.f(contentResolver, "<this>");
        if (uri != null) {
            try {
                ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = contentResolver.openFileDescriptor(uri, "r");
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return true;
                }
                Log.e("ResourceUtils", "isUriValid: fail to open uri=" + uri, new Object[0]);
            } catch (Exception e) {
                if (!(e instanceof IOException) && !(e instanceof IllegalArgumentException) && !(e instanceof IllegalStateException) && !(e instanceof SecurityException)) {
                    throw e;
                }
                Log.e("ResourceUtils", N.g("isUriValid: ", e.getClass().getSimpleName(), " - ", e.getMessage()), new Object[0]);
            }
        }
        return false;
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    public static final byte[] j(Context context, String fileName) {
        Object objA;
        kotlin.jvm.internal.l.f(context, "<this>");
        kotlin.jvm.internal.l.f(fileName, "fileName");
        try {
            InputStream inputStreamOpen = context.getAssets().open(fileName);
            try {
                kotlin.jvm.internal.l.c(inputStreamOpen);
                objA = Ae.b.r(inputStreamOpen);
                Eg.J.b(inputStreamOpen, null);
            } finally {
            }
        } catch (Throwable th2) {
            objA = We.l.a(th2);
        }
        Throwable thA = We.k.a(objA);
        if (thA != null) {
            Log.w("ResourceUtils", thA.getMessage(), new Object[0]);
        }
        return (byte[]) (objA instanceof k.a ? null : objA);
    }

    public static final String k(Context context, String fileName) {
        kotlin.jvm.internal.l.f(context, "<this>");
        kotlin.jvm.internal.l.f(fileName, "fileName");
        byte[] bArrJ = j(context, fileName);
        if (bArrJ == null) {
            return null;
        }
        String str = new String(bArrJ, Cg.a.b);
        Pattern patternCompile = Pattern.compile("\\r\\n");
        kotlin.jvm.internal.l.e(patternCompile, "compile(...)");
        String strReplaceAll = patternCompile.matcher(str).replaceAll("\n");
        kotlin.jvm.internal.l.e(strReplaceAll, "replaceAll(...)");
        return strReplaceAll;
    }

    public static final float[] l(float[] fArr, lf.l lVar) {
        kotlin.jvm.internal.l.f(fArr, "<this>");
        return Xe.u.q0(Bg.w.K(Bg.w.I(fArr.length == 0 ? Bg.d.f1249a : new Bg.k(fArr), lVar)));
    }

    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    public static final void m(Context context, String assetFile, String outputDir) throws IOException {
        kotlin.jvm.internal.l.f(context, "<this>");
        kotlin.jvm.internal.l.f(assetFile, "assetFile");
        kotlin.jvm.internal.l.f(outputDir, "outputDir");
        ZipInputStream zipInputStream = new ZipInputStream(context.getAssets().open(assetFile));
        try {
            J.b(zipInputStream, new File(outputDir));
            We.s sVar = We.s.f9920a;
            Eg.J.b(zipInputStream, null);
        } finally {
        }
    }

    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    public static final void n(Context context, Uri uri, String outputDir) throws IOException {
        kotlin.jvm.internal.l.f(context, "<this>");
        kotlin.jvm.internal.l.f(uri, "uri");
        kotlin.jvm.internal.l.f(outputDir, "outputDir");
        ZipInputStream zipInputStream = new ZipInputStream(context.getContentResolver().openInputStream(uri));
        try {
            J.b(zipInputStream, new File(outputDir));
            We.s sVar = We.s.f9920a;
            Eg.J.b(zipInputStream, null);
        } finally {
        }
    }

    public static final boolean o(Context context, String assetsFile, String str) {
        r rVar = B.f10104a;
        kotlin.jvm.internal.l.f(assetsFile, "assetsFile");
        try {
            String[] list = context.getAssets().list(assetsFile);
            kotlin.jvm.internal.l.c(list);
            if (!(list.length == 0)) {
                Path path = Paths.get(str, (String[]) Arrays.copyOf(new String[]{assetsFile}, 1));
                kotlin.jvm.internal.l.e(path, "get(...)");
                if (!Files.exists(path, (LinkOption[]) Arrays.copyOf(new LinkOption[0], 0))) {
                    return false;
                }
                for (String str2 : list) {
                    kotlin.jvm.internal.l.c(str2);
                    Path path2 = Paths.get(assetsFile, (String[]) Arrays.copyOf(new String[]{str2}, 1));
                    kotlin.jvm.internal.l.e(path2, "get(...)");
                    if (!o(context, path2.toString(), str)) {
                        return false;
                    }
                }
                return true;
            }
            Path path3 = Paths.get(str, (String[]) Arrays.copyOf(new String[]{assetsFile}, 1));
            kotlin.jvm.internal.l.e(path3, "get(...)");
            if (!Files.exists(path3, (LinkOption[]) Arrays.copyOf(new LinkOption[0], 0))) {
                path3 = null;
            }
            if (path3 == null) {
                return false;
            }
            InputStream inputStreamOpen = context.getAssets().open(assetsFile);
            kotlin.jvm.internal.l.e(inputStreamOpen, "open(...)");
            InputStream inputStreamNewInputStream = Files.newInputStream(path3, (OpenOption[]) Arrays.copyOf(new OpenOption[0], 0));
            kotlin.jvm.internal.l.e(inputStreamNewInputStream, "newInputStream(...)");
            InputStream[] inputStreamArr = {inputStreamOpen, inputStreamNewInputStream};
            try {
                boolean zA = kotlin.jvm.internal.l.a(t.e(Ae.b.r(inputStreamOpen)), t.e(Ae.b.r(inputStreamNewInputStream)));
                a(inputStreamArr, rVar);
                return zA;
            } catch (Throwable th2) {
                a(inputStreamArr, rVar);
                throw th2;
            }
        } catch (Exception e) {
            Log.e("ResourceUtils", N2.g("copyAssets: ", e.getMessage()), new Object[0]);
            return false;
        }
    }
}
