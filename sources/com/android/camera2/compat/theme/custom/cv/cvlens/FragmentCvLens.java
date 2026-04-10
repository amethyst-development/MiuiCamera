package com.android.camera2.compat.theme.custom.cv.cvlens;

import A.C0600n3;
import A.C0628t2;
import A3.C0746z0;
import M.i;
import T.b;
import V3.B;
import Z.a;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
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
import com.android.camera.log.LogU;
import com.android.camera2.compat.theme.custom.cv.cvlens.CvLensAdapter;
import com.xiaomi.camera.basic.Global;
import e0.q;
import f0.C2321x;
import io.reactivex.Completable;
import java.util.List;
import r5.c;
import s0.C3290b;
import s0.C3294f;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
@JacocoIgnore(ignore = false, key = "!isSupportCvLens3", type = 0)
public class FragmentCvLens extends BasePanelFragment implements EffectItemAdapter.a {
    private C2321x mComponentRunningCvLens;
    private CvLensAdapter mCvLensAdapter;
    private BaseImageTextAdapter.ImageTextItemPadding mCvLensItemPadding;
    private LinearLayout mCvLensParent;
    private int mHolderWidth;
    private LinearLayoutManagerWrapper mLayoutManager;
    private RecyclerView mRecyclerView;
    private View mRootView;
    private int mTotalWidth;
    private int mCurrentIndex = 0;
    private int mLastIndex = 0;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$0(View view, int i10, boolean z4) {
        onItemSelected(view, i10);
    }

    private void notifyItemChanged(int i10, int i11) {
        C2321x c2321x;
        C2321x c2321x2;
        if (this.mCvLensAdapter == null) {
            return;
        }
        EffectItemAdapter.b bVar = new EffectItemAdapter.b(false, i10);
        EffectItemAdapter.b bVar2 = new EffectItemAdapter.b(true, i11);
        if (i10 > -1) {
            if (C0628t2.f402f.d && (c2321x2 = this.mComponentRunningCvLens) != null) {
                int i12 = c2321x2.getItems().get(i10).f12799k;
                RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = this.mRecyclerView.findViewHolderForAdapterPosition(i10);
                if (viewHolderFindViewHolderForAdapterPosition != null) {
                    View view = viewHolderFindViewHolderForAdapterPosition.itemView;
                    if (i12 <= 0) {
                        i12 = R.string.fow;
                    }
                    view.setContentDescription(getString(i12));
                }
            }
            this.mCvLensAdapter.notifyItemChanged(i10, bVar);
        }
        if (i11 > -1) {
            if (C0628t2.f402f.d && (c2321x = this.mComponentRunningCvLens) != null) {
                int i13 = c2321x.getItems().get(i11).f12799k;
                RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition2 = this.mRecyclerView.findViewHolderForAdapterPosition(i11);
                if (viewHolderFindViewHolderForAdapterPosition2 != null && isAdded()) {
                    this.mCvLensAdapter.setAccessible(viewHolderFindViewHolderForAdapterPosition2.itemView, i13, true);
                }
            }
            this.mCvLensAdapter.notifyItemChanged(i11, bVar2);
        }
    }

    private void selectItem(int i10) {
        if (i10 != -1) {
            this.mLastIndex = this.mCurrentIndex;
            this.mCurrentIndex = i10;
            this.mCvLensAdapter.scrollIfNeed(i10);
            notifyItemChanged(this.mLastIndex, this.mCurrentIndex);
        }
    }

