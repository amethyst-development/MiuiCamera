package com.android.camera.fragment.clone;

import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f13925a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f13926c;
    public final int d;
    public final int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f13927f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f13928g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f13929h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f13930i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f13931j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f13932k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f13933l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f13934m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f13935n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f13936o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f13937p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f13938q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f13939r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f13940s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f13941t;

    /* JADX INFO: renamed from: com.android.camera.fragment.clone.a$a, reason: collision with other inner class name */
    public static class C0210a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f13942a;
        public int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f13943c;
        public int d;
        public int e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f13944f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f13945g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f13946h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f13947i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f13948j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public String f13949k;
    }

    public a(C0210a c0210a) {
        int i10 = c0210a.b;
        this.d = i10;
        this.e = i10 / 2;
        int i11 = c0210a.f13943c;
        this.f13927f = i11;
        int i12 = c0210a.d + c0210a.e;
        this.f13928g = i12;
        this.f13930i = i12 - i11;
        this.f13931j = c0210a.f13945g;
        this.f13929h = c0210a.f13944f;
        this.f13932k = c0210a.f13946h;
        this.f13926c = c0210a.f13942a;
        String str = c0210a.f13949k;
        this.b = str;
        Paint paint = new Paint(1);
        this.f13925a = paint;
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(-1);
        paint.setStrokeWidth(8.0f);
        paint.setTextSize(c0210a.f13947i);
        paint.setTextAlign(Paint.Align.CENTER);
        paint.setTypeface(Typeface.create("sans-serif-medium", 0));
        Rect rect = new Rect();
        paint.getTextBounds(str, 0, str.length(), rect);
        this.f13933l = rect.width() + c0210a.f13948j;
    }

    public final void a(int i10, int i11) {
        int i12 = this.e;
        this.f13939r = i10 - i12;
        this.f13940s = i12 + i11;
        int i13 = this.f13928g;
        int i14 = i10 - i13;
        this.f13937p = i14;
        if (i14 < 0) {
            this.f13937p = 0;
        }
        int i15 = i11 + i13;
        this.f13938q = i15;
        int i16 = this.f13934m;
        if (i15 > i16) {
            this.f13938q = i16;
        }
    }
}
