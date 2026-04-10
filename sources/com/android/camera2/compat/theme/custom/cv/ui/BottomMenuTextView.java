package com.android.camera2.compat.theme.custom.cv.ui;

import Y.a;
import Y.d;
import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import com.android.camera.R;
import com.android.camera.data.data.o;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.module.LongExposureModule;
import com.android.camera.ui.StrokeAdaptiveTextView;
import g6.C2634a;
import j6.C2797b;
import s0.C3290b;

/* JADX INFO: loaded from: classes2.dex */
public class BottomMenuTextView extends StrokeAdaptiveTextView {
    private boolean mNeedAlpha;
    private Typeface mTypeface;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @JacocoForceIgnore
    public BottomMenuTextView(Context context) {
        this(context, null);
    }

    public void needAlpha(boolean z4) {
        this.mNeedAlpha = z4;
        setAlpha(z4 ? 0.75f : 1.0f);
    }

    @Override // android.widget.TextView, android.view.View
    public void onWindowFocusChanged(boolean z4) {
        super.onWindowFocusChanged(z4);
        if (z4 && isActivated()) {
            setTextColor(o.x());
        }
    }

    @Override // android.view.View
    public void setActivated(boolean z4) {
        setAlpha((!this.mNeedAlpha || z4) ? 1.0f : 0.75f);
        if (z4) {
            setTextColor(o.x());
            if (!C2797b.c()) {
                setTypeface(Typeface.create(this.mTypeface, LongExposureModule.NEXT_UPDATE_DELAY, false));
            }
        } else {
            setTextColor(d.f10231c.a(R.color.withe_cv, a.f10219f.h()));
            if (!C2797b.c()) {
                setTypeface(Typeface.create(this.mTypeface, 400, false));
            }
        }
        updateActivatedIcon(z4);
        super.setActivated(z4);
    }

    public void updateActivatedIcon(boolean z4) {
        boolean z7 = a.f10219f.h() && !C3290b.Y();
        Drawable drawable = getCompoundDrawables()[0];
        if (drawable != null) {
            drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
            if (z4 || z7) {
                int iA = d.f10231c.a(R.color.top_config_color_mm, true);
                if (z4) {
                    iA = o.x();
                }
                drawable.setColorFilter(a.c(iA, true));
            } else {
                drawable.clearColorFilter();
            }
            setCompoundDrawablesWithIntrinsicBounds(drawable, (Drawable) null, (Drawable) null, (Drawable) null);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public BottomMenuTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BottomMenuTextView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        if (C2797b.c()) {
            C2634a.g(this);
        } else {
            Typeface typefaceCreate = Typeface.create("misans-normal", 0);
            this.mTypeface = typefaceCreate;
            setTypeface(Typeface.create(typefaceCreate, LongExposureModule.NEXT_UPDATE_DELAY, false));
        }
        this.isOnlyShowIcon = C3290b.Y();
    }
}
