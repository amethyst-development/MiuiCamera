package com.android.camera.fragment.beauty;

import A.C0628t2;
import A.InterfaceC0634u3;
import A3.C0736w;
import V3.G0;
import V3.InterfaceC1092r0;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.R;
import com.android.camera.fragment.BaseViewPagerFragment;
import com.android.camera.fragment.DefaultItemAnimator;
import com.android.camera.fragment.EffectItemAdapter;
import com.android.camera.fragment.beauty.BaseImageTextAdapter;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.xiaomi.camera.base.ui.fragments.BaseFragmentV2;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class TemplateMakeupsFragment extends BaseViewPagerFragment implements InterfaceC0634u3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public RecyclerView f13675a;
    public TemplateMakeupsAdapter b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public MyLayoutManager f13676c;
    public BaseImageTextAdapter.a d;
    public int e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f13677f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f13678g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f13679h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public List<com.android.camera.data.data.w> f13680i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f13681j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public RecyclerView.ItemDecoration f13682k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f13683l;

    public class MyLayoutManager extends LinearLayoutManager {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f13684a;

        public MyLayoutManager(FragmentActivity fragmentActivity) {
            super(fragmentActivity);
            this.f13684a = true;
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
        public final boolean canScrollHorizontally() {
            return this.f13684a && super.canScrollHorizontally();
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
        public final void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
            try {
                super.onLayoutChildren(recycler, state);
            } catch (IndexOutOfBoundsException | NullPointerException e) {
                Log.w(((BaseFragmentV2) TemplateMakeupsFragment.this).TAG, e);
            }
        }
    }

    public final int Eg() {
        this.f13677f = true;
        if (!Fh() || this.b == null) {
            return 0;
        }
        String strYf = Yf();
        for (int i10 = 0; i10 < this.f13680i.size(); i10++) {
            if (strYf.equals(this.f13680i.get(i10).f12825c)) {
                return i10;
            }
        }
        return 0;
    }

    public final boolean Fh() {
        List<com.android.camera.data.data.w> list = this.f13680i;
        return (list == null || list.isEmpty()) ? false : true;
    }

    @Override // A.InterfaceC0634u3
    public final void Q5(boolean z4) {
        if (getView() != null && (getView() instanceof ViewGroup)) {
            ((ViewGroup) getView()).setClipChildren(!z4);
        }
        if (getView() == null) {
            this.f13683l = z4;
        }
    }

    public String Yf() {
        return com.android.camera.data.data.j.p(this.mCurrentMode);
    }

    public final void Zh(int i10, boolean z4) {
        InterfaceC1092r0 interfaceC1092r0A = InterfaceC1092r0.a();
        if (interfaceC1092r0A == null) {
            return;
        }
        int i11 = this.e;
        this.e = i10;
        if (z4) {
            interfaceC1092r0A.z1(this.f13680i.get(this.e).b, ah(), this.f13680i.get(this.e).f12825c, true);
        }
        int i12 = this.e;
        int iMax = (i12 == this.f13676c.findFirstVisibleItemPosition() || i12 == this.f13676c.findFirstCompletelyVisibleItemPosition()) ? Math.max(0, i12 - 1) : (i12 == this.f13676c.findLastVisibleItemPosition() || i12 == this.f13676c.findLastCompletelyVisibleItemPosition()) ? Math.min(i12 + 1, this.f13676c.getItemCount() - 1) : i12;
        if (iMax != i12) {
            this.f13676c.scrollToPosition(iMax);
        } else if (!C0628t2.f402f.d) {
            return;
        }
        notifyItemChanged(i11, this.e);
    }

    public String ah() {
        return "12";
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return R.layout.edj;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "TemplateMakeupsFragment";
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public final void initView(@NonNull View view) {
        super.initView(view);
        if (this.f13683l) {
            this.f13683l = false;
            ((ViewGroup) view).setClipChildren(false);
        }
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.makeups_list);
        this.f13675a = recyclerView;
        recyclerView.setFocusable(false);
        MyLayoutManager myLayoutManager = new MyLayoutManager(getActivity());
        this.f13676c = myLayoutManager;
        myLayoutManager.setOrientation(0);
        MyLayoutManager myLayoutManager2 = this.f13676c;
        myLayoutManager2.f13684a = true;
        this.f13675a.setLayoutManager(myLayoutManager2);
        this.f13675a.setFocusable(false);
        InterfaceC1092r0 interfaceC1092r0A = InterfaceC1092r0.a();
        this.f13680i = interfaceC1092r0A != null ? interfaceC1092r0A.c5(ah(), false) : new ArrayList<>();
        this.f13678g = getResources().getDisplayMetrics().widthPixels;
        int size = this.f13680i.size();
        if (size != 0) {
            int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.ddc);
            int integer = (int) ((r4 - dimensionPixelSize) / (getResources().getInteger(R.integer.e2z) + 0.5f));
            int i10 = dimensionPixelSize * 2;
            int iMax = Math.max((this.f13678g - i10) / size, integer);
            if (iMax == integer) {
                this.f13681j = true;
            } else {
                this.f13681j = false;
                iMax = (this.f13678g - i10) / size;
            }
            this.f13679h = iMax;
        }
        if (!this.f13681j) {
            this.f13676c.f13684a = false;
        }
        yh();
        this.f13675a.setAdapter(this.b);
        EffectItemAdapter.EffectItemPadding effectItemPadding = new EffectItemAdapter.EffectItemPadding(getContext(), 0);
        this.f13682k = effectItemPadding;
        this.f13675a.addItemDecoration(effectItemPadding);
        DefaultItemAnimator defaultItemAnimator = new DefaultItemAnimator();
        defaultItemAnimator.setChangeDuration(150L);
        defaultItemAnimator.setMoveDuration(150L);
        defaultItemAnimator.setAddDuration(150L);
        this.f13675a.setItemAnimator(defaultItemAnimator);
        this.b.notifyDataSetChanged();
        this.f13676c.scrollToPositionWithOffset(this.e, (this.f13678g / 2) - (this.f13679h / 2));
    }

    public final void notifyItemChanged(int i10, int i11) {
        if (i10 > -1) {
            if (C0628t2.f402f.d && Fh()) {
                int i12 = this.f13680i.get(i10).b;
                RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = this.f13675a.findViewHolderForAdapterPosition(i10);
                if (viewHolderFindViewHolderForAdapterPosition != null) {
                    View view = viewHolderFindViewHolderForAdapterPosition.itemView;
                    if (i12 <= 0) {
                        i12 = R.string.fow;
                    }
                    view.setContentDescription(getString(i12));
                }
            }
            this.b.notifyItemChanged(i10, new Object());
        }
        if (i11 > -1) {
            if (C0628t2.f402f.d && Fh()) {
                int i13 = this.f13680i.get(i11).b;
                RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition2 = this.f13675a.findViewHolderForAdapterPosition(i11);
                if (viewHolderFindViewHolderForAdapterPosition2 != null && isAdded()) {
                    this.b.setAccessible(viewHolderFindViewHolderForAdapterPosition2.itemView, i13, true);
                }
            }
            this.b.notifyItemChanged(i11, new Object());
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment, com.android.camera.fragment.InterfaceC1480a
    @JacocoIgnore(ignore = false, key = "isSupportFlashScreenHalo", type = 0)
    public final void notifyThemeChanged(int i10, int i11) {
        TemplateMakeupsAdapter templateMakeupsAdapter = this.b;
        if (templateMakeupsAdapter != null) {
            templateMakeupsAdapter.notifyDataSetChanged();
        }
    }

    @Override // com.android.camera.fragment.BaseViewPagerFragment, com.android.camera.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        Zh(Eg(), false);
        this.b.setSelectedIndex(this.e);
        this.f13676c.scrollToPositionWithOffset(this.e, (this.f13678g / 2) - (this.f13679h / 2));
        this.b.notifyDataSetChanged();
    }

    @Override // com.android.camera.fragment.BaseViewPagerFragment
    public final void onViewCreatedAndVisibleToUser(boolean z4) {
        super.onViewCreatedAndVisibleToUser(z4);
        if (Fh()) {
            if (!this.f13677f) {
                this.e = Eg();
            }
            com.android.camera.data.data.w wVar = this.f13680i.get(this.e);
            InterfaceC1092r0 interfaceC1092r0A = InterfaceC1092r0.a();
            if (interfaceC1092r0A != null) {
                interfaceC1092r0A.z1(wVar.b, ah(), wVar.f12825c, false);
            }
        }
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideRotateItem(List<View> list, int i10) {
        super.provideRotateItem(list, i10);
        if (this.b == null) {
            return;
        }
        int iFindFirstVisibleItemPosition = this.f13676c.findFirstVisibleItemPosition();
        int iFindLastVisibleItemPosition = this.f13676c.findLastVisibleItemPosition();
        for (int i11 = 0; i11 < iFindFirstVisibleItemPosition; i11++) {
            this.b.notifyItemChanged(i11);
        }
        while (true) {
            iFindLastVisibleItemPosition++;
            if (iFindLastVisibleItemPosition >= this.b.getItemCount()) {
                return;
            } else {
                this.b.notifyItemChanged(iFindLastVisibleItemPosition);
            }
        }
    }

    @Override // com.android.camera.fragment.BasePanelFragment
    public final void showSlideMaskView(boolean z4) {
        if (z4) {
            G0.impl().ifPresent(new C0736w(this, 16));
        } else {
            G0.impl().ifPresent(new a2.d(7));
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateLayout4GalleryMode(View view, @Nullable Bundle bundle) {
        this.f13675a.removeItemDecoration(this.f13682k);
        yh();
        this.f13675a.setAdapter(this.b);
        this.f13676c.setOrientation(0);
        this.f13676c.setReverseLayout(false);
        this.f13675a.setLayoutManager(this.f13676c);
        ViewGroup.LayoutParams layoutParams = this.f13675a.getLayoutParams();
        layoutParams.height = -2;
        layoutParams.width = -2;
        this.f13675a.setLayoutParams(layoutParams);
        BaseImageTextAdapter.ImageTextItemPadding imageTextItemPadding = new BaseImageTextAdapter.ImageTextItemPadding(getContext());
        this.f13682k = imageTextItemPadding;
        this.f13675a.addItemDecoration(imageTextItemPadding);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateLayout4LaptopMode(View view, @Nullable Bundle bundle) {
        this.f13675a.removeItemDecoration(this.f13682k);
        yh();
        this.f13675a.setAdapter(this.b);
        this.f13676c.setOrientation(0);
        this.f13676c.setReverseLayout(false);
        this.f13675a.setLayoutManager(this.f13676c);
        ViewGroup.LayoutParams layoutParams = this.f13675a.getLayoutParams();
        layoutParams.height = -2;
        layoutParams.width = -2;
        this.f13675a.setLayoutParams(layoutParams);
        BaseImageTextAdapter.ImageTextItemPadding imageTextItemPadding = new BaseImageTextAdapter.ImageTextItemPadding(getContext());
        this.f13682k = imageTextItemPadding;
        this.f13675a.addItemDecoration(imageTextItemPadding);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateView4Pad(View view, @Nullable Bundle bundle) {
        this.f13675a.removeItemDecoration(this.f13682k);
        yh();
        this.f13675a.setAdapter(this.b);
        this.f13676c.setOrientation(1);
        this.f13676c.setReverseLayout(true);
        this.f13675a.setLayoutManager(this.f13676c);
        ViewGroup.LayoutParams layoutParams = this.f13675a.getLayoutParams();
        layoutParams.height = getResources().getDimensionPixelSize(R.dimen.cbz);
        layoutParams.width = getResources().getDimensionPixelSize(R.dimen.cc1);
        this.f13675a.setLayoutParams(layoutParams);
        BaseImageTextAdapter.ImageTextItemPadding imageTextItemPadding = new BaseImageTextAdapter.ImageTextItemPadding(getContext());
        this.f13682k = imageTextItemPadding;
        this.f13675a.addItemDecoration(imageTextItemPadding);
    }

    public final void yh() {
        this.b = null;
        this.b = new TemplateMakeupsAdapter(getActivity(), this.f13680i);
        this.d = zh();
        this.b.setOnItemSelectListener(new L(this));
        this.b.setSelectedIndex(this.e);
    }

    public BaseImageTextAdapter.a zh() {
        return new Fc.a(this, 7);
    }
}
