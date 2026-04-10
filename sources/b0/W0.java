package b0;

import T9.b;
import android.util.Log;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.LogC;
import com.android.camera.log.Prefix;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class W0 extends T9.b<V0, Integer> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f11244h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f11245i;

    public final void A() {
        f();
        c();
        b();
        com.android.camera.data.data.a aVar = new com.android.camera.data.data.a();
        b.a aVar2 = this.f8516f;
        HashMap<String, Object> map = aVar2.f8519c;
        Iterator it = new ArrayList(map.keySet()).iterator();
        while (it.hasNext()) {
            Object obj = map.get((String) it.next());
            if (obj instanceof com.android.camera.data.data.l) {
                ((com.android.camera.data.data.l) obj).clear(aVar);
            }
        }
        if (Log.isLoggable(Prefix.CAMERA_LOGTAG_PREFIX, 2)) {
            LogC.v("DataItemConfig", "clearArrayMap " + aVar2.toString(), new Object[0]);
        }
    }

    @Override // W9.a.b
    public final String a() {
        StringBuilder sb2 = new StringBuilder("camera_settings_simple_mode_local_");
        int i10 = this.f11244h;
        if (this.f11245i != 0) {
            i10 += 100;
        }
        sb2.append(i10);
        return sb2.toString();
    }

    @Override // W9.a.b
    public final boolean isTransient() {
        return false;
    }

    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // T9.b
    public final V0 u() {
        return new V0(this, this.f11244h);
    }

    @JacocoForceIgnore
    public final boolean z() {
        return g("pref_ultra_wide_bokeh_enabled", false);
    }
}
