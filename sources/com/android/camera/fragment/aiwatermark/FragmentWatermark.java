package com.android.camera.fragment.aiwatermark;

import A.RunnableC0532a0;
import Ib.i;
import Kd.e;
import N3.a;
import N3.b;
import N3.d;
import S3.f;
import V1.v;
import V3.InterfaceC1058a;
import X3.g;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.view.LifecycleRegistry;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.android.camera.R;
import com.android.camera.fragment.BaseFragmentPagerAdapter2;
import com.android.camera.fragment.BaseViewPagerFragment;
import com.android.camera.fragment.FragmentViewPagerContainer;
import com.android.camera.fragment.aiwatermark.adapter.WatermarkAdapter;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.LogU;
import f0.C2300b;
import io.reactivex.Completable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;
import miuix.appcompat.app.AlertDialog;
import r5.c;
import s0.C3290b;
import s0.C3294f;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentWatermark extends FragmentViewPagerContainer implements g, b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C2300b f13511a;
    public ViewPager2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public BaseFragmentPagerAdapter2 f13512c;
    public final LifecycleRegistry d = new LifecycleRegistry(this);
    public e e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f13513f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f13514g;

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    public final void configFragmentData(T.b bVar) {
        super.configFragmentData(bVar);
        bVar.a(4, new int[0]);
        bVar.a(6, new int[0]);
        bVar.a(2, new int[0]);
    }

    @Override // com.android.camera.fragment.BasePanelFragment
    public final int getBottomMenuInfo() {
        return 225;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public final int getB() {
        return 1048574;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return R.layout.e9n;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "FragmentWatermark";
    }

    @Override // com.android.camera.fragment.FragmentViewPagerContainer
    public final FragmentStateAdapter getPagerAdapter() {
        return this.f13512c;
    }

    @Override // com.android.camera.fragment.FragmentViewPagerContainer
    public final ViewPager2 getViewPager2() {
        return this.b;
    }

    @Override // V3.InterfaceC1102w0
    public final void h8(String str) {
        C2300b c2300b;
        if (!isAdded() || this.f13512c == null || (c2300b = this.f13511a) == null || Objects.equals(c2300b.f21779a, str)) {
            return;
        }
        int currentItem = this.b.getCurrentItem();
        if (!TextUtils.isEmpty(str)) {
            this.f13511a.f21779a = str;
        }
        yh(str);
        Fragment fragmentCreateFragment = this.f13512c.createFragment(this.b.getCurrentItem());
        if (fragmentCreateFragment instanceof FragmentBaseWatermark) {
            ((FragmentBaseWatermark) fragmentCreateFragment).onViewCreatedAndVisibleToUser(true);
        }
        switchType(currentItem, this.b.getCurrentItem());
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: androidx.fragment.app.FragmentActivity */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // X3.g
    public final boolean ic(FragmentActivity fragmentActivity, e eVar) {
        this.e = eVar;
        this.f13514g = true;
        a aVar = (a) getActivity();
        if (aVar == null) {
            aVar = (a) fragmentActivity;
        }
        if (aVar != null) {
            return d.m(aVar.G6(this), eVar);
        }
        return false;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public final void initView(@NonNull View view) {
        super.initView(view);
        ViewPager2 viewPager2 = (ViewPager2) view.findViewById(R.id.water_viewPager);
        this.b = viewPager2;
        viewPager2.setUserInputEnabled(false);
        this.f13511a = (C2300b) Z.a.i().v(C2300b.class);
        InterfaceC1058a.impl().ifPresent(new v(11));
        ArrayList arrayList = new ArrayList();
        Iterator<com.android.camera.data.data.d> it = this.f13511a.d.iterator();
        while (it.hasNext()) {
            int iIntValue = Integer.valueOf(it.next().f12804p).intValue();
            if (iIntValue == 0) {
                arrayList.add(new FragmentGenWatermark());
            } else if (iIntValue == 1) {
                arrayList.add(new FragmentSpotsWatermark());
            } else if (iIntValue == 2) {
                arrayList.add(new FragmentFestivalWatermark());
            } else if (iIntValue == 3) {
                arrayList.add(new FragmentASDWatermark());
            } else if (iIntValue == 4) {
                arrayList.add(new FragmentCityWatermark());
            } else if (iIntValue == 11) {
                arrayList.add(new FragmentSuperMoonSilhouetteWatermark());
            } else if (iIntValue == 12) {
                arrayList.add(new FragmentSuperMoonTextWatermark());
            }
        }
        setPagerFragmentContainer(arrayList);
        this.f13512c = new BaseFragmentPagerAdapter2(getChildFragmentManager(), arrayList, this.d);
        this.b.registerOnPageChangeCallback(getOnPageChangeCb2());
        this.b.setAdapter(this.f13512c);
        this.b.setFocusable(false);
        this.b.setOnTouchListener(new G1.d());
        String str = this.f13511a.f21779a;
        if (!TextUtils.isEmpty(str)) {
            this.f13511a.f21779a = str;
        }
        yh(str);
    }

    @Override // com.android.camera.fragment.AbstractFragment, com.android.camera.fragment.InterfaceC1480a
    @JacocoIgnore(ignore = false, key = "isSupportFlashScreenHalo", type = 0)
    public final void notifyThemeChanged(int i10, int i11) {
        ViewPager2 viewPager2;
        super.notifyThemeChanged(i10, i11);
        BaseFragmentPagerAdapter2 baseFragmentPagerAdapter2 = this.f13512c;
        if (baseFragmentPagerAdapter2 == null || (viewPager2 = this.b) == null) {
            return;
        }
        Fragment fragmentCreateFragment = baseFragmentPagerAdapter2.createFragment(viewPager2.getCurrentItem());
        if (fragmentCreateFragment instanceof BaseViewPagerFragment) {
            ((BaseViewPagerFragment) fragmentCreateFragment).notifyThemeChanged(i10, i11);
        }
    }

    @Override // X3.g
    public final void o1() {
        this.f13513f = true;
    }

    @Override // com.android.camera.fragment.BasePanelFragment, V3.Y
    public final boolean onBackEvent(int i10) {
        if (i10 == 3) {
            return false;
        }
        return super.onBackEvent(i10);
    }

    @Override // com.android.camera.fragment.AbstractFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        InterfaceC1058a.impl().ifPresent(new v(11));
    }

    @Override // com.android.camera.fragment.FragmentViewPagerContainer, com.android.camera.fragment.BaseFragment
    /* JADX INFO: renamed from: onExclusionCallback */
    public final void lambda$exclusiveRequest$1(boolean z4) {
        super.lambda$exclusiveRequest$1(z4);
        if (z4) {
            if (this.mCurrentMode == 188) {
                G4.a.e("attr_super_moon_click_effect", null, "click", "none");
                return;
            }
            i iVar = new i();
            iVar.f3746a = "ai_watermark";
            Ib.g gVar = new Ib.g();
            gVar.f3742a = new LinkedHashMap();
            gVar.b = new LinkedHashMap();
            gVar.e = new LinkedHashMap();
            iVar.b = gVar;
            iVar.c("ai_watermark_list_show", "attr_operate_state");
            iVar.d();
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment, k3.j
    public final void onLayoutChange(k3.g gVar, k3.g gVar2) {
        BaseFragmentPagerAdapter2 baseFragmentPagerAdapter2;
        super.onLayoutChange(gVar, gVar2);
        if (this.b == null || (baseFragmentPagerAdapter2 = this.f13512c) == null || baseFragmentPagerAdapter2.getItemCount() <= 0) {
            return;
        }
        for (Fragment fragment : this.f13512c.f13273a) {
            if (fragment instanceof BaseViewPagerFragment) {
                ((BaseViewPagerFragment) fragment).onLayoutChange(gVar, gVar2);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment, N3.b
    public final void onRequestPermissionsResult(int i10, @NonNull String[] strArr, @NonNull int[] iArr) {
        super.onRequestPermissionsResult(i10, strArr, iArr);
        this.f13514g = false;
        if (i10 == 101) {
            if (d.i(strArr, iArr)) {
                LogU.i(this.TAG, "onRequestPermissionsResult: is location granted = true");
                e eVar = this.e;
                if (eVar != null) {
                    eVar.a();
                    this.e = null;
                    return;
                }
                return;
            }
            if (getActivity() == null) {
                LogU.i(this.TAG, "get activity: null");
                return;
            }
            if (d.o(getActivity(), i10)) {
                LogU.i(this.TAG, "onRequestPermissionsResult: is location denied");
                return;
            }
            e eVar2 = this.e;
            if (eVar2 != null) {
                eVar2.T("pref_camera_recordlocation_key");
            }
        }
    }

    @Override // com.android.camera.fragment.BaseFragment, androidx.fragment.app.Fragment
    @JacocoForceIgnore
    public final void onResume() {
        super.onResume();
        if (this.e != null && d.c() && this.f13513f) {
            this.e.a();
            this.e = null;
            this.f13513f = false;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        WatermarkAdapter watermarkAdapter;
        AlertDialog alertDialog;
        super.onStop();
        e eVar = this.e;
        if (eVar == null || (alertDialog = (watermarkAdapter = (WatermarkAdapter) eVar.d).f13516c) == null) {
            return;
        }
        alertDialog.dismiss();
        watermarkAdapter.f13516c = null;
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideAnimateElement(int i10, List<Completable> list, int i11) {
        super.provideAnimateElement(i10, list, i11);
        if ((i11 & 256) == 256) {
            return;
        }
        super.onBackEvent(4);
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideRotateItem(List<View> list, int i10) {
        ViewPager2 viewPager2;
        super.provideRotateItem(list, i10);
        BaseFragmentPagerAdapter2 baseFragmentPagerAdapter2 = this.f13512c;
        if (baseFragmentPagerAdapter2 == null || (viewPager2 = this.b) == null) {
            return;
        }
        Fragment fragmentCreateFragment = baseFragmentPagerAdapter2.createFragment(viewPager2.getCurrentItem());
        if (fragmentCreateFragment instanceof BaseViewPagerFragment) {
            ((BaseViewPagerFragment) fragmentCreateFragment).provideRotateItem(list, i10);
        }
    }

    @Override // N3.b
    public final boolean r9() {
        return this.f13514g;
    }

    @Override // com.android.camera.fragment.BasePanelFragment, com.android.camera.fragment.AbstractFragment
    public final void register(f fVar) {
        super.register(fVar);
        ((S3.g) fVar).a(g.class, this);
    }

    @Override // com.android.camera.fragment.BasePanelFragment, com.android.camera.fragment.AbstractFragment
    public final void unRegister(f fVar) {
        super.unRegister(fVar);
        ((S3.g) fVar).b(g.class, this);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    @JacocoIgnore(ignore = false, key = "isFoldingPhone", type = 0)
    public final void updateLayout4GalleryMode(View view, @Nullable Bundle bundle) {
        c.c(C3290b.z() - C3290b.w(), view);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        layoutParams.width = C3290b.l();
        layoutParams.height = getHeight();
        layoutParams.rightMargin = 0;
        layoutParams.leftMargin = 0;
        view.setLayoutParams(layoutParams);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.b.getLayoutParams();
        marginLayoutParams.width = C3290b.l();
        this.b.setLayoutParams(marginLayoutParams);
        this.b.setOrientation(0);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    @JacocoIgnore(ignore = false, key = "isFoldingPhone", type = 0)
    public final void updateLayout4LaptopMode(View view, @Nullable Bundle bundle) {
        c.c(C3290b.z() - C3290b.w(), view);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        layoutParams.width = C3290b.l();
        layoutParams.rightMargin = 0;
        layoutParams.height = getHeight();
        layoutParams.leftMargin = 0;
        view.setLayoutParams(layoutParams);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.b.getLayoutParams();
        marginLayoutParams.width = C3290b.l();
        marginLayoutParams.height = getResources().getDimensionPixelSize(R.dimen.dd_);
        this.b.setLayoutParams(marginLayoutParams);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateView(View view, @Nullable Bundle bundle) {
        super.updateView(view, bundle);
        this.b.setOrientation(C3290b.U() ? 1 : 0);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateView4Normal(View view, @Nullable Bundle bundle) {
        super.updateView4Normal(view, bundle);
        c.b(view);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0116  */
    @Override // com.android.camera.fragment.AbstractFragment
    @JacocoIgnore(ignore = false, key = "isPad", type = 0)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void updateView4Pad(View view, @Nullable Bundle bundle) {
        int dimensionPixelSize;
        int i10;
        int i11;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        layoutParams.gravity = 83;
        layoutParams.width = -2;
        if (C3294f.f28108n) {
            layoutParams.bottomMargin = getResources().getDimensionPixelSize(R.dimen.d3n) + ((C3294f.f28100f - (getResources().getDimensionPixelSize(R.dimen.e0x) * 3)) / 2);
            layoutParams.height = getResources().getDimensionPixelSize(R.dimen.b9k) * 3;
        } else {
            layoutParams.bottomMargin = getResources().getDimensionPixelSize(R.dimen.b9i) + (C3294f.f28100f / 3);
            layoutParams.height = getContext().getResources().getDimensionPixelSize(R.dimen.b9j) * 4;
        }
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.e0x);
        if (C3290b.e()) {
            if (C3294f.f28108n) {
                dimensionPixelSize = ((C3294f.f28101g - getResources().getDimensionPixelSize(R.dimen.d5f)) - getResources().getDimensionPixelSize(R.dimen.d5e)) - getResources().getDimensionPixelSize(R.dimen.cuy);
                i10 = dimensionPixelSize2 / 2;
            } else {
                dimensionPixelSize = ((C3290b.p(5).left - C3290b.p(1).left) / 2) + C3290b.p(1).left;
                i10 = dimensionPixelSize2 / 2;
            }
        } else {
            if (C3294f.f28108n) {
                i11 = C3290b.p(4).left;
                layoutParams.leftMargin = i11;
                view.setLayoutParams(layoutParams);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.b.getLayoutParams();
                marginLayoutParams.height = getContext().getResources().getDimensionPixelSize(R.dimen.b9j) * 4;
                marginLayoutParams.width = getContext().getResources().getDimensionPixelSize(R.dimen.b9j);
                int i12 = C3294f.f28105k;
                marginLayoutParams.bottomMargin = i12 / 4;
                if (C3294f.f28108n) {
                    marginLayoutParams.bottomMargin = i12 / 3;
                    marginLayoutParams.height = getContext().getResources().getDimensionPixelSize(R.dimen.b9k) * 3;
                }
                this.b.setLayoutParams(marginLayoutParams);
            }
            dimensionPixelSize = ((C3290b.p(1).left - C3290b.p(0).left) / 2) + C3290b.p(0).left;
            i10 = dimensionPixelSize2 / 2;
        }
        i11 = dimensionPixelSize - i10;
        layoutParams.leftMargin = i11;
        view.setLayoutParams(layoutParams);
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.b.getLayoutParams();
        marginLayoutParams2.height = getContext().getResources().getDimensionPixelSize(R.dimen.b9j) * 4;
        marginLayoutParams2.width = getContext().getResources().getDimensionPixelSize(R.dimen.b9j);
        int i122 = C3294f.f28105k;
        marginLayoutParams2.bottomMargin = i122 / 4;
        if (C3294f.f28108n) {
        }
        this.b.setLayoutParams(marginLayoutParams2);
    }

    public final void yh(String str) {
        ArrayList<com.android.camera.data.data.d> arrayList = this.f13511a.d;
        O.a aVar = new O.a(this.b);
        aVar.f5913i = 0.1f;
        aVar.f5917f = new RunnableC0532a0(this, 10);
        Completable.create(aVar).subscribe();
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            if (arrayList.get(i10).f12804p.equals(str)) {
                this.b.setCurrentItem(i10, false);
                return;
            }
        }
    }
}
