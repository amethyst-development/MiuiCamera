package B;

import A.C0589l2;
import C.c;
import Wb.f;
import android.content.ContentProviderClient;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.DeadObjectException;
import com.android.camera.log.Log;
import com.miui.misight.mievent.MiSight;
import com.xiaomi.camera.basic.Global;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    public static final String e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f1031a;
    public C.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ExecutorService f1032c;
    public volatile boolean d;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f1033a;
        public final int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f1034c;
        public final int d;

        public a(long j10, int i10, int i11, int i12) {
            this.f1033a = j10;
            this.b = i10;
            this.f1034c = i11;
            this.d = i12;
        }

        @Override // java.lang.Runnable
        public final void run() {
            int i10 = this.f1034c;
            long j10 = this.f1033a;
            int i11 = this.b;
            switch (i11) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                case 10:
                case 11:
                case 12:
                    b bVar = b.this;
                    bVar.f1031a.getClass();
                    ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = null;
                    try {
                        Log.i("SimpleCounter", "call maintenancemode provider to record event " + i11, new Object[0]);
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("ROM_VERSION", C.a.f1299a + "#" + Global.getVersionName());
                        contentValues.put("ERROR_ID", Integer.valueOf(i11));
                        contentValues.put("DATE_TIME", Ti.b.g(j10));
                        contentValues.put("CAMERA_ID", Integer.valueOf(i10));
                        ContentResolver contentResolver = Global.getApplication().getContentResolver();
                        Uri uri = C.a.b;
                        contentProviderClientAcquireUnstableContentProviderClient = contentResolver.acquireUnstableContentProviderClient(uri);
                        if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                            contentProviderClientAcquireUnstableContentProviderClient.insert(uri, contentValues);
                            contentProviderClientAcquireUnstableContentProviderClient.close();
                        }
                        Log.i("SimpleCounter", "maintenancemode provider done with event " + i11, new Object[0]);
                    } catch (DeadObjectException e) {
                        Log.i("SimpleCounter", "maintenancemode provider is dead", new Object[0]);
                        if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                            contentProviderClientAcquireUnstableContentProviderClient.close();
                        }
                        Log.w("SimpleCounter", e);
                    } catch (Exception e2) {
                        Log.w("SimpleCounter", e2);
                    }
                    bVar.b.getClass();
                    int i12 = i11 + 920010000;
                    StringBuilder sbB = C0589l2.b(i12, i10, "DFS log: event id:", " cameraId:", " timeStamp:");
                    sbB.append(j10);
                    sbB.append(" appModule:");
                    int i13 = this.d;
                    sbB.append(i13);
                    Log.d("DfsCounter", sbB.toString(), new Object[0]);
                    I8.a aVar = new I8.a();
                    JSONObject jSONObject = new JSONObject();
                    aVar.b = jSONObject;
                    aVar.f3733a = i12;
                    System.currentTimeMillis();
                    aVar.a("FuseId", String.valueOf(f.e("fuseID", 0)));
                    try {
                        jSONObject.put("RoleId", i10);
                    } catch (JSONException e4) {
                        I8.a.b(e4);
                    }
                    aVar.a("TimeStamp", String.valueOf(j10));
                    aVar.a("AppMoudle", String.valueOf(i13));
                    aVar.a("AppName", "com.android.camera");
                    MiSight.a(aVar);
                    break;
                default:
                    Log.d("AftersalesManager", "could not count this event", new Object[0]);
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: B.b$b, reason: collision with other inner class name */
    public static class C0005b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f1035a;

        static {
            PackageInfo packageInfo;
            b bVar = new b();
            try {
                packageInfo = Global.getApplication().getPackageManager().getPackageInfo(b.e, 0);
            } catch (PackageManager.NameNotFoundException unused) {
                Log.w("AftersalesManager", "checkSelf: could not get packageManager of maintenance mode", new Object[0]);
                packageInfo = null;
            } catch (NoSuchMethodError unused2) {
                Log.w("AftersalesManager", "checkSelf: get packageManager of maintenance mode error", new Object[0]);
                packageInfo = null;
            }
            if (Build.VERSION.SDK_INT < 34 ? packageInfo == null || packageInfo.getLongVersionCode() < 2 : packageInfo == null) {
                bVar.d = false;
            } else if (!bVar.d) {
                bVar.f1032c = Executors.newSingleThreadExecutor(new B.a());
                bVar.f1031a = new c();
                bVar.b = new C.b();
                bVar.d = true;
            }
            f1035a = bVar;
        }
    }

    static {
        e = Build.VERSION.SDK_INT >= 34 ? "com.miui.securitycore" : "com.miui.maintenancemode";
    }

    public final void a(int i10, int i11, int i12, long j10) {
        if (this.d) {
            this.f1032c.execute(new a(j10, i10, i11, i12));
        } else {
            Log.d("AftersalesManager", "aftersales record not enable in this device", new Object[0]);
        }
    }
}
