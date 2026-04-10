package com.android.camera.fragment.mode;

import A.X;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.R;
import com.android.camera.log.Log;
import k2.InterfaceC2832e;

/* JADX INFO: loaded from: classes2.dex */
public class ModeItemDecoration extends RecyclerView.ItemDecoration {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f14394a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f14395c;

    public ModeItemDecoration(Context context, InterfaceC2832e interfaceC2832e) {
        this.b = interfaceC2832e.m9();
        int dimensionPixelOffset = context.getResources().getDimensionPixelOffset(R.dimen.cud);
        this.f14394a = dimensionPixelOffset;
        int dimensionPixelOffset2 = context.getResources().getDimensionPixelOffset(R.dimen.cxa);
        this.f14395c = dimensionPixelOffset2;
        Log.d("ModeItemDecoration", X.g(dimensionPixelOffset2, dimensionPixelOffset, "init ModeItemDecoration, mModeListPaddingHor = ", ", mItemWidth = ", ", "), new Object[0]);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(@NonNull Rect rect, @NonNull View view, @NonNull RecyclerView recyclerView, @NonNull RecyclerView.State state) {
        super.getItemOffsets(rect, view, recyclerView, state);
        int measuredWidth = recyclerView.getMeasuredWidth();
        int i10 = this.f14394a;
        int i11 = this.b;
        int i12 = ((measuredWidth - (i10 * i11)) - (this.f14395c * 2)) / (i11 * 2);
        rect.set(i12, 0, i12, 0);
    }
}
