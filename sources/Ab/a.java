package Ab;

import A.N;
import F3.k;
import F3.m;
import L3.l;
import android.hardware.camera2.CameraDevice;
import androidx.annotation.NonNull;
import com.android.camera.log.Log;
import com.xiaomi.camera.rx.CameraSchedulers;
import da.C2235e;
import da.InterfaceC2231a;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import org.apache.poi.hssf.record.UnknownRecord;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends Single<m> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f898a;
    public final String[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f899c;

    /* JADX INFO: renamed from: Ab.a$a, reason: collision with other inner class name */
    public static final class C0001a extends f implements InterfaceC2231a<Void> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f900c;
        public final SingleObserver<? super m> d;

        public C0001a(String str, SingleObserver singleObserver) {
            super(ca.d.d().f11754a);
            this.f900c = str;
            this.d = singleObserver;
        }

        @Override // da.InterfaceC2231a
        public final void a() {
            this.d.onSuccess(new m(231, null));
        }

        public final void b(@NonNull CameraDevice cameraDevice, int i10) {
            Log.d("CameraOpenObservable", "onError: cid = " + this.f900c + ", listener = " + hashCode(), new Object[0]);
            k.c().getClass();
            CameraSchedulers.assertCameraSetupThread();
            Log.i("Camera2OpenManager", "onClosed: cid = " + cameraDevice.getId() + ", errno = " + i10, new Object[0]);
            L3.a aVar = i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 4 ? i10 != 5 ? null : L3.a.f4652I0 : L3.a.f4692n0 : L3.a.f4651H0 : L3.a.f4650G0 : L3.a.f4649F0;
            if (aVar != null) {
                l.g().a(aVar, 2000L, new String[0]);
            }
            if (this.f901a.get()) {
                return;
            }
            this.d.onSuccess(new m(i10 != 3 ? (i10 == 4 || i10 == 5) ? UnknownRecord.PHONETICPR_00EF : 230 : 227, null));
        }
    }

    public a(String str, String[] strArr, boolean z4) {
        this.f898a = str;
        this.b = strArr;
        this.f899c = z4;
    }

    @Override // io.reactivex.Single
    public final void subscribeActual(@NonNull SingleObserver<? super m> singleObserver) {
        String str = this.f898a;
        C0001a c0001a = new C0001a(str, singleObserver);
        singleObserver.onSubscribe(c0001a);
        StringBuilder sbJ = N.j("CameraOpenObservable", "subscribeActual: openCamera: cid = " + str + ", listener = " + c0001a.hashCode(), new Object[0], "openCamera addCameraCallable cameraId = ");
        String str2 = this.f898a;
        sbJ.append(str2);
        Log.d("CameraService", sbJ.toString(), new Object[0]);
        ca.d.a(1, new C2235e(str2, c0001a, c0001a, this.f899c, this.b));
    }
}
