package com.android.camera.ui.lut;

import A.C0597n0;
import A.P;
import A.P0;
import A.b4;
import A3.C0677e0;
import A3.C0722r0;
import E2.r;
import H4.d;
import Ib.g;
import Ib.i;
import V1.C1056g;
import V3.B;
import V3.InterfaceC1065d0;
import V3.c1;
import Xb.C1111a;
import Xb.I;
import android.os.Bundle;
import android.view.View;
import android.webkit.MimeTypeMap;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.ActivityBase;
import com.android.camera.R;
import com.android.camera.features.mode.capture.f;
import com.android.camera.fragment.BasePanelFragment;
import com.android.camera.fragment.beauty.BaseImageTextAdapter;
import com.android.camera.fragment.beauty.LinearLayoutManagerWrapper;
import com.android.camera.fragment.s;
import com.android.camera.log.LogU;
import com.android.camera.ui.lut.b;
import com.google.mlkit.common.MlKitException;
import com.xiaomi.camera.basic.Global;
import e0.q;
import f0.n0;
import io.reactivex.Completable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import miuix.appcompat.app.AlertDialog;
import r5.c;
import s0.C3290b;
import s0.C3294f;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentLut extends BasePanelFragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public FrameLayout f16929a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public n0 f16930c;
    public FrameLayout d;
    public FrameLayout e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public RecyclerView f16931f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public LinearLayoutManagerWrapper f16932g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public VideoLogLutAdapter f16933h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f16934i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public AlertDialog f16936k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f16937l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f16938m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f16939n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public List<b> f16940o;
    public int b = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f16935j = false;

    public class a extends RecyclerView.OnScrollListener {
        public a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public final void onScrollStateChanged(@NonNull RecyclerView recyclerView, int i10) {
            super.onScrollStateChanged(recyclerView, i10);
            FragmentLut fragmentLut = FragmentLut.this;
            fragmentLut.zh(fragmentLut.f16934i);
        }
    }

    public static void Cf(FragmentLut fragmentLut) {
        LogU.i(fragmentLut.TAG, "showTipDialog onClick negative");
        AlertDialog alertDialog = fragmentLut.f16936k;
        if (alertDialog == null || !alertDialog.isShowing()) {
            return;
        }
        fragmentLut.f16936k.dismiss();
    }

    public static void Yf(FragmentLut fragmentLut) {
        LogU.i(fragmentLut.TAG, "showTipDialog onClick positive");
        AlertDialog alertDialog = fragmentLut.f16936k;
        P.i("pref_camera_pro_video_log_format_lut", alertDialog != null && alertDialog.g());
        AlertDialog alertDialog2 = fragmentLut.f16936k;
        if (alertDialog2 != null && alertDialog2.isShowing()) {
            fragmentLut.f16936k.dismiss();
        }
        fragmentLut.gotoFileExplorer();
    }

    public static void ti(String str) {
        i iVar = new i();
        iVar.f3746a = "key_common";
        g gVar = new g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        iVar.a(new d(str, null, "click", null));
        iVar.d();
    }

    public final boolean Eg() {
        if (C3290b.U()) {
            this.f16938m = this.f16931f.getHeight();
            this.f16939n = getResources().getDimensionPixelSize(R.dimen.dr5);
        } else {
            this.f16938m = getResources().getDisplayMetrics().widthPixels;
            this.f16939n = getResources().getDimensionPixelSize(R.dimen.ddo);
        }
        return this.f16938m < getResources().getDimensionPixelSize(R.dimen.ddi) + (this.f16933h.getItemCount() * this.f16939n);
    }

    public final void Fh() {
        zh(this.f16934i);
        n0 n0Var = this.f16930c;
        int i10 = this.f16934i;
        com.android.camera.ui.lut.a aVar = n0Var.f21904a;
        if (aVar != null) {
            aVar.f(i10);
        }
        this.f16934i = 0;
        this.mHeight = 0;
        getHeight();
        this.f16933h.setSelectedIndex(this.f16934i);
        this.f16933h.notifyDataSetChanged();
        ri(this.f16934i);
        ah().scrollToPosition(this.f16934i);
        ah().setScrollEnabled(Eg());
        ti("import_text_delete");
    }

    public final void Zh(int i10, boolean z4) {
        int size = this.f16930c.h(this.mCurrentMode).getList().size();
        if (i10 != 1) {
            this.f16934i = i10;
            String str = i10 == 0 ? "none" : i10 == size - 1 ? "709" : "import";
            LogU.i(this.TAG, "onSelectedItem: index = " + i10 + "; lut = " + str);
            ti(str);
            ri(this.f16934i);
            this.f16933h.scrollIfNeed(this.f16934i);
            return;
        }
        if (size >= com.android.camera.ui.lut.a.b) {
            b4.e(getContext(), getResources().getString(R.string.gai, 30), false);
            return;
        }
        if (getActivity() != null) {
            if (this.f16935j) {
                gotoFileExplorer();
            } else {
                AlertDialog alertDialog = this.f16936k;
                if (alertDialog == null || !alertDialog.isShowing()) {
                    AlertDialog.a aVar = new AlertDialog.a(getActivity());
                    aVar.H(R.string.gag);
                    aVar.d(true);
                    aVar.n(R.string.gad);
                    aVar.e(getString(R.string.gae), false);
                    aVar.B(R.string.gah, new Nc.i(this, 1));
                    aVar.s(R.string.gab, new r(this, 1));
                    this.f16936k = aVar.L();
                }
            }
        }
        ti("import_text");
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
    public final LinearLayoutManagerWrapper ah() {
        if (this.f16932g == null) {
            LinearLayoutManagerWrapper linearLayoutManagerWrapper = new LinearLayoutManagerWrapper(getContext(), "lut_list");
            this.f16932g = linearLayoutManagerWrapper;
            linearLayoutManagerWrapper.setScrollEnabled(Eg());
            this.f16932g.setOrientation(C3290b.U() ? 1 : 0);
            this.f16932g.setReverseLayout(C3290b.U());
        }
        return this.f16932g;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    public final void configFragmentData(T.b bVar) {
        super.configFragmentData(bVar);
        bVar.a(4, new int[0]);
        bVar.a(6, new int[0]);
        bVar.a(2, new int[0]);
    }

    @Override // com.android.camera.fragment.BasePanelFragment
    public final int getBottomMenuInfo() {
        return 226;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public final int getB() {
        return MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return R.layout.ebj;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "FragmentLut";
    }

    public final void gotoFileExplorer() {
        this.f16930c.b = true;
        ActivityBase activityBase = (ActivityBase) getActivity();
        if (activityBase != null) {
            C1111a.c(activityBase, new String[]{MimeTypeMap.getSingleton().getMimeTypeFromExtension("cube")}, 35895);
        }
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public final void initView(@NonNull View view) {
        super.initView(view);
        c.b(view);
        this.f16929a = (FrameLayout) view;
        FrameLayout frameLayout = (FrameLayout) view.findViewById(R.id.video_log_lut_delete_view);
        this.e = frameLayout;
        frameLayout.setOnClickListener(new N2.a(this, 6));
        this.d = (FrameLayout) view.findViewById(R.id.pro_video_log_lut_frame_layout);
        this.f16931f = (RecyclerView) view.findViewById(R.id.pro_video_log_lut_item_list);
        VideoLogLutAdapter videoLogLutAdapter = new VideoLogLutAdapter(getContext(), yh());
        videoLogLutAdapter.f16942a = this;
        this.f16933h = videoLogLutAdapter;
        this.f16931f.setLayoutManager(ah());
        this.f16931f.addOnScrollListener(new a());
        this.f16931f.addItemDecoration(new BaseImageTextAdapter.ImageTextItemPadding(getContext()));
        this.b = 1;
        FrameLayout frameLayout2 = this.d;
        if (frameLayout2 != null && this.f16929a != null) {
            frameLayout2.setVisibility(0);
            c1.impl().ifPresent(new C0722r0(true, 4));
        }
        c1.impl().ifPresent(new C0722r0(true, 4));
        int iG = this.f16930c.g();
        this.f16934i = iG;
        this.f16933h.setSelectedIndex(iG);
        this.f16931f.setAdapter(this.f16933h);
        ri(this.f16934i);
        ti("attr_lut_button");
        this.f16930c.b = false;
        mi(this.f16934i);
    }

    @Override // com.android.camera.fragment.BasePanelFragment
    public final List<String> mapItemsToStringList() {
        String string;
        ArrayList arrayList = new ArrayList();
        List<b> listYh = yh();
        for (int i10 = 0; i10 < listYh.size(); i10++) {
            int i11 = listYh.get(i10).d.b;
            if (i11 == 0) {
                string = Global.getApplication().getResources().getString(R.string.gaj);
            } else if (i11 == 1) {
                string = Global.getApplication().getResources().getString(R.string.gaa);
            } else if (i11 != 3) {
                b.a aVar = listYh.get(i10).d;
                string = aVar == null ? null : aVar.f16951f;
            } else {
                string = Global.getApplication().getResources().getString(((P0.d) com.android.camera.ui.lut.a.e().get((com.android.camera.ui.lut.a.f16945a - listYh.size()) + i10)).f6483c);
            }
            arrayList.add(string);
        }
        return arrayList;
    }

    public final void mi(int i10) {
        int dimensionPixelSize;
        if (this.f16933h != null) {
            if (C3290b.U()) {
                dimensionPixelSize = (getResources().getDimensionPixelSize(R.dimen.ce7) + this.f16939n) / 2;
            } else {
                dimensionPixelSize = (getResources().getDimensionPixelSize(R.dimen.ddi) + (C3290b.l() - this.f16939n)) / 2;
            }
            this.f16933h.notifyDataSetChanged();
            ah().scrollToPositionWithOffset(i10, dimensionPixelSize);
        }
    }

    @Override // com.android.camera.fragment.BaseFragment
    /* JADX INFO: renamed from: onExclusionCallback */
    public final void lambda$exclusiveRequest$1(boolean z4) {
        c1.impl().ifPresent(new f(25));
        if (z4) {
            return;
        }
        int iG = this.f16930c.g();
        this.f16930c.getClass();
        if (iG == 0) {
            c1.impl().ifPresent(new C0722r0(false, 4));
        }
        B.impl().ifPresent(new P0(28));
    }

    @Override // com.android.camera.fragment.BasePanelFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        AlertDialog alertDialog = this.f16936k;
        if (alertDialog == null || !alertDialog.isShowing()) {
            return;
        }
        this.f16936k.dismiss();
    }

    @Override // com.android.camera.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        this.f16935j = Z.a.f().g("pref_camera_pro_video_log_format_lut", false);
        this.f16937l = I.b(getContext());
        this.f16933h.setSelectedIndex(this.f16934i);
        mi(this.f16934i);
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideAnimateElement(int i10, List<Completable> list, int i11) {
        n0 n0Var;
        super.provideAnimateElement(i10, list, i11);
        if (this.b == -1 || (i11 & 256) == 256 || i11 == 64) {
            return;
        }
        onBackEvent(4);
        if (i11 != 4 || (n0Var = this.f16930c) == null) {
            return;
        }
        n0Var.b = false;
    }

    public final void ri(int i10) {
        this.f16930c.j(i10);
        B.impl().ifPresent(new s(25, (byte) 0));
    }

    public final void si(boolean z4) {
        int i10 = z4 ? 1 : 3;
        if (((Boolean) InterfaceC1065d0.impl().map(new C0597n0(28)).orElse(Boolean.FALSE)).booleanValue()) {
            InterfaceC1065d0.impl().ifPresent(new C0677e0(this, i10, 3));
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
    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateView(View view, @Nullable Bundle bundle) {
        super.updateView(view, bundle);
        FrameLayout frameLayout = this.e;
        if (frameLayout != null && frameLayout.getVisibility() == 0) {
            this.e.setVisibility(8);
        }
        if (this.f16933h != null) {
            if (!C3290b.P()) {
                C3290b.U();
            }
            this.f16933h.notifyItemChanged(0);
            this.f16933h.notifyItemChanged(1);
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f16929a.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new FrameLayout.LayoutParams(-2, -2);
        }
        if (C3290b.U()) {
            layoutParams.height = getResources().getDimensionPixelSize(R.dimen.bv2) * 5;
            layoutParams.width = -2;
            layoutParams.gravity = 80;
            if (C3294f.f28108n) {
                layoutParams.bottomMargin = getResources().getDimensionPixelSize(R.dimen.d44) + androidx.constraintlayout.core.a.d(0, C3294f.f28100f, 2);
            } else {
                layoutParams.bottomMargin = getResources().getDimensionPixelSize(R.dimen.d43) + androidx.constraintlayout.core.a.d(4, C3294f.f28100f, 2);
            }
        } else {
            layoutParams.height = -2;
            layoutParams.width = C3290b.l();
            layoutParams.gravity = 81;
            if (C3290b.P()) {
                FrameLayout.LayoutParams layoutParamsA = C1056g.a(getContext(), 8, C3294f.f28108n);
                layoutParams.bottomMargin = getResources().getDimensionPixelSize(R.dimen.c1t) + layoutParamsA.bottomMargin + layoutParamsA.height;
            } else {
                layoutParams.bottomMargin = C3290b.z();
            }
            if (this.mCurrentMode == 164) {
                layoutParams.bottomMargin = getResources().getDimensionPixelSize(R.dimen.bh2) + C3290b.h();
            }
            this.f16929a.setTranslationY(0.0f);
        }
        this.f16929a.setLayoutParams(layoutParams);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.d.getLayoutParams();
        LinearLayoutManagerWrapper linearLayoutManagerWrapper = this.f16932g;
        if (linearLayoutManagerWrapper != null) {
            linearLayoutManagerWrapper.setScrollEnabled(Eg());
            this.f16932g.setOrientation(C3290b.U() ? 1 : 0);
            this.f16932g.setReverseLayout(C3290b.U());
        }
        if (!C3290b.U()) {
            this.f16931f.setLayoutManager(ah());
            layoutParams2.width = -1;
            layoutParams2.height = -2;
            layoutParams2.gravity = 80;
            layoutParams2.leftMargin = 0;
            layoutParams2.rightMargin = 0;
            return;
        }
        this.f16931f.setLayoutManager(ah());
        layoutParams2.width = -2;
        layoutParams2.height = -1;
        layoutParams2.gravity = 3;
        if (C3294f.f28108n) {
            layoutParams2.leftMargin = C3290b.p(4).left;
        } else {
            layoutParams2.leftMargin = C3290b.p(0).left;
        }
        int i10 = c.i() + layoutParams2.leftMargin;
        layoutParams2.leftMargin = i10;
        layoutParams2.rightMargin = i10;
    }

    public final List<b> yh() {
        List<b> list = this.f16940o;
        if (list != null) {
            return list;
        }
        n0 n0Var = (n0) Z.a.i().v(n0.class);
        this.f16930c = n0Var;
        if (n0Var == null) {
            return new ArrayList();
        }
        q qVarF = Z.a.f();
        com.android.camera.ui.lut.a aVarH = n0Var.h(qVarF.B(qVarF.f21573r));
        if (aVarH == null) {
            return new ArrayList();
        }
        List<b> list2 = aVarH.getList();
        this.f16940o = list2;
        return list2;
    }

    public final void zh(int i10) {
        this.f16934i = i10;
        if (this.e.getVisibility() == 0) {
            this.e.setVisibility(8);
        }
        si(true);
    }
}
