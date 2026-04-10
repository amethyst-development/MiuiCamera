package Z0;

import android.annotation.SuppressLint;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.Trace;
import com.android.camera.log.Log;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.mivi.AidlBGServiceClient;
import com.xiaomi.camera.mivi.MIVIParallelService;
import com.xiaomi.camera.mivi.PostProcServiceClient;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicInteger;
import w7.C3593b;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicInteger f10403a = new AtomicInteger(0);
    public volatile boolean b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f10404c = new a();

    public class a implements ServiceConnection {
        public a() {
        }

        public final void a() {
            b bVar = b.this;
            if (bVar.f10403a.getAndIncrement() < 3) {
                Log.i("MIVIServiceConnector", "onServiceDisconnected: retry to connect service retry-count > " + bVar.f10403a, new Object[0]);
                bVar.a(Global.getApplication());
            }
        }

        @Override // android.content.ServiceConnection
        public final void onBindingDied(ComponentName componentName) {
            Log.d("MIVIServiceConnector", "onBindingDied: " + componentName, new Object[0]);
        }

        @Override // android.content.ServiceConnection
        public final void onNullBinding(ComponentName componentName) {
            Log.d("MIVIServiceConnector", "onServiceConnected: " + componentName, new Object[0]);
            if (MIVIParallelService.class.getName().equals(componentName.getClassName())) {
                Log.d("MIVIServiceConnector", "onServiceConnected: is relevant and connected success", new Object[0]);
                b.this.b = true;
            } else {
                Log.i("MIVIServiceConnector", "onServiceConnected: but is not relevant and reconnect again", new Object[0]);
                b.this.b = false;
                a();
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            Log.d("MIVIServiceConnector", "onServiceConnected: " + componentName + ", binder = " + iBinder, new Object[0]);
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            Log.d("MIVIServiceConnector", "onServiceDisconnected", new Object[0]);
            if (MIVIParallelService.class.getName().equals(componentName.getClassName())) {
                b.this.b = false;
                a();
                return;
            }
            Locale locale = Locale.ENGLISH;
            Log.d("MIVIServiceConnector", "onServiceDisconnected: " + componentName + " is not relevant", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: Z0.b$b, reason: collision with other inner class name */
    public static class C0156b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f10406a = new b();
    }

    @SuppressLint({"WrongConstant"})
    public final void a(Context context) {
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        c3593b.getClass();
        if (C3593b.x0()) {
            PostProcServiceClient.getInstance().startServiceIfNeed();
        }
        if (c3593b.e.N2()) {
            Log.d("MIVIServiceConnector", "startServiceIfNeed: start aidl service", new Object[0]);
            AidlBGServiceClient.getInstance().startServiceIfNeed();
        } else {
            if (this.b) {
                Log.d("MIVIServiceConnector", "startServiceIfNeed: already start!", new Object[0]);
                return;
            }
            Trace.beginSection("startMiviService");
            Log.d("MIVIServiceConnector", "startService: bind MIVIParallelService(hidl) start!", new Object[0]);
            context.bindService(new Intent(context, (Class<?>) MIVIParallelService.class), this.f10404c, 67108929);
            Trace.endSection();
        }
    }
}
