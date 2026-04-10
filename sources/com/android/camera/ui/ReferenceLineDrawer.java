package com.android.camera.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import com.android.camera.R;
import com.android.camera.effect.EffectController;
import com.android.camera.ui.GradienterDrawer;

/* JADX INFO: loaded from: classes2.dex */
public class ReferenceLineDrawer extends View {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static float f16493t = 2.0f;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static float f16494u = 0.0f;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static float f16495w = 3.0f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f16496a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f16497c;
    public boolean d;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f16498f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f16499g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f16500h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f16501i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Paint f16502j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Paint f16503k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Paint f16504l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f16505m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Paint f16506n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Paint f16507o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Paint f16508p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public GradienterDrawer.a f16509q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f16510r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f16511s;

    public ReferenceLineDrawer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f16496a = 1;
        this.b = 1;
        this.f16497c = true;
        this.d = true;
        this.e = 1895825407;
        this.f16498f = -1;
        this.f16499g = 1308622847;
        this.f16500h = 637534208;
        this.f16501i = -1711276033;
        this.f16509q = GradienterDrawer.a.f16356a;
        this.f16510r = true;
        f16493t = context.getResources().getDimensionPixelSize(R.dimen.dbo);
        f16494u = context.getResources().getDimensionPixelSize(R.dimen.dbq);
        f16495w = context.getResources().getDimensionPixelSize(R.dimen.dbp);
    }

    private int getUiStyle() {
        return this.f16511s;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        String str;
        String str2;
        int i10;
        String str3;
        String str4;
        String str5 = "jiugongge";
        String str6 = "golden_section";
        int i11 = 1;
        float f10 = EffectController.q().b;
        GradienterDrawer.a aVar = GradienterDrawer.a.f16357c;
        GradienterDrawer.a aVar2 = GradienterDrawer.a.d;
        GradienterDrawer.a aVar3 = GradienterDrawer.a.b;
        GradienterDrawer.a aVar4 = GradienterDrawer.a.e;
        GradienterDrawer.a aVar5 = (f10 <= 45.0f || f10 >= 135.0f) ? (f10 < 135.0f || f10 >= 225.0f) ? (f10 <= 225.0f || f10 >= 315.0f) ? aVar : aVar2 : aVar3 : aVar4;
        if (aVar5 != this.f16509q) {
            this.f16509q = aVar5;
        }
        String strN = com.android.camera.data.data.o.n();
        strN.getClass();
        if (strN.equals("golden_section")) {
            str = "jiugongge";
            str2 = "golden_section";
            boolean z4 = this.f16510r;
            float width = getWidth() - 1;
            float height = getHeight() - 1;
            for (int i12 = 1; i12 < this.f16496a; i12++) {
                boolean z7 = this.f16505m;
                if (z7 && z4 && this.f16509q == aVar4 && i12 == 1) {
                    float f11 = width * 0.382f;
                    canvas.drawRect(f11 - f16494u, 1.0f, f11 + f16495w, height * 0.382f, this.f16503k);
                    canvas.drawRect(f11 - f16494u, (0.618f * height) + 1.0f, f11 + f16495w, height - 1.0f, this.f16503k);
                } else if (z7 && z4 && this.f16509q == aVar2 && i12 == 2) {
                    float f12 = width * 0.618f;
                    canvas.drawRect(f12 - f16494u, 1.0f, f12 + f16495w, height * 0.382f, this.f16503k);
                    canvas.drawRect(f12 - f16494u, (0.618f * height) + 1.0f, f12 + f16495w, height - 1.0f, this.f16503k);
                } else if (i12 == 1) {
                    float f13 = 0.382f * width;
                    canvas.drawRect(f13 - f16494u, 1.0f, f13 + f16495w, height - 1.0f, this.f16503k);
                } else if (i12 == 2) {
                    float f14 = 0.618f * width;
                    canvas.drawRect(f14 - f16494u, 1.0f, f14 + f16495w, height - 1.0f, this.f16503k);
                }
            }
            int i13 = !this.d ? 1 : 0;
            int i14 = 0;
            while (true) {
                int i15 = this.b;
                if (i14 > i15) {
                    break;
                }
                if ((i14 != 0 && i14 != i15) || ((i14 == 0 && this.f16497c) || (i14 == i15 && this.d))) {
                    boolean z10 = this.f16505m;
                    if (z10 && z4 && this.f16509q == aVar && i14 == 1) {
                        float f15 = i13;
                        float f16 = height * 0.382f;
                        canvas.drawRect(f15, (f16 - f16494u) - 1.0f, width * 0.382f, (f16495w + f16) - 1.0f, this.f16503k);
                        canvas.drawRect((width * 0.618f) + f15, (f16 - f16494u) - 1.0f, width - f15, (f16 + f16495w) - 1.0f, this.f16503k);
                    } else if (z10 && z4 && this.f16509q == aVar3 && i14 == 2) {
                        float f17 = i13;
                        float f18 = height * 0.618f;
                        canvas.drawRect(f17, f18 - f16494u, width * 0.382f, f18 + f16495w, this.f16503k);
                        canvas.drawRect((width * 0.618f) + f17, f18 - f16494u, width - f17, f18 + f16495w, this.f16503k);
                    } else if (i14 == 1) {
                        float f19 = i13;
                        float f20 = height * 0.382f;
                        canvas.drawRect(f19, (f20 - f16494u) - 1.0f, width - f19, (f20 + f16495w) - 1.0f, this.f16503k);
                    } else if (i14 == 2) {
                        float f21 = i13;
                        float f22 = height * 0.618f;
                        canvas.drawRect(f21, f22 - f16494u, width - f21, f22 + f16495w, this.f16503k);
                    }
                }
                i14++;
            }
            int i16 = 1;
            for (int i17 = 1; i17 < this.f16496a; i17++) {
                boolean z11 = this.f16505m;
                if (z11 && z4 && this.f16509q == aVar4 && i17 == i16) {
                    float f23 = width * 0.382f;
                    canvas.drawRect(f23, 1.0f, f23 + f16493t, height * 0.382f, this.f16502j);
                    canvas.drawRect(f23, (height * 0.618f) + 1.0f, f23 + f16493t, height - 1.0f, this.f16502j);
                } else if (z11 && z4 && this.f16509q == aVar2 && i17 == 2) {
                    float f24 = width * 0.618f;
                    canvas.drawRect(f24, 1.0f, f24 + f16493t, height * 0.382f, this.f16502j);
                    canvas.drawRect(f24, (height * 0.618f) + 1.0f, f24 + f16493t, height - 1.0f, this.f16502j);
                } else if (i17 == 1) {
                    float f25 = width * 0.382f;
                    canvas.drawRect(f25, 1.0f, f25 + f16493t, height - 1.0f, this.f16502j);
                } else if (i17 == 2) {
                    float f26 = width * 0.618f;
                    canvas.drawRect(f26, 1.0f, f26 + f16493t, height - 1.0f, this.f16502j);
                }
                i16 = 1;
            }
            int i18 = 0;
            while (true) {
                int i19 = this.b;
                if (i18 > i19) {
                    break;
                }
                if ((i18 != 0 && i18 != i19) || ((i18 == 0 && this.f16497c) || (i18 == i19 && this.d))) {
                    boolean z12 = this.f16505m;
                    if (z12 && z4 && this.f16509q == aVar && i18 == 1) {
                        float f27 = i13;
                        float f28 = height * 0.382f;
                        float f29 = f28 - 1.0f;
                        canvas.drawRect(f27, f29, width * 0.382f, (f16493t + f28) - 1.0f, this.f16502j);
                        canvas.drawRect((width * 0.618f) + f27, f29, width - f27, (f28 + f16493t) - 1.0f, this.f16502j);
                    } else if (z12 && z4 && this.f16509q == aVar3 && i18 == 2) {
                        float f30 = i13;
                        float f31 = height * 0.618f;
                        canvas.drawRect(f30, f31, width * 0.382f, f31 + f16493t, this.f16502j);
                        canvas.drawRect((width * 0.618f) + f30, f31, width - f30, f31 + f16493t, this.f16502j);
                    } else if (i18 == 1) {
                        float f32 = i13;
                        float f33 = height * 0.382f;
                        canvas.drawRect(f32, f33 - 1.0f, width - f32, (f33 + f16493t) - 1.0f, this.f16502j);
                    } else if (i18 == 2) {
                        float f34 = i13;
                        float f35 = height * 0.618f;
                        canvas.drawRect(f34, f35, width - f34, f35 + f16493t, this.f16502j);
                    }
                    i10 = 1;
                    i18 += i10;
                }
                i10 = 1;
                i18 += i10;
            }
        } else if (strN.equals("jiugongge")) {
            boolean z13 = this.f16510r;
            float width2 = getWidth() - 1;
            float height2 = getHeight() - 1;
            int i20 = 1;
            while (true) {
                int i21 = this.f16496a;
                if (i20 >= i21) {
                    break;
                }
                float f36 = (i20 * width2) / i21;
                float f37 = f36 - f16494u;
                float f38 = f36 + f16495w;
                boolean z14 = this.f16505m;
                if (z14 && z13) {
                    str4 = str6;
                    if (this.f16509q == aVar2 && i20 == 2) {
                        canvas.drawRect(f37, 1.0f, f38, height2 / this.b, this.f16503k);
                        canvas.drawRect(f37, ((height2 / this.b) * (r2 - 1)) + 1.0f, f38, height2 - 1.0f, this.f16503k);
                    }
                    i20++;
                    i11 = 1;
                    str6 = str4;
                } else {
                    str4 = str6;
                }
                if (z14 && z13 && this.f16509q == aVar4 && i20 == 1) {
                    canvas.drawRect(f37, 1.0f, f38, height2 / this.b, this.f16503k);
                    canvas.drawRect(f37, ((height2 / this.b) * (r2 - 1)) + 1.0f, f38, height2 - 1.0f, this.f16503k);
                } else {
                    canvas.drawRect(f37, 1.0f, f38, height2 - 1.0f, this.f16503k);
                }
                i20++;
                i11 = 1;
                str6 = str4;
            }
            str2 = str6;
            int i22 = (this.d ? 1 : 0) ^ i11;
            int i23 = 0;
            while (true) {
                int i24 = this.b;
                if (i23 > i24) {
                    break;
                }
                if ((i23 == 0 || i23 == i24) && !((i23 == 0 && this.f16497c) || (i23 == i24 && this.d))) {
                    str3 = str5;
                } else {
                    float f39 = (i23 * height2) / i24;
                    float f40 = f39 - f16494u;
                    float f41 = f39 + f16495w;
                    boolean z15 = this.f16505m;
                    if (z15 && z13 && this.f16509q == aVar && i23 == 1) {
                        float f42 = i22;
                        canvas.drawRect(f42, f40, width2 / this.f16496a, f41, this.f16503k);
                        str3 = str5;
                        canvas.drawRect(((width2 / this.f16496a) * (r15 - 1)) + f42, f40, width2 - f42, f41, this.f16503k);
                    } else {
                        str3 = str5;
                        if (z15 && z13 && this.f16509q == aVar3 && i23 == 2) {
                            float f43 = i22;
                            canvas.drawRect(f43, f40, width2 / this.f16496a, f41, this.f16503k);
                            canvas.drawRect(((width2 / this.f16496a) * (r11 - 1)) + f43, f40, width2 - f43, f41, this.f16503k);
                        } else {
                            float f44 = i22;
                            canvas.drawRect(f44, f40, width2 - f44, f41, this.f16503k);
                        }
                    }
                }
                i23++;
                str5 = str3;
            }
            str = str5;
            int i25 = 1;
            while (true) {
                int i26 = this.f16496a;
                if (i25 >= i26) {
                    break;
                }
                float f45 = (i25 * width2) / i26;
                float f46 = f16493t + f45;
                boolean z16 = this.f16505m;
                if (z16 && z13 && this.f16509q == aVar4 && i25 == 1) {
                    canvas.drawRect(f45, 1.0f, f46, height2 / this.b, this.f16502j);
                    canvas.drawRect(f45, ((height2 / this.b) * (r10 - 1)) + 1.0f, f46, height2 - 1.0f, this.f16502j);
                } else if (z16 && z13 && this.f16509q == aVar2 && i25 == 2) {
                    canvas.drawRect(f45, 1.0f, f46, height2 / this.b, this.f16502j);
                    canvas.drawRect(f45, ((height2 / this.b) * (r10 - 1)) + 1.0f, f46, height2 - 1.0f, this.f16502j);
                } else {
                    canvas.drawRect(f45, 1.0f, f46, height2 - 1.0f, this.f16502j);
                }
                i25++;
            }
            int i27 = 0;
            while (true) {
                int i28 = this.b;
                if (i27 > i28) {
                    break;
                }
                float f47 = (i27 * height2) / i28;
                float f48 = f16493t + f47;
                if ((i27 != 0 && i27 != i28) || ((i27 == 0 && this.f16497c) || (i27 == i28 && this.d))) {
                    boolean z17 = this.f16505m;
                    if (z17 && z13 && this.f16509q == aVar && i27 == 1) {
                        float f49 = i22;
                        canvas.drawRect(f49, f47, width2 / this.f16496a, f48, this.f16502j);
                        canvas.drawRect(((width2 / this.f16496a) * (r9 - 1)) + f49, f47, width2 - f49, f48, this.f16502j);
                    } else if (z17 && z13 && this.f16509q == aVar3 && i27 == 2) {
                        float f50 = i22;
                        canvas.drawRect(f50, f47, width2 / this.f16496a, f48, this.f16502j);
                        canvas.drawRect(((width2 / this.f16496a) * (r9 - 1)) + f50, f47, width2 - f50, f48, this.f16502j);
                    } else {
                        float f51 = i22;
                        canvas.drawRect(f51, f47, width2 - f51, f48, this.f16502j);
                    }
                }
                i27++;
            }
        } else {
            str = "jiugongge";
            str2 = "golden_section";
        }
        if (this.f16505m && (str.equals(strN) || str2.equals(strN))) {
            invalidate();
        }
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i10) {
        super.onVisibilityChanged(view, i10);
        if (i10 == 0) {
            this.f16509q = GradienterDrawer.a.f16356a;
        }
    }

    public void setGradienterEnabled(boolean z4) {
        this.f16505m = z4;
        if (getVisibility() == 0) {
            this.f16509q = GradienterDrawer.a.f16356a;
            invalidate();
        }
    }

    public void setGradienterState(boolean z4) {
        this.f16510r = z4;
    }

    public void setLineColor(int i10) {
        this.e = i10;
    }

    public void setTargetUiStyle(int i10) {
        this.f16511s = i10;
    }
}
