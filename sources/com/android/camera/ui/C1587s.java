package com.android.camera.ui;

import android.graphics.Paint;
import android.text.style.LineHeightSpan;

/* JADX INFO: renamed from: com.android.camera.ui.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1587s implements LineHeightSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f16986a;

    public C1587s(int i10) {
        this.f16986a = i10;
    }

    @Override // android.text.style.LineHeightSpan
    public final void chooseHeight(CharSequence charSequence, int i10, int i11, int i12, int i13, Paint.FontMetricsInt fontMetricsInt) {
        int i14 = fontMetricsInt.descent;
        int i15 = i14 - fontMetricsInt.ascent;
        if (i15 <= 0) {
            return;
        }
        int i16 = this.f16986a;
        int iRound = Math.round(i14 * ((i16 * 1.0f) / i15));
        fontMetricsInt.descent = iRound;
        fontMetricsInt.ascent = iRound - i16;
    }
}
