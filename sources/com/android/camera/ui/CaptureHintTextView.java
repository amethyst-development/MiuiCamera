package com.android.camera.ui;

import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.android.camera.R;
import java.util.Locale;
import s0.C3294f;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class CaptureHintTextView extends AppCompatTextView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f16007a;
    public final int b;

    public CaptureHintTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f16007a = getResources().getDimensionPixelOffset(R.dimen.bpj);
        this.b = getResources().getDimensionPixelOffset(R.dimen.bpi);
        setSingleLine();
        setEllipsize(TextUtils.TruncateAt.MARQUEE);
        setFocusable(true);
        setMarqueeRepeatLimit(-1);
    }

    @Override // android.view.View
    public final boolean isFocused() {
        return !"cn".equalsIgnoreCase(Locale.getDefault().getCountry());
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0056  */
    @Override // android.widget.TextView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        int i10;
        int i11;
        super.setText(charSequence, bufferType);
        int i12 = 0;
        setPadding(44, 0, 44, 0);
        int iCeil = ((int) Math.ceil(getPaint().measureText(getText().toString()))) + 88;
        Rect rectF = com.android.camera.data.data.v.f();
        int iMin = Math.min(Math.max(iCeil, this.f16007a), this.b);
        int dimensionPixelOffset = getResources().getDimensionPixelOffset(R.dimen.bid);
        if (C3294f.f28108n) {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            if (C3593b.T()) {
                i11 = (C3294f.f28101g / 2) - (iMin / 2);
                i10 = i11;
            } else {
                int i13 = dimensionPixelOffset / 2;
                int i14 = iMin / 2;
                int i15 = (C3294f.f28101g - i13) - i14;
                i10 = -(i14 - i13);
                int iHeight = ((rectF.height() / 2) + rectF.top) - i13;
                i11 = i15;
                i12 = iHeight;
            }
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = iMin;
            layoutParams.height = dimensionPixelOffset;
            if (Xb.I.b(getContext())) {
                layoutParams.rightMargin = i10;
            } else {
                layoutParams.leftMargin = i11;
            }
            layoutParams.topMargin = i12;
            setLayoutParams(layoutParams);
        }
    }
}
