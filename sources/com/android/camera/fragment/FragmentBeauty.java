package com.android.camera.fragment;

import A.C0558f1;
import A.C0581k;
import A.C0586l;
import A.C0594m2;
import A.C0636v0;
import A.InterfaceC0634u3;
import A.N2;
import A.X;
import V3.InterfaceC1058a;
import V3.InterfaceC1065d0;
import V3.InterfaceC1074i;
import V3.InterfaceC1076j;
import V3.W0;
import V3.a1;
import V3.i1;
import V9.a;
import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.Fragment;
import androidx.view.LifecycleRegistry;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.android.camera.R;
import com.android.camera.fragment.beauty.BeautyJsonParamsFragment;
import com.android.camera.fragment.beauty.BeautyJsonTextureParamsFragment;
import com.android.camera.fragment.beauty.BeautyPortraitParamsFragment;
import com.android.camera.fragment.beauty.BeautySmoothLevelFragment;
import com.android.camera.fragment.beauty.C1495n;
import com.android.camera.fragment.beauty.InterfaceC1498q;
import com.android.camera.fragment.beauty.MiLiveParamsFragment;
import com.android.camera.fragment.beauty.MiNightParamsFragment;
import com.android.camera.fragment.beauty.TemplateMakeups2Fragment;
import com.android.camera.fragment.beauty.TemplatePortraitStarFragment;
import com.android.camera.fragment.beauty.TsBeautyParamsFragment;
import com.android.camera.fragment.beauty.VideoBokehLevelFragment;
import com.android.camera.fragment.fnumber.FragmentFNumberAdjust;
import com.android.camera.fragment.smartComposition.FragmentSmartCompositionList;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.ui.lut.FragmentCinematicLUT;
import com.android.camera2.compat.theme.custom.cv.FragmentPortraitStyleCV;
import com.android.camera2.compat.theme.custom.mm.filter.FragmentMasterFilterMM;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import f0.C2300b;
import f0.d0;
import f0.u0;
import f0.v0;
import io.reactivex.Completable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Consumer;
import r5.C3226a;
import s0.C3290b;
import s0.C3294f;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentBeauty extends FragmentViewPagerContainer implements X3.e, InterfaceC1076j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ViewPager2 f13309a;
    public BaseFragmentPagerAdapter2 b;
    public String d;
    public d0 e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public FrameLayout f13312g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public C1495n f13313h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f13314i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f13315j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f13316k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public X.h f13317l;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LifecycleRegistry f13310c = new LifecycleRegistry(this);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f13311f = -1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final a f13318m = new a(Looper.getMainLooper());

    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            if (message.what == 2) {
                FragmentBeauty fragmentBeauty = FragmentBeauty.this;
                fragmentBeauty.f13318m.removeMessages(2);
                String str = fragmentBeauty.d;
                if (str != null) {
                    fragmentBeauty.mi(str);
                }
            }
        }
    }

    @Override // X3.e
    public final void A6() {
        zh(6);
    }

    @Override // X3.e
    @JacocoForceIgnore
    public final void D8() {
        final InterfaceC1498q interfaceC1498q;
        if (this.f13313h != null) {
            final String strA = this.e.A();
            C1495n c1495n = this.f13313h;
            final int i10 = this.mCurrentMode;
            HashMap map = c1495n.f13704a;
            if (map != null && map.size() > 0 && (interfaceC1498q = (InterfaceC1498q) map.get(strA)) != null) {
                map.entrySet().stream().forEach(new Consumer() { // from class: com.android.camera.fragment.beauty.m
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        Map.Entry entry = (Map.Entry) obj;
                        if (entry == null || ((String) entry.getKey()).equals(strA)) {
                            return;
                        }
                        InterfaceC1498q interfaceC1498q2 = interfaceC1498q;
                        if (Arrays.asList(interfaceC1498q2.x2()).contains(entry.getKey())) {
                            ((InterfaceC1498q) entry.getValue()).v4(i10, interfaceC1498q2.L2());
                        }
                    }
                });
            }
            Log.d(this.TAG, N2.g("updateBeautyMutex : ", strA), new Object[0]);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x024d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Fh(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        d0 d0Var = this.e;
        d0Var.L(d0Var.f21807j, str);
        V3.B bA = V3.B.a();
        if (bA != null) {
            bA.s4(this.e.G());
        }
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != 56) {
                if (iHashCode != 57) {
                    if (iHashCode != 1571) {
                        if (iHashCode != 1572) {
                            if (iHashCode != 1576) {
                                if (iHashCode != 1509209541) {
                                    switch (iHashCode) {
                                        case 50:
                                            if (str.equals(ExifInterface.GPS_MEASUREMENT_2D)) {
                                                Ib.i iVar = new Ib.i();
                                                iVar.f3746a = "key_beauty_click";
                                                Ib.g gVar = new Ib.g();
                                                gVar.f3742a = new LinkedHashMap();
                                                gVar.b = new LinkedHashMap();
                                                gVar.e = new LinkedHashMap();
                                                iVar.b = gVar;
                                                iVar.a(new x4.b("attr_click_beauty_bottom_tab", null, "click"));
                                                iVar.d();
                                                break;
                                            }
                                            break;
                                        case 51:
                                            if (str.equals(ExifInterface.GPS_MEASUREMENT_3D)) {
                                                Ib.i iVar2 = new Ib.i();
                                                iVar2.f3746a = "key_beauty_click";
                                                Ib.g gVar2 = new Ib.g();
                                                gVar2.f3742a = new LinkedHashMap();
                                                gVar2.b = new LinkedHashMap();
                                                gVar2.e = new LinkedHashMap();
                                                iVar2.b = gVar2;
                                                iVar2.c("attr_click_beauty_bottom_tab", "attr_feature_name");
                                                iVar2.d();
                                                break;
                                            }
                                            break;
                                        case 52:
                                            if (!str.equals("4")) {
                                            }
                                            break;
                                        case 53:
                                            if (!str.equals("5")) {
                                            }
                                            break;
                                        case 54:
                                            if (str.equals("6")) {
                                                Ib.i iVar3 = new Ib.i();
                                                iVar3.f3746a = "key_beauty_click";
                                                Ib.g gVar3 = new Ib.g();
                                                gVar3.f3742a = new LinkedHashMap();
                                                gVar3.b = new LinkedHashMap();
                                                gVar3.e = new LinkedHashMap();
                                                iVar3.b = gVar3;
                                                iVar3.c("attr_click_beauty_bottom_tab", "attr_feature_name");
                                                iVar3.d();
                                                break;
                                            }
                                            break;
                                        default:
                                            switch (iHashCode) {
                                                case 1567:
                                                    if (str.equals("10")) {
                                                        T4.a.a("mi_live_click_kaleidoscope");
                                                        Ib.i iVar4 = new Ib.i();
                                                        iVar4.f3746a = "key_beauty_click";
                                                        Ib.g gVar4 = new Ib.g();
                                                        gVar4.f3742a = new LinkedHashMap();
                                                        gVar4.b = new LinkedHashMap();
                                                        gVar4.e = new LinkedHashMap();
                                                        iVar4.b = gVar4;
                                                        iVar4.a(new x4.b("attr_portrait_star", null, "click"));
                                                        iVar4.d();
                                                        break;
                                                    }
                                                    break;
                                                case 1568:
                                                    if (!str.equals("11")) {
                                                    }
                                                    break;
                                                case 1569:
                                                    if (!str.equals("12")) {
                                                    }
                                                    break;
                                            }
                                            break;
                                    }
                                } else if (str.equals("FrontMakeupsCapture")) {
                                    Ib.i iVar5 = new Ib.i();
                                    iVar5.f3746a = "key_beauty_click";
                                    Ib.g gVar5 = new Ib.g();
                                    gVar5.f3742a = new LinkedHashMap();
                                    gVar5.b = new LinkedHashMap();
                                    gVar5.e = new LinkedHashMap();
                                    iVar5.b = gVar5;
                                    iVar5.a(new x4.b("attr_click_makeup_tab", null, "click"));
                                    iVar5.d();
                                }
                            } else if (str.equals("19")) {
                                Ib.i iVar6 = new Ib.i();
                                iVar6.f3746a = "key_beauty_click";
                                Ib.g gVar6 = new Ib.g();
                                gVar6.f3742a = new LinkedHashMap();
                                gVar6.b = new LinkedHashMap();
                                gVar6.e = new LinkedHashMap();
                                iVar6.b = gVar6;
                                iVar6.a(new x4.b("attr_portrait_star", null, "click"));
                                iVar6.d();
                            }
                        } else if (str.equals("15")) {
                            Ib.i iVar7 = new Ib.i();
                            iVar7.f3746a = "key_beauty_click";
                            Ib.g gVar7 = new Ib.g();
                            gVar7.f3742a = new LinkedHashMap();
                            gVar7.b = new LinkedHashMap();
                            gVar7.e = new LinkedHashMap();
                            iVar7.b = gVar7;
                            iVar7.c("attr_click_lighting_tab", "attr_feature_name");
                            iVar7.d();
                        }
                    } else if (!str.equals("14")) {
                    }
                } else if (!str.equals("9")) {
                }
            } else if (str.equals("8")) {
                Ib.i iVar8 = new Ib.i();
                iVar8.f3746a = "key_beauty_click";
                Ib.g gVar8 = new Ib.g();
                gVar8.f3742a = new LinkedHashMap();
                gVar8.b = new LinkedHashMap();
                gVar8.e = new LinkedHashMap();
                iVar8.b = gVar8;
                iVar8.c("attr_click_bokeh_bottom_tab", "attr_feature_name");
                iVar8.d();
            }
        } else if (C0636v0.e(str)) {
            Ib.i iVar9 = new Ib.i();
            iVar9.f3746a = "key_beauty_click";
            Ib.g gVar9 = new Ib.g();
            gVar9.f3742a = new LinkedHashMap();
            gVar9.b = new LinkedHashMap();
            gVar9.e = new LinkedHashMap();
            iVar9.b = gVar9;
            iVar9.a(new x4.b("attr_click_beauty_bottom_tab", null, "click"));
            iVar9.d();
        }
        str.getClass();
        switch (str) {
            case "7":
            case "16":
            case "18":
                int i10 = com.android.camera.module.L.f15593a;
                if (i10 != 183 && i10 != 190) {
                    G4.a.a("filter_click", "click", null);
                    break;
                } else {
                    T4.a.b("mi_live_click_filter");
                    break;
                }
                break;
        }
        if ("17".equals(str)) {
            G4.a.e("attr_click_portrait_style_tab", null, "click", "none");
        }
        if ("20".equals(str)) {
            G4.a.e("attr_ai_composition", Boolean.valueOf(com.android.camera.data.data.v.s(this.mCurrentMode)), "click", "icon");
        }
    }

    @Override // X3.e
    @JacocoIgnore(ignore = false, key = "isSupportSmartCompositon", type = 2)
    public final void Tg() {
        BaseFragmentPagerAdapter2 baseFragmentPagerAdapter2;
        Fragment fragmentCreateFragment = (this.f13309a == null || (baseFragmentPagerAdapter2 = this.b) == null || baseFragmentPagerAdapter2.getItemCount() <= 0) ? null : this.b.createFragment(this.f13309a.getCurrentItem());
        if (fragmentCreateFragment instanceof FragmentSmartCompositionList) {
            ((FragmentSmartCompositionList) fragmentCreateFragment).Yf(0);
        }
    }

    public final void Zh(InterfaceC1498q interfaceC1498q) {
        C1495n c1495n = this.f13313h;
        if (c1495n != null) {
            c1495n.f13704a.put(interfaceC1498q.G3(), interfaceC1498q);
        }
    }

    @Override // X3.e
    public final void b2(int i10) {
        BaseFragmentPagerAdapter2 baseFragmentPagerAdapter2;
        if (this.f13309a == null || (baseFragmentPagerAdapter2 = this.b) == null || baseFragmentPagerAdapter2.getItemCount() <= 0) {
            return;
        }
        for (Fragment fragment : this.b.f13273a) {
            if (fragment instanceof FragmentFilter) {
                ((FragmentFilter) fragment).updateSelectFilter(i10);
            }
            if (fragment instanceof FragmentMasterFilterMM) {
                ((FragmentMasterFilterMM) fragment).updateSelectFilter(i10);
            }
        }
    }

    @Override // X3.e
    @JacocoForceIgnore
    public final void cb(String str) {
        InterfaceC1498q interfaceC1498q;
        C1495n c1495n = this.f13313h;
        if (c1495n != null) {
            int i10 = this.mCurrentMode;
            HashMap map = c1495n.f13704a;
            if (map == null || map.size() <= 0 || (interfaceC1498q = (InterfaceC1498q) map.get(str)) == null) {
                return;
            }
            interfaceC1498q.H4(i10);
        }
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    public final void configFragmentData(T.b bVar) {
        super.configFragmentData(bVar);
        bVar.a(4, new int[0]);
        bVar.a(6, new int[0]);
        bVar.a(2, new int[0]);
        if (this.mCurrentMode == 225) {
            bVar.a(21, new int[0]);
        }
        if (C3290b.Y()) {
            bVar.a(1, 241);
        }
    }

    @Override // com.android.camera.fragment.BasePanelFragment
    public final int getBottomMenuInfo() {
        return 224;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public final int getB() {
        return 251;
    }

    @Override // com.android.camera.fragment.BasePanelFragment, V3.InterfaceC1074i
    public final int getHeight() {
        BaseFragmentPagerAdapter2 baseFragmentPagerAdapter2;
        if (this.f13311f != -1 && (baseFragmentPagerAdapter2 = this.b) != null) {
            return ((InterfaceC1074i) baseFragmentPagerAdapter2.createFragment(this.f13309a.getCurrentItem())).getHeight();
        }
        Log.v(this.TAG, "the mCurrentState is : " + this.f13311f);
        return 0;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return C3290b.Y() ? R.layout.e9x : R.layout.e_0;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "FragmentBeauty";
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getPADLayoutResourceId() {
        return R.layout.e9x;
    }

    @Override // com.android.camera.fragment.FragmentViewPagerContainer
    public final FragmentStateAdapter getPagerAdapter() {
        return this.b;
    }

    @Override // com.android.camera.fragment.FragmentViewPagerContainer
    public final ViewPager2 getViewPager2() {
        return this.f13309a;
    }

    @Override // V3.InterfaceC1102w0
    public final void h8(String str) {
        Fh(str);
        mi(str);
        this.f13316k = yh(str);
        this.f13315j = yh(this.f13314i);
        this.f13314i = str;
        BaseFragmentPagerAdapter2 baseFragmentPagerAdapter2 = this.b;
        if (baseFragmentPagerAdapter2 != null) {
            Fragment fragmentCreateFragment = baseFragmentPagerAdapter2.createFragment(this.f13316k);
            Fragment fragmentCreateFragment2 = this.b.createFragment(this.f13315j);
            if (fragmentCreateFragment2 instanceof BaseViewPagerFragment) {
                ((BaseViewPagerFragment) fragmentCreateFragment2).onViewCreatedAndJumpOut();
            }
            if (fragmentCreateFragment instanceof BaseViewPagerFragment) {
                ((BaseViewPagerFragment) fragmentCreateFragment).onViewCreatedAndVisibleToUser(!fragmentCreateFragment.isAdded());
            }
            switchType(this.f13315j, this.f13316k);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public final void initView(@NonNull View view) {
        int i10 = 11;
        int i11 = 8;
        int i12 = 13;
        super.initView(view);
        C1495n c1495n = new C1495n();
        c1495n.f13704a = new HashMap();
        this.f13313h = c1495n;
        this.e = (d0) Z.a.i().v(d0.class);
        this.f13312g = (FrameLayout) view;
        ViewPager2 viewPager2 = (ViewPager2) view.findViewById(R.id.beauty_viewPager);
        this.f13309a = viewPager2;
        viewPager2.setUserInputEnabled(false);
        FrameLayout frameLayout = this.f13312g;
        if (frameLayout != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) frameLayout.getLayoutParams();
            ViewGroup viewGroup = (ViewGroup) getActivity().findViewById(((Integer) InterfaceC1065d0.impl().map(new C0581k(i12)).orElse(Integer.valueOf(PsExtractor.VIDEO_STREAM_MASK))).intValue());
            if ((com.android.camera.data.data.j.T() || com.android.camera.data.data.j.P()) && !C3290b.b()) {
                viewGroup.setClipChildren(false);
            } else if (((u0) Z.a.i().v(u0.class)).b() == 0 || C3290b.b()) {
                viewGroup.setClipChildren(true);
            } else {
                viewGroup.setClipChildren(false);
            }
            this.f13311f = 1;
            d0 d0Var = this.e;
            d0Var.getClass();
            String strA = d0Var.A();
            Fh(strA);
            ArrayList arrayList = new ArrayList();
            Iterator<com.android.camera.data.data.d> it = this.e.f21814m0.iterator();
            while (it.hasNext()) {
                String str = it.next().f12804p;
                Log.v(this.TAG, "initViewPager shineType: " + str);
                str.getClass();
                int i13 = -1;
                switch (str.hashCode()) {
                    case 50:
                        if (str.equals(ExifInterface.GPS_MEASUREMENT_2D)) {
                            i13 = 0;
                        }
                        break;
                    case 52:
                        if (str.equals("4")) {
                            i13 = 1;
                        }
                        break;
                    case 53:
                        if (str.equals("5")) {
                            i13 = 2;
                        }
                        break;
                    case 55:
                        if (str.equals("7")) {
                            i13 = 3;
                        }
                        break;
                    case 56:
                        if (str.equals("8")) {
                            i13 = 4;
                        }
                        break;
                    case 57:
                        if (str.equals("9")) {
                            i13 = 5;
                        }
                        break;
                    case 1567:
                        if (str.equals("10")) {
                            i13 = 6;
                        }
                        break;
                    case 1568:
                        if (str.equals("11")) {
                            i13 = 7;
                        }
                        break;
                    case 1571:
                        if (str.equals("14")) {
                            i13 = 8;
                        }
                        break;
                    case 1573:
                        if (str.equals("16")) {
                            i13 = 9;
                        }
                        break;
                    case 1574:
                        if (str.equals("17")) {
                            i13 = 10;
                        }
                        break;
                    case 1575:
                        if (str.equals("18")) {
                            i13 = 11;
                        }
                        break;
                    case 1576:
                        if (str.equals("19")) {
                            i13 = 12;
                        }
                        break;
                    case 1598:
                        if (str.equals("20")) {
                            i13 = i12;
                        }
                        break;
                    case 1599:
                        if (str.equals("21")) {
                            i13 = 14;
                        }
                        break;
                    case 1509209541:
                        if (str.equals("FrontMakeupsCapture")) {
                            i13 = 15;
                        }
                        break;
                }
                switch (i13) {
                    case 0:
                        arrayList.add(new BeautySmoothLevelFragment());
                        break;
                    case 1:
                        if (!((d0) Z.a.i().v(d0.class)).f21791Z) {
                            arrayList.add(new BeautyJsonParamsFragment(str));
                        } else {
                            arrayList.add(new BeautyJsonTextureParamsFragment(str));
                        }
                        break;
                    case 2:
                        arrayList.add(new TsBeautyParamsFragment(str));
                        break;
                    case 3:
                        FragmentFilter fragmentFilter = new FragmentFilter();
                        arrayList.add(fragmentFilter);
                        Zh(fragmentFilter);
                        break;
                    case 4:
                        arrayList.add(new VideoBokehLevelFragment());
                        break;
                    case 5:
                        arrayList.add(new MiLiveParamsFragment(str));
                        break;
                    case 6:
                        break;
                    case 7:
                        arrayList.add(new MiNightParamsFragment(str));
                        break;
                    case 8:
                        arrayList.add(new BeautyPortraitParamsFragment(str));
                        arrayList.add(new FragmentPortraitStyleCV());
                        break;
                    case 9:
                        arrayList.add(new FragmentMasterFilterMM());
                        break;
                    case 10:
                        arrayList.add(new FragmentPortraitStyleCV());
                        break;
                    case 11:
                        arrayList.add(new FragmentCinematicLUT());
                        break;
                    case 12:
                        TemplatePortraitStarFragment templatePortraitStarFragment = new TemplatePortraitStarFragment();
                        arrayList.add(templatePortraitStarFragment);
                        Zh(templatePortraitStarFragment);
                        break;
                    case 13:
                        arrayList.add(new FragmentSmartCompositionList());
                        break;
                    case 14:
                        arrayList.add(new FragmentFNumberAdjust());
                        break;
                    case 15:
                        TemplateMakeups2Fragment templateMakeups2Fragment = new TemplateMakeups2Fragment();
                        arrayList.add(templateMakeups2Fragment);
                        Zh(templateMakeups2Fragment);
                        if (((d0) Z.a.i().v(d0.class)).f21788V) {
                            int i14 = this.mCurrentMode;
                            com.android.camera.fragment.beauty.M m4 = new com.android.camera.fragment.beauty.M();
                            d0 d0Var2 = (d0) Z.a.i().v(d0.class);
                            m4.f13654a = new com.android.camera.fragment.beauty.B("19", d0Var2.f21800f0, d0Var2, false);
                            m4.b = i14;
                            Zh(m4);
                        }
                        break;
                    default:
                        BeautyJsonParamsFragment beautyJsonParamsFragment = new BeautyJsonParamsFragment(str);
                        if (C0636v0.d(str) || this.e.O()) {
                            Zh(beautyJsonParamsFragment);
                        }
                        if (!C0636v0.e(str)) {
                            throw new RuntimeException("unknown beauty type: ".concat(str));
                        }
                        arrayList.add(beautyJsonParamsFragment);
                        break;
                        break;
                }
                i12 = 13;
            }
            setPagerFragmentContainer(arrayList);
            this.b = new BaseFragmentPagerAdapter2(getChildFragmentManager(), arrayList, this.f13310c);
            this.f13309a.registerOnPageChangeCallback(getOnPageChangeCb2());
            this.f13309a.setAdapter(this.b);
            this.f13309a.setFocusable(false);
            this.f13309a.setOnTouchListener(new G1.d());
            if (arrayList.size() == 1 && (arrayList.get(0) instanceof InterfaceC0634u3)) {
                ((InterfaceC0634u3) arrayList.get(0)).Q5(true);
            }
            mi(strA);
            InterfaceC1058a.impl().ifPresent(new V1.v(i10));
            S3.b.impl().ifPresent(new i1(i11));
            if ((com.android.camera.data.data.j.T() || com.android.camera.data.data.j.P()) && !C3290b.b()) {
                marginLayoutParams.bottomMargin -= getResources().getDimensionPixelSize(R.dimen.bcq);
            }
            this.e = (d0) Z.a.i().v(d0.class);
            this.f13314i = strA;
        }
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.G0() && com.android.camera.data.data.o.S()) {
            a.c.f9016m.a();
        }
    }

    @Override // V3.InterfaceC1076j
    public final boolean isNeedMoveDownFilter() {
        for (Fragment fragment : this.b.f13273a) {
            if ((fragment instanceof BeautySmoothLevelFragment) || (fragment instanceof VideoBokehLevelFragment)) {
                return true;
            }
        }
        return false;
    }

    public final void mi(String str) {
        this.d = str;
        List<com.android.camera.data.data.d> list = this.e.f21814m0;
        for (int i10 = 0; i10 < list.size(); i10++) {
            com.android.camera.data.data.d dVar = list.get(i10);
            if (dVar.f12804p.equals(str) || (C0636v0.d(str) && C0636v0.d(dVar.f12804p))) {
                BaseFragmentPagerAdapter2 baseFragmentPagerAdapter2 = this.b;
                if (baseFragmentPagerAdapter2 != null) {
                    baseFragmentPagerAdapter2.createFragment(i10);
                }
                this.f13309a.setCurrentItem(i10, false);
                return;
            }
        }
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    @JacocoForceIgnore
    public final boolean needViewClear() {
        if (com.android.camera.data.data.j.a0()) {
            return true;
        }
        return super.needViewClear();
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void notifyDataChanged(int i10, int i11) {
        BaseFragmentPagerAdapter2 baseFragmentPagerAdapter2;
        super.notifyDataChanged(i10, i11);
        Fragment fragmentCreateFragment = (this.f13309a == null || (baseFragmentPagerAdapter2 = this.b) == null || baseFragmentPagerAdapter2.getItemCount() <= 0) ? null : this.b.createFragment(this.f13309a.getCurrentItem());
        if (fragmentCreateFragment instanceof BaseViewPagerFragment) {
            ((BaseViewPagerFragment) fragmentCreateFragment).notifyDataChanged(i10, i11);
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment, com.android.camera.fragment.InterfaceC1480a
    @JacocoIgnore(ignore = false, key = "isSupportFlashScreenHalo", type = 0)
    public final void notifyThemeChanged(int i10, int i11) {
        BaseFragmentPagerAdapter2 baseFragmentPagerAdapter2;
        if (this.f13309a == null || (baseFragmentPagerAdapter2 = this.b) == null || baseFragmentPagerAdapter2.getItemCount() <= 0) {
            return;
        }
        for (Fragment fragment : this.b.f13273a) {
            if (fragment instanceof BaseViewPagerFragment) {
                ((BaseViewPagerFragment) fragment).notifyThemeChanged(i10, i11);
            }
        }
    }

    @Override // X3.e
    @JacocoForceIgnore
    public final void oc(String str) {
        InterfaceC1498q interfaceC1498q;
        C1495n c1495n = this.f13313h;
        if (c1495n != null) {
            int i10 = this.mCurrentMode;
            HashMap map = c1495n.f13704a;
            if (map == null || map.size() <= 0 || (interfaceC1498q = (InterfaceC1498q) map.get(str)) == null) {
                return;
            }
            interfaceC1498q.v4(i10, false);
        }
    }

    @Override // com.android.camera.fragment.BasePanelFragment, V3.Y
    public final boolean onBackEvent(int i10) {
        if (isHidden()) {
            return false;
        }
        return zh(i10);
    }

    @Override // com.android.camera.fragment.AbstractFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        InterfaceC1058a.impl().ifPresent(new V1.v(11));
        S3.b.impl().ifPresent(new i1(8));
    }

    @Override // com.android.camera.fragment.FragmentViewPagerContainer, com.android.camera.fragment.BaseFragment
    /* JADX INFO: renamed from: onExclusionCallback */
    public final void lambda$exclusiveRequest$1(boolean z4) {
        super.lambda$exclusiveRequest$1(z4);
        V3.H.impl().ifPresent(new C0558f1(25));
        if (this.f13317l == X.h.f9972a || ((Boolean) a1.impl().map(new C0586l(10)).orElse(Boolean.FALSE)).booleanValue()) {
            return;
        }
        a4.d.impl().ifPresent(new V1.p(6));
    }

    @Override // com.android.camera.fragment.AbstractFragment, k3.j
    public final void onLayoutChange(k3.g gVar, k3.g gVar2) {
        BaseFragmentPagerAdapter2 baseFragmentPagerAdapter2;
        super.onLayoutChange(gVar, gVar2);
        if (this.f13309a == null || (baseFragmentPagerAdapter2 = this.b) == null || baseFragmentPagerAdapter2.getItemCount() <= 0) {
            return;
        }
        for (Fragment fragment : this.b.f13273a) {
            if (fragment instanceof BaseViewPagerFragment) {
                ((BaseViewPagerFragment) fragment).onLayoutChange(gVar, gVar2);
            }
        }
    }

    @Override // com.android.camera.fragment.BasePanelFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        this.f13318m.removeCallbacksAndMessages(null);
    }

    @Override // com.android.camera.fragment.BasePanelFragment, com.android.camera.fragment.AbstractFragment, com.android.camera.fragment.InterfaceC1480a
    public final void onShot(X.h hVar) {
        super.onShot(hVar);
        this.f13317l = hVar;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        HashMap map;
        super.onStop();
        d0 d0Var = this.e;
        if (d0Var != null) {
            d0Var.f21812l0 = false;
        }
        C1495n c1495n = this.f13313h;
        if (c1495n == null || (map = c1495n.f13704a) == null) {
            return;
        }
        map.clear();
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideAnimateElement(int i10, List<Completable> list, int i11) {
        super.provideAnimateElement(i10, list, i11);
        if ((i11 & 256) == 256) {
            return;
        }
        if (this.f13311f == -1) {
            unloadFragment();
        } else {
            onBackEvent(4);
        }
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideRotateItem(List<View> list, int i10) {
        ViewPager2 viewPager2;
        super.provideRotateItem(list, i10);
        BaseFragmentPagerAdapter2 baseFragmentPagerAdapter2 = this.b;
        Fragment fragmentCreateFragment = (baseFragmentPagerAdapter2 == null || (viewPager2 = this.f13309a) == null) ? null : baseFragmentPagerAdapter2.createFragment(viewPager2.getCurrentItem());
        if (fragmentCreateFragment instanceof BaseViewPagerFragment) {
            ((BaseViewPagerFragment) fragmentCreateFragment).provideRotateItem(list, i10);
        }
    }

    @Override // com.android.camera.fragment.BasePanelFragment, com.android.camera.fragment.AbstractFragment
    public final void register(S3.f fVar) {
        super.register(fVar);
        S3.g gVar = (S3.g) fVar;
        gVar.a(X3.e.class, this);
        gVar.a(InterfaceC1076j.class, this);
    }

    @Override // com.android.camera.fragment.BasePanelFragment, com.android.camera.fragment.AbstractFragment
    public final void unRegister(S3.f fVar) {
        super.unRegister(fVar);
        S3.g gVar = (S3.g) fVar;
        gVar.b(X3.e.class, this);
        gVar.b(InterfaceC1076j.class, this);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateLayout4GalleryMode(View view, @Nullable Bundle bundle) {
        updateView4Normal(view, bundle);
        ((FrameLayout.LayoutParams) this.f13312g.getLayoutParams()).height = -2;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateLayout4LaptopMode(View view, @Nullable Bundle bundle) {
        updateView4Normal(view, bundle);
        ((FrameLayout.LayoutParams) this.f13309a.getLayoutParams()).height = getResources().getDimensionPixelSize(R.dimen.bwt);
        ((FrameLayout.LayoutParams) this.f13312g.getLayoutParams()).height = -2;
        r5.c.c(C3290b.z(), this.f13312g);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateView(View view, @Nullable Bundle bundle) {
        if (C3290b.b()) {
            super.updateView(view, bundle);
            r5.c.c(C3290b.z() - C3290b.w(), this.f13312g);
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateView4Flip(View view, @Nullable Bundle bundle, boolean z4) {
        super.updateView4Flip(view, bundle, z4);
        r5.c.c(C3290b.z() - (z4 ? 0 : C3290b.w()), this.f13312g);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateView4Normal(View view, @Nullable Bundle bundle) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f13309a.getLayoutParams();
        if (this.mCurrentMode == 229) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
            v0 v0Var = ((u0) Z.a.i().v(u0.class)).b;
            int iF = X.f(R.dimen.dd_);
            layoutParams.height = iF;
            marginLayoutParams.height = iF;
            Rect rectD = v0Var.d();
            layoutParams.width = rectD.height();
            layoutParams.leftMargin = (getResources().getDimensionPixelSize(R.dimen.bry) + ((layoutParams.height / 2) + rectD.left)) - (layoutParams.width / 2);
            layoutParams.bottomMargin = (C3294f.f28100f - rectD.centerY()) - (layoutParams.height / 2);
            layoutParams.gravity = 83;
            view.setLayoutParams(layoutParams);
            view.setRotation(90.0f);
        } else {
            r5.c.c(C3290b.z() - C3290b.w(), this.f13312g);
            marginLayoutParams.height = getHeight();
        }
        this.f13309a.setOrientation(0);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    @SuppressLint({"RtlHardcoded"})
    public final void updateView4Pad(View view, @Nullable Bundle bundle) {
        int iA = C3226a.a(view.getContext());
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f13312g.getLayoutParams();
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.f13309a.getLayoutParams();
        if (C3294f.f28108n) {
            layoutParams.gravity = 19;
            layoutParams.height = -1;
            layoutParams.leftMargin = 0;
            layoutParams.bottomMargin = 0;
            layoutParams2.gravity = 16;
        } else {
            layoutParams.gravity = 83;
            layoutParams.height = -1;
            layoutParams.leftMargin = 0;
            layoutParams.bottomMargin = getResources().getDimensionPixelSize(R.dimen.bcg) + C3290b.p(0).top;
            layoutParams2.gravity = 80;
        }
        layoutParams2.width = -2;
        layoutParams2.height = iA;
        layoutParams2.leftMargin = 0;
        layoutParams2.bottomMargin = 0;
        if (C3290b.d()) {
            if (C3294f.f28108n) {
                layoutParams.height = C3290b.p(1).height();
            } else {
                layoutParams.height = C3290b.p(1).width();
            }
            layoutParams.leftMargin = C3290b.p(0).left;
        } else if (C3290b.c()) {
            layoutParams.gravity = 19;
            layoutParams.leftMargin = 0;
            layoutParams.bottomMargin = 0;
            if (C3294f.f28108n) {
                layoutParams.height = C3290b.p(1).height();
            } else {
                layoutParams.height = C3290b.p(1).width();
            }
            layoutParams2.gravity = 16;
        }
        this.f13312g.setLayoutParams(layoutParams);
        layoutParams.rightMargin = layoutParams.leftMargin;
        this.f13309a.setOrientation(1);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateView4SecondScreen(View view, @Nullable Bundle bundle) {
        super.updateView4SecondScreen(view, bundle);
        this.f13312g.setLayoutDirection(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f13312g.getLayoutParams();
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.f13309a.getLayoutParams();
        layoutParams.gravity = 8388661;
        layoutParams.height = C3290b.k();
        layoutParams.topMargin = 0;
        layoutParams.rightMargin = 0;
        layoutParams2.width = -2;
        layoutParams2.height = -1;
        layoutParams2.rightMargin = getResources().getDimensionPixelSize(R.dimen.dec);
        layoutParams2.gravity = 8388629;
        this.f13309a.setOrientation(1);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateView4Simple(View view, @Nullable Bundle bundle, boolean z4) {
        super.updateView4Simple(view, bundle, z4);
        r5.c.c(C3290b.j(), this.f13312g);
    }

    public final int yh(String str) {
        if (this.e.G()) {
            return 0;
        }
        List<com.android.camera.data.data.d> list = this.e.f21814m0;
        for (int i10 = 0; i10 < list.size(); i10++) {
            if (TextUtils.equals(list.get(i10).f12804p, str)) {
                return i10;
            }
        }
        return 0;
    }

    @JacocoIgnore(ignore = false, key = "!isSupportThemeCV", type = 0)
    public final boolean zh(int i10) {
        ViewPager2 viewPager2;
        InterfaceC1058a interfaceC1058aA;
        int i11;
        int i12 = 4;
        C0594m2.k(i10, "the hideBeautyLayout callingFrom is ", this.TAG);
        if (Objects.equals(this.f13314i, "16") || Objects.equals(this.f13314i, ExifInterface.GPS_MEASUREMENT_2D) || Objects.equals(this.f13314i, "18")) {
            BaseFragmentPagerAdapter2 baseFragmentPagerAdapter2 = this.b;
            Fragment fragmentCreateFragment = (baseFragmentPagerAdapter2 == null || (viewPager2 = this.f13309a) == null) ? null : baseFragmentPagerAdapter2.createFragment(viewPager2.getCurrentItem());
            if (fragmentCreateFragment != null) {
                if (fragmentCreateFragment instanceof FragmentMasterFilterMM) {
                    this.e.L(5, "16");
                    if (((FragmentMasterFilterMM) fragmentCreateFragment).isChangingFilter()) {
                        return false;
                    }
                }
                if (fragmentCreateFragment instanceof FragmentCinematicLUT) {
                    this.e.L(5, "18");
                    if (((FragmentCinematicLUT) fragmentCreateFragment).isChangingFilter()) {
                        return false;
                    }
                }
                if ((fragmentCreateFragment instanceof BeautySmoothLevelFragment) && ((BeautySmoothLevelFragment) fragmentCreateFragment).d) {
                    this.e.L(6, ExifInterface.GPS_MEASUREMENT_2D);
                    return false;
                }
            }
        }
        if (Objects.equals(this.f13314i, "20") && getResetType() == 64 && i10 == 4) {
            return false;
        }
        FrameLayout frameLayout = this.f13312g;
        if ((frameLayout != null && frameLayout.getVisibility() != 0) || this.f13311f == -1) {
            return false;
        }
        if (3 == i10 && (i11 = this.mCurrentMode) != 162 && i11 != 161 && i11 != 183 && i11 != 190 && i11 != 176 && i11 != 180 && i11 != 164 && i11 != 169) {
            return false;
        }
        this.f13311f = -1;
        if (2 == i10 && ((C2300b) Z.a.i().v(C2300b.class)) != null && (interfaceC1058aA = InterfaceC1058a.a()) != null) {
            interfaceC1058aA.k6(0);
        }
        if (this.f13312g == null) {
            return false;
        }
        showSlideMaskView(false);
        unloadFragment();
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.G0() && com.android.camera.data.data.o.S()) {
            a.c.f9016m.b(false);
        }
        V3.B bA = V3.B.a();
        if (bA != null) {
            bA.c9();
        }
        W0.impl().ifPresent(new a2.i(i12));
        S3.j.impl().ifPresent(new V1.x(10));
        return true;
    }
}
