package W;

import A.N2;
import A3.C0741x1;
import Bg.t;
import O1.C0969c;
import S3.g;
import V3.B;
import V3.InterfaceC1087o0;
import V3.InterfaceC1108z0;
import V3.L0;
import Wb.f;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import b0.E0;
import b6.C1353b;
import com.android.camera.Camera;
import com.android.camera.R;
import com.android.camera.data.data.o;
import com.android.camera.effect.EffectController;
import com.android.camera.fragment.dialog.AutoHibernationFragment;
import com.android.camera.fragment.dialog.AutoHibernationFragmentV2;
import com.android.camera.fragment.dialog.CameraExitHintDialogFragment;
import com.android.camera.log.Log;
import com.android.camera.log.LogC;
import com.android.camera.module.BaseModule;
import com.android.camera.module.K;
import com.android.camera.module.L;
import com.android.camera.ui.e0;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import e0.p;
import ka.C2844b;
import kotlin.jvm.internal.l;
import s0.C3294f;
import s3.C3305a;
import s3.C3308d;
import s4.i;
import w7.C3593b;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Q.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f9467a = new a();

    @Override // Q.a
    public final void F4(e0 e0Var) {
        EffectController.q().S(e0Var);
    }

    @Override // Q.a
    public final void M9() {
        EffectController.q().getClass();
    }

    @Override // Q.a
    public final i Pd(BaseModule camera2Module) {
        l.f(camera2Module, "camera2Module");
        return new i(camera2Module);
    }

    @Override // Q.a
    public final boolean Xa(BaseModule camera2Module) {
        p pVar;
        l.f(camera2Module, "camera2Module");
        if (camera2Module.isVideoCastIntent()) {
            K moduleCallback = camera2Module.getModuleCallback();
            l.e(moduleCallback, "getModuleCallback(...)");
            FragmentActivity activity = camera2Module.getActivity();
            if (activity != null && !activity.isFinishing()) {
                moduleCallback.mf("VideoCastExitDialogFragment");
                return true;
            }
        }
        int moduleIndex = camera2Module.getModuleIndex();
        InterfaceC1108z0 interfaceC1108z0A = InterfaceC1108z0.a();
        if (interfaceC1108z0A == null) {
            return false;
        }
        if (moduleIndex == 229) {
            B.impl().ifPresent(new C0741x1(new t(2), 11));
            G4.a.f("attr_street_style", "normal", "slider", "top_bar");
            return true;
        }
        if (camera2Module.isCaptureIntent() || ((pVar = (p) Z.a.f().v(p.class)) != null && pVar.v(moduleIndex))) {
            return false;
        }
        interfaceC1108z0A.Ih();
        return true;
    }

    @Override // Q.a
    public final boolean Y3(BaseModule camera2Module) {
        l.f(camera2Module, "camera2Module");
        if (((Boolean) InterfaceC1087o0.impl().map(new C0969c(new Eg.B(3), 2)).orElse(Boolean.FALSE)).booleanValue()) {
            LogC.v("BaseModule", "needBypassData: focus view visible", new Object[0]);
            return false;
        }
        if (camera2Module.getCameraManager().D() == 3) {
            LogC.v("BaseModule", "needBypassData: shot in progress", new Object[0]);
            return false;
        }
        int moduleIndex = camera2Module.getModuleIndex();
        if (L.o(moduleIndex)) {
            E0 e02 = (E0) Z.a.a().v(E0.class);
            String componentValue = e02 != null ? e02.getComponentValue(moduleIndex) : null;
            if (!l.a(componentValue, "1000") && !l.a(componentValue, "-1")) {
                LogC.v("BaseModule", N2.g("needBypassData: manual module, non-autofocus, value: ", componentValue), new Object[0]);
                return false;
            }
        }
        IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(f.a("camera.key.debug.showAfGridView"));
        return true;
    }

    @Override // Q.a
    public final void clear() {
        C2844b.a.f23291a.a();
        C1353b.a.f11365a.f11356f.clear();
    }

    @Override // Q.a
    public final C3308d l2(BaseModule camera2Module) {
        l.f(camera2Module, "camera2Module");
        return new C3308d(camera2Module);
    }

    @Override // Q.a
    public final void me(BaseModule camera2Module) {
        AutoHibernationFragment autoHibernationFragment;
        String str;
        FragmentManager supportFragmentManager;
        FragmentTransaction fragmentTransactionBeginTransaction;
        FragmentTransaction fragmentTransactionAdd;
        L0 l0A;
        l.f(camera2Module, "camera2Module");
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        if (c3593b.e.f4() && (l0A = L0.a()) != null) {
            l0A.y3();
        }
        int moduleIndex = camera2Module.getModuleIndex();
        int i10 = C3294f.z() ? 0 : ((C3305a) camera2Module.getAppStateMgr()).f28147c;
        if (c3593b.e.u1()) {
            autoHibernationFragment = new AutoHibernationFragmentV2();
            str = "AutoHibernationFragmentV2";
        } else {
            autoHibernationFragment = new AutoHibernationFragment();
            str = "AutoHibernation";
        }
        autoHibernationFragment.registerProtocol();
        autoHibernationFragment.f13956Y = moduleIndex;
        autoHibernationFragment.f13975w = i10;
        autoHibernationFragment.f13976x = 360 - i10;
        Log.d("AutoHibernation", "initOrientation " + autoHibernationFragment.f13975w + ", " + C3294f.f(autoHibernationFragment.getActivity()), new Object[0]);
        autoHibernationFragment.setStyle(2, R.style.hb_);
        FragmentActivity activity = camera2Module.getActivity();
        Camera camera = activity instanceof Camera ? (Camera) activity : null;
        if (camera == null || (supportFragmentManager = camera.getSupportFragmentManager()) == null || (fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction()) == null || (fragmentTransactionAdd = fragmentTransactionBeginTransaction.add(autoHibernationFragment, str)) == null) {
            return;
        }
        fragmentTransactionAdd.commitAllowingStateLoss();
    }

    @Override // S3.a
    public final void registerProtocol() {
        g.a.f8386a.f8385c.put(Q.a.class, this);
    }

    @Override // Q.a
    public final void se(BaseModule camera2Module) {
        l.f(camera2Module, "camera2Module");
        FragmentActivity activity = camera2Module.getActivity();
        if (activity != null) {
            FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
            l.e(supportFragmentManager, "getSupportFragmentManager(...)");
            CameraExitHintDialogFragment.Db(supportFragmentManager, o.E0() > 1 ? 2 : 1, !camera2Module.getCameraManager().z());
        }
    }

    @Override // S3.a
    public final void unRegisterProtocol() {
    }
}
