package b0;

import A.C0644w3;
import P5.C0996g;
import P5.C0998h;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.Size;
import androidx.annotation.NonNull;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.xiaomi.camera.basic.Global;
import d6.C2215h;
import j6.C2801f;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import w7.C3593b;

/* JADX INFO: renamed from: b0.d0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1293d0 extends com.android.camera.data.data.c implements com.android.camera.data.data.k, com.android.camera.data.data.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f11271a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f11272c;
    public int d;
    public C0996g e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f11273f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f11274g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Boolean f11275h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Boolean f11276i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Boolean f11277j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Boolean f11278k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Boolean f11279l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f11280m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public e6.y f11281n;

    public final boolean A() {
        return !com.android.camera.data.data.c.VALUE_OFF.equals(getComponentValue(this.mCurrentMode));
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void B(int i10, int i11, C0996g c0996g) {
        this.f11280m = C0998h.p0(c0996g);
        this.mCurrentMode = i10;
        ArrayList arrayList = new ArrayList();
        if (c0996g != null) {
            if (i10 == 163) {
                boolean z4 = C3593b.f29847h;
                C3593b.C0436b.f29857a.z();
            } else if (i10 == 167) {
                int iR = C0998h.R(c0996g);
                boolean z7 = C3593b.f29847h;
                C3593b c3593b = C3593b.C0436b.f29857a;
                String strQ = C0998h.Q(c0996g);
                c3593b.getClass();
                Size sizeL = C3593b.l(strQ);
                boolean zZ3 = C0998h.z3(c0996g, sizeL);
                if (!zZ3 && ((f0.T) Z.a.i().v(f0.Y.class)).isSwitchOn(i10)) {
                    zZ3 = C0998h.z3(F3.f.T().O(F3.f.T().x()), sizeL);
                }
                if (iR > -1 && zZ3) {
                    if (iR == 1) {
                        i(arrayList);
                    } else if (iR == 2) {
                        k(arrayList);
                    } else if (iR == 3) {
                        g(arrayList);
                    } else if (iR != 4) {
                        if (iR == 6) {
                            h(arrayList);
                        } else if (iR != 7) {
                            Log.d("ComponentConfigUltraPixel", C0644w3.i("Unknown rearPixel index: ", iR), new Object[0]);
                        } else {
                            Resources resources = Global.getContext().getResources();
                            com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
                            dVar.f12793c = -1;
                            dVar.d = -1;
                            dVar.e = -1;
                            dVar.f12794f = -1;
                            dVar.f12797i = -1;
                            dVar.f12798j = -1;
                            dVar.f12799k = -1;
                            dVar.f12814z = 0;
                            dVar.f12804p = com.android.camera.data.data.c.VALUE_OFF;
                            c4.j jVar = c4.i.f11670a;
                            dVar.f12793c = jVar.P("PIXEL_8", true);
                            dVar.f12794f = jVar.P("PIXEL_8", true);
                            dVar.f12795g = jVar.P("PIXEL_8", false);
                            int i12 = O9.f.pref_menu_ultra_pixel_photography;
                            dVar.f12802n = resources.getString(i12, resources.getString(O9.f.tip_ultra_pixel_8M));
                            dVar.f12810v = resources.getString(O9.f.accessibility_ultra_pixel_8mp);
                            com.android.camera.data.data.d dVarB = A.P.b(arrayList, dVar);
                            dVarB.f12793c = -1;
                            dVarB.d = -1;
                            dVarB.e = -1;
                            dVarB.f12794f = -1;
                            dVarB.f12797i = -1;
                            dVarB.f12798j = -1;
                            dVarB.f12799k = -1;
                            dVarB.f12814z = 0;
                            dVarB.f12804p = "REARx8";
                            dVarB.f12793c = jVar.P("REARx8", false);
                            dVarB.f12794f = jVar.P("REARx8", true);
                            dVarB.f12795g = jVar.P("REARx8", false);
                            dVarB.f12802n = resources.getString(i12, resources.getString(O9.f.tip_ultra_pixel_32M));
                            dVarB.f12810v = resources.getString(O9.f.accessibility_ultra_pixel_32mp);
                            arrayList.add(dVarB);
                            q("REARx8");
                        }
                    } else if (p()) {
                        Resources resources2 = Global.getContext().getResources();
                        com.android.camera.data.data.d dVar2 = new com.android.camera.data.data.d();
                        dVar2.f12793c = -1;
                        dVar2.d = -1;
                        dVar2.e = -1;
                        dVar2.f12794f = -1;
                        dVar2.f12797i = -1;
                        dVar2.f12798j = -1;
                        dVar2.f12799k = -1;
                        dVar2.f12814z = 0;
                        dVar2.f12804p = com.android.camera.data.data.c.VALUE_OFF;
                        c4.j jVar2 = c4.i.f11670a;
                        dVar2.f12793c = jVar2.P("PIXEL_12_5", true);
                        dVar2.e = jVar2.P("PIXEL_12_5", true);
                        dVar2.f12794f = jVar2.P("PIXEL_12_5", true);
                        dVar2.f12795g = jVar2.P("PIXEL_12_5", false);
                        int i13 = O9.f.pref_menu_ultra_pixel_photography;
                        dVar2.f12802n = resources2.getString(i13, resources2.getString(O9.f.tip_ultra_pixel_12_5M));
                        dVar2.f12810v = resources2.getString(O9.f.accessibility_ultra_pixel_12_5mp);
                        com.android.camera.data.data.d dVarB2 = A.P.b(arrayList, dVar2);
                        dVarB2.f12793c = -1;
                        dVarB2.d = -1;
                        dVarB2.e = -1;
                        dVarB2.f12794f = -1;
                        dVarB2.f12797i = -1;
                        dVarB2.f12798j = -1;
                        dVarB2.f12799k = -1;
                        dVarB2.f12814z = 0;
                        dVarB2.f12804p = "REARx5";
                        dVarB2.f12793c = jVar2.P("REARx5", true);
                        dVarB2.e = jVar2.P("REARx5", true);
                        dVarB2.f12794f = jVar2.P("REARx5", true);
                        dVarB2.f12795g = jVar2.P("REARx5", false);
                        dVarB2.f12802n = resources2.getString(i13, resources2.getString(O9.f.tip_ultra_pixel_50M));
                        dVarB2.f12810v = resources2.getString(O9.f.accessibility_ultra_pixel_50mp);
                        com.android.camera.data.data.d dVarB3 = A.P.b(arrayList, dVarB2);
                        dVarB3.f12793c = -1;
                        dVarB3.d = -1;
                        dVarB3.e = -1;
                        dVarB3.f12794f = -1;
                        dVarB3.f12797i = -1;
                        dVarB3.f12798j = -1;
                        dVarB3.f12799k = -1;
                        dVarB3.f12814z = 0;
                        dVarB3.f12804p = "REARx7";
                        dVarB3.f12793c = jVar2.P("REARx7", true);
                        dVarB3.e = jVar2.P("REARx7", true);
                        dVarB3.f12795g = jVar2.P("REARx7", false);
                        dVarB3.f12794f = jVar2.P("REARx7", true);
                        dVarB3.f12802n = resources2.getString(i13, resources2.getString(O9.f.tip_ultra_pixel_XXXM));
                        dVarB3.f12810v = resources2.getString(O9.f.accessibility_ultra_pixel_xxxmp);
                        arrayList.add(dVarB3);
                        q("REARx5");
                    } else {
                        j(arrayList);
                    }
                }
            } else if (i10 == 175 && i11 == 0) {
                boolean z10 = C3593b.f29847h;
                String strW0 = C3593b.C0436b.f29857a.e.w0();
                if (!TextUtils.isEmpty(strW0)) {
                    char cCharAt = strW0.charAt(0);
                    int i14 = Character.isDigit(cCharAt) ? Integer.parseInt(String.valueOf(cCharAt)) : -1;
                    if (C0998h.u2(c0996g) && Z.a.i().B()) {
                        i14 = 6;
                    }
                    if (i14 > -1) {
                        if (i14 == 1) {
                            i(arrayList);
                        } else if (i14 == 2) {
                            k(arrayList);
                        } else if (i14 == 3) {
                            g(arrayList);
                        } else if (i14 == 4) {
                            j(arrayList);
                        } else if (i14 == 6) {
                            h(arrayList);
                        }
                    }
                }
            }
        }
        this.mItems = Collections.unmodifiableList(arrayList);
        if (!this.mItems.isEmpty()) {
            this.f11273f = c0996g != null && c0996g.w0();
        }
        if (this.f11273f) {
            e6.y yVar = null;
            if (c0996g != null) {
                if (c0996g.f7408w == null) {
                    if (c0996g.w0()) {
                        ArrayList<e6.y> arrayListA = e6.y.a((int[]) d6.K.g(c0996g.d, C2215h.f20955P3, d6.K.f20871a));
                        if (arrayListA.isEmpty()) {
                            if (c0996g.f7094E6 == null) {
                                e6.y yVar2 = new e6.y();
                                c0996g.f7094E6 = yVar2;
                                yVar2.f21651a = 0;
                                yVar2.b = 800;
                                yVar2.f21652c = 700;
                            }
                            c0996g.f7408w = c0996g.f7094E6;
                        } else {
                            Log.d("CameraCapabilities", "getUltraPixelCaptureDuration: " + Arrays.toString(arrayListA.toArray()), new Object[0]);
                            for (e6.y yVar3 : arrayListA) {
                                if ((C2801f.a() && yVar3.f21651a == 1) || (!C2801f.a() && yVar3.f21651a == 0)) {
                                    yVar = yVar3;
                                    break;
                                }
                            }
                            if (yVar == null) {
                                yVar = (e6.y) arrayListA.get(0);
                            }
                            c0996g.f7408w = yVar;
                        }
                    } else {
                        if (c0996g.f7094E6 == null) {
                            e6.y yVar4 = new e6.y();
                            c0996g.f7094E6 = yVar4;
                            yVar4.f21651a = 0;
                            yVar4.b = 800;
                            yVar4.f21652c = 700;
                        }
                        c0996g.f7408w = c0996g.f7094E6;
                    }
                }
                yVar = c0996g.f7408w;
            }
            if (yVar == null) {
                yVar = new e6.y();
                yVar.f21651a = 0;
                yVar.b = 800;
                yVar.f21652c = 700;
            }
            yVar.b = Wb.f.e("camera.debug.test.duration", yVar.b);
            yVar.f21652c = Wb.f.e("camera.debug.test.duration_save", yVar.f21652c);
            this.f11281n = yVar;
        }
    }

    public final void C() {
        setComponentValue(this.mCurrentMode, com.android.camera.data.data.c.VALUE_OFF);
    }

    public final void D(String str) {
        setComponentValue(this.mCurrentMode, str);
    }

    @JacocoForceIgnore
    public final void E(int i10, C0996g c0996g) {
        if (isEmpty() || this.mItems.size() < 2) {
            B(175, i10, c0996g);
        }
        if (isEmpty()) {
            Log.e("UltraPixel:", "CameraCapabilities not supported", new Object[0]);
        } else {
            setComponentValue(175, m());
        }
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.android.camera.data.data.p
    public final void c(com.android.camera.data.data.t tVar) {
        com.android.camera.data.data.t tVar2 = tVar;
        this.f11280m = false;
        this.f11274g = C0998h.P0(tVar2.f12822c);
        this.f11275h = null;
        this.f11276i = null;
        this.f11278k = null;
        this.f11279l = null;
        this.mItems = Collections.emptyList();
        this.f11273f = false;
        this.f11281n = null;
        if (tVar2.b == 0) {
            this.e = tVar2.f12822c;
        }
        if (isSupportMode(tVar2.f12821a)) {
            B(tVar2.f12821a, tVar2.b, tVar2.f12822c);
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportUltraPixel108M", type = 0)
    public final void g(ArrayList arrayList) {
        Resources resources = Global.getContext().getResources();
        com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
        dVar.f12793c = -1;
        dVar.d = -1;
        dVar.e = -1;
        dVar.f12794f = -1;
        dVar.f12797i = -1;
        dVar.f12798j = -1;
        dVar.f12799k = -1;
        dVar.f12814z = 0;
        dVar.f12804p = com.android.camera.data.data.c.VALUE_OFF;
        c4.j jVar = c4.i.f11670a;
        dVar.f12793c = jVar.P("PIXEL_12", true);
        dVar.f12794f = jVar.P("PIXEL_12", true);
        dVar.f12795g = jVar.P("PIXEL_12", false);
        int i10 = O9.f.pref_menu_ultra_pixel_photography;
        dVar.f12802n = resources.getString(i10, resources.getString(O9.f.tip_ultra_pixel_12M));
        dVar.f12810v = resources.getString(O9.f.accessibility_ultra_pixel_12mp);
        com.android.camera.data.data.d dVarB = A.P.b(arrayList, dVar);
        dVarB.f12793c = -1;
        dVarB.d = -1;
        dVarB.e = -1;
        dVarB.f12794f = -1;
        dVarB.f12797i = -1;
        dVarB.f12798j = -1;
        dVarB.f12799k = -1;
        dVarB.f12814z = 0;
        dVarB.f12804p = "REARx3";
        dVarB.f12793c = jVar.P("REARx3", true);
        dVarB.f12794f = jVar.P("REARx3", true);
        dVarB.f12795g = jVar.P("REARx3", false);
        dVarB.f12802n = resources.getString(i10, resources.getString(O9.f.tip_ultra_pixel_108M));
        dVarB.f12810v = resources.getString(O9.f.accessibility_ultra_pixel_108mp);
        arrayList.add(dVarB);
        q("REARx3");
    }

    @Override // com.android.camera.data.data.c
    public final String getComponentValue(int i10) {
        String componentValue = super.getComponentValue(i10);
        if (this.mItems != null && this.mItems.size() > 1 && p() && !this.f11280m && "REARx7".equals(componentValue)) {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.z();
            componentValue = m();
            Z.a.i().F(false);
            setComponentValue(i10, componentValue);
        }
        return (this.mItems == null || this.mItems.size() != 2 || componentValue.equals(com.android.camera.data.data.c.VALUE_OFF) || componentValue.equals(m())) ? componentValue : m();
    }

    @Override // com.android.camera.data.data.c
    @NonNull
    public final String getDefaultValue(int i10) {
        return com.android.camera.data.data.c.VALUE_OFF;
    }

    @Override // com.android.camera.data.data.c
    public final int getDisplayTitleString() {
        return this.d;
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final List<com.android.camera.data.data.d> getItems() {
        return this.mItems;
    }

    @Override // com.android.camera.data.data.c
    public final String getKey(int i10) {
        if (i10 == 175) {
            return "pref_camera_ultra_pixel";
        }
        String strI = C0644w3.i("pref_camera_ultra_pixel_", i10);
        return com.android.camera.data.data.h.o0() ? com.android.camera.data.data.c.getKey4ExternalScreen(strI) : strI;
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
        return "ComponentConfigUltraPixel";
    }

    @JacocoIgnore(ignore = false, key = "isSupportPixelModeCustomSize", type = 2)
    public final void h(ArrayList arrayList) {
        Resources resources = Global.getContext().getResources();
        com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
        dVar.f12793c = -1;
        dVar.d = -1;
        dVar.e = -1;
        dVar.f12794f = -1;
        dVar.f12797i = -1;
        dVar.f12798j = -1;
        dVar.f12799k = -1;
        dVar.f12814z = 0;
        dVar.f12804p = com.android.camera.data.data.c.VALUE_OFF;
        c4.j jVar = c4.i.f11670a;
        dVar.f12793c = jVar.P("PIXEL_12_5", true);
        dVar.f12794f = jVar.P("PIXEL_12_5", true);
        dVar.f12795g = jVar.P("PIXEL_12_5", false);
        int i10 = O9.f.pref_menu_ultra_pixel_photography;
        dVar.f12802n = resources.getString(i10, resources.getString(O9.f.tip_ultra_pixel_12_5M));
        dVar.f12810v = resources.getString(O9.f.accessibility_ultra_pixel_12_5mp);
        com.android.camera.data.data.d dVarB = A.P.b(arrayList, dVar);
        dVarB.f12793c = -1;
        dVarB.d = -1;
        dVarB.e = -1;
        dVarB.f12794f = -1;
        dVarB.f12797i = -1;
        dVarB.f12798j = -1;
        dVarB.f12799k = -1;
        dVarB.f12814z = 0;
        dVarB.f12804p = "REARx7";
        dVarB.f12793c = jVar.P("REARx7", true);
        dVarB.f12794f = jVar.P("REARx7", true);
        dVarB.f12795g = jVar.P("REARx7", false);
        dVarB.f12802n = resources.getString(i10, resources.getString(O9.f.tip_ultra_pixel_XXXM));
        dVarB.f12810v = resources.getString(O9.f.accessibility_ultra_pixel_xxxmp);
        arrayList.add(dVarB);
        q("REARx7");
    }

    @JacocoIgnore(ignore = false, key = "isSupportUltraPixel48M", type = 0)
    public final void i(ArrayList arrayList) {
        Resources resources = Global.getContext().getResources();
        com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
        dVar.f12793c = -1;
        dVar.d = -1;
        dVar.e = -1;
        dVar.f12794f = -1;
        dVar.f12797i = -1;
        dVar.f12798j = -1;
        dVar.f12799k = -1;
        dVar.f12814z = 0;
        dVar.f12804p = com.android.camera.data.data.c.VALUE_OFF;
        c4.j jVar = c4.i.f11670a;
        dVar.f12793c = jVar.P("PIXEL_12", true);
        dVar.f12794f = jVar.P("PIXEL_12", true);
        dVar.f12795g = jVar.P("PIXEL_12", false);
        int i10 = O9.f.pref_menu_ultra_pixel_photography;
        dVar.f12802n = resources.getString(i10, resources.getString(O9.f.tip_ultra_pixel_12M));
        dVar.f12810v = resources.getString(O9.f.accessibility_ultra_pixel_12mp);
        com.android.camera.data.data.d dVarB = A.P.b(arrayList, dVar);
        dVarB.f12793c = -1;
        dVarB.d = -1;
        dVarB.e = -1;
        dVarB.f12794f = -1;
        dVarB.f12797i = -1;
        dVarB.f12798j = -1;
        dVarB.f12799k = -1;
        dVarB.f12814z = 0;
        dVarB.f12804p = "REARx2";
        dVarB.f12793c = jVar.P("REARx2", true);
        dVarB.f12794f = jVar.P("REARx2", true);
        dVarB.f12795g = jVar.P("REARx2", false);
        dVarB.f12802n = resources.getString(i10, resources.getString(O9.f.tip_ultra_pixel_48M));
        dVarB.f12810v = resources.getString(O9.f.accessibility_ultra_pixel_48mp);
        arrayList.add(dVarB);
        q("REARx2");
    }

    @Override // com.android.camera.data.data.c
    public final boolean isShowText() {
        return false;
    }

    @Override // com.android.camera.data.data.c
    public final boolean isSupportMode(int i10) {
        if (i10 != 163) {
            return i10 == 167 || i10 == 175;
        }
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.z();
        return false;
    }

    @Override // com.android.camera.data.data.c
    public final boolean isSwitchOn(int i10) {
        return !com.android.camera.data.data.c.VALUE_OFF.equals(getComponentValue(i10));
    }

    @JacocoIgnore(ignore = false, key = "isSupportUltraPixel50M", type = 0)
    public final void j(ArrayList arrayList) {
        Resources resources = Global.getContext().getResources();
        com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
        dVar.f12793c = -1;
        dVar.d = -1;
        dVar.e = -1;
        dVar.f12794f = -1;
        dVar.f12797i = -1;
        dVar.f12798j = -1;
        dVar.f12799k = -1;
        dVar.f12814z = 0;
        dVar.f12804p = com.android.camera.data.data.c.VALUE_OFF;
        c4.j jVar = c4.i.f11670a;
        dVar.f12793c = jVar.P("PIXEL_12_5", true);
        dVar.e = jVar.P("PIXEL_12_5", true);
        dVar.f12794f = jVar.P("PIXEL_12_5", true);
        dVar.f12795g = jVar.P("PIXEL_12_5", false);
        int i10 = O9.f.pref_menu_ultra_pixel_photography;
        dVar.f12802n = resources.getString(i10, resources.getString(O9.f.tip_ultra_pixel_12_5M));
        dVar.f12810v = resources.getString(O9.f.accessibility_ultra_pixel_12_5mp);
        com.android.camera.data.data.d dVarB = A.P.b(arrayList, dVar);
        dVarB.f12793c = -1;
        dVarB.d = -1;
        dVarB.e = -1;
        dVarB.f12794f = -1;
        dVarB.f12797i = -1;
        dVarB.f12798j = -1;
        dVarB.f12799k = -1;
        dVarB.f12814z = 0;
        dVarB.f12804p = "REARx5";
        dVarB.f12793c = jVar.P("REARx5", true);
        dVarB.e = jVar.P("REARx5", true);
        dVarB.f12794f = jVar.P("REARx5", true);
        dVarB.f12795g = jVar.P("REARx5", false);
        dVarB.f12802n = resources.getString(i10, resources.getString(O9.f.tip_ultra_pixel_50M));
        dVarB.f12810v = resources.getString(O9.f.accessibility_ultra_pixel_50mp);
        arrayList.add(dVarB);
        q("REARx5");
    }

    @JacocoIgnore(ignore = false, key = "isSupportUltraPixel64M", type = 0)
    public final void k(ArrayList arrayList) {
        Resources resources = Global.getContext().getResources();
        com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
        dVar.f12793c = -1;
        dVar.d = -1;
        dVar.e = -1;
        dVar.f12794f = -1;
        dVar.f12797i = -1;
        dVar.f12798j = -1;
        dVar.f12799k = -1;
        dVar.f12814z = 0;
        dVar.f12804p = com.android.camera.data.data.c.VALUE_OFF;
        c4.j jVar = c4.i.f11670a;
        dVar.f12793c = jVar.P("PIXEL_16", true);
        dVar.f12794f = jVar.P("PIXEL_16", true);
        dVar.f12795g = jVar.P("PIXEL_16", false);
        int i10 = O9.f.pref_menu_ultra_pixel_photography;
        dVar.f12802n = resources.getString(i10, resources.getString(O9.f.tip_ultra_pixel_16M));
        dVar.f12810v = resources.getString(O9.f.accessibility_ultra_pixel_16mp);
        com.android.camera.data.data.d dVarB = A.P.b(arrayList, dVar);
        dVarB.f12793c = -1;
        dVarB.d = -1;
        dVarB.e = -1;
        dVarB.f12794f = -1;
        dVarB.f12797i = -1;
        dVarB.f12798j = -1;
        dVarB.f12799k = -1;
        dVarB.f12814z = 0;
        dVarB.f12804p = "REARx1";
        dVarB.f12793c = jVar.P("REARx1", false);
        dVarB.f12794f = jVar.P("REARx1", true);
        dVarB.f12795g = jVar.P("REARx1", false);
        dVarB.f12802n = resources.getString(i10, resources.getString(O9.f.tip_ultra_pixel_64M));
        dVarB.f12810v = resources.getString(O9.f.accessibility_ultra_pixel_64mp);
        arrayList.add(dVarB);
        q("REARx1");
    }

    public final String l(int i10) {
        int i11;
        if (this.mItems == null || this.mItems.isEmpty()) {
            return null;
        }
        String componentValue = getComponentValue(i10);
        for (int i12 = 0; i12 < this.mItems.size(); i12++) {
            if (TextUtils.equals(this.mItems.get(i12).f12804p, componentValue) && (i11 = i12 + 1) < this.mItems.size()) {
                return this.mItems.get(i11).f12804p;
            }
        }
        return this.mItems.get(0).f12804p;
    }

    public final String m() {
        return this.mItems.get(1).f12804p;
    }

    public final String n() {
        boolean z4;
        int iR = C0998h.R(this.e);
        if (C0998h.u2(this.e) && Z.a.i().B()) {
            iR = 6;
        }
        if (this.mCurrentMode != 175) {
            C3593b.C0436b.f29857a.z();
            z4 = false;
        } else {
            z4 = true;
        }
        Resources resources = Global.getContext().getResources();
        switch (iR) {
            case 1:
                return !z4 ? String.format(resources.getString(O9.f.tip_ultra_pixel_50M_off), resources.getString(O9.f.tip_ultra_pixel_48M)) : String.format(resources.getString(O9.f.tip_ultra_pixel_50M_format), resources.getString(O9.f.tip_ultra_pixel_48M));
            case 2:
                return !z4 ? String.format(resources.getString(O9.f.tip_ultra_pixel_50M_off), resources.getString(O9.f.tip_ultra_pixel_64M)) : String.format(resources.getString(O9.f.tip_ultra_pixel_50M_format), resources.getString(O9.f.tip_ultra_pixel_64M));
            case 3:
                return !z4 ? String.format(resources.getString(O9.f.tip_ultra_pixel_50M_off), resources.getString(O9.f.tip_ultra_pixel_108M)) : String.format(resources.getString(O9.f.tip_ultra_pixel_50M_format), resources.getString(O9.f.tip_ultra_pixel_108M));
            case 4:
                return !z4 ? String.format(resources.getString(O9.f.tip_ultra_pixel_50M_off), resources.getString(O9.f.tip_ultra_pixel_50M)) : String.format(resources.getString(O9.f.tip_ultra_pixel_50M_format), resources.getString(O9.f.tip_ultra_pixel_50M));
            case 5:
                return !z4 ? String.format(resources.getString(O9.f.tip_ultra_pixel_50M_off), resources.getString(O9.f.tip_ultra_pixel_100M)) : String.format(resources.getString(O9.f.tip_ultra_pixel_50M_format), resources.getString(O9.f.tip_ultra_pixel_100M));
            case 6:
                return !z4 ? String.format(resources.getString(O9.f.tip_ultra_pixel_50M_off), resources.getString(O9.f.tip_ultra_pixel_XXXM)) : String.format(resources.getString(O9.f.tip_ultra_pixel_50M_format), resources.getString(O9.f.tip_ultra_pixel_XXXM));
            case 7:
                return !z4 ? String.format(resources.getString(O9.f.tip_ultra_pixel_50M_off), resources.getString(O9.f.tip_ultra_pixel_32M)) : String.format(resources.getString(O9.f.tip_ultra_pixel_50M_format), resources.getString(O9.f.tip_ultra_pixel_32M));
            default:
                return "";
        }
    }

    @JacocoForceIgnore
    public final int[] o() {
        int iR = C0998h.R(this.e);
        c4.j jVar = c4.i.f11670a;
        int[] iArr = {jVar.P("REARx2", true), jVar.P("REARx2", true)};
        if (r()) {
            iR = 6;
        }
        switch (iR) {
            case 1:
                return new int[]{jVar.P("REARx2", true), jVar.P("REARx2", true)};
            case 2:
                return new int[]{jVar.P("REARx1", false), jVar.P("REARx1", false)};
            case 3:
                return new int[]{jVar.P("REARx3", true), jVar.P("REARx3", true)};
            case 4:
                return new int[]{jVar.P("REARx5", true), jVar.P("REARx5", true)};
            case 5:
                return new int[]{jVar.P("PIXEL_100", true), jVar.P("PIXEL_100", true)};
            case 6:
                return C3593b.C0436b.f29857a.v1() ? new int[]{jVar.P("REARx7", true), jVar.P("REARx7", true)} : new int[]{jVar.P("REARx7", true), jVar.P("REARx7", true)};
            case 7:
                return new int[]{jVar.P("REARx8", false), jVar.P("REARx8", false)};
            default:
                return iArr;
        }
    }

    public final boolean p() {
        if (this.f11275h == null) {
            this.f11275h = Boolean.valueOf(u() || s() || t());
        }
        return this.f11274g && this.f11275h.booleanValue();
    }

    @JacocoForceIgnore
    public final void q(String str) {
        Resources resources;
        resources = Global.getContext().getResources();
        this.d = O9.f.module_name_pixel;
        switch (str) {
            case "REARx1":
                c4.i.f11670a.P("REARx1", false);
                int i10 = O9.f.ultra_pixel_photography_open_tip;
                int i11 = O9.f.ultra_pixel_64mp;
                this.f11271a = resources.getString(i10, resources.getString(i11));
                this.b = resources.getString(O9.f.ultra_pixel_photography_close_tip, resources.getString(i11));
                break;
            case "REARx2":
                c4.i.f11670a.P("REARx2", true);
                int i12 = O9.f.ultra_pixel_photography_open_tip;
                int i13 = O9.f.ultra_pixel_48mp;
                this.f11271a = resources.getString(i12, resources.getString(i13));
                this.b = resources.getString(O9.f.ultra_pixel_photography_close_tip, resources.getString(i13));
                break;
            case "REARx3":
                c4.i.f11670a.P("REARx3", true);
                int i14 = O9.f.ultra_pixel_photography_open_tip;
                int i15 = O9.f.ultra_pixel_108mp;
                this.f11271a = resources.getString(i14, resources.getString(i15));
                this.b = resources.getString(O9.f.ultra_pixel_photography_close_tip, resources.getString(i15));
                break;
            case "REARx5":
                c4.i.f11670a.P("REARx5", true);
                int i16 = O9.f.ultra_pixel_photography_open_tip;
                int i17 = O9.f.ultra_pixel_50mp;
                this.f11271a = resources.getString(i16, resources.getString(i17));
                this.b = resources.getString(O9.f.ultra_pixel_photography_close_tip, resources.getString(i17));
                break;
            case "REARx7":
                c4.i.f11670a.P("REARx7", true);
                int i18 = O9.f.ultra_pixel_photography_open_tip;
                int i19 = O9.f.ultra_pixel_xxxmp;
                this.f11271a = resources.getString(i18, resources.getString(i19));
                this.b = resources.getString(O9.f.ultra_pixel_photography_close_tip, resources.getString(i19));
                break;
            case "REARx8":
                c4.i.f11670a.P("REARx8", false);
                int i20 = O9.f.ultra_pixel_photography_open_tip;
                int i21 = O9.f.ultra_pixel_32mp;
                this.f11271a = resources.getString(i20, resources.getString(i21));
                this.b = resources.getString(O9.f.ultra_pixel_photography_close_tip, resources.getString(i21));
                break;
            case "OFF":
                c4.i.f11670a.P("PIXEL_12_5", true);
                this.f11271a = "";
                this.b = "";
                break;
            default:
                Log.d("ComponentConfigUltraPixel", "Unknown ultra pixel size: ".concat(str), new Object[0]);
                break;
        }
    }

    public final boolean r() {
        return "REARx7".equals(getComponentValue(this.mCurrentMode));
    }

    public final boolean s() {
        if (this.f11277j == null) {
            this.f11277j = Boolean.FALSE;
            int iJ = F3.f.T().j();
            if (iJ != -1) {
                this.f11277j = Boolean.valueOf(C0998h.p0(F3.f.T().O(iJ)));
            }
        }
        return this.f11277j.booleanValue();
    }

    public final boolean t() {
        if (this.f11278k == null) {
            this.f11278k = Boolean.FALSE;
            int iS = F3.f.T().s();
            if (iS != -1) {
                this.f11278k = Boolean.valueOf(C0998h.p0(F3.f.T().O(iS)));
            }
        }
        return this.f11278k.booleanValue();
    }

    public final boolean u() {
        if (this.f11276i == null) {
            this.f11276i = Boolean.FALSE;
            int iX = F3.f.T().x();
            if (iX != -1) {
                this.f11276i = Boolean.valueOf(C0998h.p0(F3.f.T().O(iX)));
            }
        }
        return this.f11276i.booleanValue();
    }

    @JacocoIgnore(ignore = false, key = "isSupportUltraPixel108M", type = 0)
    public final boolean v() {
        return !isEmpty() && "REARx3".equals(getComponentValue(this.mCurrentMode));
    }

    @JacocoIgnore(ignore = false, key = "isSupportUltraPixel50M", type = 0)
    public final boolean w() {
        return !isEmpty() && "REARx5".equals(getComponentValue(this.mCurrentMode));
    }

    public final boolean x() {
        return (!isEmpty() && "REARx2".equals(getComponentValue(this.mCurrentMode))) || w() || (!isEmpty() && "REARx1".equals(getComponentValue(this.mCurrentMode))) || v() || y() || (!isEmpty() && "REARx8".equals(getComponentValue(this.mCurrentMode)));
    }

    @JacocoIgnore(ignore = false, key = "isSupportPixelModeCustomSize", type = 2)
    public final boolean y() {
        return !isEmpty() && "REARx7".equals(getComponentValue(this.mCurrentMode));
    }

    public final boolean z() {
        int iJ;
        int iS;
        int iX;
        if (this.f11279l == null) {
            boolean zU2 = (!u() || (iX = F3.f.T().x()) == -1) ? false : C0998h.u2(F3.f.T().O(iX));
            if (!zU2 && t() && (iS = F3.f.T().s()) != -1) {
                zU2 = C0998h.u2(F3.f.T().O(iS));
            }
            if (!zU2 && s() && (iJ = F3.f.T().j()) != -1) {
                zU2 = C0998h.u2(F3.f.T().O(iJ));
            }
            this.f11279l = Boolean.valueOf(zU2);
        }
        return this.f11279l.booleanValue();
    }
}
