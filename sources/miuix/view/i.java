package miuix.view;

import A.C0589l2;
import Ih.f;
import android.R;
import android.content.Context;
import android.graphics.Point;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.View;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes7.dex */
public final class i implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f26626a;
    public final View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f26627c;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f26631i;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f26635m;
    public boolean d = false;
    public boolean e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f26628f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f26629g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f26630h = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int[] f26632j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int[] f26633k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f26634l = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f26636n = 1;

    public interface a {
        default boolean a() {
            return true;
        }

        @Nullable
        default f.b b(boolean z4) {
            return null;
        }

        default void c(i iVar) {
        }

        void d(boolean z4);

        void e(boolean z4);

        @Nullable
        default Drawable getBackground() {
            return null;
        }

        default int getBackgroundColor() {
            return 0;
        }
    }

    public i(@NonNull Context context, @NonNull View view, boolean z4, boolean z7, @NonNull a aVar) {
        this.f26626a = context;
        this.f26631i = z4;
        this.b = view;
        this.f26627c = aVar;
        this.f26635m = z7;
    }

    public static int[] b(Context context, @ColorInt int i10, int[] iArr) {
        System.arraycopy(iArr, 0, iArr, 0, iArr.length);
        if (i10 == 0) {
            Drawable drawableG = Zh.d.g(context, R.attr.windowBackground);
            if (drawableG instanceof ColorDrawable) {
                i10 = ((ColorDrawable) drawableG).getColor();
            }
        }
        if (i10 == 0 || i10 == iArr[iArr.length - 1]) {
            return iArr;
        }
        int i11 = (i10 >> 16) & 255;
        int i12 = i10 & 255;
        if (i11 == ((i10 >> 8) & 255) && i11 == i12) {
            int length = iArr.length - 1;
            iArr[length] = (i10 & ViewCompat.MEASURED_SIZE_MASK) | ((-16777216) & iArr[length]);
            return iArr;
        }
        int length2 = iArr.length;
        int[] iArr2 = new int[length2 + 1];
        System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
        iArr2[length2] = (i10 & ViewCompat.MEASURED_SIZE_MASK) | 805306368;
        return iArr2;
    }

    public final void a(boolean z4) {
        if (this.d && this.f26628f && this.f26630h != z4) {
            this.f26630h = z4;
            if (z4) {
                d();
                return;
            }
            View view = this.b;
            if (Ih.i.e(0, view)) {
                Ih.i.f(0, view);
            }
            Ih.i.b(view);
            this.f26627c.e(false);
        }
    }

    public final void c() {
        this.f26632j = null;
        this.f26633k = null;
        this.f26634l = 0;
        Context context = this.f26626a;
        if (!Ih.d.a(context)) {
            f(false);
        } else if (Ih.d.f3794a.booleanValue() && Ih.d.a(context) && this.e) {
            f(true);
        }
    }

    public final void d() {
        float f10;
        int[] iArr;
        int[] iArrB;
        Integer numD;
        if (this.f26630h) {
            int[] iArr2 = this.f26632j;
            boolean z4 = this.f26635m;
            int i10 = 0;
            a aVar = this.f26627c;
            View view = this.b;
            if (iArr2 == null) {
                if (!z4 || Ih.i.e(0, view)) {
                    Ih.i.f(0, view);
                }
                Ih.i.b(view);
                if (this.f26631i) {
                    aVar.c(this);
                } else {
                    f.b bVarB = aVar.b(aVar.a());
                    Drawable background = aVar.getBackground();
                    int backgroundColor = aVar.getBackgroundColor();
                    if (bVarB != null) {
                        int i11 = bVarB.f3816a;
                        f.c cVar = bVarB.b;
                        if (cVar != null) {
                            int[] iArrB2 = cVar.f3817a;
                            int[] iArr3 = cVar.b;
                            Context context = this.f26626a;
                            if (backgroundColor != 0) {
                                iArrB = b(context, backgroundColor, iArrB2);
                            } else {
                                if (background != null && (numD = Ih.k.d(background)) != null) {
                                    iArrB2 = b(context, numD.intValue(), iArrB2);
                                }
                                iArrB = iArrB2;
                            }
                            if (iArrB.length > iArr3.length) {
                                int length = iArrB.length;
                                int[] iArr4 = new int[length];
                                System.arraycopy(iArr3, 0, iArr4, 0, iArr3.length);
                                iArr4[length - 1] = 3;
                                iArr3 = iArr4;
                            }
                            this.f26632j = iArrB;
                            this.f26633k = iArr3;
                            this.f26634l = i11;
                        } else {
                            this.f26634l = i11;
                        }
                    }
                }
            }
            try {
                f10 = view.getContext().getResources().getDisplayMetrics().density;
            } catch (Exception unused) {
                f10 = 2.75f;
            }
            aVar.e(true);
            int i12 = this.f26636n;
            if (z4) {
                int i13 = this.f26634l;
                if (i13 > 0) {
                    Ih.i.d((int) ((i13 * f10) + 0.5f), view, i12);
                } else if (Ih.i.e(0, view)) {
                    Ih.i.f(0, view);
                }
            } else {
                Ih.i.f(i12, view);
                int i14 = this.f26634l;
                if (i14 >= 0) {
                    int i15 = (int) ((i14 * f10) + 0.5f);
                    if (Ih.d.f3794a.booleanValue()) {
                        if (i15 > 400) {
                            i15 = 400;
                        }
                        if (i15 >= 0) {
                            try {
                                if (Ih.i.b == null) {
                                    Ih.i.b = View.class.getMethod("setMiBackgroundBlurRadius", Integer.TYPE);
                                }
                                Ih.i.b.invoke(view, Integer.valueOf(i15));
                            } catch (Exception unused2) {
                                Ih.i.b = null;
                            }
                        }
                    }
                }
            }
            int[] iArr5 = this.f26632j;
            if (iArr5 == null || (iArr = this.f26633k) == null || view == null) {
                return;
            }
            Boolean bool = Ih.d.f3794a;
            if (bool.booleanValue()) {
                if (Ec.a.j() <= 1) {
                    Ih.i.b(view);
                    int iMin = Math.min(iArr5.length, iArr.length);
                    while (i10 < iMin) {
                        if (!Ih.i.a(iArr5[i10], view, iArr[i10])) {
                            Ih.i.b(view);
                            return;
                        }
                        i10++;
                    }
                    return;
                }
                if (iArr5.length != iArr.length) {
                    int length2 = iArr5.length;
                    int length3 = iArr.length;
                    String stackTraceString = Log.getStackTraceString(new Throwable());
                    StringBuilder sbB = C0589l2.b(length2, length3, "warning!! colorInts(", ") and blendModes(", ") size not match. ");
                    sbB.append(stackTraceString);
                    Log.w("MiuixBlur", sbB.toString());
                }
                int iMin2 = Math.min(iArr5.length, iArr.length);
                ArrayList arrayList = new ArrayList();
                while (i10 < iMin2) {
                    arrayList.add(new Point(iArr5[i10], iArr[i10]));
                    i10++;
                }
                if (bool.booleanValue()) {
                    try {
                        if (Ih.i.d == null) {
                            Ih.i.d = View.class.getMethod("setMiBackgroundBlendColors", ArrayList.class);
                        }
                        Ih.i.d.invoke(view, arrayList);
                    } catch (Exception unused3) {
                        Ih.i.d = null;
                    }
                }
            }
        }
    }

    public final void e(boolean z4) {
        if (this.d) {
            this.e = z4;
            if (Ih.d.a(this.f26626a)) {
                f(this.e);
            }
        }
    }

    public final void f(boolean z4) {
        if (this.f26628f != z4) {
            if (!z4) {
                this.f26629g = this.f26629g;
                a(false);
            }
            this.f26628f = z4;
            this.f26627c.d(z4);
            if (z4 && this.f26629g) {
                a(true);
            }
        }
    }

    @Override // miuix.view.b
    public final void i(boolean z4) {
        this.f26629g = z4;
        a(z4);
    }
}
