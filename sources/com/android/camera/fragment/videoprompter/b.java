package com.android.camera.fragment.videoprompter;

import V1.C1056g;
import android.app.Application;
import android.graphics.Rect;
import android.widget.FrameLayout;
import com.android.camera.R;
import com.android.camera.fragment.videoprompter.b;
import com.android.camera.log.LogC;
import com.xiaomi.camera.basic.Global;
import java.util.EnumMap;
import java.util.function.BiConsumer;
import r5.c;
import s0.C3290b;
import s0.C3294f;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public EnumMap f15063a;
    public Rect b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Rect f15064c;
    public int d;
    public int e;

    public class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Rect f15065a;
        public Rect b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f15066c;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: com.android.camera.fragment.videoprompter.b$b, reason: collision with other inner class name */
    public static final class EnumC0212b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final EnumC0212b f15067a;
        public static final EnumC0212b b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final EnumC0212b f15068c;
        public static final /* synthetic */ EnumC0212b[] d;

        static {
            EnumC0212b enumC0212b = new EnumC0212b("TOP_ALERT_TIP", 0);
            f15067a = enumC0212b;
            EnumC0212b enumC0212b2 = new EnumC0212b("BOTTOM_TIP", 1);
            b = enumC0212b2;
            EnumC0212b enumC0212b3 = new EnumC0212b("VIDEO_TAG", 2);
            f15068c = enumC0212b3;
            d = new EnumC0212b[]{enumC0212b, enumC0212b2, enumC0212b3};
        }

        public EnumC0212b() {
            throw null;
        }

        public static EnumC0212b valueOf(String str) {
            return (EnumC0212b) Enum.valueOf(EnumC0212b.class, str);
        }

        public static EnumC0212b[] values() {
            return (EnumC0212b[]) d.clone();
        }
    }

    public final Rect a(int i10) {
        this.e = i10;
        b();
        return this.f15064c;
    }

    public final void b() {
        c();
        final Rect rect = new Rect();
        this.f15063a.forEach(new BiConsumer() { // from class: E2.y
            /* JADX WARN: Removed duplicated region for block: B:15:0x0042  */
            @Override // java.util.function.BiConsumer
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void accept(Object obj, Object obj2) {
                b.EnumC0212b enumC0212b = (b.EnumC0212b) obj;
                b.a aVar = (b.a) obj2;
                b.EnumC0212b enumC0212b2 = b.EnumC0212b.f15068c;
                com.android.camera.fragment.videoprompter.b bVar = this.f2129a;
                if (enumC0212b == enumC0212b2) {
                    bVar.getClass();
                    if (!C3290b.P()) {
                        return;
                    }
                }
                int i10 = bVar.e;
                boolean z4 = aVar.f15066c;
                Rect rect2 = aVar.b;
                Rect rect3 = aVar.f15065a;
                if (z4) {
                    int i11 = (int) (rect3.bottom * 1.5f);
                    if (i10 == 90) {
                        rect2.set(i11, rect3.left, rect3.top, rect3.right);
                    } else if (i10 == 270) {
                        rect2.set(rect3.top, rect3.right, i11, rect3.left);
                    } else {
                        rect2.set(rect3);
                        if (C3290b.P()) {
                            rect2.bottom = 0;
                        }
                    }
                }
                Rect rect4 = rect;
                if (rect4.left < Math.abs(rect2.left)) {
                    rect4.left = rect2.left;
                }
                if (rect4.top < Math.abs(rect2.top)) {
                    if (C3290b.P() && Z.a.g().f20611n) {
                        rect4.top = rect2.top - bVar.d;
                    } else {
                        rect4.top = rect2.top;
                    }
                }
                if (rect4.right < Math.abs(rect2.right)) {
                    rect4.right = rect2.right;
                }
                if (rect4.bottom < Math.abs(rect2.bottom)) {
                    rect4.bottom = rect2.bottom;
                }
            }
        });
        Rect rect2 = this.f15064c;
        Rect rect3 = this.b;
        rect2.set(rect3.left + rect.left, rect3.top + rect.top, rect3.right - rect.right, rect3.bottom - rect.bottom);
        LogC.v("TipLocationManager", "updateCurrentLimitRect: mInitialLimitRect = " + this.b.toString() + ", mMaxHeightRect = " + rect.toString() + ", mCurrentLimitRect = " + this.f15064c.toString(), new Object[0]);
    }

    public final void c() {
        int i10;
        int dimensionPixelSize;
        int i11;
        int i12;
        Application application = Global.getApplication();
        this.d = application.getResources().getDimensionPixelSize(R.dimen.ds4);
        if (C3290b.V()) {
            this.b = new Rect(this.d, C3290b.G(), C3294f.f28101g - this.d, C3290b.s());
            this.f15064c = new Rect(this.b);
            return;
        }
        int dimensionPixelSize2 = application.getResources().getDimensionPixelSize(R.dimen.ds6);
        Rect rectP = C3290b.p(1);
        Rect rectG = C3290b.g(5);
        int iD = C3290b.D(application);
        if (C3290b.U() && C3294f.f28108n) {
            boolean z4 = C3593b.f29847h;
            C3593b c3593b = C3593b.C0436b.f29857a;
            c3593b.getClass();
            boolean z7 = C3594c.f29859c;
            if (z7) {
                i10 = c.i() + C3290b.p(1).left;
                dimensionPixelSize = application.getResources().getDimensionPixelSize(R.dimen.e16);
            } else {
                i10 = c.i() + C3290b.p(4).left;
                dimensionPixelSize = application.getResources().getDimensionPixelSize(R.dimen.e16);
            }
            int i13 = dimensionPixelSize + i10;
            c3593b.getClass();
            if (z7) {
                FrameLayout.LayoutParams layoutParamsA = C1056g.a(application, 2, true);
                i11 = layoutParamsA.rightMargin;
                i12 = layoutParamsA.width;
            } else {
                FrameLayout.LayoutParams layoutParamsA2 = C1056g.a(application, 4, true);
                i11 = layoutParamsA2.rightMargin;
                i12 = layoutParamsA2.width;
            }
            int iMax = Math.max(i13, i11 + i12);
            int i14 = this.d;
            int i15 = i14 + iMax;
            int iWidth = (rectP.width() - this.d) - iMax;
            int iHeight = rectP.height();
            int i16 = this.d;
            this.b = new Rect(i15, i14, iWidth, Math.min(iHeight - i16, i16 + dimensionPixelSize2));
        } else if (C3290b.M()) {
            int dimensionPixelSize3 = application.getResources().getDimensionPixelSize(R.dimen.e16);
            int i17 = this.d;
            int iWidth2 = rectP.width() - this.d;
            int iHeight2 = rectP.height();
            int i18 = this.d;
            this.b = new Rect(i17, i17, iWidth2, Math.min((iHeight2 - i18) - dimensionPixelSize3, (i18 + dimensionPixelSize2) - dimensionPixelSize3));
        } else if (C3290b.P() && Z.a.g().f20611n) {
            int i19 = this.d;
            int iWidth3 = rectP.width() - (this.d / 3);
            int iHeight3 = rectP.height();
            int i20 = this.d;
            this.b = new Rect(i19 / 3, i19 / 3, iWidth3, Math.min(iHeight3 - (i20 / 3), i20 + dimensionPixelSize2));
        } else {
            int i21 = this.d;
            this.b = new Rect(i21, i21, rectP.width() - this.d, Math.min(rectP.height() - this.d, dimensionPixelSize2 - application.getResources().getDimensionPixelSize(R.dimen.drw)));
        }
        this.b.offset(rectP.left - rectG.left, (iD <= rectP.top - rectG.top || C3290b.P()) ? rectP.top - rectG.top : iD - this.d);
        this.f15064c = new Rect(this.b);
    }
}
