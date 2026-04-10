package H2;

import A.A;
import A.A2;
import A.B;
import A.C0594m2;
import A.C0617r1;
import A.N2;
import A.S;
import A.r;
import A3.C0742y;
import Bg.l;
import Eg.C0833f;
import V3.InterfaceC1058a;
import We.k;
import We.s;
import Xe.u;
import af.C1192i;
import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import android.text.TextUtils;
import android.util.Pair;
import com.android.camera.R;
import com.android.camera.data.data.h;
import com.android.camera.data.data.o;
import com.android.camera.log.Log;
import com.android.camera.log.LogK;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.location.BaiduAddress;
import com.xiaomi.camera.rx.CameraSchedulers;
import f0.C2300b;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import io.reactivex.functions.Predicate;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;
import q3.b;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public final class g {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static boolean f3279j;
    public Disposable b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Disposable f3281c;
    public com.xiaomi.camera.location.a d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Location f3283g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile String f3280a = "";
    public ArrayList<String> e = new ArrayList<>(16);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashMap f3282f = new HashMap();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final a f3284h = new a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final b f3285i = new b();

    public class a implements b.a {
        public a() {
        }

        @Override // q3.b.a
        public final void a() {
        }

        @Override // q3.b.a
        public final void b(Location location) {
            Log.d("WatermarkGeocoder", "onGettingFirstLocation: location > ", new Object[0]);
            g gVar = g.this;
            gVar.getClass();
            if (!g.c(location)) {
                Log.d("WatermarkGeocoder", "onGettingFirstLocation: location is not changed", new Object[0]);
            } else {
                gVar.i(gVar.a(location));
                l.u(CameraSchedulers.sMainThreadScheduler, gVar.f3285i);
            }
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            g gVar = g.this;
            gVar.getClass();
            Iterator it = gVar.f3282f.values().iterator();
            while (it.hasNext()) {
                F2.a aVar = (F2.a) ((WeakReference) it.next()).get();
                if (aVar != null) {
                    aVar.Z6();
                }
            }
        }
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final g f3288a = new g();
    }

    public static boolean c(Location location) {
        C2300b c2300b = (C2300b) Z.a.i().v(C2300b.class);
        if (c2300b == null) {
            return true;
        }
        Pair<Float, Float> pair = c2300b.f21784i;
        if (pair == null) {
            pair = new Pair<>(Float.valueOf(0.0f), Float.valueOf(0.0f));
        }
        float fFloatValue = ((Float) pair.first).floatValue();
        float fFloatValue2 = ((Float) pair.second).floatValue();
        float latitude = location == null ? 0.0f : (float) location.getLatitude();
        float longitude = location != null ? (float) location.getLongitude() : 0.0f;
        c2300b.f21784i = new Pair<>(Float.valueOf(latitude), Float.valueOf(longitude));
        return Math.abs(fFloatValue - latitude) > 3.0E-4f || Math.abs(fFloatValue2 - longitude) > 3.0E-4f;
    }

    public final List<String> a(Location location) {
        List arrayList = new ArrayList(11);
        if (location != null) {
            LogK.i("WatermarkGeocoder", "[getDataFromGeocoder] start");
            List arrayList2 = new ArrayList(16);
            try {
                if (this.d == null) {
                    this.d = new com.xiaomi.camera.location.a(Global.getApplication());
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                arrayList2 = this.d.b(location);
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                Log.d("WatermarkGeocoder", "getDataFromGeocoder: getting location time is " + jCurrentTimeMillis2 + "ms", new Object[0]);
                if (arrayList2.isEmpty()) {
                    Log.d("WatermarkGeocoder", "getDataFromGeocoder: list empty", new Object[0]);
                    InterfaceC1058a.impl().ifPresent(new C0617r1(18));
                }
                final long j10 = (500 >= jCurrentTimeMillis2 || jCurrentTimeMillis2 >= 2500) ? 0L : 2500 - jCurrentTimeMillis2;
                InterfaceC1058a.impl().ifPresent(new Consumer() { // from class: H2.f
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        ((InterfaceC1058a) obj).Hd(false, R.string.gkj, 0L, j10, null);
                    }
                });
                if (jCurrentTimeMillis2 < 5500 && arrayList2.isEmpty()) {
                    if (jCurrentTimeMillis2 < 500) {
                        InterfaceC1058a.impl().ifPresent(new A(24));
                    }
                    InterfaceC1058a.impl().ifPresent(new B(20));
                }
            } catch (Exception e) {
                Log.w("WatermarkGeocoder", S.h(e, new StringBuilder("[getAddress] ex = ")), new Object[0]);
            }
            arrayList = arrayList2;
            LogK.i("WatermarkGeocoder", "[getDataFromGeocoder] end");
            Log.d("WatermarkGeocoder", "getLocationData: list > ", new Object[0]);
        }
        return arrayList;
    }

    public final ArrayList<String> b(final boolean z4) {
        if (this.e == null) {
            this.e = new ArrayList<>(16);
        }
        if (!h.V0()) {
            Log.d("WatermarkGeocoder", "initLocationList: not support PIWatermark ", new Object[0]);
            return this.e;
        }
        if (!f3279j) {
            final boolean zC = N3.d.c();
            q3.b.j().d(this.f3284h);
            Log.d("WatermarkGeocoder", "startLocationUpdates: ", new Object[0]);
            Scheduler schedulerNewThread = Schedulers.newThread();
            TimeUnit timeUnit = TimeUnit.SECONDS;
            Observable<Long> observableTimer = Observable.timer(1L, timeUnit, schedulerNewThread);
            Calendar calendar = Calendar.getInstance();
            int i10 = calendar.get(13);
            int i11 = calendar.get(12);
            int i12 = i10 < 31 ? 31 : 1;
            if (i10 >= 31) {
                i11++;
            }
            Calendar calendar2 = Calendar.getInstance();
            calendar2.set(12, i11);
            calendar2.set(13, i12);
            calendar2.set(14, 0);
            this.b = observableTimer.concatWith(Observable.timer((calendar2.getTimeInMillis() - calendar.getTimeInMillis()) / 1000, timeUnit, schedulerNewThread)).concatWith(Observable.interval(30L, timeUnit, schedulerNewThread)).takeWhile(new Predicate() { // from class: H2.c
                @Override // io.reactivex.functions.Predicate
                public final boolean test(Object obj) {
                    return Ti.b.o() || z4;
                }
            }).map(new Function() { // from class: H2.d
                /* JADX WARN: Removed duplicated region for block: B:19:0x004b  */
                @Override // io.reactivex.functions.Function
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object apply(Object obj) {
                    g gVar = this.f3276a;
                    boolean z7 = zC;
                    gVar.getClass();
                    boolean zC2 = false;
                    Log.d("WatermarkGeocoder", "startLocationUpdates: START", new Object[0]);
                    List<String> arrayList = new ArrayList<>();
                    if (z7) {
                        Location locationB = o.Y() ? q3.b.j().f27599a.b() : null;
                        gVar.f3283g = locationB;
                        zC2 = g.c(locationB);
                        if (locationB != null) {
                            if (zC2) {
                                arrayList = gVar.a(locationB);
                                gVar.h(locationB);
                                zC2 = true;
                            } else {
                                ArrayList<String> arrayList2 = gVar.e;
                                if ((arrayList2 == null ? true : arrayList2.isEmpty()) || TextUtils.isEmpty(gVar.f3280a)) {
                                }
                            }
                        }
                    }
                    return new Pair(Boolean.valueOf(zC2), arrayList);
                }
            }).observeOn(CameraSchedulers.sMainThreadScheduler).subscribe(new io.reactivex.functions.Consumer() { // from class: H2.e
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    Pair pair = (Pair) obj;
                    g gVar = this.f3277a;
                    gVar.getClass();
                    if (((Boolean) pair.first).booleanValue()) {
                        gVar.i((List) pair.second);
                    }
                    if (zC && gVar.f3283g != null && (!((Boolean) pair.first).booleanValue() || !((List) pair.second).isEmpty())) {
                        Log.d("WatermarkGeocoder", "startLocationUpdates: success", new Object[0]);
                        gVar.j();
                    } else {
                        Log.d("WatermarkGeocoder", "startLocationUpdates: updateUIWithFailed", new Object[0]);
                        InterfaceC1058a.impl().ifPresent(new C0617r1(18));
                        gVar.j();
                    }
                }
            }, new A2(this, 2));
            Log.d("WatermarkGeocoder", "stopLocationAddressUpdate: stop looping", new Object[0]);
            Disposable disposable = this.f3281c;
            if (disposable != null && !disposable.isDisposed()) {
                this.f3281c.dispose();
            }
            f3279j = true;
        }
        Log.d("WatermarkGeocoder", C0594m2.i(this.e, new StringBuilder("initLocationList: mLocationList.size() is ")), new Object[0]);
        return this.e;
    }

    public final void d() {
        Log.d("WatermarkGeocoder", "reStartLocationDataLoop: ", new Object[0]);
        Log.d("WatermarkGeocoder", "stopLocationDataLoop: ", new Object[0]);
        Disposable disposable = this.b;
        if (disposable != null && !disposable.isDisposed()) {
            this.b.dispose();
        }
        f3279j = false;
        b(true);
    }

    public final void e(String str, F2.a aVar) {
        Log.d("WatermarkGeocoder", "registerWatermarkStateListener: className > ".concat(str), new Object[0]);
        this.f3282f.put(str, new WeakReference(aVar));
    }

    public final void f() {
        Log.d("WatermarkGeocoder", "releasePunchIn: ", new Object[0]);
        Log.d("WatermarkGeocoder", "removeTips: ", new Object[0]);
        InterfaceC1058a.impl().ifPresent(new r(18));
        InterfaceC1058a.impl().ifPresent(new C0742y(15));
        Log.d("WatermarkGeocoder", "stopLocationDataLoop: ", new Object[0]);
        Disposable disposable = this.b;
        if (disposable != null && !disposable.isDisposed()) {
            this.b.dispose();
        }
        f3279j = false;
        q3.b.j().g(this.f3284h);
    }

    public final void g(String str) {
        Log.d("WatermarkGeocoder", "unRegisterWatermarkStateListener: className > ".concat(str), new Object[0]);
        this.f3282f.remove(str);
    }

    public final void h(Location location) {
        String subLocality;
        String adminArea;
        String locality;
        Address address;
        BaiduAddress.AddressComponent addressComponent;
        if (this.d == null) {
            this.d = new com.xiaomi.camera.location.a(Global.getApplication());
        }
        com.xiaomi.camera.location.a aVar = this.d;
        aVar.getClass();
        P9.B.g(-1898253120, "\uf4ac\uf4af\uf4a3\uf4a1\uf4b4\uf4a9\uf4af\uf4ae");
        Object objA = null;
        if (C3594c.f29867m) {
            subLocality = null;
            adminArea = null;
            locality = null;
        } else {
            Pa.c cVar = (Pa.c) aVar.b.getValue();
            double latitude = location.getLatitude();
            double longitude = location.getLongitude();
            cVar.getClass();
            Pa.d dVar = (Pa.d) C0833f.c(C1192i.f10857a, new Pa.a(cVar, latitude, longitude, null));
            com.xiaomi.camera.location.a.d(dVar);
            if (dVar.f7927a) {
                BaiduAddress baiduAddress = dVar.e;
                if (baiduAddress == null || (addressComponent = baiduAddress.getAddressComponent()) == null) {
                    subLocality = null;
                    adminArea = null;
                    locality = null;
                } else {
                    adminArea = addressComponent.getProvince();
                    locality = addressComponent.getCity();
                    subLocality = addressComponent.getDistrict();
                }
                Log.d(P9.B.g(-1898253120, "\uf497\uf4a1\uf4b4\uf4a5\uf4b2\uf4ad\uf4a1\uf4b2\uf4ab\uf48c\uf4af\uf4a3\uf4a1\uf4b4\uf4a9\uf4af\uf4ae\uf488\uf4a5\uf4ac\uf4b0\uf4a5\uf4b2"), P9.B.g(-1898253120, "\uf4a7\uf4a5\uf4b4\uf490\uf4b2\uf4af\uf4b6\uf4a9\uf4ae\uf4a3\uf4a5\uf483\uf4a9\uf4b4\uf4b9\uf484\uf4a9\uf4b3\uf4b4\uf4b2\uf4a9\uf4a3\uf4b4\uf4fa\uf4e0\uf4a7\uf4a5\uf4b4\uf4e0\uf4a6\uf4b2\uf4af\uf4ad\uf4e0\uf4a2\uf4a1\uf4a9\uf4a4\uf4b5\uf4e0\uf4b3\uf4b5\uf4a3\uf4a3\uf4a5\uf4b3\uf4b3\uf4ee"), new Object[0]);
            } else {
                Log.d(P9.B.g(-1898253120, "\uf497\uf4a1\uf4b4\uf4a5\uf4b2\uf4ad\uf4a1\uf4b2\uf4ab\uf48c\uf4af\uf4a3\uf4a1\uf4b4\uf4a9\uf4af\uf4ae\uf488\uf4a5\uf4ac\uf4b0\uf4a5\uf4b2"), P9.B.g(-1898253120, "\uf4a7\uf4a5\uf4b4\uf490\uf4b2\uf4af\uf4b6\uf4a9\uf4ae\uf4a3\uf4a5\uf483\uf4a9\uf4b4\uf4b9\uf484\uf4a9\uf4b3\uf4b4\uf4b2\uf4a9\uf4a3\uf4b4\uf4fa\uf4e0\uf4a7\uf4a5\uf4b4\uf4e0\uf4a6\uf4b2\uf4af\uf4ad\uf4e0\uf4a2\uf4a1\uf4a9\uf4a4\uf4b5\uf4e0\uf4a6\uf4a1\uf4a9\uf4ac\uf4a5\uf4a4\uf4ee"), new Object[0]);
                subLocality = null;
                adminArea = null;
                locality = null;
            }
        }
        if ((adminArea == null || adminArea.length() == 0) && (locality == null || locality.length() == 0)) {
            Log.d(P9.B.g(-1898253120, "\uf497\uf4a1\uf4b4\uf4a5\uf4b2\uf4ad\uf4a1\uf4b2\uf4ab\uf48c\uf4af\uf4a3\uf4a1\uf4b4\uf4a9\uf4af\uf4ae\uf488\uf4a5\uf4ac\uf4b0\uf4a5\uf4b2"), P9.B.g(-1898253120, "\uf4a7\uf4a5\uf4b4\uf490\uf4b2\uf4af\uf4b6\uf4a9\uf4ae\uf4a3\uf4a5\uf483\uf4a9\uf4b4\uf4b9\uf484\uf4a9\uf4b3\uf4b4\uf4b2\uf4a9\uf4a3\uf4b4\uf4fa\uf4e0\uf4b3\uf4b4\uf4a1\uf4b2\uf4b4\uf4e0\uf4a7\uf4a5\uf4b4\uf4e0\uf4a6\uf4b2\uf4af\uf4ad\uf4e0\uf487\uf4a5\uf4af\uf4a3\uf4af\uf4a4\uf4a5\uf4b2\uf4ee"), new Object[0]);
            try {
                List<Address> fromLocation = new Geocoder(aVar.f18472a).getFromLocation(location.getLatitude(), location.getLongitude(), 1);
                if (fromLocation != null && (address = (Address) u.W(fromLocation)) != null) {
                    adminArea = address.getAdminArea();
                    locality = address.getLocality();
                    subLocality = address.getSubLocality();
                    objA = s.f9920a;
                }
            } catch (Throwable th2) {
                objA = We.l.a(th2);
            }
            Throwable thA = k.a(objA);
            if (thA != null) {
                Log.w(P9.B.g(-1898253120, "\uf497\uf4a1\uf4b4\uf4a5\uf4b2\uf4ad\uf4a1\uf4b2\uf4ab\uf48c\uf4af\uf4a3\uf4a1\uf4b4\uf4a9\uf4af\uf4ae\uf488\uf4a5\uf4ac\uf4b0\uf4a5\uf4b2"), N2.g("getProvinceCityDistrict: get from Geocoder failed cause: ", thA.getMessage()), new Object[0]);
            }
        }
        String strC = com.xiaomi.camera.location.a.c(adminArea, locality);
        if (strC == null) {
            strC = P9.B.g(-1898253120, "");
        }
        if (subLocality == null) {
            subLocality = P9.B.g(-1898253120, "");
        }
        this.f3280a = androidx.concurrent.futures.a.g(strC, subLocality);
        Log.d("WatermarkGeocoder", "updateLocationAddress: set mLocationAddress to " + this.f3280a, new Object[0]);
    }

    public final void i(List<String> list) {
        Log.d("WatermarkGeocoder", "updateLocationList: isLocationListChanged", new Object[0]);
        ArrayList<String> arrayList = this.e;
        if (arrayList != null) {
            arrayList.clear();
            this.e = null;
        }
        if (list == null || list.isEmpty()) {
            return;
        }
        if (this.e == null) {
            this.e = new ArrayList<>(16);
        }
        this.e.addAll(list);
        Log.d("WatermarkGeocoder", "removeTips: ", new Object[0]);
        InterfaceC1058a.impl().ifPresent(new r(18));
    }

    public final void j() {
        Log.d("WatermarkGeocoder", "updatePIByLocationChanged: ", new Object[0]);
        Iterator it = this.f3282f.values().iterator();
        while (it.hasNext()) {
            F2.a aVar = (F2.a) ((WeakReference) it.next()).get();
            if (aVar != null) {
                aVar.Z6();
            }
        }
    }
}
