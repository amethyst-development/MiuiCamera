package Ah;

import A.T1;
import Ih.k;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import miuix.animation.ViewHoverListener;
import oh.C3113a;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends LinearLayout implements ViewHoverListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f1002a;
    public T1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f1003c;

    public d(Context context, int i10) {
        super(context, null, i10);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, C3113a.m.OverflowMenuButton, i10, 0);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(C3113a.m.OverflowMenuButton_android_drawableTop);
        CharSequence text = typedArrayObtainStyledAttributes.getText(C3113a.m.OverflowMenuButton_android_text);
        String string = typedArrayObtainStyledAttributes.getString(C3113a.m.OverflowMenuButton_android_contentDescription);
        boolean z4 = typedArrayObtainStyledAttributes.getBoolean(C3113a.m.OverflowMenuButton_largeFontAdaptationEnabled, true) && k.e(context) == 2;
        typedArrayObtainStyledAttributes.recycle();
        b bVar = new b(this);
        this.f1002a = bVar;
        ImageView imageView = bVar.b;
        if (imageView.getDrawable() != drawable) {
            imageView.setImageDrawable(drawable);
        }
        bVar.f998c.setText(text);
        LinearLayout linearLayout = bVar.d;
        if (string == null || TextUtils.isEmpty(string)) {
            linearLayout.setContentDescription(bVar.f998c.getText());
        } else {
            linearLayout.setContentDescription(string);
        }
        bVar.b(z4);
        setClickable(true);
        setFocusable(true);
        setVisibility(0);
        setEnabled(true);
    }

    @Override // miuix.animation.ViewHoverListener
    public final boolean isHover() {
        return this.f1003c;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f1002a.a(configuration);
    }

    @Override // miuix.animation.ViewHoverListener
    public final void onEnterHover() {
        this.f1003c = true;
    }

    @Override // miuix.animation.ViewHoverListener
    public final void onExitHover() {
        this.f1003c = false;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(Button.class.getName());
    }

    @Override // miuix.animation.ViewHoverListener
    public final void onMoveHover() {
    }

    @Override // android.view.View
    public final boolean performClick() {
        if (super.performClick()) {
            return true;
        }
        ViewGroup viewGroup = this;
        while (viewGroup != null && viewGroup.getVisibility() == 0) {
            ViewParent parent = viewGroup.getParent();
            viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        }
        if (viewGroup == null) {
            playSoundEffect(0);
            T1 t1 = this.b;
            if (t1 != null) {
                miuix.appcompat.internal.view.menu.action.a aVar = (miuix.appcompat.internal.view.menu.action.a) t1.f154a;
                miuix.appcompat.internal.view.menu.d dVar = aVar.f25293c;
                if (dVar != null) {
                    dVar.f(dVar.l(), aVar.m());
                }
                if (aVar.f25368i.isSelected()) {
                    aVar.n(true);
                } else {
                    aVar.s();
                }
            }
        }
        return true;
    }

    @Override // android.view.View
    public final void setEnabled(boolean z4) {
        super.setEnabled(z4);
        b bVar = this.f1002a;
        bVar.b.setEnabled(z4);
        bVar.f998c.setEnabled(z4);
    }
}
