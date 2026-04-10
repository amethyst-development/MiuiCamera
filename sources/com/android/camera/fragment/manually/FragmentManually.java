package com.android.camera.fragment.manually;

import A.C0576j;
import A.C0587l0;
import A.C0592m0;
import A.C0598n1;
import A.G;
import A3.C0665b0;
import A3.C0727t;
import A3.C0740x0;
import A3.F;
import A3.H0;
import A3.J2;
import A3.V;
import O.b;
import O9.f;
import S3.g;
import T.a;
import V1.x;
import V3.B;
import V3.InterfaceC1065d0;
import V3.InterfaceC1086o;
import V3.InterfaceC1087o0;
import V3.InterfaceC1094s0;
import V3.InterfaceC1096t0;
import V3.InterfaceC1098u0;
import V3.N0;
import V3.c1;
import V3.e1;
import V3.j1;
import X.h;
import Xb.I;
import Z3.a;
import a4.d;
import android.annotation.SuppressLint;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.Animation;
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
import b0.D0;
import b0.E0;
import b0.F0;
import b0.T;
import b0.U0;
import b0.W0;
import com.android.camera.R;
import com.android.camera.data.data.c;
import com.android.camera.features.mode.capture.i;
import com.android.camera.fragment.BaseViewPagerFragment;
import com.android.camera.fragment.beauty.LinearLayoutManagerWrapper;
import com.android.camera.fragment.manually.FragmentManually;
import com.android.camera.fragment.manually.adapter.ManuallyConfigAdapter;
import com.android.camera.fragment.top.C1527n;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import com.android.camera2.compat.theme.MiThemeCompat;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.microfilm.dualcam.mode.p;
import e0.q;
import f0.C2288A;
import f0.n0;
import h2.C2675b;
import hd.C2701c;
import i2.C2747c;
import i2.C2748d;
import i2.C2751g;
import i2.InterfaceC2750f;
import io.reactivex.Completable;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;
import miuix.appcompat.app.AlertDialog;
import o3.o;
import s0.C3290b;
import s4.e;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentManually extends BaseViewPagerFragment implements View.OnClickListener, InterfaceC1096t0, InterfaceC2750f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public View f14311a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public RecyclerView f14312c;
    public LinearLayoutManagerWrapper d;
    public int e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ArrayList f14313f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ArrayList f14314g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f14315h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public AlertDialog f14316i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ImageView f14317j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ImageView f14318k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f14319l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ManuallyConfigAdapter f14320m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f14321n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public c f14322o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ManuallyConfigAdapter.PadItemPadding f14323p;

    public static /* synthetic */ void Cf(FragmentManually fragmentManually, c cVar, boolean z4, int i10, InterfaceC1065d0 interfaceC1065d0) {
        fragmentManually.getClass();
        if (interfaceC1065d0.Wb(7, 254)) {
            fragmentManually.showOrHideExtra(cVar, cVar.getDisplayTitleString(), false);
            N0.impl().ifPresent(new p(cVar, z4, 1));
            return;
        }
        if (fragmentManually.e == 1) {
            String componentValue = cVar.getComponentValue(fragmentManually.mCurrentMode);
            String componentNextValue = cVar.getComponentNextValue(i10, z4);
            if (componentNextValue == null || componentNextValue.equals(componentValue)) {
                return;
            }
            if (!(cVar instanceof U0)) {
                cVar.setComponentValue(i10, componentNextValue);
                fragmentManually.onManuallyDataChanged(cVar, componentValue, componentNextValue, true, fragmentManually.mCurrentMode, 8);
                return;
            }
            U0 u02 = (U0) cVar;
            String strValueOf = String.valueOf(u02.g(fragmentManually.mCurrentMode));
            if (!componentNextValue.equals(String.valueOf(1))) {
                u02.j(i10, Integer.valueOf(componentNextValue).intValue());
                fragmentManually.onManuallyDataChanged(u02, strValueOf, componentNextValue, true, fragmentManually.mCurrentMode, 8);
            } else {
                u02.reset(i10);
                u02.setComponentValue(i10, String.valueOf(1));
                fragmentManually.onManuallyDataChanged(u02, strValueOf, componentNextValue, false, fragmentManually.mCurrentMode, 8);
            }
        }
    }

    public static void Fh() {
        if (a.i()) {
            d.impl().ifPresent(new Zc.c(28));
        } else if (!C3290b.U()) {
            d.impl().ifPresent(new G(27));
        }
        if (a.h()) {
            return;
        }
        InterfaceC1086o.impl().ifPresent(new i(27));
    }

    public static void Yf(FragmentManually fragmentManually, int i10, int i11, boolean z4, ManuallyConfigAdapter manuallyConfigAdapter, c cVar, InterfaceC1065d0 interfaceC1065d0) {
        fragmentManually.getClass();
        if (!interfaceC1065d0.Wb(7, 254)) {
            LogU.i(fragmentManually.TAG, "onClick FragmentManuallyExtra show");
            InterfaceC1065d0.impl().ifPresent(new i(26));
            manuallyConfigAdapter.d = i11;
        } else if (i10 == i11 && z4) {
            LogU.i(fragmentManually.TAG, "onClick FragmentManuallyExtra hide");
            manuallyConfigAdapter.d = -1;
            fragmentManually.removeExtra();
        } else {
            LogU.i(fragmentManually.TAG, "onClick FragmentManuallyExtra reset");
            N0.impl().ifPresent(new C2747c(cVar, 0));
            manuallyConfigAdapter.d = i11;
        }
    }

    public static boolean zh() {
        if (C3290b.U()) {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            if (C3593b.T()) {
                return true;
            }
        }
        return false;
    }

    public final void Eg() {
        int dimensionPixelSize;
        ArrayList arrayList = this.f14314g;
        if (arrayList == null) {
            this.f14314g = new ArrayList();
        } else {
            arrayList.clear();
        }
        ArrayList arrayList2 = this.f14313f;
        if (arrayList2 == null) {
            this.f14313f = new ArrayList();
        } else {
            arrayList2.clear();
        }
        getResources().getDimensionPixelSize(R.dimen.d7q);
        W0 w0A = Z.a.a();
        B0 b02 = (B0) Z.a.a().v(B0.class);
        this.f14313f.add(b02);
        this.f14314g.add(new C2751g(b02, getResources().getDimensionPixelSize(R.dimen.d7l)));
        C1311m0 c1311m0 = (C1311m0) w0A.v(C1311m0.class);
        int dimensionPixelSize2 = 0;
        if (c1311m0.f21860f0) {
            int i10 = this.mCurrentMode;
            c1311m0.I(i10, c1311m0.getComponentValue(i10));
            this.f14313f.add(c1311m0);
            this.f14314g.add(new C2751g(c1311m0, getResources().getDimensionPixelSize(R.dimen.d7k)));
            this.f14317j.setVisibility(8);
        } else {
            this.f14317j.setVisibility(0);
        }
        A0 a02 = (A0) w0A.v(A0.class);
        int i11 = this.mCurrentMode;
        a02.o(i11, a02.getComponentValue(i11));
        this.f14313f.add(a02);
        this.f14314g.add(new C2751g(a02, getResources().getDimensionPixelSize(R.dimen.d7u)));
        F0 f02 = (F0) w0A.v(F0.class);
        int i12 = this.mCurrentMode;
        f02.h(i12, f02.getComponentValue(i12));
        this.f14313f.add(f02);
        this.f14314g.add(new C2751g(f02, getResources().getDimensionPixelSize(R.dimen.d7p)));
        U0 u02 = (U0) w0A.v(U0.class);
        int i13 = this.mCurrentMode;
        u02.k(i13, u02.getComponentValue(i13));
        this.f14313f.add(u02);
        this.f14314g.add(new C2751g(u02, getResources().getDimensionPixelSize(R.dimen.d81)));
        E0 e02 = (E0) w0A.v(E0.class);
        int i14 = this.mCurrentMode;
        e02.g(i14, e02.getComponentValue(i14));
        this.f14313f.add(e02);
        this.f14314g.add(new C2751g(e02, getResources().getDimensionPixelSize(R.dimen.d7m)));
        if (zh()) {
            updateResetView();
            return;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f14312c.getLayoutParams();
        if (this.f14317j.getVisibility() == 0) {
            updateResetView();
            dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.d7n) + getResources().getDimensionPixelSize(R.dimen.d7s);
            if (C3290b.N()) {
                layoutParams.setMarginStart(getResources().getDimensionPixelSize(R.dimen.bxt));
            } else {
                layoutParams.setMarginStart(dimensionPixelSize2);
            }
        } else {
            layoutParams.setMarginStart(0);
        }
        int i15 = dimensionPixelSize2;
        if (this.mCurrentMode == 167) {
            dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.d7n);
        } else {
            dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.d7r);
            layoutParams.setMarginEnd(dimensionPixelSize);
        }
        int dimensionPixelSize3 = dimensionPixelSize + dimensionPixelSize2;
        if (C3290b.P()) {
            dimensionPixelSize3 = getResources().getDimensionPixelSize(R.dimen.c28);
        }
        int iA = C3290b.U() ? C3290b.A() : C3290b.l() - dimensionPixelSize3;
        this.f14319l = iA;
        layoutParams.width = iA;
        this.f14311a.getLayoutParams().width = this.f14319l + i15;
        this.f14317j.setRotation(getDegree());
        ManuallyConfigAdapter.e(this.b, this.f14314g, getDegree(), this.f14319l);
    }

    @Override // com.android.camera.fragment.BasePanelFragment, com.android.camera.fragment.BaseFragment
    public final void addExtraExclusionRequest(InterfaceC1065d0 interfaceC1065d0, o oVar, boolean z4) {
        super.addExtraExclusionRequest(interfaceC1065d0, oVar, z4);
        if (z4) {
            return;
        }
        resetManuallyUnselected();
    }

    public final void ah(int i10) {
        this.e = i10;
        if (i10 == 0) {
            this.f14311a.setVisibility(4);
            this.f14320m = null;
        } else {
            if (i10 != 1) {
                return;
            }
            initManually();
        }
    }

    @Override // V3.InterfaceC1062c
    public final void changeViewAccessibility(boolean z4) {
        View view;
        if (isAdded() && (view = getView()) != null) {
            view.setImportantForAccessibility(z4 ? 1 : 4);
        }
    }

    @Override // com.android.camera.fragment.BaseViewPagerFragment, com.android.camera.fragment.BasePanelFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final T.a constructConfigItem() {
        a.C0102a c0102a = new a.C0102a();
        c0102a.f8491a = false;
        c0102a.b = true;
        c0102a.f8492c = false;
        c0102a.d = 0;
        return c0102a.a();
    }

    @Override // com.android.camera.fragment.BaseViewPagerFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public final int getB() {
        return 247;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return R.layout.ebp;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "FragmentManually";
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getPADLayoutResourceId() {
        return R.layout.ec0;
    }

    @Override // V3.InterfaceC1096t0
    public final c getSelectComponentData() {
        return this.f14322o;
    }

    public final int getSelectIndex(int i10) {
        if (i10 == -1) {
            return -1;
        }
        for (int i11 = 0; i11 < this.f14313f.size(); i11++) {
            if (this.f14313f.get(i11) != null && ((c) this.f14313f.get(i11)).getDisplayTitleString() == i10) {
                return i11;
            }
        }
        return -1;
    }

    public final void initManually() {
        Eg();
        ManuallyConfigAdapter manuallyConfigAdapter = MiThemeCompat.getImpl().getOperationManual().getManuallyConfigAdapter(this.mCurrentMode, this, this.f14314g);
        this.f14320m = manuallyConfigAdapter;
        manuallyConfigAdapter.e = zh();
        ManuallyConfigAdapter manuallyConfigAdapter2 = this.f14320m;
        Math.round(this.f14315h);
        manuallyConfigAdapter2.getClass();
        this.f14320m.getClass();
        this.f14312c.setAdapter(this.f14320m);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public final void initView(@NonNull View view) {
        super.initView(view);
        this.b = I.b(getContext());
        this.f14311a = view.findViewById(R.id.manually_frame_layout);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.manually_recycler_view);
        this.f14312c = recyclerView;
        recyclerView.setFocusable(false);
        ImageView imageView = (ImageView) view.findViewById(R.id.manually_parameter_reset);
        this.f14317j = imageView;
        imageView.setTag(-1);
        this.f14317j.setOnClickListener(this);
        M.i.j(0.98f, this.f14317j);
        LinearLayoutManagerWrapper linearLayoutManagerWrapper = new LinearLayoutManagerWrapper(getContext(), "manually_recycler_view");
        this.d = linearLayoutManagerWrapper;
        linearLayoutManagerWrapper.setScrollEnabled(false);
        this.d.setOrientation(zh() ? 1 : 0);
        this.d.setReverseLayout(zh());
        this.f14312c.setLayoutManager(this.d);
        this.f14323p = new ManuallyConfigAdapter.PadItemPadding(getContext());
        this.f14315h = getResources().getDimensionPixelSize(R.dimen.cdw);
        this.f14318k = (ImageView) view.findViewById(R.id.manually_action_arrow);
        initManually();
        provideAnimateElement(this.mCurrentMode, null, 2);
    }

    @Override // com.android.camera.fragment.BaseViewPagerFragment
    public final boolean needSlideMask() {
        return false;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void notifyAfterFrameAvailable(int i10) {
        if (i10 == 4 || i10 == 8) {
            return;
        }
        super.notifyAfterFrameAvailable(i10);
        int i11 = this.mCurrentMode;
        if ((i11 == 167 || i11 == 180 || i11 == 164) && !yh()) {
            this.f14312c.setVisibility(0);
            Completable.create(new O.a(this.f14311a)).subscribe();
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void notifyDataChanged(int i10, int i11) {
        super.notifyDataChanged(i10, i11);
        if (this.e == 1 && this.f14320m != null) {
            Eg();
            ManuallyConfigAdapter manuallyConfigAdapter = this.f14320m;
            Math.round(this.f14315h);
            manuallyConfigAdapter.getClass();
            this.f14320m.getClass();
            this.f14320m.e = zh();
            this.f14312c.setAdapter(this.f14320m);
            this.d.setOrientation(zh() ? 1 : 0);
            this.d.setReverseLayout(zh());
            this.f14312c.setLayoutManager(this.d);
            ((SimpleItemAnimator) this.f14312c.getItemAnimator()).setSupportsChangeAnimations(false);
        }
        N0 n02 = (N0) g.a.f8386a.c(N0.class);
        if (n02 != null) {
            n02.notifyDataChanged(i10, this.mCurrentMode);
        }
    }

    public final void notifySpecifyDataSetChange(int i10) {
        if (i10 == R.string.gl9) {
            updateResetView();
            return;
        }
        if (this.f14312c == null || this.f14313f == null) {
            return;
        }
        int i11 = 0;
        for (int i12 = 0; i12 < this.f14313f.size(); i12++) {
            if (((c) this.f14313f.get(i12)).getDisplayTitleString() == i10) {
                i11 = i12;
            }
        }
        if (i11 < 0 || i11 >= this.f14313f.size()) {
            return;
        }
        this.f14312c.post(new J2(this, i11, 1));
    }

    @Override // com.android.camera.fragment.BasePanelFragment, V3.Y
    @SuppressLint({"NotifyDataSetChanged"})
    public final boolean onBackEvent(int i10) {
        ManuallyConfigAdapter manuallyConfigAdapter;
        if (i10 == 8) {
            setManuallyLayoutVisible(false);
            return false;
        }
        if (!yh() || (manuallyConfigAdapter = (ManuallyConfigAdapter) this.f14312c.getAdapter()) == null || manuallyConfigAdapter.d <= 0) {
            return false;
        }
        if (i10 == 1) {
            removeExtra();
            manuallyConfigAdapter.d = -1;
            manuallyConfigAdapter.notifyDataSetChanged();
            return true;
        }
        if (i10 == 2) {
            G4.a.d("M_manual_", "manual_edit_tab_hide", 1);
            manuallyConfigAdapter.d = -1;
            manuallyConfigAdapter.notifyDataSetChanged();
        }
        return false;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.manually_action_arrow) {
            T t10 = (T) Z.a.a().v(T.class);
            t10.setComponentValue(this.mCurrentMode, IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
            InterfaceC1094s0.impl().ifPresent(new C0740x0(t10, 29));
        } else {
            if (id2 != R.id.manually_parameter_reset) {
                c cVar = (c) view.getTag();
                if (recheckClickCondition(cVar)) {
                    showOrHideExtra(cVar, cVar.getDisplayTitleString(), true);
                    return;
                }
                return;
            }
            if (180 == this.mCurrentMode) {
                view.postDelayed(new I.a(9, view, Global.getApplication().getString(R.string.fdl)), 400L);
            }
            if (this.f14316i != null || Z3.a.b()) {
                return;
            }
            G4.a.c(167, "reset_params_click", "none");
            B.impl().ifPresent(new C0592m0(this, 27));
        }
    }

    @Override // com.android.camera.fragment.BasePanelFragment, V3.InterfaceC1061b0
    public final void onContainerVisibilityChange(int i10, int i11, boolean z4) {
        super.onContainerVisibilityChange(i10, i11, z4);
        if (z4) {
            return;
        }
        resetManuallyUnselected();
    }

    @Override // i2.InterfaceC2750f
    @JacocoIgnore(ignore = false, key = "isSupportMiHandle", type = 0)
    public final boolean onCustomWheelScroll(final c cVar, int i10, final boolean z4, final int i11, int i12) {
        if (cVar == null) {
            int iIntValue = ((Integer) Optional.ofNullable(this.f14312c).map(new H0(25)).map(new C0576j(22)).orElse(-1)).intValue();
            if (iIntValue == -1) {
                return false;
            }
            cVar = (c) this.f14313f.get(getSelectIndex(iIntValue));
        }
        if (!recheckClickCondition(cVar)) {
            return false;
        }
        InterfaceC1065d0.impl().ifPresent(new Consumer() { // from class: i2.e
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                boolean z7 = z4;
                int i13 = i11;
                FragmentManually.Cf(this.f22572a, cVar, z7, i13, (InterfaceC1065d0) obj);
            }
        });
        ManuallyConfigAdapter manuallyConfigAdapter = (ManuallyConfigAdapter) this.f14312c.getAdapter();
        int selectIndex = getSelectIndex(cVar.getDisplayTitleString());
        if (selectIndex == -1) {
            return true;
        }
        manuallyConfigAdapter.notifyItemChanged(selectIndex);
        return true;
    }

    @JacocoIgnore(ignore = false, key = "isSupportMiHandle", type = 0)
    @SuppressLint({"NonConstantResourceId"})
    public final void onManuallyDataChanged(c cVar, String str, String str2, boolean z4, int i10, int i11) {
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
        B.impl().ifPresent(new C2701c(2));
        if (C3290b.U()) {
            e1VarA.refreshExtraMenu();
            j1.impl().ifPresent(new C0587l0(25));
        } else {
            B.impl().ifPresent(new com.android.camera.features.mode.capture.p(29));
        }
        updateEVState(i10);
        updateResetView();
        notifySpecifyDataSetChange(cVar.getDisplayTitleString());
        if (z7) {
            ((B0) Z.a.a().v(B0.class)).getClass();
            notifySpecifyDataSetChange(f.pref_camera_manually_exposure_value_abbr);
        }
    }

    @Override // com.android.camera.fragment.BasePanelFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        resetManuallyUnselected();
        if (yh()) {
            Fh();
        }
    }

    @Override // com.android.camera.fragment.BasePanelFragment, com.android.camera.fragment.AbstractFragment, com.android.camera.fragment.InterfaceC1480a
    public final void onShot(h hVar) {
        super.onShot(hVar);
        ManuallyConfigAdapter manuallyConfigAdapter = (ManuallyConfigAdapter) this.f14312c.getAdapter();
        e eVar = (e) Z.a.g().v(e.class);
        int iOrdinal = hVar.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 4) {
                return;
            }
            setManuallyLayoutVisible(true);
            if (Z.a.i().f21957x) {
                O.a.d(this.f14311a);
                if (manuallyConfigAdapter != null) {
                    manuallyConfigAdapter.d = -1;
                }
            }
            removeExtra();
            ah(1);
            notifyDataChanged(1, this.mCurrentMode);
            InterfaceC1086o.impl().ifPresent(new Vc.a(10));
            return;
        }
        if (manuallyConfigAdapter == null) {
            return;
        }
        if (Z.a.i().f21957x) {
            b.e(this.f14311a);
            removeExtra();
        } else if (eVar.b()) {
            setManuallyLayoutVisible(false);
        } else {
            ah(1);
            notifyDataChanged(1, this.mCurrentMode);
        }
    }

    @Override // androidx.fragment.app.Fragment
    @JacocoForceIgnore
    public final void onStop() {
        super.onStop();
        AlertDialog alertDialog = this.f14316i;
        if (alertDialog != null) {
            alertDialog.dismiss();
            this.f14316i = null;
        }
    }

    @Override // com.android.camera.fragment.BaseViewPagerFragment
    public final void onViewCreatedAndJumpOut() {
        super.onViewCreatedAndJumpOut();
        resetManuallyUnselected();
        if (yh()) {
            Fh();
        }
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideAnimateElement(int i10, List<Completable> list, int i11) {
        int i12 = this.mCurrentMode;
        super.provideAnimateElement(i10, list, i11);
        int i13 = (i10 == 164 || i10 == 167 || i10 == 180) ? 1 : 0;
        if (i13 != 0) {
            updateExposureModeAssociateParam(i10);
            updateEVState(i10);
        }
        if (this.e != i13 || (i10 == 167 ? i12 == 180 : !(i10 != 180 || i12 != 167)) || this.f14321n != com.android.camera.data.data.h.C0()) {
            this.f14321n = com.android.camera.data.data.h.C0();
            this.e = i13;
            if (i13 == 0) {
                ah(0);
            } else if (i13 == 1) {
                ah(1);
            }
        }
        resetManuallyUnselected();
        n0 n0Var = (n0) Z.a.i().v(n0.class);
        if (n0Var != null && i11 == 4 && n0Var.b) {
            n0Var.b = false;
        }
    }

    @Override // com.android.camera.fragment.BaseFragment
    public final Animation provideEnterAnimation(int i10) {
        return null;
    }

    @Override // com.android.camera.fragment.BaseFragment
    public final Animation provideExitAnimation(int i10) {
        return null;
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    @SuppressLint({"NotifyDataSetChanged"})
    public final void provideRotateItem(List<View> list, int i10) {
        super.provideRotateItem(list, i10);
        list.add(this.f14317j);
        ManuallyConfigAdapter.e(this.b, this.f14314g, getDegree(), this.f14319l);
        ManuallyConfigAdapter manuallyConfigAdapter = this.f14320m;
        if (manuallyConfigAdapter != null) {
            manuallyConfigAdapter.notifyDataSetChanged();
        }
        N0 n02 = (N0) g.a.f8386a.c(N0.class);
        if (n02 != null) {
            n02.provideRotateItem(list, i10);
        }
    }

    @JacocoForceIgnore
    public final boolean recheckClickCondition(c cVar) {
        if (!isEnableClick()) {
            Log.d(this.TAG, "ignore click due to disabled", new Object[0]);
            return false;
        }
        if (Z3.a.b()) {
            Log.d(this.TAG, "ignore click due to doing action", new Object[0]);
            return false;
        }
        this.f14322o = cVar;
        int displayTitleString = cVar.getDisplayTitleString();
        LogU.i(this.TAG, "onClick: " + getString(displayTitleString));
        if ((cVar instanceof C1311m0) && cVar.disableUpdate()) {
            c1 c1VarA = c1.a();
            String strW = ((C1311m0) cVar).w();
            if (!TextUtils.isEmpty(strW) && c1VarA != null) {
                e1.impl().ifPresent(new C0727t(17));
                c1VarA.alertRecommendTipHint(0, strW, C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
            }
            Log.d(this.TAG, "aperture disable   ", new Object[0]);
            return false;
        }
        if (!(cVar instanceof D0) || !cVar.disableUpdate()) {
            if (!cVar.disableUpdate()) {
                return true;
            }
            Log.d(this.TAG, "ET disable   ", new Object[0]);
            return false;
        }
        c1 c1VarA2 = c1.a();
        C1336z0 c1336z0 = (C1336z0) Z.a.a().v(C1336z0.class);
        q qVarF = Z.a.f();
        String string = !c1336z0.getComponentValue(qVarF.B(qVarF.f21573r)).equals("wide") ? Global.getContext().getString(f.exposure_mode_no_wide_camera_tip) : "";
        if (TextUtils.isEmpty(string) || c1VarA2 == null) {
            Log.d(this.TAG, "ExposureMode disable   ", new Object[0]);
            return false;
        }
        e1.impl().ifPresent(new C0727t(17));
        c1VarA2.alertRecommendTipHint(0, string, C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
        Log.d(this.TAG, "ExposureMode disable   ", new Object[0]);
        return false;
    }

    @Override // i2.InterfaceC2750f
    public final void refreshFragment(String str, int i10) {
        if (C3290b.U()) {
            d.impl().ifPresent(new G(27));
        }
        if (SessionDescription.SUPPORTED_SDP_VERSION.equals(str)) {
            if (i10 != 0) {
                notifySpecifyDataSetChange(i10);
                return;
            }
            updateResetView();
            RecyclerView recyclerView = this.f14312c;
            if (recyclerView != null) {
                recyclerView.post(new F(this, 29));
            }
        }
    }

    @Override // com.android.camera.fragment.BasePanelFragment, com.android.camera.fragment.AbstractFragment
    public final void register(S3.f fVar) {
        super.register(fVar);
        ((g) fVar).a(InterfaceC1096t0.class, this);
        registerBackStack(this);
    }

    @Override // com.android.camera.fragment.BasePanelFragment, V3.N0
    public final void removeExtra() {
        N0.impl().ifPresent(new x(3));
    }

    @Override // V3.InterfaceC1096t0
    @SuppressLint({"NotifyDataSetChanged"})
    public final void resetManually() {
        if (this.f14313f == null || this.f14320m == null) {
            return;
        }
        int iIntValue = ((Integer) Optional.ofNullable(this.f14312c).map(new C2748d(0)).map(new C0665b0(23)).orElse(-1)).intValue();
        ArrayList arrayList = new ArrayList();
        int i10 = -1;
        for (int i11 = 0; i11 < this.f14313f.size(); i11++) {
            c cVar = (c) this.f14313f.get(i11);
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
            N0.impl().ifPresent(new d2.f(this, i10, 1));
            this.f14320m.d = iIntValue;
        }
        this.f14320m.notifyDataSetChanged();
        updateResetView();
        InterfaceC1098u0.impl().ifPresent(new E3.b(arrayList, 29));
        updateExposureModeAssociateParam(this.mCurrentMode);
        updateEVState(this.mCurrentMode);
    }

    @Override // V3.InterfaceC1096t0
    @SuppressLint({"NotifyDataSetChanged"})
    public final void resetManuallyUnselected() {
        removeExtra();
        RecyclerView recyclerView = this.f14312c;
        if (recyclerView == null) {
            return;
        }
        Optional.ofNullable((ManuallyConfigAdapter) recyclerView.getAdapter()).ifPresent(new com.xiaomi.microfilm.dualcam.mode.d(7));
    }

    @Override // com.android.camera.fragment.AbstractFragment, com.android.camera.fragment.InterfaceC1480a
    public final void setClickEnable(boolean z4) {
        super.setClickEnable(z4);
        InterfaceC1065d0.impl().ifPresent(new C1527n(24));
    }

    public final void setManuallyLayoutVisible(boolean z4) {
        int i10 = this.mCurrentMode;
        if (167 == i10 || 180 == i10) {
            if (!z4) {
                this.e = 0;
                this.f14311a.setVisibility(4);
            } else if (this.e != 1) {
                this.e = 1;
                Completable.create(new O.a(this.f14311a)).subscribe();
            } else {
                O.a.d(this.f14311a);
            }
            removeExtra();
        }
    }

    @Override // i2.InterfaceC2750f
    public final void showOrHideExtra(final c cVar, @StringRes final int i10, final boolean z4) {
        if (((Boolean) InterfaceC1065d0.impl().map(new C2675b(1)).orElse(Boolean.FALSE)).booleanValue() && !N0.impl().isPresent()) {
            Log.d(this.TAG, "showOrHideExtra fail cause isAddExtraNoReady ", new Object[0]);
            return;
        }
        this.f14322o = cVar;
        final ManuallyConfigAdapter manuallyConfigAdapter = (ManuallyConfigAdapter) this.f14312c.getAdapter();
        final int i11 = manuallyConfigAdapter.d;
        InterfaceC1065d0.impl().ifPresent(new Consumer() { // from class: i2.b
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                ManuallyConfigAdapter manuallyConfigAdapter2 = manuallyConfigAdapter;
                FragmentManually.Yf(this.f22567a, i11, i10, z4, manuallyConfigAdapter2, cVar, (InterfaceC1065d0) obj);
            }
        });
        int selectIndex = getSelectIndex(i11);
        if (selectIndex != -1) {
            manuallyConfigAdapter.notifyItemChanged(selectIndex);
        }
        int selectIndex2 = getSelectIndex(manuallyConfigAdapter.d);
        if (selectIndex2 != -1) {
            manuallyConfigAdapter.notifyItemChanged(selectIndex2);
        }
        InterfaceC1065d0.impl().ifPresent(new C2288A(2));
    }

    @Override // com.android.camera.fragment.BasePanelFragment, com.android.camera.fragment.AbstractFragment
    public final void unRegister(S3.f fVar) {
        super.unRegister(fVar);
        ((g) fVar).b(InterfaceC1096t0.class, this);
        unRegisterBackStack(this);
        removeExtra();
    }

    @Override // V3.InterfaceC1096t0
    public final void updateEVState(int i10) {
        W0 w0A = Z.a.a();
        B0 b02 = (B0) w0A.v(B0.class);
        A0 a02 = (A0) w0A.v(A0.class);
        String componentValue = ((F0) w0A.v(F0.class)).getComponentValue(i10);
        String componentValue2 = a02.getComponentValue(i10);
        boolean z4 = (Long.parseLong(componentValue2) > 125000000 && !Z.a.i().f21954u) || !(componentValue2.equals(a02.getDefaultValue(i10)) || componentValue.equals(SessionDescription.SUPPORTED_SDP_VERSION));
        b02.f11177a = z4;
        if (z4) {
            InterfaceC1087o0 interfaceC1087o0A = InterfaceC1087o0.a();
            E0 e02 = (E0) w0A.v(E0.class);
            if (interfaceC1087o0A != null && e02 != null && e02.disableUpdate()) {
                interfaceC1087o0A.Ze(7);
            }
            if (((Integer) Optional.ofNullable(this.f14312c).map(new C0598n1(29)).map(new V(18)).orElse(-1)).intValue() == R.string.g_w) {
                removeExtra();
                Fh();
            }
        }
    }

    @Override // V3.InterfaceC1096t0
    @JacocoIgnore(ignore = false, key = "isSupportExposureModeAdjust", type = 2)
    public final void updateExposureModeAssociateParam(int i10) {
        if (((D0) Z.a.a().v(D0.class)).f11192h) {
            W0 w0A = Z.a.a();
            C1311m0 c1311m0 = (C1311m0) w0A.v(C1311m0.class);
            A0 a02 = (A0) w0A.v(A0.class);
            F0 f02 = (F0) w0A.v(F0.class);
            c1311m0.f11301s0 = !c1311m0.D();
            a02.getClass();
            a02.f11171c = !A0.n(i10);
            f02.getClass();
            f02.f11208a = !F0.g(i10);
            updateResetView();
            RecyclerView recyclerView = this.f14312c;
            if (recyclerView != null) {
                recyclerView.post(new F(this, 29));
            }
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateLayout4GalleryMode(View view, @Nullable Bundle bundle) {
        super.updateLayout4GalleryMode(view, bundle);
        ImageView imageView = this.f14317j;
        if (imageView != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) imageView.getLayoutParams();
            layoutParams.gravity = 8388627;
            layoutParams.topMargin = 0;
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateLayout4LaptopMode(View view, @Nullable Bundle bundle) {
        ImageView imageView = this.f14317j;
        if (imageView != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) imageView.getLayoutParams();
            layoutParams.gravity = 8388691;
            layoutParams.bottomMargin = getResources().getDimensionPixelSize(R.dimen.cdo);
            layoutParams.leftMargin = getResources().getDimensionPixelSize(R.dimen.cdp);
        }
        ((FrameLayout.LayoutParams) this.f14311a.getLayoutParams()).height = -2;
        ((FrameLayout.LayoutParams) this.f14312c.getLayoutParams()).gravity = 8388627;
    }

    public final void updateResetView() {
        boolean z4;
        if (this.f14317j == null) {
            return;
        }
        if (this.f14313f == null) {
            z4 = false;
        } else {
            for (int i10 = 0; i10 < this.f14313f.size(); i10++) {
                if (this.f14313f.get(i10) != null && ((c) this.f14313f.get(i10)).isModified(this.mCurrentMode)) {
                    z4 = true;
                    break;
                }
            }
            z4 = false;
        }
        this.f14317j.setAlpha(z4 ? 1.0f : 0.5f);
        this.f14317j.setEnabled(z4);
        this.f14317j.setFocusable(false);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateView(View view, @Nullable Bundle bundle) {
    }

    @Override // com.android.camera.fragment.AbstractFragment
    @JacocoIgnore(ignore = false, key = "isPad", type = 0)
    public final void updateView4Pad(View view, @Nullable Bundle bundle) {
        view.setLayoutDirection(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f14312c.getLayoutParams();
        layoutParams.width = getResources().getDimensionPixelSize(R.dimen.d60);
        layoutParams.height = -2;
        layoutParams.gravity = GravityCompat.START;
        layoutParams.bottomMargin = getResources().getDimensionPixelSize(R.dimen.d7n) + getResources().getDimensionPixelSize(R.dimen.d5x);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.f14311a.getLayoutParams();
        layoutParams2.width = getResources().getDimensionPixelSize(R.dimen.d60);
        layoutParams2.gravity = 80;
        layoutParams2.leftMargin = getResources().getDimensionPixelSize(R.dimen.d5z);
        ImageView imageView = this.f14317j;
        if (imageView != null) {
            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) imageView.getLayoutParams();
            layoutParams3.gravity = 80;
            layoutParams3.leftMargin = getResources().getDimensionPixelSize(R.dimen.ccm) / 2;
        }
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        if (C3594c.d()) {
            layoutParams2.gravity = 48;
            layoutParams2.leftMargin = getResources().getDimensionPixelSize(R.dimen.ccv);
            layoutParams2.topMargin = getResources().getDimensionPixelSize(R.dimen.ccw);
            int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.ccn);
            if (this.mCurrentMode == 180) {
                this.f14318k.setVisibility(4);
            } else {
                this.f14318k.setVisibility(0);
                this.f14318k.setOnClickListener(this);
                FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) this.f14318k.getLayoutParams();
                layoutParams4.leftMargin = getResources().getDimensionPixelSize(R.dimen.ccm);
                layoutParams4.topMargin = dimensionPixelSize;
            }
        }
        this.d.setScrollEnabled(false);
        this.d.setOrientation(1);
        if (this.f14312c.getItemDecorationCount() > 0) {
            this.f14312c.removeItemDecoration(this.f14323p);
        }
        this.f14312c.addItemDecoration(this.f14323p);
        this.f14312c.setLayoutManager(this.d);
        this.f14312c.setAdapter(this.f14320m);
    }

    public final boolean yh() {
        View view = this.f14311a;
        return view != null && view.getVisibility() == 0;
    }
}
