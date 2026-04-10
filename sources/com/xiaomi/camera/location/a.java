package com.xiaomi.camera.location;

import A.C0644w3;
import A.N2;
import Eg.C0833f;
import Ib.g;
import Ib.i;
import P9.B;
import Pa.c;
import Pa.d;
import We.k;
import We.n;
import We.s;
import Xe.C;
import Xe.m;
import Xe.q;
import Xe.u;
import af.C1192i;
import android.app.Application;
import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import com.android.camera.log.Log;
import com.xiaomi.camera.location.BaiduAddress;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.l;
import rf.C3245c;
import rf.C3246d;
import w7.C3594c;

/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Application f18472a;
    public final n b;

    static {
        Ec.a.l("\uf497\uf4a1\uf4b4\uf4a5\uf4b2\uf4ad\uf4a1\uf4b2\uf4ab\uf48c\uf4af\uf4a3\uf4a1\uf4b4\uf4a9\uf4af\uf4ae\uf488\uf4a5\uf4ac\uf4b0\uf4a5\uf4b2");
    }

    public a(Application application) {
        l.f(application, B.g(-1898253120, "\uf4a1\uf4b0\uf4b0"));
        this.f18472a = application;
        this.b = Ag.a.w(new B9.a(6));
    }

    public static void a(ArrayList arrayList, String str) {
        if (str == null || str.length() == 0 || arrayList.contains(str)) {
            return;
        }
        arrayList.add(str);
    }

    public static String c(String str, String str2) {
        if (str != null && str.length() != 0 && str2 != null && str2.length() != 0) {
            return str.equals(str2) ? str : str.concat(str2);
        }
        if (str2 != null && str2.length() != 0) {
            return str2;
        }
        if (str == null || str.length() == 0) {
            return null;
        }
        return str;
    }

    public static void d(d dVar) {
        String eventKey = B.g(-1898253120, "\uf4ab\uf4a5\uf4b9\uf49f\uf4ac\uf4af\uf4a3\uf4a1\uf4b4\uf4a9\uf4af\uf4ae");
        l.f(eventKey, "eventKey");
        i iVar = new i();
        iVar.f3746a = eventKey;
        g gVar = new g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        iVar.a(new Qb.a(dVar.f7927a, dVar.b, dVar.f7928c, dVar.d));
        iVar.d();
    }

    public final List b(Location location) {
        int i10;
        int i11;
        Object objA;
        l.f(location, B.g(-1898253120, "\uf4ac\uf4af\uf4a3\uf4a1\uf4b4\uf4a9\uf4af\uf4ae"));
        double latitude = location.getLatitude();
        double longitude = location.getLongitude();
        ArrayList arrayList = new ArrayList();
        int i12 = 0;
        if (C3594c.f29867m) {
            i10 = -1898253120;
        } else {
            c cVar = (c) this.b.getValue();
            cVar.getClass();
            d dVar = (d) C0833f.c(C1192i.f10857a, new Pa.a(cVar, latitude, longitude, null));
            d(dVar);
            if (dVar.f7927a) {
                BaiduAddress baiduAddress = dVar.e;
                if (baiduAddress != null) {
                    a(arrayList, c(baiduAddress.getAddressComponent().getProvince(), baiduAddress.getAddressComponent().getCity()));
                    a(arrayList, baiduAddress.getFormattedAddressPoi());
                    a(arrayList, baiduAddress.getFormattedAddress());
                    List<BaiduAddress.Poi> pois = baiduAddress.getPois();
                    ArrayList arrayList2 = new ArrayList(m.y(pois, 10));
                    Iterator<T> it = pois.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(((BaiduAddress.Poi) it.next()).getAddr());
                    }
                    Iterator it2 = u.w0(arrayList2).iterator();
                    while (it2.hasNext()) {
                        a(arrayList, (String) it2.next());
                    }
                    i10 = -1898253120;
                    i12 = 0;
                    Log.d(B.g(-1898253120, "\uf497\uf4a1\uf4b4\uf4a5\uf4b2\uf4ad\uf4a1\uf4b2\uf4ab\uf48c\uf4af\uf4a3\uf4a1\uf4b4\uf4a9\uf4af\uf4ae\uf488\uf4a5\uf4ac\uf4b0\uf4a5\uf4b2"), C0644w3.i("getAddressListFromLocation: the size of allAddress from baidu is ", arrayList.size()), new Object[0]);
                } else {
                    i10 = -1898253120;
                    i12 = 0;
                }
            } else {
                i10 = -1898253120;
                i12 = 0;
                Log.d(B.g(-1898253120, "\uf497\uf4a1\uf4b4\uf4a5\uf4b2\uf4ad\uf4a1\uf4b2\uf4ab\uf48c\uf4af\uf4a3\uf4a1\uf4b4\uf4a9\uf4af\uf4ae\uf488\uf4a5\uf4ac\uf4b0\uf4a5\uf4b2"), B.g(-1898253120, "\uf4a7\uf4a5\uf4b4\uf481\uf4a4\uf4a4\uf4b2\uf4a5\uf4b3\uf4b3\uf48c\uf4a9\uf4b3\uf4b4\uf486\uf4b2\uf4af\uf4ad\uf48c\uf4af\uf4a3\uf4a1\uf4b4\uf4a9\uf4af\uf4ae\uf4fa\uf4e0\uf4a7\uf4a5\uf4b4\uf4e0\uf4a6\uf4b2\uf4af\uf4ad\uf4e0\uf4a2\uf4a1\uf4a9\uf4a4\uf4b5\uf4e0\uf4a6\uf4a1\uf4a9\uf4ac\uf4a5\uf4a4\uf4ee"), new Object[0]);
            }
        }
        if (arrayList.isEmpty()) {
            Log.d(B.g(i10, "\uf497\uf4a1\uf4b4\uf4a5\uf4b2\uf4ad\uf4a1\uf4b2\uf4ab\uf48c\uf4af\uf4a3\uf4a1\uf4b4\uf4a9\uf4af\uf4ae\uf488\uf4a5\uf4ac\uf4b0\uf4a5\uf4b2"), B.g(i10, "\uf4a7\uf4a5\uf4b4\uf481\uf4a4\uf4a4\uf4b2\uf4a5\uf4b3\uf4b3\uf48c\uf4a9\uf4b3\uf4b4\uf486\uf4b2\uf4af\uf4ad\uf48c\uf4af\uf4a3\uf4a1\uf4b4\uf4a9\uf4af\uf4ae\uf4fa\uf4e0\uf4b5\uf4b3\uf4a5\uf4e0\uf487\uf4a5\uf4af\uf4a3\uf4af\uf4a4\uf4a5\uf4b2"), new Object[i12]);
            try {
                i11 = 11;
            } catch (Throwable th2) {
                th = th2;
                i11 = 11;
            }
            try {
                List<Address> fromLocation = new Geocoder(this.f18472a).getFromLocation(latitude, longitude, 11);
                List<Address> list = fromLocation;
                if (list != null && !list.isEmpty()) {
                    Address address = (Address) u.U(fromLocation);
                    a(arrayList, c(address.getAdminArea(), address.getLocality()));
                    ArrayList arrayList3 = new ArrayList();
                    for (Address address2 : fromLocation) {
                        C3246d c3246d = new C3246d(i12, address2.getMaxAddressLineIndex(), 1);
                        ArrayList arrayList4 = new ArrayList(m.y(c3246d, 10));
                        Iterator<Integer> it3 = c3246d.iterator();
                        while (((C3245c) it3).f27966c) {
                            arrayList4.add(address2.getAddressLine(((C) it3).nextInt()));
                        }
                        q.H(arrayList3, arrayList4);
                    }
                    Iterator it4 = arrayList3.iterator();
                    while (it4.hasNext()) {
                        a(arrayList, (String) it4.next());
                    }
                }
                Log.d(B.g(-1898253120, "\uf497\uf4a1\uf4b4\uf4a5\uf4b2\uf4ad\uf4a1\uf4b2\uf4ab\uf48c\uf4af\uf4a3\uf4a1\uf4b4\uf4a9\uf4af\uf4ae\uf488\uf4a5\uf4ac\uf4b0\uf4a5\uf4b2"), "getAddressListFromLocation: the size of allAddress from Geocoder is " + arrayList.size(), new Object[i12]);
                objA = s.f9920a;
            } catch (Throwable th3) {
                th = th3;
                objA = We.l.a(th);
            }
            Throwable thA = k.a(objA);
            if (thA != null) {
                Log.w(B.g(-1898253120, "\uf497\uf4a1\uf4b4\uf4a5\uf4b2\uf4ad\uf4a1\uf4b2\uf4ab\uf48c\uf4af\uf4a3\uf4a1\uf4b4\uf4a9\uf4af\uf4ae\uf488\uf4a5\uf4ac\uf4b0\uf4a5\uf4b2"), N2.g("getAddressListFromLocation: get from Geocoder failed cause: ", thA.getMessage()), new Object[i12]);
            }
        } else {
            i11 = 11;
        }
        return u.o0(arrayList, i11);
    }
}
