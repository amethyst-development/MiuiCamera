package com.android.camera.fragment.fastmotion;

import S3.f;
import S3.g;
import T.a;
import V3.B;
import V3.InterfaceC1084n;
import X3.b;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.view.LifecycleRegistry;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import b2.ViewOnTouchListenerC1338a;
import com.android.camera.R;
import com.android.camera.data.data.c;
import com.android.camera.data.data.d;
import com.android.camera.fragment.BaseFragment;
import com.android.camera.fragment.BaseFragmentPagerAdapter2;
import com.android.camera.fragment.FragmentViewPagerContainer;
import com.android.camera.fragment.fastmotion.FragmentFastMotionExtra;
import com.android.camera.ui.FastmotionIndicatorView;
import f0.C2294G;
import f0.C2295H;
import f0.C2297J;
import io.reactivex.Completable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import s0.C3290b;
import z2.C3736c;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentFastMotion extends FragmentViewPagerContainer implements b, FragmentFastMotionExtra.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f14143a;
    public View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TextView f14144c;
    public FastmotionIndicatorView d;
    public TextView e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public TextView f14145f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f14146g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public View f14147h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public C2294G f14148i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ViewPager2 f14149j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public BaseFragmentPagerAdapter2 f14150k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final LifecycleRegistry f14151l = new LifecycleRegistry(this);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final a f14152m = new a(Looper.getMainLooper());

    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            int i10 = message.what;
            FragmentFastMotion fragmentFastMotion = FragmentFastMotion.this;
            if (i10 == 1) {
                fragmentFastMotion.zh();
            } else if (i10 == 2 && !TextUtils.isEmpty(fragmentFastMotion.f14143a)) {
                fragmentFastMotion.b.announceForAccessibility(fragmentFastMotion.f14143a);
            }
        }
    }

    public final void Fh(String str) {
        ArrayList<d> arrayList = this.f14148i.f21763a;
        O.a aVar = new O.a(this.f14149j);
        aVar.f5913i = 0.1f;
        Completable.create(aVar).subscribe();
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            if (arrayList.get(i10).f12804p.equals(str)) {
                this.f14148i.b = str;
                this.f14149j.setCurrentItem(i10, false);
                return;
            }
        }
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    public final void configFragmentData(T.b bVar) {
        super.configFragmentData(bVar);
        bVar.a(4, new int[0]);
        bVar.a(6, new int[0]);
        bVar.a(2, new int[0]);
    }

    @Override // com.android.camera.fragment.BasePanelFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final T.a constructConfigItem() {
        a.C0102a c0102a = new a.C0102a();
        c0102a.f8491a = false;
        c0102a.b = true;
        c0102a.f8492c = true;
        c0102a.d = 0;
        return c0102a.a();
    }

    @Override // com.android.camera.fragment.BasePanelFragment
    public final int getBottomMenuInfo() {
        return 228;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public final int getB() {
        return 16777201;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return C3290b.U() ? R.layout.eam : R.layout.eal;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "FragmentFastMotion";
    }

    @Override // com.android.camera.fragment.FragmentViewPagerContainer
    public final FragmentStateAdapter getPagerAdapter() {
        return this.f14150k;
    }

    @Override // com.android.camera.fragment.FragmentViewPagerContainer
    public final ViewPager2 getViewPager2() {
        return this.f14149j;
    }

    @Override // V3.InterfaceC1102w0
    public final void h8(String str) {
        C2294G c2294g = this.f14148i;
        if (c2294g == null || c2294g.b.equals(str)) {
            return;
        }
        int currentItem = this.f14149j.getCurrentItem();
        Fh(str);
        switchType(currentItem, this.f14149j.getCurrentItem());
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public final void initView(@NonNull View view) {
        super.initView(view);
        this.f14147h = view;
        View viewFindViewById = view.findViewById(R.id.fastmotion_tip_layout);
        this.b = viewFindViewById;
        this.d = (FastmotionIndicatorView) viewFindViewById.findViewById(R.id.fastmotion_pro_top_tip_layout_indicator);
        this.f14144c = (TextView) this.b.findViewById(R.id.fastmotion_pro_top_tip_layout_title);
        this.e = (TextView) this.b.findViewById(R.id.fastmotion_pro_top_tip_layout_speed_desc);
        this.f14145f = (TextView) this.b.findViewById(R.id.fastmotion_pro_top_tip_layout_save_time);
        this.f14144c.setVisibility(8);
        Y.d.e(this.f14144c, R.style.h_x);
        Y.d.e(this.e, R.style.h_x);
        Y.d.e(this.f14145f, R.style.h_x);
        this.f14149j = (ViewPager2) view.findViewById(R.id.fast_motion_viewPager);
        this.f14148i = (C2294G) Z.a.i().v(C2294G.class);
        ArrayList arrayList = new ArrayList();
        Iterator<d> it = this.f14148i.f21763a.iterator();
        while (it.hasNext()) {
            int iIntValue = Integer.valueOf(it.next().f12804p).intValue();
            FragmentFastMotionExtra fragmentFastMotionExtra = new FragmentFastMotionExtra();
            if (iIntValue == 1) {
                fragmentFastMotionExtra.Eg((c) Z.a.i().v(C2297J.class), this.mCurrentMode, this);
            } else if (iIntValue != 2) {
                fragmentFastMotionExtra = null;
            } else {
                fragmentFastMotionExtra.Eg((c) Z.a.i().v(C2295H.class), this.mCurrentMode, this);
            }
            if (fragmentFastMotionExtra != null) {
                arrayList.add(fragmentFastMotionExtra);
            }
        }
        this.f14149j.setUserInputEnabled(false);
        this.f14149j.registerOnPageChangeCallback(getOnPageChangeCb2());
        setPagerFragmentContainer(arrayList);
        BaseFragmentPagerAdapter2 baseFragmentPagerAdapter2 = new BaseFragmentPagerAdapter2(getChildFragmentManager(), arrayList, this.f14151l);
        this.f14150k = baseFragmentPagerAdapter2;
        this.f14149j.setAdapter(baseFragmentPagerAdapter2);
        this.f14149j.setFocusable(false);
        this.f14149j.setOnTouchListener(new ViewOnTouchListenerC1338a(0));
        Fh(this.f14148i.b);
        B bA = B.a();
        if (bA != null) {
            bA.Fd(new boolean[0]);
        }
    }

    @Override // com.android.camera.fragment.BasePanelFragment
    public final boolean isOnlySlideBar() {
        return true;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final boolean notifyLayoutResetType() {
        return true;
    }

    @Override // com.android.camera.fragment.AbstractFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        this.f14146g = true;
        zh();
        super.onDestroyView();
    }

    @Override // com.android.camera.fragment.FragmentViewPagerContainer, com.android.camera.fragment.BaseFragment
    /* JADX INFO: renamed from: onExclusionCallback */
    public final void lambda$exclusiveRequest$1(boolean z4) {
        super.lambda$exclusiveRequest$1(z4);
        B bA = B.a();
        if (bA != null) {
            bA.Fd(z4);
        }
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideAnimateElement(int i10, List<Completable> list, int i11) {
        super.provideAnimateElement(i10, list, i11);
        if ((i11 & 256) == 256 || i11 == 512) {
            onBackEvent(10);
        } else {
            onBackEvent(4);
        }
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideRotateItem(List<View> list, int i10) {
        ArrayList arrayList;
        super.provideRotateItem(list, i10);
        BaseFragmentPagerAdapter2 baseFragmentPagerAdapter2 = this.f14150k;
        if (baseFragmentPagerAdapter2 != null && (arrayList = baseFragmentPagerAdapter2.f13273a) != null) {
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                ((BaseFragment) arrayList.get(i11)).provideRotateItem(list, i10);
            }
        }
        yh();
    }

    @Override // com.android.camera.fragment.BasePanelFragment, com.android.camera.fragment.AbstractFragment
    public final void register(f fVar) {
        super.register(fVar);
        ((g) fVar).a(b.class, this);
    }

    @Override // com.android.camera.fragment.BasePanelFragment, com.android.camera.fragment.AbstractFragment
    public final void unRegister(f fVar) {
        super.unRegister(fVar);
        ((g) fVar).b(b.class, this);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateLayout4LaptopMode(View view, @Nullable Bundle bundle) {
        super.updateLayout4LaptopMode(view, bundle);
        ((FrameLayout.LayoutParams) view.getLayoutParams()).bottomMargin = getResources().getDimensionPixelSize(R.dimen.c1r) + C3290b.h();
        this.f14149j.getLayoutParams().height = getResources().getDimensionPixelSize(R.dimen.c1s);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateView(View view, @Nullable Bundle bundle) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        if (C3290b.U()) {
            layoutParams.width = getResources().getDimensionPixelSize(R.dimen.bua) + getResources().getDimensionPixelSize(R.dimen.bu_);
            layoutParams.bottomMargin = 0;
            layoutParams.height = getResources().getDimensionPixelSize(R.dimen.d4h);
            layoutParams.gravity = 19;
            this.f14149j.setOrientation(1);
        } else {
            r5.c.c(C3290b.z() - C3290b.w(), this.f14147h);
            ((ViewGroup.MarginLayoutParams) this.f14149j.getLayoutParams()).height = getHeight();
            layoutParams.gravity = 81;
            this.f14149j.setOrientation(0);
        }
        view.setLayoutParams(layoutParams);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateView4Flip(View view, @Nullable Bundle bundle, boolean z4) {
        super.updateView4Flip(view, bundle, z4);
        r5.c.c(C3290b.z() - (z4 ? 0 : C3290b.w()), this.f14147h);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateView4Normal(View view, @Nullable Bundle bundle) {
        super.updateView4Normal(view, bundle);
        if (C3290b.V()) {
            r5.c.b(view);
        }
    }

    public final void yh() {
        View view;
        if (C3290b.U() || (view = this.b) == null) {
            return;
        }
        view.setRotation(getDegree() != 180 ? 0.0f : 180.0f);
        this.b.setTranslationY(-getResources().getDimensionPixelSize(R.dimen.bug));
    }

    public final void zh() {
        if (!this.f14146g) {
            InterfaceC1084n.impl().ifPresent(new C3736c(1));
        }
        this.f14152m.removeMessages(1);
        this.b.setVisibility(8);
    }
}
