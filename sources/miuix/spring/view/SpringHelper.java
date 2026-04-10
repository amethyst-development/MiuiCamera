package miuix.spring.view;

import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public abstract class SpringHelper implements Li.a {
    private c mHorizontal = new a();
    private c mVertical = new b();

    public class a extends c {
        public a() {
            super(0);
        }

        @Override // miuix.spring.view.SpringHelper.c
        public final boolean a() {
            return SpringHelper.this.canScrollHorizontally();
        }

        @Override // miuix.spring.view.SpringHelper.c
        public final int b() {
            return SpringHelper.this.getWidth();
        }

        @Override // miuix.spring.view.SpringHelper.c
        public final void f() {
            SpringHelper.this.vibrate();
        }
    }

    public class b extends c {
        public b() {
            super(1);
        }

        @Override // miuix.spring.view.SpringHelper.c
        public final boolean a() {
            return SpringHelper.this.canScrollVertically();
        }

        @Override // miuix.spring.view.SpringHelper.c
        public final int b() {
            return SpringHelper.this.getHeight();
        }

        @Override // miuix.spring.view.SpringHelper.c
        public final void f() {
            SpringHelper.this.vibrate();
        }
    }

    public abstract class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f26507a;
        public float b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f26508c;

        public c(int i10) {
            this.f26508c = i10;
        }

        public abstract boolean a();

        public abstract int b();

        public final boolean c(@NonNull int[] iArr, @NonNull int[] iArr2, boolean z4) {
            int i10 = this.f26508c;
            int i11 = iArr[i10];
            if (i11 != 0 && a()) {
                float f10 = this.f26507a;
                if (f10 == 0.0f || Integer.signum((int) f10) * i11 > 0) {
                    return false;
                }
                float f11 = this.f26507a;
                float f12 = this.b;
                float fSignum = Math.signum(f11);
                float f13 = this.b + i11;
                this.b = f13;
                if (z4) {
                    this.f26507a = e(Math.abs(this.b)) * Math.signum(f13);
                    iArr2[i10] = iArr2[i10];
                }
                int i12 = (int) ((this.b - f12) + this.f26507a);
                float f14 = i12;
                if (fSignum * f14 >= 0.0f) {
                    if (!z4) {
                        this.f26507a = f14;
                    }
                    iArr2[i10] = i11;
                } else {
                    this.f26507a = 0.0f;
                    iArr2[i10] = (int) (iArr2[i10] + f11);
                }
                float f15 = this.f26507a;
                if (f15 == 0.0f) {
                    this.b = 0.0f;
                }
                if (!z4) {
                    this.b = g(Math.abs(this.f26507a)) * Math.signum(f15);
                }
                iArr[i10] = i12;
                return true;
            }
            return false;
        }

        public final boolean d(int i10, int i11, @NonNull int[] iArr) {
            if (!SpringHelper.this.springAvailable()) {
                return false;
            }
            boolean z4 = i11 == 0;
            if (i10 == 0 || !a()) {
                return false;
            }
            float f10 = i10;
            float f11 = this.b + f10;
            this.b = f11;
            if (z4) {
                this.f26507a = e(Math.abs(this.b)) * Math.signum(f11);
            } else {
                if (this.f26507a == 0.0f) {
                    f();
                }
                float f12 = this.f26507a + f10;
                this.f26507a = f12;
                this.b = g(Math.abs(this.f26507a)) * Math.signum(f12);
            }
            int i12 = this.f26508c;
            iArr[i12] = iArr[i12] + i10;
            return true;
        }

        public final float e(float f10) {
            int iB = b();
            if (iB == 0) {
                return Math.abs(f10) * 0.5f;
            }
            float f11 = iB;
            double dMin = Math.min(Math.abs(f10) / f11, 1.0f);
            return ((float) (((Math.pow(dMin, 3.0d) / 3.0d) - Math.pow(dMin, 2.0d)) + dMin)) * f11;
        }

        public abstract void f();

        public final float g(float f10) {
            int iB = b();
            if (iB == 0) {
                return Math.abs(f10) * 2.0f;
            }
            if (Math.abs(f10) / iB > 0.33333334f) {
                return f10 * 3.0f;
            }
            double d = iB;
            return (float) (d - (Math.pow(r1 - (Math.abs(f10) * 3.0f), 0.3333333432674408d) * Math.pow(d, 0.6666666865348816d)));
        }
    }

    public abstract boolean canScrollHorizontally();

    public abstract boolean canScrollVertically();

    public abstract boolean dispatchNestedPreScroll(int i10, int i11, @Nullable int[] iArr, @Nullable int[] iArr2, int i12);

    public abstract void dispatchNestedScroll(int i10, int i11, int i12, int i13, @Nullable int[] iArr, int i14, @Nullable int[] iArr2);

    public abstract int getHeight();

    public int getHorizontalDistance() {
        return (int) this.mHorizontal.f26507a;
    }

    public int getVerticalDistance() {
        return (int) this.mVertical.f26507a;
    }

    public abstract int getWidth();

    public boolean handleNestedPreScroll(int i10, int i11, @Nullable int[] iArr, @Nullable int[] iArr2, int i12) {
        int i13;
        int i14;
        boolean z4;
        int[] iArr3 = {0, 0};
        if (springAvailable()) {
            boolean z7 = i12 == 0;
            int[] iArr4 = {i10, i11};
            boolean zC = this.mVertical.c(iArr4, iArr3, z7) | this.mHorizontal.c(iArr4, iArr3, z7);
            i13 = iArr4[0];
            i14 = iArr4[1];
            if (zC) {
                onSpringDistanceChanged(this.mHorizontal.b, this.mVertical.b);
            }
            z4 = zC;
        } else {
            i13 = i10;
            i14 = i11;
            z4 = false;
        }
        if (z4) {
            i13 -= iArr3[0];
            i14 -= iArr3[1];
        }
        boolean zDispatchNestedPreScroll = dispatchNestedPreScroll(i13, i14, iArr, iArr2, i12) | z4;
        if (iArr != null) {
            iArr[0] = iArr[0] + iArr3[0];
            iArr[1] = iArr[1] + iArr3[1];
        }
        return zDispatchNestedPreScroll;
    }

    public void handleNestedScroll(int i10, int i11, int i12, int i13, @Nullable int[] iArr, int i14, @Nullable int[] iArr2) {
        int[] iArr3 = iArr2 == null ? new int[]{0, 0} : iArr2;
        dispatchNestedScroll(i10, i11, i12, i13, iArr, i14, iArr3);
        int i15 = i12 - iArr3[0];
        int i16 = i13 - iArr3[1];
        if (i15 == 0 && i16 == 0) {
            return;
        }
        boolean zD = this.mHorizontal.d(i15, i14, iArr3);
        boolean zD2 = this.mVertical.d(i16, i14, iArr3);
        if (zD || zD2) {
            onSpringDistanceChanged(this.mHorizontal.b, this.mVertical.b);
        }
    }

    public void resetDistance() {
        c cVar = this.mHorizontal;
        boolean z4 = (cVar.b == 0.0f && this.mVertical.b == 0.0f) ? false : true;
        c cVar2 = this.mVertical;
        cVar2.f26507a = 0.0f;
        cVar2.b = 0.0f;
        cVar.f26507a = 0.0f;
        cVar.b = 0.0f;
        if (z4) {
            onSpringDistanceChanged(0.0f, cVar2.b);
        }
    }

    public void setHorizontalDistance(int i10) {
        this.mHorizontal.f26507a = i10;
    }

    public void setVerticalDistance(int i10) {
        this.mVertical.f26507a = i10;
    }

    public abstract boolean springAvailable();

    @Keep
    public abstract void vibrate();
}
