package o5;

import android.view.View;

/* JADX INFO: renamed from: o5.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3093i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27144a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f27145c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C3093i(int i10) {
        this.f27144a = 1;
        this.f27145c = Long.valueOf(System.currentTimeMillis());
        this.b = i10;
    }

    public float a() {
        long jCurrentTimeMillis = System.currentTimeMillis() - ((Long) this.f27145c).longValue();
        if (b()) {
            return 1.0f;
        }
        double d = jCurrentTimeMillis / this.b;
        float fPow = (float) ((d * 2.746d) + ((Math.pow(d, 3.0d) * 0.6596d) - (Math.pow(d, 2.0d) * 2.415d)) + 0.00618d);
        float f10 = fPow <= 1.0f ? fPow : 1.0f;
        if (f10 < 0.0f) {
            return 0.0f;
        }
        return f10;
    }

    public boolean b() {
        return System.currentTimeMillis() - ((Long) this.f27145c).longValue() > ((long) this.b);
    }

    public String toString() {
        switch (this.f27144a) {
            case 2:
                return "CurrentItemMetaData{positionOfCurrentItem=" + this.b + ", currentItemView=" + ((View) this.f27145c) + '}';
            default:
                return super.toString();
        }
    }

    public C3093i(int i10, View view) {
        this.f27144a = 2;
        this.b = i10;
        this.f27145c = view;
    }

    public C3093i(C3090f c3090f) {
        this.f27144a = 0;
        this.b = 160;
        this.f27145c = c3090f;
    }
}
