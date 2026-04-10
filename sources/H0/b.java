package H0;

import L0.EnumC0933z;
import M0.f;
import M0.i;
import Me.t;
import com.google.android.exoplayer2.offline.DownloadService;
import java.util.function.Predicate;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3250a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [He.e.g(Fe.b):void, Ie.b.a():long, com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase.addOrDelRemoteConfig(boolean):void, f0.B.j():void] */
    public /* synthetic */ b(int i10) {
        this.f3250a = i10;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.f3250a) {
            case 0:
                return ((a) obj).f3244j;
            case 1:
                return ((He.a) obj).d.equals(DownloadService.KEY_FOREGROUND);
            case 2:
                return ((t) obj).f5555a;
            case 3:
                return ((f.a) obj).f5074c == 1000;
            default:
                return M0.f.f().c(((i) obj).f5079a) == EnumC0933z.b;
        }
    }
}
