package l4;

import A.N2;
import A.W3;
import android.app.Application;
import android.content.ContentValues;
import android.net.Uri;
import com.android.camera.log.Log;
import com.android.camera.log.LogK;
import java.io.File;
import l4.AbstractC2875b;
import org.apache.poi.openxml4j.opc.ContentTypes;

/* JADX INFO: renamed from: l4.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2878e extends AbstractC2875b {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public String f23549u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public long f23550w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public String f23551x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f23552y;

    /* JADX INFO: renamed from: l4.e$a */
    public static class a extends AbstractC2875b.a {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public String f23553r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public long f23554s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public String f23555t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public int f23556u;

        public final C2878e a() {
            C2878e c2878e = new C2878e(this);
            c2878e.f23549u = this.f23553r;
            c2878e.f23550w = this.f23554s;
            c2878e.f23551x = this.f23555t;
            c2878e.f23552y = this.f23556u;
            return c2878e;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x01a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d() throws Throwable {
        int i10;
        Log.d("GifSaveRequest", "save gif: start", new Object[0]);
        boolean zM = ((j) this.b).m(true);
        Application application = this.f23492a;
        Uri uriInsert = this.f23493c;
        int i11 = this.f23497i;
        int i12 = this.f23498j;
        String str = C.f23450a;
        String str2 = this.f23549u;
        String name = new File(str2).getName();
        ContentValues contentValues = new ContentValues(7);
        contentValues.put("title", this.f23551x);
        contentValues.put("_display_name", name);
        contentValues.put("datetaken", Long.valueOf(this.f23550w));
        contentValues.put("mime_type", ContentTypes.IMAGE_GIF);
        contentValues.put("_data", str2);
        contentValues.put("width", Integer.valueOf(i11));
        contentValues.put("height", Integer.valueOf(i12));
        try {
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                contentValues.put("relative_path", "DCIM/Camera/");
                contentValues.remove("_data");
                try {
                    if (uriInsert != null) {
                        try {
                            contentValues.put("is_pending", (Integer) 0);
                            application.getContentResolver().update(uriInsert, contentValues, null, null);
                            Log.d("Storage", "insert before, save path == record path, result uri = " + uriInsert, new Object[0]);
                        } catch (Exception e) {
                            e = e;
                            uriInsert = null;
                            Log.e("Storage", "failed to add gif to media store", e);
                            Log.d("Storage", N2.d(uriInsert, "Current gif URI: "), new Object[0]);
                        } catch (Throwable th2) {
                            th = th2;
                            i10 = 0;
                            uriInsert = null;
                            Log.d("Storage", N2.d(uriInsert, "Current gif URI: "), new Object[i10]);
                            throw th;
                        }
                    } else {
                        uriInsert = application.getContentResolver().insert(C.i(application, str2, false), contentValues);
                        Log.d("Storage", "save path != record path, insert it, result uri = " + uriInsert, new Object[0]);
                    }
                    application.getContentResolver().notifyChange(uriInsert, null);
                    Log.d("Storage", "addGifToMediaStore: insert gif cost: " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms", new Object[0]);
                    Log.d("Storage", N2.d(uriInsert, "Current gif URI: "), new Object[0]);
                } catch (Exception e2) {
                    e = e2;
                }
            } catch (Throwable th3) {
                th = th3;
                i10 = 0;
                Log.d("Storage", N2.d(uriInsert, "Current gif URI: "), new Object[i10]);
                throw th;
            }
        } catch (Exception e4) {
            e = e4;
            uriInsert = null;
        } catch (Throwable th4) {
            th = th4;
            uriInsert = null;
            i10 = 0;
            Log.d("Storage", N2.d(uriInsert, "Current gif URI: "), new Object[i10]);
            throw th;
        }
        this.f23493c = uriInsert;
        Log.d("GifSaveRequest", "save gif: media has been stored, Uri: " + this.f23493c + ", has thumbnail: " + zM, new Object[0]);
        if (this.f23493c != null) {
            boolean zU = C.u(str2);
            boolean zEquals = C.f23450a.equals(C.e);
            if (zU && zEquals) {
                Log.w("GifSaveRequest", "save video: sd card was ejected", new Object[0]);
                if (zM) {
                    ((j) this.b).t();
                }
            } else {
                if (zM) {
                    W3 w3E = W3.e(this.f23492a, this.f23493c);
                    if (w3E != null) {
                        w3E.e = true;
                        ((j) this.b).u(w3E, true);
                    } else {
                        ((j) this.b).t();
                    }
                }
                ((j) this.b).o(2, this.f23493c, this.f23551x, false, false);
                C.y(this.f23552y, -1L, -1L, 0L, this.f23492a, this.f23502n, this.f23549u, false, false);
            }
        } else if (zM) {
        }
        C.g(this.f23492a);
        Log.d("GifSaveRequest", "save gif: end", new Object[0]);
    }

    @Override // l4.t
    public final int getSize() {
        return 0;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        d();
        Log.d("GifSaveRequest", "onFinish: runnable process finished", new Object[0]);
        LogK.i("GifSaveRequest", "image save onFinish");
        ((j) this.b).q(0);
    }
}
