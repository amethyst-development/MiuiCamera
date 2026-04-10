package com.xiaomi.milive.ui;

import A.C0597n0;
import A.C0644w3;
import A.S;
import A.X;
import A3.C0727t;
import Ib.g;
import M.i;
import V3.B;
import V3.InterfaceC1065d0;
import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.R;
import com.android.camera.data.data.d;
import com.android.camera.fragment.BasePanelFragment;
import com.android.camera.fragment.DefaultItemAnimator;
import com.android.camera.fragment.EffectItemAdapter;
import com.android.camera.fragment.beauty.BaseImageTextAdapter;
import com.android.camera.fragment.beauty.LinearLayoutManagerWrapper;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.ui.NormalRoundView;
import com.xiaomi.camera.base.ui.fragments.BaseFragmentV2;
import f0.Q;
import io.reactivex.Completable;
import java.util.LinkedHashMap;
import java.util.List;
import s0.C3290b;
import s0.C3294f;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes6.dex */
public class FragmentKaleidoscope extends BasePanelFragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public RecyclerView f19255a;
    public LinearLayoutManagerWrapper b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public KaleidoscopeAdapterCV f19256c;
    public int d;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f19257f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f19258g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f19259h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public List<d> f19260i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Q f19261j;

    public static class KaleidoscopeAdapterCV extends BaseImageTextAdapter<d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public List<d> f19262a;

        public class KaleidoItemHolder extends BaseImageTextAdapter<d>.BaseImageTextViewHolder {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final NormalRoundView f19263a;

            public KaleidoItemHolder(View view) {
                super(view);
                view.setOnClickListener(this);
                this.f19263a = (NormalRoundView) view.findViewById(R.id.makeups_container_wrapper);
                i.i(view);
            }

            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, int] */
            @Override // com.android.camera.fragment.beauty.BaseImageTextAdapter.BaseImageTextViewHolder
            public final void setData(d dVar, int i10) {
                d dVar2 = dVar;
                View view = this.itemView;
                int i11 = dVar2.f12799k;
                KaleidoscopeAdapterCV kaleidoscopeAdapterCV = KaleidoscopeAdapterCV.this;
                kaleidoscopeAdapterCV.setAccessible(view, i11, i10 == ((BaseImageTextAdapter) kaleidoscopeAdapterCV).mSelectedIndex);
                this.mItemImageView.setImageResource(dVar2.f12793c);
                this.mItemImageView.setBackgroundColor(0);
                this.f19263a.setBackgroundResource(R.drawable.makeup_item_bg_mm);
                if (dVar2.f12799k != -1) {
                    this.mNameTextView.setText(this.itemView.getResources().getString(dVar2.f12799k));
                } else {
                    this.mNameTextView.setText("");
                }
            }
        }

        @Override // com.android.camera.fragment.beauty.BaseImageTextAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
        public final int getItemCount() {
            return this.f19262a.size();
        }

        @Override // com.android.camera.fragment.beauty.BaseImageTextAdapter
        public final int getLayoutResourceId(int i10) {
            return R.layout.eb3;
        }

        @Override // com.android.camera.fragment.beauty.BaseImageTextAdapter
        public final BaseImageTextAdapter<d>.BaseImageTextViewHolder onCreateBaseRecyclerViewHolder(@NonNull View view, int i10) {
            return new KaleidoItemHolder(view);
        }
    }

    public class a extends LinearLayoutManagerWrapper {
        @Override // com.android.camera.fragment.beauty.LinearLayoutManagerWrapper, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
        public final boolean canScrollVertically() {
            return false;
        }
    }

    public class b implements ViewTreeObserver.OnGlobalLayoutListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ EffectItemAdapter.EffectItemPadding f19264a;

        /* JADX DEBUG: Incorrect args count in method signature: ()V */
        public b(EffectItemAdapter.EffectItemPadding effectItemPadding) {
            this.f19264a = effectItemPadding;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            FragmentKaleidoscope fragmentKaleidoscope = FragmentKaleidoscope.this;
            fragmentKaleidoscope.f19255a.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            if (fragmentKaleidoscope.f19255a.getWidth() == 0) {
                Log.d(((BaseFragmentV2) fragmentKaleidoscope).TAG, "onGlobalLayout.width = 0", new Object[0]);
                Log.d(((BaseFragmentV2) fragmentKaleidoscope).TAG, C0644w3.i("onGlobalLayout.width.after = ", C3290b.l()), new Object[0]);
            }
            int iL = (C3294f.f28101g > C3294f.f28100f ? C3294f.f28103i : C3290b.l()) - r5.c.h(fragmentKaleidoscope.f19256c.f19262a.size());
            if (iL <= 0 || C3290b.U()) {
                return;
            }
            fragmentKaleidoscope.f19255a.removeItemDecoration(this.f19264a);
            fragmentKaleidoscope.f19255a.addItemDecoration(new EffectItemAdapter.EffectItemPadding(fragmentKaleidoscope.getContext(), iL / 2));
        }
    }

    public class c extends LinearLayoutManagerWrapper {
        @Override // com.android.camera.fragment.beauty.LinearLayoutManagerWrapper, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
        public final boolean canScrollVertically() {
            return true;
        }
    }

    public static void Cf(FragmentKaleidoscope fragmentKaleidoscope, int i10) {
        d dVar = fragmentKaleidoscope.f19260i.get(i10);
        X.k(i10, "select kaleidoscope ", fragmentKaleidoscope.TAG);
        int i11 = fragmentKaleidoscope.d;
        fragmentKaleidoscope.d = i10;
        fragmentKaleidoscope.f19256c.getClass();
        fragmentKaleidoscope.f19256c.notifyItemChanged(i11);
        fragmentKaleidoscope.f19256c.notifyItemChanged(fragmentKaleidoscope.d);
        int i12 = fragmentKaleidoscope.d;
        int iMax = (i12 == fragmentKaleidoscope.b.findFirstVisibleItemPosition() || i12 == fragmentKaleidoscope.b.findFirstCompletelyVisibleItemPosition()) ? Math.max(0, i12 - 1) : (i12 == fragmentKaleidoscope.b.findLastVisibleItemPosition() || i12 == fragmentKaleidoscope.b.findLastCompletelyVisibleItemPosition()) ? Math.min(i12 + 1, fragmentKaleidoscope.b.getItemCount() - 1) : i12;
        if (iMax != i12) {
            fragmentKaleidoscope.b.scrollToPosition(iMax);
        }
        fragmentKaleidoscope.f19261j.h(dVar.f12804p);
        Ib.i iVar = new Ib.i();
        iVar.f3746a = "M_miLive_";
        g gVar = new g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        iVar.c(dVar.f12804p, "attr_mi_live_kaleidoscope_name");
        iVar.d();
        B bA = B.a();
        if (bA != null) {
            bA.b3(dVar.f12804p);
        }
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
        return 3809;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public final int getB() {
        return 195;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return R.layout.eb2;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "FragmentKaleidoscope";
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getPADLayoutResourceId() {
        return R.layout.eb4;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public final void initView(@NonNull View view) {
        super.initView(view);
        this.f19257f = getResources().getDimensionPixelSize(R.dimen.c3v);
        this.e = getResources().getDisplayMetrics().widthPixels;
        this.f19255a = (RecyclerView) view.findViewById(R.id.kaleidoscope_list);
        this.d = 0;
        Q q10 = (Q) Z.a.i().v(Q.class);
        this.f19261j = q10;
        this.f19260i = q10.getItems();
        String strG = this.f19261j.g();
        if (strG != null) {
            int i10 = 0;
            while (true) {
                if (i10 >= this.f19260i.size()) {
                    break;
                }
                if (strG.equals(this.f19260i.get(i10).f12804p)) {
                    this.d = i10;
                    break;
                }
                i10++;
            }
        }
        Context context = getContext();
        List<d> list = this.f19260i;
        KaleidoscopeAdapterCV kaleidoscopeAdapterCV = new KaleidoscopeAdapterCV(context, list, this.d);
        kaleidoscopeAdapterCV.f19262a = list;
        LayoutInflater.from(context);
        this.f19256c = kaleidoscopeAdapterCV;
        kaleidoscopeAdapterCV.setOnItemSelectListener(new H1.d(this, 3));
        this.b = new a(getContext(), "kaleidoscope_list");
        DefaultItemAnimator defaultItemAnimator = new DefaultItemAnimator();
        defaultItemAnimator.setChangeDuration(150L);
        defaultItemAnimator.setMoveDuration(150L);
        defaultItemAnimator.setAddDuration(150L);
        defaultItemAnimator.setSupportsChangeAnimations(false);
        this.f19255a.setItemAnimator(defaultItemAnimator);
        EffectItemAdapter.EffectItemPadding effectItemPadding = new EffectItemAdapter.EffectItemPadding(getContext(), getContext().getResources().getDimensionPixelSize(R.dimen.bcq));
        if (!C3290b.U()) {
            this.f19255a.addItemDecoration(effectItemPadding);
        }
        this.f19255a.setAdapter(this.f19256c);
        setItemInCenter(this.d);
        Context context2 = getContext();
        ViewGroup.LayoutParams layoutParams = this.f19255a.getLayoutParams();
        layoutParams.height = context2.getResources().getDimensionPixelSize(R.dimen.c1c);
        this.f19255a.setPadding(0, context2.getResources().getDimensionPixelSize(R.dimen.bvd), 0, 0);
        this.f19255a.setLayoutParams(layoutParams);
        this.f19255a.getViewTreeObserver().addOnGlobalLayoutListener(new b(effectItemPadding));
    }

    @Override // com.android.camera.fragment.AbstractFragment, com.android.camera.fragment.InterfaceC1480a
    @JacocoIgnore(ignore = false, key = "isSupportFlashScreenHalo", type = 0)
    @SuppressLint({"NotifyDataSetChanged"})
    public final void notifyThemeChanged(int i10, int i11) {
        KaleidoscopeAdapterCV kaleidoscopeAdapterCV = this.f19256c;
        if (kaleidoscopeAdapterCV != null) {
            kaleidoscopeAdapterCV.notifyDataSetChanged();
        }
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideAnimateElement(int i10, @Nullable List<Completable> list, int i11) {
        super.provideAnimateElement(i10, list, i11);
        if (i11 == 16 && ((Boolean) InterfaceC1065d0.impl().map(new C0597n0(11)).orElse(Boolean.FALSE)).booleanValue()) {
            InterfaceC1065d0.impl().ifPresent(new C0727t(18));
        }
    }

    public final void setItemInCenter(int i10) {
        int i11;
        int i12;
        if (C3290b.U()) {
            i11 = this.f19258g / 2;
            i12 = this.f19259h;
        } else {
            i11 = this.e / 2;
            i12 = this.f19257f;
        }
        this.b.scrollToPositionWithOffset(i10, i11 - (i12 / 2));
    }

    @Override // androidx.fragment.app.Fragment
    @SuppressLint({"NotifyDataSetChanged"})
    public final void setUserVisibleHint(boolean z4) {
        super.setUserVisibleHint(z4);
        KaleidoscopeAdapterCV kaleidoscopeAdapterCV = this.f19256c;
        if (kaleidoscopeAdapterCV != null) {
            kaleidoscopeAdapterCV.notifyDataSetChanged();
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateView4Normal(View view, @Nullable Bundle bundle) {
        r5.c.b(view);
        this.b.setOrientation(0);
        this.b.setReverseLayout(false);
        this.f19255a.setLayoutManager(this.b);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    @SuppressLint({"RtlHardcoded"})
    public final void updateView4Pad(View view, @Nullable Bundle bundle) {
        if (C3290b.e()) {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            if (C3594c.f29859c) {
                this.b = new c(getContext(), "kaleidoscope_list");
            }
        }
        this.b.setOrientation(1);
        this.b.setReverseLayout(true);
        this.f19255a.setLayoutManager(this.b);
        this.f19255a.setAdapter(this.f19256c);
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.d4l);
        this.f19259h = C3294f.f28108n ? getResources().getDimensionPixelSize(R.dimen.buz) : getResources().getDimensionPixelSize(R.dimen.br0);
        this.f19258g = S.c(dimensionPixelSize, this.f19256c.f19262a.size() * this.f19259h, this.f19256c.f19262a);
        setItemInCenter(this.d);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f19255a.getLayoutParams();
        if (layoutParams == null) {
            view.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        }
        int dimensionPixelSize2 = ((C3294f.f28101g - getResources().getDimensionPixelSize(R.dimen.d5f)) - getResources().getDimensionPixelSize(R.dimen.d5e)) - getResources().getDimensionPixelSize(R.dimen.cuy);
        int dimensionPixelSize3 = C3294f.f28108n ? getResources().getDimensionPixelSize(R.dimen.bv1) : getResources().getDimensionPixelSize(R.dimen.bv5);
        if (C3294f.f28108n) {
            if (C3290b.e()) {
                ((LinearLayout) view).setOrientation(0);
                layoutParams.width = -2;
                layoutParams.leftMargin = (dimensionPixelSize2 - (dimensionPixelSize3 / 2)) - getResources().getDimensionPixelSize(R.dimen.d3z);
                layoutParams.topMargin = getResources().getDimensionPixelSize(R.dimen.bdq) / 2;
                layoutParams.gravity = 16;
            } else {
                layoutParams.gravity = 3;
                layoutParams.leftMargin = getResources().getDimensionPixelSize(R.dimen.d67) - (getResources().getDimensionPixelSize(R.dimen.bv1) / 2);
            }
        } else if (C3290b.e()) {
            ((LinearLayout) view).setOrientation(0);
            layoutParams.width = -2;
            layoutParams.leftMargin = ((dimensionPixelSize2 - (dimensionPixelSize3 / 2)) - C3290b.p(1).left) - getResources().getDimensionPixelSize(R.dimen.d40);
        } else {
            layoutParams.gravity = 3;
            layoutParams.leftMargin = getResources().getDimensionPixelSize(R.dimen.d68) - (getResources().getDimensionPixelSize(R.dimen.bv5) / 2);
        }
        view.setLayoutParams(layoutParams);
        layoutParams2.height = (this.f19259h + dimensionPixelSize) * 6;
        layoutParams2.gravity = 16;
        this.f19255a.setLayoutParams(layoutParams2);
    }
}
