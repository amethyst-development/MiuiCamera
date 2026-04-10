package com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.dialog;

import A.E3;
import We.s;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Outline;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.appcompat.widget.AppCompatEditText;
import com.android.camera.R;
import com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.dialog.StatefulEditText;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u0018\u001a\u00020\u0013H\u0002J\b\u0010\u0019\u001a\u00020\u0013H\u0002J\b\u0010\u001a\u001a\u00020\u0013H\u0002J\u0010\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u000fH\u0002J\u0010\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0017J\b\u0010!\u001a\u00020\u0013H\u0002J\u0014\u0010\"\u001a\u00020\u00132\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\u00020\u00158BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006$"}, d2 = {"Lcom/android/camera/fragment/watermark/wmSettingV2/signature/keyboard/dialog/StatefulEditText;", "Landroidx/appcompat/widget/AppCompatEditText;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "iconDrawable", "Landroid/graphics/drawable/Drawable;", "iconActiveColor", "iconInactiveColor", "radius", "", "setIconPadding", "iconClickCallback", "Lkotlin/Function0;", "", "iconBounds", "Landroid/graphics/Rect;", "getIconBounds", "()Landroid/graphics/Rect;", "initIcon", "setupFocusListener", "updateIconColor", "setCornerRadius", "cornerRadius", "onTouchEvent", "", "event", "Landroid/view/MotionEvent;", "updateClickState", "setOnIconClickListener", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "app_globalRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class StatefulEditText extends AppCompatEditText {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f15289g = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Drawable f15290a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f15291c;
    public final float d;
    public final int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public InterfaceC2906a<s> f15292f;

    public final class a implements TextWatcher {
        public a() {
        }

        @Override // android.text.TextWatcher
        public final void afterTextChanged(Editable editable) {
            Editable text;
            int i10 = StatefulEditText.f15289g;
            StatefulEditText statefulEditText = StatefulEditText.this;
            statefulEditText.a();
            statefulEditText.setClickable(statefulEditText.hasFocus() || !((text = statefulEditText.getText()) == null || text.length() == 0));
            statefulEditText.setFocusable(true);
            statefulEditText.setFocusableInTouchMode(true);
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    public static final class b extends ViewOutlineProvider {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ float f15294a;

        public b(float f10) {
            this.f15294a = f10;
        }

        @Override // android.view.ViewOutlineProvider
        public final void getOutline(View view, Outline outline) {
            l.f(view, "view");
            l.f(outline, "outline");
            outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), this.f15294a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StatefulEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        l.f(context, "context");
        l.f(context, "context");
        int color = getResources().getColor(R.color.on_surface);
        this.b = color;
        int color2 = getResources().getColor(R.color.on_surface_disabled);
        this.f15291c = color2;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, E3.StatefulEditText);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(3);
        this.f15290a = drawable;
        this.b = typedArrayObtainStyledAttributes.getColor(0, color);
        int color3 = typedArrayObtainStyledAttributes.getColor(1, color2);
        this.f15291c = color3;
        float dimension = typedArrayObtainStyledAttributes.getDimension(4, this.d);
        this.d = dimension;
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, this.e);
        this.e = dimensionPixelSize;
        typedArrayObtainStyledAttributes.recycle();
        setHintTextColor(color3);
        if (drawable != null) {
            drawable.setTint(color3);
            drawable.setBounds(dimensionPixelSize, dimensionPixelSize, drawable.getIntrinsicWidth() + dimensionPixelSize, drawable.getIntrinsicHeight() + dimensionPixelSize);
            setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, drawable, (Drawable) null);
        }
        setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: Q2.b
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z4) {
                int i10 = StatefulEditText.f15289g;
                this.f7986a.a();
            }
        });
        setCornerRadius(dimension);
        addTextChangedListener(new a());
    }

    private final Rect getIconBounds() {
        int width = getWidth() - getPaddingEnd();
        Drawable drawable = this.f15290a;
        Integer numValueOf = drawable != null ? Integer.valueOf(drawable.getIntrinsicWidth()) : null;
        l.c(numValueOf);
        return new Rect(width - numValueOf.intValue(), getPaddingTop(), width, getHeight() - getPaddingBottom());
    }

    private final void setCornerRadius(float cornerRadius) {
        setOutlineProvider(new b(cornerRadius));
        setClipToOutline(true);
    }

    public final void a() {
        Editable text;
        boolean z4 = hasFocus() || !((text = getText()) == null || text.length() == 0);
        Drawable drawable = this.f15290a;
        if (drawable != null) {
            drawable.setTint(z4 ? this.b : this.f15291c);
        }
        setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, drawable, (Drawable) null);
    }

    @Override // android.widget.TextView, android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public final boolean onTouchEvent(MotionEvent event) {
        Editable text;
        l.f(event, "event");
        if (event.getAction() == 1) {
            boolean z4 = hasFocus() || !((text = getText()) == null || text.length() == 0);
            if (this.f15290a != null && z4 && getIconBounds().contains((int) event.getX(), (int) event.getY())) {
                return true;
            }
        }
        return super.onTouchEvent(event);
    }

    public final void setOnIconClickListener(InterfaceC2906a<s> listener) {
        l.f(listener, "listener");
        this.f15292f = listener;
    }
}
