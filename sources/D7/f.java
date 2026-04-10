package D7;

import D7.g;
import I2.C0886c;
import V3.InterfaceC1074i;
import com.android.camera.R;
import com.android.camera.fragment.modeselector.menu.FragmentBottomMenuBase;
import com.android.camera.module.VideoModule;
import com.android.camera2.compat.theme.custom.mm.top.C1630q0;
import com.android.camera2.compat.theme.custom.mm.top.C1635t0;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;
import com.android.camera2.compat.theme.custom.mm.top.editor.TopEditorHelperKt;
import com.xiaomi.camera.rx.CameraSchedulers;
import f0.Y;
import io.reactivex.Observable;
import java.util.function.Function;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class f implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1889a;
    public final /* synthetic */ Object b;

    public /* synthetic */ f(Object obj, int i10) {
        this.f1889a = i10;
        this.b = obj;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f1889a) {
            case 0:
                g.a.C0020a tmp0 = (g.a.C0020a) this.b;
                l.f(tmp0, "$tmp0");
                return tmp0.invoke(obj);
            case 1:
                H0.f fVar = (H0.f) this.b;
                fVar.getClass();
                return Observable.create(new H0.e(fVar, (H0.a) obj)).subscribeOn(CameraSchedulers.sCameraWorkScheduler);
            case 2:
                return ((VideoModule) this.b).lambda$isZoomSegmentEnabled$56((Y) obj);
            case 3:
                return TopConfigItemUtil.getTimerBurstItemBuilder$lambda$422$lambda$419((C1630q0) this.b, obj);
            case 4:
                return TopConfigItemUtil.getTimerBurstItemBuilder$lambda$416$lambda$415((C1635t0) this.b, obj);
            case 5:
                return TopEditorHelperKt.initConfigItem$lambda$1((C0886c) this.b, obj);
            default:
                FragmentBottomMenuBase fragmentBottomMenuBase = (FragmentBottomMenuBase) this.b;
                fragmentBottomMenuBase.getClass();
                return Integer.valueOf(((InterfaceC1074i) obj).getHeight() - fragmentBottomMenuBase.getResources().getDimensionPixelSize(R.dimen.dhw));
        }
    }
}
