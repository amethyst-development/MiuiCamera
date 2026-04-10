package com.android.camera.fragment.fastmotion;

import A.C0581k;
import A.C0586l;
import A.C0587l0;
import A.C0607p0;
import A.C0627t1;
import A.C0628t2;
import A.C0635v;
import A.J;
import A.K0;
import A.W2;
import A.X;
import A3.C0665b0;
import A3.C0714o0;
import A3.C0737w0;
import A3.U;
import A3.V;
import E3.b;
import S3.g;
import T.a;
import V1.x;
import V3.B;
import V3.InterfaceC1065d0;
import V3.InterfaceC1098u0;
import V3.N0;
import V3.c1;
import V3.e1;
import V3.j1;
import X3.c;
import Xb.I;
import Y1.d;
import Z.a;
import a2.e;
import a2.i;
import android.annotation.SuppressLint;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.core.view.GravityCompat;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import b0.A0;
import b0.B0;
import b0.C1311m0;
import b0.C1336z0;
import b0.E0;
import b0.F0;
import b0.U0;
import b0.W0;
import b2.f;
import com.android.camera.R;
import com.android.camera.fragment.BasePanelFragment;
import com.android.camera.fragment.beauty.LinearLayoutManagerWrapper;
import com.android.camera.fragment.fastmotion.FragmentFastMotionPro;
import com.android.camera.fragment.manually.adapter.ManuallyConfigAdapter;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import com.android.camera2.compat.theme.MiThemeCompat;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.xiaomi.camera.basic.Global;
import i2.C2751g;
import io.reactivex.Completable;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;
import miuix.appcompat.app.AlertDialog;
import s0.C3290b;
import s0.C3294f;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentFastMotionPro extends BasePanelFragment implements View.OnClickListener, c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public RecyclerView f14156a;
    public ArrayList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ArrayList f14157c;
    public ImageView d;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ManuallyConfigAdapter f14158f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f14159g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public AlertDialog f14160h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public com.android.camera.data.data.c f14161i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f14162j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f14163k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public LinearLayoutManagerWrapper f14164l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ManuallyConfigAdapter.PadItemPadding f14165m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public View f14166n;

    public static void Cf(FragmentFastMotionPro fragmentFastMotionPro, int i10, int i11, boolean z4, ManuallyConfigAdapter manuallyConfigAdapter, com.android.camera.data.data.c cVar, InterfaceC1065d0 interfaceC1065d0) {
        fragmentFastMotionPro.getClass();
        if (!interfaceC1065d0.Wb(7, 16777202)) {
            LogU.i(fragmentFastMotionPro.TAG, "onClick FragmentFastmotionProExtra show");
            InterfaceC1065d0.impl().ifPresent(new i(1));
            manuallyConfigAdapter.d = i11;
        } else if (i10 == i11 && z4) {
            LogU.i(fragmentFastMotionPro.TAG, "onClick FragmentFastmotionProExtra hide");
            manuallyConfigAdapter.d = -1;
            Fh();
        } else {
            LogU.i(fragmentFastMotionPro.TAG, "onClick FragmentFastmotionProExtra reset");
            N0.impl().ifPresent(new b(cVar, 10));
            manuallyConfigAdapter.d = i11;
        }
    }

    public static void Fh() {
        N0.impl().ifPresent(new x(3));
    }

    public static /* synthetic */ void Yf(FragmentFastMotionPro fragmentFastMotionPro, final com.android.camera.data.data.c cVar, final boolean z4, int i10, InterfaceC1065d0 interfaceC1065d0) {
        fragmentFastMotionPro.getClass();
        if (interfaceC1065d0.Wb(7, 16777202)) {
            fragmentFastMotionPro.showOrHideExtra(cVar, cVar.getDisplayTitleString(), false);
            N0.impl().ifPresent(new Consumer() { // from class: b2.d
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    ((N0) obj).onCustomWheelScroll(cVar, z4);
                }
            });
            return;
        }
        if (fragmentFastMotionPro.isAdded()) {
            String componentValue = cVar.getComponentValue(fragmentFastMotionPro.mCurrentMode);
            String componentNextValue = cVar.getComponentNextValue(i10, z4);
            if (componentNextValue == null || componentNextValue.equals(componentValue)) {
                return;
            }
            if (!(cVar instanceof U0)) {
                cVar.setComponentValue(i10, componentNextValue);
                fragmentFastMotionPro.onManuallyDataChanged(cVar, componentValue, componentNextValue, true, fragmentFastMotionPro.mCurrentMode, 8);
                return;
            }
            U0 u02 = (U0) cVar;
            String strValueOf = String.valueOf(u02.g(fragmentFastMotionPro.mCurrentMode));
            if (!componentNextValue.equals(String.valueOf(1))) {
                u02.j(i10, Integer.valueOf(componentNextValue).intValue());
                fragmentFastMotionPro.onManuallyDataChanged(u02, strValueOf, componentNextValue, true, fragmentFastMotionPro.mCurrentMode, 8);
            } else {
                u02.reset(i10);
                u02.setComponentValue(i10, String.valueOf(1));
                fragmentFastMotionPro.onManuallyDataChanged(u02, strValueOf, componentNextValue, false, fragmentFastMotionPro.mCurrentMode, 8);
            }
        }
    }

    public static boolean yh() {
        if (C3290b.U()) {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            if (C3593b.T()) {
                return true;
            }
        }
        return false;
    }

    public final int Eg(int i10) {
        if (i10 == -1) {
            return -1;
        }
        for (int i11 = 0; i11 < this.b.size(); i11++) {
            if (this.b.get(i11) != null && ((com.android.camera.data.data.c) this.b.get(i11)).getDisplayTitleString() == i10) {
                return i11;
            }
        }
        return -1;
    }

    @Override // X3.c
    public final void J3() {
        C1311m0 c1311m0 = (C1311m0) a.a().v(C1311m0.class);
        boolean zD = c1311m0.D();
        int iIntValue = ((Integer) Optional.ofNullable(this.f14156a).map(new C0627t1(12)).map(new U(6)).orElse(-1)).intValue();
        c1311m0.f11301s0 = !zD;
        if (zD || iIntValue != R.string.g5x) {
            return;
        }
        Fh();
    }

    public final void Zh() {
        RecyclerView recyclerView = this.f14156a;
        if (recyclerView == null) {
            return;
        }
        recyclerView.setHasFixedSize(true);
        ((SimpleItemAnimator) this.f14156a.getItemAnimator()).setSupportsChangeAnimations(false);
    }

    public final void ah() {
        ArrayList arrayList = this.f14157c;
        if (arrayList == null) {
            this.f14157c = new ArrayList();
        } else {
            arrayList.clear();
        }
        ArrayList arrayList2 = this.b;
        if (arrayList2 == null) {
            this.b = new ArrayList();
        } else {
            arrayList2.clear();
        }
        getResources().getDimensionPixelSize(R.dimen.d7q);
        W0 w0A = a.a();
        B0 b02 = (B0) a.a().v(B0.class);
        this.b.add(b02);
        this.f14157c.add(new C2751g(b02, getResources().getDimensionPixelSize(R.dimen.d7l)));
        C1311m0 c1311m0 = (C1311m0) w0A.v(C1311m0.class);
        if (c1311m0.f21860f0) {
            int i10 = this.mCurrentMode;
            c1311m0.I(i10, c1311m0.getComponentValue(i10));
            this.b.add(c1311m0);
            this.f14157c.add(new C2751g(c1311m0, getResources().getDimensionPixelSize(R.dimen.d7k)));
            this.d.setVisibility(8);
        } else {
            this.d.setVisibility(0);
        }
        A0 a02 = (A0) w0A.v(A0.class);
        int i11 = this.mCurrentMode;
        a02.o(i11, a02.getComponentValue(i11));
        this.b.add(a02);
        this.f14157c.add(new C2751g(a02, getResources().getDimensionPixelSize(R.dimen.d7u)));
        F0 f02 = (F0) w0A.v(F0.class);
        int i12 = this.mCurrentMode;
        f02.h(i12, f02.getComponentValue(i12));
        this.b.add(f02);
        this.f14157c.add(new C2751g(f02, getResources().getDimensionPixelSize(R.dimen.d7p)));
        U0 u02 = (U0) w0A.v(U0.class);
        int i13 = this.mCurrentMode;
        u02.k(i13, u02.getComponentValue(i13));
        this.b.add(u02);
        this.f14157c.add(new C2751g(u02, getResources().getDimensionPixelSize(R.dimen.d81)));
        E0 e02 = (E0) w0A.v(E0.class);
        int i14 = this.mCurrentMode;
        e02.g(i14, e02.getComponentValue(i14));
        this.b.add(e02);
        this.f14157c.add(new C2751g(e02, getResources().getDimensionPixelSize(R.dimen.d7m)));
        if (this.d.getVisibility() == 0) {
            updateResetView();
            this.e = (C3290b.l() - getResources().getDimensionPixelSize(R.dimen.d7n)) - getResources().getDimensionPixelSize(R.dimen.d7s);
        } else {
            this.e = C3290b.l();
        }
        this.d.setRotation(getDegree());
        ManuallyConfigAdapter.e(this.f14159g, this.f14157c, getDegree(), this.e);
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    public final void configFragmentData(T.b bVar) {
        super.configFragmentData(bVar);
        bVar.a(4, new int[0]);
        bVar.a(6, new int[0]);
        bVar.a(2, new int[0]);
    }

    @Override // com.android.camera.fragment.BasePanelFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final T.a constructConfigItem() {
        a.C0102a c0102a = new a.C0102a();
        c0102a.f8491a = true;
        c0102a.b = true;
        c0102a.f8492c = true;
        c0102a.f8493f = 8;
        c0102a.d = 10;
        return c0102a.a();
    }

    @Override // com.android.camera.fragment.BasePanelFragment
    public final int getBottomMenuInfo() {
        return 229;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public final int getB() {
        return 16777206;
    }

    @Override // com.android.camera.fragment.BasePanelFragment, V3.InterfaceC1074i
    public final int getHeight() {
        return Global.getApplication().getResources().getDimensionPixelSize(R.dimen.bp_) + X.f(R.dimen.dhr);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return R.layout.ebp;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "FragmentFastMotionPro";
    }

    @Override // X3.c
    public final com.android.camera.data.data.c getSelectComponentData() {
        return this.f14161i;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public final void initView(@NonNull View view) {
        super.initView(view);
        this.f14166n = view.findViewById(R.id.manually_frame_layout);
        this.f14159g = I.b(getContext());
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.manually_recycler_view);
        this.f14156a = recyclerView;
        recyclerView.setFocusable(false);
        ImageView imageView = (ImageView) view.findViewById(R.id.manually_parameter_reset);
        this.d = imageView;
        imageView.setTag(-1);
        this.d.setOnClickListener(this);
        if (C0628t2.f402f.d) {
            this.d.postDelayed(new W2(this, 11), 400L);
        }
        this.f14165m = new ManuallyConfigAdapter.PadItemPadding(getContext());
        this.f14162j = getResources().getDimensionPixelSize(R.dimen.cdw);
        getResources().getDimensionPixelSize(R.dimen.cdv);
        LinearLayoutManagerWrapper linearLayoutManagerWrapper = new LinearLayoutManagerWrapper(getContext(), "fastmotion_pro_recycler_view");
        this.f14164l = linearLayoutManagerWrapper;
        linearLayoutManagerWrapper.setOrientation(yh() ? 1 : 0);
        this.f14164l.setReverseLayout(yh());
        this.f14164l.setScrollEnabled(false);
        this.f14156a.setLayoutManager(this.f14164l);
        updateEVState(this.mCurrentMode);
        J3();
        ah();
        ManuallyConfigAdapter manuallyConfigAdapter = MiThemeCompat.getImpl().getOperationManual().getManuallyConfigAdapter(this.mCurrentMode, this, this.f14157c);
        this.f14158f = manuallyConfigAdapter;
        N0.impl().ifPresent(new f(manuallyConfigAdapter, ((Integer) Optional.ofNullable(this.f14156a).map(new V(8)).map(new C0737w0(14)).orElse(-1)).intValue(), 0));
        this.f14158f.getClass();
        this.f14158f.e = yh();
        this.f14156a.setAdapter(this.f14158f);
        this.f14158f.notifyDataSetChanged();
        updateResetView();
        this.f14163k = 1;
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void notifyDataChanged(int i10, int i11) {
        super.notifyDataChanged(i10, i11);
        if (this.f14158f != null) {
            ah();
        }
    }

    @Override // X3.c
    public final void notifySpecifyDataSetChange(int i10) {
        if (i10 == R.string.gl9) {
            updateResetView();
            return;
        }
        if (this.f14156a == null || this.b == null) {
            return;
        }
        final int i11 = 0;
        for (int i12 = 0; i12 < this.b.size(); i12++) {
            if (((com.android.camera.data.data.c) this.b.get(i12)).getDisplayTitleString() == i10) {
                i11 = i12;
            }
        }
        if (i11 < 0 || i11 >= this.b.size()) {
            return;
        }
        this.f14156a.post(new Runnable() { // from class: b2.e
            @Override // java.lang.Runnable
            public final void run() {
                FragmentFastMotionPro fragmentFastMotionPro = this.f11342a;
                if (fragmentFastMotionPro.f14156a.getAdapter() != null) {
                    fragmentFastMotionPro.f14156a.getAdapter().notifyItemChanged(i11);
                }
            }
        });
    }

    @Override // com.android.camera.fragment.BasePanelFragment, V3.Y
    public final boolean onBackEvent(int i10) {
        if (i10 == 3 || i10 == 7) {
            return super.onBackEvent(i10);
        }
        boolean zBooleanValue = ((Boolean) InterfaceC1065d0.impl().map(new C0607p0(18)).orElse(Boolean.FALSE)).booleanValue();
        if (i10 == 4 || !zBooleanValue) {
            return super.onBackEvent(i10);
        }
        Fh();
        return true;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (view.getTag() instanceof Integer) {
            if (this.f14160h != null) {
                return;
            }
            B.impl().ifPresent(new K0(this, 10));
        } else {
            com.android.camera.data.data.c cVar = (com.android.camera.data.data.c) view.getTag();
            if (zh(cVar)) {
                showOrHideExtra(cVar, cVar.getDisplayTitleString(), true);
            }
        }
    }

    @Override // X3.c
    @JacocoIgnore(ignore = false, key = "isSupportMiHandle", type = 0)
    public final boolean onCustomWheelScroll(final com.android.camera.data.data.c cVar, boolean z4, final boolean z7, final int i10, int i11) {
        if (cVar == null) {
            int iIntValue = ((Integer) Optional.ofNullable(this.f14156a).map(new C0714o0(14)).map(new J(12)).orElse(-1)).intValue();
            if (iIntValue == -1) {
                return false;
            }
            cVar = (com.android.camera.data.data.c) this.b.get(Eg(iIntValue));
        }
        if (!zh(cVar)) {
            return false;
        }
        InterfaceC1065d0.impl().ifPresent(new Consumer() { // from class: b2.c
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                boolean z10 = z7;
                int i12 = i10;
                FragmentFastMotionPro.Yf(this.f11339a, cVar, z10, i12, (InterfaceC1065d0) obj);
            }
        });
        ManuallyConfigAdapter manuallyConfigAdapter = (ManuallyConfigAdapter) this.f14156a.getAdapter();
        int iEg = Eg(cVar.getDisplayTitleString());
        if (iEg == -1) {
            return true;
        }
        manuallyConfigAdapter.notifyItemChanged(iEg);
        return true;
    }

    @Override // com.android.camera.fragment.BaseFragment
    /* JADX INFO: renamed from: onExclusionCallback */
    public final void lambda$exclusiveRequest$1(boolean z4) {
        super.lambda$exclusiveRequest$1(z4);
        if (!z4) {
            Fh();
        }
        B bA = B.a();
        if (bA != null) {
            bA.Fd(z4);
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportMiHandle", type = 0)
    @SuppressLint({"NonConstantResourceId"})
    public final void onManuallyDataChanged(com.android.camera.data.data.c cVar, String str, String str2, boolean z4, int i10, int i11) {
        boolean z7 = false;
        if (!isEnableClick() || i10 != this.mCurrentMode) {
            Log.d(this.TAG, "onManuallyDataChanged ignored", new Object[0]);
            return;
        }
        InterfaceC1098u0 interfaceC1098u0A = InterfaceC1098u0.a();
        if (interfaceC1098u0A == null) {
            return;
        }
        if (interfaceC1098u0A.getModuleIndex() != this.mCurrentMode) {
            Log.w(this.TAG, "onManuallyDataChanged canceled receiver %d sender %d", Integer.valueOf(interfaceC1098u0A.getModuleIndex()), Integer.valueOf(this.mCurrentMode));
            return;
        }
        e1 e1VarA = e1.a();
        if (e1VarA == null) {
            return;
        }
        switch (cVar.getDisplayTitleString()) {
            case R.string.g5x /* 2132020073 */:
                C1311m0 c1311m0 = (C1311m0) cVar;
                c1311m0.I(i10, str2);
                interfaceC1098u0A.Tb(c1311m0, str, str2, 8);
                break;
            case R.string.g_d /* 2132020335 */:
                ((F0) cVar).h(this.mCurrentMode, str2);
                interfaceC1098u0A.k5(8, str, str2);
                z7 = true;
                break;
            case R.string.g_w /* 2132020370 */:
                interfaceC1098u0A.ge(8, str2);
                break;
            case R.string.gd6 /* 2132020638 */:
                ((U0) cVar).k(this.mCurrentMode, str2);
                interfaceC1098u0A.e7(8, str2, z4);
                break;
            case R.string.geb /* 2132020734 */:
                A0 a02 = (A0) cVar;
                a02.o(this.mCurrentMode, str2);
                interfaceC1098u0A.Oa(a02, str, str2, 8);
                z7 = true;
                break;
            case R.string.gf7 /* 2132020789 */:
                E0 e02 = (E0) cVar;
                e02.g(this.mCurrentMode, str2);
                interfaceC1098u0A.Jd(e02, str, str2, 8);
                break;
        }
        boolean z10 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.O0()) {
            e1VarA.refreshExtraMenu();
            j1.impl().ifPresent(new C0587l0(25));
        } else {
            B.impl().ifPresent(new e(2));
        }
        updateEVState(i10);
        updateResetView();
        notifySpecifyDataSetChange(cVar.getDisplayTitleString());
        if (z7) {
            ((B0) Z.a.a().v(B0.class)).getClass();
            notifySpecifyDataSetChange(O9.f.pref_camera_manually_exposure_value_abbr);
        }
    }

    @Override // androidx.fragment.app.Fragment
    @JacocoForceIgnore
    public final void onStop() {
        super.onStop();
        AlertDialog alertDialog = this.f14160h;
        if (alertDialog != null) {
            alertDialog.dismiss();
            this.f14160h = null;
        }
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideAnimateElement(int i10, List<Completable> list, int i11) {
        super.provideAnimateElement(i10, list, i11);
        if (this.f14163k == -1) {
            return;
        }
        ImageView imageView = this.d;
        if (imageView != null && imageView.getVisibility() == 0) {
            updateResetView();
        }
        onBackEvent(i11 == 16 ? 4 : 7);
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    @SuppressLint({"NotifyDataSetChanged"})
    public final void provideRotateItem(List<View> list, int i10) {
        super.provideRotateItem(list, i10);
        boolean zYh = yh();
        list.add(this.d);
        ManuallyConfigAdapter.e(this.f14159g, this.f14157c, getDegree(), this.e);
        ManuallyConfigAdapter manuallyConfigAdapter = this.f14158f;
        if (manuallyConfigAdapter != null) {
            manuallyConfigAdapter.e = zYh;
            manuallyConfigAdapter.notifyDataSetChanged();
        }
        N0 n02 = (N0) g.a.f8386a.c(N0.class);
        if (n02 != null) {
            n02.provideRotateItem(list, i10);
        }
    }

    @Override // com.android.camera.fragment.BasePanelFragment, com.android.camera.fragment.AbstractFragment
    public final void register(S3.f fVar) {
        super.register(fVar);
        ((g) fVar).a(c.class, this);
    }

    @Override // X3.c
    @SuppressLint({"NotifyDataSetChanged"})
    public final void resetManually() {
        if (this.b == null || this.f14158f == null) {
            return;
        }
        int iIntValue = ((Integer) Optional.ofNullable(this.f14156a).map(new C0581k(11)).map(new C0586l(8)).orElse(-1)).intValue();
        ArrayList arrayList = new ArrayList();
        int i10 = -1;
        for (int i11 = 0; i11 < this.b.size(); i11++) {
            com.android.camera.data.data.c cVar = (com.android.camera.data.data.c) this.b.get(i11);
            if (cVar != null && !(cVar instanceof C1336z0)) {
                if (cVar.isModified(this.mCurrentMode)) {
                    arrayList.add(cVar);
                }
                cVar.reset(this.mCurrentMode);
                if (cVar.getDisplayTitleString() == iIntValue) {
                    i10 = i11;
                }
            }
        }
        if (iIntValue != -1 && i10 != -1) {
            N0.impl().ifPresent(new T1.b(this, i10, 1));
            this.f14158f.d = iIntValue;
        }
        this.f14158f.notifyDataSetChanged();
        updateResetView();
        InterfaceC1098u0.impl().ifPresent(new L9.e(1, arrayList));
        updateEVState(this.mCurrentMode);
        J3();
    }

    @Override // X3.c
    @SuppressLint({"NotifyDataSetChanged"})
    public final void resetManuallyUnselected() {
        Fh();
        RecyclerView recyclerView = this.f14156a;
        if (recyclerView == null) {
            return;
        }
        Optional.ofNullable((ManuallyConfigAdapter) recyclerView.getAdapter()).ifPresent(new Uc.b(4));
    }

    @Override // X3.c
    public final void showOrHideExtra(final com.android.camera.data.data.c cVar, @StringRes final int i10, final boolean z4) {
        this.f14161i = cVar;
        final ManuallyConfigAdapter manuallyConfigAdapter = (ManuallyConfigAdapter) this.f14156a.getAdapter();
        int i11 = manuallyConfigAdapter.d;
        final int iIntValue = ((Integer) Optional.ofNullable(this.f14156a).map(new C0737w0(13)).map(new C0665b0(10)).orElse(-1)).intValue();
        InterfaceC1065d0.impl().ifPresent(new Consumer() { // from class: b2.b
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                ManuallyConfigAdapter manuallyConfigAdapter2 = manuallyConfigAdapter;
                FragmentFastMotionPro.Cf(this.f11336a, iIntValue, i10, z4, manuallyConfigAdapter2, cVar, (InterfaceC1065d0) obj);
            }
        });
        int iEg = Eg(i11);
        if (iEg != -1) {
            manuallyConfigAdapter.notifyItemChanged(iEg);
        }
        int iEg2 = Eg(manuallyConfigAdapter.d);
        if (iEg2 != -1) {
            manuallyConfigAdapter.notifyItemChanged(iEg2);
        }
    }

    @Override // com.android.camera.fragment.BasePanelFragment, com.android.camera.fragment.AbstractFragment
    public final void unRegister(S3.f fVar) {
        super.unRegister(fVar);
        ((g) fVar).b(c.class, this);
        Fh();
    }

    @Override // X3.c
    public final void updateEVState(int i10) {
        W0 w0A = Z.a.a();
        B0 b02 = (B0) w0A.v(B0.class);
        A0 a02 = (A0) w0A.v(A0.class);
        String componentValue = ((F0) w0A.v(F0.class)).getComponentValue(i10);
        String componentValue2 = a02.getComponentValue(i10);
        boolean z4 = true;
        if (Long.parseLong(componentValue2) <= 125000000 && (componentValue2.equals(a02.getDefaultValue(i10)) || componentValue.equals(SessionDescription.SUPPORTED_SDP_VERSION))) {
            z4 = false;
        }
        b02.f11177a = z4;
        int iIntValue = ((Integer) Optional.ofNullable(this.f14156a).map(new C0635v(11)).map(new C0627t1(11)).orElse(-1)).intValue();
        if (z4 && ((N0) g.a.f8386a.c(N0.class)) != null && iIntValue == R.string.g_w) {
            Fh();
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment
    @JacocoIgnore(ignore = false, key = "isSupportGalleryMode", type = 0)
    public final void updateLayout4GalleryMode(View view, @Nullable Bundle bundle) {
        view.setLayoutDirection(2);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        layoutParams.bottomMargin = C3290b.z();
        layoutParams.leftMargin = 0;
        layoutParams.rightMargin = 0;
        layoutParams.width = C3290b.l();
        layoutParams.height = -2;
        layoutParams.gravity = 81;
        layoutParams.bottomMargin = C3290b.i() - getResources().getDimensionPixelSize(R.dimen.bxr);
        view.setLayoutParams(layoutParams);
        this.f14164l.setOrientation(0);
        this.f14164l.setReverseLayout(false);
        this.f14156a.setLayoutManager(this.f14164l);
        Zh();
        this.f14156a.setAdapter(this.f14158f);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.f14156a.getLayoutParams();
        layoutParams2.gravity = 1;
        layoutParams2.width = -2;
        layoutParams2.height = C3290b.p(1).width() / 4;
        layoutParams2.setMarginStart(getResources().getDimensionPixelSize(R.dimen.bxt));
        this.f14156a.setLayoutParams(layoutParams2);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.d.getLayoutParams();
        layoutParams3.gravity = 8388691;
        layoutParams3.bottomMargin = C3290b.h() / 4;
        layoutParams3.width = -2;
        layoutParams3.height = -2;
        this.d.setLayoutParams(layoutParams3);
        ((FrameLayout.LayoutParams) this.f14166n.getLayoutParams()).height = C3290b.h() / 2;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    @JacocoIgnore(ignore = false, key = "isSupportLaptopMode", type = 0)
    public final void updateLayout4LaptopMode(View view, @Nullable Bundle bundle) {
        view.setLayoutDirection(2);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        layoutParams.leftMargin = 0;
        layoutParams.rightMargin = 0;
        layoutParams.width = C3290b.l();
        layoutParams.height = -2;
        layoutParams.gravity = 81;
        layoutParams.bottomMargin = Global.getApplication().getResources().getDimensionPixelSize(R.dimen.dhr) + C3290b.i();
        view.setLayoutParams(layoutParams);
        this.f14164l.setOrientation(0);
        this.f14164l.setReverseLayout(false);
        this.f14156a.setLayoutManager(this.f14164l);
        Zh();
        this.f14156a.setAdapter(this.f14158f);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.f14156a.getLayoutParams();
        layoutParams2.gravity = 1;
        layoutParams2.width = -2;
        layoutParams2.height = getResources().getDimensionPixelSize(R.dimen.bp_);
        layoutParams2.setMarginStart(getResources().getDimensionPixelSize(R.dimen.bxt));
        this.f14156a.setLayoutParams(layoutParams2);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.d.getLayoutParams();
        layoutParams3.gravity = GravityCompat.START;
        layoutParams3.width = -2;
        layoutParams3.height = -2;
        this.d.setLayoutParams(layoutParams3);
        ((FrameLayout.LayoutParams) this.f14166n.getLayoutParams()).height = C3290b.h() / 2;
    }

    public final void updateResetView() {
        boolean z4 = false;
        int i10 = 0;
        while (true) {
            if (i10 >= this.b.size()) {
                break;
            }
            if (this.b.get(i10) != null && ((com.android.camera.data.data.c) this.b.get(i10)).isModified(this.mCurrentMode)) {
                z4 = true;
                break;
            }
            i10++;
        }
        this.d.setAlpha(z4 ? 1.0f : 0.5f);
        this.d.setEnabled(z4);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateView(View view, @Nullable Bundle bundle) {
        boolean zYh = yh();
        if (this.f14158f == null) {
            ah();
            this.f14158f = new ManuallyConfigAdapter(this.mCurrentMode, this, this.f14157c);
        }
        ManuallyConfigAdapter manuallyConfigAdapter = this.f14158f;
        Math.round(this.f14162j);
        manuallyConfigAdapter.getClass();
        this.f14158f.getClass();
        this.f14158f.e = zYh;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    @JacocoIgnore(ignore = false, key = "isFlipPhone", type = 0)
    public final void updateView4Flip(View view, @Nullable Bundle bundle, boolean z4) {
        super.updateView4Flip(view, bundle, z4);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        layoutParams.bottomMargin = C3290b.z();
        layoutParams.leftMargin = 0;
        layoutParams.rightMargin = 0;
        layoutParams.width = C3290b.l();
        layoutParams.height = -2;
        layoutParams.gravity = 81;
        this.f14164l.setOrientation(0);
        this.f14164l.setReverseLayout(false);
        this.f14156a.setLayoutManager(this.f14164l);
        Zh();
        this.f14156a.setAdapter(this.f14158f);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateView4Normal(View view, @Nullable Bundle bundle) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.f14156a.getLayoutParams();
        layoutParams2.width = this.e;
        if (this.d.getVisibility() == 0) {
            layoutParams2.setMarginStart(getResources().getDimensionPixelSize(R.dimen.d7s) + getResources().getDimensionPixelSize(R.dimen.d7n));
        } else {
            layoutParams2.setMarginStart(0);
        }
        layoutParams.bottomMargin = C3290b.i();
        layoutParams.leftMargin = 0;
        layoutParams.rightMargin = 0;
        layoutParams.width = C3290b.l();
        layoutParams.height = C3290b.A();
        layoutParams.gravity = 81;
        this.f14164l.setOrientation(0);
        this.f14164l.setReverseLayout(false);
        this.f14156a.setLayoutManager(this.f14164l);
        Zh();
        this.f14156a.setAdapter(this.f14158f);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0032  */
    @Override // com.android.camera.fragment.AbstractFragment
    @JacocoIgnore(ignore = false, key = "isPad", type = 0)
    @SuppressLint({"RtlHardcoded"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void updateView4Pad(View view, @Nullable Bundle bundle) {
        view.setLayoutDirection(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        if (C3290b.e()) {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            if (C3594c.f29859c) {
                if (C3294f.f28108n) {
                    layoutParams.leftMargin = C3290b.p(0).left;
                } else {
                    layoutParams.leftMargin = C3290b.p(1).left;
                }
            } else if (C3290b.d()) {
                layoutParams.leftMargin = C3290b.p(0).left;
            } else {
                if (C3294f.f28108n) {
                    layoutParams.leftMargin = C3290b.p(4).left;
                } else {
                    layoutParams.leftMargin = C3290b.p(0).left;
                }
                layoutParams.leftMargin = getResources().getDimensionPixelSize(R.dimen.ccv) + layoutParams.leftMargin;
            }
        }
        layoutParams.leftMargin = r5.c.i() + layoutParams.leftMargin;
        layoutParams.height = C3294f.f28100f / 2;
        layoutParams.width = -2;
        layoutParams.gravity = 83;
        if (C3294f.f28108n) {
            layoutParams.bottomMargin = getResources().getDimensionPixelSize(R.dimen.d4d) + C3290b.p(1).top;
        } else {
            layoutParams.bottomMargin = getResources().getDimensionPixelSize(R.dimen.d4d) + C3290b.p(1).left;
        }
        this.f14164l.setOrientation(1);
        this.f14164l.setReverseLayout(true);
        this.f14156a.setLayoutManager(this.f14164l);
        Zh();
        this.f14156a.setAdapter(this.f14158f);
        if (this.f14156a.getItemDecorationCount() > 0) {
            this.f14156a.removeItemDecoration(this.f14165m);
        }
        this.f14156a.addItemDecoration(this.f14165m);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.f14156a.getLayoutParams();
        layoutParams2.gravity = 83;
        layoutParams2.height = -1;
        layoutParams2.width = -1;
        layoutParams2.leftMargin = getResources().getDimensionPixelSize(R.dimen.d4f);
        layoutParams2.bottomMargin = getResources().getDimensionPixelSize(R.dimen.d4e);
        ((FrameLayout.LayoutParams) this.f14166n.getLayoutParams()).height = -1;
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.d.getLayoutParams();
        layoutParams3.gravity = 83;
        layoutParams3.width = -2;
        layoutParams3.height = -2;
        layoutParams3.leftMargin = getResources().getDimensionPixelSize(R.dimen.d4g);
        layoutParams3.bottomMargin = 0;
        this.d.setLayoutParams(layoutParams3);
    }

    public final boolean zh(com.android.camera.data.data.c cVar) {
        if (!isEnableClick()) {
            return false;
        }
        this.f14161i = cVar;
        int displayTitleString = cVar.getDisplayTitleString();
        LogU.i(this.TAG, "onClick " + getString(displayTitleString));
        if (!(cVar instanceof C1311m0) || !cVar.disableUpdate()) {
            if (!cVar.disableUpdate()) {
                return true;
            }
            Log.d(this.TAG, "ET disable   ", new Object[0]);
            return false;
        }
        c1 c1VarA = c1.a();
        String strW = ((C1311m0) cVar).w();
        if (!TextUtils.isEmpty(strW) && c1VarA != null) {
            e1.impl().ifPresent(new d(1));
            c1VarA.alertRecommendTipHint(0, strW, C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
        }
        Log.d(this.TAG, "aperture disable   ", new Object[0]);
        return false;
    }
}
