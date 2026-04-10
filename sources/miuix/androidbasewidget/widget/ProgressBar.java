package miuix.androidbasewidget.widget;

import Ci.b;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import jh.C2820a;
import jh.e;
import jh.f;
import jh.g;

/* JADX INFO: loaded from: classes6.dex */
public class ProgressBar extends android.widget.ProgressBar {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Drawable f24307a;

    /* JADX WARN: Illegal instructions before constructor call */
    public ProgressBar(Context context, AttributeSet attributeSet) {
        int i10 = C2820a.progressBarStyle;
        super(context, attributeSet, i10);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, g.ProgressBar, i10, f.Widget_ProgressBar_Horizontal_DayNight);
        Drawable drawable = this.f24307a;
        if (drawable != null && drawable.getClass().getName().equals("android.graphics.drawable.AnimatedRotateDrawable")) {
            int i11 = typedArrayObtainStyledAttributes.getInt(g.ProgressBar_indeterminateFramesCount, 48);
            Class<?> cls = drawable.getClass();
            Class cls2 = Integer.TYPE;
            b.c(drawable, b.b(cls, "setFramesCount", cls2), Integer.valueOf(i11));
            b.c(drawable, b.b(cls, "setFramesDuration", cls2), Integer.valueOf(typedArrayObtainStyledAttributes.getInt(g.ProgressBar_indeterminateFramesDuration, 25)));
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.widget.ProgressBar, android.view.View
    public CharSequence getAccessibilityClassName() {
        return View.class.getName();
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (accessibilityNodeInfo.getRangeInfo() == null) {
            if (Build.VERSION.SDK_INT >= 30) {
                accessibilityNodeInfo.setStateDescription(getContext().getString(e.miuix_progressbar_loading));
            } else {
                accessibilityNodeInfo.setContentDescription(getContext().getString(e.miuix_progressbar_loading));
            }
        }
    }

    @Override // android.widget.ProgressBar
    public void setIndeterminateDrawable(Drawable drawable) {
        super.setIndeterminateDrawable(drawable);
        if (this.f24307a != drawable) {
            this.f24307a = drawable;
        }
    }
}
