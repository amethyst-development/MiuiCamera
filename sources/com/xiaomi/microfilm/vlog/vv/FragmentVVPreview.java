package com.xiaomi.microfilm.vlog.vv;

import A3.C0;
import V3.InterfaceC1065d0;
import V3.Y;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentTransaction;
import androidx.viewpager.widget.ViewPager;
import com.android.camera.R;
import com.android.camera.data.observeable.VMResource;
import com.android.camera.fragment.BaseFragment;
import com.android.camera.fragment.BaseFragmentPagerAdapter;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import com.android.camera.module.C1540c;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import f0.u0;
import f0.v0;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import s0.C3294f;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public class FragmentVVPreview extends BaseFragment implements View.OnClickListener, Y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ViewGroup f18881a;
    public ViewPager b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public BaseFragmentPagerAdapter f18882c;
    public int d;
    public p e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Nf.j f18883f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public VMResource f18885h;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f18884g = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final CompositeDisposable f18886i = new CompositeDisposable();

    public final void Ac(int i10, View view) {
        LogU.i(this.TAG, "transformToGallery index=" + i10);
        FragmentTransaction fragmentTransactionBeginTransaction = getFragmentManager().beginTransaction();
        if (view != null) {
            fragmentTransactionBeginTransaction.addSharedElement(view, ViewCompat.getTransitionName(view));
        }
        FragmentVVGallery fragmentVVGallery = (FragmentVVGallery) getFragmentManager().findFragmentByTag(String.valueOf(65531));
        if (fragmentVVGallery == null) {
            FragmentVVGallery fragmentVVGallery2 = new FragmentVVGallery();
            fragmentVVGallery2.registerProtocol();
            fragmentVVGallery2.f18874i = this.b.getCurrentItem();
            fragmentTransactionBeginTransaction.replace(((Integer) InterfaceC1065d0.impl().map(new C0(22)).orElse(Integer.valueOf(PsExtractor.VIDEO_STREAM_MASK))).intValue(), fragmentVVGallery2, fragmentVVGallery2.getFragmentTag()).commitAllowingStateLoss();
        } else {
            fragmentVVGallery.f18874i = this.b.getCurrentItem();
            fragmentTransactionBeginTransaction.remove(this).show(fragmentVVGallery).commitAllowingStateLoss();
        }
        InterfaceC1065d0.impl().ifPresent(new a2.i(22));
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public final int getB() {
        return 65532;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return R.layout.ee_;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "FragmentVVPreview";
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public final void initView(@NonNull View view) {
        super.initView(view);
        this.f18881a = (ViewGroup) view.findViewById(R.id.vv_preview_layout);
        this.b = (ViewPager) view.findViewById(R.id.vv_viewpager);
        if (!this.e.i() && this.f18885h == null) {
            VMResource vMResource = (VMResource) Z.a.d().a(VMResource.class);
            this.f18885h = vMResource;
            vMResource.startObservable(this, new Qc.q(this, 6));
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
        int i12 = this.f18881a.getLayoutParams().width;
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.dwi);
        this.b.addOnPageChangeListener(new f(this));
        this.f18881a.setOnTouchListener(new g(this, (i12 - i10) / 2, i12));
        this.b.setPageMargin(dimensionPixelSize2);
        this.b.setPageTransformer(true, new VVPreviewTransformer());
        ArrayList arrayList = new ArrayList(this.e.b.size());
        int i13 = 0;
        while (i13 < this.e.b.size()) {
            FragmentVVPreviewItem fragmentVVPreviewItem = new FragmentVVPreviewItem();
            VVItem vVItemB = this.e.b(i13);
            int i14 = this.d;
            fragmentVVPreviewItem.f18887a = i13;
            fragmentVVPreviewItem.b = vVItemB;
            fragmentVVPreviewItem.f18896m = i10;
            fragmentVVPreviewItem.f18897n = dimensionPixelSize;
            fragmentVVPreviewItem.f18888c = this;
            Math.abs(i13 - i14);
            fragmentVVPreviewItem.f18894k = i13 == i14;
            arrayList.add(fragmentVVPreviewItem);
            i13++;
        }
        BaseFragmentPagerAdapter baseFragmentPagerAdapter = new BaseFragmentPagerAdapter(getChildFragmentManager(), arrayList);
        this.f18882c = baseFragmentPagerAdapter;
        this.b.setAdapter(baseFragmentPagerAdapter);
        this.b.setOffscreenPageLimit(2);
        this.b.setCurrentItem(this.d, false);
    }

    @Override // V3.Y
    @JacocoForceIgnore
    public final boolean onBackEvent(int i10) {
        if (i10 == 2) {
            return false;
        }
        Ac(0, null);
        return true;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object tag = view.getTag();
        if (tag == null) {
            Log.w(this.TAG, "onClick: indexStr is null", new Object[0]);
            return;
        }
        int iIntValue = ((Integer) tag).intValue();
        int id2 = view.getId();
        if (id2 == R.id.vv_preview_item_collapsing) {
            LogU.i(this.TAG, "onClick: vv_preview_item_collapsing");
            Ac(iIntValue, ((ViewGroup) view.getParent()).findViewById(R.id.vv_preview_item_image));
        } else {
            if (id2 != R.id.vv_preview_item_image) {
                return;
            }
            LogU.i(this.TAG, "onClick: vv_preview_item_image");
            VVItem vVItemB = this.e.b(iIntValue);
            if (vVItemB.getCurrentState() != 0) {
                return;
            }
            this.f18885h.startAndGetDownloadDisposable(vVItemB, getActivity(), null, false);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.f18886i.clear();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        C1540c.a();
        if (this.f18884g != -1) {
            getActivity().setVolumeControlStream(this.f18884g);
        }
    }

    @Override // com.android.camera.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        C1540c.b();
        this.f18884g = getActivity().getVolumeControlStream();
        getActivity().setVolumeControlStream(3);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void register(S3.f fVar) {
        super.register(fVar);
        registerBackStack(this);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void unRegister(S3.f fVar) {
        super.unRegister(fVar);
        unRegisterBackStack(this);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateView(View view, @Nullable Bundle bundle) {
        super.updateView(view, bundle);
        r5.c.b(view);
        v0 v0Var = ((u0) Z.a.i().v(u0.class)).b;
        if (v0Var != null) {
            ((ViewGroup.MarginLayoutParams) this.f18881a.getLayoutParams()).width = v0Var.d().width();
        }
    }
}
