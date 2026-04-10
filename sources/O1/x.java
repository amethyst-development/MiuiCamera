package O1;

import A.K;
import A.M;
import Hf.C0873d;
import P5.G;
import ag.C1195b;
import b0.C1289b0;
import com.android.camera.features.mode.street.ui.FragmentStreet;
import com.android.camera.fragment.BaseFragment;
import com.android.camera.log.LogK;
import com.google.android.exoplayer2.DefaultLoadControl;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.xiaomi.camera.base.ui.fragments.BaseFragmentV2;
import java.util.Locale;
import ng.C3057h;
import ng.InterfaceC3058i;
import q2.InterfaceC3174b;

/* JADX INFO: loaded from: classes2.dex */
public final class x implements InterfaceC3174b, InterfaceC3058i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f5962a;
    public final Object b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public x(String str) {
        int iE = Wb.f.e("camera.rcs.video-bitrate", DefaultLoadControl.DEFAULT_BUFFER_FOR_PLAYBACK_MS);
        int iE2 = Wb.f.e("camera.rcs.video-fps", 30);
        int iE3 = Wb.f.e("camera.rcs.video-width", 720);
        int iE4 = Wb.f.e("camera.rcs.video-height", 1280);
        Locale locale = Locale.US;
        StringBuilder sbH = M.h("rtsp://", str, ":8086?h264=", iE, "-");
        androidx.concurrent.futures.a.h(sbH, iE2, "-", iE3, "-");
        sbH.append(iE4);
        this.f5962a = sbH.toString();
        this.b = str;
    }

    @Override // ng.InterfaceC3058i
    public C3057h a(C1195b classId) {
        kotlin.jvm.internal.l.f(classId, "classId");
        Tf.k kVar = (Tf.k) this.b;
        Tf.r rVarA = Tf.q.a((Gf.e) this.f5962a, classId, Ag.c.y(kVar.c().f26855c));
        if (rVarA == null) {
            return null;
        }
        C0873d.a(((Gf.d) rVarA).f3151a).equals(classId);
        return kVar.f(rVarA);
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera.features.mode.street.ui.FragmentStreet.wc(com.android.camera.features.mode.street.ui.FragmentStreet):java.lang.String */
    @Override // q2.InterfaceC3174b
    public void b(int i10, String str) {
        FragmentStreet fragmentStreet = (FragmentStreet) this.b;
        LogK.i(((BaseFragmentV2) fragmentStreet).TAG, "onSlideSwitch: " + i10 + " | " + str);
        int i11 = ((BaseFragment) fragmentStreet).mCurrentMode;
        com.android.camera.data.data.c cVar = (com.android.camera.data.data.c) this.f5962a;
        cVar.setComponentValue(i11, str);
        if (fragmentStreet.getBaseModule().isPresent() && fragmentStreet.getBaseModule().get().getCameraManager().r() != null) {
            fragmentStreet.getBaseModule().get().getCameraManager().r().s0(!str.equals(SessionDescription.SUPPORTED_SDP_VERSION));
            boolean z4 = ((C1289b0) cVar).h() && com.android.camera.data.data.o.b0(((BaseFragment) fragmentStreet).mCurrentMode);
            G gN = fragmentStreet.getBaseModule().get().getCameraManager().N();
            gN.c().ifPresent(new K(gN, z4, 1));
        }
        fragmentStreet.ie(str, true);
        G4.a.c(225, "attr_focus_distance", ((C1289b0) Z.a.a().v(C1289b0.class)).getComponentValue(((BaseFragment) fragmentStreet).mCurrentMode));
    }

    @Override // q2.InterfaceC3174b
    public boolean s() {
        return !Z3.a.b();
    }

    public x(Gf.e eVar, Tf.k kVar) {
        this.f5962a = eVar;
        this.b = kVar;
    }

    public x(FragmentStreet fragmentStreet, com.android.camera.data.data.c cVar) {
        this.b = fragmentStreet;
        this.f5962a = cVar;
    }
}
