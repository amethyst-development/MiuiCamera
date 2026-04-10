package com.android.camera.fragment.top;

import android.content.Context;
import android.graphics.ColorFilter;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.android.camera.R;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.ui.ColorImageView;
import com.android.camera.ui.ScrollTextview;

/* JADX INFO: loaded from: classes2.dex */
public class LabelItemView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ColorImageView f14843a;
    public final ColorImageView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ScrollTextview f14844c;
    public boolean d;
    public final boolean e;

    public LabelItemView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.e = Xb.I.b(context);
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.e76, (ViewGroup) this, true);
        this.f14843a = (ColorImageView) viewInflate.findViewById(R.id.main_image);
        this.b = (ColorImageView) viewInflate.findViewById(R.id.label_image);
        this.f14844c = (ScrollTextview) viewInflate.findViewById(R.id.label_text);
    }

    @JacocoForceIgnore
    public final int[] a(int i10) {
        int[] iArr = {getResources().getDimensionPixelSize(R.dimen.do4), -2};
        if (this.d) {
            if (i10 == 2) {
                iArr[0] = getResources().getDimensionPixelSize(R.dimen.do5);
                iArr[1] = getResources().getDimensionPixelSize(R.dimen.do_);
            } else if (i10 == 3) {
                iArr[0] = getResources().getDimensionPixelSize(R.dimen.do6);
                iArr[1] = getResources().getDimensionPixelSize(R.dimen.doa);
            } else if (i10 == 4) {
                iArr[0] = getResources().getDimensionPixelSize(R.dimen.do7);
                iArr[1] = getResources().getDimensionPixelSize(R.dimen.dob);
            } else if (i10 == 5) {
                iArr[0] = getResources().getDimensionPixelSize(R.dimen.do8);
                iArr[1] = getResources().getDimensionPixelSize(R.dimen.doc);
            }
        }
        return iArr;
    }

    public final void b(boolean z4, com.android.camera.data.data.d dVar) {
        this.d = z4;
        if (z4) {
            this.f14844c.setText(dVar.f12799k);
            this.f14844c.setVisibility(0);
            return;
        }
        this.f14843a.setVisibility(0);
        int i10 = dVar.f12793c;
        if (i10 >= 0) {
            this.f14843a.setImageResource(i10);
        }
        Y.d dVar2 = Y.d.f10231c;
        int i11 = dVar.e;
        if (!TextUtils.isEmpty(dVar2.b)) {
            i11 = -1;
        }
        if (i11 >= 0) {
            this.f14843a.setBackgroundResource(i11);
        } else {
            this.f14843a.setBackground(null);
        }
        int i12 = dVar.f12797i;
        if (i12 >= 0) {
            this.b.setImageResource(i12);
            this.b.setVisibility(0);
        } else {
            this.b.setVisibility(8);
        }
        int i13 = TextUtils.isEmpty(Y.d.f10231c.b) ? dVar.f12798j : -1;
        if (i13 >= 0) {
            this.b.setBackgroundResource(i13);
        } else {
            this.b.setBackground(null);
        }
    }

    public void setColorAndRefresh(@ColorInt int i10) {
        if (this.f14843a.getVisibility() == 0) {
            this.f14843a.setColorAndRefresh(i10);
        }
        if (this.b.getVisibility() == 0) {
            this.b.setColorAndRefresh(i10);
        }
        if (this.f14844c.getVisibility() == 0) {
            this.f14844c.setTextColor(i10);
        }
    }

    public void setColorFilter(ColorFilter colorFilter) {
        if (this.f14843a.getVisibility() == 0) {
            this.f14843a.setColorFilter(colorFilter);
        }
        if (this.b.getVisibility() == 0) {
            this.b.setColorFilter(colorFilter);
        }
    }

    @Override // android.view.View
    public void setRotation(float f10) {
        if (this.d) {
            return;
        }
        super.setRotation(f10);
    }
}
