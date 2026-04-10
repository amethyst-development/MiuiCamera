package G0;

import com.android.camera.log.Log;
import s0.C3299k;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    public static final a b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile b f2974c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public G0.a f2975a;

    public static final class a {
        public final b a() {
            b bVar = b.f2974c;
            if (bVar == null) {
                synchronized (this) {
                    bVar = b.f2974c;
                    if (bVar == null) {
                        bVar = new b();
                        if (C3299k.c()) {
                            bVar.f2975a = new G0.a();
                        }
                        b.f2974c = bVar;
                    }
                }
            }
            return bVar;
        }
    }

    public final void a(String str, boolean z4) {
        G0.a aVar = this.f2975a;
        if (aVar != null) {
            Log.v("DualDisplayState", "setDualDisplay last -> " + aVar.f2973a + ", new state -> " + z4 + ", reason is " + str);
            if (aVar.f2973a != z4) {
                aVar.f2973a = z4;
            }
        }
    }
}
