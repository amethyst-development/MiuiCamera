package miuix.slidingwidget.widget;

import Ii.a;
import Ii.d;
import Ii.e;
import Ii.f;
import Ji.b;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CompoundButton;
import android.widget.Switch;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.SwitchCompat;

/* JADX INFO: loaded from: classes6.dex */
public class SlidingSwitchCompat extends SwitchCompat {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f26480a;

    /* JADX WARN: Illegal instructions before constructor call */
    public SlidingSwitchCompat(Context context, AttributeSet attributeSet) {
        int i10 = a.slidingButtonStyle;
        super(context, attributeSet, i10);
        b bVar = new b(this);
        this.f26480a = bVar;
        bVar.c();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f.SlidingButton, i10, e.Widget_SlidingButton_DayNight);
        bVar.d(context, typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.appcompat.widget.SwitchCompat, android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        b bVar = this.f26480a;
        if (bVar != null) {
            bVar.l();
        }
    }

    @Override // android.view.View
    public float getAlpha() {
        b bVar = this.f26480a;
        return bVar != null ? bVar.f4145S : super.getAlpha();
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // androidx.appcompat.widget.SwitchCompat, android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void jumpDrawablesToCurrentState() {
        StateListDrawable stateListDrawable;
        super.jumpDrawablesToCurrentState();
        b bVar = this.f26480a;
        if (bVar == null || (stateListDrawable = bVar.f4163s) == null) {
            return;
        }
        stateListDrawable.jumpToCurrentState();
    }

    @Override // androidx.appcompat.widget.SwitchCompat, android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        b bVar = this.f26480a;
        if (bVar == null) {
            super.onDraw(canvas);
        } else {
            bVar.f(canvas);
        }
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        b bVar = this.f26480a;
        if (bVar != null) {
            bVar.g(motionEvent);
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // androidx.appcompat.widget.SwitchCompat, android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setCheckable(true);
        accessibilityNodeInfo.setChecked(isChecked());
        accessibilityNodeInfo.setClickable(true);
        accessibilityNodeInfo.setClassName(Switch.class.getName());
        if (Build.VERSION.SDK_INT >= 30) {
            accessibilityNodeInfo.setStateDescription(isChecked() ? getContext().getResources().getString(d.accessibility_sliding_button_state_description_on) : getContext().getResources().getString(d.accessibility_sliding_button_state_description_off));
        }
    }

    @Override // androidx.appcompat.widget.SwitchCompat, android.widget.TextView, android.view.View
    public final void onMeasure(int i10, int i11) {
        b bVar = this.f26480a;
        setMeasuredDimension(bVar.e, bVar.f4150f);
        bVar.k();
    }

    @Override // android.view.View
    public final boolean onSetAlpha(int i10) {
        return true;
    }

    @Override // androidx.appcompat.widget.SwitchCompat, android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!isEnabled()) {
            return false;
        }
        b bVar = this.f26480a;
        if (bVar == null) {
            return true;
        }
        bVar.h(motionEvent);
        return true;
    }

    @Override // android.widget.CompoundButton, android.view.View
    public final boolean performClick() {
        super.performClick();
        b bVar = this.f26480a;
        if (bVar == null) {
            return true;
        }
        bVar.e();
        return true;
    }

    @Override // android.view.View
    public void setAlpha(float f10) {
        super.setAlpha(f10);
        b bVar = this.f26480a;
        if (bVar != null) {
            bVar.f4145S = f10;
        }
        invalidate();
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
    }

    @Override // androidx.appcompat.widget.SwitchCompat, android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z4) {
        if (isChecked() != z4) {
            super.setChecked(z4);
            boolean zIsChecked = isChecked();
            b bVar = this.f26480a;
            if (bVar != null) {
                bVar.i(zIsChecked);
            }
        }
    }

    @Override // android.view.View
    public final void setLayerType(int i10, @Nullable Paint paint) {
        super.setLayerType(i10, paint);
        b bVar = this.f26480a;
        if (bVar != null) {
            bVar.j(i10);
        }
    }

    public void setOnPerformCheckedChangeListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        b bVar = this.f26480a;
        if (bVar != null) {
            bVar.f4161q = onCheckedChangeListener;
        }
    }

    @Override // android.view.View
    public void setPressed(boolean z4) {
        super.setPressed(z4);
        invalidate();
    }

    @Override // androidx.appcompat.widget.SwitchCompat, android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        b bVar;
        return super.verifyDrawable(drawable) || ((bVar = this.f26480a) != null && drawable == bVar.f4163s);
    }
}
