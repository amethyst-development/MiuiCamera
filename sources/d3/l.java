package d3;

import android.widget.FrameLayout;
import androidx.annotation.ColorInt;

/* JADX INFO: loaded from: classes2.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f20657a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f20658c;
    public int d;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @ColorInt
    public int f20659f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @ColorInt
    public int f20660g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f20661h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public FrameLayout.LayoutParams f20662i;

    public final void a(int i10) {
        if (this.f20661h) {
            int i11 = this.f20658c;
            if (i11 == i10) {
                i10 = i11 - 1;
            } else if (i10 == -1) {
                i10 = 0;
            } else {
                i11 -= i10;
                i10 = i11 - 1;
            }
        }
        this.d = i10;
    }
}
