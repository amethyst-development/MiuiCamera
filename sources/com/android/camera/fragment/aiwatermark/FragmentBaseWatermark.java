package com.android.camera.fragment.aiwatermark;

import H.b;
import H.m;
import Z.a;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.R;
import com.android.camera.fragment.BaseViewPagerFragment;
import com.android.camera.fragment.aiwatermark.adapter.WatermarkAdapter;
import com.android.camera.fragment.beauty.BaseImageTextAdapter;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.ui.EdgeGradientView;
import f0.C2300b;
import java.util.ArrayList;
import java.util.List;
import s0.C3290b;

/* JADX INFO: loaded from: classes2.dex */
public abstract class FragmentBaseWatermark extends BaseViewPagerFragment implements View.OnClickListener {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public RecyclerView f13503c;
    public WatermarkAdapter d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public BaseImageTextAdapter.ImageTextItemPadding f13504f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public EdgeGradientView f13506h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f13507i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f13502a = -1;
    public b b = null;
    public LinearLayoutManager e = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f13508j = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C2300b f13505g = (C2300b) a.i().v(C2300b.class);

    public FragmentBaseWatermark() {
        this.f13507i = this.mCurrentMode == 188;
    }

    public abstract ArrayList Cf();

    public final void Yf(int i10, int i11, boolean z4) {
        if (!C3290b.U()) {
            this.f13506h.setEdgeFlags(0);
            return;
        }
        if (z4) {
            if (i10 == 0) {
                this.f13506h.setEdgeFlags(2);
            } else if (i10 == i11 - 1) {
                this.f13506h.setEdgeFlags(8);
            } else {
                this.f13506h.setEdgeFlags(10);
            }
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return R.layout.eeh;
    }

    @Override // com.android.camera.fragment.BaseViewPagerFragment
    public final View getListView() {
        return this.f13503c;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public final void initView(@NonNull View view) {
        super.initView(view);
        ArrayList arrayListCf = Cf();
        Context context = getContext();
        this.e = new LinearLayoutManager(context);
        EdgeGradientView edgeGradientView = (EdgeGradientView) view.findViewById(R.id.watermark_spring_layout);
        this.f13506h = edgeGradientView;
        edgeGradientView.setEdgeHeight(getResources().getDimensionPixelSize(R.dimen.b9e));
        int size = arrayListCf.size();
        String strI = this.f13505g.i();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                i10 = -1;
                break;
            } else {
                if (TextUtils.equals(((m) arrayListCf.get(i10)).f3225a, strI)) {
                    this.f13502a = i10;
                    this.f13508j = true;
                    break;
                }
                i10++;
            }
        }
        WatermarkAdapter watermarkAdapter = new WatermarkAdapter(context, i10, arrayListCf, getParentFragment());
        this.d = watermarkAdapter;
        watermarkAdapter.setOnItemSelectListener(new G3.a(this, 1));
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.watermark_list);
        this.f13503c = recyclerView;
        recyclerView.setLayoutManager(this.e);
        this.f13503c.setAdapter(this.d);
        if (this.f13504f == null) {
            this.f13504f = new BaseImageTextAdapter.ImageTextItemPadding(getContext());
        }
        DefaultItemAnimator defaultItemAnimator = new DefaultItemAnimator();
        defaultItemAnimator.setChangeDuration(150L);
        defaultItemAnimator.setMoveDuration(150L);
        defaultItemAnimator.setAddDuration(150L);
        this.f13503c.setItemAnimator(defaultItemAnimator);
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void notifyDataChanged(int i10, int i11) {
        super.notifyDataChanged(i10, i11);
        if (i10 == 5) {
            this.f13503c.suppressLayout(true);
            this.f13503c.suppressLayout(false);
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment, com.android.camera.fragment.InterfaceC1480a
    @JacocoIgnore(ignore = false, key = "isSupportFlashScreenHalo", type = 0)
    public final void notifyThemeChanged(int i10, int i11) {
        WatermarkAdapter watermarkAdapter = this.d;
        if (watermarkAdapter != null) {
            watermarkAdapter.notifyDataSetChanged();
        }
    }

    @Override // android.view.View.OnClickListener
    @JacocoForceIgnore
    public final void onClick(View view) {
    }

    @Override // com.android.camera.fragment.BaseViewPagerFragment
    public final void onViewCreatedAndVisibleToUser(boolean z4) {
        super.onViewCreatedAndVisibleToUser(z4);
        WatermarkAdapter watermarkAdapter = this.d;
        if (watermarkAdapter != null) {
            if (this.f13508j || watermarkAdapter.getSelectedIndex() >= 0) {
                List<m> items = this.d.getItems();
                int size = items.size();
                int i10 = 0;
                while (true) {
                    if (i10 >= size) {
                        i10 = -1;
                        break;
                    } else if (TextUtils.equals(items.get(i10).f3225a, this.f13505g.i())) {
                        break;
                    } else {
                        i10++;
                    }
                }
                this.d.k(i10, false);
            }
        }
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideRotateItem(List<View> list, int i10) {
        if (this.f13507i) {
            i10 = 0;
        }
        super.provideRotateItem(list, i10);
        if (this.d == null) {
            return;
        }
        int iFindFirstVisibleItemPosition = this.e.findFirstVisibleItemPosition();
        int iFindLastVisibleItemPosition = this.e.findLastVisibleItemPosition();
        for (int i11 = 0; i11 < iFindFirstVisibleItemPosition; i11++) {
            this.d.notifyItemChanged(i11);
        }
        while (true) {
            iFindLastVisibleItemPosition++;
            if (iFindLastVisibleItemPosition >= this.d.getItemCount()) {
                return;
            } else {
                this.d.notifyItemChanged(iFindLastVisibleItemPosition);
            }
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateView(View view, @Nullable Bundle bundle) {
        Resources resources;
        int i10;
        super.updateView(view, bundle);
        int i11 = this.f13508j ? this.f13502a : 0;
        if (C3290b.U()) {
            resources = getContext().getResources();
            i10 = R.dimen.b9m;
        } else {
            resources = getContext().getResources();
            i10 = R.dimen.b9l;
        }
        this.e.scrollToPositionWithOffset(i11, resources.getDimensionPixelSize(i10));
        Yf(this.f13502a, Cf().size(), this.f13508j);
        if (C3290b.U()) {
            if (this.f13503c.getItemDecorationCount() > 0) {
                this.f13503c.removeItemDecoration(this.f13504f);
            }
            this.e.setReverseLayout(true);
            this.e.setOrientation(1);
            return;
        }
        if (this.f13503c.getItemDecorationCount() == 0) {
            this.f13503c.addItemDecoration(this.f13504f);
        }
        this.e.setReverseLayout(false);
        this.e.setOrientation(0);
    }
}
