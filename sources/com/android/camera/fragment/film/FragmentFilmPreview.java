package com.android.camera.fragment.film;

import A3.C0737w0;
import S3.f;
import V3.InterfaceC1065d0;
import V3.Y;
import Z.a;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import androidx.viewpager.widget.ViewPager;
import c2.C1416a;
import c2.g;
import c2.h;
import com.android.camera.R;
import com.android.camera.fragment.BaseFragment;
import com.android.camera.fragment.BaseFragmentPagerAdapter;
import com.android.camera.log.LogU;
import com.android.camera.module.C1540c;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import f0.u0;
import f0.v0;
import java.util.ArrayList;
import o5.C3085a;
import r5.c;
import s0.C3294f;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentFilmPreview extends BaseFragment implements View.OnClickListener, Y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ViewGroup f14224a;
    public ViewPager b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public BaseFragmentPagerAdapter f14225c;
    public int d;
    public C1416a e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public C3085a f14226f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f14227g = -1;

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public final int getB() {
        return 16777204;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return R.layout.ee_;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "FragmentFilmPreview";
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public final void initView(@NonNull View view) {
        super.initView(view);
        c.b(view);
        this.f14224a = (ViewGroup) view.findViewById(R.id.vv_preview_layout);
        this.b = (ViewPager) view.findViewById(R.id.vv_viewpager);
        v0 v0Var = ((u0) a.i().v(u0.class)).b;
        if (v0Var != null) {
            ((ViewGroup.MarginLayoutParams) this.f14224a.getLayoutParams()).width = v0Var.d().width();
        }
        ViewGroup.LayoutParams layoutParams = this.b.getLayoutParams();
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.dwf);
        int i10 = (int) ((dimensionPixelSize / 9.0f) * 16.0f);
        int i11 = C3294f.f28101g;
        if (i10 > i11) {
            i10 = (int) (i11 * 0.85f);
            dimensionPixelSize = (int) ((i10 / 16.0f) * 9.0f);
        }
        layoutParams.width = i10;
        layoutParams.height = dimensionPixelSize;
        int i12 = this.f14224a.getLayoutParams().width;
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.dwi);
        this.b.addOnPageChangeListener(new g(this));
        this.f14224a.setOnTouchListener(new h(this, (i12 - i10) / 2, i12));
        this.b.setPageMargin(dimensionPixelSize2);
        this.b.setPageTransformer(true, new FilmPreviewTransformer());
        ArrayList arrayList = new ArrayList(this.e.b.size());
        int i13 = 0;
        while (i13 < this.e.b.size()) {
            FragmentFilmPreviewItem fragmentFilmPreviewItem = new FragmentFilmPreviewItem();
            FilmItem filmItemB = this.e.b(i13);
            int i14 = this.d;
            fragmentFilmPreviewItem.f14228a = i13;
            fragmentFilmPreviewItem.b = filmItemB;
            fragmentFilmPreviewItem.f14233i = i10;
            fragmentFilmPreviewItem.f14234j = dimensionPixelSize;
            fragmentFilmPreviewItem.f14229c = this;
            Math.abs(i13 - i14);
            fragmentFilmPreviewItem.f14231g = i13 == i14;
            arrayList.add(fragmentFilmPreviewItem);
            i13++;
        }
        BaseFragmentPagerAdapter baseFragmentPagerAdapter = new BaseFragmentPagerAdapter(getChildFragmentManager(), arrayList);
        this.f14225c = baseFragmentPagerAdapter;
        this.b.setAdapter(baseFragmentPagerAdapter);
        this.b.setOffscreenPageLimit(2);
        this.b.setCurrentItem(this.d, false);
    }

    @Override // V3.Y
    public final boolean onBackEvent(int i10) {
        if (i10 == 2) {
            return false;
        }
        wc(null);
        return true;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (view.getId() != R.id.vv_preview_item_collapsing) {
            return;
        }
        LogU.i(this.TAG, "vv_preview_item_collapsing");
        ((Integer) view.getTag()).getClass();
        wc(((ViewGroup) view.getParent()).findViewById(R.id.vv_preview_item_image));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        FragmentActivity activity = getActivity();
        if (activity == null || this.f14227g == -1) {
            return;
        }
        C1540c.a();
        activity.setVolumeControlStream(this.f14227g);
    }

    @Override // com.android.camera.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        FragmentActivity activity = getActivity();
        if (activity != null) {
            C1540c.b();
            this.f14227g = activity.getVolumeControlStream();
            activity.setVolumeControlStream(3);
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void register(f fVar) {
        super.register(fVar);
        registerBackStack(this);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void unRegister(f fVar) {
        super.unRegister(fVar);
        unRegisterBackStack(this);
    }

    public final void wc(View view) {
        FragmentTransaction fragmentTransactionBeginTransaction = getFragmentManager().beginTransaction();
        if (view != null) {
            fragmentTransactionBeginTransaction.addSharedElement(view, ViewCompat.getTransitionName(view));
        }
        FragmentFilmGallery fragmentFilmGallery = (FragmentFilmGallery) getFragmentManager().findFragmentByTag(String.valueOf(16777203));
        if (fragmentFilmGallery == null) {
            FragmentFilmGallery fragmentFilmGallery2 = new FragmentFilmGallery();
            fragmentFilmGallery2.registerProtocol();
            fragmentFilmGallery2.f14218h = this.b.getCurrentItem();
            fragmentTransactionBeginTransaction.replace(((Integer) InterfaceC1065d0.impl().map(new C0737w0(15)).orElse(Integer.valueOf(PsExtractor.VIDEO_STREAM_MASK))).intValue(), fragmentFilmGallery2, fragmentFilmGallery2.getFragmentTag()).commitAllowingStateLoss();
        } else {
            fragmentFilmGallery.f14218h = this.b.getCurrentItem();
            fragmentTransactionBeginTransaction.remove(this).show(fragmentFilmGallery).commitAllowingStateLoss();
        }
        InterfaceC1065d0.impl().ifPresent(new Qc.c(9));
    }
}
