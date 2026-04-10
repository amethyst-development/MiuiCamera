package com.android.camera.features.mode.equipstreet;

import android.graphics.Rect;
import s0.C3290b;
import s0.C3294f;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements Q3.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f13153a;

    /* JADX WARN: Removed duplicated region for block: B:12:0x002b  */
    @Override // Q3.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Rect overlayRect(int i10, Rect rect) {
        int i11;
        int i12 = C3294f.f28101g;
        int i13 = this.f13153a;
        int i14 = (i12 - i13) / 4;
        int iRound = Math.round(C3294f.f28100f * 0.44f);
        if (!C3290b.S()) {
            i11 = 0;
        } else if (i10 == 0) {
            i11 = (i13 * 4) / 3;
        } else if (i10 == 2) {
            i11 = (i13 * 3) / 2;
        } else if (i10 == 4) {
            i11 = i13;
        }
        if (i13 == 0 || i11 == 0) {
            return rect;
        }
        int i15 = iRound - (i11 / 2);
        return new Rect(i14, i15, i13 + i14, i11 + i15);
    }
}
