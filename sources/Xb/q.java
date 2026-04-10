package Xb;

import android.view.ViewTreeObserver;
import com.android.camera.log.Log;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: loaded from: classes5.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ViewTreeObserver f10131a;
    public final a b = new a();

    public static final class a implements ViewTreeObserver.OnDrawListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f10132a;
        public long b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f10133c;

        @Override // android.view.ViewTreeObserver.OnDrawListener
        public final void onDraw() {
            long jCurrentTimeMillis = System.currentTimeMillis();
            int i10 = this.f10132a;
            if (i10 == 0) {
                this.b = jCurrentTimeMillis;
            }
            this.f10132a = i10 + 1;
            long j10 = jCurrentTimeMillis - this.b;
            if (j10 >= 1000) {
                float f10 = (r2 * 1000) / j10;
                Log.d("DrawFpsMonitor", String.format(Locale.ENGLISH, "fps: %.1f", Arrays.copyOf(new Object[]{Float.valueOf(f10)}, 1)), new Object[0]);
                if (f10 > 30.0f) {
                    int i11 = this.f10133c + 1;
                    this.f10133c = i11;
                    if (i11 > 5) {
                        Log.w("DrawFpsMonitor", "over draw detected, pls check it", new Object[0]);
                    }
                } else {
                    this.f10133c = 0;
                }
                this.b = jCurrentTimeMillis;
                this.f10132a = 0;
            }
        }
    }

    public q(ViewTreeObserver viewTreeObserver) {
        this.f10131a = viewTreeObserver;
    }
}
