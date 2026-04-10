package com.xiaomi.camera.parallelservice.provider;

import A.C0594m2;
import A.N;
import A.N2;
import A.W;
import A.W3;
import V1.A;
import Wb.f;
import Wg.b;
import Xb.t;
import android.annotation.SuppressLint;
import android.content.ContentProvider;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.content.UriMatcher;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.provider.MediaStore;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.android.camera.db.greendao.SaveTaskDao;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.google.android.apps.photos.api.PhotosOemApi;
import com.xiaomi.camera.mivi.MIVICaptureManager;
import j6.C2797b;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.locks.ReentrantLock;
import l0.C2861a;
import l0.C2862b;
import l4.C;
import l4.k;
import m0.C2940b;
import o0.C3074b;
import q0.C3170a;
import r9.d;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes3.dex */
public class ParallelProcessProvider extends ContentProvider {
    public static final boolean d = f.c("camera.debug.clearProcessingData", false);
    public static final String[] e = {"media_store_id", "media_path", "progress_status", "progress_percentage", "start_time", "no_gaussian", "progress_anim_type"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashSet f18547a = new HashSet();
    public UriMatcher b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C3074b f18548c;

    @JacocoForceIgnore
    public static void a(@NonNull String str, boolean z4) {
        if (!z4) {
            throw new IllegalArgumentException(str);
        }
    }

    public static HashSet d(Context context, String str) {
        SigningInfo signingInfo;
        HashSet hashSet = new HashSet();
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(str, 134217728);
            Signature[] apkContentsSigners = (packageInfo == null || (signingInfo = packageInfo.signingInfo) == null) ? null : signingInfo.getApkContentsSigners();
            if (apkContentsSigners != null) {
                for (Signature signature : apkContentsSigners) {
                    MessageDigest messageDigest = MessageDigest.getInstance("SHA256");
                    messageDigest.update(signature.toByteArray());
                    hashSet.add(e(messageDigest.digest()));
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
            Log.e("ParallelProcessProvider", "Failed to find package for getting signing keys", new Object[0]);
        } catch (NoSuchAlgorithmException unused2) {
            Log.e("ParallelProcessProvider", "Failed to find algorithm for getting signing keys", new Object[0]);
        }
        return hashSet;
    }

    public static String e(byte[] bArr) {
        StringBuilder sb2 = new StringBuilder();
        for (byte b : bArr) {
            sb2.append(Integer.toString((b & 255) + 256, 16).substring(1));
        }
        return sb2.toString();
    }

    @Override // android.content.ContentProvider
    public final void attachInfo(Context context, ProviderInfo providerInfo) {
        super.attachInfo(context, providerInfo);
        UriMatcher uriMatcher = new UriMatcher(-1);
        this.b = uriMatcher;
        uriMatcher.addURI(providerInfo.authority, "delete/#", 6);
        this.b.addURI(providerInfo.authority, PhotosOemApi.PATH_PROCESSING_DATA, 7);
        this.b.addURI(providerInfo.authority, "processing/#", 8);
    }

    public final void b(boolean z4) {
        String callingPackage = getCallingPackage();
        callingPackage.getClass();
        switch (callingPackage) {
            case "com.miui.gallery":
            case "com.android.camera":
            case "com.google.android.apps.photos":
                return;
            case "com.phonetest.application.test":
            case "com.phonetest.application":
                if (z4 && C3594c.b) {
                    return;
                }
                break;
        }
        throw new SecurityException("unidentified package: ".concat(callingPackage));
    }

    public final synchronized C3074b c() {
        try {
            if (this.f18548c == null) {
                Context context = getContext();
                if (C2861a.d == null) {
                    C2861a c2861a = new C2861a();
                    c2861a.f23423c = context;
                    C2861a.d = c2861a;
                }
                this.f18548c = C2862b.b();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f18548c;
    }

    @Override // android.content.ContentProvider
    @Nullable
    @JacocoForceIgnore
    public final Bundle call(@NonNull String str, @Nullable String str2, @Nullable Bundle bundle) {
        if (TextUtils.equals("version", str)) {
            Bundle bundle2 = new Bundle();
            bundle2.putInt("version", d.a());
            return bundle2;
        }
        if (!TextUtils.equals("clearParallelProcessingData", str)) {
            if (!TextUtils.equals("support_quickview_operation", str)) {
                return super.call(str, str2, bundle);
            }
            Bundle bundle3 = new Bundle();
            bundle3.putBoolean("support_quickview_operation", d.d());
            return bundle3;
        }
        String callingPackage = getCallingPackage();
        int i10 = 0;
        if ("com.android.camera".equals(callingPackage)) {
            if (!d) {
                Log.w("ParallelProcessProvider", "clearParallelProcessingDataByMiShow, miui camera is not debug status.", new Object[0]);
                return null;
            }
        } else if (!"com.xiaomi.mihomemanager".equals(callingPackage) && !C2797b.f22994j) {
            throw new SecurityException(N2.g("unidentified package: ", callingPackage));
        }
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        if (!c3593b.y0() && !c3593b.x1() && !c3593b.e.J3()) {
            Log.w("ParallelProcessProvider", "clearParallelProcessingDataByMiShow, not support mivi2 or above version", new Object[0]);
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Context context = getContext();
        if (context == null) {
            Log.w("ParallelProcessProvider", "clearParallelProcessingDataByMiShow, context is null", new Object[0]);
            return null;
        }
        ArrayList<C2940b> arrayListR = c().r();
        if (arrayListR == null) {
            Log.w("ParallelProcessProvider", "clearParallelProcessingDataByMiShow, tasks is null", new Object[0]);
            return null;
        }
        MIVICaptureManager.initImpl(c3593b.y0(), c3593b.x1(), c3593b.e.J3());
        MIVICaptureManager.clearAllParallelTaskData();
        Log.d("ParallelProcessProvider", C0594m2.i(arrayListR, new StringBuilder("clearParallelProcessingDataByMiShow, count: ")), new Object[0]);
        String strD = q4.d.d(context);
        int iB = d.b();
        int i11 = 0;
        for (C2940b c2940b : arrayListR) {
            synchronized (c2940b.d.intern()) {
                try {
                    c().getClass();
                    b.y(c2940b);
                    String str3 = c2940b.f24005j;
                    if (str3 != null && str3.startsWith(strD)) {
                        File file = new File(str3);
                        if (file.isFile() && !file.delete()) {
                            Log.w("ParallelProcessProvider", "clearParallelProcessingDataByMiShow, file delete fail: " + str3, new Object[i10]);
                        }
                    }
                    Long l8 = c2940b.f24000c;
                    if (l8 == null) {
                        Log.w("ParallelProcessProvider", "clearParallelProcessingDataByMiShow, media store id is null, task: " + c2940b, new Object[i10]);
                    } else {
                        long jLongValue = l8.longValue();
                        long j10 = jCurrentTimeMillis;
                        C.y(iB, 0L, jLongValue, c2940b.f24013r, context, null, c2940b.d, false, false);
                        Uri contentUri = MediaStore.Files.getContentUri("external");
                        Bundle bundle4 = new Bundle();
                        bundle4.putInt("android:query-arg-match-pending", 1);
                        bundle4.putString("android:query-arg-sql-selection", "_id=" + jLongValue);
                        int iDelete = getContext().getContentResolver().delete(contentUri, bundle4);
                        Log.d("ParallelProcessProvider", "clearParallelProcessingDataByMiShow, delRows = " + iDelete + ", task: " + c2940b, new Object[0]);
                        i11 += iDelete;
                        jCurrentTimeMillis = j10;
                        i10 = 0;
                    }
                } finally {
                }
            }
        }
        Log.d("ParallelProcessProvider", C0594m2.d(jCurrentTimeMillis, Mf.f.g(i11, "clearParallelProcessingDataByMiShow: deleteCount: ", ", time: ")), new Object[0]);
        Bundle bundle5 = new Bundle();
        bundle5.putBoolean("watermark_leica_supported", C3593b.C0436b.f29857a.v1());
        return bundle5;
    }

    @Override // android.content.ContentProvider
    public final int delete(@NonNull Uri uri, @Nullable String str, @Nullable String[] strArr) {
        b(false);
        Log.v("ParallelProcessProvider", "delete uri: " + uri);
        if (this.b.match(uri) != 8) {
            throw new IllegalArgumentException(N2.d(uri, "Unrecognized uri: "));
        }
        long id2 = ContentUris.parseId(uri);
        C3074b c3074bC = c();
        Long lValueOf = Long.valueOf(id2);
        c3074bC.getClass();
        C2940b c2940bF = C3074b.F(lValueOf);
        Log.d("ParallelProcessProvider", A.c(id2, "deleteProcessingMetadata: mediaStoreId="), new Object[0]);
        if (c2940bF == null) {
            Log.v("ParallelProcessProvider", "deleteProcessingMetadata: no match task found");
            return 0;
        }
        c().getClass();
        b.y(c2940bF);
        C3170a.d(getContext(), c2940bF, d.b());
        Context context = getContext();
        if (context != null) {
            context.getContentResolver().notifyChange(uri, null);
        }
        return 1;
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[INVOKE, MOVE_EXCEPTION, INVOKE, MOVE_EXCEPTION] complete} */
    @Override // android.content.ContentProvider
    public final void dump(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        if (C.f23463q) {
            File file = new File(getContext().getExternalFilesDir(Environment.DIRECTORY_PICTURES), "PPP");
            file.mkdirs();
            ReentrantLock reentrantLock = W3.f183q;
            File file2 = new File(file, "last_thumb");
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                try {
                    W3 w3I = W3.i(getContext(), null);
                    if (w3I != null) {
                        printWriter.println("last_thumb: uri = " + w3I.f187a);
                        Bitmap bitmap = w3I.b;
                        if (bitmap != null) {
                            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
                        }
                    }
                    fileOutputStream.close();
                } finally {
                }
            } catch (IOException unused) {
                printWriter.println("copy failed: " + file2);
            }
            ArrayList<C2940b> arrayListR = C2862b.b().r();
            if (arrayListR != null) {
                int i10 = 0;
                for (C2940b c2940b : arrayListR) {
                    if (c2940b != null) {
                        StringBuilder sb2 = new StringBuilder("savetask_");
                        i10++;
                        sb2.append(i10);
                        sb2.append(": ");
                        sb2.append(c2940b);
                        printWriter.println(sb2.toString());
                        String str = c2940b.f24005j;
                        if (!TextUtils.isEmpty(str)) {
                            try {
                                t.a(new File(str), new File(file, new File(str).getName()), false);
                            } catch (IOException unused2) {
                                printWriter.println("copy failed: " + str);
                            }
                        }
                    }
                }
            }
        }
    }

    public final Cursor f(@Nullable Long l8, @Nullable String[] strArr, @Nullable String str, @Nullable String[] strArr2, @Nullable String str2, @Nullable String str3) {
        if (strArr == null || strArr.length == 0) {
            strArr = e;
        }
        String[] strArr3 = strArr;
        if (l8 != null) {
            if (str == null) {
                str = "media_store_id='" + l8 + "'";
            } else {
                str = "(" + str + ") AND (media_store_id='" + l8 + "')";
            }
        }
        String str4 = str;
        if (C.f23463q) {
            StringBuilder sbJ = N.j("ParallelProcessProvider", "queryProcessingMetadata:    callingPid = " + Binder.getCallingPid(), new Object[0], "queryProcessingMetadata:    projection = ");
            sbJ.append(Arrays.toString(strArr3));
            Log.d("ParallelProcessProvider", sbJ.toString(), new Object[0]);
            StringBuilder sbJ2 = N.j("ParallelProcessProvider", "queryProcessingMetadata:     selection = " + str4, new Object[0], "queryProcessingMetadata: selectionArgs = ");
            sbJ2.append(Arrays.toString(strArr2));
            Log.d("ParallelProcessProvider", sbJ2.toString(), new Object[0]);
            Log.d("ParallelProcessProvider", "queryProcessingMetadata:         limit = " + str3, new Object[0]);
        }
        c().getClass();
        SaveTaskDao saveTaskDao = (SaveTaskDao) b.t().f10413c;
        return ((SQLiteDatabase) saveTaskDao.b.f4066a).query(saveTaskDao.f22187f.b, strArr3, str4, strArr2, null, null, str2, str3);
    }

    @Override // android.content.ContentProvider
    @Nullable
    @JacocoForceIgnore
    @SuppressLint({"ExceptionNoMessage"})
    public final String getType(@NonNull Uri uri) {
        throw new UnsupportedOperationException();
    }

    @Override // android.content.ContentProvider
    @Nullable
    public final Uri insert(@NonNull Uri uri, @Nullable ContentValues contentValues) {
        b(false);
        Log.v("ParallelProcessProvider", "insert uri: " + uri);
        if (this.b.match(uri) != 7) {
            a("Unrecognized uri: " + uri, false);
            return null;
        }
        a("contentValues is null", contentValues != null);
        Long asLong = contentValues.getAsLong("media_store_id");
        a("null media store id for " + uri, asLong != null);
        String asString = contentValues.getAsString("media_path");
        a("null path for " + uri, true ^ TextUtils.isEmpty(asString));
        StringBuilder sb2 = new StringBuilder("algo db: insert: ");
        sb2.append(asLong);
        Log.d("ParallelProcessProvider", W.h(sb2, " | ", asString), new Object[0]);
        c().getClass();
        C2940b c2940bG = C3074b.G(asString);
        c2940bG.f24000c = asLong;
        c2940bG.f24005j = contentValues.getAsString("thumbnail_path");
        Long asLong2 = contentValues.getAsLong("size");
        c2940bG.f24006k = asLong2 == null ? 0L : asLong2.longValue();
        c2940bG.f24007l = contentValues.getAsString("mime_type");
        Long asLong3 = contentValues.getAsLong("date_taken");
        c2940bG.f24008m = asLong3 == null ? 0L : asLong3.longValue();
        Integer asInteger = contentValues.getAsInteger("width");
        c2940bG.f24009n = asInteger == null ? 0 : asInteger.intValue();
        Integer asInteger2 = contentValues.getAsInteger("height");
        c2940bG.f24010o = asInteger2 != null ? asInteger2.intValue() : 0;
        c2940bG.f24011p = contentValues.getAsString("bucket_id");
        Long asLong4 = contentValues.getAsLong("capture_timestamp");
        c2940bG.f24013r = asLong4 != null ? asLong4.longValue() : 0L;
        c().getClass();
        b.A(c2940bG);
        Uri uriWithAppendedPath = Uri.withAppendedPath(uri, asLong.toString());
        Context context = getContext();
        if (context != null) {
            context.getContentResolver().notifyChange(uriWithAppendedPath, null);
        }
        return uriWithAppendedPath;
    }

    @Override // android.content.ContentProvider
    public final boolean onCreate() {
        HashSet hashSetD = d(getContext(), "android");
        if (hashSetD.isEmpty()) {
            return true;
        }
        this.f18547a.addAll(hashSetD);
        return true;
    }

    @Override // android.content.ContentProvider
    @Nullable
    public final ParcelFileDescriptor openFile(@NonNull Uri uri, @NonNull String str) throws FileNotFoundException {
        String strB;
        String callingPackage = getCallingPackage();
        if (TextUtils.isEmpty(callingPackage)) {
            throw new SecurityException("invalid package name");
        }
        HashSet hashSet = this.f18547a;
        if (hashSet.isEmpty()) {
            throw new SecurityException("empty trusted signatures");
        }
        HashSet hashSetD = d(getContext(), callingPackage);
        if (hashSetD.isEmpty()) {
            throw new SecurityException(N2.g("could not get caller signatures: ", callingPackage));
        }
        Iterator it = hashSetD.iterator();
        while (it.hasNext()) {
            if (hashSet.contains((String) it.next())) {
                a("Unsupported mode: " + str, "r".equals(str));
                if (this.b.match(uri) != 8) {
                    a("Unrecognized uri: " + uri, false);
                    return null;
                }
                Log.v("ParallelProcessProvider", "loading processing thumb: " + uri);
                long id2 = ContentUris.parseId(uri);
                C3074b c3074bC = c();
                Long lValueOf = Long.valueOf(id2);
                c3074bC.getClass();
                C2940b c2940bF = C3074b.F(lValueOf);
                Log.d("ParallelProcessProvider", "loadProcessingImage: " + id2 + ", task: " + c2940bF, new Object[0]);
                if (c2940bF == null) {
                    Uri uriWithAppendedId = ContentUris.withAppendedId(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, id2);
                    strB = k.b(getContext(), uriWithAppendedId);
                    Log.d("ParallelProcessProvider", "loadProcessingImage: image(" + uriWithAppendedId + "|" + strB + ")", new Object[0]);
                    if (strB == null) {
                        Uri uriWithAppendedId2 = ContentUris.withAppendedId(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, id2);
                        String strB2 = k.b(getContext(), uriWithAppendedId2);
                        Log.d("ParallelProcessProvider", "loadProcessingImage: video(" + uriWithAppendedId2 + "|" + strB2 + ")", new Object[0]);
                        strB = strB2;
                    }
                } else {
                    strB = c2940bF.f24005j;
                    Log.d("ParallelProcessProvider", N2.g("loadProcessingImage: thumbnail: ", strB), new Object[0]);
                }
                if (strB != null) {
                    return ParcelFileDescriptor.open(new File(strB), 268435456);
                }
                throw new FileNotFoundException(A.c(id2, "File does not exist: "));
            }
        }
        throw new SecurityException(N2.g("untrusted package: ", callingPackage));
    }

    @Override // android.content.ContentProvider
    @Nullable
    public final Cursor query(@NonNull Uri uri, @Nullable String[] strArr, @Nullable String str, @Nullable String[] strArr2, @Nullable String str2) {
        b(true);
        int iMatch = this.b.match(uri);
        if (iMatch == 7) {
            return f(null, strArr, str, strArr2, str2, uri.getQueryParameter("limit"));
        }
        if (iMatch == 8) {
            return f(Long.valueOf(ContentUris.parseId(uri)), strArr, str, strArr2, str2, null);
        }
        a("Unrecognized uri: " + uri, false);
        return null;
    }

    @Override // android.content.ContentProvider
    @JacocoForceIgnore
    public final int update(@NonNull Uri uri, @Nullable ContentValues contentValues, @Nullable String str, @Nullable String[] strArr) {
        b(false);
        Log.d("ParallelProcessProvider", "update uri: " + uri, new Object[0]);
        if (this.b.match(uri) != 8) {
            a("Unrecognized uri: " + uri, false);
            return 0;
        }
        a("contentValues is null", contentValues != null);
        Integer asInteger = contentValues.getAsInteger("progress_percentage");
        int iIntValue = asInteger != null ? asInteger.intValue() : 0;
        long id2 = ContentUris.parseId(uri);
        Log.v("ParallelProcessProvider", "updateProcessingMetadata: mediaStoreId=" + id2);
        C3074b c3074bC = c();
        Long lValueOf = Long.valueOf(id2);
        c3074bC.getClass();
        C2940b c2940bF = C3074b.F(lValueOf);
        if (c2940bF != null) {
            c2940bF.f24001f = iIntValue;
            c().getClass();
            b.A(c2940bF);
        } else {
            Log.v("ParallelProcessProvider", "updateProcessingMetadata: no match task found");
        }
        Context context = getContext();
        if (context != null) {
            context.getContentResolver().notifyChange(uri, null);
        }
        return 1;
    }
}
