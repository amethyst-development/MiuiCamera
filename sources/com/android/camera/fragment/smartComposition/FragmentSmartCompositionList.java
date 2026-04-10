package com.android.camera.fragment.smartComposition;

import A.C0586l;
import A.C0591m;
import A.X;
import V3.B;
import V3.InterfaceC1076j;
import Z.a;
import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.R;
import com.android.camera.data.data.d;
import com.android.camera.fragment.BaseViewPagerFragment;
import com.android.camera.fragment.DefaultItemAnimator;
import com.android.camera.fragment.beauty.BaseImageTextAdapter;
import com.android.camera.fragment.smartComposition.FragmentSmartCompositionList;
import com.android.camera.log.Log;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.rx.CameraSchedulers;
import f0.C2299a;
import io.reactivex.Completable;
import io.reactivex.functions.Action;
import java.util.List;
import s0.C3290b;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentSmartCompositionList extends BaseViewPagerFragment implements BaseImageTextAdapter.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public RecyclerView f14612a;
    public SmartCompositionAdapter b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public LinearLayoutManager f14613c;

    /* JADX DEBUG: Type inference failed for r1v0. Raw type applied. Possible types: java.util.List<com.android.camera.data.data.d>, java.util.List<T> */
    public static void Cf(FragmentSmartCompositionList fragmentSmartCompositionList, C2299a c2299a) {
        fragmentSmartCompositionList.b.mList = c2299a.getItems();
        fragmentSmartCompositionList.b.setSelectedIndex(c2299a.j(fragmentSmartCompositionList.mCurrentMode));
        fragmentSmartCompositionList.f14612a.setAdapter(fragmentSmartCompositionList.b);
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void Yf(int i10) {
        SmartCompositionAdapter smartCompositionAdapter = this.b;
        if (smartCompositionAdapter != null) {
            smartCompositionAdapter.setSelectedIndex(i10);
            this.b.notifyDataSetChanged();
            this.f14613c.scrollToPositionWithOffset(i10, (C3290b.l() / 2) - (this.f14612a.getContext().getResources().getDimensionPixelSize(R.dimen.dik) / 2));
        }
    }

    @Override // com.android.camera.fragment.beauty.BaseImageTextAdapter.a
    public final void d1(int i10, boolean z4, View view) {
        d dVar = (d) view.getTag();
        if (dVar == null) {
            Log.d(this.TAG, "onItemClick: componentDataItem is NULL", new Object[0]);
            return;
        }
        Log.d(this.TAG, "onItemClick: " + dVar.f12811w, new Object[0]);
        B.impl().ifPresent(new C0591m(dVar, 26));
        this.b.notifyItemChanged(i10, Boolean.FALSE);
        this.b.scrollIfNeed(i10);
    }

    @Override // com.android.camera.fragment.BasePanelFragment, V3.InterfaceC1074i
    public final int getHeight() {
        if (!((Boolean) InterfaceC1076j.impl().map(new C0586l(27)).orElse(Boolean.FALSE)).booleanValue()) {
            return super.getSingleLineHeight();
        }
        return Global.getApplication().getResources().getDimensionPixelSize(R.dimen.dhw) + X.f(R.dimen.dd_);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return R.layout.ecr;
    }

    @Override // com.android.camera.fragment.BaseViewPagerFragment
    public final View getListView() {
        return this.f14612a;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "FragmentSmartCompositionList";
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public final void initView(View view) {
        super.initView(view);
        this.f14612a = (RecyclerView) view.findViewById(R.id.recyclerview_smart_composition);
        this.f14612a.addItemDecoration(new BaseImageTextAdapter.ImageTextItemPadding(getContext()));
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext(), 0, false);
        this.f14613c = linearLayoutManager;
        this.f14612a.setLayoutManager(linearLayoutManager);
        final C2299a c2299a = (C2299a) a.i().v(C2299a.class);
        SmartCompositionAdapter smartCompositionAdapter = new SmartCompositionAdapter(getContext(), c2299a.getItems());
        this.b = smartCompositionAdapter;
        smartCompositionAdapter.setOnItemSelectListener(this);
        DefaultItemAnimator defaultItemAnimator = new DefaultItemAnimator();
        defaultItemAnimator.setChangeDuration(150L);
        defaultItemAnimator.setMoveDuration(150L);
        defaultItemAnimator.setAddDuration(150L);
        this.f14612a.setItemAnimator(defaultItemAnimator);
        if (!c2299a.k()) {
            Completable.create(new androidx.appcompat.widget.a(14)).subscribeOn(CameraSchedulers.sCameraWorkScheduler).observeOn(CameraSchedulers.sMainThreadScheduler).subscribe(new Action() { // from class: y2.a
                @Override // io.reactivex.functions.Action
                public final void run() {
                    FragmentSmartCompositionList.Cf(this.f30223a, c2299a);
                }
            });
            return;
        }
        int iJ = c2299a.j(this.mCurrentMode);
        this.b.setSelectedIndex(iJ);
        this.f14612a.setAdapter(this.b);
        Yf(iJ);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        SmartCompositionAdapter smartCompositionAdapter = this.b;
        if (smartCompositionAdapter != null) {
            smartCompositionAdapter.l();
        }
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideAnimateElement(int i10, @Nullable List<Completable> list, int i11) {
        super.provideAnimateElement(i10, list, i11);
        SmartCompositionAdapter smartCompositionAdapter = this.b;
        if (smartCompositionAdapter == null || i11 != 64) {
            return;
        }
        smartCompositionAdapter.notifyItemChanged(0);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateView(View view, @Nullable Bundle bundle) {
        super.updateView(view, bundle);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f14612a.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = C3290b.l();
        }
    }
}
