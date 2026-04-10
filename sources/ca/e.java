package ca;

import android.hardware.camera2.CameraDevice;
import com.android.camera.description.DescriptionActivity;
import com.android.camera.log.LogU;
import miuix.appcompat.app.ActionBar;
import r0.C3208a;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11755a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f11756c;
    public final /* synthetic */ Object d;

    public /* synthetic */ e(Object obj, int i10, int i11, Object obj2) {
        this.f11755a = i11;
        this.f11756c = obj;
        this.d = obj2;
        this.b = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.b;
        Object obj = this.d;
        Object obj2 = this.f11756c;
        switch (this.f11755a) {
            case 0:
                ((f) obj2).f11757a.b((CameraDevice) obj, i10);
                break;
            default:
                C3208a c3208a = (C3208a) obj2;
                c3208a.getClass();
                int i11 = DescriptionActivity.f12851i;
                DescriptionActivity descriptionActivity = c3208a.f27797c;
                descriptionActivity.Li((ActionBar) obj, i10, true);
                descriptionActivity.f12852f = i10;
                StringBuilder sbG = Mf.f.g(i10, "tab ", " is selected, mode is ");
                sbG.append(descriptionActivity.e.get(i10));
                LogU.i("DescriptionActivity", sbG.toString());
                break;
        }
    }
}
