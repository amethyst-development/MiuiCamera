package com.android.camera.fragment.beauty;

import A.C0580j3;
import A.C0636v0;
import A.InterfaceC0659z3;
import V3.InterfaceC1092r0;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.android.camera.R;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.ui.AbstractC1571c;
import com.android.camera.ui.CombineSlideView;
import com.android.camera2.compat.theme.MiThemeCompat;
import com.android.camera2.compat.theme.custom.mm.beauty.ComponentRunningBeautyLevelMM;
import com.google.common.base.Ascii;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.rx.CameraSchedulers;
import f0.d0;
import io.reactivex.BackpressureStrategy;
import io.reactivex.Flowable;
import io.reactivex.FlowableEmitter;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseBeautyFragment extends BaseSlideViewPagerFragment implements Consumer<Integer>, AbstractC1571c.e, InterfaceC1092r0, InterfaceC1498q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public InterfaceC0659z3 f13542a;
    public HashMap<String, InterfaceC0659z3> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public d0 f13543c;
    public r d;
    public Disposable e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public FlowableEmitter<Integer> f13544f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public S5.a f13545g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f13546h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f13547i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Ef.F f13548j;

    public static ArrayList Yf(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Global.getApplication().getString(((com.android.camera.data.data.w) it.next()).b));
        }
        return arrayList;
    }

    public final r Cf(String str, boolean z4) {
        r b;
        r xVar;
        r rVar;
        Ef.F f10 = this.f13548j;
        d0 d0Var = this.f13543c;
        HashMap map = (HashMap) f10.f2255a;
        Pe.a aVar = d0Var.f21800f0;
        String strG = z4 ? C0636v0.g(str, com.android.camera.data.data.h.d1("female")) : str;
        if (map.get(strG) != null) {
            rVar = (r) map.get(strG);
        } else {
            str.getClass();
            switch (str) {
                case "8":
                    Q q10 = new Q();
                    q10.b = new HashMap();
                    Z.a.f().z();
                    ArrayList arrayListH = aVar.h(null, F3.f.T().P(), str);
                    q10.f13660c = arrayListH;
                    b = q10;
                    if (!arrayListH.isEmpty()) {
                        q10.f13659a = ((com.android.camera.data.data.w) arrayListH.get(0)).f12825c;
                        b = q10;
                        break;
                    }
                    break;
                case "12":
                    xVar = new x(str, aVar, d0Var);
                    b = xVar;
                    break;
                case "15":
                    C1482a c1482a = new C1482a();
                    c1482a.b = new HashMap();
                    Z.a.f().z();
                    ArrayList arrayListH2 = aVar.h(null, F3.f.T().P(), str);
                    c1482a.f13688c = arrayListH2;
                    b = c1482a;
                    if (!arrayListH2.isEmpty()) {
                        c1482a.f13687a = ((com.android.camera.data.data.w) arrayListH2.get(0)).f12825c;
                        b = c1482a;
                        break;
                    }
                    break;
                case "19":
                    b = new B(str, aVar, d0Var, true);
                    break;
                case "FrontMakeupsCapture":
                    w wVar = new w(str, aVar, d0Var);
                    wVar.f13747f = "sub_makeup";
                    wVar.f13748g = new HashMap();
                    com.android.camera.data.data.j.e();
                    xVar = wVar;
                    b = xVar;
                    break;
                default:
                    C1496o c1496o = new C1496o();
                    c1496o.f13706c = new HashMap();
                    c1496o.d = str;
                    if (C0636v0.e(str)) {
                        c1496o.f13707f = d0Var.f21803h;
                    }
                    e0.q qVarF = Z.a.f();
                    qVarF.z();
                    c1496o.f13708g = qVarF.B(qVarF.f21573r);
                    ArrayList arrayListH3 = aVar.h(c1496o.f13707f, F3.f.T().P(), str);
                    c1496o.e = arrayListH3;
                    xVar = c1496o;
                    if (!arrayListH3.isEmpty()) {
                        String str2 = ((com.android.camera.data.data.w) arrayListH3.get(0)).f12825c;
                        c1496o.f13705a = str2;
                        c1496o.b = C0636v0.g(str2, com.android.camera.data.data.h.d1("female"));
                        xVar = c1496o;
                    }
                    b = xVar;
                    break;
            }
            map.put(strG, b);
            rVar = b;
        }
        rVar.l();
        return rVar;
    }

    @Override // V3.InterfaceC1092r0
    public final void E() {
        r rVar = this.d;
        if (rVar != null) {
            rVar.E();
        }
    }

    public void Eg() {
    }

    public final void Fh(boolean z4, boolean z7) {
        if (com.android.camera.data.data.j.N() && !yh()) {
            z4 = false;
        }
        boolean zIsEnabled = this.mCombineSlideView.b.isEnabled();
        if (!z4 || zIsEnabled) {
            animateViews(z4 ? 1 : -1, z7, this.mCombineSlideView.getSlideView());
        } else {
            animateViews(1, false, (View) this.mCombineSlideView);
            this.mCombineSlideView.d(0, 0.5f);
        }
    }

    @Override // V3.InterfaceC1092r0
    public final boolean H5() {
        return this.mCombineSlideView.getVisibility() == 0;
    }

    @Override // V3.InterfaceC1092r0
    public final d0 L0() {
        return this.f13543c;
    }

    @Override // V3.InterfaceC1092r0
    public final void Wg(int i10, String str) {
        InterfaceC0659z3 interfaceC0659z3 = this.b.get(str);
        if (interfaceC0659z3 != null) {
            interfaceC0659z3.updateProcessColor(i10);
        }
    }

    public final void Zh(int i10, String str, boolean z4) {
        S5.a aVar = this.f13545g;
        aVar.f8388a = this.mCurrentMode;
        aVar.b = z4;
        aVar.f8389c = str;
        com.android.camera.data.data.j.e();
        this.d.d(this.f13545g, z4, false);
        this.d.getClass();
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // io.reactivex.functions.Consumer
    public final void accept(@NonNull Integer num) throws Exception {
        zh(num);
    }

    public abstract boolean ah();

    @Override // V3.InterfaceC1092r0
    public final List<com.android.camera.data.data.w> c5(String str, boolean z4) {
        return Cf(str, z4).a();
    }

    @Override // V3.InterfaceC1092r0
    public final void c7(String str, InterfaceC0659z3 interfaceC0659z3) {
        HashMap<String, InterfaceC0659z3> map = this.b;
        if (map == null) {
            return;
        }
        map.put(str, interfaceC0659z3);
    }

    @Override // V3.InterfaceC1092r0
    public final void d5(int i10, boolean z4) {
        this.mCombineSlideView.i(i10, z4);
        r rVar = this.d;
        this.mCombineSlideView.d(i10, !(rVar == null || rVar.m()) ? 0.5f : 1.0f);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.android.camera.fragment.beauty.s
    public final String getCurrentType() {
        if (TextUtils.isEmpty(this.f13546h)) {
            return getString(R.string.gdt);
        }
        String str = this.f13546h;
        str.getClass();
        byte b = -1;
        switch (str.hashCode()) {
            case -1870923997:
                if (str.equals("pref_beautify_yanku_makeups_ratio_key")) {
                    b = 0;
                }
                break;
            case -1733775525:
                if (str.equals("pref_beautify_bms_makeups_ratio_key")) {
                    b = 1;
                }
                break;
            case -1678722752:
                if (str.equals("pref_beautify_mll_makeups_ratio_key")) {
                    b = 2;
                }
                break;
            case -1592598477:
                if (str.equals("pref_beautify_solid_ratio_key")) {
                    b = 3;
                }
                break;
            case -1460101178:
                if (str.equals("pref_beautify_xiazhi_makeups_ratio_key")) {
                    b = 4;
                }
                break;
            case -1395497732:
                if (str.equals("pref_beautify_yuanqi_makeups_ratio_key")) {
                    b = 5;
                }
                break;
            case -1006315935:
                if (str.equals("pref_beautify_down_head_narrow")) {
                    b = 6;
                }
                break;
            case -310919472:
                if (str.equals("pref_beautify_lips_ratio_key")) {
                    b = 7;
                }
                break;
            case -297211226:
                if (str.equals("pref_beautify_cheekbone")) {
                    b = 8;
                }
                break;
            case -271212966:
                if (str.equals("pref_beautify_chin_ratio_key")) {
                    b = 9;
                }
                break;
            case -142704338:
                if (str.equals("pref_beautify_tooth_white_key")) {
                    b = 10;
                }
                break;
            case -50850767:
                if (str.equals("pref_beautify_temple")) {
                    b = 11;
                }
                break;
            case 457899194:
                if (str.equals("pref_beautify_qcy_makeups_ratio_key")) {
                    b = 12;
                }
                break;
            case 509951248:
                if (str.equals("pref_beautify_danyan_makeups_ratio_key")) {
                    b = 13;
                }
                break;
            case 731247797:
                if (str.equals("pref_beautify_whiten_ratio_key")) {
                    b = 14;
                }
                break;
            case 780524732:
                if (str.equals("pref_beautify_jaw")) {
                    b = 15;
                }
                break;
            case 783507892:
                if (str.equals("pref_beautify_ruanmei_makeups_ratio_key")) {
                    b = 16;
                }
                break;
            case 856552187:
                if (str.equals("pref_beautify_hair_puffy_key")) {
                    b = 17;
                }
                break;
            case 894643879:
                if (str.equals("pref_beautify_slim_face_ratio_key")) {
                    b = 18;
                }
                break;
            case 917154040:
                if (str.equals("pref_beautify_skin_smooth_ratio_key")) {
                    b = 19;
                }
                break;
            case 987275939:
                if (str.equals("pref_beautify_nose_ratio_key")) {
                    b = 20;
                }
                break;
            case 1048736236:
                if (str.equals("pref_beautify_enlarge_eye_ratio_key")) {
                    b = 21;
                }
                break;
            case 1251441939:
                if (str.equals("pref_beautify_nose_tip")) {
                    b = 22;
                }
                break;
            case 1440042841:
                if (str.equals("pref_beautify_makeup_ratio_key")) {
                    b = 23;
                }
                break;
            case 1468056573:
                if (str.equals("pref_beautify_qianjin_makeups_ratio_key")) {
                    b = 24;
                }
                break;
            case 1659922406:
                if (str.equals("pref_beautify_hairline_ratio_key")) {
                    b = 25;
                }
                break;
            case 1669104856:
                if (str.equals("pref_beautify_myq_makeups_ratio_key")) {
                    b = Ascii.SUB;
                }
                break;
            case 1812931326:
                if (str.equals("pref_beautify_lts_makeups_ratio_key")) {
                    b = Ascii.ESC;
                }
                break;
            case 1907295709:
                if (str.equals("pref_beautify_xqc_makeups_ratio_key")) {
                    b = Ascii.FS;
                }
                break;
        }
        switch (b) {
            case 0:
                return getString(R.string.f34);
            case 1:
                return getString(R.string.f2k);
            case 2:
                return getString(R.string.f2o);
            case 3:
                return getString(R.string.f2w);
            case 4:
                return getString(R.string.f32);
            case 5:
                return getString(R.string.f35);
            case 6:
                return getString(R.string.fic);
            case 7:
                return getString(R.string.fie);
            case 8:
                return getString(R.string.fi7);
            case 9:
                return getString(R.string.fi8);
            case 10:
                return getString(R.string.foa);
            case 11:
                return getString(R.string.fio);
            case 12:
                return getString(R.string.f2t);
            case 13:
                return getString(R.string.f2l);
            case 14:
                return getString(R.string.gfy);
            case 15:
                return getString(R.string.fid);
            case 16:
                return getString(R.string.f2z);
            case 17:
                return getString(R.string.glr);
            case 18:
                return getString(R.string.gg0);
            case 19:
                return getString(R.string.fij);
            case 20:
                return getString(R.string.fil);
            case 21:
                return getString(R.string.gfz);
            case 22:
                return getString(R.string.fih);
            case 23:
                return getString(R.string.f2y);
            case 24:
                return getString(R.string.f2u);
            case 25:
                return getString(R.string.fib);
            case 26:
                return getString(R.string.f2p);
            case 27:
                return getString(R.string.f2n);
            case 28:
                return getString(R.string.f33);
            default:
                return getString(R.string.gdt);
        }
    }

    @Override // V3.InterfaceC1092r0
    public final void h2(int i10) {
        S5.b bVar = ((d0) Z.a.i().v(d0.class)).f21803h;
        int iV = 0;
        for (Map.Entry<String, InterfaceC0659z3> entry : this.b.entrySet()) {
            if (i10 == 2) {
                iV = com.android.camera.data.data.h.q(entry.getKey(), bVar);
            } else if (i10 == 1) {
                iV = (int) ((com.android.camera.data.data.h.v(entry.getKey(), bVar) / 100.0f) * 100.0f);
            }
            InterfaceC0659z3 value = entry.getValue();
            if (TextUtils.equals(value.getItemTag(), entry.getKey())) {
                value.onProcessChanged(iV);
            }
        }
    }

    @Override // com.android.camera.fragment.beauty.BaseSlideViewPagerFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public void initView(@NonNull View view) {
        super.initView(view);
        this.b = new HashMap<>();
        this.f13545g = new S5.a();
        this.f13543c = (d0) Z.a.i().v(d0.class);
        if (this.f13548j == null) {
            this.f13548j = new Ef.F();
        }
        String strA = this.f13543c.A();
        if (!TextUtils.isEmpty(strA)) {
            d0 d0Var = this.f13543c;
            d0Var.L(d0Var.f21807j, strA);
            this.d = Cf(strA, ah());
        }
        this.mSlidingAdapter = MiThemeCompat.getImpl().getOperationSeekbar().getBeautyLevelSeekbarAdapter(requireContext(), "", this);
        this.mCombineSlideView.setListener(this);
        this.mCombineSlideView.b(this.mSlidingAdapter, -2.0f, getButtons());
        this.mCombineSlideView.l(Y.a.f10219f.h());
        Disposable disposable = this.e;
        if (disposable == null || disposable.isDisposed()) {
            this.e = Flowable.create(new C0580j3(this, 5), BackpressureStrategy.DROP).observeOn(CameraSchedulers.sCameraSetupScheduler).onBackpressureDrop(new Gd.b(1)).subscribe(this);
        }
        Eg();
    }

    public final void mi() {
        int i10;
        i10 = 5;
        resetSlideTip();
        int iJ = this.d.j();
        int iB = this.d.b();
        this.mCombineSlideView.setContentDescription(getCurrentType());
        String str = this.f13546h;
        if (str == null) {
            str = "pref_beautify_empty";
        }
        com.android.camera.ui.J j10 = this.mSlidingAdapter;
        switch (str) {
            case "pref_beautify_lips_ratio_key":
            case "pref_beautify_cheekbone":
            case "pref_beautify_chin_ratio_key":
            case "pref_beautify_temple":
            case "pref_beautify_jaw":
            case "pref_beautify_nose_tip":
            case "pref_beautify_hairline_ratio_key":
                i10 = 10;
                break;
        }
        String strValueOf = String.valueOf(iB);
        s5.d dVar = new s5.d();
        dVar.f28267a = str;
        dVar.b = 0;
        dVar.f28268c = strValueOf;
        dVar.d = 2;
        dVar.f28269f = null;
        dVar.e = i10;
        if (i10 == 0) {
            dVar.e = 2;
        }
        j10.initDataList(dVar, ComponentRunningBeautyLevelMM.createBeautyData(str), String.valueOf(iJ));
        this.mCombineSlideView.f16018a.d(Math.round(this.mSlidingAdapter.mapValueToPosition(String.valueOf(iB))), false);
        float f10 = iB / 100.0f;
        String strE = this.d.e();
        HashMap<String, InterfaceC0659z3> map = this.b;
        if (map != null) {
            this.f13542a = map.get(strE);
        }
        InterfaceC0659z3 interfaceC0659z3 = this.f13542a;
        if (interfaceC0659z3 != null) {
            interfaceC0659z3.onProcessChanged((int) (f10 * 100.0f));
        }
        boolean zG = this.d.g();
        this.mCombineSlideView.setEnabled(zG);
        this.mCombineSlideView.d(0, zG ? 1.0f : 0.5f);
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void notifyDataChanged(int i10, int i11) {
        super.notifyDataChanged(i10, i11);
        if (i10 == 4 && Y.a.f10219f.b) {
            ri();
        }
    }

    @Override // com.android.camera.fragment.beauty.BaseSlideViewPagerFragment, com.android.camera.fragment.AbstractFragment, com.android.camera.fragment.InterfaceC1480a
    @JacocoIgnore(ignore = false, key = "isSupportFlashScreenHalo", type = 0)
    public void notifyThemeChanged(int i10, int i11) {
        ri();
    }

    @Override // V3.InterfaceC1092r0
    public final void o6() {
        mi();
    }

    @Override // i2.InterfaceC2753i
    public void onManuallyDataChanged(String str, int i10) {
        if (this.f13544f == null) {
            return;
        }
        int i11 = (int) Float.parseFloat(str);
        this.f13544f.onNext(Integer.valueOf(i11));
        showSlideTip();
        float f10 = i11 / 100.0f;
        InterfaceC0659z3 interfaceC0659z3 = this.b.get(this.d.e());
        this.f13542a = interfaceC0659z3;
        if (interfaceC0659z3 != null) {
            interfaceC0659z3.onProcessChanged((int) (f10 * 100.0f));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        d0 d0Var = this.f13543c;
        if (d0Var != null) {
            d0Var.f21812l0 = false;
        }
    }

    @Override // com.android.camera.ui.AbstractC1571c.e
    public final void onTouchUpState(int i10) {
        r rVar = this.d;
        if (rVar != null) {
            rVar.f();
        }
    }

    @Override // com.android.camera.fragment.BasePanelFragment, com.android.camera.fragment.AbstractFragment
    public void register(S3.f fVar) {
        super.register(fVar);
        ((S3.g) fVar).a(InterfaceC1092r0.class, this);
    }

    public final void ri() {
        CombineSlideView combineSlideView = this.mCombineSlideView;
        if (combineSlideView != null) {
            combineSlideView.l(Y.a.f10219f.h());
        }
    }

    @Override // com.android.camera.fragment.beauty.BaseSlideViewPagerFragment
    public final void setSlideContentDescription() {
        this.mCombineSlideView.announceForAccessibility(getCurrentType());
    }

    @Override // com.android.camera.fragment.BasePanelFragment, com.android.camera.fragment.AbstractFragment
    public void unRegister(S3.f fVar) {
        super.unRegister(fVar);
        ((S3.g) fVar).b(InterfaceC1092r0.class, this);
        Disposable disposable = this.e;
        if (disposable == null || disposable.isDisposed()) {
            return;
        }
        this.e.dispose();
    }

    @Override // com.android.camera.fragment.beauty.BaseSlideViewPagerFragment, com.android.camera.fragment.AbstractFragment
    public void updateLayout4GalleryMode(View view, @Nullable Bundle bundle) {
        super.updateLayout4GalleryMode(view, bundle);
        this.mCombineSlideView.setLayoutType(AbstractC1571c.b.f16843a);
        String str = this.f13546h;
        if (str != null) {
            if (TextUtils.equals(str, "pref_beautify_skin_smooth_ratio_key") || yh()) {
                this.mSlidingAdapter.initDataList(null, ComponentRunningBeautyLevelMM.createBeautyData(this.f13546h), String.valueOf(this.f13547i));
            }
        }
    }

    @Override // com.android.camera.fragment.beauty.BaseSlideViewPagerFragment, com.android.camera.fragment.AbstractFragment
    public void updateLayout4LaptopMode(View view, @Nullable Bundle bundle) {
        super.updateLayout4LaptopMode(view, bundle);
        this.mCombineSlideView.setLayoutType(AbstractC1571c.b.f16843a);
        String str = this.f13546h;
        if (str != null) {
            if (TextUtils.equals(str, "pref_beautify_skin_smooth_ratio_key") || yh()) {
                this.mSlidingAdapter.initDataList(null, ComponentRunningBeautyLevelMM.createBeautyData(this.f13546h), String.valueOf(this.f13547i));
            }
        }
    }

    @Override // com.android.camera.fragment.beauty.BaseSlideViewPagerFragment, com.android.camera.fragment.AbstractFragment
    public void updateView4Pad(View view, @Nullable Bundle bundle) {
        super.updateView4Pad(view, bundle);
        this.mCombineSlideView.setLayoutType(AbstractC1571c.b.b);
        String str = this.f13546h;
        if (str != null) {
            if (TextUtils.equals(str, "pref_beautify_skin_smooth_ratio_key") || yh()) {
                this.mSlidingAdapter.initDataList(null, ComponentRunningBeautyLevelMM.createBeautyData(this.f13546h), String.valueOf(this.f13547i));
            }
        }
    }

    @Override // com.android.camera.fragment.beauty.BaseSlideViewPagerFragment, com.android.camera.fragment.AbstractFragment
    public void updateView4SecondScreen(View view, @Nullable Bundle bundle) {
        super.updateView4SecondScreen(view, bundle);
        this.mCombineSlideView.setLayoutType(AbstractC1571c.b.f16844c);
        String str = this.f13546h;
        if (str != null) {
            if (TextUtils.equals(str, "pref_beautify_skin_smooth_ratio_key") || yh()) {
                this.mSlidingAdapter.initDataList(null, ComponentRunningBeautyLevelMM.createBeautyData(this.f13546h), String.valueOf(this.f13547i));
            }
        }
    }

    @Override // V3.InterfaceC1092r0
    public final void xe(boolean z4) {
        r rVar = this.d;
        if (rVar != null) {
            rVar.c();
        }
        if (z4) {
            F.b(false);
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportMakeups2", type = 2)
    public final boolean yh() {
        String strA = this.f13543c.A();
        return TextUtils.equals(strA, "12") || TextUtils.equals(strA, "FrontMakeupsCapture") || TextUtils.equals(strA, "19");
    }

    @Override // V3.InterfaceC1092r0
    public void z1(int i10, String str, String str2, boolean z4) {
        this.f13547i = this.d.j();
        if (str2 == null) {
            str2 = "pref_beautify_empty";
        }
        this.f13546h = str2;
        mi();
        Fh(true, true);
    }

    public void zh(@NonNull Integer num) {
        r rVar = this.d;
        if (rVar != null) {
            rVar.i(num.intValue());
        }
    }
}
