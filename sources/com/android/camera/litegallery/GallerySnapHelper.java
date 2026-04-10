package com.android.camera.litegallery;

import A.S;
import Ui.g;
import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.LinearSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.log.Log;
import s0.C3290b;

/* JADX INFO: loaded from: classes2.dex */
public class GallerySnapHelper extends LinearSnapHelper {
    public static final String b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public RecyclerView f15510a;

    public class a extends LinearSmoothScroller {
        public a(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.LinearSmoothScroller
        public final float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
            float fWidth = 300 / C3290b.g(9).width();
            Log.d(GallerySnapHelper.b, S.e(fWidth, "calculateSpeedPerPixel speedPerPixel: "), new Object[0]);
            return fWidth;
        }

        @Override // androidx.recyclerview.widget.LinearSmoothScroller, androidx.recyclerview.widget.RecyclerView.SmoothScroller
        public final void onTargetFound(View view, RecyclerView.State state, RecyclerView.SmoothScroller.Action action) {
            GallerySnapHelper gallerySnapHelper = GallerySnapHelper.this;
            RecyclerView recyclerView = gallerySnapHelper.f15510a;
            if (recyclerView == null) {
                return;
            }
            int[] iArrCalculateDistanceToFinalSnap = gallerySnapHelper.calculateDistanceToFinalSnap(recyclerView.getLayoutManager(), view);
            int i10 = iArrCalculateDistanceToFinalSnap[0];
            int i11 = iArrCalculateDistanceToFinalSnap[1];
            int iCalculateTimeForDeceleration = calculateTimeForDeceleration(Math.max(Math.abs(i10), Math.abs(i11)));
            if (iCalculateTimeForDeceleration > 0) {
                action.update(i10, i11, iCalculateTimeForDeceleration, new g());
            }
        }
    }

    static {
        String str = b.f15543a;
        b = "LGal_".concat("GallerySnapHelper");
    }

    @Override // androidx.recyclerview.widget.SnapHelper
    public final int[] calculateScrollDistance(int i10, int i11) {
        int[] iArr = new int[2];
        int iWidth = C3290b.g(9).width();
        if (i10 <= 0) {
            iWidth = -iWidth;
        }
        iArr[0] = iWidth;
        return iArr;
    }

    @Override // androidx.recyclerview.widget.SnapHelper
    @Nullable
    public final RecyclerView.SmoothScroller createScroller(@NonNull RecyclerView.LayoutManager layoutManager) {
        return createSnapScroller(layoutManager);
    }

    @Override // androidx.recyclerview.widget.SnapHelper
    @Nullable
    @Deprecated
    public final LinearSmoothScroller createSnapScroller(@NonNull RecyclerView.LayoutManager layoutManager) {
        if (layoutManager instanceof RecyclerView.SmoothScroller.ScrollVectorProvider) {
            return new a(this.f15510a.getContext());
        }
        return null;
    }
}
