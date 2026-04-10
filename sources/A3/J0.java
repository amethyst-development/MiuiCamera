package A3;

import P5.C0996g;
import com.android.camera.ui.AbstractC1571c;
import com.android.camera.ui.ZoomViewMM;
import java.util.function.Predicate;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class J0 implements Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f506a;
    public final /* synthetic */ int b;

    public /* synthetic */ J0(int i10, int i11) {
        this.f506a = i11;
        this.b = i10;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.f506a) {
            case 0:
                return com.android.camera.data.data.j.d0(this.b, (C0996g) obj);
            default:
                return AbstractC1571c.a.lambda$drawLineLite$1(this.b, (ZoomViewMM.c) obj);
        }
    }
}
