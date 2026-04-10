package miuix.androidbasewidget.widget;

import android.R;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.ViewUtils;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.customview.widget.ExploreByTouchHelper;
import java.lang.ref.WeakReference;
import java.util.List;
import jh.C2820a;
import jh.e;
import miuix.view.HapticCompat;
import miuix.view.g;

/* JADX INFO: loaded from: classes6.dex */
public class ClearableEditText extends EditText {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int[] f24292m = {R.attr.state_empty};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Drawable f24293h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f24294i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f24295j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final b f24296k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final a f24297l;

    public class a extends ExploreByTouchHelper {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Rect f24298a;
        public final ClearableEditText b;

        public a(ClearableEditText clearableEditText) {
            super(clearableEditText);
            this.f24298a = new Rect();
            this.b = clearableEditText;
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public final int getVirtualViewAt(float f10, float f11) {
            ClearableEditText clearableEditText = ClearableEditText.this;
            if (!clearableEditText.f24295j) {
                return Integer.MIN_VALUE;
            }
            Drawable drawable = clearableEditText.f24293h;
            int intrinsicWidth = drawable == null ? 0 : drawable.getIntrinsicWidth();
            if (ViewUtils.isLayoutRtl(clearableEditText)) {
                if (f10 >= (clearableEditText.getPaddingLeft() * 2) + intrinsicWidth) {
                    return Integer.MIN_VALUE;
                }
            } else if (f10 <= (clearableEditText.getWidth() - (clearableEditText.getPaddingRight() * 2)) - intrinsicWidth) {
                return Integer.MIN_VALUE;
            }
            return 0;
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public final void getVisibleVirtualViews(List list) {
            if (ClearableEditText.this.f24295j) {
                list.add(0);
            }
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public final boolean onPerformActionForVirtualView(int i10, int i11, Bundle bundle) {
            if (i10 == Integer.MIN_VALUE || i11 != 16) {
                return false;
            }
            int[] iArr = ClearableEditText.f24292m;
            ClearableEditText clearableEditText = ClearableEditText.this;
            clearableEditText.setText("");
            HapticCompat.d(g.f26597A, clearableEditText, g.f26606g);
            ClearableEditText clearableEditText2 = this.b;
            if (clearableEditText2 == null) {
                return true;
            }
            AccessibilityManager accessibilityManager = (AccessibilityManager) clearableEditText2.getContext().getSystemService("accessibility");
            if (!accessibilityManager.isEnabled() || !accessibilityManager.isTouchExplorationEnabled()) {
                return true;
            }
            clearableEditText2.sendAccessibilityEvent(32768);
            return true;
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public final void onPopulateEventForVirtualView(int i10, AccessibilityEvent accessibilityEvent) {
            accessibilityEvent.setContentDescription(ClearableEditText.this.getResources().getString(e.clearable_edittext_clear_description));
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public final void onPopulateNodeForHost(@NonNull AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            super.onPopulateNodeForHost(accessibilityNodeInfoCompat);
            if (ClearableEditText.this.f24295j) {
                accessibilityNodeInfoCompat.setClassName(ClearableEditText.class.getName());
            }
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public final void onPopulateNodeForVirtualView(int i10, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            accessibilityNodeInfoCompat.setVisibleToUser(true);
            ClearableEditText clearableEditText = ClearableEditText.this;
            accessibilityNodeInfoCompat.setContentDescription(clearableEditText.getResources().getString(e.clearable_edittext_clear_description));
            accessibilityNodeInfoCompat.addAction(16);
            accessibilityNodeInfoCompat.setClassName(Button.class.getName());
            ClearableEditText clearableEditText2 = this.b;
            Rect rect = this.f24298a;
            clearableEditText2.getLocalVisibleRect(rect);
            Drawable drawable = clearableEditText.f24293h;
            int intrinsicWidth = drawable == null ? 0 : drawable.getIntrinsicWidth();
            if (ViewUtils.isLayoutRtl(clearableEditText)) {
                rect.right -= (clearableEditText.getWidth() - intrinsicWidth) - (clearableEditText.getPaddingLeft() * 2);
            } else {
                rect.left = ((clearableEditText.getWidth() - (clearableEditText.getPaddingRight() * 2)) - intrinsicWidth) + rect.left;
            }
            accessibilityNodeInfoCompat.setBoundsInParent(rect);
            accessibilityNodeInfoCompat.setClickable(true);
        }
    }

    public static class b implements TextWatcher {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public WeakReference<ClearableEditText> f24300a;

        @Override // android.text.TextWatcher
        public final void afterTextChanged(Editable editable) {
            ClearableEditText clearableEditText = this.f24300a.get();
            if (clearableEditText == null) {
                return;
            }
            if (clearableEditText.f24295j != (editable.length() > 0)) {
                clearableEditText.f24295j = !clearableEditText.f24295j;
                clearableEditText.refreshDrawableState();
                a aVar = clearableEditText.f24297l;
                if (aVar != null) {
                    aVar.invalidateRoot();
                }
            }
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    public ClearableEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, C2820a.clearableEditTextStyle);
        b bVar = new b();
        bVar.f24300a = new WeakReference<>(this);
        this.f24296k = bVar;
        this.f24293h = getCompoundDrawablesRelative()[2];
        a aVar = new a(this);
        this.f24297l = aVar;
        ViewCompat.setAccessibilityDelegate(this, aVar);
        setForceDarkAllowed(false);
        Editable text = getText();
        if (text != null) {
            if (this.f24295j != (text.length() > 0)) {
                this.f24295j = !this.f24295j;
                refreshDrawableState();
            }
        }
        addTextChangedListener(bVar);
    }

    public final boolean b(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 3 && this.f24294i) {
                    this.f24294i = false;
                }
            } else if (isEnabled() && this.f24294i) {
                setText("");
                HapticCompat.d(g.f26597A, this, g.f26606g);
                AccessibilityManager accessibilityManager = (AccessibilityManager) getContext().getSystemService("accessibility");
                if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
                    sendAccessibilityEvent(32768);
                }
                this.f24294i = false;
                return true;
            }
        } else if (isEnabled() && this.f24295j) {
            this.f24294i = true;
        }
        return this.f24294i;
    }

    @Override // android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        a aVar = this.f24297l;
        if (aVar != null && this.f24295j && aVar.dispatchHoverEvent(motionEvent)) {
            return true;
        }
        return super.dispatchHoverEvent(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0040  */
    @Override // miuix.androidbasewidget.widget.EditText, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean zB;
        if (this.f24295j) {
            Drawable drawable = this.f24293h;
            int intrinsicWidth = drawable == null ? 0 : drawable.getIntrinsicWidth();
            if (ViewUtils.isLayoutRtl(this)) {
                if (motionEvent.getX() < getPaddingLeft() + intrinsicWidth) {
                    zB = b(motionEvent);
                }
            } else if (motionEvent.getX() > (getWidth() - getPaddingRight()) - intrinsicWidth) {
                zB = b(motionEvent);
            }
        } else {
            this.f24294i = false;
            zB = false;
        }
        return zB || super.dispatchTouchEvent(motionEvent);
    }

    @Override // androidx.appcompat.widget.AppCompatEditText, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        if (this.f24293h != null) {
            int[] drawableState = getDrawableState();
            Drawable drawable = this.f24293h;
            if (drawable != null && drawable.isStateful() && this.f24293h.setState(drawableState)) {
                invalidateDrawable(this.f24293h);
            }
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f24293h;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        b bVar = this.f24296k;
        removeTextChangedListener(bVar);
        addTextChangedListener(bVar);
    }

    @Override // android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i10) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i10 + 1);
        if (!this.f24295j) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f24292m);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // androidx.appcompat.widget.AppCompatEditText, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeTextChangedListener(this.f24296k);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(android.widget.EditText.class.getName());
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        super.onRestoreInstanceState(parcelable);
        Editable text = getText();
        if (text != null) {
            if (this.f24295j != (text.length() > 0)) {
                this.f24295j = !this.f24295j;
                refreshDrawableState();
            }
        }
    }

    @Override // androidx.appcompat.widget.AppCompatEditText, android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null || drawable2 != null || drawable3 != null || drawable4 != null) {
            throw new IllegalStateException("ClearableEditText can only set drawables by setCompoundDrawablesRelative()");
        }
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
    }

    @Override // androidx.appcompat.widget.AppCompatEditText, android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        this.f24293h = drawable3;
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f24293h;
    }
}
