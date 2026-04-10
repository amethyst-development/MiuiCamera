package p4;

import A.N;
import A.N2;
import Ih.e;
import Xb.G;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import androidx.annotation.WorkerThread;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.faceunity.toolbox.media.FUMediaConstants;
import j3.C2791b;
import j6.C2797b;
import java.io.File;
import java.io.FileDescriptor;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedList;
import l4.C;
import q4.C3178b;
import vb.p;

/* JADX INFO: renamed from: p4.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3134a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Uri f27439a;
    public ParcelFileDescriptor b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f27440c;
    public ContentValues d;
    public Uri e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ParcelFileDescriptor f27441f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f27442g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f27443h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ParcelFileDescriptor f27444i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayList<C2791b.a> f27445j = new ArrayList<>();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public LinkedList<byte[]> f27446k = new LinkedList<>();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f27447l = 0;

    public C3134a(Context context) {
        this.f27440c = context;
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[IF]}, finally: {[IF, INVOKE] complete} */
    @WorkerThread
    public static String i(ContentResolver contentResolver, Uri uri) {
        String string = "";
        if (contentResolver != null && uri != null) {
            Cursor cursorQuery = null;
            try {
                cursorQuery = contentResolver.query(uri, new String[]{"_data"}, null, null);
                if (cursorQuery != null && cursorQuery.moveToFirst()) {
                    string = cursorQuery.getString(0);
                }
            } finally {
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            }
        }
        return string;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a() {
        long j10;
        if (!TextUtils.isEmpty(this.f27442g)) {
            File file = new File(this.f27442g);
            if (file.exists()) {
                file.delete();
            }
        }
        e.a(this.b);
        Cursor cursor = null;
        this.b = null;
        if (this.f27439a != null) {
            Context context = this.f27440c;
            ContentResolver contentResolver = context.getContentResolver();
            Uri uri = this.f27439a;
            if (contentResolver == null || uri == null) {
                j10 = 0;
            } else {
                try {
                    Cursor cursorQuery = contentResolver.query(uri, new String[]{"_size"}, null, null);
                    if (cursorQuery != null) {
                        try {
                            j10 = cursorQuery.moveToFirst() ? cursorQuery.getLong(0) : 0L;
                            if (cursorQuery != null) {
                                cursorQuery.close();
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            cursor = cursorQuery;
                            if (cursor != null) {
                                cursor.close();
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            }
            if (j10 <= 0) {
                try {
                    context.getContentResolver().delete(this.f27439a, null, null);
                    context.getContentResolver().notifyChange(this.f27439a, null);
                } catch (RuntimeException e) {
                    Log.e("VideoFile", "delete uri fail " + e, new Object[0]);
                }
            }
        }
        this.f27439a = null;
        ContentValues contentValues = this.d;
        if (contentValues != null) {
            contentValues.clear();
        }
    }

    @JacocoForceIgnore
    public final void b() {
        ParcelFileDescriptor parcelFileDescriptor = this.f27444i;
        if (parcelFileDescriptor != null) {
            try {
                parcelFileDescriptor.close();
            } catch (IOException e) {
                Log.e("VideoFile", e.getMessage(), new Object[0]);
            }
            this.f27444i = null;
        }
    }

    @WorkerThread
    public final FileDescriptor c() {
        ParcelFileDescriptor parcelFileDescriptorE = e();
        this.f27444i = parcelFileDescriptorE;
        if (parcelFileDescriptorE != null) {
            return parcelFileDescriptorE.getFileDescriptor();
        }
        return null;
    }

    @WorkerThread
    public final String d() {
        if (this.f27439a != null) {
            return i(this.f27440c.getContentResolver(), this.f27439a);
        }
        ContentValues contentValues = this.d;
        if (contentValues != null) {
            return contentValues.getAsString("_data");
        }
        return null;
    }

    @WorkerThread
    public final ParcelFileDescriptor e() {
        return C3178b.b(this.f27439a, d());
    }

    public final String f() {
        String strD = d();
        if (strD == null || strD.isEmpty()) {
            throw new NullPointerException("path is null");
        }
        if (strD.contains("..") || strD.contains("../")) {
            throw new IllegalArgumentException("Invalid path: Directory traversal not allowed");
        }
        return strD;
    }

    public final void g(Intent intent, boolean z4) {
        a();
        if (!z4 || intent == null || intent.getExtras() == null) {
            return;
        }
        this.e = (Uri) intent.getExtras().getParcelable("output");
        try {
            this.f27441f = this.f27440c.getContentResolver().openFileDescriptor(this.e, "rw");
            Log.d("VideoFile", "parseIntent: outputUri=" + this.e, new Object[0]);
        } catch (Exception e) {
            Log.e("VideoFile", e.getMessage(), new Object[0]);
        }
    }

    @WorkerThread
    public final Uri h() {
        ContentValues contentValues;
        Context context = this.f27440c;
        ContentResolver contentResolver = context.getContentResolver();
        if (contentResolver == null || (contentValues = this.d) == null || contentValues.size() == 0) {
            Log.d("VideoFile", "NOT init", new Object[0]);
            return null;
        }
        ContentValues contentValues2 = new ContentValues();
        this.d.put("relative_path", "DCIM/Camera/");
        contentValues2.putAll(this.d);
        contentValues2.put("date_modified", Long.valueOf(System.currentTimeMillis() / 1000));
        String asString = this.d.getAsString("_data");
        if (C.B(asString)) {
            contentValues2.remove("_data");
            contentValues2.remove("save_cover");
        }
        if (contentValues2.get("relative_path") != null && !TextUtils.isEmpty(contentValues2.get("relative_path").toString())) {
            String string = contentValues2.get("relative_path").toString();
            if (!string.contains("..") && !string.contains("../") && contentValues2.getAsString("_display_name").endsWith(FUMediaConstants.VIDEO_FORMAT_MP4)) {
                this.f27439a = contentResolver.insert(C.i(context, asString, true), contentValues2);
                Log.d("VideoFile", "insert before, uri = " + this.f27439a + " display_name = " + contentValues2.getAsString("_display_name"), new Object[0]);
                return this.f27439a;
            }
        }
        Log.d("VideoFile", "NOT SecurePath", new Object[0]);
        return null;
    }

    public final void j(long j10) {
        ContentValues contentValues = this.d;
        if (contentValues != null) {
            contentValues.put("datetaken", Long.valueOf(j10));
        }
    }

    @WorkerThread
    public final void k(p pVar, boolean z4) {
        G.b();
        if (pVar == null) {
            Log.d("VideoFile", "setMediaRecorderOutput recorder is Null" + this.f27442g, new Object[0]);
            return;
        }
        Context context = this.f27440c;
        if (!z4) {
            this.f27442g = new File(context.getCacheDir(), this.f27441f != null ? "temp_video.mp4" : this.d.getAsString("_display_name")).getPath();
            Log.d("VideoFile", "setMediaRecorderOutput temp path -> " + this.f27442g, new Object[0]);
            pVar.q(this.f27442g);
            return;
        }
        ParcelFileDescriptor parcelFileDescriptor = this.f27441f;
        if (parcelFileDescriptor != null) {
            pVar.n(parcelFileDescriptor.getFileDescriptor());
            return;
        }
        String asString = this.d.getAsString("_data");
        if (!C.B(asString)) {
            Log.d("VideoFile", N2.g("setMediaRecorderOutput: ", asString), new Object[0]);
            pVar.q(this.d.getAsString("_data"));
            return;
        }
        ContentResolver contentResolver = context.getContentResolver();
        ContentValues contentValues = new ContentValues();
        contentValues.putAll(this.d);
        contentValues.remove("_data");
        contentValues.remove("save_cover");
        contentValues.put("is_pending", (Integer) 1);
        this.d.put("is_pending", (Integer) 1);
        if (C2797b.f22994j) {
            contentValues.put("date_modified", Long.valueOf(System.currentTimeMillis() / 1000));
        }
        this.f27439a = contentResolver.insert(C.i(context, asString, true), contentValues);
        StringBuilder sbI = N.i("setMediaRecorderOutput after insert ", asString, ", uri -> ");
        sbI.append(this.f27439a);
        Log.d("VideoFile", sbI.toString(), new Object[0]);
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = contentResolver.openFileDescriptor(this.f27439a, "w");
            this.b = parcelFileDescriptorOpenFileDescriptor;
            pVar.n(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
        } catch (IOException unused) {
            Log.d("VideoFile", N2.g("setMediaRecorderOutput: Failed to open file descriptor for ", asString), new Object[0]);
        }
    }
}
