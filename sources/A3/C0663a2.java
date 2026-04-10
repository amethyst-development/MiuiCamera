package A3;

import A.C0534a2;
import A.C0558f1;
import A.C0563g1;
import A.C0576j;
import A.C0587l0;
import A.C0589l2;
import A.C0593m1;
import A.C0607p0;
import A.C0611q;
import A.C0613q1;
import A.C0622s1;
import A.C0627t1;
import A.C0635v;
import A.C0644w3;
import A.C0655z;
import A.T3;
import S3.g;
import V3.InterfaceC1064d;
import V3.InterfaceC1065d0;
import V3.InterfaceC1072h;
import V3.InterfaceC1094s0;
import V3.InterfaceC1095t;
import V3.InterfaceC1098u0;
import V3.InterfaceC1104x0;
import V3.InterfaceC1108z0;
import a4.InterfaceC1160a;
import android.content.res.Resources;
import android.os.SystemProperties;
import android.view.InputDevice;
import android.view.KeyEvent;
import android.view.MotionEvent;
import b0.C1293d0;
import b0.C1327v;
import b0.C1336z0;
import c5.C1426a;
import com.android.camera.ActivityBase;
import com.android.camera.CameraPreferenceActivity;
import com.android.camera.R;
import com.android.camera.fragment.settings.CameraCapturePreferenceFragment;
import com.android.camera.fragment.settings.PreferenceExtraActivity;
import com.android.camera.fragment.settings.camcorder.SoundSettingFragment;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogC;
import com.android.camera.log.LogU;
import com.android.camera.module.Camera2Module;
import com.android.camera.module.VideoModule;
import com.android.camera2.compat.theme.MiThemeCompat;
import com.android.camera2.compat.theme.custom.mm.top.editor.TopEditorHelperKt;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.xiaomi.camera.basic.Global;
import f0.C2291D;
import f0.C2311m;
import g3.EnumC2630f;
import j4.C2792a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import w7.C3593b;

