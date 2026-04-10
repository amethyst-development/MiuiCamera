package b0;

import A.C0644w3;
import P5.C0996g;
import P5.C0998h;
import androidx.exifinterface.media.ExifInterface;
import com.android.camera.BatteryDetector;
import com.android.camera.ThermalDetector;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import j6.C2797b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import s0.C3294f;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes.dex */
public final class D extends com.android.camera.data.data.c implements com.android.camera.data.data.q, com.android.camera.data.data.k, com.android.camera.data.data.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f11180a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f11181c;
    public boolean d;
    public boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f11182f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f11183g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f11184h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public C0996g f11185i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f11186j;

    public D(W0 w02) {
        super(w02);
        this.f11186j = SessionDescription.SUPPORTED_SDP_VERSION;
        this.mItems = new ArrayList();
        h(this.mItems);
    }

    @JacocoIgnore(ignore = false, key = "isSupportFlashScreenHalo", type = 0)
    public static boolean A(int i10, int i11) {
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        if (!c3593b.e.p3()) {
            return false;
        }
        if (i11 != 1 && !com.android.camera.data.data.h.o0()) {
            return false;
        }
        if (i10 != 162) {
            if (i10 != 163 && i10 != 171 && i10 != 173 && i10 != 175 && i10 != 203 && i10 != 205 && i10 != 224 && i10 != 228) {
                if (i10 != 183) {
                    if (i10 != 184) {
                        return false;
                    }
                }
            }
            return true;
        }
        return c3593b.e.L4();
    }

    public static void i(ArrayList arrayList) {
        c4.j jVar = c4.i.f11670a;
        int iA0 = jVar.a0(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
        com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
        dVar.d = -1;
        dVar.f12797i = -1;
        dVar.f12798j = -1;
        dVar.f12799k = -1;
        dVar.f12814z = 0;
        dVar.f12804p = IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE;
        dVar.f12793c = iA0;
        dVar.e = iA0;
        dVar.f12794f = iA0;
        dVar.f12795g = jVar.j(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
        dVar.f12799k = O9.f.pref_camera_flashmode_entry_on;
        dVar.f12791A = true;
        arrayList.add(dVar);
        Log.d("ComponentConfigFlash", "add flash on", new Object[0]);
    }

    @JacocoIgnore(ignore = false, key = "isSupportFlashScreenHalo", type = 0)
    public static void j(ArrayList arrayList) {
        c4.j jVar = c4.i.f11670a;
        int iX = jVar.x("104");
        com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
        dVar.d = -1;
        dVar.f12797i = -1;
        dVar.f12798j = -1;
        dVar.f12799k = -1;
        dVar.f12814z = 0;
        dVar.f12804p = "104";
        dVar.f12793c = iX;
        dVar.e = iX;
        dVar.f12794f = iX;
        dVar.f12795g = jVar.u("104");
        dVar.f12799k = O9.f.pref_camera_flashmode_entry_torch;
        dVar.f12791A = true;
        arrayList.add(dVar);
        Log.d("ComponentConfigFlash", "add flash screen halo", new Object[0]);
    }

    @JacocoIgnore(ignore = false, key = "!isSupportFlashScreenHalo", type = 0)
    public static void k(ArrayList arrayList) {
        c4.j jVar = c4.i.f11670a;
        int iX = jVar.x("104");
        com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
        dVar.d = -1;
        dVar.f12797i = -1;
        dVar.f12798j = -1;
        dVar.f12799k = -1;
        dVar.f12814z = 0;
        dVar.f12804p = "101";
        dVar.f12793c = iX;
        dVar.e = iX;
        dVar.f12794f = iX;
        dVar.f12795g = jVar.u("104");
        dVar.f12799k = O9.f.pref_camera_flashmode_entry_on;
        dVar.f12791A = true;
        arrayList.add(dVar);
        Log.d("ComponentConfigFlash", "add flash screen light", new Object[0]);
    }

    public static int p() {
        return (Z.a.f().K() || com.android.camera.data.data.h.o0()) ? c4.i.f11670a.x(SessionDescription.SUPPORTED_SDP_VERSION) : c4.i.f11670a.a0(SessionDescription.SUPPORTED_SDP_VERSION);
    }

    @JacocoIgnore(ignore = false, key = "isSupportFlashScreenHalo", type = 0)
    public static String t(int i10) {
        if (i10 != 162 && i10 != 183 && i10 != 190 && i10 != 205) {
            if (i10 == 172) {
                boolean z4 = C3593b.f29847h;
                C3593b.C0436b.f29857a.b1(Z.a.f().z());
            } else if (i10 != 173) {
                return null;
            }
        }
        return C0644w3.i("pref_camera_flashmode_screen_halo_", i10);
    }

    public static boolean x() {
        boolean z4 = BatteryDetector.f12065j;
        BatteryDetector batteryDetector = BatteryDetector.a.f12072a;
        if (batteryDetector.f12071i != 1 || Z.a.f().K()) {
            return batteryDetector.f12068f <= 5 && C2797b.f23001q && !Z.a.f().K() && !C3294f.t();
        }
        return true;
    }

    @JacocoIgnore(ignore = false, key = "isSupportCarPanningCapture", type = 2)
    public final boolean B(int i10, boolean z4) {
        Iterator<com.android.camera.data.data.d> it = this.mItems.iterator();
        while (true) {
            boolean z7 = true;
            if (!it.hasNext()) {
                break;
            }
            com.android.camera.data.data.d next = it.next();
            if (!z4 || (!ExifInterface.GPS_MEASUREMENT_3D.equals(next.f12804p) && !IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(next.f12804p))) {
                z7 = false;
            }
            next.f12807s = z7;
        }
        if (!z4) {
            return false;
        }
        String persistValue = getPersistValue(i10);
        String str = SessionDescription.SUPPORTED_SDP_VERSION;
        if (SessionDescription.SUPPORTED_SDP_VERSION.equals(persistValue) || ExifInterface.GPS_MEASUREMENT_2D.equals(persistValue)) {
            return false;
        }
        if (!ExifInterface.GPS_MEASUREMENT_3D.equals(persistValue) && !IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(persistValue)) {
            str = null;
        }
        if (str == null) {
            return false;
        }
        setComponentValue(i10, str);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x010e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x010f A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean C(int i10, String str) {
        byte b;
        if (!C0998h.Q1(F3.f.T().P()) && (!C0998h.h3(F3.f.T().P()) || i10 != 162)) {
            String persistValue = getPersistValue(i10);
            int iHashCode = str.hashCode();
            if (iHashCode == -1039745817) {
                if (str.equals("normal")) {
                    b = 2;
                }
                String str2 = SessionDescription.SUPPORTED_SDP_VERSION;
                if (b == 0) {
                }
            } else if (iHashCode == 3551) {
                if (str.equals("on")) {
                    b = 1;
                }
                String str22 = SessionDescription.SUPPORTED_SDP_VERSION;
                if (b == 0) {
                }
            } else if (iHashCode != 109935) {
                b = (iHashCode == 3005871 && str.equals(TtmlNode.TEXT_EMPHASIS_AUTO)) ? (byte) 0 : (byte) -1;
                String str222 = SessionDescription.SUPPORTED_SDP_VERSION;
                if (b == 0) {
                    if ((b != 1 && b != 2) || SessionDescription.SUPPORTED_SDP_VERSION.equals(persistValue) || "104".equals(persistValue)) {
                        str222 = null;
                    }
                    if (str222 != null && !persistValue.equals(str222)) {
                        setComponentValue(i10, str222);
                        return isEmpty();
                    }
                } else if (IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(persistValue)) {
                    if ((C3593b.C0436b.f29857a.e.R5() & 1) != 0) {
                        str222 = ExifInterface.GPS_MEASUREMENT_3D;
                    }
                    if (str222 != null) {
                        setComponentValue(i10, str222);
                        if (isEmpty()) {
                        }
                    }
                } else {
                    if (ExifInterface.GPS_MEASUREMENT_2D.equals(persistValue) || "106".equals(persistValue)) {
                        if ((C3593b.C0436b.f29857a.e.R5() & 1) != 0 && (!C3593b.G() || !Q1.e.c().d())) {
                            if (this.mItems != null && this.mItems.size() > 1) {
                                str222 = this.mItems.get(1).f12804p;
                            }
                        }
                    } else if ("101".equals(persistValue)) {
                        str222 = "103";
                    } else if (!"108".equals(persistValue) && !"107".equals(persistValue)) {
                    }
                    if (str222 != null) {
                    }
                }
            } else {
                if (str.equals("off")) {
                    b = 3;
                }
                String str2222 = SessionDescription.SUPPORTED_SDP_VERSION;
                if (b == 0) {
                }
            }
        }
        return false;
    }

    public final boolean D(int i10) {
        L l8 = (L) Z.a.a().v(L.class);
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.e.W0() != 4) {
            return false;
        }
        if (l8 != null && !l8.isSwitchOn(i10)) {
            return false;
        }
        String persistValue = getPersistValue(i10);
        String str = SessionDescription.SUPPORTED_SDP_VERSION;
        if (SessionDescription.SUPPORTED_SDP_VERSION.equals(persistValue)) {
            return false;
        }
        if (!IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(persistValue) && !ExifInterface.GPS_MEASUREMENT_2D.equals(persistValue) && !ExifInterface.GPS_MEASUREMENT_3D.equals(persistValue)) {
            str = null;
        }
        if (str == null) {
            return false;
        }
        setComponentValue(i10, str);
        return true;
    }

    public final void E(int i10) {
        if (i10 != 167) {
            return;
        }
        A0 a02 = (A0) Z.a.a().v(A0.class);
        int i11 = this.mCurrentMode;
        a02.o(i11, a02.getComponentValue(i11));
        boolean z4 = C3593b.f29847h;
        if (!C3593b.C0436b.f29857a.e.h7()) {
            for (com.android.camera.data.data.d dVar : this.mItems) {
                dVar.f12807s = Long.parseLong(a02.getComponentValue(i10)) > 166700000 && (ExifInterface.GPS_MEASUREMENT_3D.equals(dVar.f12804p) || IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(dVar.f12804p));
            }
            return;
        }
        F0 f02 = (F0) Z.a.a().v(F0.class);
        int i12 = this.mCurrentMode;
        f02.h(i12, f02.getComponentValue(i12));
        boolean z7 = (f02.e && a02.e) ? false : true;
        for (com.android.camera.data.data.d dVar2 : this.mItems) {
            dVar2.f12807s = z7 && (ExifInterface.GPS_MEASUREMENT_3D.equals(dVar2.f12804p) || IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(dVar2.f12804p));
        }
    }

    public final void F(T9.a aVar, String str) {
        if (str != null) {
            String strL = this.mParentDataItem.l(str, SessionDescription.SUPPORTED_SDP_VERSION);
            if (strL.equals(ExifInterface.GPS_MEASUREMENT_3D) || strL.equals("103") || strL.equals("105")) {
                return;
            }
            aVar.r(str);
        }
    }

    public final boolean G() {
        return !isEmpty();
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0159 A[FALL_THROUGH] */
    /* JADX WARN: Removed duplicated region for block: B:102:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x02ed  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x014b  */
    /*  JADX ERROR: UnsupportedOperationException in pass: RegionMakerVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Collections.java:1068)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker$1.leaveRegion(SwitchRegionMaker.java:390)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:70)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:23)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaksForCase(SwitchRegionMaker.java:370)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaks(SwitchRegionMaker.java:85)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.leaveRegion(PostProcessRegions.java:33)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:70)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1093)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1093)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1093)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1093)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1093)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1093)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1093)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1093)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1093)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1093)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:19)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.process(PostProcessRegions.java:23)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:31)
        */
    @Override // com.android.camera.data.data.p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(com.android.camera.data.data.t r19) {
        /*
            r18 = this;
            r0 = r18
            r2 = r19
            com.android.camera.data.data.t r2 = (com.android.camera.data.data.t) r2
            int r3 = r2.f12821a
            int r4 = r2.b
            P5.g r5 = r2.f12822c
            int r2 = r2.e
            r0.mCurrentMode = r3
            b0.W0 r6 = Z.a.a()
            java.lang.Class<b0.V> r7 = b0.V.class
            java.lang.Object r6 = r6.v(r7)
            b0.V r6 = (b0.V) r6
            boolean r6 = r6.l(r3)
            r0.f11182f = r6
            r0.f11185i = r5
            boolean r6 = A(r3, r4)
            r0.f11183g = r6
            boolean r5 = P5.C0998h.g1(r5)
            r0.f11181c = r5
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            boolean r6 = com.android.camera.data.data.h.o0()
            P5.g r7 = r0.f11185i
            boolean r7 = P5.C0998h.R0(r7)
            r8 = 1
            if (r7 == 0) goto L46
            if (r6 != 0) goto L46
            r7 = r8
            goto L47
        L46:
            r7 = 0
        L47:
            r0.b = r7
            boolean r7 = w7.C3593b.f29847h
            w7.b r7 = w7.C3593b.C0436b.f29857a
            r7.s0()
            r10 = 172(0xac, float:2.41E-43)
            r11 = 169(0xa9, float:2.37E-43)
            if (r3 == r11) goto L5a
            if (r3 == r10) goto L5a
            r12 = r8
            goto L5b
        L5a:
            r12 = 0
        L5b:
            r13 = 163(0xa3, float:2.28E-43)
            r14 = 224(0xe0, float:3.14E-43)
            r15 = 205(0xcd, float:2.87E-43)
            r1 = 190(0xbe, float:2.66E-43)
            r10 = 203(0xcb, float:2.84E-43)
            r9 = 162(0xa2, float:2.27E-43)
            if (r4 != r8) goto L8b
            P5.g r8 = r0.f11185i
            boolean r8 = P5.C0998h.S1(r8)
            if (r8 != 0) goto L72
            goto L8b
        L72:
            if (r3 == r9) goto L8f
            if (r3 == r13) goto L8f
            if (r3 == r11) goto L8f
            if (r3 == r1) goto L8f
            if (r3 == r10) goto L8f
            if (r3 == r15) goto L8f
            if (r3 == r14) goto L8f
            r8 = 183(0xb7, float:2.56E-43)
            if (r3 == r8) goto L8f
            r8 = 184(0xb8, float:2.58E-43)
            if (r3 == r8) goto L8f
            switch(r3) {
                case 171: goto L8f;
                case 172: goto L8f;
                case 173: goto L8f;
                default: goto L8b;
            }
        L8b:
            r8 = 1
            r16 = 0
            goto L92
        L8f:
            r8 = 1
            r16 = 1
        L92:
            if (r4 != r8) goto L96
            r8 = 1
            goto L97
        L96:
            r8 = 0
        L97:
            boolean r1 = r0.f11183g
            java.lang.String r15 = "105"
            if (r1 == 0) goto L9f
            r13 = r15
            goto La3
        L9f:
            java.lang.String r17 = "103"
            r13 = r17
        La3:
            java.lang.String r10 = "0"
            r0.f11186j = r10
            r14 = 191(0xbf, float:2.68E-43)
            if (r3 == r9) goto L151
            r9 = 166(0xa6, float:2.33E-43)
            if (r3 == r9) goto L14b
            if (r3 == r11) goto L131
            r9 = 176(0xb0, float:2.47E-43)
            if (r3 == r9) goto L131
            r9 = 182(0xb6, float:2.55E-43)
            if (r3 == r9) goto L131
            if (r3 == r14) goto L10e
            r9 = 217(0xd9, float:3.04E-43)
            if (r3 == r9) goto L14b
            r9 = 220(0xdc, float:3.08E-43)
            if (r3 == r9) goto L2fd
            r9 = 224(0xe0, float:3.14E-43)
            if (r3 == r9) goto Leb
            r9 = 203(0xcb, float:2.84E-43)
            if (r3 == r9) goto Le5
            r9 = 204(0xcc, float:2.86E-43)
            if (r3 == r9) goto Le0
            switch(r3) {
                case 171: goto Lda;
                case 172: goto L131;
                case 173: goto L14b;
                default: goto Ld2;
            }
        Ld2:
            switch(r3) {
                case 185: goto L14b;
                case 186: goto L131;
                case 187: goto L14b;
                case 188: goto L2fd;
                case 189: goto L14b;
                default: goto Ld5;
            }
        Ld5:
            switch(r3) {
                case 207: goto L14b;
                case 208: goto L14b;
                case 209: goto L14b;
                case 210: goto L14b;
                case 211: goto L14b;
                case 212: goto L14b;
                case 213: goto L14b;
                case 214: goto L14b;
                default: goto Ld8;
            }
        Ld8:
            goto L159
        Lda:
            boolean r1 = r0.f11181c
            if (r1 == 0) goto L14b
            goto L159
        Le0:
            r7.n0()
            goto L159
        Le5:
            if (r8 == 0) goto L159
            if (r1 != 0) goto L159
            goto L2fd
        Leb:
            if (r1 != 0) goto Lf1
            boolean r1 = r0.b
            if (r1 == 0) goto Lf4
        Lf1:
            r0.h(r5)
        Lf4:
            boolean r1 = r0.f11183g
            if (r1 == 0) goto Lfe
            r0.g(r5, r13)
            j(r5)
        Lfe:
            boolean r1 = r0.b
            if (r1 == 0) goto L2fd
            if (r16 == 0) goto L109
            r0.l(r5)
            goto L2fd
        L109:
            r0.m(r5)
            goto L2fd
        L10e:
            b0.W0 r1 = Z.a.a()
            java.lang.Class<b0.H> r4 = b0.H.class
            java.lang.Object r1 = r1.v(r4)
            b0.H r1 = (b0.H) r1
            r4 = 0
            java.lang.String r6 = java.lang.String.valueOf(r4)
            java.util.List r8 = r1.getItems()
            boolean r1 = r1.isContain(r6, r8, r4)
            if (r1 == 0) goto L2fd
            r0.h(r5)
            i(r5)
            goto L2fd
        L131:
            boolean r1 = r0.b
            if (r1 == 0) goto L159
            if (r12 == 0) goto L13c
            r1 = 1
            if (r4 != r1) goto L13c
            goto L2fd
        L13c:
            r0.h(r5)
            if (r16 == 0) goto L146
            r0.l(r5)
            goto L2fd
        L146:
            r0.m(r5)
            goto L2fd
        L14b:
            if (r4 != 0) goto L159
            if (r6 != 0) goto L159
            goto L2fd
        L151:
            boolean r1 = com.android.camera.data.data.v.T()
            if (r1 == 0) goto L159
            goto L2fd
        L159:
            boolean r1 = r0.b
            r9 = 171(0xab, float:2.4E-43)
            if (r1 != 0) goto L1ff
            r1 = 1
            if (r4 != r1) goto L1ea
            r1 = 162(0xa2, float:2.27E-43)
            if (r3 == r1) goto L1e0
            r1 = 173(0xad, float:2.42E-43)
            r4 = 163(0xa3, float:2.28E-43)
            if (r3 == r4) goto L1a2
            if (r3 == r9) goto L1a2
            if (r3 == r1) goto L1a2
            r4 = 175(0xaf, float:2.45E-43)
            if (r3 == r4) goto L1a2
            r4 = 203(0xcb, float:2.84E-43)
            if (r3 == r4) goto L19b
            r4 = 205(0xcd, float:2.87E-43)
            if (r3 == r4) goto L1a2
            r4 = 228(0xe4, float:3.2E-43)
            if (r3 == r4) goto L1a2
            r4 = 183(0xb7, float:2.56E-43)
            if (r3 == r4) goto L1e0
            r1 = 184(0xb8, float:2.58E-43)
            if (r3 == r1) goto L189
            goto L1ea
        L189:
            r0.h(r5)
            boolean r1 = r0.f11183g
            if (r1 == 0) goto L197
            r0.g(r5, r13)
            j(r5)
            goto L1ea
        L197:
            k(r5)
            goto L1ea
        L19b:
            r0.h(r5)
            j(r5)
            goto L1ea
        L1a2:
            if (r3 != r1) goto L1ae
            炤炨炪烩炪炮烩炣炢炱炮炤炢烩炤炨炪炪炨炩烩炄炨炪炪炨炩 r1 = r7.e
            boolean r1 = r1.V6()
            if (r1 != 0) goto L1ae
            goto L2fd
        L1ae:
            r0.h(r5)
            r0.g(r5, r13)
            boolean r1 = r0.f11183g
            if (r1 == 0) goto L1bc
            j(r5)
            goto L1bf
        L1bc:
            k(r5)
        L1bf:
            炤炨炪烩炪炮烩炣炢炱炮炤炢烩炤炨炪炪炨炩烩炄炨炪炪炨炩 r1 = r7.e
            boolean r1 = r1.r6()
            if (r1 == 0) goto L1ea
            java.lang.String r1 = "ro.miui.region"
            java.lang.String r4 = "CN"
            java.lang.String r1 = Wb.f.b(r1, r4)
            java.lang.String r4 = "IN"
            boolean r1 = r1.endsWith(r4)
            if (r1 == 0) goto L1ea
            r1 = 163(0xa3, float:2.28E-43)
            if (r3 == r1) goto L1dd
            if (r3 != r9) goto L1ea
        L1dd:
            r0.f11186j = r13
            goto L1ea
        L1e0:
            boolean r1 = r0.f11183g
            if (r1 == 0) goto L1ea
            r0.h(r5)
            j(r5)
        L1ea:
            if (r6 == 0) goto L2fd
            boolean r1 = r0.f11183g
            if (r1 == 0) goto L2fd
            r0.h(r5)
            r1 = 162(0xa2, float:2.27E-43)
            if (r3 == r1) goto L1fa
            r0.g(r5, r15)
        L1fa:
            j(r5)
            goto L2fd
        L1ff:
            r0.h(r5)
            boolean r1 = r0.f11183g
            if (r1 == 0) goto L208
            r4 = r15
            goto L20a
        L208:
            java.lang.String r4 = "3"
        L20a:
            r6 = 161(0xa1, float:2.26E-43)
            if (r3 == r6) goto L2ed
            r6 = 162(0xa2, float:2.27E-43)
            if (r3 == r6) goto L2ed
            r6 = 164(0xa4, float:2.3E-43)
            if (r3 == r6) goto L2ed
            if (r3 == r11) goto L2ed
            r6 = 219(0xdb, float:3.07E-43)
            if (r3 == r6) goto L2ed
            r6 = 227(0xe3, float:3.18E-43)
            if (r3 == r6) goto L2ed
            if (r3 == r9) goto L29d
            r6 = 172(0xac, float:2.41E-43)
            if (r3 == r6) goto L2ed
            r6 = 179(0xb3, float:2.51E-43)
            if (r3 == r6) goto L2ed
            r6 = 180(0xb4, float:2.52E-43)
            if (r3 == r6) goto L2ed
            r6 = 183(0xb7, float:2.56E-43)
            if (r3 == r6) goto L2ed
            r6 = 184(0xb8, float:2.58E-43)
            if (r3 == r6) goto L26c
            r6 = 190(0xbe, float:2.66E-43)
            if (r3 == r6) goto L2ed
            if (r3 == r14) goto L267
            r6 = 203(0xcb, float:2.84E-43)
            if (r3 == r6) goto L245
            r6 = 204(0xcc, float:2.86E-43)
            if (r3 == r6) goto L2ed
            goto L2a2
        L245:
            if (r8 == 0) goto L262
            炤炨炪烩炪炮烩炣炢炱炮炤炢烩炤炨炪炪炨炩烩炄炨炪炪炨炩 r1 = r7.e
            boolean r1 = r1.t3()
            if (r1 == 0) goto L262
            boolean r1 = r0.f11183g
            if (r1 == 0) goto L256
            j(r5)
        L256:
            if (r16 == 0) goto L25d
            r0.l(r5)
            goto L2fd
        L25d:
            r0.m(r5)
            goto L2fd
        L262:
            r0.m(r5)
            goto L2fd
        L267:
            i(r5)
            goto L2fd
        L26c:
            if (r8 != 0) goto L279
            炤炨炪烩炪炮烩炣炢炱炮炤炢烩炤炨炪炪炨炩烩炄炨炪炪炨炩 r1 = r7.e
            boolean r1 = r1.h7()
            if (r1 != 0) goto L279
            i(r5)
        L279:
            if (r8 == 0) goto L299
            炤炨炪烩炪炮烩炣炢炱炮炤炢烩炤炨炪炪炨炩烩炄炨炪炪炨炩 r1 = r7.e
            boolean r1 = r1.t3()
            if (r1 == 0) goto L299
            boolean r1 = r0.f11183g
            if (r1 == 0) goto L28d
            r0.g(r5, r4)
            j(r5)
        L28d:
            if (r16 == 0) goto L294
            r0.l(r5)
            goto L2fd
        L294:
            r0.m(r5)
            goto L2fd
        L299:
            r0.m(r5)
            goto L2fd
        L29d:
            boolean r1 = r0.f11181c
            if (r1 != 0) goto L2a2
            goto L2fd
        L2a2:
            P5.g r1 = r0.f11185i
            boolean r1 = P5.C0998h.e1(r1)
            if (r1 != 0) goto L2b7
            Q1.e r1 = Q1.e.c()
            boolean r1 = r1.d()
            if (r1 != 0) goto L2b7
            r0.g(r5, r4)
        L2b7:
            if (r8 != 0) goto L2ce
            P5.g r1 = r0.f11185i
            boolean r1 = P5.C0998h.e1(r1)
            if (r1 != 0) goto L2ce
            Q1.e r1 = Q1.e.c()
            boolean r1 = r1.d()
            if (r1 != 0) goto L2ce
            i(r5)
        L2ce:
            if (r8 == 0) goto L2e9
            炤炨炪烩炪炮烩炣炢炱炮炤炢烩炤炨炪炪炨炩烩炄炨炪炪炨炩 r1 = r7.e
            boolean r1 = r1.t3()
            if (r1 == 0) goto L2e9
            boolean r1 = r0.f11183g
            if (r1 == 0) goto L2df
            j(r5)
        L2df:
            if (r16 == 0) goto L2e5
            r0.l(r5)
            goto L2fd
        L2e5:
            r0.m(r5)
            goto L2fd
        L2e9:
            r0.m(r5)
            goto L2fd
        L2ed:
            if (r8 == 0) goto L2f4
            if (r1 == 0) goto L2f4
            j(r5)
        L2f4:
            if (r16 == 0) goto L2fa
            r0.l(r5)
            goto L2fd
        L2fa:
            r0.m(r5)
        L2fd:
            java.util.List r1 = java.util.Collections.unmodifiableList(r5)
            r0.mItems = r1
            r1 = 0
            r0.f11184h = r1
            java.lang.String r1 = r0.getPersistValue(r3)
            java.lang.String r4 = "2"
            boolean r4 = r1.equals(r4)
            java.lang.String r5 = "107"
            boolean r5 = r1.equals(r5)
            java.util.Optional r6 = T3.a.impl()
            A.k r8 = new A.k
            r9 = 10
            r8.<init>(r9)
            java.util.Optional r6 = r6.map(r8)
            java.lang.Boolean r8 = java.lang.Boolean.FALSE
            java.lang.Object r6 = r6.orElse(r8)
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            r6.booleanValue()
            r6 = 64
            if (r2 == r6) goto L351
            r6 = 1
            if (r2 == r6) goto L351
            r6 = 128(0x80, float:1.794E-43)
            if (r2 == r6) goto L351
            boolean r6 = w7.C3593b.T()
            if (r6 == 0) goto L345
            r6 = 8
            if (r2 != r6) goto L351
        L345:
            if (r4 != 0) goto L349
            if (r5 == 0) goto L351
        L349:
            r4 = 512(0x200, float:7.175E-43)
            if (r2 == r4) goto L351
            r0.setComponentValue(r3, r10)
            goto L372
        L351:
            boolean r2 = r10.equals(r1)
            if (r2 != 0) goto L372
            java.lang.String r2 = "104"
            boolean r2 = r2.equals(r1)
            if (r2 != 0) goto L372
            boolean r1 = r15.equals(r1)
            if (r1 != 0) goto L372
            com.android.camera.ThermalDetector r1 = com.android.camera.ThermalDetector.b.f12739a
            int r1 = r1.f12734c
            boolean r1 = com.android.camera.data.data.h.t1(r1)
            if (r1 == 0) goto L372
            r0.setComponentValue(r3, r10)
        L372:
            boolean r1 = w7.C3593b.T()
            if (r1 == 0) goto L37f
            r1 = 182(0xb6, float:2.55E-43)
            if (r3 != r1) goto L37f
            r0.setComponentValue(r3, r10)
        L37f:
            炤炨炪烩炪炮烩炣炢炱炮炤炢烩炤炨炪炪炨炩烩炄炨炪炪炨炩 r1 = r7.e
            int r1 = r1.W0()
            r2 = 4
            if (r1 != r2) goto L395
            boolean r1 = com.android.camera.module.L.m(r3)
            if (r1 != 0) goto L392
            r1 = 163(0xa3, float:2.28E-43)
            if (r3 != r1) goto L395
        L392:
            r0.D(r3)
        L395:
            java.util.List<com.android.camera.data.data.d> r1 = r0.mItems
            java.util.stream.Stream r1 = r1.stream()
            He.b r2 = new He.b
            r4 = 3
            r2.<init>(r4)
            boolean r1 = r1.anyMatch(r2)
            r0.d = r1
            java.util.Optional r1 = T3.a.impl()
            A3.p0 r2 = new A3.p0
            r2.<init>(r3, r4)
            r1.ifPresent(r2)
            boolean r1 = x()
            r0.e = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: b0.D.c(java.lang.Object):void");
    }

    @Override // com.android.camera.data.data.c
    @JacocoIgnore(ignore = false, key = "isOnlySupportTorchFlash", type = 2)
    public final boolean checkValueValid(int i10, String str) {
        return !C0998h.e1(this.f11185i) ? super.checkValueValid(i10, str) : (ExifInterface.GPS_MEASUREMENT_3D.equals(str) || IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(str)) ? false : true;
    }

    @Override // com.android.camera.data.data.l
    public final void clear(Object obj) {
        this.f11180a = false;
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final boolean disableUpdate() {
        boolean z4 = BatteryDetector.f12065j;
        return (BatteryDetector.a.f12072a.f12068f <= 5 && C2797b.f23001q && !Z.a.f().K()) || (com.android.camera.data.data.h.t1(ThermalDetector.b.f12739a.f12734c) && this.b);
    }

    public final void g(ArrayList arrayList, String str) {
        int iX = (Z.a.f().K() || com.android.camera.data.data.h.o0()) ? c4.i.f11670a.x(ExifInterface.GPS_MEASUREMENT_3D) : c4.i.f11670a.a0(ExifInterface.GPS_MEASUREMENT_3D);
        com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
        dVar.d = -1;
        dVar.f12814z = 0;
        dVar.f12804p = str;
        dVar.f12793c = iX;
        dVar.e = iX;
        dVar.f12794f = iX;
        dVar.f12797i = iX;
        dVar.f12798j = iX;
        dVar.f12799k = O9.f.pref_camera_flashmode_entry_auto;
        dVar.f12795g = this.f11183g ? c4.i.f11670a.u(ExifInterface.GPS_MEASUREMENT_3D) : c4.i.f11670a.j(ExifInterface.GPS_MEASUREMENT_3D);
        dVar.f12791A = false;
        arrayList.add(dVar);
        Log.d("ComponentConfigFlash", "add flash auto", new Object[0]);
    }

    @Override // com.android.camera.data.data.c
    public final String getComponentValue(int i10) {
        return (i10 == 160 || this.f11180a || y(i10)) ? SessionDescription.SUPPORTED_SDP_VERSION : (!isEmpty() || i10 == 204) ? super.getComponentValue(i10) : SessionDescription.SUPPORTED_SDP_VERSION;
    }

    @Override // com.android.camera.data.data.c
    public final String getDefaultValue(int i10) {
        return this.f11186j;
    }

    @Override // com.android.camera.data.data.c
    public final int getDisableReasonString() {
        boolean zK = Z.a.f().K();
        if (this.e) {
            return zK ? O9.f.close_fill_light_toast_low_power : O9.f.close_flash_toast;
        }
        if (this.f11182f) {
            return O9.f.close_flash_by_ultra_raw_toast;
        }
        if (zK || com.android.camera.data.data.h.o0()) {
            return O9.f.close_front_flash_toast;
        }
        if ("108".equals(getComponentValue(163))) {
            return O9.f.ambient_lighting_not_adjust_ambient;
        }
        if (com.android.camera.data.data.h.t1(ThermalDetector.b.f12739a.f12734c)) {
            return C3594c.f29859c ? O9.f.pad_close_back_flash_toast : O9.f.close_back_flash_toast;
        }
        return 0;
    }

    @Override // com.android.camera.data.data.c
    public final int getDisplayTitleString() {
        return O9.f.pref_camera_flashmode_title;
    }

    @Override // com.android.camera.data.data.c
    public final List<com.android.camera.data.data.d> getItems() {
        return this.mItems;
    }

    @Override // com.android.camera.data.data.c
    public final String getKey(int i10) {
        String strT;
        if (!com.android.camera.data.data.h.o0() || !this.f11183g) {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            if (!C3594c.d() || !Q1.e.c().d()) {
                if (this.f11183g && (strT = t(i10)) != null) {
                    return strT;
                }
                if (i10 == 164) {
                    return "pref_camera_video_flashmode_key";
                }
                if (i10 != 167) {
                    if (i10 == 169) {
                        return "pref_camera_video_flashmode_key";
                    }
                    if (i10 == 186) {
                        return "pref_camera_flashmode_doc_key";
                    }
                    if (i10 == 219 || i10 == 227) {
                        return "pref_camera_video_flashmode_key";
                    }
                    if (i10 != 171) {
                        if (i10 == 172) {
                            return "pref_camera_video_flashmode_key";
                        }
                        if (i10 != 175 && i10 != 176) {
                            if (i10 == 179 || i10 == 180 || i10 == 190) {
                                return "pref_camera_video_flashmode_key";
                            }
                            if (i10 != 191) {
                                if (i10 == 203) {
                                    return "pref_camera_fun_ar_video_flashmode_key";
                                }
                                if (i10 == 204) {
                                    return "pref_camera_video_flashmode_key";
                                }
                                if (i10 != 224 && i10 != 225) {
                                    switch (i10) {
                                        case 160:
                                            throw new RuntimeException("unspecified flash");
                                        case 161:
                                        case 162:
                                            return "pref_camera_video_flashmode_key";
                                        default:
                                            switch (i10) {
                                                case 182:
                                                    return "pref_camera_flashmode_doc_key";
                                                case 183:
                                                    return "pref_camera_video_flashmode_key";
                                                case 184:
                                                    return "pref_camera_fun_ar_photo_flashmode_key";
                                                default:
                                                    return "pref_camera_flashmode_key";
                                            }
                                    }
                                }
                            }
                        }
                    }
                }
                return C0644w3.i("pref_camera_flashmode_key_", i10);
            }
        }
        return com.android.camera.data.data.c.getKey4ExternalScreen("pref_camera_flashmode_key_" + i10);
    }

    @Override // com.android.camera.data.data.q
    public final int getSize() {
        if (this.mItems == null) {
            return 0;
        }
        return this.mItems.size();
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentConfigFlash";
    }

    public final void h(List<com.android.camera.data.data.d> list) {
        int iP = p();
        com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
        dVar.d = -1;
        dVar.f12797i = -1;
        dVar.f12798j = -1;
        dVar.f12799k = -1;
        dVar.f12814z = 0;
        dVar.f12804p = SessionDescription.SUPPORTED_SDP_VERSION;
        dVar.f12793c = iP;
        dVar.e = iP;
        dVar.f12794f = iP;
        dVar.f12795g = q();
        dVar.f12799k = O9.f.pref_camera_flashmode_entry_off;
        dVar.f12791A = false;
        list.add(dVar);
        Log.d("ComponentConfigFlash", "add flash off", new Object[0]);
    }

    @Override // com.android.camera.data.data.c
    public final boolean isSwitchOn(int i10) {
        String componentValue = getComponentValue(i10);
        return (componentValue.equals(SessionDescription.SUPPORTED_SDP_VERSION) || componentValue.equals(ExifInterface.GPS_MEASUREMENT_3D) || componentValue.equals("105") || componentValue.equals("103") || componentValue.equals("108")) ? false : true;
    }

    @JacocoIgnore(ignore = false, key = "isSupportFrontSoftLightAdjust", type = 2)
    public final void l(ArrayList arrayList) {
        int iS = s();
        com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
        dVar.d = -1;
        dVar.f12797i = -1;
        dVar.f12798j = -1;
        dVar.f12799k = -1;
        dVar.f12814z = 0;
        dVar.f12804p = "107";
        dVar.f12793c = iS;
        dVar.e = iS;
        dVar.f12794f = iS;
        dVar.f12795g = r();
        dVar.f12799k = O9.f.pref_camera_flashmode_entry_softlight;
        dVar.f12791A = true;
        arrayList.add(dVar);
        Log.d("ComponentConfigFlash", "add flash soft light", new Object[0]);
    }

    public final void m(ArrayList arrayList) {
        int iS = s();
        com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
        dVar.d = -1;
        dVar.f12797i = -1;
        dVar.f12798j = -1;
        dVar.f12799k = -1;
        dVar.f12814z = 0;
        dVar.f12804p = ExifInterface.GPS_MEASUREMENT_2D;
        dVar.f12793c = iS;
        dVar.e = iS;
        dVar.f12794f = iS;
        dVar.f12795g = r();
        dVar.f12799k = O9.f.pref_camera_flashmode_entry_torch;
        dVar.f12791A = true;
        arrayList.add(dVar);
        Log.d("ComponentConfigFlash", "add flash torch", new Object[0]);
    }

    public final String n(int i10) {
        String str = null;
        if (isEmpty()) {
            return null;
        }
        String componentValue = getComponentValue(i10);
        if (this.mItems.size() < 2) {
            return componentValue;
        }
        ArrayList arrayList = new ArrayList();
        for (com.android.camera.data.data.d dVar : this.mItems) {
            if (!dVar.f12807s) {
                arrayList.add(dVar);
            }
        }
        int i11 = 0;
        while (i11 < arrayList.size()) {
            String str2 = ((com.android.camera.data.data.d) arrayList.get(i11)).f12804p;
            int i12 = i11 + 1;
            int i13 = i11 == arrayList.size() + (-1) ? 0 : i12;
            if (str2.equals(componentValue)) {
                str = ((com.android.camera.data.data.d) arrayList.get(i13)).f12804p;
            }
            i11 = i12;
        }
        return str;
    }

    @JacocoForceIgnore
    public final String o(int i10) {
        return this.f11180a ? SessionDescription.SUPPORTED_SDP_VERSION : (!isEmpty() || i10 == 204) ? super.getComponentValue(i10) : SessionDescription.SUPPORTED_SDP_VERSION;
    }

    public final int q() {
        return this.f11183g ? c4.i.f11670a.u(SessionDescription.SUPPORTED_SDP_VERSION) : c4.i.f11670a.j(SessionDescription.SUPPORTED_SDP_VERSION);
    }

    public final int r() {
        return this.f11183g ? c4.i.f11670a.u("107") : c4.i.f11670a.j(ExifInterface.GPS_MEASUREMENT_2D);
    }

    @Override // com.android.camera.data.data.c
    @JacocoIgnore(ignore = false, key = "isOnlySupportTorchFlash", type = 2)
    public final void resetComponentValue(int i10) {
        if (C0998h.e1(this.f11185i)) {
            setComponentValue(i10, this.f11186j);
        } else {
            super.resetComponentValue(i10);
        }
    }

    public final int s() {
        return this.d ? c4.i.f11670a.x("107") : c4.i.f11670a.a0(ExifInterface.GPS_MEASUREMENT_2D);
    }

    @Override // com.android.camera.data.data.c
    public final void setComponentValue(int i10, String str) {
        this.f11180a = false;
        super.setComponentValue(i10, str);
    }

    public final int u(int i10) {
        boolean zK;
        String componentValue = getComponentValue(i10);
        zK = Z.a.f().K();
        componentValue.getClass();
        switch (componentValue) {
            case "0":
                return zK ? O9.f.tip_flash_fillin_off : O9.f.tip_flash_off;
            case "1":
                return O9.f.tip_flash_on;
            case "2":
                return zK ? O9.f.tip_flash_on : O9.f.tip_flash_torch;
            case "3":
            case "103":
            case "105":
                return zK ? O9.f.tip_flash_fillin_auto : O9.f.tip_flash_auto;
            case "101":
                return O9.f.tip_flash_fillin_on;
            case "104":
                return O9.f.tip_flash_fillin_torch;
            case "107":
                return zK ? O9.f.tip_flash_soft_light_torch : O9.f.tip_flash_screen_light_on;
            case "108":
                return O9.f.tip_flash_on_but_not_adjust_ambient;
            default:
                return -1;
        }
    }

    @JacocoForceIgnore
    public final int v(int i10) {
        String componentValue = getComponentValue(i10);
        if (this.e) {
            return p();
        }
        componentValue.getClass();
        switch (componentValue) {
            case "0":
                return p();
            case "1":
                return c4.i.f11670a.a0(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
            case "2":
            case "107":
                return s();
            case "3":
            case "103":
            case "105":
            case "108":
                return (Z.a.f().K() || com.android.camera.data.data.h.o0()) ? c4.i.f11670a.x(ExifInterface.GPS_MEASUREMENT_3D) : c4.i.f11670a.a0(ExifInterface.GPS_MEASUREMENT_3D);
            case "101":
                return c4.i.f11670a.x("104");
            case "104":
                return c4.i.f11670a.x("104");
            default:
                return -1;
        }
    }

    @JacocoForceIgnore
    public final int w(int i10) {
        boolean zK;
        String componentValue = getComponentValue(i10);
        zK = Z.a.f().K();
        componentValue.getClass();
        switch (componentValue) {
            case "0":
                return zK ? O9.f.accessibility_flash_fillin_off : O9.f.accessibility_flash_off;
            case "1":
                return O9.f.accessibility_flash_on;
            case "2":
                return zK ? O9.f.accessibility_flash_on : O9.f.accessibility_flash_torch;
            case "3":
            case "103":
            case "105":
                return zK ? O9.f.accessibility_flash_fillin_auto : O9.f.accessibility_flash_auto;
            case "101":
                return O9.f.accessibility_flash_fillin_on;
            case "104":
                return O9.f.accessibility_flash_fillin_touch;
            case "107":
                return zK ? O9.f.accessibility_flash_soft_light_touch : O9.f.accessibility_flash_back_soft_light;
            case "108":
                return O9.f.accessibility_flash_on_but_not_adjust_ambient;
            default:
                return -1;
        }
    }

    public final boolean y(int i10) {
        if (i10 == 167 && (!com.android.camera.data.data.h.q0() || this.f11182f)) {
            return true;
        }
        if (((i10 == 184 || i10 == 203) && ((Boolean) T3.a.impl().map(new A3.C0(10)).orElse(Boolean.FALSE)).booleanValue()) || i10 == 188 || i10 == 189) {
            return true;
        }
        if (i10 == 191 && !com.android.camera.data.data.j.U(((H) Z.a.a().v(H.class)).i(i10))) {
            return true;
        }
        W w5 = (W) Z.a.a().v(W.class);
        if (w5 != null && w5.f11241c && w5.h(this.mCurrentMode) && com.android.camera.data.data.h.J(this.mCurrentMode) >= w5.f11242f) {
            return true;
        }
        if (this.mCurrentMode == 162 && !com.android.camera.data.data.h.k1() && com.android.camera.data.data.h.j1() && Z.a.f().K()) {
            return true;
        }
        return this.e;
    }

    public final boolean z(int i10) {
        String componentValue = getComponentValue(i10);
        return IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(componentValue) || ExifInterface.GPS_MEASUREMENT_2D.equals(componentValue) || "104".equals(componentValue) || "101".equals(componentValue) || "107".equals(componentValue) || "108".equals(componentValue) || ((ExifInterface.GPS_MEASUREMENT_3D.equals(componentValue) || "105".equals(componentValue) || "103".equals(componentValue)) && this.f11184h);
    }
}
