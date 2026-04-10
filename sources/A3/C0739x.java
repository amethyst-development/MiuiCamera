package A3;

import V3.InterfaceC1066e;
import V3.InterfaceC1070g;
import android.net.Uri;
import android.view.View;
import com.android.camera.ActivityBase;
import com.android.camera.features.mode.polaroid.ui.FragmentPolaroidReview;
import com.android.camera.fragment.settings.ValueListPreferenceFragment;
import com.android.camera.fragment.watermark.wmSettingV2.custom.WmCustomEditActivity;
import com.android.camera.module.LongExposureModule;
import com.android.camera.module.TimeFreezeModule;
import com.android.camera.module.VideoModule;
import com.android.camera2.compat.theme.custom.mm.top.C1596a0;
import com.android.camera2.compat.theme.custom.mm.top.C1602d0;
import f6.AbstractC2337b;
import f6.InterfaceC2342g;
import java.util.Arrays;
import java.util.function.Consumer;

/* JADX INFO: renamed from: A3.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0739x implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f837a;
    public final /* synthetic */ Object b;

    public /* synthetic */ C0739x(Object obj, int i10) {
        this.f837a = i10;
        this.b = obj;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        AbstractC2337b abstractC2337b;
        switch (this.f837a) {
            case 0:
                com.android.camera.module.J j10 = (com.android.camera.module.J) obj;
                Q0 q02 = (Q0) this.b;
                q02.getClass();
                int moduleIndex = j10.getModuleIndex();
                if (moduleIndex == 185 || moduleIndex == 207 || moduleIndex == 210 || moduleIndex == 213) {
                    q02.d1();
                    return;
                }
                int moduleIndex2 = j10.getModuleIndex();
                if (q02.f565a == null) {
                    return;
                }
                A.X.k(moduleIndex2, "configUseGuide=", "ConfigChangeImpl");
                Ag.a.t(q02.f565a, moduleIndex2);
                return;
            case 1:
                X3.e eVar = (X3.e) obj;
                ((v2) this.b).getClass();
                if (v2.n()) {
                    eVar.A6();
                    return;
                }
                return;
            case 2:
                ((ActivityBase) obj).runOnUiThread((Runnable) this.b);
                return;
            case 3:
                ((C3.a0) this.b).invoke(obj);
                return;
            case 4:
                ((FragmentPolaroidReview) this.b).f13188f = false;
                ((V3.B) obj).i7(181);
                return;
            case 5:
                ((V3.v1) obj).dh(((WmCustomEditActivity) this.b).f15162h);
                return;
            case 6:
                L0.C c6 = (L0.C) obj;
                synchronized (c6) {
                    abstractC2337b = c6.f4498a;
                }
                abstractC2337b.f((InterfaceC2342g) this.b);
                return;
            case 7:
                ((R3.i) this.b).f8150c.getClass();
                ((X3.c) obj).notifySpecifyDataSetChange(O9.f.pref_manual_exposure_title_abbr);
                return;
            case 8:
                InterfaceC1066e interfaceC1066e = (InterfaceC1066e) obj;
                U1.b bVar = (U1.b) this.b;
                bVar.getClass();
                bVar.f8736g = interfaceC1066e.getDuration();
                bVar.f8742m = !interfaceC1066e.shouldDisableStopButton();
                bVar.d = !interfaceC1066e.getAutoFinish();
                bVar.f8737h = interfaceC1066e.getAutoFinish();
                return;
            case 9:
                ((N2.d) this.b).invoke(obj);
                return;
            case 10:
                ((O1.h) this.b).invoke(obj);
                return;
            case 11:
                ((V3.F) obj).U((Uri) this.b);
                return;
            case 12:
                ((LongExposureModule) this.b).lambda$updateAutoHibernationFirstRecordingTime$10((InterfaceC1070g) obj);
                return;
            case 13:
                ((TimeFreezeModule) this.b).lambda$onTimeFreezeClicked$3((V3.A) obj);
                return;
            case 14:
                ((VideoModule) this.b).lambda$updateAutoHibernationFirstRecordingTime$58((InterfaceC1070g) obj);
                return;
            case 15:
                ((V3.e1) obj).onBeautyModeClick((View) this.b);
                return;
            case 16:
                ((C1602d0) this.b).invoke(obj);
                return;
            case 17:
                ((C1596a0) this.b).invoke(obj);
                return;
            case 18:
                ((C3.a0) this.b).invoke(obj);
                return;
            case 19:
                ((C3.a0) this.b).invoke(obj);
                return;
            case 20:
                ((com.android.camera2.compat.theme.custom.mm.top.R0) this.b).invoke(obj);
                return;
            case 21:
                ((O1.h) this.b).invoke(obj);
                return;
            case 22:
                ((O1.h) this.b).invoke(obj);
                return;
            case 23:
                ((C3.a0) this.b).invoke(obj);
                return;
            case 24:
                d2.d dVar = (d2.d) this.b;
                ((V3.L) obj).Df(dVar.e, dVar.f20627f);
                return;
            case 25:
                ((T3.a) obj).e4(((s4.e) this.b).f28226c, false);
                return;
            case 26:
                int i10 = ValueListPreferenceFragment.f14584d0;
                ValueListPreferenceFragment valueListPreferenceFragment = (ValueListPreferenceFragment) this.b;
                valueListPreferenceFragment.getClass();
                ((V3.Z) obj).Og(new H1.d(valueListPreferenceFragment, 18));
                return;
            default:
                ((y2.g) obj).gc(Arrays.toString(((y2.e) this.b).e.toArray()));
                return;
        }
    }
}
