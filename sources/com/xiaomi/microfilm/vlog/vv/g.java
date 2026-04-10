package com.xiaomi.microfilm.vlog.vv;

import android.view.MotionEvent;
import android.view.View;
import androidx.viewpager.widget.ViewPager;

/* JADX INFO: loaded from: classes6.dex */
public final class g implements View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f18989a = -1;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f18990c;
    public final /* synthetic */ FragmentVVPreview d;

    /* JADX DEBUG: Incorrect args count in method signature: ()V */
    public g(FragmentVVPreview fragmentVVPreview, int i10, int i11) {
        this.d = fragmentVVPreview;
        this.b = i10;
        this.f18990c = i11;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        ViewPager viewPager;
        int action = motionEvent.getAction();
        FragmentVVPreview fragmentVVPreview = this.d;
        if (action != 0) {
            if (action != 1 || (viewPager = fragmentVVPreview.b) == null || fragmentVVPreview.f18882c == null) {
                return false;
            }
            int i10 = this.f18989a;
            if (i10 >= 0) {
                viewPager.setCurrentItem(i10);
                this.f18989a = -1;
            }
            return true;
        }
        if (fragmentVVPreview.b == null || fragmentVVPreview.f18882c == null) {
            return false;
        }
        float x2 = motionEvent.getX();
        if (x2 < this.b) {
            int currentItem = fragmentVVPreview.b.getCurrentItem();
            if (currentItem > 0) {
                this.f18989a = currentItem - 1;
            }
        } else {
            if (x2 < this.f18990c - r7) {
                return false;
            }
            int currentItem2 = fragmentVVPreview.b.getCurrentItem();
            if (currentItem2 < fragmentVVPreview.f18882c.getCount() - 1) {
                this.f18989a = currentItem2 + 1;
            }
        }
        return true;
    }
}
