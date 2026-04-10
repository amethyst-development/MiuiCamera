package com.android.camera2.compat.theme.custom.mm.top;

import A.C0628t2;
import A.E1;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import cc.C1439d;
import com.android.camera.jacoco.JacocoIgnore;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class MenuExpendBaseAnimationComponent {
    public View mAnchorView;
    protected ArrayList<View> mHidedViews;
    public int mIndex;
    public boolean mShown;
    public r2.g mTopConfigItem;
    public MenuExpendViewMM mTopExpendView;
    public RecyclerView mTopMenuRV;
    public int spacesItemHeight;
    public int spacesItemWidth;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$reverse$0() {
        Iterator<View> it = this.mHidedViews.iterator();
        while (it.hasNext()) {
            it.next().setEnabled(true);
        }
        hideExpendView();
        this.mHidedViews.clear();
        this.mTopExpendView = null;
    }

    public void addHorizontalTopBarItemInAnimator(int i10, View view) {
    }

    public void addHorizontalTopBarItemOutAnimator(int i10, View view) {
    }

    public void addTopMenuFadeAnimator(View view) {
    }

    public void addTopMenuRecoverAnimator(View view) {
    }

    @JacocoIgnore(ignore = false, key = "isFlipPhone", type = 0)
    public void addVerticalTopBarItemInAnimator(int i10, View view) {
    }

    @JacocoIgnore(ignore = false, key = "isFlipPhone", type = 0)
    public void addVerticalTopBarItemOutAnimator(int i10, View view) {
    }

    public void hideExpendView() {
        MenuExpendViewMM menuExpendViewMM = this.mTopExpendView;
        if (menuExpendViewMM != null) {
            menuExpendViewMM.setVisibility(8);
            this.mTopExpendView.setOnClickListener(null);
            this.mTopMenuRV.setImportantForAccessibility(0);
        }
    }

    public void hideHorizontalOtherViews(boolean z4, int i10, List<View> list) {
        if (this.mShown) {
            return;
        }
        this.mShown = true;
        ArrayList<View> arrayList = this.mHidedViews;
        if (arrayList == null) {
            this.mHidedViews = new ArrayList<>();
        } else {
            arrayList.clear();
        }
        r2.g gVar = this.mTopConfigItem;
        int i11 = this.mIndex;
        int i12 = this.spacesItemWidth;
        for (View view : list) {
            r2.g gVar2 = (r2.g) view.getTag();
            if (gVar2 != null) {
                int i13 = gVar2.b;
                int i14 = i11 > i13 ? (-i12) * 4 : i11 < i13 ? i12 * 4 : 0;
                if (gVar2.f27820c == gVar.f27820c) {
                    view.setVisibility(8);
                } else {
                    if (z4) {
                        i14 = -i14;
                    }
                    addHorizontalTopBarItemOutAnimator(i14, view);
                }
                this.mHidedViews.add(view);
            }
        }
    }

    @JacocoIgnore(ignore = false, key = "isFlipPhone", type = 0)
    public void hideVerticalOtherViews(boolean z4, int i10, List<View> list) {
        if (this.mShown) {
            return;
        }
        this.mShown = true;
        ArrayList<View> arrayList = this.mHidedViews;
        if (arrayList == null) {
            this.mHidedViews = new ArrayList<>();
        } else {
            arrayList.clear();
        }
        r2.g gVar = this.mTopConfigItem;
        int i11 = this.mIndex;
        int i12 = this.spacesItemHeight;
        for (View view : list) {
            r2.g gVar2 = (r2.g) view.getTag();
            if (gVar2 != null) {
                int i13 = gVar2.b;
                int i14 = i11 > i13 ? (-i12) * 4 : i11 < i13 ? i12 * 4 : 0;
                if (gVar2.f27820c == gVar.f27820c) {
                    view.setVisibility(8);
                } else {
                    addVerticalTopBarItemOutAnimator(i14, view);
                }
                this.mHidedViews.add(view);
            }
        }
    }

    public boolean isExpendAnimRunning() {
        MenuExpendViewMM menuExpendViewMM = this.mTopExpendView;
        return menuExpendViewMM != null && menuExpendViewMM.isExpendAnimRunning();
    }

    public boolean reverse(boolean z4, boolean z7, boolean z10) {
        int i10;
        int i11;
        int i12;
        int i13;
        MenuExpendViewMM menuExpendViewMM = this.mTopExpendView;
        if (menuExpendViewMM != null && menuExpendViewMM.isExpendAnimRunning()) {
            return true;
        }
        MenuExpendViewMM menuExpendViewMM2 = this.mTopExpendView;
        if (menuExpendViewMM2 != null && menuExpendViewMM2.isShrinkAnimRunning()) {
            return true;
        }
        if (!this.mShown) {
            return false;
        }
        if (this.mTopExpendView != null) {
            C1439d.f().p();
        }
        this.mShown = false;
        ArrayList<View> arrayList = this.mHidedViews;
        if (arrayList != null) {
            r2.g gVar = this.mTopConfigItem;
            int i14 = this.mIndex;
            for (View view : arrayList) {
                r2.g gVar2 = (r2.g) view.getTag();
                int i15 = gVar2.b;
                if (z10) {
                    if (i14 > i15) {
                        i13 = -this.spacesItemHeight;
                    } else {
                        if (i14 < i15) {
                            i13 = this.spacesItemHeight;
                        }
                        i12 = 0;
                        i11 = 0;
                    }
                    i12 = i13 * 4;
                    i11 = 0;
                } else {
                    if (i14 > i15) {
                        i10 = -this.spacesItemWidth;
                    } else {
                        if (i14 < i15) {
                            i10 = this.spacesItemWidth;
                        }
                        i12 = 0;
                        i11 = 0;
                    }
                    i11 = i10;
                    i12 = 0;
                }
                if (gVar2.f27820c == gVar.f27820c) {
                    view.setVisibility(0);
                    if (C0628t2.f402f.d) {
                        view.sendAccessibilityEvent(128);
                    }
                } else if (z10) {
                    addVerticalTopBarItemInAnimator(i12, view);
                } else {
                    if (z7) {
                        i11 = -i11;
                    }
                    addHorizontalTopBarItemInAnimator(i11, view);
                }
            }
        }
        this.mTopExpendView.revertExpendView(z4, new E1(this, 22));
        return true;
    }

    public void showExpendView() {
        if (this.mTopExpendView != null) {
            C1439d.f().p();
            this.mTopExpendView.setVisibility(0);
            this.mTopMenuRV.setImportantForAccessibility(4);
        }
    }
}
