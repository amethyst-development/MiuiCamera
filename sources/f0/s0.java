package f0;

import android.util.Log;
import androidx.core.util.Pair;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.LogC;
import com.android.camera.log.Prefix;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class s0 extends T9.b<s0, Integer> {

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public static boolean f21930K = true;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public int f21931A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public boolean f21932B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public boolean f21933C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public boolean f21934D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public boolean f21935E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public boolean f21936F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public boolean f21937G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public boolean f21938H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public int f21939I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public boolean f21940J;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f21941h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f21942i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f21943j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f21944k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f21945l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f21946m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Pair<Integer, Integer> f21947n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String[] f21948o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public String[] f21949p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f21950q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int[] f21951r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f21952s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f21953t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f21954u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f21955v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f21956w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f21957x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f21958y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f21959z;

    public final int A() {
        return this.f21955v;
    }

    @JacocoIgnore(ignore = false, key = "isSupportPixelModeCustomSize", type = 2)
    public final boolean B() {
        return g("XXXM_STATUS", false);
    }

    public final boolean C() {
        return this.f21952s;
    }

    public final boolean D() {
        return this.f21956w;
    }

    @JacocoIgnore(ignore = false, key = "supportFrontOrBackSuperNightAlgoUp", type = 0)
    public final boolean E() {
        return Z.a.f().P() && this.f21931A > 600;
    }

    @JacocoIgnore(ignore = false, key = "isSupportPixelModeCustomSize", type = 2)
    public final void F(boolean z4) {
        m("XXXM_STATUS", z4);
    }

    @Override // W9.a.b
    @JacocoForceIgnore
    public final String a() {
        return "camera_running";
    }

    @Override // W9.a.b
    public final boolean isTransient() {
        return true;
    }

    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // T9.b
    public final s0 u() {
        return this;
    }

    public final void z() {
        synchronized (this.f8514a) {
            this.b.clear();
        }
        com.android.camera.data.data.a aVar = new com.android.camera.data.data.a(this.f21950q);
        HashMap<String, Object> map = this.f8516f.f8519c;
        Iterator it = new ArrayList(map.keySet()).iterator();
        while (it.hasNext()) {
            Object obj = map.get((String) it.next());
            if (obj instanceof com.android.camera.data.data.l) {
                ((com.android.camera.data.data.l) obj).clear(aVar);
            }
        }
        if (Log.isLoggable(Prefix.CAMERA_LOGTAG_PREFIX, 2)) {
            LogC.v("DataItemRunning", "clearArrayMap " + this.f8516f.toString(), new Object[0]);
        }
    }
}
