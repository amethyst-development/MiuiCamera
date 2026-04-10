package com.android.camera.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import cc.C1439d;
import com.android.camera.Camera;
import com.android.camera.R;
import com.android.camera.effect.EffectController;
import com.android.camera.fragment.FragmentReferenceLine;

/* JADX INFO: loaded from: classes2.dex */
public class GradienterDrawer extends RelativeLayout {

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public static float f16328W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static float f16329a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static float f16330b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static float f16331c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static float f16332d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static float f16333e0;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public FragmentReferenceLine.b f16334V;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f16335a;
    public final LinearLayout b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final View f16336c;
    public final View d;
    public final View e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f16337f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f16338g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f16339h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f16340i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f16341j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f16342k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Paint f16343l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Paint f16344m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Paint f16345n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f16346o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f16347p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f16348q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f16349r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f16350s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f16351t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f16352u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f16353w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public a f16354x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f16355y;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f16356a;
        public static final a b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f16357c;
        public static final a d;
        public static final a e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final /* synthetic */ a[] f16358f;

        static {
            a aVar = new a("NONE", 0);
            f16356a = aVar;
            a aVar2 = new a("TOP", 1);
            b = aVar2;
            a aVar3 = new a("BOTTOM", 2);
            f16357c = aVar3;
            a aVar4 = new a("LEFT", 3);
            d = aVar4;
            a aVar5 = new a("RIGHT", 4);
            e = aVar5;
            f16358f = new a[]{aVar, aVar2, aVar3, aVar4, aVar5};
        }

