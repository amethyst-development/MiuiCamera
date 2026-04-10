package miuix.androidbasewidget.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;

/* JADX INFO: loaded from: classes6.dex */
public class StateEditText extends EditText {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public a f24366h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f24367i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f24368j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Drawable[] f24369k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f24370l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public StaticLayout f24371m;

    public static abstract class a {
        public a(Context context, AttributeSet attributeSet) {
        }

        public abstract Drawable[] getWidgetDrawables();

        public void onAttached(StateEditText stateEditText) {
        }

        public void onDetached() {
        }

        public abstract void onPopulateNodeForVirtualView(int i10, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat);

        public abstract void onWidgetClick(int i10);
    }

    private int getLabelLength() {
        return this.f24368j;
    }

    private int getWidgetLength() {
        Drawable[] drawableArr = this.f24369k;
        if (drawableArr == null) {
            return 0;
        }
        int intrinsicWidth = 0;
        for (Drawable drawable : drawableArr) {
            intrinsicWidth += drawable.getIntrinsicWidth();
        }
        return intrinsicWidth;
    }

    @Override // android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        throw null;
    }

    @Override // miuix.androidbasewidget.widget.EditText, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z4;
        a aVar;
        if (this.f24366h == null) {
            z4 = false;
        } else {
            if (this.f24369k != null) {
                int scrollX = getScrollX();
                int i10 = 0;
                while (true) {
                    Drawable[] drawableArr = this.f24369k;
                    if (i10 >= drawableArr.length) {
                        break;
                    }
                    Rect bounds = drawableArr[i10].getBounds();
                    if (motionEvent.getX() >= bounds.right - scrollX || motionEvent.getX() <= bounds.left - scrollX) {
                        i10++;
                    } else {
                        int action = motionEvent.getAction();
                        if (action == 0) {
                            this.f24370l = true;
                        } else if (action != 1) {
                            if (action == 3 && this.f24370l) {
                                this.f24370l = false;
                            }
                        } else if (this.f24370l && (aVar = this.f24366h) != null) {
                            aVar.onWidgetClick(i10);
                            this.f24370l = false;
                            z4 = true;
                        }
                        z4 = this.f24370l;
                    }
                }
            }
            this.f24370l = false;
            z4 = false;
        }
        return z4 || super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.widget.TextView
    public int getCompoundPaddingLeft() {
        return super.getCompoundPaddingLeft() + (getLayoutDirection() == 1 ? getWidgetLength() : getLabelLength());
    }

    @Override // android.widget.TextView
    public int getCompoundPaddingRight() {
        return super.getCompoundPaddingRight() + (getLayoutDirection() == 1 ? getLabelLength() : getWidgetLength());
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int i10 = 1;
        if (this.f24369k != null) {
            int width = getWidth();
            int height = getHeight();
            int scrollX = getScrollX();
            int paddingEnd = getPaddingEnd();
            Drawable drawable = getCompoundDrawablesRelative()[2];
            int intrinsicWidth = drawable == null ? 0 : drawable.getIntrinsicWidth();
            int i11 = height / 2;
            int i12 = 0;
            int i13 = 0;
            while (true) {
                Drawable[] drawableArr = this.f24369k;
                if (i12 >= drawableArr.length) {
                    break;
                }
                int intrinsicWidth2 = drawableArr[i12].getIntrinsicWidth();
                int intrinsicHeight = this.f24369k[i12].getIntrinsicHeight();
                if (getLayoutDirection() == i10) {
                    int i14 = scrollX + paddingEnd + intrinsicWidth;
                    int i15 = intrinsicHeight / 2;
                    this.f24369k[i12].setBounds(i14 + i13, i11 - i15, i14 + intrinsicWidth2 + i13, i15 + i11);
                } else {
                    int i16 = ((scrollX + width) - paddingEnd) - intrinsicWidth;
                    int i17 = intrinsicHeight / 2;
                    this.f24369k[i12].setBounds((i16 - intrinsicWidth2) - i13, i11 - i17, i16 - i13, i17 + i11);
                }
                this.f24369k[i12].draw(canvas);
                i12++;
                i13 = intrinsicWidth2;
                i10 = 1;
            }
        }
        if (TextUtils.isEmpty(this.f24367i) || this.f24371m == null) {
            return;
        }
        int color = getPaint().getColor();
        getPaint().setColor(getCurrentTextColor());
        int paddingStart = getPaddingStart();
        Drawable drawable2 = getCompoundDrawablesRelative()[0];
        int intrinsicWidth3 = drawable2 != null ? drawable2.getIntrinsicWidth() : 0;
        float fMax = Math.max(0.0f, (getMeasuredHeight() - this.f24371m.getHeight()) / 2.0f);
        canvas.save();
        if (getLayoutDirection() == 1) {
            canvas.translate((((getWidth() + getScrollX()) - intrinsicWidth3) - this.f24368j) - paddingStart, fMax);
        } else {
            canvas.translate(getScrollX() + paddingStart + intrinsicWidth3, fMax);
        }
        this.f24371m.draw(canvas);
        canvas.restore();
        getPaint().setColor(color);
    }

    @Override // miuix.androidbasewidget.widget.EditText, android.widget.TextView, android.view.View
    public final void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (TextUtils.isEmpty(this.f24367i) || this.f24371m == null) {
            return;
        }
        if (this.f24368j > getMeasuredWidth() / 2) {
            this.f24368j = getMeasuredWidth() / 2;
            String str = this.f24367i;
            StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(str, 0, str.length(), getPaint(), this.f24368j);
            builderObtain.setLineSpacing(0.0f, 0.0f);
            this.f24371m = builderObtain.build();
        }
        int paddingBottom = getPaddingBottom() + getPaddingTop() + this.f24371m.getHeight();
        if (paddingBottom > getMeasuredHeight()) {
            setMeasuredDimension(getMeasuredWidth(), paddingBottom);
        }
    }

    @Override // android.widget.TextView
    public void setInputType(int i10) {
        Typeface typeface = getTypeface();
        super.setInputType(i10);
        setTypeface(typeface);
    }

    public void setLabel(String str) {
        this.f24367i = str;
        if (Build.VERSION.SDK_INT >= 30) {
            setStateDescription(str);
        } else {
            setContentDescription(this.f24367i + ((Object) getText()));
        }
        this.f24368j = TextUtils.isEmpty(this.f24367i) ? 0 : (int) getPaint().measureText(this.f24367i);
        if (!TextUtils.isEmpty(this.f24367i)) {
            String str2 = this.f24367i;
            StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(str2, 0, str2.length(), getPaint(), this.f24368j);
            builderObtain.setLineSpacing(0.0f, 0.0f);
            this.f24371m = builderObtain.build();
        }
        invalidate();
    }

    public void setWidgetManager(a aVar) {
        a aVar2 = this.f24366h;
        if (aVar2 != null) {
            aVar2.onDetached();
            this.f24369k = null;
        }
        this.f24366h = aVar;
        if (aVar != null) {
            this.f24369k = aVar.getWidgetDrawables();
            this.f24366h.onAttached(this);
        }
    }
}
