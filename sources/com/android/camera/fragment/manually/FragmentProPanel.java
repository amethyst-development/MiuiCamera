package com.android.camera.fragment.manually;

import A.C0576j;
import A.C0586l;
import A.C0593m1;
import A.C0627t1;
import A.C0630u;
import A.D0;
import A3.C0;
import A3.C0714o0;
import A3.C0738w1;
import A3.H;
import A3.U;
import C3.B;
import L0.J;
import L0.W;
import M5.b;
import S3.f;
import S3.g;
import T.a;
import V3.InterfaceC1094s0;
import V3.Y;
import Xb.I;
import android.annotation.SuppressLint;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.StringRes;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.view.LifecycleRegistry;
import androidx.view.result.ActivityResultCaller;
import androidx.viewpager.widget.ViewPager;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import b0.T;
import com.android.camera.R;
import com.android.camera.data.data.c;
import com.android.camera.data.data.d;
import com.android.camera.fragment.BaseFragmentPagerAdapter2;
import com.android.camera.fragment.BasePanelFragment;
import com.android.camera.fragment.BaseViewPagerFragment;
import com.android.camera.fragment.FragmentViewPagerContainer;
import com.android.camera.ui.WrapContentWidthViewPager;
import com.android.camera2.compat.theme.MiThemeCompat;
import com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceFragment;
import com.android.camera2.compat.theme.custom.mm.manually.FragmentManualWorkspace;
import com.android.camera2.compat.theme.custom.mm.top.k1;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.xiaomi.camera.basic.Global;
import e0.n;
import h2.C2675b;
import i2.C2748d;
import i2.InterfaceC2750f;
import io.reactivex.Completable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import kotlin.jvm.internal.l;
import r5.C3226a;
import s0.C3290b;
import s0.C3294f;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentProPanel extends FragmentViewPagerContainer implements InterfaceC1094s0, ViewPager.OnPageChangeListener {
    public FrameLayout b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public View f14327c;
    public ViewPager2 d;
    public WrapContentWidthViewPager e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public T f14328f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ProFragmentPagerAdapter f14329g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public BaseFragmentPagerAdapter2 f14330h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f14332j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f14333k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f14326a = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final LifecycleRegistry f14331i = new LifecycleRegistry(this);

    @Override // V3.InterfaceC1094s0
    public final boolean M0() {
        return this.f14328f.getComponentValue(this.mCurrentMode).equals(C3290b.U() ? IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE : SessionDescription.SUPPORTED_SDP_VERSION) && C3290b.U();
    }

    @Override // V3.InterfaceC1094s0
    public final void N8(boolean z4) {
        ViewPager2 viewPager2 = this.d;
        if (viewPager2 != null) {
            viewPager2.setUserInputEnabled(z4);
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final boolean autoSwitchLayoutParams() {
        return true;
    }

    @Override // com.android.camera.fragment.BasePanelFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final a constructConfigItem() {
        a.C0102a c0102a = new a.C0102a();
        c0102a.f8491a = false;
        c0102a.b = false;
        c0102a.f8492c = true;
        c0102a.d = 0;
        return c0102a.a();
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public final int getB() {
        return 202;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return R.layout.ed4;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "FragmentProPanel";
    }

    @Override // com.android.camera.fragment.FragmentViewPagerContainer
    public final FragmentStateAdapter getPagerAdapter() {
        return this.f14330h;
    }

    @Override // com.android.camera.fragment.FragmentViewPagerContainer
    public final ViewPager2 getViewPager2() {
        return this.d;
    }

    @Override // V3.InterfaceC1094s0
    public final void importFileContent(Uri uri) {
        ArrayList arrayList;
        ProFragmentPagerAdapter proFragmentPagerAdapter = this.f14329g;
        if (proFragmentPagerAdapter == null || this.e == null || (arrayList = proFragmentPagerAdapter.f13272a) == null || arrayList.size() < this.e.getCurrentItem()) {
            return;
        }
        Fragment fragment = (Fragment) arrayList.get(this.e.getCurrentItem());
        if (fragment instanceof BaseWorkspaceFragment) {
            ((BaseWorkspaceFragment) fragment).importFileContent(uri);
        }
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public final void initView(@NonNull View view) {
        super.initView(view);
        this.f14326a = 1;
        this.f14327c = view;
        this.f14328f = (T) Z.a.a().v(T.class);
        this.b = (FrameLayout) view.findViewById(R.id.container_pro);
        initViewPager();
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
    @SuppressLint({"ClickableViewAccessibility"})
    public final void initViewPager() {
        ProFragmentPagerAdapter proFragmentPagerAdapter = this.f14329g;
        if (proFragmentPagerAdapter != null) {
            FragmentManager childFragmentManager = getChildFragmentManager();
            ArrayList arrayList = proFragmentPagerAdapter.f13272a;
            if (arrayList != null) {
                FragmentTransaction fragmentTransactionBeginTransaction = childFragmentManager.beginTransaction();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    fragmentTransactionBeginTransaction.remove((Fragment) it.next());
                }
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            }
        }
        this.b.removeAllViews();
        ArrayList arrayList2 = new ArrayList();
        List<d> items = this.f14328f.getItems();
        if (items == null) {
            return;
        }
        Iterator it2 = new ArrayList(items).iterator();
        while (it2.hasNext()) {
            String str = ((d) it2.next()).f12804p;
            str.getClass();
            BaseViewPagerFragment workSpaceFragment = !str.equals(SessionDescription.SUPPORTED_SDP_VERSION) ? !str.equals(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE) ? null : MiThemeCompat.getImpl().getOperationManual().getWorkSpaceFragment() : MiThemeCompat.getImpl().getOperationManual().getManuallyFragment();
            if (workSpaceFragment != null) {
                arrayList2.add(workSpaceFragment);
            }
        }
        if (C3290b.U()) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -1);
            Collections.reverse(arrayList2);
            if (this.d == null) {
                this.d = new ViewPager2(getContext());
            }
            this.d.setLayoutParams(layoutParams);
            this.d.setId(R.id.pro_viewPager);
            this.b.addView(this.d);
            this.d.registerOnPageChangeCallback(getOnPageChangeCb2());
            BaseFragmentPagerAdapter2 baseFragmentPagerAdapter2 = new BaseFragmentPagerAdapter2(getChildFragmentManager(), arrayList2, this.f14331i);
            this.f14330h = baseFragmentPagerAdapter2;
            this.d.setAdapter(baseFragmentPagerAdapter2);
            boolean zG = this.f14328f.g();
            if (arrayList2.size() == 1) {
                this.d.setCurrentItem(0, false);
            } else {
                this.d.setCurrentItem(zG ? 1 : 0, false);
            }
            this.d.setOrientation(1);
        } else {
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -2);
            if (this.f14333k) {
                Collections.reverse(arrayList2);
            }
            layoutParams2.gravity = 80;
            BaseFragmentPagerAdapter2 baseFragmentPagerAdapter22 = this.f14330h;
            if (baseFragmentPagerAdapter22 != null) {
                FragmentManager childFragmentManager2 = getChildFragmentManager();
                ArrayList arrayList3 = baseFragmentPagerAdapter22.f13273a;
                if (arrayList3 != null) {
                    FragmentTransaction fragmentTransactionBeginTransaction2 = childFragmentManager2.beginTransaction();
                    Iterator it3 = arrayList3.iterator();
                    while (it3.hasNext()) {
                        fragmentTransactionBeginTransaction2.remove((Fragment) it3.next());
                    }
                    fragmentTransactionBeginTransaction2.commitAllowingStateLoss();
                }
            }
            if (this.e == null) {
                this.e = new WrapContentWidthViewPager(getContext());
            }
            FragmentManager childFragmentManager3 = getChildFragmentManager();
            float dimensionPixelSize = arrayList2.size() != 1 ? 1.0f - (getResources().getDimensionPixelSize(R.dimen.d7n) / C3290b.l()) : 1.0f;
            boolean z4 = this.f14333k;
            ProFragmentPagerAdapter proFragmentPagerAdapter2 = new ProFragmentPagerAdapter(childFragmentManager3, arrayList2);
            proFragmentPagerAdapter2.b = dimensionPixelSize;
            proFragmentPagerAdapter2.f14334c = z4;
            this.f14329g = proFragmentPagerAdapter2;
            this.e.setAdapter(proFragmentPagerAdapter2);
            this.e.setClipChildren(false);
            this.e.setFocusable(false);
            this.e.setLayoutParams(layoutParams2);
            this.e.setId(R.id.pro_viewPager);
            this.b.addView(this.e);
            this.e.addOnPageChangeListener(this);
            boolean zG2 = this.f14328f.g();
            if (arrayList2.size() == 1) {
                this.e.setCurrentItem(0, false);
            } else if (this.f14333k) {
                this.e.setCurrentItem(zG2 ? 1 : 0, false);
            } else {
                this.e.setCurrentItem(!zG2 ? 1 : 0, false);
            }
        }
        setPagerFragmentContainer(arrayList2);
    }

    @Override // V3.InterfaceC1094s0
    public final void o3(int i10) {
        int count;
        if (C3290b.U()) {
            this.d.setCurrentItem(i10, true);
            return;
        }
        this.f14332j = true;
        ProFragmentPagerAdapter proFragmentPagerAdapter = this.f14329g;
        if (proFragmentPagerAdapter == null || (count = proFragmentPagerAdapter.getCount()) <= 1) {
            this.e.setCurrentItem(i10, true);
            return;
        }
        WrapContentWidthViewPager wrapContentWidthViewPager = this.e;
        if (this.f14333k) {
            i10 = (count - 1) - i10;
        }
        wrapContentWidthViewPager.setCurrentItem(i10, true);
    }

    @Override // com.android.camera.fragment.BasePanelFragment, V3.Y
    public final boolean onBackEvent(int i10) {
        WrapContentWidthViewPager wrapContentWidthViewPager;
        ProFragmentPagerAdapter proFragmentPagerAdapter = this.f14329g;
        ActivityResultCaller activityResultCaller = (proFragmentPagerAdapter == null || (wrapContentWidthViewPager = this.e) == null) ? null : (Fragment) proFragmentPagerAdapter.f13272a.get(wrapContentWidthViewPager.getCurrentItem());
        if (activityResultCaller != null) {
            if (activityResultCaller instanceof FragmentManualWorkspace) {
                FragmentManualWorkspace fragmentManualWorkspace = (FragmentManualWorkspace) activityResultCaller;
                if (fragmentManualWorkspace.onBackEvent(i10)) {
                    return true;
                }
                fragmentManualWorkspace.isChangingWorkspace();
                return false;
            }
            if (((Y) activityResultCaller).onBackEvent(i10)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.android.camera.fragment.BasePanelFragment, V3.InterfaceC1061b0
    public final void onContainerVisibilityChange(int i10, int i11, boolean z4) {
        Fragment fragment = C3290b.U() ? (Fragment) Optional.ofNullable(this.f14330h).map(new C2675b(2)).map(new b(this, 3)).orElse(null) : (Fragment) Optional.ofNullable(this.f14329g).map(new C0(24)).map(new k1(this, 2)).orElse(null);
        if (fragment != null) {
            ((BasePanelFragment) fragment).onContainerVisibilityChange(i10, i11, z4);
        }
    }

    @Override // i2.InterfaceC2750f
    public final boolean onCustomWheelScroll(c cVar, int i10, boolean z4, int i11, int i12) {
        WrapContentWidthViewPager wrapContentWidthViewPager = this.e;
        if (wrapContentWidthViewPager != null && i10 >= 0 && wrapContentWidthViewPager.getCurrentItem() != i10) {
            o3(i10);
            return true;
        }
        ActivityResultCaller activityResultCaller = (Fragment) Optional.ofNullable(this.f14329g).map(new C2748d(1)).map(new C0738w1(this, 2)).orElse(null);
        if (activityResultCaller != null) {
            return ((InterfaceC2750f) activityResultCaller).onCustomWheelScroll(cVar, i10, z4, i11, 8);
        }
        return false;
    }

    @Override // com.android.camera.fragment.AbstractFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        WrapContentWidthViewPager wrapContentWidthViewPager = this.e;
        if (wrapContentWidthViewPager != null) {
            wrapContentWidthViewPager.removeOnPageChangeListener(this);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onHiddenChanged(boolean z4) {
        if (z4) {
            return;
        }
        refreshFragment(this.f14328f.getComponentValue(this.mCurrentMode), 0);
    }

    @Override // com.android.camera.fragment.FragmentViewPagerContainer, androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i10) {
        if (i10 == 0) {
            this.f14332j = false;
            ActivityResultCaller activityResultCaller = this.f14333k ? (Fragment) Optional.ofNullable(this.f14329g).map(new H(25)).filter(new W(2)).map(new n(1)).orElse(null) : (Fragment) Optional.ofNullable(this.f14329g).map(new C0630u(28)).filter(new B(3)).map(new C0627t1(25)).orElse(null);
            if (activityResultCaller == null) {
                return;
            }
            ((InterfaceC2750f) activityResultCaller).updateArrow(false, false);
        }
    }

    @Override // com.android.camera.fragment.FragmentViewPagerContainer, androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrolled(int i10, float f10, @Px int i11) {
        ProFragmentPagerAdapter proFragmentPagerAdapter = this.f14329g;
        if (proFragmentPagerAdapter == null || proFragmentPagerAdapter.getCount() <= 1 || this.f14332j || f10 < 0.1f) {
            return;
        }
        ActivityResultCaller activityResultCaller = this.f14333k ? (Fragment) Optional.ofNullable(this.f14329g).map(new C0576j(23)).filter(new D0(5)).map(new C0586l(24)).orElse(null) : (Fragment) Optional.ofNullable(this.f14329g).map(new C0593m1(21)).filter(new He.c(3)).map(new C0714o0(25)).orElse(null);
        if (activityResultCaller != null && i10 == 0) {
            ((InterfaceC2750f) activityResultCaller).updateArrow(true, f10 >= 0.5f);
        }
    }

    @Override // com.android.camera.fragment.FragmentViewPagerContainer, androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i10) {
        String str;
        ProFragmentPagerAdapter proFragmentPagerAdapter;
        int count;
        if (this.f14333k && (proFragmentPagerAdapter = this.f14329g) != null && (count = proFragmentPagerAdapter.getCount()) > 1) {
            i10 = (count - 1) - i10;
        }
        List<d> items = this.f14328f.getItems();
        if (i10 > items.size() - 1) {
            return;
        }
        if (C3290b.U()) {
            ArrayList arrayList = new ArrayList(items);
            Collections.reverse(arrayList);
            str = ((d) arrayList.get(i10)).f12804p;
            int size = this.f14328f.getItems().size();
            T t10 = this.f14328f;
            int iFindIndexOfValue = (size - t10.findIndexOfValue(t10.getComponentValue(this.mCurrentMode))) - 1;
            BaseFragmentPagerAdapter2 baseFragmentPagerAdapter2 = this.f14330h;
            Fragment fragmentCreateFragment = baseFragmentPagerAdapter2 != null ? baseFragmentPagerAdapter2.createFragment(iFindIndexOfValue) : null;
            this.f14328f.setComponentValue(this.mCurrentMode, str);
            if (fragmentCreateFragment instanceof BaseViewPagerFragment) {
                ((BaseViewPagerFragment) fragmentCreateFragment).onViewCreatedAndJumpOut();
            }
        } else {
            str = items.get(i10).f12804p;
            this.f14328f.setComponentValue(this.mCurrentMode, str);
        }
        refreshFragment(str, 0);
    }

    @Override // com.android.camera.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        boolean z4 = this.f14333k;
        boolean zB = I.b(getContext());
        this.f14333k = zB;
        if (z4 != zB) {
            initViewPager();
        }
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideAnimateElement(int i10, List<Completable> list, int i11) {
        int i12 = this.mCurrentMode;
        super.provideAnimateElement(i10, list, i11);
        if (this.f14326a == -1 || (i11 & 256) == 256) {
            return;
        }
        onBackEvent(4);
        if (i12 != i10) {
            initViewPager();
        }
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideRotateItem(List<View> list, int i10) {
        ArrayList arrayList;
        super.provideRotateItem(list, i10);
        ProFragmentPagerAdapter proFragmentPagerAdapter = this.f14329g;
        if (proFragmentPagerAdapter == null || (arrayList = proFragmentPagerAdapter.f13272a) == null) {
            return;
        }
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            Fragment fragment = (Fragment) arrayList.get(i11);
            if (fragment instanceof BaseViewPagerFragment) {
                ((BaseViewPagerFragment) fragment).provideRotateItem(list, i10);
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r5v8, resolved type: androidx.fragment.app.Fragment */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // i2.InterfaceC2750f
    public final void refreshFragment(String str, int i10) {
        if (this.f14328f == null) {
            return;
        }
        if (!C3290b.U()) {
            if (this.e == null || this.f14329g == null) {
                return;
            }
            int iFindIndexOfValue = this.f14328f.findIndexOfValue(str);
            int currentItem = this.e.getCurrentItem();
            int count = this.f14329g.getCount();
            if (this.f14333k && count > 1) {
                currentItem = (count - 1) - currentItem;
            }
            if (iFindIndexOfValue == currentItem) {
                ((InterfaceC2750f) this.f14329g.f13272a.get(this.e.getCurrentItem())).refreshFragment(str, i10);
                return;
            }
            return;
        }
        if (this.d == null || this.f14330h == null) {
            return;
        }
        int size = (this.f14328f.getItems().size() - this.f14328f.findIndexOfValue(str)) - 1;
        int currentItem2 = this.d.getCurrentItem();
        int itemCount = this.f14330h.getItemCount();
        if (this.f14333k && itemCount > 1) {
            currentItem2 = (itemCount - 1) - currentItem2;
        }
        if (size == currentItem2) {
            Fragment fragment = (Fragment) this.f14330h.f13273a.get(this.d.getCurrentItem());
            ((InterfaceC2750f) fragment).refreshFragment(str, i10);
            if (fragment instanceof BaseViewPagerFragment) {
                ((BaseViewPagerFragment) fragment).onViewCreatedAndVisibleToUser(!fragment.isAdded());
            }
        }
    }

    @Override // com.android.camera.fragment.BasePanelFragment, com.android.camera.fragment.AbstractFragment
    public final void register(f fVar) {
        super.register(fVar);
        ((g) fVar).a(InterfaceC1094s0.class, this);
    }

    @Override // V3.InterfaceC1094s0
    public final void requestDisallowInterceptTouchEvent(boolean z4) {
        WrapContentWidthViewPager wrapContentWidthViewPager = this.e;
        if (wrapContentWidthViewPager != null) {
            wrapContentWidthViewPager.requestDisallowInterceptTouchEvent(z4);
        }
    }

    @Override // i2.InterfaceC2750f
    public final void showOrHideExtra(c cVar, @StringRes int i10, boolean z4) {
        ActivityResultCaller activityResultCaller = (Fragment) Optional.ofNullable(this.f14329g).map(new U(17)).map(new J(this, 4)).orElse(null);
        if (activityResultCaller != null) {
            ((InterfaceC2750f) activityResultCaller).showOrHideExtra(cVar, i10, true);
        }
    }

    @Override // com.android.camera.fragment.BasePanelFragment, com.android.camera.fragment.AbstractFragment
    public final void unRegister(f fVar) {
        super.unRegister(fVar);
        ((g) fVar).b(InterfaceC1094s0.class, this);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateLayout4GalleryMode(View view, @Nullable Bundle bundle) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f14327c.getLayoutParams();
        layoutParams.width = C3290b.l();
        layoutParams.gravity = 8388691;
        layoutParams.bottomMargin = C3290b.i();
        layoutParams.height = C3290b.A();
        layoutParams.rightMargin = 0;
        layoutParams.leftMargin = 0;
        this.f14327c.setLayoutParams(layoutParams);
        initViewPager();
        WrapContentWidthViewPager wrapContentWidthViewPager = this.e;
        if (wrapContentWidthViewPager != null) {
            ((ViewGroup.MarginLayoutParams) wrapContentWidthViewPager.getLayoutParams()).height = -1;
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateLayout4LaptopMode(View view, @Nullable Bundle bundle) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f14327c.getLayoutParams();
        layoutParams.width = getResources().getDimensionPixelSize(R.dimen.c1n) + C3290b.l();
        layoutParams.bottomMargin = getResources().getDimensionPixelSize(R.dimen.c1l) + C3290b.j() + C3290b.h();
        layoutParams.height = getResources().getDimensionPixelSize(R.dimen.c1m);
        layoutParams.gravity = 8388691;
        layoutParams.rightMargin = 0;
        layoutParams.leftMargin = 0;
        this.f14327c.setLayoutParams(layoutParams);
        initViewPager();
        ((FrameLayout.LayoutParams) this.e.getLayoutParams()).gravity = 80;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateView4Flip(View view, @Nullable Bundle bundle, boolean z4) {
        super.updateView4Flip(view, bundle, z4);
        ((FrameLayout.LayoutParams) view.getLayoutParams()).bottomMargin = C3290b.i();
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateView4Normal(View view, @Nullable Bundle bundle) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        layoutParams.bottomMargin = C3290b.i();
        layoutParams.width = C3290b.l();
        layoutParams.height = C3290b.A();
        layoutParams.gravity = 81;
        view.setLayoutParams(layoutParams);
        initViewPager();
        WrapContentWidthViewPager wrapContentWidthViewPager = this.e;
        if (wrapContentWidthViewPager != null) {
            ((ViewGroup.MarginLayoutParams) wrapContentWidthViewPager.getLayoutParams()).height = -1;
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateView4Pad(View view, @Nullable Bundle bundle) {
        this.f14333k = I.b(getContext());
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f14327c.getLayoutParams();
        int iD = androidx.constraintlayout.core.a.d(4, C3294f.f28100f, 2);
        if (C3294f.f28108n) {
            layoutParams.height = C3290b.p(1).height();
            layoutParams.bottomMargin = 0;
            layoutParams.gravity = 8388627;
        } else {
            layoutParams.height = ((C3290b.k() - C3290b.G()) - Global.getApplication().getResources().getDimensionPixelSize(R.dimen.bcg)) - iD;
            layoutParams.bottomMargin = C3226a.c(view.getContext(), R.dimen.bp2);
            layoutParams.gravity = 8388691;
        }
        initViewPager();
        ViewPager2 viewPager2 = this.d;
        if (viewPager2 == null) {
            return;
        }
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) viewPager2.getLayoutParams();
        layoutParams2.gravity = 80;
        layoutParams2.height = -2;
        if (C3290b.e()) {
            layoutParams.height = -2;
            layoutParams2.width = -2;
            layoutParams2.bottomMargin = 0;
            Context context = getContext();
            l.f(context, "context");
            layoutParams.leftMargin = C3226a.e(context, R.dimen.bov);
        } else if (C3290b.d()) {
            if (C3294f.f28108n) {
                layoutParams.height = C3290b.p(1).height();
            } else {
                layoutParams.height = C3290b.p(1).width();
            }
            layoutParams.leftMargin = C3290b.p(0).left;
        } else {
            if (C3294f.f28108n) {
                layoutParams.leftMargin = getResources().getDimensionPixelSize(R.dimen.d4t) + C3290b.p(4).left;
                layoutParams.height = C3290b.p(1).width() / 2;
            } else {
                layoutParams.leftMargin = C3290b.p(0).left;
                layoutParams.height = C3290b.p(1).width();
            }
            layoutParams.gravity = 16;
            layoutParams.bottomMargin = 0;
            layoutParams2.gravity = 16;
            layoutParams2.bottomMargin = 0;
            layoutParams2.width = getResources().getDimensionPixelSize(R.dimen.d7x) + getResources().getDimensionPixelSize(R.dimen.d7y) + getResources().getDimensionPixelSize(R.dimen.dju);
        }
        layoutParams2.height = -1;
        layoutParams.rightMargin = layoutParams.leftMargin;
        this.d.setLayoutParams(layoutParams2);
        this.f14327c.setLayoutParams(layoutParams);
    }
}
