package com.android.camera.fragment.top;

import A.RunnableC0650y;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import androidx.exifinterface.media.ExifInterface;
import com.android.camera.R;
import com.android.camera.fragment.CommonRecyclerViewHolder;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import f0.C2291D;
import f0.C2301c;
import j6.C2797b;

/* JADX INFO: loaded from: classes2.dex */
public class TopExpendView extends LinearLayout {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f14870i = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public TopExpandAdapter f14871a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f14872c;
    public boolean d;
    public boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f14873f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f14874g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ObjectAnimator f14875h;

    public TopExpendView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.d = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00b9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(View view, int i10, RunnableC0650y runnableC0650y) {
        int left;
        TopExpandAdapter topExpandAdapter;
        view.animate().cancel();
        view.clearAnimation();
        long j10 = C2797b.f22998n * 200;
        if (Xb.I.b(getContext())) {
            left = view.getRight();
            topExpandAdapter = this.f14871a;
        } else {
            left = view.getLeft();
            topExpandAdapter = this.f14871a;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationX", 0.0f, -(left - topExpandAdapter.f14867f));
        objectAnimatorOfFloat.setDuration(j10);
        objectAnimatorOfFloat.setInterpolator(new Ui.j());
        objectAnimatorOfFloat.addListener(new Q(this, view, runnableC0650y));
        LabelItemView labelItemView = (LabelItemView) view;
        Object obj = (labelItemView.d || !(i10 == this.f14871a.getSelectPosition())) ? labelItemView : labelItemView.b.getVisibility() == 0 ? labelItemView.b : null;
        if (obj != null) {
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(obj, "alpha", 1.0f, 0.0f);
            objectAnimatorOfFloat2.setDuration(j10);
            objectAnimatorOfFloat2.setInterpolator(new Ui.g());
            objectAnimatorOfFloat2.start();
        }
        if (i10 == this.f14871a.getSelectPosition()) {
            TopExpandAdapter topExpandAdapter2 = this.f14871a;
            if (topExpandAdapter2.f14869h == topExpandAdapter2.getSelectPosition() && !b()) {
                com.android.camera.data.data.o.x();
                int iA = Y.d.f10231c.a(R.color.top_config_color_mm, true);
                labelItemView.setColorAndRefresh(iA);
                labelItemView.setColorFilter(Y.a.c(iA, true));
            } else if (i10 == this.f14871a.getSelectPosition() && b()) {
                labelItemView.setColorAndRefresh(com.android.camera.data.data.o.x());
                labelItemView.setColorFilter(Y.a.c(com.android.camera.data.data.o.x(), true));
            }
        }
        objectAnimatorOfFloat.start();
    }

    public final boolean b() {
        com.android.camera.data.data.c cVar;
        TopExpandAdapter topExpandAdapter = this.f14871a;
        if (topExpandAdapter == null || (cVar = topExpandAdapter.f14865a) == null) {
            return false;
        }
        com.android.camera.data.data.d dVar = (com.android.camera.data.data.d) topExpandAdapter.e.get(topExpandAdapter.getSelectPosition());
        if ((cVar instanceof b0.F) && (dVar.f12804p.equals("on") || dVar.f12804p.equals("normal"))) {
            return true;
        }
        if ((cVar instanceof b0.D) && (dVar.f12804p.equals(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE) || dVar.f12804p.equals(ExifInterface.GPS_MEASUREMENT_2D) || dVar.f12804p.equals("101") || dVar.f12804p.equals("104") || dVar.f12804p.equals("107"))) {
            return true;
        }
        if (!(cVar instanceof C2291D) || TextUtils.equals("off", dVar.f12804p)) {
            return (cVar instanceof C2301c) && !TextUtils.equals("normal", dVar.f12804p);
        }
        return true;
    }

    public int getEndViewRight() {
        return this.b;
    }

    public int getStartViewLeft() {
        return this.f14872c;
    }

    public void setAdapter(TopExpandAdapter topExpandAdapter) {
        this.f14871a = topExpandAdapter;
        removeAllViews();
        int size = this.f14871a.e.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f14871a.getClass();
            CommonRecyclerViewHolder commonRecyclerViewHolder = new CommonRecyclerViewHolder(LayoutInflater.from(getContext()).inflate(R.layout.emy, (ViewGroup) this, false));
            View view = commonRecyclerViewHolder.itemView;
            this.f14871a.onBindViewHolder(commonRecyclerViewHolder, i10);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
            LabelItemView labelItemView = (LabelItemView) view;
            if (labelItemView.d) {
                layoutParams.weight = 1.0f;
                layoutParams.height = labelItemView.getResources().getDimensionPixelSize(R.dimen.dn8);
                labelItemView.f14844c.setMaxWidth(labelItemView.a(size)[1]);
                boolean z4 = labelItemView.e;
                if ((z4 && i10 == size - 1) || (!z4 && i10 == 0)) {
                    layoutParams.leftMargin = labelItemView.a(size)[0];
                } else if ((z4 && i10 == 0) || (!z4 && i10 == size - 1)) {
                    layoutParams.rightMargin = labelItemView.a(size)[0];
                }
            } else {
                int i11 = labelItemView.a(size)[0];
                layoutParams.leftMargin = i11;
                layoutParams.rightMargin = i11;
            }
            view.setLayoutParams(layoutParams);
            view.setVisibility(4);
            addView(view);
        }
        getViewTreeObserver().addOnGlobalLayoutListener(new O(this));
    }

    @JacocoForceIgnore
    public void setAnimEnable(boolean z4) {
        this.d = z4;
    }

    public void setRotation(int i10) {
        this.f14874g = i10;
    }
}
