package H;

import A.C0534a2;
import A.C0587l0;
import A.C0617r1;
import A.E;
import A.G;
import A.G0;
import A.S;
import A.r;
import A3.C0668c;
import A3.C0690h1;
import A3.H2;
import V3.InterfaceC1058a;
import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import android.text.TextUtils;
import com.android.camera.R;
import com.android.camera.log.Log;
import com.android.camera.log.LogK;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.rx.CameraSchedulers;
import e0.q;
import f0.C2300b;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.function.Consumer;
import q3.b;

/* JADX INFO: loaded from: classes.dex */
public final class d {
    public static final ArrayList<String> d = new ArrayList<>(16);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Geocoder f3217a = new Geocoder(Global.getApplication(), Locale.getDefault());
    public final a b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f3218c = new b();

    public class a implements b.a {
        public a() {
        }

        @Override // q3.b.a
        public final void a() {
        }

        @Override // q3.b.a
        public final void b(Location location) {
            Log.d("GeocoderManager", "in LocationReceivedListener", new Object[0]);
            InterfaceC1058a.impl().ifPresent(new r(17));
            d.this.a(location);
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            synchronized (this) {
                try {
                    Location locationB = q3.b.j().f27599a.b();
                    if (locationB != null) {
                        d.this.a(locationB);
                    } else if (N3.d.c()) {
                        InterfaceC1058a.impl().ifPresent(new C0617r1(16));
                        q3.b.j().d(d.this.b);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f3221a = new d();
    }

    public final void a(Location location) {
        Geocoder geocoder = this.f3217a;
        LogK.i("GeocoderManager", "[getDataFromGeocoder] start");
        ArrayList arrayList = new ArrayList(16);
        try {
            InterfaceC1058a.impl().ifPresent(new G(20));
            long jCurrentTimeMillis = System.currentTimeMillis();
            List<Address> fromLocation = geocoder.getFromLocation(location.getLatitude(), location.getLongitude(), 10);
            final long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            Log.d("GeocoderManager", "getDataFromGeocoder: getting location time is " + jCurrentTimeMillis2 + "ms", new Object[0]);
            if (fromLocation == null || fromLocation.isEmpty()) {
                Log.d("GeocoderManager", "getDataFromGeocoder: list empty, retry", new Object[0]);
                fromLocation = geocoder.getFromLocation(location.getLatitude(), location.getLongitude(), 10);
                jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                Log.d("GeocoderManager", "getDataFromGeocoder: getting location retry, time is " + jCurrentTimeMillis2 + "ms", new Object[0]);
            }
            if (500 >= jCurrentTimeMillis2 || jCurrentTimeMillis2 >= 2500) {
                InterfaceC1058a.impl().ifPresent(new C0668c(19));
            } else {
                InterfaceC1058a.impl().ifPresent(new Consumer() { // from class: H.c
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        ((InterfaceC1058a) obj).Hd(false, R.string.f03, 0L, 2500 - jCurrentTimeMillis2, null);
                    }
                });
            }
            if (jCurrentTimeMillis2 < 5500 && (fromLocation == null || fromLocation.isEmpty())) {
                if (jCurrentTimeMillis2 < 500) {
                    InterfaceC1058a.impl().ifPresent(new G0(16));
                }
                InterfaceC1058a.impl().ifPresent(new C0587l0(17));
            }
            if (fromLocation != null && !fromLocation.isEmpty()) {
                Address address = fromLocation.get(0);
                String adminArea = address.getAdminArea();
                String locality = address.getLocality();
                if (TextUtils.isEmpty(adminArea) || TextUtils.isEmpty(locality)) {
                    if (!TextUtils.isEmpty(locality)) {
                        adminArea = locality;
                    } else if (TextUtils.isEmpty(adminArea)) {
                        adminArea = null;
                    }
                } else if (!TextUtils.equals(adminArea, locality)) {
                    adminArea = adminArea + locality;
                }
                arrayList.add(adminArea);
                for (Address address2 : fromLocation) {
                    for (int i10 = 0; i10 <= address2.getMaxAddressLineIndex(); i10++) {
                        String addressLine = address2.getAddressLine(i10);
                        if (!TextUtils.isEmpty(addressLine) && !arrayList.contains(addressLine)) {
                            arrayList.add(addressLine);
                        }
                    }
                }
            }
        } catch (Exception e) {
            Log.w("GeocoderManager", S.h(e, new StringBuilder("[getAddress] ex = ")), new Object[0]);
        }
        LogK.i("GeocoderManager", "[getDataFromGeocoder] end");
        ArrayList<String> arrayList2 = d;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        m mVarJ = ((C2300b) Z.a.i().v(C2300b.class)).j();
        if (mVarJ != null) {
            InterfaceC1058a.impl().ifPresent(new C0690h1(mVarJ, 2));
        }
    }

    public final String b(int i10, int i11, String str) {
        String strL = Z.a.f().l(str, "");
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jAbs = Math.abs(jCurrentTimeMillis - Z.a.f().j("timer", 0L));
        ArrayList<String> arrayList = d;
        if (jAbs > 180000 || arrayList.isEmpty()) {
            q qVarF = Z.a.f();
            qVarF.f();
            qVarF.p(jCurrentTimeMillis, "timer");
            qVarF.b();
            arrayList.clear();
            InterfaceC1058a.impl().ifPresent(new C0534a2(17));
            Bg.l.u(CameraSchedulers.sCameraWorkScheduler, this.f3218c);
        } else {
            InterfaceC1058a.impl().ifPresent(new E(18));
            Log.d("GeocoderManager", "In 3 min do not fresh the location list", new Object[0]);
        }
        if (arrayList == null || arrayList.isEmpty()) {
            return strL;
        }
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            if (TextUtils.equals(arrayList.get(i12), strL)) {
                return strL;
            }
        }
        if (i10 < 0 || i10 >= arrayList.size()) {
            return (String) H2.f(1, arrayList);
        }
        while (i10 >= 0 && i10 < arrayList.size()) {
            String str2 = arrayList.get(i10);
            if (!TextUtils.isEmpty(str2)) {
                return str2;
            }
            i10 += i11;
        }
        return strL;
    }
}