/* JADX INFO: renamed from: A3.a2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0663a2 implements InterfaceC1104x0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f637h = SystemProperties.getInt("camera.zoom.ring.count", 3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ActivityBase f638a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f639c;
    public boolean d;
    public boolean e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f640f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f641g = 0;

    /* JADX INFO: renamed from: A3.a2$a */
    public class a implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.android.camera.module.J f642a;

        public a(int i10, com.android.camera.module.J j10) {
            this.f642a = j10;
        }

        @Override // A3.C0663a2.b
        public final void a(float f10) {
            if (((Boolean) a4.b.impl().map(new C0611q(14)).orElse(Boolean.FALSE)).booleanValue()) {
                a4.b.impl().ifPresent(new Y1(f10, 0));
                return;
            }
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.I0();
            InterfaceC1065d0.impl().ifPresent(new A.E(12));
            a4.d.impl().ifPresent(new Z1(f10, 0));
        }
    }

    /* JADX INFO: renamed from: A3.a2$b */
    public interface b {
        void a(float f10);
    }

    public C0663a2(ActivityBase activityBase) {
        this.f638a = activityBase;
        boolean z4 = C3593b.f29847h;
        this.b = C3593b.C0436b.f29857a.e.T() != 0;
    }

    public static void B(KeyEvent keyEvent, int i10, com.android.camera.module.J j10, int i11, boolean z4) {
        L5.a zoomManager = j10.getZoomManager();
        if (zoomManager != null) {
            if (z4) {
                zoomManager.L2(i10 == 168, true, keyEvent, null, T(zoomManager.l0()), true);
            } else if (keyEvent.getAction() == 0 && ((Boolean) V3.J.impl().map(new Q1(keyEvent, 0)).orElse(Boolean.FALSE)).booleanValue()) {
                keyEvent.getRepeatCount();
                InterfaceC1098u0.impl().filter(new C0662a1(i10)).ifPresent(new C0655z(keyEvent, 3));
                zoomManager.L2(i10 == 168, keyEvent.getAction() == 0, keyEvent, null, T(zoomManager.l0()), true);
                if (keyEvent.getRepeatCount() == 2) {
                    x0(keyEvent, "continuous_zoom");
                }
            }
            if (keyEvent != null && keyEvent.getAction() == 1) {
                P4.c.a(i11, "grip", j10.isRecording());
            }
            boolean z7 = C3593b.f29847h;
            C3593b.C0436b.f29857a.I0();
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportMiHandle", type = 0)
    public static boolean G(int i10) {
        if (i10 != 167) {
            if (i10 != 169 && i10 != 171 && i10 != 173 && i10 != 175) {
                if (i10 != 180) {
                    if (i10 != 225) {
                        if (i10 != 227) {
                            switch (i10) {
                                case 162:
                                case 163:
                                    break;
                                case 164:
                                    break;
                                default:
                                    return false;
                            }
                        } else {
                            V3.G0.impl().ifPresent(new C0563g1(17));
                        }
                    }
                }
            }
            V3.j1.impl().filter(new C3.C(3)).ifPresent(new A.P0(13));
            if (((Boolean) InterfaceC1065d0.impl().map(new C0665b0(2)).orElse(Boolean.FALSE)).booleanValue()) {
                InterfaceC1072h.impl().ifPresent(new A.C(10));
            }
            return true;
        }
        if (com.android.camera.data.data.v.K()) {
            return false;
        }
        V3.j1.impl().filter(new C3.C(3)).ifPresent(new C0622s1(11));
        if (((Boolean) InterfaceC1065d0.impl().map(new D1(i10, 0)).orElse(Boolean.FALSE)).booleanValue()) {
            InterfaceC1072h.impl().ifPresent(new C0558f1(16));
        }
        return true;
    }

    public static float T(float f10) {
        if (f10 < 10.0f) {
            return 0.1f;
        }
        if (f10 < 30.0f) {
            return 0.2f;
        }
        return f10 < 60.0f ? 1.0f : 2.0f;
    }

    @JacocoIgnore(ignore = false, key = "isSupportMiHandle", type = 0)
    public static void h0(final com.android.camera.data.data.c cVar, final int i10, final boolean z4) {
        Optional<U> map = V3.R0.impl().map(new C0714o0(2));
        Boolean bool = Boolean.FALSE;
        boolean zBooleanValue = ((Boolean) map.orElse(bool)).booleanValue();
        if (i10 == 164) {
            if (cVar == null || G(i10)) {
                ((Boolean) InterfaceC1095t.impl().map(new Function() { // from class: A3.S1
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        return Boolean.valueOf(((InterfaceC1095t) obj).onCustomWheelScroll(cVar, false, z4, i10, 8));
                    }
                }).orElse(bool)).getClass();
                return;
            }
            return;
        }
        if (i10 != 167) {
            if (i10 == 169) {
                boolean z7 = C3593b.f29847h;
                C3593b c3593b = C3593b.C0436b.f29857a;
                if (c3593b.r0() && zBooleanValue) {
                    if (((Boolean) InterfaceC1065d0.impl().map(new C0611q(3)).orElse(bool)).booleanValue()) {
                        X3.c.impl().ifPresent(new Consumer() { // from class: A3.P1
                            @Override // java.util.function.Consumer
                            public final void accept(Object obj) {
                                ((X3.c) obj).onCustomWheelScroll(cVar, false, z4, i10, 8);
                            }
                        });
                        return;
                    } else {
                        if (G(i10)) {
                            c3593b.I0();
                            InterfaceC1065d0.impl().ifPresent(new Consumer() { // from class: A3.R1
                                @Override // java.util.function.Consumer
                                public final void accept(Object obj) {
                                    o3.o oVarD = C0589l2.d(7, 16777206, 2);
                                    oVarD.f27103c = new o3.x();
                                    final boolean z10 = z4;
                                    final int i11 = i10;
                                    final com.android.camera.data.data.c cVar2 = cVar;
                                    oVarD.d = new Runnable() { // from class: A3.e1
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            Optional<X3.c> optionalImpl = X3.c.impl();
                                            final boolean z11 = z10;
                                            final int i12 = i11;
                                            final com.android.camera.data.data.c cVar3 = cVar2;
                                            optionalImpl.ifPresent(new Consumer() { // from class: A3.k1
                                                @Override // java.util.function.Consumer
                                                public final void accept(Object obj2) {
                                                    ((X3.c) obj2).onCustomWheelScroll(cVar3, false, z11, i12, 8);
                                                }
                                            });
                                        }
                                    };
                                    ((InterfaceC1065d0) obj).Bd(oVarD);
                                }
                            });
                            G4.a.d("M_fastMotion_", "VALUE_FN_manual_adjust", Boolean.TRUE);
                            return;
                        }
                        return;
                    }
                }
                return;
            }
            if (i10 != 180) {
                if ((i10 == 225 || i10 == 229) && (cVar instanceof b0.E0) && !((C2311m) Z.a.i().v(C2311m.class)).isSwitchOn(i10)) {
                    if (((Boolean) InterfaceC1065d0.impl().map(new C0635v(3)).orElse(bool)).booleanValue()) {
                        V3.W0.impl().ifPresent(new T1(cVar, z4, 0));
                    } else {
                        boolean z10 = C3593b.f29847h;
                        C3593b.C0436b.f29857a.I0();
                        InterfaceC1065d0.impl().ifPresent(new U1(cVar, 0, z4));
                    }
                    G4.a.d("M_street_", "param_manual_adjust", "on");
                    return;
                }
                return;
            }
        }
        if (cVar == null || G(i10)) {
            boolean z11 = C3593b.f29847h;
            C3593b.C0436b.f29857a.I0();
            final int iFindIndexOfValue = ((b0.T) Z.a.a().v(b0.T.class)).findIndexOfValue(SessionDescription.SUPPORTED_SDP_VERSION);
            ((Boolean) InterfaceC1094s0.impl().map(new Function() { // from class: A3.O1
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return Boolean.valueOf(((InterfaceC1094s0) obj).onCustomWheelScroll(cVar, iFindIndexOfValue, z4, i10, 8));
                }
            }).orElse(bool)).getClass();
        }
    }

    @JacocoForceIgnore
    public static boolean m(int i10, com.android.camera.module.J j10) {
        int moduleIndex = j10.getModuleIndex();
        if ((moduleIndex != 164 && moduleIndex != 167 && moduleIndex != 180) || ((Boolean) a4.b.impl().map(new C0611q(14)).orElse(Boolean.FALSE)).booleanValue()) {
            return false;
        }
        C1336z0 c1336z0 = (C1336z0) Z.a.a().v(C1336z0.class);
        String componentValue = c1336z0.getComponentValue(moduleIndex);
        String componentNextValue = c1336z0.getComponentNextValue(moduleIndex, i10 == 168);
        if (!componentNextValue.equals(componentValue) && !Z3.a.h()) {
            c1336z0.setComponentValue(moduleIndex, componentNextValue);
            InterfaceC1098u0.impl().ifPresent(new J(c1336z0, moduleIndex, 1));
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0055  */
    @JacocoForceIgnore
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void n(int i10, com.android.camera.module.J j10) {
        boolean zIsZoomSegmentEnabled;
        final int moduleIndex = j10.getModuleIndex();
        if (com.android.camera.module.L.m(moduleIndex) && com.android.camera.data.data.h.W0(moduleIndex) && !j10.isModeEditing()) {
            V3.x1.impl().ifPresent(new D0(i10, 1));
            com.android.camera.data.data.v.t0(j10.getModuleIndex(), true);
            return;
        }
        if (!j10.getModuleState().isCreated() || j10.isModeEditing()) {
            zIsZoomSegmentEnabled = false;
        } else if (com.android.camera.data.data.h.Q0(j10.getModuleIndex())) {
            zIsZoomSegmentEnabled = true;
        } else if (com.android.camera.data.data.h.i1(j10.getModuleIndex())) {
            zIsZoomSegmentEnabled = j10.isZoomSegmentEnabled();
        }
        if (!zIsZoomSegmentEnabled) {
            V3.c1.impl().ifPresent(new A.r(12));
            return;
        }
        final float fJ = com.android.camera.data.data.h.J(moduleIndex);
        boolean z4 = i10 == 168;
        final a aVar = new a(moduleIndex, j10);
        final boolean z7 = false;
        final boolean z10 = z4;
        V3.J.impl().ifPresent(new Consumer() { // from class: A3.y1
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                V3.J j11 = (V3.J) obj;
                boolean z11 = z10;
                boolean z12 = z7;
                float f10 = fJ;
                int iC2 = j11.C2(f10, z11, z12);
                float fCi = j11.ci(iC2);
                f0.k0 k0Var = (f0.k0) Z.a.i().v(f0.k0.class);
                boolean z13 = C3593b.f29847h;
                C3593b c3593b = C3593b.C0436b.f29857a;
                int i11 = moduleIndex;
                if (c3593b.d1(i11) && k0Var.n(i11)) {
                    ArrayList arrayList = new ArrayList();
                    if (!k0Var.isEmpty()) {
                        for (com.android.camera.data.data.d dVar : k0Var.getItems()) {
                            if (1 == dVar.e) {
                                arrayList.add(Float.valueOf(dVar.f12804p));
                            }
                        }
                    }
                    if (!arrayList.contains(Float.valueOf(f10)) && arrayList.contains(Float.valueOf(fCi))) {
                        fCi = Float.parseFloat(k0Var.getDefaultValue(i11));
                    }
                }
                if (iC2 < 0 || fCi <= 0.0f) {
                    return;
                }
                aVar.a(fCi);
            }
        });
        com.android.camera.data.data.v.t0(j10.getModuleIndex(), true);
    }

    public static void x0(KeyEvent keyEvent, String str) {
        InputDevice device = keyEvent.getDevice();
        if (device == null || !device.isExternal()) {
            return;
        }
        Ib.i iVar = new Ib.i();
        iVar.f3746a = "key_external";
        Ib.g gVar = new Ib.g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        iVar.c(device.getName(), "attr_peer_device_name");
        iVar.c(str, "attr_operate_state");
        iVar.d();
    }

    @Override // V3.InterfaceC1104x0
    public final void Ba() {
        this.d = false;
        this.f639c = false;
    }

    public final Optional<com.android.camera.module.J> S() {
        return Optional.ofNullable(this.f638a).map(new A.J(2));
    }

    /* JADX WARN: Removed duplicated region for block: B:184:0x0414  */
    /*  JADX ERROR: UnsupportedOperationException in pass: RegionMakerVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Collections.java:1068)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker$1.leaveRegion(SwitchRegionMaker.java:390)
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
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:19)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.process(PostProcessRegions.java:23)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:31)
        */
    @com.android.camera.jacoco.JacocoIgnore(ignore = false, key = "isSupportMiHandle", type = 0)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Z(java.lang.String r21, final boolean r22, boolean r23) {
        /*
            r20 = this;
            r0 = r21
            r1 = r22
            r2 = 10
            r5 = 3
            java.lang.String r7 = "attr_zoom_segment"
            java.lang.String r8 = "attr_continuous_zoom"
            java.lang.String r9 = "attr_filter"
            java.lang.String r10 = "attr_bokeh_ratio"
            r12 = 0
            e0.q r14 = Z.a.f()
            boolean r14 = r14.O()
            if (r14 != 0) goto L1b
            return
        L1b:
            java.util.Optional r14 = r20.S()
            boolean r15 = r14.isPresent()
            if (r15 == 0) goto L4e0
            java.lang.Object r15 = r14.get()
            com.android.camera.module.J r15 = (com.android.camera.module.J) r15
            s3.f r15 = r15.getModuleState()
            boolean r15 = r15.isCreated()
            if (r15 != 0) goto L37
            goto L4e0
        L37:
            java.util.Optional r15 = V3.D0.impl()
            A.j r4 = new A.j
            r4.<init>(r12)
            java.util.Optional r4 = r15.map(r4)
            java.lang.Boolean r15 = java.lang.Boolean.FALSE
            java.lang.Object r4 = r4.orElse(r15)
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            if (r4 == 0) goto L53
            return
        L53:
            java.lang.Object r4 = r14.get()
            com.android.camera.module.J r4 = (com.android.camera.module.J) r4
            int r4 = r4.getModuleIndex()
            e0.q r16 = Z.a.f()
            boolean r16 = r16.K()
            if (r16 == 0) goto L80
            boolean r16 = r10.equals(r0)
            if (r16 != 0) goto L80
            boolean r16 = r9.equals(r0)
            if (r16 != 0) goto L80
            boolean r16 = r8.equals(r0)
            if (r16 != 0) goto L80
            boolean r16 = r7.equals(r0)
            if (r16 != 0) goto L80
            return
        L80:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r6 = "onCustomizeWheelScroll: wheelFunction: "
            r3.<init>(r6)
            r3.append(r0)
            java.lang.String r6 = " fromRing: "
            r3.append(r6)
            r6 = r23
            r3.append(r6)
            java.lang.String r6 = " positive: "
            r3.append(r6)
            r3.append(r1)
            java.lang.String r3 = r3.toString()
            java.lang.Object[] r6 = new java.lang.Object[r12]
            java.lang.String r11 = "KeyEventImpl"
            com.android.camera.log.Log.d(r11, r3, r6)
            java.lang.Object r3 = r14.get()
            com.android.camera.module.J r3 = (com.android.camera.module.J) r3
            r21.getClass()
            r14 = 180(0xb4, float:2.52E-43)
            r6 = 225(0xe1, float:3.15E-43)
            r11 = 167(0xa7, float:2.34E-43)
            r17 = 168(0xa8, float:2.35E-43)
            r13 = 169(0xa9, float:2.37E-43)
            r18 = -1
            int r19 = r21.hashCode()
            switch(r19) {
                case -1620824097: goto L13c;
                case -1235239746: goto L130;
                case -674855491: goto L124;
                case -674855489: goto L118;
                case -565778859: goto L10e;
                case -491778682: goto L104;
                case 510052533: goto Lfa;
                case 554312606: goto Led;
                case 554320183: goto Le0;
                case 905203493: goto Ld3;
                case 1545062343: goto Lc5;
                default: goto Lc3;
            }
        Lc3:
            goto L145
        Lc5:
            java.lang.String r7 = "attr_workspace"
            boolean r0 = r0.equals(r7)
            if (r0 != 0) goto Lcf
            goto L145
        Lcf:
            r18 = r2
            goto L145
        Ld3:
            java.lang.String r7 = "attr_variable_aperture"
            boolean r0 = r0.equals(r7)
            if (r0 != 0) goto Ldd
            goto L145
        Ldd:
            r0 = 9
            goto Lf7
        Le0:
            java.lang.String r7 = "attr_iso"
            boolean r0 = r0.equals(r7)
            if (r0 != 0) goto Lea
            goto L145
        Lea:
            r0 = 8
            goto Lf7
        Led:
            java.lang.String r7 = "attr_awb"
            boolean r0 = r0.equals(r7)
            if (r0 != 0) goto Lf6
            goto L145
        Lf6:
            r0 = 7
        Lf7:
            r18 = r0
            goto L145
        Lfa:
            boolean r0 = r0.equals(r8)
            if (r0 != 0) goto L101
            goto L145
        L101:
            r18 = 6
            goto L145
        L104:
            boolean r0 = r0.equals(r9)
            if (r0 != 0) goto L10b
            goto L145
        L10b:
            r18 = 5
            goto L145
        L10e:
            boolean r0 = r0.equals(r7)
            if (r0 != 0) goto L115
            goto L145
        L115:
            r18 = 4
            goto L145
        L118:
            java.lang.String r7 = "attr_ev"
            boolean r0 = r0.equals(r7)
            if (r0 != 0) goto L121
            goto L145
        L121:
            r18 = r5
            goto L145
        L124:
            java.lang.String r7 = "attr_et"
            boolean r0 = r0.equals(r7)
            if (r0 != 0) goto L12d
            goto L145
        L12d:
            r18 = 2
            goto L145
        L130:
            java.lang.String r7 = "attr_focus_position"
            boolean r0 = r0.equals(r7)
            if (r0 != 0) goto L139
            goto L145
        L139:
            r18 = 1
            goto L145
        L13c:
            boolean r0 = r0.equals(r10)
            if (r0 != 0) goto L143
            goto L145
        L143:
            r18 = r12
        L145:
            switch(r18) {
                case 0: goto L45a;
                case 1: goto L43a;
                case 2: goto L429;
                case 3: goto L371;
                case 4: goto L328;
                case 5: goto L2e4;
                case 6: goto L2b3;
                case 7: goto L2a2;
                case 8: goto L291;
                case 9: goto L1ac;
                case 10: goto L14a;
                default: goto L148;
            }
        L148:
            goto L4e0
        L14a:
            b0.W0 r0 = Z.a.a()
            java.lang.Class<b0.T> r2 = b0.T.class
            java.lang.Object r0 = r0.v(r2)
            b0.T r0 = (b0.T) r0
            if (r4 != r11) goto L4e0
            if (r0 == 0) goto L4e0
            java.util.Optional r2 = V3.R0.impl()
            A.J r3 = new A.J
            r5 = 22
            r3.<init>(r5)
            java.util.Optional r2 = r2.map(r3)
            java.lang.Object r2 = r2.orElse(r15)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L177
            goto L4e0
        L177:
            java.lang.String r2 = r0.getComponentValue(r11)
            java.lang.String r3 = "1"
            boolean r2 = r3.equals(r2)
            java.util.Optional r5 = V3.InterfaceC1065d0.impl()
            A3.M1 r6 = new A3.M1
            r6.<init>()
            java.util.Optional r2 = r5.map(r6)
            java.lang.Object r2 = r2.orElse(r15)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 != 0) goto L4e0
            int r2 = r0.findIndexOfValue(r3)
            java.util.Optional r3 = V3.InterfaceC1094s0.impl()
            A3.N1 r5 = new A3.N1
            r5.<init>()
            r3.ifPresent(r5)
            goto L4e0
        L1ac:
            b0.W0 r0 = Z.a.a()
            java.lang.Class<b0.m0> r3 = b0.C1311m0.class
            java.lang.Object r0 = r0.v(r3)
            b0.m0 r0 = (b0.C1311m0) r0
            if (r4 == r11) goto L28c
            if (r4 == r13) goto L28c
            if (r4 == r14) goto L28c
            r3 = 186(0xba, float:2.6E-43)
            if (r4 == r3) goto L1c9
            if (r4 == r6) goto L1c9
            switch(r4) {
                case 162: goto L1c9;
                case 163: goto L1c9;
                case 164: goto L28c;
                default: goto L1c7;
            }
        L1c7:
            goto L4e0
        L1c9:
            java.util.Optional r0 = V3.R0.impl()
            A3.b0 r3 = new A3.b0
            r3.<init>(r5)
            java.util.Optional r0 = r0.map(r3)
            java.lang.Object r0 = r0.orElse(r15)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L4e0
            java.util.Optional r0 = r20.S()
            java.lang.Object r0 = r0.get()
            com.android.camera.module.J r0 = (com.android.camera.module.J) r0
            P.f r0 = r0.getApertureManager()
            if (r0 == 0) goto L4e0
            java.util.Optional r0 = V3.j1.impl()
            A.u r3 = new A.u
            r3.<init>(r2)
            java.util.Optional r0 = r0.map(r3)
            java.lang.Object r0 = r0.orElse(r15)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L20d
            goto L4e0
        L20d:
            f0.s0 r0 = Z.a.i()
            java.lang.Class<f0.j> r2 = f0.C2308j.class
            java.lang.Object r0 = r0.v(r2)
            f0.j r0 = (f0.C2308j) r0
            float r2 = r0.u(r4)
            java.lang.String r2 = java.lang.String.valueOf(r2)
            java.lang.String r1 = r0.getComponentNextValue(r4, r1)
            boolean r3 = r0.D()
            if (r3 != 0) goto L250
            java.lang.String r0 = r0.w()
            V3.c1 r1 = V3.c1.a()
            boolean r2 = android.text.TextUtils.isEmpty(r0)
            if (r2 != 0) goto L4e0
            if (r1 == 0) goto L4e0
            java.util.Optional r2 = V3.e1.impl()
            A3.t r3 = new A3.t
            r4 = 17
            r3.<init>(r4)
            r2.ifPresent(r3)
            r2 = 3000(0xbb8, double:1.482E-320)
            r1.alertRecommendTipHint(r12, r0, r2)
            goto L4e0
        L250:
            if (r1 == 0) goto L274
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L274
            r0.setComponentValue(r4, r1)
            java.util.Optional r2 = V3.B.impl()
            A3.B0 r3 = new A3.B0
            r5 = 1
            r3.<init>(r1, r5)
            r2.ifPresent(r3)
            java.util.Optional r1 = V3.e1.impl()
            P.a r2 = new P.a
            r2.<init>(r12)
            r1.ifPresent(r2)
        L274:
            java.util.Optional r1 = V3.j1.impl()
            boolean r1 = r1.isPresent()
            if (r1 != 0) goto L4e0
            java.util.Optional r1 = V3.c1.impl()
            P.b r2 = new P.b
            r2.<init>(r0, r4)
            r1.ifPresent(r2)
            goto L4e0
        L28c:
            h0(r0, r4, r1)
            goto L4e0
        L291:
            b0.W0 r0 = Z.a.a()
            java.lang.Class<b0.F0> r2 = b0.F0.class
            java.lang.Object r0 = r0.v(r2)
            com.android.camera.data.data.c r0 = (com.android.camera.data.data.c) r0
            h0(r0, r4, r1)
            goto L4e0
        L2a2:
            b0.W0 r0 = Z.a.a()
            java.lang.Class<b0.U0> r2 = b0.U0.class
            java.lang.Object r0 = r0.v(r2)
            com.android.camera.data.data.c r0 = (com.android.camera.data.data.c) r0
            h0(r0, r4, r1)
            goto L4e0
        L2b3:
            s3.i r0 = r3.getUserEventMgr()
            boolean r0 = r0.isIgnoreTouchEvent()
            if (r0 != 0) goto L4e0
            java.util.Optional r0 = V3.R0.impl()
            A.n0 r2 = new A.n0
            r5 = 5
            r2.<init>(r5)
            java.util.Optional r0 = r0.map(r2)
            java.lang.Object r0 = r0.orElse(r15)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L2d9
            goto L4e0
        L2d9:
            if (r1 == 0) goto L2dd
            r13 = r17
        L2dd:
            r0 = 0
            r1 = 1
            B(r0, r13, r3, r4, r1)
            goto L4e0
        L2e4:
            java.util.Optional r0 = V3.R0.impl()
            A.q r2 = new A.q
            r3 = 2
            r2.<init>(r3)
            java.util.Optional r0 = r0.map(r2)
            java.lang.Object r0 = r0.orElse(r15)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L300
            goto L4e0
        L300:
            f0.s0 r0 = Z.a.i()
            java.lang.Class<f0.d0> r2 = f0.d0.class
            java.lang.Object r0 = r0.v(r2)
            f0.d0 r0 = (f0.d0) r0
            boolean r2 = r0.isEmpty()
            if (r2 == 0) goto L314
            goto L4e0
        L314:
            java.lang.String r2 = "16"
            boolean r2 = r0.h(r2)
            java.util.Optional r3 = V3.InterfaceC1065d0.impl()
            A3.G1 r5 = new A3.G1
            r5.<init>()
            r3.ifPresent(r5)
            goto L4e0
        L328:
            s3.i r0 = r3.getUserEventMgr()
            boolean r0 = r0.isIgnoreTouchEvent()
            if (r0 != 0) goto L370
            java.util.Optional r0 = V3.R0.impl()
            A.p0 r2 = new A.p0
            r4 = 5
            r2.<init>(r4)
            java.util.Optional r0 = r0.map(r2)
            java.lang.Object r0 = r0.orElse(r15)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L34d
            goto L370
        L34d:
            boolean r0 = com.android.camera.module.L.j()
            if (r0 == 0) goto L35b
            if (r1 == 0) goto L357
            r13 = r17
        L357:
            m(r13, r3)
            return
        L35b:
            if (r1 == 0) goto L360
            r0 = r17
            goto L361
        L360:
            r0 = r13
        L361:
            boolean r0 = m(r0, r3)
            if (r0 != 0) goto L4e0
            if (r1 == 0) goto L36b
            r13 = r17
        L36b:
            n(r13, r3)
            goto L4e0
        L370:
            return
        L371:
            b0.W0 r0 = Z.a.a()
            java.lang.Class<b0.B0> r2 = b0.B0.class
            java.lang.Object r0 = r0.v(r2)
            b0.B0 r0 = (b0.B0) r0
            if (r4 == r11) goto L424
            if (r4 == r13) goto L424
            r2 = 171(0xab, float:2.4E-43)
            if (r4 == r2) goto L3c6
            r2 = 173(0xad, float:2.42E-43)
            if (r4 == r2) goto L3c6
            r2 = 175(0xaf, float:2.45E-43)
            if (r4 == r2) goto L3c6
            if (r4 == r14) goto L424
            if (r4 == r6) goto L3fa
            r2 = 227(0xe3, float:3.18E-43)
            if (r4 == r2) goto L3fa
            r2 = 229(0xe5, float:3.21E-43)
            if (r4 == r2) goto L39e
            switch(r4) {
                case 162: goto L3d2;
                case 163: goto L3fa;
                case 164: goto L424;
                default: goto L39c;
            }
        L39c:
            goto L4e0
        L39e:
            java.util.Optional r2 = V3.R0.impl()
            A.p0 r3 = new A.p0
            r4 = 6
            r3.<init>(r4)
            java.util.Optional r2 = r2.map(r3)
            java.lang.Object r2 = r2.orElse(r15)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L4e0
            java.util.Optional r2 = V3.InterfaceC1065d0.impl()
            A3.C1 r3 = new A3.C1
            r3.<init>(r0, r1, r12)
            r2.ifPresent(r3)
            goto L4e0
        L3c6:
            boolean r2 = w7.C3593b.f29847h
            w7.b r2 = w7.C3593b.C0436b.f29857a
            boolean r2 = r2.p1()
            if (r2 != 0) goto L3d2
            goto L4e0
        L3d2:
            e0.q r2 = Z.a.f()
            boolean r2 = r2.I()
            if (r2 == 0) goto L4e0
            e0.q r2 = Z.a.f()
            boolean r2 = r2.O()
            if (r2 == 0) goto L4e0
            boolean r2 = w7.C3593b.f29847h
            w7.b r2 = w7.C3593b.C0436b.f29857a
            炤炨炪烩炪炮烩炣炢炱炮炤炢烩炤炨炪炪炨炩烩炄炨炪炪炨炩 r2 = r2.e
            boolean r2 = r2.b6()
            if (r2 == 0) goto L4e0
            boolean r2 = com.android.camera.data.data.v.T()
            if (r2 == 0) goto L3fa
            goto L4e0
        L3fa:
            java.util.Optional r2 = V3.R0.impl()
            A3.H r3 = new A3.H
            r5 = 1
            r3.<init>(r5)
            java.util.Optional r2 = r2.map(r3)
            java.lang.Object r2 = r2.orElse(r15)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L4e0
            java.util.Optional r2 = V3.InterfaceC1065d0.impl()
            A3.B1 r3 = new A3.B1
            r5 = r20
            r3.<init>()
            r2.ifPresent(r3)
            goto L4e0
        L424:
            h0(r0, r4, r1)
            goto L4e0
        L429:
            b0.W0 r0 = Z.a.a()
            java.lang.Class<b0.A0> r2 = b0.A0.class
            java.lang.Object r0 = r0.v(r2)
            com.android.camera.data.data.c r0 = (com.android.camera.data.data.c) r0
            h0(r0, r4, r1)
            goto L4e0
        L43a:
            if (r4 != r6) goto L449
            b0.W0 r0 = Z.a.a()
            java.lang.Class<b0.b0> r2 = b0.C1289b0.class
            java.lang.Object r0 = r0.v(r2)
            com.android.camera.data.data.c r0 = (com.android.camera.data.data.c) r0
            goto L455
        L449:
            b0.W0 r0 = Z.a.a()
            java.lang.Class<b0.E0> r2 = b0.E0.class
            java.lang.Object r0 = r0.v(r2)
            com.android.camera.data.data.c r0 = (com.android.camera.data.data.c) r0
        L455:
            h0(r0, r4, r1)
            goto L4e0
        L45a:
            java.util.Optional r0 = V3.R0.impl()
            A3.H0 r2 = new A3.H0
            r3 = 1
            r2.<init>(r3)
            java.util.Optional r0 = r0.map(r2)
            java.lang.Object r0 = r0.orElse(r15)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L4e0
            f0.s0 r0 = Z.a.i()
            java.lang.Class<f0.E> r2 = f0.C2292E.class
            java.lang.Object r0 = r0.v(r2)
            f0.E r0 = (f0.C2292E) r0
            r2 = 171(0xab, float:2.4E-43)
            if (r4 == r2) goto L489
            r2 = 227(0xe3, float:3.18E-43)
            if (r4 == r2) goto L489
            goto L4e0
        L489:
            java.util.Optional r2 = V3.InterfaceC1065d0.impl()
            A.j r3 = new A.j
            r5 = 4
            r3.<init>(r5)
            java.util.Optional r2 = r2.map(r3)
            java.lang.Object r2 = r2.orElse(r15)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L4b1
            java.util.Optional r0 = V3.L.impl()
            A3.u0 r2 = new A3.u0
            r3 = 1
            r2.<init>(r1, r3)
            r0.ifPresent(r2)
            goto L4e0
        L4b1:
            boolean r2 = G(r4)
            if (r2 == 0) goto L4e0
            boolean r2 = w7.C3593b.f29847h
            w7.b r2 = w7.C3593b.C0436b.f29857a
            r2.I0()
            java.lang.String r0 = r0.getComponentNextValue(r4, r1)
            if (r0 != 0) goto L4c5
            goto L4e0
        L4c5:
            java.util.Optional r1 = V3.InterfaceC1098u0.impl()
            A3.l0 r2 = new A3.l0
            r3 = 1
            r2.<init>(r0, r3)
            r1.ifPresent(r2)
            java.util.Optional r0 = V3.InterfaceC1086o.impl()
            A.G r1 = new A.G
            r2 = 14
            r1.<init>(r2)
            r0.ifPresent(r1)
        L4e0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: A3.C0663a2.Z(java.lang.String, boolean, boolean):void");
    }

    @Override // V3.InterfaceC1104x0
    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        boolean z4 = motionEvent.getAxisValue(26) > 0.0f;
        LogU.i("KeyEventImpl", "onGenericMotionEvent: event positive = " + z4);
        if (motionEvent.getAction() == 8) {
            Optional<U> map = V3.Z.impl().map(new C0576j(2));
            Boolean bool = Boolean.FALSE;
            if (((Boolean) map.orElse(bool)).booleanValue() && ((Boolean) V3.J.impl().map(new E1(motionEvent, 0)).orElse(bool)).booleanValue()) {
                Z(Z.a.f().l("pref_camera_handle_wheel", Global.getApplication().getResources().getStringArray(O9.a.pref_camera_handle_function_customize_wheel_entryvalues)[0]), z4, false);
                return true;
            }
            if (MiThemeCompat.getImpl().getOperationCommon().supportHandleRing() && ((Boolean) V3.J.impl().map(new C0613q1(motionEvent, 1)).orElse(bool)).booleanValue()) {
                int i10 = z4 ? 0 : this.f641g + 1;
                this.f641g = i10;
                int i11 = z4 ? this.f640f + 1 : 0;
                this.f640f = i11;
                int i12 = f637h;
                if (i11 == i12 || i10 == i12) {
                    Z(com.android.camera.data.data.o.d(), i11 == i12, true);
                    this.f640f = 0;
                    this.f641g = 0;
                }
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:127:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x02b1  */
    @Override // V3.InterfaceC1104x0
    @JacocoForceIgnore
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onKeyDown(int i10, KeyEvent keyEvent) {
        int i11;
        final int i12;
        final int i13;
        boolean zBooleanValue;
        InputDevice device;
        String name;
        InterfaceC1108z0 interfaceC1108z0A;
        int i14;
        Optional<com.android.camera.module.J> optionalS = S();
        if (!optionalS.isPresent() || !optionalS.get().getModuleState().isCreated() || optionalS.get().getUserEventMgr().isIgnoreTouchEvent()) {
            return false;
        }
        Log.d("KeyEventImpl", C0644w3.i("KeyEventImpl-onKeyDown:", i10), new Object[0]);
        if (i10 != 168 && i10 != 169) {
            if (i10 != 259 || keyEvent.getRepeatCount() != 0) {
                return false;
            }
            ActivityBase activityBase = this.f638a;
            if (activityBase != null && Z.a.f().O()) {
                Optional<com.android.camera.module.J> optionalS2 = S();
                if (optionalS2.isPresent() && optionalS2.get().getModuleState().isCreated() && !Z3.a.a() && !Z3.a.b()) {
                    int moduleIndex = optionalS2.get().getModuleIndex();
                    int i15 = 162;
                    if (((moduleIndex != 161 && moduleIndex != 162 && moduleIndex != 164 && moduleIndex != 166 && moduleIndex != 172 && moduleIndex != 176 && moduleIndex != 183 && moduleIndex != 190 && moduleIndex != 214 && moduleIndex != 179 && moduleIndex != 180) || !optionalS2.get().isRecording()) && (interfaceC1108z0A = InterfaceC1108z0.a()) != null) {
                        e0.q qVarF = Z.a.f();
                        if (qVarF.B(qVarF.f21573r) == 163) {
                            i14 = R.string.fys;
                        } else {
                            i14 = R.string.fy_;
                            i15 = 163;
                        }
                        interfaceC1108z0A.ub(i15, activityBase.getResources().getString(i14));
                    }
                }
            }
            return true;
        }
        if (!((keyEvent == null || (device = keyEvent.getDevice()) == null || (name = device.getName()) == null) ? false : Cg.m.P(name, "OM", false))) {
            s(i10, keyEvent);
            return true;
        }
        EnumC2630f enumC2630f = EnumC2630f.f22209a;
        Object[] objArr = {Integer.valueOf(i10 == 168 ? 1 : -1)};
        Optional<com.android.camera.module.J> optionalS3 = S();
        if (!optionalS3.isPresent() || !optionalS3.get().getModuleState().isCreated() || optionalS3.get().getUserEventMgr().isIgnoreTouchEvent()) {
            return true;
        }
        final int moduleIndex2 = optionalS3.get().getModuleIndex();
        Log.d("KeyEventImpl", "onGenericVirtualEvent: event = " + enumC2630f + " action = " + Arrays.toString(objArr), new Object[0]);
        int iIntValue = ((Integer) objArr[0]).intValue();
        final boolean z4 = iIntValue > 0;
        if (moduleIndex2 != 164) {
            if (moduleIndex2 == 167) {
                i11 = 254;
                i12 = 7;
            } else if (moduleIndex2 != 169) {
                if (moduleIndex2 != 180) {
                    i12 = -1;
                    i13 = 240;
                }
                i11 = 254;
                i12 = 7;
            } else {
                i11 = 16777202;
                i12 = 7;
            }
            if (i12 != -1 || i13 == 240) {
                zBooleanValue = false;
            } else {
                Optional<U> map = InterfaceC1065d0.impl().map(new Function() { // from class: A3.o1
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        return Boolean.valueOf(((InterfaceC1065d0) obj).Wb(i12, i13));
                    }
                });
                Boolean bool = Boolean.FALSE;
                if (((Boolean) map.orElse(bool)).booleanValue()) {
                    boolean zBooleanValue2 = ((Boolean) V3.R0.impl().map(new C0607p0(7)).orElse(bool)).booleanValue();
                    if (moduleIndex2 == 164) {
                        zBooleanValue = ((Boolean) InterfaceC1095t.impl().map(new Function() { // from class: A3.I1
                            @Override // java.util.function.Function
                            public final Object apply(Object obj) {
                                return Boolean.valueOf(((InterfaceC1095t) obj).onCustomWheelScroll(null, false, z4, moduleIndex2, 8));
                            }
                        }).orElse(bool)).booleanValue();
                    } else if (moduleIndex2 == 167) {
                        final int iFindIndexOfValue = ((b0.T) Z.a.a().v(b0.T.class)).findIndexOfValue(SessionDescription.SUPPORTED_SDP_VERSION);
                        zBooleanValue = ((Boolean) InterfaceC1094s0.impl().map(new Function() { // from class: A3.H1
                            @Override // java.util.function.Function
                            public final Object apply(Object obj) {
                                return Boolean.valueOf(((InterfaceC1094s0) obj).onCustomWheelScroll(null, iFindIndexOfValue, z4, moduleIndex2, 8));
                            }
                        }).orElse(bool)).booleanValue();
                    } else {
                        if (moduleIndex2 != 169) {
                            if (moduleIndex2 != 180) {
                                if (moduleIndex2 != 225) {
                                }
                            }
                            final int iFindIndexOfValue2 = ((b0.T) Z.a.a().v(b0.T.class)).findIndexOfValue(SessionDescription.SUPPORTED_SDP_VERSION);
                            zBooleanValue = ((Boolean) InterfaceC1094s0.impl().map(new Function() { // from class: A3.H1
                                @Override // java.util.function.Function
                                public final Object apply(Object obj) {
                                    return Boolean.valueOf(((InterfaceC1094s0) obj).onCustomWheelScroll(null, iFindIndexOfValue2, z4, moduleIndex2, 8));
                                }
                            }).orElse(bool)).booleanValue();
                        } else {
                            boolean z7 = C3593b.f29847h;
                            if (C3593b.C0436b.f29857a.r0() && zBooleanValue2) {
                                if (((Boolean) InterfaceC1065d0.impl().map(new C0627t1(2)).orElse(bool)).booleanValue()) {
                                    X3.c.impl().ifPresent(new J1(z4, moduleIndex2, 0));
                                } else if (G(moduleIndex2)) {
                                    InterfaceC1065d0.impl().ifPresent(new Consumer() { // from class: A3.K1
                                        @Override // java.util.function.Consumer
                                        public final void accept(Object obj) {
                                            o3.o oVarD = C0589l2.d(7, 16777206, 2);
                                            oVarD.f27103c = new o3.x();
                                            final boolean z10 = z4;
                                            final int i16 = moduleIndex2;
                                            oVarD.d = new Runnable() { // from class: A3.W1
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    Optional<X3.c> optionalImpl = X3.c.impl();
                                                    final boolean z11 = z10;
                                                    final int i17 = i16;
                                                    optionalImpl.ifPresent(new Consumer() { // from class: A3.i1
                                                        @Override // java.util.function.Consumer
                                                        public final void accept(Object obj2) {
                                                            ((X3.c) obj2).onCustomWheelScroll(null, false, z11, i17, 8);
                                                        }
                                                    });
                                                }
                                            };
                                            ((InterfaceC1065d0) obj).Bd(oVarD);
                                        }
                                    });
                                    G4.a.d("M_fastMotion_", "VALUE_FN_manual_adjust", Boolean.TRUE);
                                }
                                zBooleanValue = true;
                            }
                        }
                        zBooleanValue = false;
                    }
                }
            }
            if (!zBooleanValue || ((Boolean) g.a.f8386a.d(X3.d.class).filter(new X1(moduleIndex2, 0)).map(new Function() { // from class: A3.g1
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    ((X3.d) obj).onCustomWheelScroll(moduleIndex2, z4);
                    return Boolean.TRUE;
                }
            }).orElse(Boolean.FALSE)).booleanValue()) {
                return true;
            }
            LogC.v("KeyEventImpl", A.B2.e(z4 ? 168 : 169, iIntValue, "changeZoomForVirtualEvent: ", "、"), new Object[0]);
            S().filter(new C0709m1(0)).ifPresent(new C0712n1(iIntValue, 0));
            return true;
        }
        i11 = -7;
        i12 = 2;
        i13 = i11;
        if (i12 != -1) {
            zBooleanValue = false;
        }
        if (!zBooleanValue) {
            return true;
        }
        LogC.v("KeyEventImpl", A.B2.e(z4 ? 168 : 169, iIntValue, "changeZoomForVirtualEvent: ", "、"), new Object[0]);
        S().filter(new C0709m1(0)).ifPresent(new C0712n1(iIntValue, 0));
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // V3.InterfaceC1104x0
    @JacocoForceIgnore
    public final boolean onKeyUp(int i10, KeyEvent keyEvent) {
        V3.r rVar;
        byte b4;
        Optional<com.android.camera.module.J> optionalS = S();
        if (!optionalS.isPresent() || !optionalS.get().getModuleState().isCreated() || optionalS.get().getUserEventMgr().isIgnoreTouchEvent()) {
            return false;
        }
        Log.d("KeyEventImpl", C0644w3.i("KeyEventImpl-onKeyUp:", i10), new Object[0]);
        if (i10 == 119) {
            Optional<com.android.camera.module.J> optionalS2 = S();
            if (!optionalS2.isPresent() || !optionalS2.get().getModuleState().isCreated() || Z3.a.a()) {
                return true;
            }
            int moduleIndex = optionalS2.get().getModuleIndex();
            if (moduleIndex != 166) {
                if (moduleIndex != 169) {
                    if (moduleIndex != 176) {
                        if (moduleIndex != 190 && moduleIndex != 203 && moduleIndex != 205 && moduleIndex != 183 && moduleIndex != 184) {
                            switch (moduleIndex) {
                                case 161:
                                case 162:
                                case 163:
                                    break;
                                default:
                                    switch (moduleIndex) {
                                        case 171:
                                            break;
                                        case 172:
                                            if (optionalS2.get().isRecording() || !this.b) {
                                                return true;
                                            }
                                            break;
                                        case 173:
                                            boolean z4 = C3593b.f29847h;
                                            C3593b c3593b = C3593b.C0436b.f29857a;
                                            if (!c3593b.e.g6() && !c3593b.e.h6()) {
                                                return true;
                                            }
                                            break;
                                        default:
                                            return true;
                                    }
                                    break;
                            }
                        }
                    } else {
                        boolean z7 = C3593b.f29847h;
                        if (!C3593b.C0436b.f29857a.e.Y4()) {
                            return true;
                        }
                    }
                } else {
                    boolean z10 = C3593b.f29847h;
                    if (!C3593b.C0436b.f29857a.e.w3()) {
                        return true;
                    }
                }
            } else {
                boolean z11 = C3593b.f29847h;
                if (!C3593b.C0436b.f29857a.X0()) {
                    return true;
                }
            }
            if (optionalS2.get().isRecording() || (rVar = (V3.r) g.a.f8386a.c(V3.r.class)) == null) {
                return true;
            }
            rVar.r4();
            return true;
        }
        if (i10 != 313) {
            if (i10 == 126) {
                InterfaceC1064d interfaceC1064dA = InterfaceC1064d.a();
                if (interfaceC1064dA != null) {
                    interfaceC1064dA.j();
                }
                return true;
            }
            if (i10 == 127) {
                InterfaceC1064d interfaceC1064dA2 = InterfaceC1064d.a();
                if (interfaceC1064dA2 != null) {
                    interfaceC1064dA2.j();
                }
                return true;
            }
            if (i10 == 168) {
                s(168, keyEvent);
                return true;
            }
            if (i10 != 169) {
                return false;
            }
            s(169, keyEvent);
            return true;
        }
        Optional<U> map = V3.Z.impl().map(new C0576j(2));
        Boolean bool = Boolean.FALSE;
        if (!((Boolean) map.orElse(bool)).booleanValue() || !((Boolean) V3.J.impl().map(new C0729t1(keyEvent, 0)).orElse(bool)).booleanValue()) {
            return false;
        }
        ActivityBase activityBase = this.f638a;
        if (Z.a.f().O()) {
            Optional<com.android.camera.module.J> optionalS3 = S();
            if (optionalS3.isPresent() && optionalS3.get().getModuleState().isCreated() && !((Boolean) V3.D0.impl().map(new C0576j(0)).orElse(bool)).booleanValue()) {
                final int moduleIndex2 = optionalS3.get().getModuleIndex();
                String strC = com.android.camera.data.data.o.c();
                boolean z12 = ((Boolean) V3.R0.impl().map(new C0593m1(3)).orElse(bool)).booleanValue() && ((Boolean) InterfaceC1108z0.impl().map(new C0635v(2)).orElse(bool)).booleanValue();
                if ("attr_awb".equals(strC) || "quick_recording".equals(strC) || z12) {
                    Z.a.a().t(C1327v.class).filter(new Predicate() { // from class: A3.v1
                        @Override // java.util.function.Predicate
                        public final boolean test(Object obj) {
                            C1327v c1327v = (C1327v) obj;
                            return !c1327v.B(c1327v.getKey(moduleIndex2));
                        }
                    }).ifPresent(new A.N0(this, 3));
                    strC.getClass();
                    byte b10 = -1;
                    switch (strC.hashCode()) {
                        case -1761466512:
                            if (strC.equals("attr_metering_weight")) {
                                b10 = 0;
                            }
                            break;
                        case -1636599404:
                            if (strC.equals("attr_custom_picturestyle_new")) {
                                b10 = 1;
                            }
                            break;
                        case -1358670757:
                            if (strC.equals("attr_sound_setting_click")) {
                                b10 = 2;
                            }
                            break;
                        case -810034657:
                            if (strC.equals("quick_recording")) {
                                b10 = 3;
                            }
                            break;
                        case -638307611:
                            if (strC.equals("attr_ultra_pixel")) {
                                b4 = 4;
                                b10 = b4;
                            }
                            break;
                        case -486065659:
                            if (strC.equals("attr_format")) {
                                b4 = 5;
                                b10 = b4;
                            }
                            break;
                        case -404445452:
                            if (strC.equals("attr_focus_peak")) {
                                b4 = 6;
                                b10 = b4;
                            }
                            break;
                        case -314394679:
                            if (strC.equals("attr_auto_exposure")) {
                                b4 = 7;
                                b10 = b4;
                            }
                            break;
                        case 103664829:
                            if (strC.equals("attr_super_eis")) {
                                b4 = 8;
                                b10 = b4;
                            }
                            break;
                        case 554312606:
                            if (strC.equals("attr_awb")) {
                                b4 = 9;
                                b10 = b4;
                            }
                            break;
                        case 567072671:
                            if (strC.equals("attr_shutter")) {
                                b10 = 10;
                            }
                            break;
                        case 1075781995:
                            if (strC.equals("attr_ai_audio_pickup_type")) {
                                b4 = 11;
                                b10 = b4;
                            }
                            break;
                        case 1270407407:
                            if (strC.equals("attr_exposure_feedback")) {
                                b10 = 12;
                            }
                            break;
                        case 2062858066:
                            if (strC.equals("attr_leica_style")) {
                                b10 = 13;
                            }
                            break;
                        case 2139335730:
                            if (strC.equals("attr_picture_ration")) {
                                b4 = 14;
                                b10 = b4;
                            }
                            break;
                    }
                    switch (b10) {
                        case 0:
                            activityBase.Wi(CameraPreferenceActivity.class, CameraCapturePreferenceFragment.class.getName(), "pref_metering_weight", true);
                            G4.a.f("goto_settings", strC, "grip", "none");
                            return true;
                        case 1:
                            C1426a.f11683a = "grip";
                            if (moduleIndex2 == 167 && ((b0.V) Z.a.a().v(b0.V.class)).getComponentValue(167).equals("JPEG")) {
                                InterfaceC1065d0.impl().ifPresent(new C0563g1(15));
                                G4.a.f("menu_mode", strC, "grip", "none");
                            }
                            C1426a.f11683a = null;
                            break;
                        case 2:
                            activityBase.Wi(PreferenceExtraActivity.class, SoundSettingFragment.class.getName(), null, false);
                            G4.a.f("goto_settings", strC, "grip", "none");
                            break;
                        case 3:
                            if (moduleIndex2 != 162 && z12) {
                                Z.a.f().f21575t = "quick_video_handle_key";
                                if (moduleIndex2 == 229) {
                                    V3.B.impl().ifPresent(new C0563g1(16));
                                } else {
                                    InterfaceC1108z0.impl().ifPresent(new A.P0(12));
                                }
                                x0(keyEvent, "start_recording");
                            } else if (moduleIndex2 == 162 && (optionalS3.get() instanceof VideoModule)) {
                                ((VideoModule) optionalS3.get()).onKeyDown(27, keyEvent);
                            }
                            G4.a.f("menu_mode", strC, "grip", "none");
                            break;
                        case 4:
                            C1426a.f11683a = "grip";
                            Z.a.a().t(C1293d0.class).ifPresent(new T3(moduleIndex2, 1));
                            G4.a.f("menu_mode", strC, "grip", "none");
                            C1426a.f11683a = null;
                            break;
                        case 5:
                            if (TopEditorHelperKt.supportedConfigItem(moduleIndex2, 237)) {
                                Z.a.a().t(b0.V.class).ifPresent(new C0721q1(moduleIndex2, 0));
                            }
                            G4.a.f("menu_mode", strC, "grip", "none");
                            break;
                        case 6:
                            int i11 = R.string.gt0;
                            C1426a.f11683a = "grip";
                            if (moduleIndex2 == 180 || moduleIndex2 == 167 || moduleIndex2 == 164) {
                                V3.B.impl().ifPresent(new A.r(13));
                                Resources resources = activityBase.getResources();
                                if (!com.android.camera.data.data.o.W(moduleIndex2)) {
                                    i11 = R.string.gsz;
                                }
                                V3.c1.impl().ifPresent(new C0707m(resources.getString(i11, activityBase.getResources().getString(R.string.g6b)), 2));
                                G4.a.f("menu_mode", strC, "grip", "none");
                            }
                            C1426a.f11683a = null;
                            break;
                        case 7:
                            if (TopEditorHelperKt.supportedConfigItem(moduleIndex2, 214)) {
                                Z.a.a().t(b0.K.class).ifPresent(new C0719q(moduleIndex2, 3));
                            }
                            break;
                        case 8:
                            int i12 = R.string.gt0;
                            if (TopEditorHelperKt.supportedConfigItem(moduleIndex2, 218)) {
                                V3.B.impl().ifPresent(new C0534a2(12));
                                V3.j1.impl().ifPresent(new C0587l0(25));
                                Resources resources2 = activityBase.getResources();
                                if (!com.android.camera.data.data.v.P(moduleIndex2)) {
                                    i12 = R.string.gsz;
                                }
                                V3.c1.impl().ifPresent(new C0723r1(resources2.getString(i12, activityBase.getResources().getString(R.string.fdh)), 0));
                            } else if (TopEditorHelperKt.supportedConfigItem(moduleIndex2, 165)) {
                                Z.a.i().t(C2291D.class).ifPresent(new C0726s1(this, moduleIndex2, 0));
                            }
                            G4.a.f("menu_mode", strC, "grip", "none");
                            break;
                        case 9:
                            b0.U0 u02 = (b0.U0) Z.a.a().v(b0.U0.class);
                            if (moduleIndex2 == 167 || moduleIndex2 == 180 || moduleIndex2 == 164) {
                                if (G(moduleIndex2)) {
                                    InterfaceC1094s0.impl().ifPresent(new B(u02, 1));
                                }
                            } else if (moduleIndex2 == 169 && z12) {
                                if (((Boolean) InterfaceC1065d0.impl().map(new C0(1)).orElse(bool)).booleanValue()) {
                                    X3.c.impl().ifPresent(new C0741x1(u02, 0));
                                } else if (G(moduleIndex2)) {
                                    InterfaceC1065d0.impl().ifPresent(new A.N0(u02, 2));
                                    G4.a.d("M_fastMotion_", "VALUE_FN_manual_adjust", Boolean.TRUE);
                                }
                            }
                            G4.a.f("menu_mode", strC, "grip", "none");
                            break;
                        case 10:
                            if (optionalS3.get() instanceof Camera2Module) {
                                String[] stringArray = Global.getApplication().getResources().getStringArray(O9.a.pref_camera_handle_function_customize_snap_entryvalues);
                                String str = com.android.camera.data.data.o.e().equals(stringArray[0]) ? stringArray[1] : stringArray[0];
                                LogU.i("GlobalUtil", "setCameraHandleSnapFunction: " + str);
                                e0.q qVarF = Z.a.f();
                                qVarF.f();
                                qVarF.q("pref_camera_handle_snap", str);
                                qVarF.b();
                                V3.c1.impl().ifPresent(new N0(activityBase.getResources().getString(R.string.gt0, activityBase.getResources().getString(com.android.camera.data.data.o.e().equals(activityBase.getResources().getString(R.string.f65)) ? R.string.f63 : R.string.f62)), 1));
                                G4.a.f("goto_settings", strC, "grip", "none");
                            }
                            break;
                        case 11:
                            if ((moduleIndex2 == 180 || moduleIndex2 == 164) && !C2792a.g()) {
                                InterfaceC1065d0.impl().ifPresent(new C0727t(12));
                                G4.a.f("menu_mode", strC, "grip", "none");
                            }
                            break;
                        case 12:
                            C1426a.f11683a = "grip";
                            if (moduleIndex2 == 180 || moduleIndex2 == 167 || moduleIndex2 == 164) {
                                V3.B.impl().ifPresent(new C0668c(13));
                                V3.c1.impl().ifPresent(new C0732u1(activityBase.getResources().getString(com.android.camera.data.data.o.U(moduleIndex2) ? R.string.gt0 : R.string.gsz, activityBase.getResources().getString(R.string.g6a)), 0));
                                G4.a.f("menu_mode", strC, "grip", "none");
                            }
                            C1426a.f11683a = null;
                            break;
                        case 13:
                            V3.e1.impl().ifPresent(new C0742y(10));
                            break;
                        case 14:
                            if (TopEditorHelperKt.supportedConfigItem(moduleIndex2, 210)) {
                                Z.a.a().t(b0.U.class).ifPresent(new C0718p1(moduleIndex2, 0));
                            }
                            break;
                    }
                }
                return true;
            }
        }
        return true;
    }

    @Override // S3.a
    public final void registerProtocol() {
        g.a.f8386a.a(InterfaceC1104x0.class, this);
    }

    public final void s(int i10, KeyEvent keyEvent) {
        Optional<com.android.camera.module.J> optionalS = S();
        if (optionalS.isPresent()) {
            com.android.camera.module.J j10 = optionalS.get();
            int repeatCount = keyEvent.getRepeatCount();
            if (((com.android.camera.data.data.h.T0(j10.getModuleIndex()) && j10.isRecording() && repeatCount >= 0) || this.f639c || this.d) && j10.isZoomEnabled() && !com.android.camera.data.data.j.V()) {
                InterfaceC1098u0.impl().filter(new C0662a1(i10)).ifPresent(new C0655z(keyEvent, 3));
                if (keyEvent.getAction() == 0) {
                    if (i10 != 168) {
                        if (i10 == 169) {
                            if (this.d) {
                                return;
                            } else {
                                this.d = true;
                            }
                        }
                    } else if (this.f639c) {
                        return;
                    } else {
                        this.f639c = true;
                    }
                } else if (keyEvent.getAction() == 1) {
                    if (i10 == 168) {
                        this.f639c = false;
                    } else if (i10 == 169) {
                        this.d = false;
                    }
                }
                InterfaceC1160a.impl().ifPresent(new O0(i10, keyEvent, 1));
                return;
            }
            int moduleIndex = j10.getModuleIndex();
            boolean z4 = com.android.camera.module.L.m(moduleIndex) && com.android.camera.data.data.h.W0(moduleIndex);
            if (keyEvent.getAction() == 0) {
                if ((z4 || ((Boolean) V3.J.impl().map(new C0738w1(keyEvent, 0)).orElse(Boolean.FALSE)).booleanValue()) && keyEvent.getRepeatCount() < 2) {
                    this.e = true;
                    return;
                }
            } else if (keyEvent.getAction() == 1 && this.e) {
                if (com.android.camera.module.L.j() && ((Boolean) V3.J.impl().map(new A1(0, keyEvent)).orElse(Boolean.FALSE)).booleanValue()) {
                    m(i10, j10);
                    this.e = false;
                    return;
                } else {
                    n(i10, j10);
                    x0(keyEvent, "zoom");
                    this.e = false;
                    return;
                }
            }
            this.e = false;
            B(keyEvent, i10, j10, j10.getModuleIndex(), false);
        }
    }

    @Override // S3.a
    public final void unRegisterProtocol() {
        g.a.f8386a.b(InterfaceC1104x0.class, this);
    }
}
