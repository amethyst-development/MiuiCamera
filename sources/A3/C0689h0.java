package A3;

import android.view.MotionEvent;
import java.util.function.Function;

/* JADX INFO: renamed from: A3.h0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0689h0 implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f694a;
    public final /* synthetic */ Object b;

    public /* synthetic */ C0689h0(Object obj, int i10) {
        this.f694a = i10;
        this.b = obj;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f694a) {
            case 0:
                return Boolean.valueOf(((V3.D0) obj).C((MotionEvent) this.b));
            default:
                return (Boolean) ((J2.b) this.b).invoke(obj);
        }
    }
}
