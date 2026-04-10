package miuix.autodensity;

import A.M2;
import A3.H2;
import android.content.Context;
import android.content.res.Configuration;
import android.util.Log;
import android.view.Display;
import androidx.annotation.Nullable;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes6.dex */
public final class e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static e f25594f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ConcurrentHashMap<Integer, h> f25595a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Deprecated
    public boolean f25596c;
    public double d;
    public int e;

    public static e c() {
        if (f25594f == null) {
            e eVar = new e();
            eVar.f25595a = new ConcurrentHashMap<>();
            eVar.b = false;
            eVar.f25596c = false;
            eVar.d = 0.0d;
            eVar.e = 0;
            f25594f = eVar;
        }
        return f25594f;
    }

    @Nullable
    public final h a() {
        return this.f25595a.get(0);
    }

    public final int b() {
        h hVarA = a();
        if (hVarA == null) {
            return 160;
        }
        return hVarA.f25605g;
    }

    @Nullable
    public final h d(Context context, Display display) {
        if (context == null || display == null) {
            return null;
        }
        int iValueOf = display.getDisplayId() == 0 ? 0 : Integer.valueOf(display.hashCode());
        ConcurrentHashMap<Integer, h> concurrentHashMap = this.f25595a;
        h hVar = concurrentHashMap.get(iValueOf);
        if (hVar == null) {
            hVar = new h(context, display);
            if (M2.h()) {
                M2.j("DisplayDensityConfig create DisplayConfig display:  display: " + display + " context: " + context);
            }
            hVar.f25610l = this.e;
            hVar.f25609k = (float) this.d;
            hVar.d = this.b;
            hVar.e = this.f25596c;
            concurrentHashMap.put(iValueOf, hVar);
        }
        return hVar;
    }

    @Deprecated
    public final d e() {
        h hVarA = a();
        if (hVarA == null) {
            return null;
        }
        return hVarA.f25612n;
    }

    @Nullable
    public final d f(@Nullable Display display) {
        if (display == null) {
            h hVarA = a();
            if (hVarA == null) {
                return null;
            }
            return hVarA.f25613o;
        }
        h hVar = this.f25595a.get(Integer.valueOf(display.getDisplayId() == 0 ? 0 : display.hashCode()));
        if (hVar == null) {
            return null;
        }
        return hVar.f25613o;
    }

    public final boolean g(Context context, Configuration configuration) {
        Display displayE = g.e(context);
        h hVarD = d(context, displayE);
        if (hVarD == null) {
            Log.w("AutoDensity", " -> tryUpdateConfig failed: displayConfig is null, ");
            return false;
        }
        if (M2.h()) {
            M2.j("tryUpdateConfig newConfig " + configuration + " context " + context);
        }
        d dVar = hVarD.f25613o;
        int i10 = hVarD.f25602a;
        if (dVar == null) {
            H2.k(i10, "AutoDensity doesn't init, tryUpdateConfig failed id:", "AutoDensity");
            return false;
        }
        if (M2.h()) {
            M2.j("tryUpdateConfig id:" + i10 + " newConfig " + configuration + " context " + context);
        }
        d dVar2 = hVarD.f25612n;
        if (dVar2 == null || configuration.screenWidthDp != dVar2.f26593a || configuration.screenHeightDp != dVar2.b || configuration.densityDpi != dVar2.d || configuration.fontScale != dVar2.f26596g) {
            hVarD.a(context, displayE, configuration);
            return true;
        }
        if (!M2.h()) {
            return false;
        }
        M2.j("tryUpdateConfig failed");
        return false;
    }
}
