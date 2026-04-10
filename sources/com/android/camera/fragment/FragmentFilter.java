package com.android.camera.fragment;

import A.InterfaceC0634u3;
import A.J2;
import A.RunnableC0621s0;
import A3.B2;
import Me.C0942i;
import a6.C1164c;
import android.content.Context;
import android.graphics.Rect;
import android.opengl.EGL14;
import android.opengl.EGLSurface;
import android.os.Bundle;
import android.os.Handler;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import b0.AbstractC1286a;
import b0.C1284B;
import c5.C1426a;
import com.android.camera.ActivityBase;
import com.android.camera.R;
import com.android.camera.effect.EffectController;
import com.android.camera.fragment.BaseFilterItemAdapter;
import com.android.camera.fragment.beauty.InterfaceC1498q;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera2.compat.theme.MiThemeCompat;
import com.android.camera2.compat.theme.custom.cv.FilterSelectViewCV;
import com.android.camera2.compat.theme.custom.cv.RealtimeEffectItemAdapter;
import com.android.camera2.compat.theme.custom.mm.filter.BaseFilterFragment;
import com.xiaomi.gl.MIGL;
import com.xiaomi.gl.MIGLUtil;
import com.xiaomi.gl.core.MIEGL;
import com.xiaomi.renderengine.log.LogRE;
import f6.C2341f;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import o5.C3090f;
import s0.C3290b;
import s0.C3294f;
import s0.C3299k;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentFilter extends BaseFilterFragment implements Be.n, InterfaceC0634u3, InterfaceC1498q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f13336a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Ge.k f13337c;
    public boolean d;
    public boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public B2 f13338f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Ee.a f13339g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public LinearLayout f13340h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ImageView f13341i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public O f13342j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public TextureView f13343k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f13344l = true;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public RealtimeEffectItemAdapter.SurfaceRealTimeTextureListener f13345m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f13346n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f13347o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f13348p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f13349q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f13350r;

    public class a extends RecyclerView.OnScrollListener {
        public a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public final void onScrollStateChanged(RecyclerView recyclerView, int i10) {
            super.onScrollStateChanged(recyclerView, i10);
            FragmentFilter.this.f13344l = i10 == 0;
        }
    }

    public static void si(FragmentFilter fragmentFilter) {
        AbstractC1286a abstractC1286a;
        View viewFindSnapView;
        if (fragmentFilter.f13344l && fragmentFilter.mRecyclerView.isEnabled() && (abstractC1286a = fragmentFilter.mComponentFilter) != null) {
            abstractC1286a.getItems();
            if (Z3.a.b() || !Z3.a.g() || (viewFindSnapView = fragmentFilter.mRecyclerView.getSnapHelper().findSnapView(fragmentFilter.mLayoutManager)) == null) {
                return;
            }
            int childAdapterPosition = fragmentFilter.mRecyclerView.getChildAdapterPosition(viewFindSnapView);
            fragmentFilter.mRecyclerView.setOnclickStatus(true);
            if (fragmentFilter.isVerType() || C3290b.Y()) {
                fragmentFilter.mRecyclerView.smoothScrollBy(0, (childAdapterPosition - 1) * (fragmentFilter.getResources().getDimensionPixelSize(R.dimen.ddh) + fragmentFilter.getResources().getDimensionPixelSize(R.dimen.d65)), new Ui.g());
            } else {
                int dimensionPixelSize = fragmentFilter.getResources().getDimensionPixelSize(R.dimen.ddo);
                FilterSelectViewCV filterSelectViewCV = fragmentFilter.mRecyclerView;
                int i10 = childAdapterPosition - 1;
                if (!Xb.I.b(fragmentFilter.getContext())) {
                    i10 = -i10;
                }
                filterSelectViewCV.smoothScrollBy(i10 * dimensionPixelSize, 0, new Ui.g());
            }
            fragmentFilter.onFilterItemChange(0, true);
        }
    }

    public static void ti(FragmentFilter fragmentFilter) {
        Ee.a aVar = fragmentFilter.f13339g;
        if (aVar != null) {
            LogRE.d("CoverRenderEngine", "release start");
            LogRE.d("CoverRenderEngine", "release start on PicGL Thread");
            aVar.f2242g = Be.m.f1180a;
            Ce.b bVar = aVar.e;
            if (bVar != null) {
                bVar.e();
                aVar.e = null;
            }
            HashMap map = aVar.f2245j;
            for (Integer num : map.keySet()) {
                num.getClass();
                C0942i c0942i = (C0942i) map.get(num);
                if (c0942i != null) {
                    c0942i.d();
                }
            }
            Ke.a aVar2 = aVar.d;
            if (aVar2 != null) {
                aVar2.d();
                aVar.d = null;
            }
            Ke.a aVar3 = aVar.f2240c;
            if (aVar3 != null) {
                aVar3.d();
                aVar.f2240c = null;
            }
            map.clear();
            LogRE.d("CoverRenderEngine", "release end");
        }
        fragmentFilter.f13337c = null;
        fragmentFilter.f13339g = null;
        Log.d(fragmentFilter.TAG, "releaseGL end on GL thread", new Object[0]);
    }

    public static void ui(FragmentFilter fragmentFilter) {
        Ee.a aVar;
        ActivityBase activityBase = (ActivityBase) fragmentFilter.getContext();
        if (activityBase == null || (aVar = fragmentFilter.f13339g) == null || aVar.f2242g != Be.m.b) {
            return;
        }
        C3090f c3090f = activityBase.f11988k0;
        if ((c3090f != null ? c3090f.f27132p.f1154p : null) == null || activityBase.getSurfaceTexture().e()) {
            return;
        }
        Ee.a aVar2 = fragmentFilter.f13339g;
        int i10 = fragmentFilter.f13348p;
        int i11 = fragmentFilter.f13349q;
        Ce.b bVar = aVar2.e;
        if (bVar == null) {
            aVar2.e = new Ce.b(i10, i11);
            LogRE.d("CoverRenderEngine", "initFrameBuffer new: " + aVar2.e);
        } else if (bVar.d.getWidth() != i10 || aVar2.e.d.getHeight() != i11) {
            aVar2.e.e();
            aVar2.e = new Ce.b(i10, i11);
            LogRE.d("CoverRenderEngine", "initFrameBuffer resize: " + aVar2.e);
        }
        fragmentFilter.f13350r = true;
        for (int i12 = 0; i12 < fragmentFilter.mLayoutManager.getChildCount(); i12++) {
            View childAt = fragmentFilter.mLayoutManager.getChildAt(i12);
            RealtimeEffectItemAdapter.EffectRealtimeItemHolderCV effectRealtimeItemHolderCV = childAt != null ? (RealtimeEffectItemAdapter.EffectRealtimeItemHolderCV) fragmentFilter.mRecyclerView.getChildViewHolder(childAt) : null;
            if (effectRealtimeItemHolderCV != null) {
                synchronized (effectRealtimeItemHolderCV) {
                    try {
                        Ge.f eglSurface = effectRealtimeItemHolderCV.getEglSurface();
                        int layoutPosition = effectRealtimeItemHolderCV.getLayoutPosition() - 1;
                        if (eglSurface != null && layoutPosition != -1 && layoutPosition <= ((ArrayList) fragmentFilter.mComponentFilter.getItems()).size() - 1) {
                            fragmentFilter.vi(Integer.parseInt(((com.android.camera.data.data.d) ((ArrayList) fragmentFilter.mComponentFilter.getItems()).get(layoutPosition)).f12804p), eglSurface, c3090f);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        }
        Ge.f fVar = fragmentFilter.f13345m.mEglSurface;
        if (fVar != null) {
            fragmentFilter.vi(P0.d.f6479w, fVar, c3090f);
        }
    }

    @Override // com.android.camera.fragment.beauty.InterfaceC1498q
    public final String G3() {
        return "7";
    }

    @Override // com.android.camera.fragment.beauty.InterfaceC1498q
    public final boolean L2() {
        return P0.d.f6479w != Integer.parseInt(((com.android.camera.data.data.d) ((ArrayList) this.mComponentFilter.getItems()).get(this.mCurrentIndex)).f12804p);
    }

    @Override // A.InterfaceC0634u3
    public final void Q5(boolean z4) {
        if (getView() instanceof ViewGroup) {
            ((ViewGroup) getView()).setClipChildren(!z4);
        }
        if (getView() == null) {
            this.e = z4;
        }
    }

    @Override // com.android.camera2.compat.theme.custom.mm.filter.BaseFilterFragment
    public final AbstractC1286a getComponentConfigFilter() {
        List<Integer> list = C1284B.e;
        return (AbstractC1286a) Z.a.a().v(C1284B.class);
    }

    @Override // com.android.camera2.compat.theme.custom.mm.filter.BaseFilterFragment
    @NonNull
    public final BaseHeaderFilterItemAdapter getEffectItemAdapter() {
        return this.f13337c != null ? new RealtimeEffectItemAdapter(getContext(), this.mComponentFilter, this.d, this.f13337c.a()) : new RealtimeEffectItemAdapter(getContext(), this.mComponentFilter, this.d);
    }

    @Override // com.android.camera2.compat.theme.custom.mm.filter.BaseFilterFragment
    public final int getFilterNone() {
        return P0.d.f6479w;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.filter.BaseFilterFragment
    public String getFilterValue() {
        return this.mComponentFilter.getComponentValue(this.mCurrentMode);
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public String getLogTag() {
        return "FragmentFilter";
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getPADLayoutResourceId() {
        return R.layout.eaq;
    }

    public final void hideOriginalView() {
        this.f13343k.setAlpha(0.0f);
        this.f13341i.setVisibility(4);
        this.f13342j.a().setVisibility(C3290b.Y() ? 8 : 4);
        this.f13340h.setClickable(false);
    }

    public final void initOriginView(View view, com.android.camera.data.data.c cVar) {
        this.f13340h = (LinearLayout) view.findViewById(R.id.filter_original);
        this.f13341i = (ImageView) view.findViewById(R.id.effect_item_image);
        this.f13342j = MiThemeCompat.getImpl().getOperationPopUpNewStyle().initEffectNameItemView(this.f13340h);
        this.f13343k = (TextureView) view.findViewById(R.id.effect_item_realtime);
        this.f13340h.setImportantForAccessibility(0);
        this.f13340h.setOnClickListener(new Dh.d(this, 5));
        if (this.d) {
            Ge.k kVar = this.f13337c;
            if (kVar != null) {
                RealtimeEffectItemAdapter.SurfaceRealTimeTextureListener surfaceRealTimeTextureListener = new RealtimeEffectItemAdapter.SurfaceRealTimeTextureListener(kVar.a());
                this.f13345m = surfaceRealTimeTextureListener;
                this.f13343k.setSurfaceTextureListener(surfaceRealTimeTextureListener);
                this.f13343k.setRotation(this.mEffectItemAdapter.mDisplayRotation);
            }
        } else if (!cVar.getItems().isEmpty()) {
            if (P0.f.f(cVar.getItems().get(0).f12804p)) {
                this.mEffectItemAdapter.setImageDrawable(this.f13341i, cVar.getItems().get(0).f12811w);
            } else {
                this.f13341i.setImageResource(cVar.getItems().get(0).f12793c);
            }
        }
        this.f13342j.b(this.mFilterDataList, !cVar.getItems().isEmpty() && P0.f.f(cVar.getItems().get(0).f12804p));
        this.mEffectItemAdapter.updateEffectNameSelectState(this.f13342j, false);
        hideOriginalView();
    }

    @Override // com.android.camera2.compat.theme.custom.mm.filter.BaseFilterFragment, com.android.camera.fragment.beauty.BaseSlideViewPagerFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    @JacocoIgnore(ignore = false, key = "supportPictureCloudFilter", type = 0)
    public final void initView(@NonNull View view) {
        wi();
        this.d = yi();
        super.initView(view);
        Log.v(this.TAG, "initView " + this.e);
        if (this.e) {
            this.e = false;
            ((ViewGroup) view).setClipChildren(false);
        }
        this.mSpringBackLayout.E(new float[]{0.0f, 0.8f, 0.9f, 1.0f}, new int[]{ViewCompat.MEASURED_STATE_MASK, ViewCompat.MEASURED_STATE_MASK, -1728053248, 0});
        Context context = getContext();
        this.f13336a = context.getResources().getDimensionPixelSize(R.dimen.ddc);
        this.b = context.getResources().getDimensionPixelSize(R.dimen.ddc);
        int index = getIndex();
        AbstractC1286a abstractC1286a = this.mComponentFilter;
        if (this.mCurrentMode == 229) {
            this.mEffectItemAdapter.setDisplayRotation(-90);
        } else {
            this.mEffectItemAdapter.setDisplayRotation(0);
        }
        initOriginView(view, abstractC1286a);
        this.mRecyclerView.init(abstractC1286a, index, this);
        this.mRecyclerView.addOnScrollListener(new a());
        this.mRecyclerView.setOnScrollChangeListener(new View.OnScrollChangeListener() { // from class: com.android.camera.fragment.y
            @Override // android.view.View.OnScrollChangeListener
            public final void onScrollChange(View view2, int i10, int i11, int i12, int i13) {
                this.f15360a.setFilterEdgeFlags();
            }
        });
    }

    @Override // com.android.camera2.compat.theme.custom.mm.filter.BaseFilterFragment
    public final boolean isSupportCloudFilter() {
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.C1();
        return true;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.filter.BaseFilterFragment
    public final void notifyItemChanged(int i10, int i11) {
        super.notifyItemChanged(i10, i11);
        FilterSelectViewCV filterSelectViewCV = this.mRecyclerView;
        if (filterSelectViewCV == null || this.mEffectItemAdapter == null) {
            return;
        }
        BaseFilterItemAdapter.EffectItemHolder effectItemHolder = (BaseFilterItemAdapter.EffectItemHolder) filterSelectViewCV.findViewHolderForAdapterPosition(i10 + 1);
        if (effectItemHolder != null) {
            this.mEffectItemAdapter.updateEffectNameSelectState(effectItemHolder.mEffectName, false);
        }
        BaseFilterItemAdapter.EffectItemHolder effectItemHolder2 = (BaseFilterItemAdapter.EffectItemHolder) this.mRecyclerView.findViewHolderForAdapterPosition(i11 + 1);
        if (effectItemHolder2 != null) {
            this.mEffectItemAdapter.updateEffectNameSelectState(effectItemHolder2.mEffectName, true);
        }
    }

    @Override // com.android.camera2.compat.theme.custom.mm.filter.BaseFilterFragment, com.android.camera.fragment.beauty.BaseSlideViewPagerFragment, com.android.camera.fragment.AbstractFragment, com.android.camera.fragment.InterfaceC1480a
    public final void notifyThemeChanged(int i10, int i11) {
        super.notifyThemeChanged(i10, i11);
        BaseHeaderFilterItemAdapter baseHeaderFilterItemAdapter = this.mEffectItemAdapter;
        if (baseHeaderFilterItemAdapter != null) {
            baseHeaderFilterItemAdapter.updateEffectNameColor(this.f13342j);
        }
    }

    @Override // com.android.camera2.compat.theme.custom.mm.filter.BaseFilterFragment
    public final void onFilterItemSelected(int i10, boolean z4) {
        if (this.mComponentFilter != null) {
            super.onFilterItemSelected(i10, z4);
            return;
        }
        V3.B bA = V3.B.a();
        if (bA != null) {
            bA.Rg(P0.d.f6479w);
        }
        Log.e(this.TAG, "onFilterItemSelected: configChanges = null", new Object[0]);
    }

    @Override // com.android.camera.fragment.beauty.BaseSlideViewPagerFragment, com.android.camera.fragment.BasePanelFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        FragmentActivity activity = getActivity();
        if (activity instanceof ActivityBase) {
            ((ActivityBase) activity).f11988k0.v(this);
        }
        Log.d(this.TAG, "releaseGL start", new Object[0]);
        Ge.k kVar = this.f13337c;
        Handler handler = kVar != null ? kVar.b : null;
        if (handler != null) {
            handler.removeCallbacks(this.f13338f);
            handler.post(new RunnableC0621s0(this, 17));
        }
        Log.d(this.TAG, "releaseGL end", new Object[0]);
    }

    @Override // com.android.camera.fragment.BaseViewPagerFragment, com.android.camera.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        FragmentActivity activity = getActivity();
        if (activity instanceof ActivityBase) {
            ((ActivityBase) activity).f11988k0.l(this);
        }
        wi();
    }

    @Override // com.android.camera.fragment.BaseViewPagerFragment, com.android.camera.fragment.BasePanelFragment, com.android.camera.fragment.BaseFragment, com.android.camera.fragment.AbstractFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        updateCurrentIndex();
    }

    @Override // com.android.camera2.compat.theme.custom.mm.filter.BaseFilterFragment, com.android.camera.fragment.beauty.BaseSlideViewPagerFragment, com.android.camera.fragment.BaseViewPagerFragment
    public final void onViewCreatedAndJumpOut() {
        super.onViewCreatedAndJumpOut();
        this.mSelectedIndicator.setVisibility(8);
    }

    @Override // com.android.camera2.compat.theme.custom.mm.filter.BaseFilterFragment, com.android.camera.fragment.beauty.BaseSlideViewPagerFragment, com.android.camera.fragment.BaseViewPagerFragment
    public final void onViewCreatedAndVisibleToUser(boolean z4) {
        super.onViewCreatedAndVisibleToUser(z4);
        if (isAdded()) {
            updateCurrentIndex();
            this.mSelectedIndicator.setVisibility(0);
            xi();
        }
    }

    @Override // com.android.camera.fragment.beauty.BaseSlideViewPagerFragment, com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideRotateItem(List<View> list, int i10) {
        super.provideRotateItem(list, i10);
        if (this.mRecyclerView == null || this.mEffectItemAdapter == null) {
            return;
        }
        int iFindFirstVisibleItemPosition = this.mLayoutManager.findFirstVisibleItemPosition();
        int iFindLastVisibleItemPosition = this.mLayoutManager.findLastVisibleItemPosition();
        for (int i11 = 0; i11 < iFindFirstVisibleItemPosition; i11++) {
            this.mEffectItemAdapter.notifyItemChanged(i11);
        }
        while (true) {
            iFindLastVisibleItemPosition++;
            if (iFindLastVisibleItemPosition >= this.mEffectItemAdapter.getItemCount()) {
                return;
            } else {
                this.mEffectItemAdapter.notifyItemChanged(iFindLastVisibleItemPosition);
            }
        }
    }

    @Override // com.android.camera2.compat.theme.custom.mm.filter.BaseFilterFragment
    public void setEffect(int i10, int i11) {
        EffectController.q().M(i10, i11);
    }

    @Override // com.android.camera2.compat.theme.custom.mm.filter.BaseFilterFragment
    public void setFilter(String str, int i10, boolean z4) {
        if (isEnableClick()) {
            super.setFilter(str, i10, z4);
            if (z4) {
                ((f0.L) this.mComponentFilter).f21768c.put(str, Boolean.TRUE);
            }
            e0.q qVarF = Z.a.f();
            ((f0.L) this.mComponentFilter).l(qVarF.B(qVarF.f21573r), false);
            int i11 = Integer.parseInt(str);
            selectItem(i10 + 1);
            boolean z7 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.x1()) {
                C1164c.a(i11);
            }
            V3.B bA = V3.B.a();
            if (bA == null) {
                Log.e(this.TAG, "onItemSelected: configChanges = null", new Object[0]);
            } else {
                bA.Rg(i11);
            }
        }
    }

    public final void setFilterEdgeFlags() {
        if (this.mRecyclerView.getSnapHelper() != null) {
            int edgeFlags = this.mSpringBackLayout.getEdgeFlags();
            if (this.mLayoutManager.findFirstVisibleItemPosition() >= 0) {
                if (this.mLayoutManager.findFirstVisibleItemPosition() == 0) {
                    View viewFindViewByPosition = this.mLayoutManager.findViewByPosition(0);
                    if (viewFindViewByPosition != null) {
                        Rect rectG = C3290b.g(7);
                        if (C3290b.U() || C3290b.Y() || viewFindViewByPosition.getLeft() > (-((rectG.width() - getResources().getDimensionPixelSize(R.dimen.dhp)) / 2))) {
                        }
                    }
                    hideOriginalView();
                    this.mSpringBackLayout.setEdgeFlags(0);
                }
                this.f13343k.setAlpha(1.0f);
                int i10 = 8;
                this.f13342j.a().setVisibility(C3290b.Y() ? 8 : 0);
                this.f13341i.setVisibility(0);
                this.f13340h.setClickable(true);
                if (!C3290b.U() && !C3290b.Y()) {
                    i10 = Xb.I.b(getContext()) ? 4 : 1;
                }
                this.mSpringBackLayout.setEdgeFlags(i10);
            } else {
                hideOriginalView();
                this.mSpringBackLayout.setEdgeFlags(0);
            }
            if (this.mSpringBackLayout.getEdgeFlags() != edgeFlags) {
                this.mSpringBackLayout.invalidate();
            }
        }
    }

    @Override // com.android.camera2.compat.theme.custom.mm.filter.BaseFilterFragment, com.android.camera.fragment.BaseViewPagerFragment
    public final void toRightOrLeftSlideView(boolean z4) {
        super.toRightOrLeftSlideView(z4);
        if (isAdded()) {
            this.f13340h.startAnimation(AnimationUtils.loadAnimation(getContext(), z4 ? R.anim.bn : R.anim.bo));
        }
    }

    @Override // com.android.camera2.compat.theme.custom.mm.filter.BaseFilterFragment
    public void trackCloudFilterChanged(String str, boolean z4) {
        G4.a.e("attr_filter", str, z4 ? "click" : "slide", "icon");
    }

    @Override // com.android.camera2.compat.theme.custom.mm.filter.BaseFilterFragment
    public void trackFilterChanged(int i10, boolean z4) {
        G4.a.e("attr_filter", C1426a.c(i10), z4 ? "click" : "slide", "icon");
    }

    public final void updateCurrentIndex() {
        com.android.camera.data.data.h.K();
        this.mComponentFilter.g(this.mFilterCategory, this.mFilterDataList);
        int index = getIndex();
        setSelectedIndicatorBackground();
        this.mRecyclerView.init(this.mComponentFilter, index, this);
        this.mCurrentIndex = index + 1;
        updateSlide(getFilterValue(), index);
    }

    @Override // com.android.camera2.compat.theme.custom.mm.filter.BaseFilterFragment, com.android.camera.fragment.beauty.BaseSlideViewPagerFragment, com.android.camera.fragment.AbstractFragment
    public final void updateLayout4GalleryMode(View view, @Nullable Bundle bundle) {
        super.updateLayout4GalleryMode(view, bundle);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f13340h.getLayoutParams();
        layoutParams.gravity = 8388659;
        layoutParams.topMargin = getResources().getDimensionPixelSize(R.dimen.ddh);
        this.f13340h.setLayoutParams(layoutParams);
    }

    @Override // com.android.camera2.compat.theme.custom.mm.filter.BaseFilterFragment
    public final void updateSelectFilter(int i10) {
        if (this.f13344l) {
            super.updateSelectFilter(i10);
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateView(View view, @Nullable Bundle bundle) {
        super.updateView(view, bundle);
        xi();
    }

    @Override // com.android.camera2.compat.theme.custom.mm.filter.BaseFilterFragment, com.android.camera.fragment.AbstractFragment
    public final void updateView4Normal(View view, @Nullable Bundle bundle) {
        super.updateView4Normal(view, bundle);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f13340h.getLayoutParams();
        layoutParams.gravity = 8388659;
        layoutParams.topMargin = getResources().getDimensionPixelSize(R.dimen.ddh);
        this.f13340h.setLayoutParams(layoutParams);
        setFilterEdgeFlags();
    }

    @Override // com.android.camera2.compat.theme.custom.mm.filter.BaseFilterFragment, com.android.camera.fragment.beauty.BaseSlideViewPagerFragment, com.android.camera.fragment.AbstractFragment
    public final void updateView4Pad(View view, @Nullable Bundle bundle) {
        super.updateView4Pad(view, bundle);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f13340h.getLayoutParams();
        layoutParams.gravity = 81;
        layoutParams.bottomMargin = 0;
        this.f13340h.setLayoutParams(layoutParams);
        setFilterEdgeFlags();
    }

    @Override // com.android.camera2.compat.theme.custom.mm.filter.BaseFilterFragment, com.android.camera.fragment.beauty.BaseSlideViewPagerFragment, com.android.camera.fragment.AbstractFragment
    public final void updateView4SecondScreen(View view, @Nullable Bundle bundle) {
        super.updateView4SecondScreen(view, bundle);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f13340h.getLayoutParams();
        layoutParams.gravity = 81;
        layoutParams.bottomMargin = getResources().getDimensionPixelSize(R.dimen.dfc);
        this.f13340h.setLayoutParams(layoutParams);
        setFilterEdgeFlags();
    }

    @Override // com.android.camera.fragment.beauty.InterfaceC1498q
    public final void v4(int i10, boolean z4) {
        if (z4 && isVisible()) {
            onFilterItemSelected(0, false);
        }
    }

    public final void vi(int i10, Ge.f fVar, C3090f c3090f) {
        boolean z4;
        Fe.c cVarP;
        boolean zEglMakeCurrent;
        Ge.a aVarD = c3090f.f27132p.d();
        float[] fArrC = c3090f.c();
        int iB = fVar.b();
        int iA = fVar.a();
        int i11 = this.f13349q;
        if (iA > i11) {
            i11 = iA;
        }
        this.f13349q = i11;
        boolean z7 = i10 != P0.d.f6479w;
        if (this.f13350r) {
            Object obj = c3090f.f27132p.f1154p;
            C2341f c2341fH = c3090f.h();
            Ge.a aVarD2 = c3090f.f27132p.d();
            synchronized (obj) {
                float[] fArrC2 = c3090f.c();
                Ee.a aVar = this.f13339g;
                int i12 = this.f13346n;
                int i13 = this.f13347o;
                aVar.f2243h.set(i12, i13, this.f13348p + i12, this.f13349q + i13);
                Ee.a aVar2 = this.f13339g;
                int iB2 = c2341fH.b();
                aVar2.getClass();
                MIGL.glBindFramebuffer(0);
                Ge.i.e(1, -1, fArrC2);
                Ke.a aVar3 = aVar2.f2240c;
                Ce.b bVar = aVar2.e;
                aVar3.a(iB2, aVarD2, bVar.f1719c[0], aVarD2, bVar.d.getWidth(), aVar2.e.d.getHeight(), fArrC2, aVar2.f2243h, aVar2.f2241f);
            }
            z4 = false;
            this.f13350r = false;
        } else {
            z4 = false;
        }
        if (z7) {
            boolean zBooleanValue = ((Boolean) ((f0.L) this.mComponentFilter).f21768c.getOrDefault(String.valueOf(i10), Boolean.FALSE)).booleanValue();
            cVarP = EffectController.q().p(i10);
            if (!cVarP.f2933l) {
                cVarP.f2933l = zBooleanValue;
            }
        } else {
            cVarP = null;
        }
        Fe.b bVar2 = new Fe.b();
        bVar2.f2907a = i10;
        bVar2.f2911h = z7;
        bVar2.f2908c = true;
        bVar2.f2914k = aVarD;
        bVar2.f2915l = aVarD;
        bVar2.f2916m = fArrC;
        bVar2.f2921r = iB;
        bVar2.f2922s = iA;
        bVar2.f2923t = cVarP;
        synchronized (fVar.f3134f) {
            try {
                if (fVar.e) {
                    EGLSurface eGLSurface = fVar.b;
                    if (MIGLUtil.isCurrent(fVar.f3132a.b, eGLSurface, eGLSurface)) {
                        zEglMakeCurrent = true;
                    } else {
                        EGLSurface eGLSurface2 = fVar.b;
                        Ge.c cVar = fVar.f3132a;
                        zEglMakeCurrent = MIGL.eglMakeCurrent(cVar.f3130a, eGLSurface2, eGLSurface2, cVar.b);
                    }
                } else {
                    zEglMakeCurrent = z4;
                }
            } finally {
            }
        }
        if (!zEglMakeCurrent || iB <= 0 || iA <= 0) {
            return;
        }
        synchronized (fVar.f3134f) {
            try {
                if ((!fVar.e || fVar.b == EGL14.EGL_NO_SURFACE) ? z4 : true) {
                    this.f13339g.a(bVar2);
                    fVar.h();
                }
            } finally {
            }
        }
    }

    public final void wi() {
        Log.d(this.TAG, "initGL start", new Object[0]);
        if (yi() && this.f13337c == null) {
            C3090f c3090f = ((ActivityBase) getContext()).f11988k0;
            if (c3090f.f27135s == null) {
                c3090f.f27135s = new Ge.k("ExternalGLThread", c3090f.f27132p.f1146h, MIEGL.EGL_CONFIG_R8G8B8A8S0D0);
            }
            this.f13337c = c3090f.f27135s;
            this.f13339g = new Ee.a(getContext(), this.f13337c.b);
        }
        Log.d(this.TAG, "initGL end", new Object[0]);
    }

    @Override // com.android.camera.fragment.beauty.InterfaceC1498q
    public final String[] x2() {
        return new String[]{"FrontMakeupsCapture", "15"};
    }

    public final void xi() {
        Context context = getContext();
        if (context instanceof ActivityBase) {
            J2 j2B = ((ActivityBase) context).B();
            int i10 = j2B.f62a;
            int i11 = j2B.b;
            this.f13346n = 0;
            this.f13347o = 0;
            this.f13348p = this.f13336a;
            this.f13349q = this.b;
            if (!C3299k.g() || !C3294f.z() || (i10 <= i11 ? !C3294f.f28108n : C3294f.f28108n)) {
                i10 = i11;
                i11 = i10;
            }
            int i12 = this.f13336a;
            int i13 = i10 * i12;
            int i14 = this.b;
            int i15 = i11 * i14;
            if (i13 > i15) {
                int i16 = i13 / i11;
                this.f13349q = i16;
                this.f13347o = (-(i16 - i14)) / 2;
            } else {
                int i17 = i15 / i10;
                this.f13348p = i17;
                this.f13346n = (-(i17 - i12)) / 2;
            }
        }
    }

    @JacocoIgnore(ignore = false, key = "supportRealtimeEffect", type = 0)
    public boolean yi() {
        int i10;
        boolean z4 = C3593b.f29847h;
        return (!C3593b.C0436b.f29857a.e.M6() || (i10 = this.mCurrentMode) == 180 || i10 == 164 || i10 == 162 || i10 == 169) ? false : true;
    }

    @Override // Be.n
    @JacocoIgnore(ignore = false, key = "supportRealtimeEffect", type = 0)
    public final void z() {
        Ge.k kVar;
        if (!this.d || (kVar = this.f13337c) == null || this.f13339g == null) {
            return;
        }
        if (this.f13338f == null) {
            this.f13338f = new B2(this, 14);
        }
        B2 b22 = this.f13338f;
        Handler handler = kVar.b;
        if (handler == null || b22 == null) {
            return;
        }
        handler.post(b22);
    }
}
