package M0;

import L0.EnumC0933z;
import M0.f;
import com.xiaomi.microfilm.dualcam.mode.DualVideoGridModule;
import j3.C2791b;
import java.util.function.Predicate;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5069a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [P5.g.s():java.lang.Byte, com.xiaomi.microfilm.dualcam.mode.DualVideoGridModule.releaseRemote():void, l4.j.a(P9.o):Bb.c] */
    public /* synthetic */ c(int i10) {
        this.f5069a = i10;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.f5069a) {
            case 0:
                return ((f.a) obj).a() == EnumC0933z.f4626c;
            case 1:
                return ((Integer) obj).intValue() != 0;
            case 2:
                return DualVideoGridModule.lambda$releaseRemote$1((f.a) obj);
            case 3:
                return obj instanceof Bb.c;
            default:
                return "com.xiaomi.record_log".equals(((C2791b.a) obj).f22937a);
        }
    }
}
