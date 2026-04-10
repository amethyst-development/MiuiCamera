package l4;

import android.app.Application;
import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.ContentValues;
import android.database.Cursor;
import android.location.Location;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.android.camera.log.Log;
import com.android.camera.log.LogK;
import com.faceunity.toolbox.media.FUMediaConstants;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;
import lf.InterfaceC2906a;
import q4.C3179c;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class B implements InterfaceC2906a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Application f23441a;
    public final /* synthetic */ byte[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f23442c;
    public final /* synthetic */ Uri d;
    public final /* synthetic */ String e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Location f23443f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f23444g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f23445h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f23446i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ long f23447j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f23448k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ boolean f23449l;

    public /* synthetic */ B(Application application, byte[] bArr, boolean z4, Uri uri, String str, Location location, int i10, int i11, int i12, long j10, int i13, boolean z7) {
        this.f23441a = application;
        this.b = bArr;
        this.f23442c = z4;
        this.d = uri;
        this.e = str;
        this.f23443f = location;
        this.f23444g = i10;
        this.f23445h = i11;
        this.f23446i = i12;
        this.f23447j = j10;
        this.f23448k = i13;
        this.f23449l = z7;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:20:0x008a */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0381  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0083  */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r13v2 */
    @Override // lf.InterfaceC2906a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke() throws Exception {
        Cursor cursorQuery;
        C3179c c3179cA;
        String strE;
        int i10;
        boolean z4;
        String str;
        boolean z7;
        long length;
        boolean zG;
        Location location;
        B b;
        boolean z10;
        int i11;
        boolean z11;
        Uri uri = this.d;
        StringBuilder sb2 = new StringBuilder("updateImage:  orientation > ");
        int i12 = this.f23444g;
        sb2.append(i12);
        Log.d("Storage", sb2.toString(), new Object[0]);
        long jCurrentTimeMillis = System.currentTimeMillis();
        Application application = this.f23441a;
        ContentResolver contentResolver = application.getContentResolver();
        String[] strArr = {"_data", "_id", "_display_name", "bucket_id", "mime_type", "is_pending"};
        ?? r13 = 0;
        try {
            try {
                Bundle bundle = new Bundle();
                bundle.putString("android:query-arg-sql-sort-order", "_id DESC");
                bundle.putInt("android:query-arg-limit", 1);
                cursorQuery = contentResolver.query(uri, strArr, bundle, null);
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.moveToNext()) {
                            c3179cA = C3179c.a(cursorQuery.getLong(1), cursorQuery.getString(2), cursorQuery.getString(3), cursorQuery.getString(0), cursorQuery.getString(4), cursorQuery.getInt(5) != 0);
                        } else {
                            c3179cA = null;
                        }
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                    } catch (Exception e) {
                        e = e;
                        Log.w("ImageFile", "queryImageStore error", e);
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        c3179cA = null;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                r13 = strArr;
                if (r13 != 0) {
                    r13.close();
                }
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            cursorQuery = null;
        } catch (Throwable th3) {
            th = th3;
            if (r13 != 0) {
            }
            throw th;
        }
        boolean z12 = this.f23442c;
        String str2 = this.e;
        if (c3179cA == null || (strE = c3179cA.b) == null || c3179cA.d) {
            strE = C.e(str2, z12);
        } else {
            Log.d("Storage", "find preview path in provider : ".concat(strE), new Object[0]);
        }
        String str3 = strE;
        if (TextUtils.equals(str3, C.e(str2, z12))) {
            Log.d("Storage", "media provider path match!", new Object[0]);
        }
        StringBuilder sbG = androidx.constraintlayout.core.a.g(str2);
        sbG.append(z12 ? ".HEIC" : FUMediaConstants.IMAGE_FORMAT_JPG);
        String fileName = sbG.toString();
        String filePath = c3179cA != null ? c3179cA.b : str3;
        boolean z13 = this.f23449l && !(c3179cA != null && c3179cA.d);
        File file = new File(application.getCacheDir().getAbsolutePath(), fileName);
        LogK.i("Storage", "updateImage uri-> " + uri + ", tmpFile " + file.getAbsolutePath());
        byte[] bArr = this.b;
        int i13 = this.f23448k;
        if (bArr != null) {
            try {
                if (z13) {
                    try {
                        File file2 = p.f23581a;
                        kotlin.jvm.internal.l.f(filePath, "filePath");
                        i10 = i12;
                        int i14 = 0;
                        int i15 = 4;
                        while (true) {
                            if (i14 >= i15) {
                                z4 = z12;
                                z10 = false;
                                break;
                            }
                            i14++;
                            if (N9.f.m(filePath)) {
                                z4 = z12;
                                z10 = true;
                                break;
                            }
                            boolean z14 = z12;
                            Log.w("PhotoDeferredWriter", "tryLock %s failed, %s times", filePath, Integer.valueOf(i14));
                            if (i14 < 4) {
                                try {
                                    Thread.sleep(50L);
                                } catch (InterruptedException unused) {
                                }
                            }
                            i15 = 4;
                            z12 = z14;
                        }
                        if (!z10) {
                            kotlin.jvm.internal.l.f(fileName, "fileName");
                            Xb.t.p(new File(p.f23581a, fileName), bArr);
                            if (z10) {
                                N9.f.n(filePath);
                            }
                        }
                        return null;
                    } catch (Throwable th4) {
                        th = th4;
                        b = null;
                        if (b != null) {
                            N9.f.n(filePath);
                        }
                        throw th;
                    }
                }
                i10 = i12;
                z4 = z12;
                z10 = false;
                int i16 = 0;
                int i17 = 3;
                while (true) {
                    try {
                        OutputStream fileOutputStream = i13 < i17 ? new FileOutputStream(file) : application.getContentResolver().openOutputStream(uri);
                        try {
                            fileOutputStream.write(bArr);
                            fileOutputStream.close();
                            str = fileName;
                            z11 = false;
                            z7 = true;
                            break;
                        } catch (Throwable th5) {
                            str = fileName;
                            if (fileOutputStream != null) {
                                try {
                                    fileOutputStream.close();
                                } catch (Throwable th6) {
                                    try {
                                        th5.addSuppressed(th6);
                                    } catch (Exception e4) {
                                        e = e4;
                                        C.b(e, str3);
                                        Log.e("Storage", "Failed to write image", e);
                                        z7 = true;
                                        i16++;
                                        if (C.s(e)) {
                                            C.f23464r.postValue(Boolean.FALSE);
                                            i16 = 3;
                                            i11 = 3;
                                        } else {
                                            i11 = 3;
                                            if (i16 < 3) {
                                                try {
                                                    Thread.sleep(50L);
                                                } catch (InterruptedException unused2) {
                                                }
                                            }
                                        }
                                        if (i16 >= i11) {
                                            z11 = true;
                                            if (z10) {
                                            }
                                            if (!z11) {
                                            }
                                            return null;
                                        }
                                        i17 = i11;
                                        fileName = str;
                                    }
                                }
                            }
                            throw th5;
                        }
                    } catch (Exception e7) {
                        e = e7;
                        str = fileName;
                    }
                    i17 = i11;
                    fileName = str;
                }
                if (z10) {
                    N9.f.n(filePath);
                }
                if (!z11) {
                    length = bArr.length;
                }
                return null;
            } catch (Throwable th7) {
                th = th7;
                b = this;
            }
        } else {
            i10 = i12;
            z4 = z12;
            str = fileName;
            z7 = true;
            length = 0;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        Log.i("Storage", "updateImage  writeFile cost %s ms, fileLen: %d", Long.valueOf(jCurrentTimeMillis2 - jCurrentTimeMillis), Long.valueOf(length));
        if (i13 < 3) {
            Log.e("Storage", "start copy: " + file.getPath() + " -> " + uri, new Object[0]);
            zG = q4.d.g(application, uri, file.getAbsolutePath());
        } else {
            zG = z7;
        }
        if (file.exists()) {
            file.delete();
        }
        if (!zG) {
            Log.w("Storage", Mf.f.e(file, new StringBuilder("renameTo failed, tmpPath = ")), new Object[0]);
            return null;
        }
        ContentValues contentValues = new ContentValues(10);
        contentValues.put("title", str2);
        contentValues.put("_display_name", str);
        Location location2 = this.f23443f;
        if (bArr != null) {
            contentValues.put("mime_type", z4 ? "image/heic" : "image/jpeg");
            contentValues.put("orientation", Integer.valueOf(i10));
            contentValues.put("_size", Long.valueOf(length));
            contentValues.put("width", Integer.valueOf(this.f23445h));
            contentValues.put("height", Integer.valueOf(this.f23446i));
            contentValues.put("is_pending", (Integer) 0);
            if (location2 != null) {
                contentValues.put("latitude", Double.valueOf(location2.getLatitude()));
                contentValues.put("longitude", Double.valueOf(location2.getLongitude()));
            }
            if (i13 < 3) {
                contentValues.put("_data", str3);
            }
        }
        if (TextUtils.isEmpty(filePath)) {
            location = location2;
        } else {
            File file3 = new File(filePath);
            try {
                boolean zExists = file3.exists();
                location = location2;
                long j10 = this.f23447j;
                try {
                    if (zExists) {
                        file3.setLastModified(j10);
                    } else {
                        Log.w("Storage", "setImageFileDateModified file not exist, path: " + filePath + ", date: " + j10, new Object[0]);
                    }
                } catch (Exception e10) {
                    e = e10;
                    Log.w("Storage", "setImageFileDateModified failed ", e);
                }
            } catch (Exception e11) {
                e = e11;
                location = location2;
            }
        }
        Location location3 = location;
        int iZ = C.z(application, uri, contentValues, str3, bArr, i13);
        application.getContentResolver().notifyChange(uri, null);
        Log.i("Storage", "updateImage ret->%s, updateAfter cost %s ms", Integer.valueOf(iZ), Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis2));
        C.y(i13, bArr == null ? 0L : bArr.length, ContentUris.parseId(uri), 0L, application, location3, str3, false, false);
        Log.i("Storage", "updateImage total cost %s ms", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        return uri;
    }
}
