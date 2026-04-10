package a4;

import S3.g;
import android.util.Range;
import android.view.KeyEvent;
import java.util.Optional;

/* JADX INFO: renamed from: a4.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC1160a extends S3.a {
    static Optional<InterfaceC1160a> impl() {
        return g.a.f8386a.d(InterfaceC1160a.class);
    }

    void Hh(boolean z4);

    boolean I5();

    void Ig(float f10, boolean z4);

    boolean K6();

    void Rd(int i10, KeyEvent keyEvent);

    void Z3();

    void ab(Range<Float> range);

    void resetSlideTip();
}
