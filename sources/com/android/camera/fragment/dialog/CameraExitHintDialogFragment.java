package com.android.camera.fragment.dialog;

import A.N2;
import A.O;
import F3.f;
import Ib.i;
import Xb.C1119i;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.os.Bundle;
import android.provider.Settings;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.android.camera.Camera;
import com.android.camera.R;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.mivi.MIVICaptureManager;
import e0.q;
import ia.C2767a;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import j6.C2797b;
import s0.C3290b;
import ub.C3414a;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public class CameraExitHintDialogFragment extends BaseDialogFragment implements Observer<Long> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f13999i;
    public TextView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C1119i f14001c;
    public boolean d;
    public boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ViewGroup f14002f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f14004h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f14000a = 1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f14003g = 2;

    static {
        f13999i = L3.b.c() ? 10 : 3;
    }

    public static void Db(FragmentManager fragmentManager, int i10, boolean z4) {
        CameraExitHintDialogFragment cameraExitHintDialogFragment = new CameraExitHintDialogFragment();
        cameraExitHintDialogFragment.f14000a = i10;
        cameraExitHintDialogFragment.d = true;
        cameraExitHintDialogFragment.e = z4;
        cameraExitHintDialogFragment.setStyle(2, R.style.h4v);
        Log.d("CameraExitHint", "showErrorScreen, fragment: " + cameraExitHintDialogFragment, new Object[0]);
        fragmentManager.beginTransaction().add(cameraExitHintDialogFragment, "CameraExitHint").commitAllowingStateLoss();
    }

    @JacocoForceIgnore
    public static void Ma(boolean z4, boolean z7) {
        i iVarA = i.a.a("key_camera_exception");
        iVarA.c("camera_error_dialog_show", "attr_feature_name");
        iVarA.d();
        if (C2797b.f22996l && !z7 && C3594c.f29864j && !C2797b.f22986c && C3414a.a(z4)) {
            i iVarA2 = i.a.a("key_camera_exception");
            iVarA2.c("camera_broadcast_kill_service", "attr_feature_name");
            iVarA2.d();
        }
    }

    @JacocoForceIgnore
    public static void hb(FragmentActivity fragmentActivity) {
        C2767a.b();
        Z.a.f().f21567l.clear();
        f.T().reset();
        fragmentActivity.finish();
    }

    public final boolean Cb() {
        boolean z4 = this.e;
        if (!z4) {
            String strB = Wb.f.b("persist.vendor.camera.provider.restart.time", SessionDescription.SUPPORTED_SDP_VERSION);
            Log.d("CameraExitHint", N2.g("providerRestartTime ", strB), new Object[0]);
            long j10 = Long.parseLong(strB);
            boolean z7 = System.currentTimeMillis() - (1000 * j10) <= 5000;
            boolean zIsMIVIBinderDied = MIVICaptureManager.isMIVIBinderDied();
            if (z7 || (zIsMIVIBinderDied && j10 > 0)) {
                z4 = true;
            }
        }
        Log.d("CameraExitHint", O.b("shouldDisableKillProvider=", z4), new Object[0]);
        return z4;
    }

    @Override // com.android.camera.fragment.dialog.BaseDialogFragment
    public final int getBgColor() {
        if (this.f14004h) {
            return 0;
        }
        return getContext().getColor(R.color.alpha60_black);
    }

    @Override // io.reactivex.Observer
    public final void onComplete() {
        tb(true);
    }

    @Override // com.android.camera.fragment.dialog.BaseDialogFragment, androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(@NonNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
        Rect rectP = C3290b.p(0);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f14002f.getLayoutParams();
        marginLayoutParams.width = rectP.width();
        marginLayoutParams.height = rectP.height();
        marginLayoutParams.leftMargin = rectP.left;
        marginLayoutParams.topMargin = rectP.top;
        q qVarF = Z.a.f();
        if (qVarF.B(qVarF.f21573r) == 229) {
            this.f14002f.setRotation(90.0f);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.e_y, viewGroup, false);
        this.f14002f = (ViewGroup) viewInflate.findViewById(R.id.camera_hint_text_layout);
        Rect rectP = C3290b.p(C3290b.Y() ? 0 : 4);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f14002f.getLayoutParams();
        marginLayoutParams.width = rectP.width();
        marginLayoutParams.height = rectP.height();
        marginLayoutParams.leftMargin = rectP.left;
        marginLayoutParams.topMargin = rectP.top;
        q qVarF = Z.a.f();
        if (qVarF.B(qVarF.f21573r) == 229) {
            this.f14002f.setRotation(90.0f);
        }
        this.b = (TextView) viewInflate.findViewById(R.id.camera_hint_text);
        if (C3594c.d && !C2797b.f22994j) {
            String strB = Wb.f.b("persist.vendor.camera.provider.restart.time", SessionDescription.SUPPORTED_SDP_VERSION);
            long j10 = Long.parseLong(strB);
            Log.d("CameraExitHint", N2.g("stable providerRestartTime=", strB), new Object[0]);
            this.f14004h = j10 > 0;
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.e.getClass();
            this.f14003g = 2;
        }
        if (!this.f14004h) {
            boolean z7 = Settings.System.getInt(Global.getApplication().getContentResolver(), "satellite_state", 0) != 0;
            Log.d("CameraExitHint", O.b("satelliteOn=", z7), new Object[0]);
            if (z7) {
                this.f14004h = true;
                this.f14003g = 2;
            }
        }
        int i10 = this.f14000a;
        int i11 = f13999i;
        if (i10 != 1) {
            if (i10 == 2 && this.f14004h) {
                vb(1);
            } else {
                vb(i11);
            }
        } else if (this.f14004h) {
            Log.e("CameraExitHint", "camera auto recover start", new Object[0]);
            vb(this.f14003g);
        } else {
            vb(i11);
        }
        return viewInflate;
    }

    @Override // io.reactivex.Observer
    public final void onError(Throwable th2) {
        tb(false);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // io.reactivex.Observer
    public final void onNext(Long l8) {
        Long l10 = l8;
        if (isAdded()) {
            vb(l10.intValue());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        Log.d("CameraExitHint", "onPause, mCameraTimer: " + this.f14001c, new Object[0]);
        C1119i c1119i = this.f14001c;
        if (c1119i != null) {
            c1119i.a();
        }
        tb(false);
    }

    @Override // io.reactivex.Observer
    public final void onSubscribe(Disposable disposable) {
    }

    @Override // com.android.camera.fragment.dialog.BaseDialogFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        FragmentActivity activity = getActivity();
        if (activity == null || activity.isFinishing()) {
            return;
        }
        int i10 = this.f14000a;
        if (i10 == 2) {
            boolean zCb = Cb();
            if (this.f14004h) {
                Log.e("CameraExitHint", "camera auto recover fail", new Object[0]);
                Ma(this.d, zCb);
            } else {
                Ma(this.d, zCb);
            }
        } else if (i10 != 3 && i10 != 4) {
            Ma(this.d, Cb());
        }
        C1119i c1119i = new C1119i();
        this.f14001c = c1119i;
        int i11 = this.f14000a;
        int i12 = f13999i;
        if (i11 != 1) {
            if (i11 == 2 && this.f14004h) {
                c1119i.f10121c = 1;
                c1119i.e = 1;
            } else {
                c1119i.f10121c = i12;
                c1119i.e = 1;
            }
        } else if (this.f14004h) {
            c1119i.f10121c = this.f14003g;
            c1119i.e = 1;
        } else {
            c1119i.f10121c = i12;
            c1119i.e = 1;
        }
        c1119i.b(this);
    }

    public final void tb(boolean z4) {
        int i10;
        FragmentActivity activity = getActivity();
        if (activity == null || activity.isFinishing() || (i10 = this.f14000a) == -1) {
            return;
        }
        if (i10 != 1) {
            if (i10 == 2) {
                hb(activity);
                return;
            } else {
                if (i10 == 3 || i10 == 4) {
                    getActivity().finish();
                    return;
                }
                return;
            }
        }
        if (!this.f14004h) {
            hb(activity);
            return;
        }
        if (!z4) {
            hb(activity);
            return;
        }
        this.f14000a = -1;
        dismissAllowingStateLoss();
        Z.a.f().f21568m = false;
        ((Camera) activity).na();
    }

    public final void vb(int i10) {
        if (i10 == 0) {
            return;
        }
        int i11 = this.f14000a;
        int i12 = i11 != 3 ? i11 != 4 ? this.f14004h ? 0 : R.plurals.eov : R.plurals.eox : R.plurals.eow;
        if (i12 == 0) {
            this.b.setVisibility(8);
            return;
        }
        this.b.setText(Html.fromHtml(getResources().getQuantityString(i12, i10, Integer.valueOf(i10)), 63));
        TextView textView = this.b;
        textView.setContentDescription(textView.getText().toString());
    }
}
