package A;

import P5.AbstractC0984a;
import android.util.Range;
import android.view.View;
import com.android.camera.ActivityBase;
import com.android.camera.module.LongExposureModule;
import com.android.camera2.compat.theme.custom.mm.top.MainTopBar;
import com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase;
import java.util.function.Consumer;

/* JADX INFO: renamed from: A.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0551e implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f286a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f287c;

    public /* synthetic */ C0551e(int i10, Object obj, Object obj2) {
        this.f286a = i10;
        this.b = obj;
        this.f287c = obj2;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        Object obj2 = this.f287c;
        Object obj3 = this.b;
        switch (this.f286a) {
            case 0:
                int i10 = ActivityBase.f11951V0;
                ((com.android.camera.module.J) obj).onLayoutModeChanged((k3.g) obj3, (k3.g) obj2);
                break;
            case 1:
                ((LongExposureModule) obj3).lambda$updateTips$8((V3.e1) obj2, (V3.c1) obj);
                break;
            case 2:
                ((MainTopBar) obj3).lambda$onTimerClick$26((View) obj2, (f0.l0) obj);
                break;
            default:
                ((DualVideoModuleBase) obj3).lambda$updateFpsRange$54((Range) obj2, (AbstractC0984a) obj);
                break;
        }
    }
}
