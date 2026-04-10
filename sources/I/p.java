package I;

import android.location.Location;
import android.text.TextUtils;
import com.android.camera.log.Log;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class p extends d {
    public p() {
        this.b = new H.i();
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00e7  */
    @Override // I.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final H.m a() {
        String next;
        double latitude;
        double longitude;
        q3.b bVarJ = q3.b.j();
        bVarJ.f(true);
        Location locationB = bVarJ.f27599a.b();
        Log.d("ScenicSpotsHandler", "loc=" + locationB, new Object[0]);
        if (locationB == null) {
            next = null;
        } else {
            if (d.f3627c == null) {
                d.f3627c = Boolean.valueOf(Wb.f.c("cam.app.use.debug.gps", false));
            }
            if (d.f3627c.booleanValue()) {
                latitude = Double.valueOf(Wb.f.b("test.gps.latitude", SessionDescription.SUPPORTED_SDP_VERSION)).doubleValue();
                longitude = Double.valueOf(Wb.f.b("test.gps.longtitude", SessionDescription.SUPPORTED_SDP_VERSION)).doubleValue();
            } else {
                latitude = locationB.getLatitude();
                longitude = locationB.getLongitude();
            }
            HashMap<String, H.h> mapC = c();
            if (mapC != null && !mapC.isEmpty()) {
                Iterator<String> it = mapC.keySet().iterator();
                while (it.hasNext()) {
                    next = it.next();
                    H.h hVar = c().get(next);
                    double d = hVar.f3222a;
                    double d10 = hVar.b;
                    if (d10 < d) {
                        d = d10;
                        d10 = d;
                    }
                    boolean z4 = latitude >= d && latitude <= d10;
                    double d11 = hVar.f3223c;
                    double d12 = hVar.d;
                    if (d12 < d11) {
                        d11 = d12;
                        d12 = d11;
                    }
                    boolean z7 = z4 && ((longitude > d11 ? 1 : (longitude == d11 ? 0 : -1)) >= 0 && (longitude > d12 ? 1 : (longitude == d12 ? 0 : -1)) <= 0);
                    Log.d("ScenicSpotsHandler", "key=" + next + "; isInRegion=" + z7, new Object[0]);
                    if (z7) {
                        break;
                    }
                }
                next = null;
            }
        }
        if (next != null) {
            for (H.m mVar : d()) {
                if (TextUtils.equals(next, mVar.f3225a)) {
                    return mVar;
                }
            }
        }
        return null;
    }

    public abstract HashMap<String, H.h> c();

    public abstract ArrayList<H.m> d();
}