        public a() {
            throw null;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) f16358f.clone();
        }
    }

    public GradienterDrawer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f16335a = -12778;
        this.f16337f = (int) ReferenceLineDrawer.f16493t;
        this.f16338g = 6;
        this.f16339h = 0;
        this.f16340i = 0;
        this.f16346o = false;
        this.f16347p = false;
        this.f16348q = getWidth() / 2;
        this.f16349r = getHeight() / 2;
        this.f16351t = true;
        this.f16354x = a.f16356a;
        f16328W = context.getResources().getDimensionPixelSize(R.dimen.bfs);
        f16329a0 = context.getResources().getDimensionPixelSize(R.dimen.byu);
        f16330b0 = context.getResources().getDimensionPixelSize(R.dimen.bfr);
        f16331c0 = context.getResources().getDimensionPixelSize(R.dimen.byt);
        if (getChildCount() > 0) {
            removeAllViews();
        }
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(context).inflate(R.layout.enf, (ViewGroup) this, false);
        this.b = linearLayout;
        addView(linearLayout, new RelativeLayout.LayoutParams(-1, -1));
        this.f16336c = this.b.findViewById(R.id.view_line_short);
        this.d = this.b.findViewById(R.id.view_line_left);
        this.e = this.b.findViewById(R.id.view_line_right);
        Paint paint = new Paint();
        this.f16343l = paint;
        paint.setStrokeWidth(1.0f);
        Paint paint2 = this.f16343l;
        Paint.Style style = Paint.Style.FILL;
        paint2.setStyle(style);
        this.f16343l.setColor(1895825407);
        Paint paint3 = new Paint();
        this.f16344m = paint3;
        paint3.setStrokeWidth(1.0f);
        this.f16344m.setStyle(style);
        this.f16344m.setColor(com.android.camera.data.data.o.x());
        Paint paint4 = new Paint();
        this.f16345n = paint4;
        paint4.setStrokeWidth(1.0f);
        this.f16345n.setStyle(Paint.Style.STROKE);
        this.f16345n.setColor(637534208);
    }

    public static void a(int i10, View view) {
        if (view.getVisibility() == i10) {
            return;
        }
        view.setVisibility(i10);
    }

    private int getUiStyle() {
        return this.f16355y;
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0072  */
    /*  JADX ERROR: NullPointerException in pass: LoopRegionVisitor
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.use(jadx.core.dex.instructions.args.RegisterArg)" because "ssaVar" is null
        	at jadx.core.dex.nodes.InsnNode.rebindArgs(InsnNode.java:506)
        	at jadx.core.dex.nodes.InsnNode.rebindArgs(InsnNode.java:509)
        */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b() {
        /*
            r17 = this;
            r0 = r17
            com.android.camera.effect.EffectController r1 = com.android.camera.effect.EffectController.q()
            float r1 = r1.b
            r2 = 1110704128(0x42340000, float:45.0)
            int r2 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            r3 = 1124532224(0x43070000, float:135.0)
            if (r2 <= 0) goto L1a
            int r2 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r2 >= 0) goto L1a
            com.android.camera.ui.GradienterDrawer$a r2 = com.android.camera.ui.GradienterDrawer.a.e
            r3 = 1119092736(0x42b40000, float:90.0)
        L18:
            float r1 = r1 - r3
            goto L4c
        L1a:
            int r2 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            r3 = 1130430464(0x43610000, float:225.0)
            if (r2 < 0) goto L29
            int r2 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r2 >= 0) goto L29
            com.android.camera.ui.GradienterDrawer$a r2 = com.android.camera.ui.GradienterDrawer.a.b
            r3 = 1127481344(0x43340000, float:180.0)
            goto L18
        L29:
            int r2 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r2 <= 0) goto L39
            r2 = 1134395392(0x439d8000, float:315.0)
            int r2 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r2 >= 0) goto L39
            com.android.camera.ui.GradienterDrawer$a r2 = com.android.camera.ui.GradienterDrawer.a.d
            r3 = 1132920832(0x43870000, float:270.0)
            goto L18
        L39:
            com.android.camera.ui.GradienterDrawer$a r2 = com.android.camera.ui.GradienterDrawer.a.f16357c
            r3 = -1082130432(0xffffffffbf800000, float:-1.0)
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r3 != 0) goto L43
            r1 = -1063256064(0xffffffffc0a00000, float:-5.0)
        L43:
            r3 = 1133903872(0x43960000, float:300.0)
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r3 <= 0) goto L4c
            r3 = 1135869952(0x43b40000, float:360.0)
            goto L18
        L4c:
            float r3 = java.lang.Math.abs(r1)
            r4 = 1065353216(0x3f800000, float:1.0)
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            r5 = 0
            if (r3 > 0) goto L58
            r1 = r5
        L58:
            int r3 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            r6 = -1
            if (r3 != 0) goto L65
            int r3 = com.android.camera.data.data.o.x()
            r0.setLineShortColor(r3)
            goto L68
        L65:
            r0.setLineShortColor(r6)
        L68:
            android.view.View r3 = r0.f16336c
            r7 = 0
            a(r7, r3)
            com.android.camera.ui.GradienterDrawer$a r3 = r0.f16354x
            if (r2 == r3) goto L2f6
            r0.f16354x = r2
            android.view.View r1 = r0.f16336c
            android.view.ViewGroup$LayoutParams r1 = r1.getLayoutParams()
            android.widget.LinearLayout$LayoutParams r1 = (android.widget.LinearLayout.LayoutParams) r1
            int r2 = r17.getUiStyle()
            boolean r3 = r0.f16341j
            int r8 = r0.f16338g
            java.lang.String r9 = "frame_line"
            r10 = 1
            r11 = 3
            r12 = 2
            r13 = 48
            r14 = 5
            r15 = 4
            if (r3 == 0) goto L241
            java.lang.String r3 = com.android.camera.data.data.o.n()
            boolean r3 = r3.equals(r9)
            if (r3 != 0) goto L241
            android.widget.LinearLayout$LayoutParams[] r3 = new android.widget.LinearLayout.LayoutParams[]{r1}
            r3 = r3[r7]
            r3.rightMargin = r7
            r3.leftMargin = r7
            r3.topMargin = r7
            r3.bottomMargin = r7
            android.view.View r3 = r0.e
            r9 = 8
            a(r9, r3)
            android.view.View r3 = r0.d
            a(r9, r3)
            com.android.camera.ui.GradienterDrawer$a r3 = r0.f16354x
            int r3 = r3.ordinal()
            java.lang.String r9 = "golden_section"
            r16 = 1053005185(0x3ec39581, float:0.382)
            if (r3 == r10) goto L1da
            if (r3 == r12) goto L179
            if (r3 == r11) goto L121
            if (r3 == r15) goto Lc8
            goto L23a
        Lc8:
            java.lang.String r3 = com.android.camera.data.data.o.n()
            boolean r3 = r3.equals(r9)
            if (r3 == 0) goto Lea
            int r3 = r0.f16339h
            float r7 = (float) r3
            float r7 = r7 * r16
            boolean r9 = r0.f16342k
            if (r9 != 0) goto Le3
            if (r2 == r15) goto Le3
            int r2 = r0.f16340i
            float r2 = (float) r2
            float r2 = r2 * r16
            goto L102
        Le3:
            int r2 = r0.f16340i
            int r2 = r2 - r3
            int r2 = r2 / r12
            float r2 = (float) r2
            float r2 = r2 + r7
            goto L102
        Lea:
            int r3 = r0.f16339h
            int r7 = r3 / 3
            float r9 = (float) r7
            boolean r13 = r0.f16342k
            if (r13 != 0) goto Lfb
            if (r2 == r15) goto Lfb
            int r2 = r0.f16340i
            int r2 = r2 / r11
        Lf8:
            float r2 = (float) r2
            r7 = r9
            goto L102
        Lfb:
            int r2 = r0.f16340i
            int r2 = androidx.appcompat.widget.a.b(r2, r3, r12, r7)
            goto Lf8
        L102:
            android.widget.LinearLayout r3 = r0.b
            r3.setOrientation(r10)
            android.widget.LinearLayout r3 = r0.b
            r3.setGravity(r11)
            r1.width = r8
            r1.height = r6
            int r8 = r8 / r12
            float r3 = (float) r8
            float r3 = r7 - r3
            float r5 = r5 * r7
            float r5 = r5 + r3
            float r5 = r5 + r4
            int r3 = (int) r5
            r1.leftMargin = r3
            int r2 = (int) r2
            r1.topMargin = r2
            r1.bottomMargin = r2
            goto L23a
        L121:
            java.lang.String r3 = com.android.camera.data.data.o.n()
            boolean r3 = r3.equals(r9)
            if (r3 == 0) goto L143
            int r3 = r0.f16339h
            float r4 = (float) r3
            float r4 = r4 * r16
            boolean r7 = r0.f16342k
            if (r7 != 0) goto L13c
            if (r2 == r15) goto L13c
            int r2 = r0.f16340i
            float r2 = (float) r2
            float r2 = r2 * r16
            goto L15b
        L13c:
            int r2 = r0.f16340i
            int r2 = r2 - r3
            int r2 = r2 / r12
            float r2 = (float) r2
            float r2 = r2 + r4
            goto L15b
        L143:
            int r3 = r0.f16339h
            int r4 = r3 / 3
            float r7 = (float) r4
            boolean r9 = r0.f16342k
            if (r9 != 0) goto L154
            if (r2 == r15) goto L154
            int r2 = r0.f16340i
            int r2 = r2 / r11
        L151:
            float r2 = (float) r2
            r4 = r7
            goto L15b
        L154:
            int r2 = r0.f16340i
            int r2 = androidx.appcompat.widget.a.b(r2, r3, r12, r4)
            goto L151
        L15b:
            android.widget.LinearLayout r3 = r0.b
            r3.setOrientation(r10)
            android.widget.LinearLayout r3 = r0.b
            r3.setGravity(r14)
            r1.width = r8
            r1.height = r6
            int r8 = r8 / r12
            float r3 = (float) r8
            float r3 = r4 - r3
            float r5 = r5 * r4
            float r5 = r5 + r3
            int r3 = (int) r5
            r1.rightMargin = r3
            int r2 = (int) r2
            r1.topMargin = r2
            r1.bottomMargin = r2
            goto L23a
        L179:
            java.lang.String r3 = com.android.camera.data.data.o.n()
            boolean r3 = r3.equals(r9)
            if (r3 == 0) goto L1a0
            boolean r3 = r0.f16342k
            if (r3 != 0) goto L18f
            if (r2 == r15) goto L18f
            int r2 = r0.f16340i
            float r2 = (float) r2
            float r2 = r2 * r16
            goto L19a
        L18f:
            int r2 = r0.f16339h
            float r3 = (float) r2
            float r3 = r3 * r16
            int r4 = r0.f16340i
            int r4 = r4 - r2
            int r4 = r4 / r12
            float r2 = (float) r4
            float r2 = r2 + r3
        L19a:
            int r3 = r0.f16339h
            float r3 = (float) r3
            float r3 = r3 * r16
            goto L1ba
        L1a0:
            boolean r3 = r0.f16342k
            if (r3 != 0) goto L1ab
            if (r2 == r15) goto L1ab
            int r2 = r0.f16340i
            int r2 = r2 / r11
        L1a9:
            float r2 = (float) r2
            goto L1b6
        L1ab:
            int r2 = r0.f16339h
            int r3 = r2 / 3
            int r4 = r0.f16340i
            int r2 = androidx.appcompat.widget.a.b(r4, r2, r12, r3)
            goto L1a9
        L1b6:
            int r3 = r0.f16339h
            int r3 = r3 / r11
            float r3 = (float) r3
        L1ba:
            android.widget.LinearLayout r4 = r0.b
            r4.setOrientation(r7)
            android.widget.LinearLayout r4 = r0.b
            r4.setGravity(r13)
            r1.height = r8
            r1.width = r6
            int r2 = (int) r2
            int r8 = r8 / r12
            int r2 = r2 - r8
            int r2 = r2 + r10
            r1.topMargin = r2
            float r5 = r5 * r3
            float r5 = r5 + r3
            int r2 = (int) r5
            r1.leftMargin = r2
            r2 = 1073741824(0x40000000, float:2.0)
            float r5 = r5 - r2
            int r2 = (int) r5
            r1.rightMargin = r2
            goto L23a
        L1da:
            java.lang.String r3 = com.android.camera.data.data.o.n()
            boolean r3 = r3.equals(r9)
            if (r3 == 0) goto L201
            boolean r3 = r0.f16342k
            if (r3 != 0) goto L1f0
            if (r2 == r15) goto L1f0
            int r2 = r0.f16340i
            float r2 = (float) r2
            float r2 = r2 * r16
            goto L1fb
        L1f0:
            int r2 = r0.f16339h
            float r3 = (float) r2
            float r3 = r3 * r16
            int r9 = r0.f16340i
            int r9 = r9 - r2
            int r9 = r9 / r12
            float r2 = (float) r9
            float r2 = r2 + r3
        L1fb:
            int r3 = r0.f16339h
            float r3 = (float) r3
            float r3 = r3 * r16
            goto L21b
        L201:
            boolean r3 = r0.f16342k
            if (r3 != 0) goto L20c
            if (r2 == r15) goto L20c
            int r2 = r0.f16340i
            int r2 = r2 / r11
        L20a:
            float r2 = (float) r2
            goto L217
        L20c:
            int r2 = r0.f16339h
            int r3 = r2 / 3
            int r9 = r0.f16340i
            int r2 = androidx.appcompat.widget.a.b(r9, r2, r12, r3)
            goto L20a
        L217:
            int r3 = r0.f16339h
            int r3 = r3 / r11
            float r3 = (float) r3
        L21b:
            android.widget.LinearLayout r9 = r0.b
            r9.setOrientation(r7)
            android.widget.LinearLayout r7 = r0.b
            r9 = 80
            r7.setGravity(r9)
            r1.height = r8
            r1.width = r6
            int r8 = r8 / r12
            float r6 = (float) r8
            float r2 = r2 - r6
            int r2 = (int) r2
            r1.bottomMargin = r2
            float r5 = r5 * r3
            float r5 = r5 + r3
            int r2 = (int) r5
            r1.leftMargin = r2
            float r5 = r5 - r4
            int r2 = (int) r5
            r1.rightMargin = r2
        L23a:
            android.view.View r0 = r0.f16336c
            r0.setLayoutParams(r1)
            goto L2fc
        L241:
            boolean r2 = r0.f16341j
            if (r2 == 0) goto L24f
            java.lang.String r2 = com.android.camera.data.data.o.n()
            boolean r2 = r2.equals(r9)
            if (r2 != 0) goto L253
        L24f:
            boolean r2 = r0.f16341j
            if (r2 != 0) goto L2fc
        L253:
            android.view.View r2 = r0.d
            android.view.ViewGroup$LayoutParams r2 = r2.getLayoutParams()
            android.widget.LinearLayout$LayoutParams r2 = (android.widget.LinearLayout.LayoutParams) r2
            android.view.View r3 = r0.e
            android.view.ViewGroup$LayoutParams r3 = r3.getLayoutParams()
            android.widget.LinearLayout$LayoutParams r3 = (android.widget.LinearLayout.LayoutParams) r3
            android.widget.LinearLayout$LayoutParams[] r4 = new android.widget.LinearLayout.LayoutParams[]{r1, r2, r3}
            r5 = r7
        L268:
            if (r5 >= r11) goto L277
            r9 = r4[r5]
            r9.rightMargin = r7
            r9.leftMargin = r7
            r9.topMargin = r7
            r9.bottomMargin = r7
            int r5 = r5 + 1
            goto L268
        L277:
            android.view.View r4 = r0.e
            a(r15, r4)
            android.view.View r4 = r0.d
            a(r15, r4)
            com.android.camera.ui.GradienterDrawer$a r4 = r0.f16354x
            int r4 = r4.ordinal()
            int r5 = r0.f16337f
            if (r4 == r10) goto L2c0
            if (r4 == r12) goto L2c0
            if (r4 == r11) goto L292
            if (r4 == r15) goto L292
            goto L2e6
        L292:
            int r4 = r0.f16339h
            int r4 = r4 / r12
            float r4 = (float) r4
            android.widget.LinearLayout r6 = r0.b
            r6.setOrientation(r10)
            android.widget.LinearLayout r6 = r0.b
            r6.setGravity(r14)
            r1.width = r8
            r2.width = r5
            r3.width = r5
            int r6 = r0.f16339h
            int r6 = r6 / r11
            r1.height = r6
            int r7 = r0.f16340i
            int r7 = r7 - r6
            int r7 = r7 / r12
            r2.height = r7
            r3.height = r7
            int r4 = (int) r4
            int r8 = r8 / r12
            int r6 = r4 - r8
            r1.rightMargin = r6
            int r5 = r5 / r12
            int r4 = r4 - r5
            r2.rightMargin = r4
            r3.rightMargin = r4
            goto L2e6
        L2c0:
            int r4 = r0.f16340i
            int r4 = r4 / r12
            float r4 = (float) r4
            android.widget.LinearLayout r9 = r0.b
            r9.setOrientation(r7)
            android.widget.LinearLayout r7 = r0.b
            r7.setGravity(r13)
            r1.height = r8
            r2.height = r5
            r3.height = r5
            r1.width = r6
            r2.width = r6
            r3.width = r6
            int r4 = (int) r4
            int r8 = r8 / r12
            int r6 = r4 - r8
            r1.topMargin = r6
            int r5 = r5 / r12
            int r4 = r4 - r5
            r2.topMargin = r4
            r3.topMargin = r4
        L2e6:
            android.view.View r4 = r0.f16336c
            r4.setLayoutParams(r1)
            android.view.View r1 = r0.d
            r1.setLayoutParams(r2)
            android.view.View r0 = r0.e
            r0.setLayoutParams(r3)
            goto L2fc
        L2f6:
            android.view.View r0 = r0.f16336c
            float r1 = -r1
            r0.setRotation(r1)
        L2fc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.camera.ui.GradienterDrawer.b():void");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f10;
        float f11;
        com.android.camera.module.J j10;
        int i10;
        int i11;
        super.dispatchDraw(canvas);
        this.f16348q = getWidth() / 2;
        this.f16349r = getHeight() / 2;
        f16333e0 = 0.0f;
        f16332d0 = 0.0f;
        float[] fArr = EffectController.q().f12935a;
        float f12 = f16329a0 / 25.0f;
        boolean zIsRecording = false;
        if (Math.abs(fArr[0] - f16332d0) >= 0.01d) {
            float f13 = fArr[0];
            f10 = f13 - f16332d0;
            f16332d0 = f13;
            this.f16346o = true;
        } else {
            f10 = 0.0f;
        }
        if (Math.abs(fArr[1] - f16333e0) >= 0.01d) {
            float f14 = fArr[1];
            f11 = f14 - f16333e0;
            f16333e0 = f14;
            this.f16347p = true;
        } else {
            f11 = 0.0f;
        }
        if (this.f16347p) {
            this.f16348q += (int) (f11 * f12);
            this.f16347p = false;
        }
        if (this.f16346o) {
            this.f16349r += (int) (f12 * f10);
            this.f16346o = false;
        }
        if (Math.abs(f16332d0) <= 3.0f && Math.abs(f16333e0) <= 3.0f) {
            this.f16348q = getWidth() / 2;
            this.f16349r = getHeight() / 2;
        }
        int i12 = this.f16348q;
        int width = (int) ((getWidth() / 2) - ((f16329a0 / 25.0f) * 30.0f));
        int width2 = (int) (((f16329a0 / 25.0f) * 30.0f) + (getWidth() / 2));
        if (i12 > width2) {
            i12 = width2;
        }
        if (i12 >= width) {
            width = i12;
        }
        this.f16348q = width;
        int i13 = this.f16349r;
        int height = (int) ((getHeight() / 2) - ((f16329a0 / 25.0f) * 30.0f));
        int height2 = (int) (((f16329a0 / 25.0f) * 30.0f) + (getHeight() / 2));
        if (i13 > height2) {
            i13 = height2;
        }
        if (i13 >= height) {
            height = i13;
        }
        this.f16349r = height;
        if (f16332d0 != 0.0f) {
            float f15 = f16333e0;
            if (f15 != 0.0f) {
                if (Math.abs(f15) > 30.0f || Math.abs(f16332d0) > 30.0f) {
                    if (!this.f16351t) {
                        this.f16351t = true;
                    }
                    b();
                } else {
                    a(4, this.f16336c);
                    float f16 = f16332d0;
                    float f17 = f16333e0;
                    int iAbs = (int) Math.abs(f16);
                    int iAbs2 = (int) Math.abs(f17);
                    if (iAbs >= 25 || iAbs2 >= 25) {
                        int i14 = iAbs >= iAbs2 ? 30 - iAbs : 30 - iAbs2;
                        i10 = i14 * 51;
                        i11 = i14 * 22;
                    } else {
                        i11 = 112;
                        i10 = 255;
                    }
                    this.f16343l.setAlpha(i11);
                    this.f16344m.setAlpha(i10);
                    int i15 = this.f16348q;
                    int i16 = this.f16349r;
                    if (i15 == getWidth() / 2 && i16 == getHeight() / 2 && this.f16350s) {
                        if (!this.f16353w) {
                            C1439d.f().l();
                        }
                        this.f16350s = false;
                    } else if (i15 != getWidth() / 2 || i16 != getHeight() / 2) {
                        this.f16350s = true;
                    }
                    int width3 = getWidth();
                    int height3 = getHeight();
                    if (!this.f16352u) {
                        float f18 = width3 * 0.5f;
                        float f19 = f16328W / 2.0f;
                        float f20 = height3 * 0.5f;
                        canvas.drawRect(f18 - f19, f20, f19 + f18, f20 + f16330b0, this.f16343l);
                        float f21 = f16328W / 2.0f;
                        canvas.drawRect(f18, f20 - f21, f18 + f16330b0, f21 + f20, this.f16343l);
                        float f22 = f16328W / 2.0f;
                        float f23 = f16330b0;
                        canvas.drawRect(f18 - f22, f20 - (f23 / 2.0f), f22 + f18, (f23 * 1.5f) + f20, this.f16345n);
                        float f24 = f16330b0;
                        float f25 = f16328W / 2.0f;
                        canvas.drawRect(f18 - (f24 / 2.0f), f20 - f25, (f24 * 1.5f) + f18, f25 + f20, this.f16345n);
                    }
                    float f26 = i15;
                    float f27 = f16328W / 2.0f;
                    float f28 = i16;
                    canvas.drawRect(f26 - f27, f28, f27 + f26, f28 + f16331c0, this.f16344m);
                    float f29 = f16328W / 2.0f;
                    canvas.drawRect(f26, f28 - f29, f26 + f16331c0, f29 + f28, this.f16344m);
                    if (this.f16351t) {
                        this.f16351t = false;
                    }
                }
                FragmentReferenceLine.b bVar = this.f16334V;
                if (bVar != null) {
                    FragmentReferenceLine.this.b.setGradienterState(this.f16351t);
                    FragmentReferenceLine fragmentReferenceLine = FragmentReferenceLine.this;
                    this.f16352u = fragmentReferenceLine.d.e;
                    Camera camera = (Camera) fragmentReferenceLine.getContext();
                    if (camera != null && (j10 = camera.Si().f18266i) != null) {
                        zIsRecording = j10.isRecording();
                    }
                    this.f16353w = zIsRecording;
                }
                if (Looper.getMainLooper() == Looper.myLooper()) {
                    invalidate();
                    return;
                } else {
                    postInvalidate();
                    return;
                }
            }
        }
        if (Looper.getMainLooper() == Looper.myLooper()) {
            invalidate();
        } else {
            postInvalidate();
        }
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i10) {
        super.onVisibilityChanged(view, i10);
        if (i10 == 0) {
            this.f16354x = a.f16356a;
        }
    }

    public void setLineShortColor(int i10) {
        if (this.f16335a == i10) {
            return;
        }
        this.f16335a = i10;
        this.f16336c.setBackgroundColor(i10);
    }

    public void setListener(FragmentReferenceLine.b bVar) {
        this.f16334V = bVar;
    }

    public void setReferenceLineEnabled(boolean z4) {
        this.f16354x = a.f16356a;
        this.f16341j = z4;
    }

    public void setTargetUiStyle(int i10) {
        this.f16355y = i10;
    }
}
