package E;

import H.m;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import f0.C2300b;

/* JADX INFO: loaded from: classes.dex */
public final class a implements View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Rect f2094a;
    public float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f2095c;
    public float d;
    public float e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public View f2096f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int[] f2097g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public C2300b f2098h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f2099i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public R1.a f2100j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f2101k;

    public final void a(View view, float f10, float f11, Rect rect) {
        int[] iArr = this.f2097g;
        float f12 = this.d;
        float f13 = this.f2101k;
        int i10 = (int) ((f10 / f13) + f12);
        iArr[0] = i10;
        iArr[1] = (int) ((f11 / f13) + this.e);
        iArr[2] = view.getWidth() + i10;
        int[] iArr2 = this.f2097g;
        iArr2[3] = view.getHeight() + iArr2[1];
        int[] iArr3 = this.f2097g;
        int i11 = iArr3[0];
        int i12 = rect.left;
        if (i11 <= i12) {
            iArr3[0] = i12;
            iArr3[2] = view.getWidth() + i12;
        }
        int[] iArr4 = this.f2097g;
        int i13 = iArr4[1];
        int i14 = rect.top;
        if (i13 <= i14) {
            iArr4[1] = i14;
            iArr4[3] = view.getHeight() + i14;
        }
        int[] iArr5 = this.f2097g;
        int i15 = iArr5[2];
        int i16 = rect.right;
        if (i15 >= i16) {
            iArr5[2] = i16;
            iArr5[0] = i16 - view.getWidth();
        }
        int[] iArr6 = this.f2097g;
        int i17 = iArr6[3];
        int i18 = rect.bottom;
        if (i17 >= i18) {
            iArr6[3] = i18;
            iArr6[1] = i18 - view.getHeight();
        }
    }

    public final void b(MotionEvent motionEvent, View view) {
        float rawX = motionEvent.getRawX() - this.b;
        float rawY = motionEvent.getRawY() - this.f2095c;
        if (Math.abs(rawX) >= 0.1f || Math.abs(rawY) >= 0.1f) {
            Rect rect = this.f2094a;
            if (rect != null) {
                a(view, rawX, rawY, rect);
            } else {
                if (this.f2096f == null) {
                    this.f2096f = (View) view.getParent();
                }
                Rect rect2 = new Rect(this.f2096f.getLeft(), this.f2096f.getTop(), this.f2096f.getRight(), this.f2096f.getBottom());
                this.f2094a = rect2;
                a(view, rawX, rawY, rect2);
            }
            int[] iArr = this.f2097g;
            view.layout(iArr[0], iArr[1], iArr[2], iArr[3]);
            int[] iArr2 = {Math.round(this.f2097g[0] * this.f2101k), Math.round(this.f2097g[1] * this.f2101k), Math.round(this.f2097g[2] * this.f2101k), Math.round(this.f2097g[3] * this.f2101k)};
            C2300b c2300b = this.f2098h;
            m mVar = c2300b.f21781f;
            if (mVar != null) {
                mVar.f3230i = iArr2;
            } else {
                m mVar2 = c2300b.f21782g;
                if (mVar2 != null) {
                    mVar2.f3230i = iArr2;
                }
            }
            m mVar3 = c2300b.f21781f;
            if (mVar3 != null) {
                mVar3.f3233l = true;
            }
            m mVar4 = c2300b.f21782g;
            if (mVar4 != null) {
                mVar4.f3233l = true;
            }
        }
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.b = motionEvent.getRawX();
            this.f2095c = motionEvent.getRawY();
            this.d = view.getLeft();
            this.e = view.getTop();
            this.f2099i = false;
        } else if (action == 1) {
            float rawX = motionEvent.getRawX();
            float rawY = motionEvent.getRawY();
            if (Math.abs(rawX - this.b) < 0.1f && Math.abs(rawY - this.f2095c) < 0.1f) {
                this.f2099i = false;
            }
            if (this.f2099i) {
                b(motionEvent, view);
                this.f2099i = false;
            } else {
                this.f2100j.onClick(view);
            }
        } else if (action == 2 || action == 7) {
            this.f2099i = true;
            b(motionEvent, view);
        }
        return true;
    }
}
