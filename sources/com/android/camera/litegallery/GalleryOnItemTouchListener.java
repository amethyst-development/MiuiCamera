package com.android.camera.litegallery;

import A.C0589l2;
import Ui.j;
import Xb.I;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AlphaAnimation;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.GestureDetectorCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.fragment.s;
import com.android.camera.log.Log;
import java.util.Optional;
import m3.h;
import m3.v;
import s0.C3290b;

/* JADX INFO: loaded from: classes2.dex */
public class GalleryOnItemTouchListener implements RecyclerView.OnItemTouchListener {
    public static final String e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public GestureDetectorCompat f15508a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f15509c;
    public Handler d;

    static {
        String str = b.f15543a;
        e = "LGal_".concat("GalleryOnItemTouchListener");
    }

    public static boolean a(@Nullable View view, float f10, float f11) {
        Rect rectA = I.a(view);
        RectF rectF = new RectF(rectA.left, rectA.top, rectA.right, rectA.bottom);
        Log.d(e, "isViewUnder rectF = " + rectF + ", x = " + f10 + ", y = " + f11, new Object[0]);
        return f10 >= rectF.left && f10 < rectF.right && f11 >= rectF.top && f11 < rectF.bottom;
    }

    public final void b(RecyclerView recyclerView, boolean z4) {
        Optional.ofNullable(this.d).ifPresent(new s(24, (byte) 0));
        String str = e;
        if (recyclerView == null) {
            Log.w(str, "switchSelectedState recyclerView == null", new Object[0]);
            return;
        }
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(this.f15509c);
        View view = viewHolderFindViewHolderForAdapterPosition != null ? viewHolderFindViewHolderForAdapterPosition.itemView : null;
        if (view == null) {
            Log.w(str, "switchSelectedState select == null", new Object[0]);
            return;
        }
        float height = view.getHeight();
        float f10 = ((1.06f * height) - height) / 2.0f;
        Log.d(str, "switchSelectedState isSelected: " + z4 + ", translationYDistance: " + f10, new Object[0]);
        if (z4) {
            view.setSelected(true);
            h.a(view, true);
            View viewFindViewById = view.findViewById(v.share_and_delete);
            AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
            alphaAnimation.setDuration(200L);
            alphaAnimation.setInterpolator(new j());
            viewFindViewById.setVisibility(0);
            viewFindViewById.clearAnimation();
            viewFindViewById.startAnimation(alphaAnimation);
            recyclerView.performHapticFeedback(0);
        } else {
            view.setSelected(false);
            h.a(view, false);
            View viewFindViewById2 = view.findViewById(v.share_and_delete);
            viewFindViewById2.clearAnimation();
            viewFindViewById2.setVisibility(4);
        }
        int iFindFirstVisibleItemPosition = ((LinearLayoutManager) recyclerView.getLayoutManager()).findFirstVisibleItemPosition();
        int iFindLastVisibleItemPosition = ((LinearLayoutManager) recyclerView.getLayoutManager()).findLastVisibleItemPosition();
        StringBuilder sbB = C0589l2.b(iFindFirstVisibleItemPosition, iFindLastVisibleItemPosition, "translationOtherItems first: ", ", last: ", ", mSelectedPosition: ");
        sbB.append(this.f15509c);
        sbB.append(", isSelected: ");
        sbB.append(z4);
        sbB.append(", translationYDistance: ");
        sbB.append(f10);
        Log.d(str, sbB.toString(), new Object[0]);
        while (iFindFirstVisibleItemPosition <= iFindLastVisibleItemPosition) {
            int i10 = this.f15509c;
            if (iFindFirstVisibleItemPosition > i10) {
                if (z4) {
                    RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition2 = recyclerView.findViewHolderForAdapterPosition(iFindFirstVisibleItemPosition);
                    h.b(viewHolderFindViewHolderForAdapterPosition2 != null ? viewHolderFindViewHolderForAdapterPosition2.itemView : null, 0.0f, f10);
                } else {
                    RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition3 = recyclerView.findViewHolderForAdapterPosition(iFindFirstVisibleItemPosition);
                    h.b(viewHolderFindViewHolderForAdapterPosition3 != null ? viewHolderFindViewHolderForAdapterPosition3.itemView : null, f10, 0.0f);
                }
            } else if (iFindFirstVisibleItemPosition < i10) {
                if (z4) {
                    RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition4 = recyclerView.findViewHolderForAdapterPosition(iFindFirstVisibleItemPosition);
                    h.b(viewHolderFindViewHolderForAdapterPosition4 != null ? viewHolderFindViewHolderForAdapterPosition4.itemView : null, 0.0f, -f10);
                } else {
                    RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition5 = recyclerView.findViewHolderForAdapterPosition(iFindFirstVisibleItemPosition);
                    h.b(viewHolderFindViewHolderForAdapterPosition5 != null ? viewHolderFindViewHolderForAdapterPosition5.itemView : null, -f10, 0.0f);
                }
            }
            iFindFirstVisibleItemPosition++;
        }
        int i11 = this.f15509c;
        if (C3290b.P() || !z4) {
            return;
        }
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) recyclerView.getLayoutManager();
        int iFindFirstCompletelyVisibleItemPosition = linearLayoutManager.findFirstCompletelyVisibleItemPosition();
        int iFindLastCompletelyVisibleItemPosition = linearLayoutManager.findLastCompletelyVisibleItemPosition();
        if (i11 >= iFindFirstCompletelyVisibleItemPosition && i11 <= iFindLastCompletelyVisibleItemPosition) {
            i11 = -1;
        }
        if (i11 != -1) {
            recyclerView.smoothScrollToPosition(i11);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    public final boolean onInterceptTouchEvent(@NonNull RecyclerView recyclerView, @NonNull MotionEvent motionEvent) {
        if (b.d()) {
            return false;
        }
        this.f15508a.onTouchEvent(motionEvent);
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    public final void onRequestDisallowInterceptTouchEvent(boolean z4) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    public final void onTouchEvent(@NonNull RecyclerView recyclerView, @NonNull MotionEvent motionEvent) {
    }
}