    private void setItemInCenter(int i10) {
        if (this.mCvLensAdapter == null) {
            return;
        }
        this.mCurrentIndex = i10;
        this.mLastIndex = i10;
        if (C3290b.N() || C3290b.P()) {
            this.mTotalWidth = C3290b.l();
            this.mHolderWidth = getResources().getDimensionPixelSize(R.dimen.bkx);
        }
        int i11 = (this.mTotalWidth / 2) - (this.mHolderWidth / 2);
        this.mCvLensAdapter.notifyDataSetChanged();
        this.mLayoutManager.scrollToPositionWithOffset(i10, i11);
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    public void configFragmentData(b bVar) {
        super.configFragmentData(bVar);
        bVar.a(4, new int[0]);
        bVar.a(6, new int[0]);
        bVar.a(2, new int[0]);
    }

    @Override // com.android.camera.fragment.BasePanelFragment
    public int getBottomMenuInfo() {
        return 235;
    }

    public int getCurrentIndex() {
        return this.mCurrentIndex;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public int getB() {
        return 4095;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public int getLayoutResourceId() {
        return R.layout.e_2;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public String getLogTag() {
        return "FragmentCvLens";
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public int getPADLayoutResourceId() {
        return R.layout.e_3;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public void initView(@NonNull View view) {
        super.initView(view);
        this.mRootView = view;
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.cv_lens_list);
        this.mRecyclerView = recyclerView;
        int i10 = 0;
        recyclerView.setFocusable(false);
        this.mCvLensParent = (LinearLayout) view.findViewById(R.id.cv_lens_parent);
        this.mComponentRunningCvLens = (C2321x) a.i().v(C2321x.class);
        CvLensAdapter cvLensAdapter = new CvLensAdapter(getContext(), this.mComponentRunningCvLens);
        this.mCvLensAdapter = cvLensAdapter;
        cvLensAdapter.setOnItemSelectListener(new C0600n3(this));
        this.mLayoutManager = new LinearLayoutManagerWrapper(getContext(), 0, false, "master_lens_list") { // from class: com.android.camera2.compat.theme.custom.cv.cvlens.FragmentCvLens.1
            @Override // com.android.camera.fragment.beauty.LinearLayoutManagerWrapper, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public boolean canScrollVertically() {
                return false;
            }
        };
        DefaultItemAnimator defaultItemAnimator = new DefaultItemAnimator();
        defaultItemAnimator.setChangeDuration(150L);
        defaultItemAnimator.setMoveDuration(150L);
        defaultItemAnimator.setAddDuration(150L);
        this.mRecyclerView.setItemAnimator(defaultItemAnimator);
        if (this.mCvLensItemPadding == null) {
            CvLensAdapter.CvLensItemPadding cvLensItemPadding = new CvLensAdapter.CvLensItemPadding(getContext());
            this.mCvLensItemPadding = cvLensItemPadding;
            this.mRecyclerView.addItemDecoration(cvLensItemPadding);
        }
        this.mTotalWidth = getResources().getDisplayMetrics().widthPixels;
        this.mHolderWidth = getResources().getDimensionPixelSize(R.dimen.bkx);
        String componentValue = this.mComponentRunningCvLens.getComponentValue(this.mCurrentMode);
        List<d> items = this.mComponentRunningCvLens.getItems();
        if (items != null) {
            while (true) {
                if (i10 >= items.size()) {
                    break;
                }
                if (items.get(i10).f12804p.equals(componentValue)) {
                    this.mCurrentIndex = i10;
                    break;
                }
                i10++;
            }
        }
        showCvLens();
    }

    @Override // com.android.camera.fragment.AbstractFragment, com.android.camera.fragment.InterfaceC1480a
    @JacocoIgnore(ignore = false, key = "isSupportFlashScreenHalo", type = 0)
    public void notifyThemeChanged(int i10, int i11) {
        CvLensAdapter cvLensAdapter = this.mCvLensAdapter;
        if (cvLensAdapter != null) {
            cvLensAdapter.notifyDataSetChanged();
        }
    }

    @Override // V3.InterfaceC1061b0
    public /* bridge */ /* synthetic */ void onContainerAnimationEnd(int i10, int i11, boolean z4, boolean z7) {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void onItemSelected(View view, int i10) {
        Log.d(this.TAG, "onClick: v = " + view.getTag() + ", position = " + i10, new Object[0]);
        CvLensAdapter cvLensAdapter = this.mCvLensAdapter;
        if (cvLensAdapter != null) {
            cvLensAdapter.setClickEnable(isEnableClick());
        }
        if (!isEnableClick() || Z3.a.b() || view.getTag() == null) {
            return;
        }
        if (this.mCurrentIndex != i10) {
            onItemSelected(i10, true);
        } else if (C0628t2.f402f.d && isAdded()) {
            view.sendAccessibilityEvent(32768);
        }
    }

    @Override // com.android.camera.fragment.BasePanelFragment, com.android.camera.fragment.BaseFragment, com.android.camera.fragment.AbstractFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public void provideAnimateElement(int i10, List<Completable> list, int i11) {
        super.provideAnimateElement(i10, list, i11);
        if (i11 == 512 || i11 == 64) {
            return;
        }
        onBackEvent(i11 == 2 ? 5 : 4);
    }

    public void reInit() {
        setItemInCenter(this.mComponentRunningCvLens.findIndexOfValue(this.mComponentRunningCvLens.getComponentValue(this.mCurrentMode)));
    }

    public void showCvLens() {
        if (this.mRootView == null) {
            return;
        }
        O.a.d(this.mCvLensParent);
        C2321x c2321x = this.mComponentRunningCvLens;
        int iFindIndexOfValue = c2321x.findIndexOfValue(c2321x.getComponentValue(171));
        this.mCurrentIndex = iFindIndexOfValue;
        this.mCvLensAdapter.setSelectedIndex(iFindIndexOfValue);
        i.c(this.mRecyclerView, C3290b.U() ? 0 : 3, 60, 0);
        reInit();
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public void updateLayout4GalleryMode(View view, @Nullable Bundle bundle) {
        c.b(view);
        this.mRecyclerView.setAdapter(this.mCvLensAdapter);
        this.mLayoutManager.setReverseLayout(false);
        this.mLayoutManager.setOrientation(0);
        reInit();
        this.mRecyclerView.setLayoutManager(this.mLayoutManager);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.mRootView.getLayoutParams();
        layoutParams.width = -1;
        layoutParams.height = -2;
        layoutParams.leftMargin = 0;
        layoutParams.gravity = 81;
        this.mRootView.setLayoutParams(layoutParams);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.mRecyclerView.getLayoutParams();
        layoutParams2.gravity = 81;
        layoutParams2.bottomMargin = 0;
        this.mRecyclerView.setLayoutParams(layoutParams2);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public void updateLayout4LaptopMode(View view, @Nullable Bundle bundle) {
        c.b(view);
        this.mRecyclerView.setAdapter(this.mCvLensAdapter);
        this.mLayoutManager.setReverseLayout(false);
        this.mLayoutManager.setOrientation(0);
        reInit();
        this.mRecyclerView.setLayoutManager(this.mLayoutManager);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.mRootView.getLayoutParams();
        layoutParams.width = -1;
        layoutParams.height = -2;
        layoutParams.gravity = 80;
        layoutParams.bottomMargin = C3290b.i();
        this.mRootView.setLayoutParams(layoutParams);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.mRecyclerView.getLayoutParams();
        layoutParams2.gravity = 81;
        layoutParams2.width = -2;
        layoutParams2.bottomMargin = getResources().getDimensionPixelSize(R.dimen.c1o);
        this.mRecyclerView.setLayoutParams(layoutParams2);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public void updateView4Normal(View view, @Nullable Bundle bundle) {
        c.b(view);
        this.mRecyclerView.setAdapter(this.mCvLensAdapter);
        this.mLayoutManager.setReverseLayout(false);
        this.mLayoutManager.setOrientation(0);
        this.mRecyclerView.setLayoutManager(this.mLayoutManager);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0063  */
    @Override // com.android.camera.fragment.AbstractFragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void updateView4Pad(View view, @Nullable Bundle bundle) {
        this.mRecyclerView.setAdapter(this.mCvLensAdapter);
        this.mLayoutManager.setOrientation(1);
        this.mLayoutManager.setReverseLayout(true);
        this.mRecyclerView.setLayoutManager(this.mLayoutManager);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.mRootView.getLayoutParams();
        marginLayoutParams.width = -2;
        marginLayoutParams.height = -1;
        if (C3290b.e()) {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            if (C3594c.f29859c) {
                if (C3294f.f28108n) {
                    marginLayoutParams.height = C3290b.p(1).height();
                    marginLayoutParams.leftMargin = C3290b.p(0).left;
                } else {
                    marginLayoutParams.height = C3290b.p(1).width();
                    marginLayoutParams.leftMargin = C3290b.p(1).left;
                }
            } else if (C3290b.d()) {
                if (C3294f.f28108n) {
                    marginLayoutParams.height = C3290b.p(1).height();
                } else {
                    marginLayoutParams.height = C3290b.p(1).width();
                }
                marginLayoutParams.leftMargin = C3290b.p(0).left;
            } else {
                int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.d4a);
                if (C3294f.f28108n) {
                    marginLayoutParams.leftMargin = getResources().getDimensionPixelSize(R.dimen.d67) - (dimensionPixelSize / 2);
                    marginLayoutParams.bottomMargin = 0;
                } else {
                    marginLayoutParams.leftMargin = getResources().getDimensionPixelSize(R.dimen.d68) - (dimensionPixelSize / 2);
                    marginLayoutParams.bottomMargin = 0;
                }
            }
        }
        this.mRootView.setLayoutParams(marginLayoutParams);
        ((FrameLayout.LayoutParams) this.mRootView.getLayoutParams()).gravity = 19;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.mRecyclerView.getLayoutParams();
        layoutParams.gravity = 83;
        layoutParams.bottomMargin = getResources().getDimensionPixelSize(R.dimen.d4b);
        this.mRecyclerView.setLayoutParams(layoutParams);
    }

    private void onItemSelected(int i10, boolean z4) {
        String str = this.TAG;
        StringBuilder sb2 = new StringBuilder("onItemSelected: index = ");
        sb2.append(i10);
        sb2.append(", fromClick = ");
        sb2.append(z4);
        sb2.append(", mCurrentMode = ");
        sb2.append(this.mCurrentMode);
        sb2.append(", DataRepository.dataItemGlobal().getCurrentMode() = ");
        q qVarF = a.f();
        sb2.append(qVarF.B(qVarF.f21573r));
        LogU.i(str, sb2.toString());
        try {
            String str2 = this.mComponentRunningCvLens.getItems().get(i10).f12804p;
            int i11 = this.mComponentRunningCvLens.getItems().get(i10).f12799k;
            if (i11 > 0) {
                LogU.i(this.TAG, "onItemSelected: cvLensValue = " + str2 + " displayNameRes = " + Global.getApplication().getString(i11));
            }
            B.impl().ifPresent(new C0746z0(str2, 3));
            selectItem(i10);
        } catch (IndexOutOfBoundsException | NumberFormatException e) {
            Log.e(this.TAG, "invalid filter id: " + e.getMessage(), new Object[0]);
        }
    }
}
