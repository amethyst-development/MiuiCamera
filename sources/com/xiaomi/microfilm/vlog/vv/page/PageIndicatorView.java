package com.xiaomi.microfilm.vlog.vv.page;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import com.android.camera.R;
import java.util.ArrayList;
import s0.C3294f;

/* JADX INFO: loaded from: classes6.dex */
public class PageIndicatorView extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f18999a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f19000c;
    public ArrayList d;

    public PageIndicatorView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.b = 5;
        this.f19000c = 4;
        this.d = null;
        this.f18999a = context;
        setGravity(17);
        setOrientation(0);
        this.b = C3294f.b(this.b);
        this.f19000c = C3294f.b(this.f19000c);
    }

    public final void a(int i10) {
        ArrayList arrayList = this.d;
        if (arrayList == null) {
            this.d = new ArrayList();
        } else {
            arrayList.clear();
            removeAllViews();
        }
        int i11 = this.b;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i11, i11);
        int i12 = this.f19000c;
        layoutParams.setMargins(i12, i12, i12, i12);
        for (int i13 = 0; i13 < i10; i13++) {
            View view = new View(this.f18999a);
            view.setBackgroundResource(R.drawable.bg_vv_indicator_unselected);
            addView(view, layoutParams);
            this.d.add(view);
        }
        if (this.d.size() > 0) {
            ((View) this.d.get(0)).setBackgroundResource(R.drawable.bg_vv_indicator_selected);
        }
    }

    public void setSelectedPage(int i10) {
        if (this.d != null) {
            for (int i11 = 0; i11 < this.d.size(); i11++) {
                if (i11 == i10) {
                    ((View) this.d.get(i11)).setBackgroundResource(R.drawable.bg_vv_indicator_selected);
                } else {
                    ((View) this.d.get(i11)).setBackgroundResource(R.drawable.bg_vv_indicator_unselected);
                }
            }
        }
    }
}
