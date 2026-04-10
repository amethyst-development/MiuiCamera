package ca;

import android.hardware.camera2.CameraManager;
import android.os.Handler;
import ca.HandlerThreadC1434a;
import com.android.camera.log.Log;
import com.xiaomi.camera.basic.Global;
import da.AbstractC2233c;
import da.C2234d;
import io.reactivex.Scheduler;
import io.reactivex.android.schedulers.AndroidSchedulers;

/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f11753c = new a();
    public static final Scheduler d = AndroidSchedulers.from(d().f11754a.getLooper());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Handler f11754a;
    public final HandlerThreadC1434a b;

    public class a extends Wb.d<d> {
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // Wb.d
        public final d a() {
            return new d();
        }
    }

    public d() {
        HandlerThreadC1434a handlerThreadC1434a = new HandlerThreadC1434a();
        this.b = handlerThreadC1434a;
        handlerThreadC1434a.start();
        handlerThreadC1434a.f11746a.f11751a = (CameraManager) Global.getApplication().getSystemService("camera");
        this.f11754a = new Handler(handlerThreadC1434a.getLooper(), new b());
    }

    public static <T> void a(int i10, AbstractC2233c<T> abstractC2233c) {
        Handler handler = d().f11754a;
        handler.sendMessage(handler.obtainMessage(i10, abstractC2233c));
    }

    public static void b(String... strArr) {
        Log.d("CameraService", "closeCamera addCameraCallable", new Object[0]);
        a(1, new C2234d(strArr));
    }

    public static HandlerThreadC1434a.b c() {
        return d().b.f11746a;
    }

    public static d d() {
        return f11753c.b();
    }
}
