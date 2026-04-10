package I;

import android.content.Context;
import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.text.TextUtils;
import com.android.camera.log.Log;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.xiaomi.camera.rx.CameraSchedulers;
import io.reactivex.Scheduler;
import java.io.IOException;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public abstract class l extends d {
    @Override // I.d
    public final H.m a() {
        double latitude;
        double longitude;
        NetworkInfo activeNetworkInfo;
        q3.b bVarJ = q3.b.j();
        bVarJ.f(true);
        Location locationB = bVarJ.f27599a.b();
        if (locationB != null) {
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
            final double d = latitude;
            final double d10 = longitude;
            final h hVar = (h) this;
            e0.q qVarF = Z.a.f();
            double dH = qVarF.h("pref_latitude", Float.MIN_VALUE);
            double dH2 = qVarF.h("pref_longitude", Float.MIN_VALUE);
            String str = "";
            String strL = qVarF.l("pref_city_name", "");
            if (Math.sqrt(Math.pow(Math.cos(d) * (d10 - dH2) * 111.0d, 2.0d) + Math.pow((d - dH) * 111.0d, 2.0d)) > 50.0d || TextUtils.isEmpty(strL)) {
                Context context = hVar.d;
                if ((context == null || (activeNetworkInfo = ((ConnectivityManager) context.getApplicationContext().getSystemService("connectivity")).getActiveNetworkInfo()) == null) ? false : activeNetworkInfo.isAvailable()) {
                    final long jCurrentTimeMillis = System.currentTimeMillis();
                    Bg.l.u(CameraSchedulers.sCameraWorkScheduler, new Runnable() { // from class: I.f
                        /* JADX WARN: Removed duplicated region for block: B:38:0x00cd A[PHI: r0 r1 r2
                          0x00cd: PHI (r0v15 io.reactivex.Scheduler) = (r0v14 io.reactivex.Scheduler), (r0v24 io.reactivex.Scheduler) binds: [B:46:0x011e, B:36:0x00c8] A[DONT_GENERATE, DONT_INLINE]
                          0x00cd: PHI (r1v11 I.g) = (r1v10 I.g), (r1v18 I.g) binds: [B:46:0x011e, B:36:0x00c8] A[DONT_GENERATE, DONT_INLINE]
                          0x00cd: PHI (r2v6 java.lang.String) = (r2v5 java.lang.String), (r2v10 java.lang.String) binds: [B:46:0x011e, B:36:0x00c8] A[DONT_GENERATE, DONT_INLINE]] */
                        /* JADX WARN: Removed duplicated region for block: B:57:0x015b  */
                        /* JADX WARN: Removed duplicated region for block: B:58:0x015e  */
                        @Override // java.lang.Runnable
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public final void run() throws Throwable {
                            String str2;
                            int i10;
                            long jCurrentTimeMillis2;
                            Scheduler scheduler;
                            g gVar;
                            double d11 = d;
                            double d12 = d10;
                            long j10 = jCurrentTimeMillis;
                            h hVar2 = hVar;
                            Log.v("ChinaCityHandler", "[WTP]Geocoder: E");
                            Geocoder geocoder = new Geocoder(hVar2.d, Locale.ENGLISH);
                            StringBuilder sb2 = new StringBuilder("");
                            try {
                                try {
                                    List<Address> fromLocation = geocoder.getFromLocation(d11, d12, 1);
                                    if (fromLocation != null) {
                                        for (Address address : fromLocation) {
                                            if (address != null) {
                                                String locality = address.getLocality();
                                                sb2.append(locality != null ? locality.replace(" ", "") : "");
                                                String subAdminArea = address.getSubAdminArea();
                                                sb2.append(subAdminArea != null ? subAdminArea.replace(" ", "") : "");
                                                String adminArea = address.getAdminArea();
                                                sb2.append(adminArea != null ? adminArea.replace(" ", "") : "");
                                            }
                                        }
                                    }
                                    e0.q qVarF2 = Z.a.f();
                                    qVarF2.f();
                                    qVarF2.n((float) d11, "pref_latitude");
                                    qVarF2.n((float) d12, "pref_longitude");
                                    qVarF2.q("pref_city_name", sb2.toString());
                                    try {
                                        qVarF2.b();
                                        str2 = "ChinaCityHandler";
                                    } catch (Exception unused) {
                                        str2 = "ChinaCityHandler";
                                        Log.w(str2, "use DataItemGlobal to cache data too early", new Object[0]);
                                    }
                                    jCurrentTimeMillis2 = 2000 - (System.currentTimeMillis() - j10);
                                    scheduler = CameraSchedulers.sCameraWorkScheduler;
                                    gVar = new g(0);
                                } catch (IOException | IllegalArgumentException e) {
                                    str2 = "ChinaCityHandler";
                                    i10 = 0;
                                    try {
                                        Log.e(str2, "[getAddress] ex = " + e.getMessage(), new Object[0]);
                                        e0.q qVarF3 = Z.a.f();
                                        qVarF3.f();
                                        qVarF3.n((float) d11, "pref_latitude");
                                        qVarF3.n((float) d12, "pref_longitude");
                                        qVarF3.q("pref_city_name", sb2.toString());
                                        try {
                                            qVarF3.b();
                                        } catch (Exception unused2) {
                                            Log.w(str2, "use DataItemGlobal to cache data too early", new Object[0]);
                                        }
                                        jCurrentTimeMillis2 = 2000 - (System.currentTimeMillis() - j10);
                                        scheduler = CameraSchedulers.sCameraWorkScheduler;
                                        gVar = new g(0);
                                        if (jCurrentTimeMillis2 > 0) {
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        e0.q qVarF4 = Z.a.f();
                                        qVarF4.f();
                                        qVarF4.n((float) d11, "pref_latitude");
                                        qVarF4.n((float) d12, "pref_longitude");
                                        qVarF4.q("pref_city_name", sb2.toString());
                                        try {
                                            qVarF4.b();
                                        } catch (Exception unused3) {
                                            Log.w(str2, "use DataItemGlobal to cache data too early", new Object[i10]);
                                        }
                                        long jCurrentTimeMillis3 = 2000 - (System.currentTimeMillis() - j10);
                                        Bg.l.v(CameraSchedulers.sCameraWorkScheduler, new g(0), jCurrentTimeMillis3 <= 0 ? jCurrentTimeMillis3 : 0L);
                                        throw th;
                                    }
                                }
                                long j11 = jCurrentTimeMillis2 > 0 ? jCurrentTimeMillis2 : 0L;
                                Bg.l.v(scheduler, gVar, j11);
                                Log.v(str2, "[WTP]Geocoder: X");
                            } catch (Throwable th3) {
                                th = th3;
                                str2 = "ChinaCityHandler";
                                i10 = 0;
                                e0.q qVarF42 = Z.a.f();
                                qVarF42.f();
                                qVarF42.n((float) d11, "pref_latitude");
                                qVarF42.n((float) d12, "pref_longitude");
                                qVarF42.q("pref_city_name", sb2.toString());
                                qVarF42.b();
                                long jCurrentTimeMillis32 = 2000 - (System.currentTimeMillis() - j10);
                                Bg.l.v(CameraSchedulers.sCameraWorkScheduler, new g(0), jCurrentTimeMillis32 <= 0 ? jCurrentTimeMillis32 : 0L);
                                throw th;
                            }
                        }
                    });
                }
            } else {
                str = strL;
            }
            if (str != null) {
                for (H.m mVar : H.b.c(8)) {
                    Locale locale = Locale.ENGLISH;
                    if (str.toLowerCase(locale).contains(mVar.f3225a.toLowerCase(locale))) {
                        return mVar;
                    }
                }
            }
        }
        Log.d("CityHandler", "CityHandler findWatermark", new Object[0]);
        return null;
    }
}
