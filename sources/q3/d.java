package q3;

import A.O;
import F1.C0865d;
import Ka.j;
import L3.i;
import L3.l;
import Mf.f;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.NonNull;
import com.android.camera.fragment.B;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.google.android.exoplayer2.audio.SilenceSkippingAudioProcessor;
import com.xiaomi.camera.basic.Global;
import java.lang.ref.WeakReference;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArrayList;
import org.apache.poi.ss.usermodel.DateUtil;
import q3.b;

/* JADX INFO: loaded from: classes2.dex */
public final class d implements InterfaceC3176a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f27602a;
    public LocationManager b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f27603c;
    public Location d;
    public Location e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HandlerThread f27604f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f27606h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f27607i;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final b.C0384b f27605g = new b.C0384b();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final b[] f27608j = {new b("gps"), new b("network")};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final CopyOnWriteArrayList f27609k = new CopyOnWriteArrayList();

    public class a extends Handler {
        public a(@NonNull Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(@NonNull Message message) {
            int i10 = message.what;
            d dVar = d.this;
            if (i10 == 0) {
                dVar.k();
            } else {
                if (i10 != 1) {
                    return;
                }
                d.h(dVar);
            }
        }
    }

    public class b implements LocationListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Location f27611a;
        public boolean b = false;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f27612c;

        public b(String str) {
            this.f27612c = str;
            this.f27611a = new Location(str);
        }

        @Override // android.location.LocationListener
        public final void onLocationChanged(Location location) {
            CopyOnWriteArrayList copyOnWriteArrayList;
            if (location != null) {
                if (location.getLatitude() == 0.0d && location.getLongitude() == 0.0d) {
                    return;
                }
                boolean z4 = this.b;
                String str = this.f27612c;
                if (z4) {
                    Log.v("NormalLocationManager", "update location, it is from ".concat(str));
                } else {
                    Log.d("NormalLocationManager", "Got first location, it is from ".concat(str), new Object[0]);
                }
                Location location2 = this.f27611a;
                location2.set(location);
                d dVar = d.this;
                Location locationJ = d.j(dVar.d, location2);
                Log.d("NormalLocationManager", "update cached location from ".concat(str), new Object[0]);
                Location location3 = dVar.d;
                if (location3 != null) {
                    location3.set(locationJ);
                } else {
                    dVar.d = new Location(locationJ);
                }
                if (!this.b && (copyOnWriteArrayList = dVar.f27609k) != null && !copyOnWriteArrayList.isEmpty()) {
                    ArrayList arrayList = new ArrayList();
                    for (WeakReference weakReference : dVar.f27609k) {
                        b.a aVar = (b.a) weakReference.get();
                        if (aVar != null) {
                            aVar.b(location);
                        } else {
                            arrayList.add(weakReference);
                        }
                    }
                    dVar.f27609k.removeAll(arrayList);
                }
                this.b = true;
                a aVar2 = dVar.f27602a;
                if (aVar2.hasMessages(1)) {
                    aVar2.removeMessages(1);
                }
                d.h(dVar);
                if (aVar2.hasMessages(0)) {
                    return;
                }
                aVar2.sendEmptyMessageDelayed(0, 60000L);
            }
        }

        @Override // android.location.LocationListener
        public final void onProviderDisabled(String str) {
            this.b = false;
        }

        @Override // android.location.LocationListener
        public final void onProviderEnabled(String str) {
        }

        @Override // android.location.LocationListener
        @JacocoForceIgnore
        public final void onStatusChanged(String str, int i10, Bundle bundle) {
            if (i10 == 0 || i10 == 1) {
                this.b = false;
            }
        }
    }

    public d() {
        Looper looper;
        i iVarE = l.g().e("CameraRequestLocationThread");
        if (iVarE == null) {
            HandlerThread handlerThread = new HandlerThread("CameraRequestLocationThread");
            this.f27604f = handlerThread;
            handlerThread.start();
            looper = handlerThread.getLooper();
        } else {
            this.f27604f = iVarE.f4726a;
            looper = iVarE.b;
        }
        this.f27602a = new a(looper);
    }

    public static void h(d dVar) {
        b[] bVarArr = dVar.f27608j;
        LocationManager locationManager = dVar.b;
        if (locationManager != null) {
            try {
                locationManager.removeUpdates(bVarArr[0]);
            } catch (Exception e) {
                Log.i("NormalLocationManager", "fail to remove location listeners, ignore", e);
            }
            bVarArr[0].b = false;
            Log.v("NormalLocationManager", "stopReceivingGPSLocationUpdates");
        }
    }

    public static Location j(Location location, Location location2) {
        return location2 == null ? location : (location == null || location.getTime() < location2.getTime() || (location.getTime() == location2.getTime() && "gps".equals(location2.getProvider()))) ? location2 : location;
    }

    public static void l(Location location) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (location == null || Math.abs(location.getTime() - jCurrentTimeMillis) <= 60000) {
            return;
        }
        Log.d("NormalLocationManager", "validateLocation: modify to now from " + location.getTime(), new Object[0]);
        location.setTime(jCurrentTimeMillis);
    }

    @Override // q3.InterfaceC3176a
    public final b.C0384b a(Location location) {
        if (location != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            i(jCurrentTimeMillis - DateUtil.DAY_MILLISECONDS, location.getLatitude(), location.getLongitude());
            i(jCurrentTimeMillis, location.getLatitude(), location.getLongitude());
            long j10 = this.f27607i;
            long j11 = this.f27606h;
            i(jCurrentTimeMillis + DateUtil.DAY_MILLISECONDS, location.getLatitude(), location.getLongitude());
            b.C0384b c0384b = this.f27605g;
            c0384b.getClass();
            c0384b.f27601a = j10 / 1000;
            c0384b.b = j11 / 1000;
        } else {
            System.currentTimeMillis();
            ZonedDateTime zonedDateTimeWithSecond = ZonedDateTime.now().minusDays(1L).withHour(18).withMinute(0).withSecond(0);
            ZonedDateTime zonedDateTimeWithSecond2 = ZonedDateTime.now().withHour(6).withMinute(0).withSecond(0);
            ZonedDateTime zonedDateTimeWithSecond3 = ZonedDateTime.now().withHour(18).withMinute(0).withSecond(0);
            ZonedDateTime zonedDateTimeWithSecond4 = ZonedDateTime.now().plusDays(1L).withHour(6).withMinute(0).withSecond(0);
            zonedDateTimeWithSecond.toEpochSecond();
            b.C0384b c0384b2 = this.f27605g;
            c0384b2.getClass();
            c0384b2.f27601a = zonedDateTimeWithSecond2.toEpochSecond();
            c0384b2.b = zonedDateTimeWithSecond3.toEpochSecond();
            zonedDateTimeWithSecond4.toEpochSecond();
        }
        return this.f27605g;
    }

    @Override // q3.InterfaceC3176a
    public final Location b() {
        String str;
        int i10 = 0;
        while (true) {
            b[] bVarArr = this.f27608j;
            if (i10 >= bVarArr.length) {
                Location location = this.d;
                StringBuilder sb2 = new StringBuilder("No location received yet. cache location is ");
                if (location != null) {
                    str = "not null form " + location.getProvider();
                } else {
                    str = "null";
                }
                sb2.append(str);
                Log.d("NormalLocationManager", sb2.toString(), new Object[0]);
                Location location2 = this.d;
                l(location2);
                return location2;
            }
            b bVar = bVarArr[i10];
            Location location3 = bVar.b ? bVar.f27611a : null;
            if (location3 != null) {
                StringBuilder sbG = f.g(i10, "get current location, it is from [", "]");
                sbG.append(bVarArr[i10].f27612c);
                Log.v("NormalLocationManager", sbG.toString());
                l(location3);
                return location3;
            }
            i10++;
        }
    }

    @Override // q3.InterfaceC3176a
    public final Location c() {
        if (this.f27603c) {
            return b();
        }
        return null;
    }

    @Override // q3.InterfaceC3176a
    public final void d(b.a aVar) {
        if (aVar != null) {
            CopyOnWriteArrayList copyOnWriteArrayList = this.f27609k;
            if (copyOnWriteArrayList.stream().anyMatch(new j(aVar, 4))) {
                return;
            }
            copyOnWriteArrayList.add(new WeakReference(aVar));
        }
    }

    @Override // q3.InterfaceC3176a
    public final Location e() {
        if (this.f27603c) {
            return this.e;
        }
        return null;
    }

    @Override // q3.InterfaceC3176a
    public final void f(boolean z4) {
        Log.d("NormalLocationManager", O.b("recordLocation ", z4), new Object[0]);
        this.f27602a.post(new B(this, z4, 3));
    }

    @Override // q3.InterfaceC3176a
    public final void g(b.a aVar) {
        if (aVar != null) {
            this.f27609k.removeIf(new C0865d(aVar, 2));
        }
    }

    public final void i(long j10, double d, double d10) {
        double d11 = (0.01720197f * ((j10 - 946728000000L) / 8.64E7f)) + 6.24006f;
        double dSin = (Math.sin(r4 * 3.0f) * 5.236000106378924E-6d) + K2.j.a(2.0f * r4, 3.4906598739326E-4d, K2.j.a(d11, 0.03341960161924362d, d11)) + 1.796593063d + 3.141592653589793d;
        double dSin2 = (Math.sin(2.0d * dSin) * (-0.0069d)) + K2.j.a(d11, 0.0053d, ((double) (Math.round(((double) (r3 - 9.0E-4f)) - r4) + 9.0E-4f)) + ((-d10) / 360.0d));
        double dAsin = Math.asin(Math.sin(0.4092797040939331d) * Math.sin(dSin));
        double d12 = 0.01745329238474369d * d;
        double dSin3 = (Math.sin(-0.10471975803375244d) - (Math.sin(dAsin) * Math.sin(d12))) / (Math.cos(dAsin) * Math.cos(d12));
        if (dSin3 >= 1.0d) {
            this.f27606h = -1L;
            this.f27607i = -1L;
        } else if (dSin3 <= -1.0d) {
            this.f27606h = -1L;
            this.f27607i = -1L;
        } else {
            double dAcos = (float) (Math.acos(dSin3) / 6.283185307179586d);
            this.f27606h = Math.round((dSin2 + dAcos) * 8.64E7d) + 946728000000L;
            this.f27607i = Math.round((dSin2 - dAcos) * 8.64E7d) + 946728000000L;
        }
    }

    public final void k() {
        Location locationJ;
        HandlerThread handlerThread = this.f27604f;
        b[] bVarArr = this.f27608j;
        if (this.b == null) {
            this.b = (LocationManager) Global.getApplication().getSystemService("location");
        }
        LocationManager locationManager = this.b;
        if (locationManager != null) {
            try {
                locationManager.requestLocationUpdates("network", 1000L, 0.0f, bVarArr[1], handlerThread.getLooper());
                this.b.requestLocationUpdates("gps", 1000L, 0.0f, bVarArr[0], handlerThread.getLooper());
                a aVar = this.f27602a;
                if (aVar.hasMessages(1)) {
                    aVar.removeMessages(1);
                }
                aVar.sendEmptyMessageDelayed(1, SilenceSkippingAudioProcessor.DEFAULT_PADDING_SILENCE_US);
            } catch (IllegalArgumentException | IllegalStateException | SecurityException e) {
                Log.i("NormalLocationManager", "fail to request location update, ignore", e);
            }
            Log.d("NormalLocationManager", "startReceivingLocationUpdates", new Object[0]);
            if (this.f27603c) {
                Location locationJ2 = j(this.e, this.d);
                if (locationJ2 == null || Math.abs(System.currentTimeMillis() - locationJ2.getTime()) >= 180000) {
                    if (this.b == null) {
                        this.b = (LocationManager) Global.getApplication().getSystemService("location");
                    }
                    LocationManager locationManager2 = this.b;
                    if (locationManager2 != null) {
                        try {
                            Location locationJ3 = j(locationManager2.getLastKnownLocation("gps"), this.b.getLastKnownLocation("network"));
                            this.e = locationJ3;
                            locationJ = j(this.d, locationJ3);
                        } catch (SecurityException e2) {
                            Log.e("NormalLocationManager", "fail to request last location update, ignore", e2);
                            locationJ = this.d;
                        }
                        if (locationJ == null || Math.abs(System.currentTimeMillis() - locationJ.getTime()) >= 180000) {
                            this.d = null;
                        } else {
                            this.d = locationJ;
                        }
                        Log.d("NormalLocationManager", "last cache location is ".concat(this.d != null ? "not null" : "null"), new Object[0]);
                    }
                }
            }
        }
    }
}
