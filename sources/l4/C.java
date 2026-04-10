package l4;

import A.C0589l2;
import A.C0594m2;
import A.C0644w3;
import A.M;
import A.N;
import A.N2;
import A.O;
import A.Q;
import A.S;
import A.W;
import A.X;
import A3.H2;
import Xb.G;
import Xb.H;
import android.app.Application;
import android.content.ComponentName;
import android.content.ContentProviderClient;
import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.database.Cursor;
import android.location.Location;
import android.net.Uri;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Environment;
import android.os.Process;
import android.os.StatFs;
import android.provider.MediaStore;
import android.text.TextUtils;
import androidx.annotation.WorkerThread;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogC;
import com.android.camera.log.LogK;
import com.faceunity.toolbox.media.FUMediaConstants;
import com.xiaomi.camera.utils.lifecycle.FreshLiveData;
import com.xiaomi.onetrack.util.ab;
import f8.C2346a;
import f8.C2347b;
import h8.InterfaceC2691b;
import i8.C2762a;
import io.reactivex.Completable;
import io.reactivex.functions.Action;
import io.reactivex.schedulers.Schedulers;
import j6.C2797b;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicLong;
import lf.InterfaceC2906a;
import m6.C2960b;
import org.apache.poi.hpsf.Constants;
import q4.C3178b;

