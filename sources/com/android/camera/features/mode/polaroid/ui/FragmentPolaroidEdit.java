package com.android.camera.features.mode.polaroid.ui;

import A.H1;
import A.P;
import A.RunnableC0556f;
import A.RunnableC0650y;
import E3.b;
import F1.A;
import F1.C0867f;
import F1.C0868g;
import F1.t;
import G1.c;
import G1.d;
import G1.e;
import G1.m;
import Ib.g;
import Ib.i;
import V3.InterfaceC1074i;
import Xb.p;
import Xb.u;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.view.LifecycleRegistry;
import androidx.view.result.ActivityResultCaller;
import androidx.viewpager2.widget.ViewPager2;
import com.android.camera.R;
import com.android.camera.data.data.h;
import com.android.camera.effect.EffectController;
import com.android.camera.fragment.BaseFragmentPagerAdapter2;
import com.android.camera.fragment.BaseViewPagerFragment;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import io.reactivex.Completable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;
import kotlin.jvm.internal.l;
import miuix.appcompat.app.AlertDialog;
import o3.k;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentPolaroidEdit extends BaseViewPagerFragment implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ViewPager2 f13171a;
    public BaseFragmentPagerAdapter2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LifecycleRegistry f13172c = new LifecycleRegistry(this);
    public m d;
    public TextView e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public TextView f13173f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ImageView f13174g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ImageView f13175h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public e f13176i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public A f13177j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public AlertDialog f13178k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f13179l;

    public class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            FragmentPolaroidEdit fragmentPolaroidEdit = FragmentPolaroidEdit.this;
            m mVar = fragmentPolaroidEdit.d;
            if (mVar != null) {
                FragmentPolaroidReview fragmentPolaroidReview = (FragmentPolaroidReview) mVar.b;
                fragmentPolaroidReview.b.setVisibility(0);
                fragmentPolaroidReview.f13186a.setVisibility(0);
                fragmentPolaroidReview.f13187c.setVisibility(0);
            }
            BaseFragmentPagerAdapter2 baseFragmentPagerAdapter2 = fragmentPolaroidEdit.b;
            FragmentManager childFragmentManager = fragmentPolaroidEdit.getChildFragmentManager();
            ArrayList arrayList = baseFragmentPagerAdapter2.f13273a;
            if (arrayList != null) {
                FragmentTransaction fragmentTransactionBeginTransaction = childFragmentManager.beginTransaction();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    fragmentTransactionBeginTransaction.remove((Fragment) it.next());
                }
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            }
            u.c(fragmentPolaroidEdit.getFragmentManager(), fragmentPolaroidEdit.getFragmentTag());
        }
    }

    public static void Yf(FragmentPolaroidEdit fragmentPolaroidEdit) {
        Log.d(fragmentPolaroidEdit.TAG, "showCancelDialog onClick positive", new Object[0]);
        AlertDialog alertDialog = fragmentPolaroidEdit.f13178k;
        if (alertDialog != null) {
            alertDialog.dismiss();
            fragmentPolaroidEdit.f13178k = null;
        }
        FragmentPolaroidReview fragmentPolaroidReview = (FragmentPolaroidReview) fragmentPolaroidEdit.d.b;
        t tVar = fragmentPolaroidReview.f13190h.f2548p;
        h.p1(tVar.f2632c);
        EffectController.q().L(tVar.f2632c);
        t tVar2 = fragmentPolaroidReview.f13190h.f2545m;
        Log.d("InstantPhotoUtil", "reset PictureEdit data", new Object[0]);
        tVar2.b = IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE;
        tVar2.d = false;
        tVar2.e = false;
        tVar2.f2633f = false;
        C0868g c0868g = fragmentPolaroidReview.f13198p;
        c0868g.getClass();
        CompletableFuture<Bitmap> completableFutureSupplyAsync = CompletableFuture.supplyAsync(new C0867f(c0868g));
        fragmentPolaroidReview.f13197o = completableFutureSupplyAsync;
        completableFutureSupplyAsync.thenAccept((Consumer<? super Bitmap>) new b(fragmentPolaroidReview, 1));
        fragmentPolaroidEdit.ah();
    }

    public final void ah() {
        if (!isAdded() || getView() == null) {
            return;
        }
        if (this.f13179l) {
            Log.d(this.TAG, "Fragment dismiss duplicate, skip", new Object[0]);
            return;
        }
        k.b bVar = new k.b();
        bVar.f27082c = 1.0f;
        bVar.d = 0.0f;
        bVar.f27083f = 8;
        bVar.f27081a = 0.0f;
        bVar.b = 50.0f;
        bVar.e = 100L;
        bVar.f27085h = new a();
        new k(bVar).a(getView());
        exclusiveRequest(false);
        this.f13179l = true;
    }

    @Override // com.android.camera.fragment.BaseViewPagerFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public final int getB() {
        return 0;
    }

    @Override // com.android.camera.fragment.BasePanelFragment, V3.InterfaceC1074i
    public final int getHeight() {
        BaseFragmentPagerAdapter2 baseFragmentPagerAdapter2 = this.b;
        int iMax = 0;
        if (baseFragmentPagerAdapter2 == null) {
            return 0;
        }
        for (ActivityResultCaller activityResultCaller : baseFragmentPagerAdapter2.f13273a) {
            if (activityResultCaller instanceof InterfaceC1074i) {
                iMax = Math.max(((InterfaceC1074i) activityResultCaller).getHeight(), iMax);
            }
        }
        return iMax;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return R.layout.ed1;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "FragmentPolaroidEdit";
    }

    public final void h8(String str) {
        if (!isAdded() || this.b == null || TextUtils.equals(this.f13177j.f2546n.f2631a, str)) {
            return;
        }
        int currentItem = this.f13171a.getCurrentItem();
        A a10 = this.f13177j;
        a10.getClass();
        t tVar = a10.f2546n;
        tVar.getClass();
        tVar.f2631a = str;
        yh(str);
        int currentItem2 = this.f13171a.getCurrentItem();
        BaseFragmentPagerAdapter2 baseFragmentPagerAdapter2 = this.b;
        if (baseFragmentPagerAdapter2 == null || this.f13171a == null) {
            return;
        }
        ((BaseViewPagerFragment) baseFragmentPagerAdapter2.createFragment(currentItem2)).animRightOrLeftSlide(currentItem2 < currentItem);
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public final void initView(@NonNull View view) {
        super.initView(view);
        ViewPager2 viewPager2 = (ViewPager2) view.findViewById(R.id.polaroid_edit_viewPager);
        this.f13171a = viewPager2;
        viewPager2.setUserInputEnabled(false);
        this.e = (TextView) view.findViewById(R.id.text_tab_filter);
        this.f13173f = (TextView) view.findViewById(R.id.text_tab_watermark);
        this.f13174g = (ImageView) view.findViewById(R.id.edit_done);
        this.f13175h = (ImageView) view.findViewById(R.id.edit_cancel);
        this.e.setOnClickListener(this);
        this.f13173f.setOnClickListener(this);
        this.f13174g.setOnClickListener(this);
        this.f13175h.setOnClickListener(this);
        this.f13177j = (A) Z.a.d().a(A.class);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new FragmentPolaroidFilter());
        arrayList.add(new FragmentPolaroidFrame());
        this.b = new BaseFragmentPagerAdapter2(getChildFragmentManager(), arrayList, this.f13172c);
        ViewPager2 viewPager22 = this.f13171a;
        if (this.f13176i == null) {
            this.f13176i = new e(this);
        }
        viewPager22.registerOnPageChangeCallback(this.f13176i);
        this.f13171a.setAdapter(this.b);
        this.f13171a.setFocusable(false);
        this.f13171a.setOnTouchListener(new d());
        ((ViewGroup.MarginLayoutParams) this.f13171a.getLayoutParams()).height = getHeight();
        A a10 = this.f13177j;
        String str = a10.f2546n.f2631a;
        a10.getClass();
        l.f(str, "<set-?>");
        t tVar = a10.f2546n;
        tVar.getClass();
        tVar.f2631a = str;
        yh(str);
    }

    @Override // com.android.camera.fragment.AbstractFragment, com.android.camera.fragment.InterfaceC1480a
    @JacocoIgnore(ignore = false, key = "isSupportFlashScreenHalo", type = 0)
    public final void notifyThemeChanged(int i10, int i11) {
        ViewPager2 viewPager2;
        super.notifyThemeChanged(i10, i11);
        BaseFragmentPagerAdapter2 baseFragmentPagerAdapter2 = this.b;
        if (baseFragmentPagerAdapter2 == null || (viewPager2 = this.f13171a) == null) {
            return;
        }
        Fragment fragmentCreateFragment = baseFragmentPagerAdapter2.createFragment(viewPager2.getCurrentItem());
        if (fragmentCreateFragment instanceof BaseViewPagerFragment) {
            ((BaseViewPagerFragment) fragmentCreateFragment).notifyThemeChanged(i10, i11);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.edit_done) {
            i iVar = new i();
            iVar.f3746a = "key_common";
            g gVar = new g();
            gVar.f3742a = new LinkedHashMap();
            gVar.b = new LinkedHashMap();
            gVar.e = new LinkedHashMap();
            iVar.b = gVar;
            iVar.c("attr_sure", "attr_feature_name");
            iVar.d();
            ((FragmentPolaroidReview) this.d.b).rf();
            ah();
            i iVar2 = new i();
            iVar2.f3746a = "key_instant_edit";
            g gVar2 = new g();
            gVar2.f3742a = new LinkedHashMap();
            gVar2.b = new LinkedHashMap();
            gVar2.e = new LinkedHashMap();
            iVar2.b = gVar2;
            A a10 = this.f13177j;
            iVar2.a(new I4.a(a10.f2547o.b, a10.f2549q.d, a10.f2550r.e, a10.f2551s.f2633f, true));
            iVar2.d();
            return;
        }
        if (id2 != R.id.edit_cancel) {
            if (id2 == R.id.text_tab_filter) {
                h8(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
                return;
            } else {
                if (id2 == R.id.text_tab_watermark) {
                    h8(ExifInterface.GPS_MEASUREMENT_2D);
                    return;
                }
                return;
            }
        }
        A a11 = this.f13177j;
        if (!a11.f2549q.d && a11.f2548p.f2632c == h.K() && TextUtils.equals(this.f13177j.f2547o.b, IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE)) {
            ah();
            return;
        }
        zh();
        i iVar3 = new i();
        iVar3.f3746a = "key_common";
        g gVar3 = new g();
        gVar3.f3742a = new LinkedHashMap();
        gVar3.b = new LinkedHashMap();
        gVar3.e = new LinkedHashMap();
        iVar3.b = gVar3;
        iVar3.c("attr_cancel", "attr_feature_name");
        iVar3.d();
    }

    @Override // com.android.camera.fragment.BasePanelFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        AlertDialog alertDialog = this.f13178k;
        if (alertDialog != null) {
            alertDialog.dismiss();
            this.f13178k = null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        this.f13179l = false;
    }

    @Override // com.android.camera.fragment.BaseViewPagerFragment, com.android.camera.fragment.BasePanelFragment, com.android.camera.fragment.BaseFragment, com.android.camera.fragment.AbstractFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        if (view != null) {
            view.animate().cancel();
            k.b bVar = new k.b();
            bVar.e = 300L;
            bVar.f27082c = 0.0f;
            bVar.d = 1.0f;
            bVar.f27083f = 0;
            bVar.f27081a = -(-getResources().getDimensionPixelSize(R.dimen.ddv));
            bVar.b = 0.0f;
            bVar.f27084g = new Ui.g();
            new k(bVar).a(view);
        }
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideRotateItem(List<View> list, int i10) {
        ViewPager2 viewPager2;
        super.provideRotateItem(list, i10);
        BaseFragmentPagerAdapter2 baseFragmentPagerAdapter2 = this.b;
        if (baseFragmentPagerAdapter2 == null || (viewPager2 = this.f13171a) == null) {
            return;
        }
        Fragment fragmentCreateFragment = baseFragmentPagerAdapter2.createFragment(viewPager2.getCurrentItem());
        if (fragmentCreateFragment instanceof BaseViewPagerFragment) {
            ((BaseViewPagerFragment) fragmentCreateFragment).provideRotateItem(list, i10);
        }
    }

    public final void yh(String str) {
        ArrayList arrayList = new ArrayList();
        com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
        dVar.f12793c = -1;
        dVar.d = -1;
        dVar.e = -1;
        dVar.f12794f = -1;
        dVar.f12797i = -1;
        dVar.f12798j = -1;
        dVar.f12814z = 0;
        dVar.f12804p = IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE;
        dVar.f12799k = R.string.g4b;
        com.android.camera.data.data.d dVarB = P.b(arrayList, dVar);
        dVarB.f12793c = -1;
        dVarB.d = -1;
        dVarB.e = -1;
        dVarB.f12794f = -1;
        dVarB.f12797i = -1;
        dVarB.f12798j = -1;
        dVarB.f12814z = 0;
        dVarB.f12804p = ExifInterface.GPS_MEASUREMENT_2D;
        dVarB.f12799k = R.string.g4g;
        arrayList.add(dVarB);
        O.a aVar = new O.a(this.f13171a);
        aVar.f5913i = 0.1f;
        aVar.f5917f = new RunnableC0556f(this, 5);
        Completable.create(aVar).subscribe();
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            if (((com.android.camera.data.data.d) arrayList.get(i10)).f12804p.equals(str)) {
                this.f13171a.setCurrentItem(i10, false);
                return;
            }
        }
    }

    public final void zh() {
        AlertDialog alertDialog = this.f13178k;
        if (alertDialog == null || !alertDialog.isShowing()) {
            AlertDialog alertDialogB = p.b(getContext(), getContext().getString(R.string.g4a), null, getContext().getString(R.string.fg5), new H1(this, 5), null, null, getContext().getString(R.string.ffo), new RunnableC0650y(this, 4));
            this.f13178k = alertDialogB;
            alertDialogB.setOnDismissListener(new c(this, 0));
        }
    }
}
