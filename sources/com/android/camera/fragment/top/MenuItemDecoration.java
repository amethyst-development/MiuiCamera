package com.android.camera.fragment.top;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Objects;
import s0.C3290b;

/* JADX INFO: loaded from: classes2.dex */
public class MenuItemDecoration extends RecyclerView.ItemDecoration {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int[] f14847i = {R.attr.listDivider};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f14848a;
    public final Drawable b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f14849c;
    public final int d;
    public final int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f14850f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f14851g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f14852h = -1;

    public MenuItemDecoration(Context context) {
        this.f14849c = context;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(f14847i);
        this.b = typedArrayObtainStyledAttributes.getDrawable(0);
        typedArrayObtainStyledAttributes.recycle();
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        if (C3290b.P()) {
            paint.setColor(Y.d.f10231c.a(com.android.camera.R.color.top_menu_laptop_background, true));
        } else {
            paint.setColor(Y.d.f10231c.a(com.android.camera.R.color.top_menu_background_withe_line, true));
        }
        this.f14848a = C3290b.P() ? context.getResources().getInteger(com.android.camera.R.integer.e3u) : context.getResources().getInteger(com.android.camera.R.integer.e2t);
        this.d = context.getResources().getDimensionPixelSize(com.android.camera.R.dimen.dpm);
        this.e = context.getResources().getDimensionPixelSize(com.android.camera.R.dimen.dpn);
        this.f14850f = context.getResources().getDimensionPixelSize(com.android.camera.R.dimen.dpp);
        this.f14851g = context.getResources().getDimensionPixelSize(com.android.camera.R.dimen.dpq);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void onDraw(@NonNull Canvas canvas, @NonNull RecyclerView recyclerView, @NonNull RecyclerView.State state) {
        Drawable drawable;
        int childCount = recyclerView.getChildCount();
        int i10 = ((childCount / 4) + 1) * 4;
        int i11 = 0;
        while (true) {
            drawable = this.b;
            if (i11 >= i10) {
                break;
            }
            if (i11 >= childCount) {
                RecyclerView.Adapter adapter = recyclerView.getAdapter();
                Objects.requireNonNull(adapter);
                int itemCount = adapter.getItemCount();
                int childCount2 = recyclerView.getChildCount() - 1;
                if (recyclerView.getChildAdapterPosition(recyclerView.getChildAt(childCount2)) >= itemCount - 1) {
                    int left = recyclerView.getChildAt(childCount2).getLeft();
                    int right = recyclerView.getChildAt(childCount2).getRight();
                    int top = recyclerView.getChildAt(i11 - this.f14848a).getTop();
                    drawable.setBounds(left, top, right, top + 2);
                    drawable.draw(canvas);
                }
            } else {
                View childAt = recyclerView.getChildAt(i11);
                int left2 = childAt.getLeft();
                int right2 = childAt.getRight() + 2;
                int top2 = childAt.getTop();
                drawable.setBounds(left2, top2, right2, top2 + 2);
                drawable.draw(canvas);
            }
            i11++;
        }
        int childCount3 = recyclerView.getChildCount();
        int i12 = this.f14848a;
        int i13 = ((childCount3 / i12) + 1) * i12;
        for (int i14 = 0; i14 < i13; i14++) {
            if (i14 % this.f14848a != this.f14852h) {
                if (i14 >= childCount3) {
                    RecyclerView.Adapter adapter2 = recyclerView.getAdapter();
                    Objects.requireNonNull(adapter2);
                    int itemCount2 = adapter2.getItemCount();
                    int childCount4 = recyclerView.getChildCount() - 1;
                    if (recyclerView.getChildAdapterPosition(recyclerView.getChildAt(childCount4)) >= itemCount2 - 1) {
                        int right3 = recyclerView.getChildAt(childCount4).getRight();
                        drawable.setBounds(right3, recyclerView.getChildAt(i14 - this.f14848a).getTop(), right3 + 2, recyclerView.getChildAt(i14 - this.f14848a).getBottom());
                        drawable.draw(canvas);
                    }
                } else {
                    View childAt2 = recyclerView.getChildAt(i14);
                    int top3 = childAt2.getTop();
                    int bottom = childAt2.getBottom();
                    int right4 = childAt2.getRight();
                    drawable.setBounds(right4, top3, right4 + 2, bottom);
                    drawable.draw(canvas);
                }
            }
        }
        float f10 = this.e;
        float width = (recyclerView.getWidth() / 2.0f) - (f10 / 2.0f);
        float height = recyclerView.getHeight();
        float f11 = this.d;
        float f12 = height - (f11 / 2.0f);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setColor(this.f14849c.getColor(com.android.camera.R.color.top_menu_slide_color));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeWidth(f11);
        float f13 = width + f10;
        canvas.drawLine(width, f12, f13, f12, paint);
        int iComputeHorizontalScrollExtent = recyclerView.computeHorizontalScrollExtent();
        int iComputeHorizontalScrollRange = recyclerView.computeHorizontalScrollRange();
        int iComputeHorizontalScrollOffset = recyclerView.computeHorizontalScrollOffset();
        float f14 = iComputeHorizontalScrollRange - iComputeHorizontalScrollExtent;
        paint.setColor(-1);
        paint.setStrokeWidth(this.f14850f);
        if (f14 <= 0.0f) {
            canvas.drawLine(width, f12, f13, f12, paint);
            return;
        }
        float f15 = (r2 - r12) * (iComputeHorizontalScrollOffset / f14);
        canvas.drawLine(width + f15, f12, width + this.f14851g + f15, f12, paint);
    }
}
