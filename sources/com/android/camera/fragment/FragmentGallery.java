package com.android.camera.fragment;

import A.C0644w3;
import A3.C0665b0;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.GestureDetectorCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import c5.C1427b;
import com.android.camera.R;
import com.android.camera.litegallery.GalleryAdapter;
import com.android.camera.litegallery.GalleryContainerManager;
import com.android.camera.litegallery.GalleryItemAnimator;
import com.android.camera.litegallery.GalleryOnItemTouchListener;
import com.android.camera.litegallery.GallerySnapHelper;
import com.android.camera.log.Log;
import com.xiaomi.camera.base.ui.fragments.BaseFragmentV2;
import io.reactivex.Completable;
import java.util.List;
import java.util.Optional;
import s0.C3290b;
import s0.C3294f;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentGallery extends BaseFragment implements View.OnClickListener, GalleryContainerManager.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public RecyclerView f13352a;
    public LinearLayout b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public LinearLayoutManager f13353c;
    public GalleryAdapter d;
    public GalleryContainerManager e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public FrameLayout f13354f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public GallerySnapHelper f13355g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public GalleryOnItemTouchListener f13356h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public GalleryItemAnimator f13357i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f13358j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final a f13359k = new a();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final b f13360l = new b();

    public class a extends RecyclerView.OnScrollListener {
        public a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public final void onScrollStateChanged(@NonNull RecyclerView recyclerView, int i10) {
            FragmentGallery fragmentGallery = FragmentGallery.this;
            Log.d(((BaseFragmentV2) fragmentGallery).TAG, A.O.c(new StringBuilder("onScrollStateChanged mLastScrollState: "), fragmentGallery.f13358j, i10, ", newState: "), new Object[0]);
            if (fragmentGallery.f13358j == 0 && i10 == 1) {
                fragmentGallery.Gd();
            }
            fragmentGallery.f13358j = i10;
        }
    }

    public class b implements ViewTreeObserver.OnGlobalLayoutListener {
        public b() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            FragmentGallery fragmentGallery = FragmentGallery.this;
            Log.d(((BaseFragmentV2) fragmentGallery).TAG, "onGlobalLayout", new Object[0]);
            fragmentGallery.f13352a.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            fragmentGallery.Zc();
        }
    }

    @Override // com.android.camera.litegallery.GalleryContainerManager.a
    public final void E9(Uri uri) {
        Optional.ofNullable(getActivity()).map(new C0665b0(11)).ifPresent(new A3.B(uri, 12));
        G4.a.e("watch_shoot_goto_gallery", C1427b.a(getCameraMainViewModel().f18264g.f12897f.s()), "click", "none");
    }

    public final void Gd() {
        Optional.ofNullable(this.f13356h).ifPresent(new E3.b(this, 12));
    }

    @Override // com.android.camera.litegallery.GalleryContainerManager.a
    public final void K9(int i10, boolean z4) {
        Log.d(this.TAG, C0644w3.i("onRealJpegLoadSuccess position = ", i10), new Object[0]);
        int iE = this.e.e(i10);
        Gd();
        this.d.notifyItemChanged(iE, Boolean.TRUE);
        if (!z4 || iE >= this.f13353c.findFirstVisibleItemPosition()) {
            return;
        }
        this.f13352a.scrollToPosition(iE);
    }

    @Override // com.android.camera.litegallery.GalleryContainerManager.a
    public final void S(int i10) {
        this.d.notifyItemRangeRemoved(0, i10);
    }

    public final void Td() {
        int childCount = this.b.getChildCount();
        boolean zH = Y.a.f10219f.h();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = this.b.getChildAt(i10);
            if (childAt instanceof TextView) {
                ((TextView) childAt).setTextColor(Y.d.f10231c.a(R.color.text_normal, zH));
            }
        }
    }

    @Override // com.android.camera.litegallery.GalleryContainerManager.a
    @MainThread
    public final void U7(int i10, boolean z4) {
        Log.d(this.TAG, C0644w3.i("onNewGalleryInnerItemArrived positionInList: ", i10), new Object[0]);
        int iE = this.e.e(i10);
        Gd();
        this.f13357i.endAnimations();
        Zc();
        if (z4 && iE == 0) {
            this.f13352a.scrollToPosition(iE);
        }
        this.d.notifyItemInserted(iE);
    }

    public final void Zc() {
        if (!C3290b.N() && !C3290b.P()) {
            this.b.setVisibility(4);
            this.f13352a.setVisibility(4);
            return;
        }
        if (this.e.f15487a.size() == 0) {
            this.b.setVisibility(0);
            this.f13352a.setVisibility(4);
        } else {
            this.b.setVisibility(4);
            this.f13352a.setVisibility(0);
        }
    }

    @Override // com.android.camera.litegallery.GalleryContainerManager.a
    public final void fa(int i10) {
        Gd();
        this.d.notifyItemRemoved(this.e.e(i10));
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public final int getB() {
        return 198;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return R.layout.eaw;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "FragmentGallery";
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public final void initView(@NonNull View view) {
        Log.d(this.TAG, "initView", new Object[0]);
        super.initView(view);
        super.provideAnimateElement(this.mCurrentMode, null, 2);
        this.f13354f = (FrameLayout) view.findViewById(R.id.gallery_content);
        this.b = (LinearLayout) view.findViewById(R.id.gallery_tips);
        this.f13352a = (RecyclerView) view.findViewById(R.id.list_item_recycler);
        this.e = GalleryContainerManager.d();
        ud();
        this.d = new GalleryAdapter(getActivity(), this.f13353c, m3.o.f24042a);
        ((SimpleItemAnimator) this.f13352a.getItemAnimator()).setSupportsChangeAnimations(false);
        RecyclerView recyclerView = this.f13352a;
        GalleryOnItemTouchListener galleryOnItemTouchListener = new GalleryOnItemTouchListener();
        galleryOnItemTouchListener.b = false;
        galleryOnItemTouchListener.f15509c = -1;
        galleryOnItemTouchListener.d = new Handler();
        galleryOnItemTouchListener.f15508a = new GestureDetectorCompat(recyclerView.getContext(), new m3.l(galleryOnItemTouchListener, recyclerView));
        this.f13356h = galleryOnItemTouchListener;
        this.f13352a.addOnItemTouchListener(galleryOnItemTouchListener);
        GalleryItemAnimator galleryItemAnimator = new GalleryItemAnimator();
        this.f13357i = galleryItemAnimator;
        this.f13352a.setItemAnimator(galleryItemAnimator);
    }

    @Override // com.android.camera.litegallery.GalleryContainerManager.a
    public final void n3() {
        Log.d(this.TAG, "notifyCheckValidDone", new Object[0]);
        this.f13352a.setAdapter(this.d);
        Zc();
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final boolean notifyLayoutResetType() {
        return true;
    }

    @Override // com.android.camera.fragment.AbstractFragment, com.android.camera.fragment.InterfaceC1480a
    public final void notifyThemeChanged(int i10, int i11) {
        super.notifyThemeChanged(i10, i11);
        Td();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        View.OnClickListener onClickListener;
        if (!(view.getTag() instanceof r2.g) || Z3.a.b() || (onClickListener = ((r2.g) view.getTag()).f27824i) == null) {
            return;
        }
        onClickListener.onClick(view);
    }

    @Override // com.android.camera.fragment.AbstractFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.f13352a.removeOnItemTouchListener(this.f13356h);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        Log.d(this.TAG, "onPause", new Object[0]);
        this.f13352a.removeOnScrollListener(this.f13359k);
        this.f13352a.getViewTreeObserver().removeOnGlobalLayoutListener(this.f13360l);
    }

    @Override // com.android.camera.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        Log.d(this.TAG, "onResume", new Object[0]);
        this.f13358j = 0;
        this.f13352a.addOnScrollListener(this.f13359k);
        this.f13352a.getViewTreeObserver().addOnGlobalLayoutListener(this.f13360l);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        Log.d(this.TAG, "onStart", new Object[0]);
        this.e.a(this);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        Log.d(this.TAG, "onStop", new Object[0]);
        Gd();
        this.e.a(null);
        this.f13352a.setAdapter(null);
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideAnimateElement(int i10, List<Completable> list, int i11) {
        super.provideAnimateElement(i10, list, i11);
        if (i11 == 512) {
            Zc();
        }
    }

    public final void ud() {
        int dimensionPixelSize;
        if (this.f13353c == null) {
            this.f13353c = new LinearLayoutManager(getActivity(), 1, false);
        }
        if (this.f13355g == null) {
            RecyclerView recyclerView = this.f13352a;
            GallerySnapHelper gallerySnapHelper = new GallerySnapHelper();
            gallerySnapHelper.f15510a = recyclerView;
            this.f13355g = gallerySnapHelper;
        }
        if (C3290b.P()) {
            this.f13353c.setOrientation(0);
            dimensionPixelSize = 0;
        } else {
            this.f13353c.setOrientation(1);
            dimensionPixelSize = getActivity().getResources().getDimensionPixelSize(R.dimen.bxq);
        }
        Log.d(this.TAG, C0644w3.i("dynamicSetLayoutManager topMargin: ", dimensionPixelSize), new Object[0]);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f13354f.getLayoutParams();
        layoutParams.topMargin = dimensionPixelSize;
        layoutParams.bottomMargin = C3290b.P() ? 0 : C3294f.i();
        this.f13352a.setLayoutManager(this.f13353c);
        this.f13355g.attachToRecyclerView(C3290b.P() ? this.f13352a : null);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateView(View view, @Nullable Bundle bundle) {
        super.updateView(view, bundle);
        Log.d(this.TAG, "updateView", new Object[0]);
        ud();
        Td();
    }

    @Override // com.android.camera.litegallery.GalleryContainerManager.a
    public final void v9() {
        Zc();
    }
}