/* JADX INFO: loaded from: classes2.dex */
public final class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f23450a;
    public static String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f23451c;
    public static String d;
    public static String e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static String f23452f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static String f23453g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static String f23454h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f23455i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f23456j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static int f23457k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f23458l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static int f23459m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final boolean f23460n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final AtomicLong f23461o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final String[] f23462p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final boolean f23463q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final FreshLiveData<Boolean> f23464r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final FreshLiveData f23465s;

    static {
        String string = Environment.getExternalStorageDirectory().toString();
        f23450a = string;
        b = System.getenv("SECONDARY_STORAGE");
        f23451c = W.h(new StringBuilder(), Environment.DIRECTORY_DCIM, "/Camera/");
        d = string;
        e = string;
        f23452f = W.h(new StringBuilder(), d, "/DCIM/Camera");
        f23453g = W.h(new StringBuilder(), f23452f, "/Raw");
        f23454h = W.h(new StringBuilder(), f23452f, "/.cinematicRecord");
        f23455i = W.h(new StringBuilder(), d, "/DCIM/Camera/.temp");
        String str = f23452f;
        Locale locale = Locale.ENGLISH;
        str.toLowerCase(locale).getClass();
        f23456j = (string + "/DCIM/Camera").toLowerCase(locale).hashCode();
        f23457k = (b + "/DCIM/Camera").toLowerCase(locale).hashCode();
        f23458l = (string + "/DCIM/Camera/Raw").toLowerCase(locale).hashCode();
        f23459m = (b + "/DCIM/Camera/Raw").toLowerCase(locale).hashCode();
        f23460n = Wb.f.c("camera.debug.lowStorage", false);
        f23461o = new AtomicLong(0L);
        f23462p = new String[]{"com.android.fileexplorer"};
        f23463q = Wb.f.c("camera.ppp.dump", false);
        FreshLiveData<Boolean> freshLiveData = new FreshLiveData<>();
        f23464r = freshLiveData;
        f23465s = freshLiveData;
        Completable.fromAction(new y()).subscribeOn(Schedulers.io()).subscribe();
    }

    @JacocoForceIgnore
    public C() {
    }

    public static void A() {
        f23452f = W.h(new StringBuilder(), e, "/DCIM/Camera");
        f23453g = W.h(new StringBuilder(), f23452f, "/Raw");
        f23454h = W.h(new StringBuilder(), f23452f, "/.cinematicRecord");
        f23452f.toLowerCase(Locale.ENGLISH).getClass();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean B(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (str != null) {
            String str2 = f23450a;
            if (TextUtils.isEmpty(str2) || !str.startsWith(str2)) {
                if (!u(str)) {
                    return false;
                }
            }
        }
        return true;
    }

    public static void C(File file, String str) {
        C2347b c2347b;
        C2960b c2960bD;
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Charset charset = C2346a.f22044a;
            try {
                c2347b = new C2347b(file);
                String absolutePath = file.getAbsolutePath();
                InterfaceC2691b interfaceC2691b = C2346a.e;
                if (interfaceC2691b != null && (c2960bD = interfaceC2691b.d(c2347b.d)) != null) {
                    c2347b.f22097i = c2960bD;
                    c2960bD.e(absolutePath);
                }
            } catch (IOException e2) {
                e2.printStackTrace();
                c2347b = null;
            }
            if (str != null && str.length() > 65000) {
                LogK.w("Storage", "SmallPicture: The length of reason is larger than 64KB");
                str = str.substring(0, Constants.CP_US_ASCII2);
            }
            c2347b.f22096h.a(C2762a.class, H.a(str.getBytes(StandardCharsets.UTF_16LE)));
            c2347b.N();
            Log.d("Storage", "writeReasonToExif cost " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms", new Object[0]);
            L3.l.g().a(L3.a.f4654K0, 2000L, new String[0]);
        } catch (Exception e4) {
            Log.w("Storage", e4.getMessage(), new Object[0]);
        }
    }

    @WorkerThread
    public static Uri a(final Application application, final String str, final long j10, final Location location, final int i10, final byte[] bArr, final boolean z4, final int i11, final int i12, final boolean z7, final boolean z10, final long j11, final int i13, final boolean z11) {
        return (Uri) H.f("Storage.addImage", new InterfaceC2906a() { // from class: l4.A
            /* JADX DEBUG: Failed to insert an additional move for type inference into block B:117:? */
            /* JADX DEBUG: Failed to insert an additional move for type inference into block B:124:0x0097 */
            /* JADX DEBUG: Failed to insert an additional move for type inference into block B:26:0x00b0 */
            /* JADX DEBUG: Failed to insert an additional move for type inference into block B:34:0x00cb */
            /* JADX DEBUG: Failed to insert an additional move for type inference into block B:47:0x00e0 */
            /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:105:0x0247  */
            /* JADX WARN: Removed duplicated region for block: B:113:0x02a9  */
            /* JADX WARN: Removed duplicated region for block: B:114:0x02b9  */
            /* JADX WARN: Removed duplicated region for block: B:120:0x00cf A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:134:? A[Catch: Exception -> 0x00cb, SYNTHETIC, TRY_LEAVE, TryCatch #4 {Exception -> 0x00cb, blocks: (B:42:0x00d8, B:41:0x00d5, B:32:0x00c7, B:37:0x00cf), top: B:124:0x0097, inners: #2 }] */
            /* JADX WARN: Removed duplicated region for block: B:48:0x00e2  */
            /* JADX WARN: Removed duplicated region for block: B:52:0x0100  */
            /* JADX WARN: Removed duplicated region for block: B:79:0x0196  */
            /* JADX WARN: Removed duplicated region for block: B:81:0x019b  */
            /* JADX WARN: Removed duplicated region for block: B:84:0x01d1 A[ADDED_TO_REGION] */
            /* JADX WARN: Removed duplicated region for block: B:86:0x01d5  */
            /* JADX WARN: Removed duplicated region for block: B:90:0x01e5 A[ORIG_RETURN, RETURN] */
            /* JADX WARN: Removed duplicated region for block: B:93:0x01fe  */
            /* JADX WARN: Type inference failed for: r13v12 */
            /* JADX WARN: Type inference failed for: r13v6 */
            /* JADX WARN: Type inference failed for: r13v7, types: [java.lang.String] */
            /* JADX WARN: Type inference failed for: r41v0 */
            /* JADX WARN: Type inference failed for: r41v1 */
            /* JADX WARN: Type inference failed for: r41v2 */
            /* JADX WARN: Type inference failed for: r5v7, types: [java.lang.String] */
            @Override // lf.InterfaceC2906a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invoke() throws Exception {
                Object obj;
                int i14;
                byte[] bArr2;
                Location location2;
                int i15;
                Application application2;
                long j12;
                String str2;
                String str3;
                int i16;
                String str4;
                int i17;
                ?? r41;
                Uri uriM;
                int i18;
                byte[] bArr3;
                String str5;
                long j13;
                byte[] bArr4;
                Object obj2;
                String str6;
                int i19;
                String str7;
                Object obj3;
                byte[] bArr5;
                Location location3;
                ?? r13;
                long length;
                FileOutputStream fileOutputStream;
                Object obj4;
                Uri[] uriArr;
                Object obj5;
                Throwable th2;
                G.b();
                long jCurrentTimeMillis = System.currentTimeMillis();
                StringBuilder sb2 = new StringBuilder("addImage: parallel=");
                boolean z12 = z7;
                sb2.append(z12);
                sb2.append(" | orientation > ");
                int i20 = i10;
                sb2.append(i20);
                Log.i("Storage", sb2.toString(), new Object[0]);
                String str8 = str;
                boolean z13 = z4;
                String strE = C.e(str8, z13);
                String str9 = z13 ? ".HEIC" : FUMediaConstants.IMAGE_FORMAT_JPG;
                String str10 = z13 ? "image/heic" : "image/jpeg";
                boolean zB = C.B(strE);
                boolean zT = C.t(str8);
                Application application3 = application;
                if (zT) {
                    G.b();
                    if (TextUtils.isEmpty(strE) || TextUtils.isEmpty(str8)) {
                        obj4 = str9;
                    } else {
                        Uri uriI = C.i(application3, strE, false);
                        ArrayList arrayList = new ArrayList();
                        try {
                            ContentResolver contentResolver = application3.getContentResolver();
                            Cursor cursorQuery = contentResolver.query(uriI, new String[]{"_id"}, "title LIKE ?", new String[]{"%" + str8 + "%"}, null);
                            Object obj6 = str9;
                            obj5 = contentResolver;
                            while (cursorQuery != null) {
                                try {
                                    try {
                                        if (!cursorQuery.moveToNext()) {
                                            break;
                                        }
                                        obj5 = obj6;
                                        try {
                                            arrayList.add(ContentUris.withAppendedId(uriI, cursorQuery.getInt(0)));
                                            obj6 = obj5;
                                            obj5 = obj5;
                                        } catch (Throwable th3) {
                                            th2 = th3;
                                            Throwable th4 = th2;
                                            if (cursorQuery != null) {
                                                throw th4;
                                            }
                                            try {
                                                cursorQuery.close();
                                                throw th4;
                                            } catch (Throwable th5) {
                                                th4.addSuppressed(th5);
                                                throw th4;
                                            }
                                        }
                                    } catch (Throwable th6) {
                                        th2 = th6;
                                        obj5 = obj6;
                                        Throwable th42 = th2;
                                        if (cursorQuery != null) {
                                        }
                                    }
                                } catch (Exception e2) {
                                    e = e2;
                                    Log.w("Storage", e);
                                    obj4 = obj5;
                                    uriArr = null;
                                    obj = obj4;
                                    if (uriArr != null) {
                                    }
                                    boolean z14 = C.f23463q;
                                    long j14 = j10;
                                    Location location4 = location;
                                    byte[] bArr6 = bArr;
                                    int i21 = i11;
                                    int i22 = i12;
                                    long j15 = j11;
                                    int i23 = i13;
                                    if (zB) {
                                    }
                                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                                    String str11 = str4;
                                    Log.i(str11, Q.d(jCurrentTimeMillis2, jCurrentTimeMillis, new StringBuilder("addImage: insert_first cost_ms | ")), new Object[i16]);
                                    boolean z15 = z11;
                                    i18 = i14;
                                    if (i18 < 3) {
                                        bArr3 = bArr2;
                                        str5 = str2;
                                        if (!C.x(application2, bArr3, str5, uriM)) {
                                        }
                                    }
                                    long jCurrentTimeMillis3 = System.currentTimeMillis();
                                    Log.i(str11, Q.d(jCurrentTimeMillis3, jCurrentTimeMillis2, new StringBuilder("addImage: writeFile cost_ms |")), new Object[i16]);
                                    if (zB) {
                                    }
                                    String str12 = str7;
                                    Log.i(str12, Q.d(System.currentTimeMillis(), j13, new StringBuilder("addImage: updateFirst cost_ms |")), new Object[i16]);
                                    if (uriM == null) {
                                    }
                                }
                            }
                            obj5 = obj6;
                            uriArr = (Uri[]) arrayList.toArray(new Uri[arrayList.size()]);
                            obj = obj5;
                            if (cursorQuery != null) {
                                cursorQuery.close();
                                obj = obj5;
                            }
                        } catch (Exception e4) {
                            e = e4;
                            obj5 = str9;
                        }
                        if (uriArr != null) {
                            q4.d.b(uriArr);
                        }
                    }
                    uriArr = null;
                    obj = obj4;
                    if (uriArr != null) {
                    }
                } else {
                    obj = str9;
                }
                boolean z142 = C.f23463q;
                long j142 = j10;
                Location location42 = location;
                byte[] bArr62 = bArr;
                int i212 = i11;
                int i222 = i12;
                long j152 = j11;
                int i232 = i13;
                if (zB) {
                    i14 = i232;
                    bArr2 = bArr62;
                    location2 = location42;
                    i15 = i212;
                    application2 = application3;
                    j12 = j142;
                    str2 = strE;
                    str3 = str8;
                    i16 = 0;
                    str4 = "Storage";
                    i17 = i20;
                    r41 = obj;
                    uriM = null;
                } else {
                    long length2 = new File(strE).length();
                    if ((!z12 || i232 >= 8) && i232 < 8) {
                        bArr5 = bArr62;
                        location3 = location42;
                        r13 = obj;
                        length = length2;
                    } else {
                        String strC = q4.d.c(application3, strE);
                        if (TextUtils.isEmpty(strC)) {
                            location3 = location42;
                            bArr5 = bArr62;
                            length = bArr62.length;
                            r13 = obj;
                        } else {
                            try {
                                fileOutputStream = new FileOutputStream(strC);
                            } catch (Exception e7) {
                                e = e7;
                                location3 = location42;
                            }
                            try {
                                fileOutputStream.write(bArr62);
                                fileOutputStream.close();
                                location3 = location42;
                                bArr5 = bArr62;
                                length = bArr62.length;
                                r13 = obj;
                            } catch (Throwable th7) {
                                location3 = location42;
                                try {
                                    try {
                                        fileOutputStream.close();
                                        throw th7;
                                    } catch (Throwable th8) {
                                        th7.addSuppressed(th8);
                                        throw th7;
                                    }
                                } catch (Exception e10) {
                                    e = e10;
                                    Log.e("Storage", "Failed to write thumbnail: " + strC, e);
                                    bArr5 = bArr62;
                                    length = bArr62.length;
                                    r13 = obj;
                                    String strG = androidx.concurrent.futures.a.g(str8, r13);
                                    i15 = i212;
                                    location2 = location3;
                                    bArr2 = bArr5;
                                    application2 = application3;
                                    j12 = j142;
                                    str2 = strE;
                                    str3 = str8;
                                    i14 = i232;
                                    r41 = r13;
                                    str4 = "Storage";
                                    i16 = 0;
                                    long j16 = length;
                                    i17 = i20;
                                    Uri uriM2 = C.m(application3, str8, strG, j12, str10, i20, str2, j16, i15, i222, location2, z12, true, j152);
                                    if (z142) {
                                    }
                                    uriM = uriM2;
                                    long jCurrentTimeMillis22 = System.currentTimeMillis();
                                    String str112 = str4;
                                    Log.i(str112, Q.d(jCurrentTimeMillis22, jCurrentTimeMillis, new StringBuilder("addImage: insert_first cost_ms | ")), new Object[i16]);
                                    boolean z152 = z11;
                                    i18 = i14;
                                    if (i18 < 3) {
                                    }
                                    long jCurrentTimeMillis32 = System.currentTimeMillis();
                                    Log.i(str112, Q.d(jCurrentTimeMillis32, jCurrentTimeMillis22, new StringBuilder("addImage: writeFile cost_ms |")), new Object[i16]);
                                    if (zB) {
                                    }
                                    String str122 = str7;
                                    Log.i(str122, Q.d(System.currentTimeMillis(), j13, new StringBuilder("addImage: updateFirst cost_ms |")), new Object[i16]);
                                    if (uriM == null) {
                                    }
                                }
                            }
                        }
                    }
                    String strG2 = androidx.concurrent.futures.a.g(str8, r13);
                    i15 = i212;
                    location2 = location3;
                    bArr2 = bArr5;
                    application2 = application3;
                    j12 = j142;
                    str2 = strE;
                    str3 = str8;
                    i14 = i232;
                    r41 = r13;
                    str4 = "Storage";
                    i16 = 0;
                    long j162 = length;
                    i17 = i20;
                    Uri uriM22 = C.m(application3, str8, strG2, j12, str10, i20, str2, j162, i15, i222, location2, z12, true, j152);
                    if (z142) {
                        C.w(application2, uriM22);
                    }
                    uriM = uriM22;
                }
                long jCurrentTimeMillis222 = System.currentTimeMillis();
                String str1122 = str4;
                Log.i(str1122, Q.d(jCurrentTimeMillis222, jCurrentTimeMillis, new StringBuilder("addImage: insert_first cost_ms | ")), new Object[i16]);
                boolean z1522 = z11;
                i18 = i14;
                if (i18 < 3 || !z12 || z1522) {
                    bArr3 = bArr2;
                    str5 = str2;
                    if (!C.x(application2, bArr3, str5, uriM)) {
                        return null;
                    }
                } else {
                    bArr3 = bArr2;
                    str5 = str2;
                }
                long jCurrentTimeMillis322 = System.currentTimeMillis();
                Log.i(str1122, Q.d(jCurrentTimeMillis322, jCurrentTimeMillis222, new StringBuilder("addImage: writeFile cost_ms |")), new Object[i16]);
                if (zB) {
                    if (uriM == null || (i18 >= 3 && z12 && !z1522)) {
                        j13 = jCurrentTimeMillis322;
                        obj3 = null;
                    } else {
                        ContentValues contentValues = new ContentValues();
                        Log.d(str1122, "addImage: set is_pending = 0", new Object[i16]);
                        contentValues.put("is_pending", Integer.valueOf(i16));
                        j13 = jCurrentTimeMillis322;
                        C.z(application2, uriM, contentValues, str5, bArr3, i18);
                        obj3 = null;
                        application2.getContentResolver().notifyChange(uriM, null);
                    }
                    if (!C.t(str3)) {
                        obj2 = obj3;
                        str6 = str5;
                        i19 = i18;
                        bArr4 = bArr3;
                        str7 = str1122;
                    }
                    return uriM;
                }
                j13 = jCurrentTimeMillis322;
                if (C.t(str3)) {
                    return null;
                }
                String str13 = str3;
                bArr4 = bArr3;
                obj2 = null;
                str6 = str5;
                i19 = i18;
                str7 = str1122;
                uriM = C.m(application2, str13, androidx.concurrent.futures.a.g(str13, r41), j12, str10, i17, str6, new File(str5).length(), i15, i222, location2, z12, false, j152);
                if (z142) {
                    C.w(application2, uriM);
                }
                String str1222 = str7;
                Log.i(str1222, Q.d(System.currentTimeMillis(), j13, new StringBuilder("addImage: updateFirst cost_ms |")), new Object[i16]);
                if (uriM == null) {
                    Log.e(str1222, N2.g("addImage: failed to insert to mediastore: ", str6), new Object[i16]);
                    return obj2;
                }
                C.y(i19, bArr4.length, ContentUris.parseId(uriM), j152, application2, location2, str6, z12, z10);
                return uriM;
            }
        });
    }

    @JacocoForceIgnore
    public static void b(Exception exc, String str) {
        boolean zCreateNewFile;
        if (exc instanceof FileNotFoundException) {
            long jMaxMemory = Runtime.getRuntime().maxMemory();
            long j10 = Runtime.getRuntime().totalMemory();
            long jFreeMemory = Runtime.getRuntime().freeMemory();
            File file = new File(str);
            String strA = C3178b.a(str);
            try {
                File file2 = new File(str + ".ex");
                zCreateNewFile = file2.createNewFile();
                file2.delete();
            } catch (IOException unused) {
                zCreateNewFile = false;
            }
            Locale locale = Locale.ENGLISH;
            String str2 = file.exists() ? "exists" : "not exists";
            String str3 = file.isDirectory() ? "isDirectory" : "isNotDirectory";
            String str4 = file.canWrite() ? "canWrite" : "canNotWrite";
            String str5 = zCreateNewFile ? "testFileCanWrite" : "testFileCannotWrite";
            StringBuilder sbC = C0589l2.c(jMaxMemory, "Failed to write image, memory state(max:", ", total:");
            sbC.append(j10);
            sbC.append(", free:");
            sbC.append(jFreeMemory);
            sbC.append("), file state(");
            X.o(sbC, str2, ";", str3, ";");
            X.o(sbC, str4, ";", str5, ab.b);
            sbC.append(strA);
            sbC.append(")");
            Log.e("Storage", sbC.toString(), exc);
        }
    }

    public static String c(String str) {
        return f23452f + '/' + str;
    }

    public static String d(String str, String str2) {
        return f23452f + '/' + str + str2;
    }

    public static String e(String str, boolean z4) {
        return d(str, z4 ? ".HEIC" : FUMediaConstants.IMAGE_FORMAT_JPG);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c6  */
    @JacocoForceIgnore
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static long f(Context context, String str) {
        long j10;
        Uri uriE;
        Cursor cursorQuery;
        if (f23460n) {
            Log.w("Storage", "getAvailableSpace DEBUG_LOW_STORAGE, return 0", new Object[0]);
            return 0L;
        }
        if (TextUtils.isEmpty(str)) {
            Log.w("Storage", "getAvailableSpace path is empty", new Object[0]);
            return -1L;
        }
        File file = new File(str);
        boolean zMkdirs = file.mkdirs();
        if (!file.exists() || !file.isDirectory()) {
            StringBuilder sbI = N.i("getAvailableSpace path = ", str, ", exists = ");
            sbI.append(file.exists());
            sbI.append(", isDirectory = ");
            sbI.append(file.isDirectory());
            sbI.append(", canWrite = ");
            sbI.append(file.canWrite());
            Log.w("Storage", sbI.toString(), new Object[0]);
            return -1L;
        }
        Log.d("Storage", N2.g("getAvailableSpace ", str), new Object[0]);
        if (zMkdirs && str.endsWith("/DCIM/Camera")) {
            Context applicationContext = context.getApplicationContext();
            try {
                cursorQuery = applicationContext.getContentResolver().query(MediaStore.Files.getContentUri("external"), new String[]{"_id"}, "_data = ?", new String[]{new File(str).getParent()}, "");
                try {
                } finally {
                }
            } catch (Exception unused) {
            }
            if (cursorQuery.moveToNext()) {
                j10 = cursorQuery.getLong(0);
                cursorQuery.close();
                if (j10 > 0) {
                    uriE = q4.d.e(applicationContext, str, j10);
                } else {
                    Uri uriE2 = q4.d.e(applicationContext, new File(str).getParent(), 0L);
                    uriE = uriE2 == null ? null : q4.d.e(applicationContext, str, ContentUris.parseId(uriE2));
                }
                if (uriE != null) {
                    Log.d("Storage", "insertDirectory success, path ".concat(str), new Object[0]);
                } else {
                    Log.w("Storage", "insertDirectory fail, path ".concat(str), new Object[0]);
                }
            } else {
                cursorQuery.close();
                j10 = 0;
                if (j10 > 0) {
                }
                if (uriE != null) {
                }
            }
            j10 = 0;
            if (j10 > 0) {
            }
            if (uriE != null) {
            }
        }
        File file2 = new File(q4.d.d(context.getApplicationContext()));
        if (!file2.exists()) {
            file2.mkdirs();
        } else if (file2.isFile()) {
            Log.e("ScopedStorageUtil", "`thumbnails` must be a directory: " + file2, new Object[0]);
        }
        try {
            return j(str);
        } catch (Exception e2) {
            Log.i("Storage", "Fail to access external storage", e2);
            return -3L;
        }
    }

    public static void g(Application application) {
        f(application, f23452f);
    }

    public static long h() {
        if (f23460n) {
            Log.w("Storage", "getLeftSpace() DEBUG_LOW_STORAGE, return 0", new Object[0]);
            return 0L;
        }
        long j10 = f23461o.get();
        Log.i("Storage", V1.A.c(j10, "getLeftSpace() return "), new Object[0]);
        return j10;
    }

    public static Uri i(Context context, String str, boolean z4) {
        boolean z7;
        if (l()) {
            if (str == null || !str.startsWith(b)) {
                if (!r(context, b + "/DCIM/Camera")) {
                    if (!((Boolean) Y9.d.b().a(Boolean.FALSE, "pref_priority_storage")).booleanValue()) {
                        if (r(context, f23450a + "/DCIM/Camera")) {
                        }
                    }
                }
                z7 = false;
            }
            z7 = true;
        } else {
            z7 = false;
        }
        Uri contentUri = z4 ? MediaStore.Video.Media.getContentUri("external_primary") : MediaStore.Images.Media.getContentUri("external_primary");
        if (z7) {
            ArrayList arrayList = new ArrayList(MediaStore.getExternalVolumeNames(context));
            String strC = C3178b.c(context.getApplicationContext());
            if (!arrayList.isEmpty() && arrayList.size() > 1) {
                Iterator it = arrayList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    String str2 = (String) it.next();
                    if (!"external_primary".equals(str2) && strC.toLowerCase(Locale.ENGLISH).contains(str2)) {
                        contentUri = z4 ? MediaStore.Video.Media.getContentUri(str2) : MediaStore.Images.Media.getContentUri(str2);
                    }
                }
            }
        }
        LogC.v("Storage", "getMediaUri isSecondaryStorage=" + z7 + ", uri=" + contentUri, new Object[0]);
        return contentUri;
    }

    public static long j(String str) {
        StatFs statFs = new StatFs(str);
        Log.v("Storage", "getQuotaInfo");
        long availableBytes = statFs.getAvailableBytes();
        if (f23452f.equals(str)) {
            f23461o.set(availableBytes);
            Log.i("Storage", M.e(availableBytes, ")", new StringBuilder("setLeftSpace(")), new Object[0]);
            if (availableBytes < 209715200) {
                Log.w("Storage", "low storage", new Object[0]);
            } else {
                Boolean bool = Boolean.FALSE;
                FreshLiveData<Boolean> freshLiveData = f23464r;
                if (bool.equals(freshLiveData.getValue())) {
                    freshLiveData.postValue(Boolean.TRUE);
                }
            }
        }
        return availableBytes;
    }

    public static Intent k(Context context, String str, long j10, boolean z4, long j11, Location location, boolean z7) {
        Intent intent = new Intent("com.miui.gallery.SAVE_TO_CLOUD");
        intent.setPackage("com.miui.gallery");
        List<ResolveInfo> listQueryBroadcastReceivers = context.getPackageManager().queryBroadcastReceivers(intent, 0);
        if (listQueryBroadcastReceivers != null && !listQueryBroadcastReceivers.isEmpty()) {
            intent.setComponent(new ComponentName("com.miui.gallery", listQueryBroadcastReceivers.get(0).activityInfo.name));
        }
        intent.putExtra("extra_need_trigger_scan", false);
        intent.putExtra("extra_file_path", str);
        intent.putExtra("extra_file_length", j10);
        intent.putExtra("extra_no_gaussian", z7);
        intent.putExtra("extra_media_store_id", j11);
        intent.putExtra("extra_is_temp_file", z4);
        if (location != null) {
            intent.putExtra("extra_cache_location_elapsedrealtimenanos", location.getElapsedRealtimeNanos());
            intent.putExtra("extra_cache_location_latitude", location.getLatitude());
            intent.putExtra("extra_cache_location_longitude", location.getLongitude());
            Log.d("Storage", "broadcast last location to gallery", new Object[0]);
        }
        return intent;
    }

    @JacocoIgnore(ignore = false, key = "isSupportSdcard", type = 0)
    public static boolean l() {
        boolean z4 = b != null;
        LogC.v("Storage", O.b("hasSecondaryStorage=", z4), new Object[0]);
        return z4;
    }

    public static Uri m(Application application, String str, String str2, long j10, String str3, int i10, String str4, long j11, int i11, int i12, Location location, boolean z4, boolean z7, long j12) {
        int i13;
        String str5;
        Uri uri;
        Uri uri2;
        Uri uri3;
        String strValueOf;
        Log.i("Storage", "insertToMediaStore: title = %s, displayName = %s, size = %d, filePath = %s, timestamp = %d", str, str2, Long.valueOf(j11), str4, Long.valueOf(j12));
        ContentValues contentValues = new ContentValues(11);
        contentValues.put("title", str);
        contentValues.put("_display_name", str2);
        contentValues.put("mime_type", str3);
        contentValues.put("orientation", Integer.valueOf(i10));
        contentValues.put("_size", Long.valueOf(j11));
        contentValues.put("width", Integer.valueOf(i11));
        contentValues.put("height", Integer.valueOf(i12));
        if (TextUtils.isEmpty(str4) || !str4.endsWith(".dng")) {
            contentValues.put("relative_path", f23451c);
        } else {
            contentValues.put("relative_path", "DCIM/Camera/RAW/");
        }
        boolean z10 = true;
        if (z7) {
            contentValues.put("is_pending", (Integer) 1);
        }
        if (location != null) {
            contentValues.put("latitude", Double.valueOf(location.getLatitude()));
            contentValues.put("longitude", Double.valueOf(location.getLongitude()));
        }
        if (!B(str4)) {
            contentValues.put("_data", str4);
        }
        if (C2797b.f22994j) {
            contentValues.put("date_modified", Long.valueOf(System.currentTimeMillis() / 1000));
        }
        Uri uri4 = null;
        try {
            Uri uriInsert = application.getContentResolver().insert(i(application, str4, false), contentValues);
            try {
                Log.i("Storage", "insert to media store: title %s, orientation = %s, uri = %s", str, Integer.valueOf(i10), uriInsert);
                if (z4) {
                    try {
                        String strC = q4.d.c(application, str4);
                        try {
                            if (TextUtils.isEmpty(str4)) {
                                strValueOf = null;
                            } else {
                                boolean zEndsWith = str4.endsWith(".dng");
                                String str6 = f23450a;
                                if (TextUtils.isEmpty(str6) || !str4.startsWith(str6)) {
                                    z10 = false;
                                }
                                strValueOf = String.valueOf(zEndsWith ? z10 ? f23458l : f23459m : z10 ? f23456j : f23457k);
                            }
                            String str7 = strValueOf;
                            uri3 = uriInsert;
                            try {
                                q4.d.f(application, ContentUris.parseId(uriInsert), str4, strC, j11, str3, j10, i11, i12, i10, str7, j12);
                                i13 = 0;
                                try {
                                    str5 = "Storage";
                                } catch (Exception e2) {
                                    e = e2;
                                    str5 = "Storage";
                                }
                                try {
                                    Log.d(str5, "insert to parallel store: filePath " + str4 + ", thumbnail = " + strC + ", bucketId = " + str7 + ", timestamp = " + j12, new Object[0]);
                                } catch (Exception e4) {
                                    e = e4;
                                    uri4 = uri3;
                                    Log.e(str5, S.h(e, new StringBuilder("Failed to write MediaStore: ")), new Object[i13]);
                                    uri = uri4;
                                }
                            } catch (Exception e7) {
                                e = e7;
                                str5 = "Storage";
                                i13 = 0;
                            }
                        } catch (Exception e10) {
                            e = e10;
                            uri3 = uriInsert;
                            i13 = 0;
                            str5 = "Storage";
                            uri4 = uri3;
                            Log.e(str5, S.h(e, new StringBuilder("Failed to write MediaStore: ")), new Object[i13]);
                            uri = uri4;
                            Log.d(str5, N2.d(uri, "insertMediaStore OK uri = "), new Object[i13]);
                            return uri;
                        }
                    } catch (Exception e11) {
                        e = e11;
                    }
                } else {
                    uri3 = uriInsert;
                    i13 = 0;
                    str5 = "Storage";
                }
                try {
                    uri2 = uri3;
                    try {
                        application.getContentResolver().notifyChange(uri2, null);
                        uri = uri2;
                    } catch (Exception e12) {
                        e = e12;
                        uri4 = uri2;
                        Log.e(str5, S.h(e, new StringBuilder("Failed to write MediaStore: ")), new Object[i13]);
                        uri = uri4;
                    }
                } catch (Exception e13) {
                    e = e13;
                    uri2 = uri3;
                }
            } catch (Exception e14) {
                e = e14;
                uri2 = uriInsert;
                i13 = 0;
                str5 = "Storage";
            }
        } catch (Exception e15) {
            e = e15;
            i13 = 0;
            str5 = "Storage";
        }
        Log.d(str5, N2.d(uri, "insertMediaStore OK uri = "), new Object[i13]);
        return uri;
    }

    public static boolean n(String str) {
        return !TextUtils.isEmpty(str) && str.startsWith("DOCUMENT_PICTURE");
    }

    public static boolean o(String str) {
        return p(str) || (!TextUtils.isEmpty(str) && str.startsWith("ID_CARD_PICTURE_2"));
    }

    public static boolean p(String str) {
        return !TextUtils.isEmpty(str) && str.startsWith("ID_CARD_PICTURE_1");
    }

    public static boolean q() {
        boolean z4 = h() < 209715200;
        if (z4) {
            Log.w("Storage", "low storage", new Object[0]);
        } else {
            Boolean bool = Boolean.FALSE;
            FreshLiveData<Boolean> freshLiveData = f23464r;
            if (bool.equals(freshLiveData.getValue())) {
                freshLiveData.postValue(Boolean.TRUE);
            }
        }
        return z4;
    }

    @JacocoForceIgnore
    public static boolean r(Context context, String str) {
        return f(context, str) < 209715200;
    }

    @JacocoForceIgnore
    public static boolean s(Exception exc) {
        if (exc instanceof FileNotFoundException) {
            String message = exc.getMessage();
            Log.e("Storage", N2.g("isQuotaExceeded: msg=", message), new Object[0]);
            if (message != null) {
                return message.toLowerCase(Locale.ENGLISH).contains("quota exceeded");
            }
        }
        return false;
    }

    public static boolean t(String str) {
        return n(str) || o(str);
    }

    @JacocoIgnore(ignore = false, key = "isSupportSdcard", type = 0)
    public static boolean u(String str) {
        return (str == null || TextUtils.isEmpty(b) || !str.startsWith(b)) ? false : true;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:14:0x0072 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:33:0x0057 */
    /* JADX DEBUG: Multi-variable search result rejected for r6v0, resolved type: android.content.Context */
    /* JADX DEBUG: Multi-variable search result rejected for r6v5, resolved type: android.content.ContentProviderClient */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v8 */
    public static void v(Context context, String str, boolean z4, long j10, boolean z7, long j11) {
        Throwable th2;
        ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient;
        DeadObjectException e2;
        StringBuilder sb2 = new StringBuilder("request gallery scan, filePath: ");
        sb2.append(str);
        sb2.append(", parallelProcess: ");
        sb2.append(z4);
        sb2.append(", mediaStoreId: ");
        sb2.append(j10);
        sb2.append(", noGaussian: ");
        sb2.append(z7);
        Log.i("Storage", C0594m2.c(j11, ", timestamp: ", sb2), new Object[0]);
        Bundle bundle = new Bundle();
        bundle.putLong("param_media_store_id", j10);
        bundle.putBoolean("param_no_gaussian", z7);
        bundle.putString("param_path", str);
        if (j11 > 0) {
            bundle.putLong("capture_timestamp", j11);
        }
        bundle.putInt("param_parallel_process_state", z4 ? 1 : 0);
        try {
            try {
                contentProviderClientAcquireUnstableContentProviderClient = context.getContentResolver().acquireUnstableContentProviderClient("com.miui.gallery.scanner");
            } finally {
                if (context != 0) {
                    context.close();
                }
            }
        } catch (DeadObjectException e4) {
            e2 = e4;
            contentProviderClientAcquireUnstableContentProviderClient = null;
        } catch (Throwable th3) {
            th2 = th3;
            contentProviderClientAcquireUnstableContentProviderClient = null;
        }
        try {
            if (contentProviderClientAcquireUnstableContentProviderClient == null) {
                Log.w("Storage", "failed to acquire com.miui.gallery.scanner provider client.", new Object[0]);
            } else {
                contentProviderClientAcquireUnstableContentProviderClient.call("com.miui.gallery.scanner", "request_scan", null, bundle);
            }
            if (contentProviderClientAcquireUnstableContentProviderClient == null) {
                return;
            }
        } catch (DeadObjectException e7) {
            e2 = e7;
            contentProviderClientAcquireUnstableContentProviderClient = contentProviderClientAcquireUnstableContentProviderClient;
            Log.w("Storage", "failed to call com.miui.gallery.scanner, remote dead object.", e2);
            context = contentProviderClientAcquireUnstableContentProviderClient;
            if (contentProviderClientAcquireUnstableContentProviderClient != null) {
            }
        } catch (Throwable th4) {
            th2 = th4;
            contentProviderClientAcquireUnstableContentProviderClient = contentProviderClientAcquireUnstableContentProviderClient;
            Log.w("Storage", "failed to call com.miui.gallery.scanner, throwable.", th2);
            context = contentProviderClientAcquireUnstableContentProviderClient;
            if (contentProviderClientAcquireUnstableContentProviderClient != null) {
            }
        }
        contentProviderClientAcquireUnstableContentProviderClient.close();
        context = contentProviderClientAcquireUnstableContentProviderClient;
    }

    @JacocoForceIgnore
    public static boolean w(ContextWrapper contextWrapper, Uri uri) {
        if (uri != null) {
            try {
                Cursor cursorQuery = contextWrapper.getContentResolver().query(uri, new String[]{"_data", "datetaken", "bucket_id", "is_pending"}, null, null);
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            Log.d("Storage", "requireRecordExists: date_taken = " + cursorQuery.getLong(1) + ", path = " + cursorQuery.getString(0) + ", bucket_id = " + cursorQuery.getString(2) + ", pending = " + cursorQuery.getInt(3), new Object[0]);
                            cursorQuery.close();
                            return true;
                        }
                    } finally {
                    }
                }
                Log.d("Storage", "requireRecordExists: record does not exist: " + uri, new Object[0]);
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            } catch (Exception e2) {
                Log.d("Storage", "requireRecordExists: query operation failed", e2);
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0066, code lost:
    
        return true;
     */
    @JacocoForceIgnore
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean x(Application application, byte[] bArr, String str, Uri uri) {
        OutputStream outputStreamOpenOutputStream;
        int i10 = 0;
        while (true) {
            if (uri != null) {
                try {
                    outputStreamOpenOutputStream = application.getContentResolver().openOutputStream(uri.normalizeScheme());
                } catch (Exception e2) {
                    b(e2, str);
                    Log.e("Storage", "Failed to write image", e2);
                    i10++;
                    if (s(e2)) {
                        f23464r.postValue(Boolean.FALSE);
                        i10 = 3;
                    } else if (i10 < 3) {
                        try {
                            Thread.sleep(50L);
                        } catch (InterruptedException unused) {
                        }
                    }
                    if (i10 >= 3) {
                        File file = new File(str);
                        if (!file.exists() || file.length() <= 0) {
                            return false;
                        }
                    }
                }
            } else {
                outputStreamOpenOutputStream = new FileOutputStream(str);
            }
            try {
                outputStreamOpenOutputStream.write(bArr);
                outputStreamOpenOutputStream.close();
                break;
            } finally {
                if (outputStreamOpenOutputStream == null) {
                    break;
                }
                try {
                    break;
                } catch (Throwable th2) {
                }
            }
        }
    }

    public static void y(final int i10, final long j10, final long j11, final long j12, final Context context, final Location location, final String str, final boolean z4, final boolean z7) {
        Completable.fromAction(new Action() { // from class: l4.z
            /* JADX DEBUG: Multi-variable search result rejected for r0v3, resolved type: int */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:15:0x007e  */
            /* JADX WARN: Type inference failed for: r0v6 */
            /* JADX WARN: Type inference failed for: r0v7 */
            /* JADX WARN: Type inference failed for: r0v8 */
            @Override // io.reactivex.functions.Action
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                long j13;
                String str2;
                boolean z10;
                String str3;
                int i11;
                int length;
                int i12;
                int i13 = i10;
                Context context2 = context;
                String str4 = str;
                long j14 = j10;
                boolean z11 = z4;
                long j15 = j11;
                Location location2 = location;
                boolean z12 = z7;
                if (i13 < 3) {
                    z10 = false;
                    str3 = "Storage";
                    j13 = j15;
                    context2.sendBroadcast(C.k(context2, str4, j14, z11, j15, location2, z12));
                } else {
                    j13 = j15;
                    str2 = "Storage";
                    long j16 = j12;
                    if (i13 != 3) {
                        boolean z13 = false;
                        if (i13 == 4) {
                            Log.i(str2, "gallery uninstalled", new Object[0]);
                            i11 = z13;
                        } else {
                            C.v(context2, str4, z11, j13, z12, j16);
                            i11 = z13;
                        }
                        String[] strArr = C.f23462p;
                        length = strArr.length;
                        for (i12 = i11; i12 < length; i12++) {
                            String str5 = strArr[i12];
                            Intent intent = new Intent("com.android.camera.IMAGE_READY");
                            intent.setPackage(str5);
                            List<ResolveInfo> listQueryBroadcastReceivers = context2.getPackageManager().queryBroadcastReceivers(intent, i11);
                            if (listQueryBroadcastReceivers != null && listQueryBroadcastReceivers.size() > 0) {
                                intent.setComponent(new ComponentName(str5, listQueryBroadcastReceivers.get(i11).activityInfo.name));
                            }
                            intent.putExtra("extra_file_path", str4);
                            intent.putExtra("extra_file_length", j14);
                            long j17 = j13;
                            intent.putExtra("extra_media_store_id", j17);
                            if (z11) {
                                intent.putExtra("extra_is_temp_file", true);
                            } else {
                                intent.putExtra("extra_is_temp_file", (boolean) i11);
                            }
                            context2.sendBroadcast(intent);
                            Log.d(str2, "Notify image ready to " + str5, new Object[i11]);
                            j13 = j17;
                        }
                    }
                    z10 = false;
                    C.v(context2, str4, z11, j13, z12, j16);
                    str3 = str2;
                    context2.sendBroadcast(C.k(context2, str4, j14, z11, j13, location2, z12));
                }
                str2 = str3;
                i11 = z10;
                String[] strArr2 = C.f23462p;
                length = strArr2.length;
                while (i12 < length) {
                }
            }
        }).subscribeOn(Schedulers.io()).subscribe();
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, INVOKE, MOVE_EXCEPTION, THROW, IF] complete} */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 3, expect 1 */
    public static int z(Application application, Uri uri, ContentValues contentValues, String str, byte[] bArr, int i10) throws Exception {
        int i11;
        long j10;
        Log.d("Storage", "updateAllowingReplace: file = %s, uri = %s, data = %s", str, uri, Integer.valueOf(bArr == null ? 0 : bArr.length));
        if (!TextUtils.isEmpty(str) && H2.l(str)) {
            Log.d("Storage", "updateAllowingReplace: file stats: size = " + new File(str).length() + ", last_modified = " + new File(str).lastModified(), new Object[0]);
        }
        if (uri == null) {
            return -1;
        }
        try {
            return application.getContentResolver().update(uri, contentValues, null, null);
        } catch (Exception e2) {
            if (e2 instanceof FileNotFoundException) {
                Log.w("Storage", e2.getMessage().toString(), new Object[0]);
                return -1;
            }
            if (TextUtils.isEmpty(str)) {
                throw e2;
            }
            if (H2.l(str)) {
                Log.d("Storage", "updateAllowingReplace: Exception: file stats: size = " + new File(str).length() + ", last_modified = " + new File(str).lastModified(), new Object[0]);
            }
            Uri uriI = i(application, str, false);
            Log.d("Storage", N2.d(uriI, "updateAllowingReplace: baseUri: "), new Object[0]);
            String[] packagesForUid = application.getPackageManager().getPackagesForUid(Process.myUid());
            Log.d("Storage", "updateAllowingReplace: owners: " + Arrays.toString(packagesForUid), new Object[0]);
            if (packagesForUid == null || packagesForUid.length <= 0) {
                i11 = 1;
            } else {
                String[] strArr = {"_id", "_data", "is_pending", "is_trashed"};
                StringBuilder sb2 = new StringBuilder("owner_package_name IN ");
                StringBuilder sb3 = new StringBuilder("(");
                for (int i12 = 0; i12 < packagesForUid.length; i12++) {
                    sb3.append("'");
                    sb3.append(packagesForUid[i12]);
                    sb3.append("'");
                    if (i12 < packagesForUid.length - 1) {
                        sb3.append(',');
                    }
                }
                sb3.append(')');
                sb2.append(sb3.toString());
                i11 = 1;
                Cursor cursorQuery = application.getContentResolver().query(uriI, strArr, N2.g("_data =? AND ", sb2.toString()), new String[]{str}, null);
                try {
                    if (cursorQuery.moveToFirst()) {
                        Log.d("Storage", "getIdIfPathOwnedByPackages:      id = " + cursorQuery.getLong(0), new Object[0]);
                        Log.d("Storage", "getIdIfPathOwnedByPackages:    path = " + cursorQuery.getString(1), new Object[0]);
                        Log.d("Storage", "getIdIfPathOwnedByPackages: pending = " + cursorQuery.getInt(2), new Object[0]);
                        Log.d("Storage", "getIdIfPathOwnedByPackages: trashed = " + cursorQuery.getInt(3), new Object[0]);
                        j10 = cursorQuery.getLong(0);
                        cursorQuery.close();
                        Log.d("Storage", V1.A.c(j10, "updateAllowingReplace: id: "), new Object[0]);
                        if (j10 != -1 || j10 == ContentUris.parseId(uri)) {
                            Log.d("Storage", "updateAllowingReplace: invalid id", new Object[0]);
                            throw e2;
                        }
                        if (bArr == null) {
                            Log.d("Storage", "updateAllowingReplace: null data", new Object[0]);
                            throw e2;
                        }
                        if (i10 < 3) {
                            Log.d("Storage", "updateAllowingReplace: not in scoped storage mode", new Object[0]);
                            throw e2;
                        }
                        if (!Wb.f.c("camera.test.auto", false)) {
                            Log.d("Storage", "updateAllowingReplace: not in test mode", new Object[0]);
                            throw e2;
                        }
                        int iDelete = application.getContentResolver().delete(ContentUris.withAppendedId(uriI, j10), null, null);
                        Log.d("Storage", C0644w3.i("updateAllowingReplace: delete: ", iDelete), new Object[0]);
                        if (iDelete == i11) {
                            boolean zL = H2.l(str);
                            Log.d("Storage", O.b("updateAllowingReplace: DELETE: file exists: ", zL), new Object[0]);
                            if (!zL) {
                                boolean zX = x(application, bArr, null, uri);
                                Log.d("Storage", O.b("updateAllowingReplace: save succeed: ", zX), new Object[0]);
                                if (zX) {
                                    int iUpdate = application.getContentResolver().update(uri, contentValues, null, null);
                                    Log.d("Storage", C0644w3.i("updateAllowingReplace: update: ", iUpdate), new Object[0]);
                                    return iUpdate;
                                }
                            }
                        }
                        throw e2;
                    }
                    cursorQuery.close();
                } finally {
                }
            }
            j10 = -1;
            Log.d("Storage", V1.A.c(j10, "updateAllowingReplace: id: "), new Object[0]);
            if (j10 != -1) {
            }
            Log.d("Storage", "updateAllowingReplace: invalid id", new Object[0]);
            throw e2;
        }
    }
}
