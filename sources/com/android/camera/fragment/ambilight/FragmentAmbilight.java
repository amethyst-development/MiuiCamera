package com.android.camera.fragment.ambilight;

import A.C0628t2;
import A.E;
import A3.C0668c;
import A3.C0736w;
import Mf.f;
import S3.g;
import T.a;
import T1.b;
import V3.InterfaceC1066e;
import V3.InterfaceC1068f;
import V3.d1;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import b0.C1296f;
import b0.H;
import b0.W0;
import com.android.camera.R;
import com.android.camera.fragment.BasePanelFragment;
import com.android.camera.fragment.DefaultItemAnimator;
import com.android.camera.fragment.beauty.LinearLayoutManagerWrapper;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import com.android.camera.module.AmbilightModule;
import com.android.camera.ui.EdgeGradientView;
import com.android.camera2.compat.theme.custom.cv.cvlens.CvLensAdapter;
import e0.q;
import io.reactivex.Completable;
import java.lang.reflect.GenericDeclaration;
import java.util.List;
import s0.C3290b;
import s0.C3294f;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentAmbilight extends BasePanelFragment implements InterfaceC1068f, d1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public RecyclerView f13518a;
    public LinearLayout b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public LinearLayoutManagerWrapper f13519c;
    public int d;
    public LinearLayout e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public C1296f f13521g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public CvLensAdapter f13522h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f13524j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public TextView f13525k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public CvLensAdapter.CvLensItemPadding f13526l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f13527m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public EdgeGradientView f13528n;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f13520f = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f13523i = true;

    public class a extends RecyclerView.OnScrollListener {
    }

    public final void Cf(int i10, View view) {
        if (isEnableClick()) {
            if (this.d == i10 && this.f13523i && view != null) {
                if (C0628t2.f402f.d && isAdded()) {
                    view.sendAccessibilityEvent(32768);
                    return;
                }
                return;
            }
            String str = this.TAG;
            StringBuilder sbG = f.g(i10, "onItemSelected: index = ", ", mCurrentMode = ");
            sbG.append(this.mCurrentMode);
            sbG.append(", DataRepository.dataItemGlobal().getCurrentMode() = ");
            q qVarF = Z.a.f();
            sbG.append(qVarF.B(qVarF.f21573r));
            LogU.i(str, sbG.toString());
            try {
                String str2 = this.f13521g.getItems().get(i10).f12804p;
                int i11 = this.f13521g.i(this.mCurrentMode);
                C1296f c1296f = this.f13521g;
                c1296f.setComponentValue(this.mCurrentMode, String.valueOf(Integer.valueOf(c1296f.getItems().get(i10 >= c1296f.getItems().size() ? 0 : i10).f12804p).intValue()));
                this.f13527m = Integer.parseInt(str2);
                Yf(i10);
                InterfaceC1066e.impl().ifPresent(new b(this, i11, 0));
                z6();
            } catch (NumberFormatException e) {
                Log.e(this.TAG, "invalid filter id: " + e.getMessage(), new Object[0]);
            }
        }
    }

    @Override // V3.d1
    public final void Y6() {
        int i10 = this.mCurrentMode;
        if (i10 == 187 || i10 == 191) {
            z6();
        }
    }

    @JacocoForceIgnore
    public final void Yf(int i10) {
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        View view;
        C1296f c1296f;
        if (i10 == -1 || i10 == this.d) {
            return;
        }
        if (C3290b.U()) {
            if (i10 == 0) {
                this.f13528n.setEdgeFlags(2);
            } else if (i10 == this.f13522h.getItemCount() - 1) {
                this.f13528n.setEdgeFlags(8);
            } else {
                this.f13528n.setEdgeFlags(10);
            }
        }
        int i11 = this.d;
        this.f13520f = i11;
        this.d = i10;
        int i12 = R.string.fow;
        if (i11 > -1) {
            if (C0628t2.f402f.d && (c1296f = this.f13521g) != null) {
                int i13 = c1296f.getItems().get(this.f13520f).f12799k;
                RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition2 = this.f13518a.findViewHolderForAdapterPosition(this.f13520f);
                if (viewHolderFindViewHolderForAdapterPosition2 != null) {
                    View view2 = viewHolderFindViewHolderForAdapterPosition2.itemView;
                    if (i13 <= 0) {
                        i13 = R.string.fow;
                    }
                    view2.setContentDescription(getString(i13));
                }
            }
            this.f13522h.notifyItemChanged(this.f13520f, Boolean.FALSE);
        }
        if (this.d > -1) {
            C1296f c1296f2 = this.f13521g;
            if (c1296f2 != null) {
                int i14 = c1296f2.getItems().get(this.d).f12799k;
                StringBuilder sb2 = new StringBuilder("selectItem ");
                sb2.append(getString(i14 > 0 ? i14 : R.string.fow));
                LogU.i(this.TAG, sb2.toString());
                C0628t2 c0628t2 = C0628t2.f402f;
                if (c0628t2.d && (viewHolderFindViewHolderForAdapterPosition = this.f13518a.findViewHolderForAdapterPosition(this.d)) != null && isAdded() && (view = viewHolderFindViewHolderForAdapterPosition.itemView) != null) {
                    StringBuilder sb3 = new StringBuilder();
                    if (i14 > 0) {
                        i12 = i14;
                    }
                    sb3.append(getString(i12));
                    sb3.append(", ");
                    sb3.append(getString(R.string.eu1));
                    view.setContentDescription(sb3.toString());
                    if (c0628t2.d) {
                        view.postDelayed(new B2.a(1, this, view), 100L);
                    }
                }
            }
            this.f13522h.notifyItemChanged(this.d, Boolean.TRUE);
        }
        this.f13522h.scrollIfNeed(i10);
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
        c0102a.e = 0;
        c0102a.f8493f = 8;
        c0102a.d = 10;
        return c0102a.a();
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public final int getB() {
        return 16777200;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return R.layout.e9o;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "FragmentAmbilight";
    }

    @Override // com.android.camera.fragment.AbstractFragment
    @JacocoForceIgnore
    public final int getPADLayoutResourceId() {
        return R.layout.e9p;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public final void initView(@NonNull View view) {
        W0 w0A;
        GenericDeclaration genericDeclaration;
        super.initView(view);
        this.e = (LinearLayout) view.findViewById(R.id.ambilight_scenes_list_root);
        this.f13518a = (RecyclerView) view.findViewById(R.id.ambilight_scenes_list);
        this.b = (LinearLayout) view.findViewById(R.id.ambilight_scenes_selector);
        this.f13525k = (TextView) view.findViewById(R.id.debug_info);
        DefaultItemAnimator defaultItemAnimator = new DefaultItemAnimator();
        defaultItemAnimator.setChangeDuration(150L);
        defaultItemAnimator.setMoveDuration(150L);
        defaultItemAnimator.setAddDuration(150L);
        this.f13518a.setItemAnimator(defaultItemAnimator);
        LinearLayoutManagerWrapper linearLayoutManagerWrapper = new LinearLayoutManagerWrapper(getContext(), AmbilightModule.ALGO_XML_FOLDER_NAME);
        this.f13519c = linearLayoutManagerWrapper;
        linearLayoutManagerWrapper.setOrientation(0);
        this.f13518a.setLayoutManager(this.f13519c);
        Context context = getContext();
        if (this.mCurrentMode == 187) {
            w0A = Z.a.a();
            genericDeclaration = C1296f.class;
        } else {
            w0A = Z.a.a();
            genericDeclaration = H.class;
        }
        this.f13521g = (C1296f) w0A.v(genericDeclaration);
        this.f13528n = (EdgeGradientView) view.findViewById(R.id.ambilight_spring_layout);
        CvLensAdapter cvLensAdapter = new CvLensAdapter(context, this.f13521g, this.mCurrentMode);
        this.f13522h = cvLensAdapter;
        cvLensAdapter.setOnItemSelectListener(new Sc.f(this, 1));
        this.f13518a.setAdapter(this.f13522h);
        this.f13518a.addOnScrollListener(new a());
        if (this.f13526l == null) {
            CvLensAdapter.CvLensItemPadding cvLensItemPadding = new CvLensAdapter.CvLensItemPadding(context);
            this.f13526l = cvLensItemPadding;
            this.f13518a.addItemDecoration(cvLensItemPadding);
        }
        provideAnimateElement(this.mCurrentMode, null, 2);
    }

    @Override // androidx.fragment.app.Fragment, V3.InterfaceC1069f0
    public final boolean isShowing() {
        return this.b.getVisibility() == 0;
    }

    @Override // V3.InterfaceC1068f
    @JacocoForceIgnore
    public final void ka(String str) {
        if (this.f13525k.getVisibility() != 0) {
            this.f13525k.setVisibility(0);
        }
        this.f13525k.setText(str);
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    @JacocoForceIgnore
    public final void notifyAfterFrameAvailable(int i10) {
        super.notifyAfterFrameAvailable(i10);
        if (i10 == 4 || i10 == 8) {
            return;
        }
        z6();
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void notifyDataChanged(int i10, int i11) {
        super.notifyDataChanged(i10, i11);
        if (i10 == 5) {
            this.f13518a.suppressLayout(true);
            this.f13518a.suppressLayout(false);
        }
    }

    @Override // com.android.camera.fragment.BaseFragment, com.android.camera.fragment.AbstractFragment
    @JacocoForceIgnore
    public final void notifyLayoutChange() {
        InterfaceC1066e.impl().ifPresent(new E(26));
        super.notifyLayoutChange();
    }

    @Override // com.android.camera.fragment.AbstractFragment
    @JacocoForceIgnore
    public final boolean notifyLayoutResetType() {
        return true;
    }

    @Override // com.android.camera.fragment.BasePanelFragment, V3.Y
    public final boolean onBackEvent(int i10) {
        LinearLayout linearLayout = this.b;
        if (linearLayout == null || linearLayout.getVisibility() != 0 || i10 == 3) {
            return false;
        }
        if ((i10 == 2 || i10 == 1) && this.f13524j) {
            return false;
        }
        z6();
        InterfaceC1066e.impl().ifPresent(new C0668c(27));
        G4.a.e("attr_template", Boolean.FALSE, "click", "icon");
        return super.onBackEvent(i10);
    }

    @Override // V3.InterfaceC1068f
    public final void onRecordingPrepare() {
        this.f13524j = true;
        this.e.setVisibility(4);
    }

    @Override // V3.InterfaceC1068f
    public final void onRecordingStop() {
        this.f13524j = false;
        O.a.d(this.b);
        this.e.setVisibility(0);
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    @JacocoForceIgnore
    public final void provideAnimateElement(int i10, List<Completable> list, int i11) {
        super.provideAnimateElement(i10, list, i11);
        if ((i11 & 512) == 512) {
            this.f13519c.scrollToPositionWithOffset(Math.max(0, this.d), getResources().getDimensionPixelSize(R.dimen.ddi));
            return;
        }
        if ((i11 & 256) == 256) {
            return;
        }
        int i12 = this.mCurrentMode;
        if (i12 != 191 && i12 != 187) {
            onBackEvent(5);
            return;
        }
        this.e.setVisibility(0);
        C1296f c1296f = (C1296f) Z.a.a().v(C1296f.class);
        H h10 = (H) Z.a.a().v(H.class);
        int i13 = this.mCurrentMode;
        int iH = i13 == 187 ? c1296f.h(i13) : h10.h(i13);
        Yf(iH);
        Cf(iH, null);
    }

    @Override // com.android.camera.fragment.BasePanelFragment, com.android.camera.fragment.AbstractFragment
    public final void register(S3.f fVar) {
        super.register(fVar);
        g gVar = (g) fVar;
        gVar.a(InterfaceC1068f.class, this);
        gVar.a(d1.class, this);
    }

    @Override // com.android.camera.fragment.BasePanelFragment, com.android.camera.fragment.AbstractFragment
    public final void unRegister(S3.f fVar) {
        super.unRegister(fVar);
        g gVar = (g) fVar;
        gVar.b(InterfaceC1068f.class, this);
        gVar.b(d1.class, this);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    @JacocoForceIgnore
    public final void updateLayout4GalleryMode(View view, @Nullable Bundle bundle) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.height = -1;
        layoutParams.width = -1;
        view.setLayoutParams(layoutParams);
        ((LinearLayout) view).setGravity(80);
        view.setPadding(0, 0, 0, C3290b.i());
        this.f13528n.setEdgeFlags(0);
        this.f13519c.setOrientation(0);
        this.f13519c.setReverseLayout(false);
        this.f13518a.setLayoutManager(this.f13519c);
        this.f13518a.removeItemDecoration(this.f13526l);
        this.f13518a.addItemDecoration(this.f13526l);
        this.b.getLayoutParams().height = -2;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    @JacocoForceIgnore
    public final void updateLayout4LaptopMode(View view, @Nullable Bundle bundle) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.height = -1;
        layoutParams.width = -1;
        view.setLayoutParams(layoutParams);
        ((LinearLayout) view).setGravity(80);
        view.setPadding(0, 0, 0, getResources().getDimensionPixelSize(R.dimen.c1d) + C3290b.i());
        this.f13519c.setOrientation(0);
        this.f13519c.setReverseLayout(false);
        this.f13518a.setLayoutManager(this.f13519c);
        this.f13518a.removeItemDecoration(this.f13526l);
        this.f13518a.addItemDecoration(this.f13526l);
        this.f13528n.setEdgeFlags(0);
        this.b.getLayoutParams().height = -2;
        new LinearLayout.LayoutParams(-2, -2).gravity = 17;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateView4Normal(View view, @Nullable Bundle bundle) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        layoutParams.bottomMargin = C3290b.z();
        layoutParams.gravity = 80;
        layoutParams.setMarginStart(C3290b.v());
        layoutParams.setMarginEnd(C3290b.u());
        this.f13528n.setEdgeFlags(0);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    @JacocoForceIgnore
    public final void updateView4Pad(View view, @Nullable Bundle bundle) {
        boolean z4 = C3294f.f28108n;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.height = -1;
        layoutParams.width = getResources().getDimensionPixelSize(R.dimen.d3u);
        view.setLayoutParams(layoutParams);
        ((LinearLayout) view).setGravity(16);
        view.setPadding(getResources().getDimensionPixelSize(R.dimen.d3v), 0, 0, 0);
        if (z4) {
            view.setPadding(getResources().getDimensionPixelSize(R.dimen.d3t), 0, 0, 0);
        }
        this.f13528n.setEdgeHeight(getResources().getDimensionPixelSize(R.dimen.b_i));
        int i10 = this.d;
        if (i10 == 0) {
            this.f13528n.setEdgeFlags(2);
        } else if (i10 == this.f13522h.getItemCount() - 1) {
            this.f13528n.setEdgeFlags(8);
        } else {
            this.f13528n.setEdgeFlags(10);
        }
        this.f13519c.setOrientation(1);
        this.f13519c.setReverseLayout(true);
        this.f13518a.setLayoutManager(this.f13519c);
        this.f13518a.removeItemDecoration(this.f13526l);
        this.b.getLayoutParams().height = getResources().getDimensionPixelSize(R.dimen.d3s) * 4;
    }

    @Override // V3.InterfaceC1068f
    public final void z6() {
        if (this.f13524j || !isAdded()) {
            return;
        }
        InterfaceC1066e.impl().ifPresent(new C0736w(this, 9));
    }
}
