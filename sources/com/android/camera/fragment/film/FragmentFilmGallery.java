package com.android.camera.fragment.film;

import A.C0635v;
import A.N0;
import A3.C0680f;
import A3.Q;
import E2.q;
import G3.b;
import S3.f;
import S3.g;
import T.a;
import V3.B;
import V3.InterfaceC1065d0;
import V3.InterfaceC1081l0;
import Xb.u;
import Z.a;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import c2.C1416a;
import c4.p;
import com.android.camera.R;
import com.android.camera.features.mode.capture.A;
import com.android.camera.fragment.BasePanelFragment;
import com.android.camera.fragment.DefaultItemAnimator;
import com.android.camera.fragment.beauty.LinearLayoutManagerWrapper;
import com.android.camera2.compat.theme.custom.cv.EffectItemPaddingCV;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.RequestOptions;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.xiaomi.camera.rx.CameraSchedulers;
import defpackage.C0491;
import h0.C2667b;
import io.reactivex.Completable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashMap;
import java.util.List;
import o5.C3085a;
import r5.c;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentFilmGallery extends BasePanelFragment implements View.OnClickListener, InterfaceC1081l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public View f14214a;
    public View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public RecyclerView f14215c;
    public FilmGalleryAdapter d;
    public C1416a e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public View f14216f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public C3085a f14217g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f14219i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f14220j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public LinearLayoutManagerWrapper f14221k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public FilmItem f14223m;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f14218h = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final CompositeDisposable f14222l = new CompositeDisposable();

    public final void Yf() {
        if (isAdded()) {
            FilmItem filmItem = (FilmItem) a.g().v(FilmItem.class);
            if (filmItem != null) {
                this.f14218h = filmItem.index;
            }
            this.f14217g.getClass();
            int i10 = this.f14218h;
            if (i10 < 0 || i10 >= this.e.b.size()) {
                ((FragmentFilmGallery) this.f14217g.f27113a).f14223m = this.e.b(0);
            } else {
                ((FragmentFilmGallery) this.f14217g.f27113a).f14223m = this.e.b(this.f14218h);
            }
            this.b.setVisibility(0);
            this.f14216f.setVisibility(8);
            LinearLayoutManagerWrapper linearLayoutManagerWrapper = new LinearLayoutManagerWrapper(getContext(), "film_gallery");
            this.f14221k = linearLayoutManagerWrapper;
            linearLayoutManagerWrapper.setOrientation(0);
            EffectItemPaddingCV effectItemPaddingCV = new EffectItemPaddingCV(getContext());
            C1416a c1416a = this.e;
            LinearLayoutManagerWrapper linearLayoutManagerWrapper2 = this.f14221k;
            int i11 = this.f14218h;
            C3085a c3085a = this.f14217g;
            FilmGalleryAdapter filmGalleryAdapter = new FilmGalleryAdapter();
            filmGalleryAdapter.f14169a = c1416a;
            filmGalleryAdapter.f14171f = linearLayoutManagerWrapper2;
            if (i11 >= 0) {
                filmGalleryAdapter.d = i11;
            }
            filmGalleryAdapter.b = this;
            filmGalleryAdapter.f14170c = c3085a;
            filmGalleryAdapter.f14172g = effectItemPaddingCV;
            RequestOptions requestOptions = new RequestOptions();
            filmGalleryAdapter.e = requestOptions;
            requestOptions.skipMemoryCache(false);
            requestOptions.diskCacheStrategy(DiskCacheStrategy.NONE);
            this.d = filmGalleryAdapter;
            this.f14215c.setLayoutManager(this.f14221k);
            this.f14215c.addItemDecoration(effectItemPaddingCV);
            this.f14215c.setAdapter(this.d);
            int i12 = this.f14218h;
            if (i12 >= 0) {
                this.f14221k.scrollToPositionWithOffset(i12, (this.f14219i / 2) - (this.f14220j / 2));
            }
            DefaultItemAnimator defaultItemAnimator = new DefaultItemAnimator();
            defaultItemAnimator.setChangeDuration(150L);
            defaultItemAnimator.setMoveDuration(150L);
            defaultItemAnimator.setAddDuration(150L);
            this.f14215c.setItemAnimator(defaultItemAnimator);
            A.d(this.f14215c);
        }
    }

    @Override // com.android.camera.fragment.BasePanelFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final T.a constructConfigItem() {
        a.C0102a c0102a = new a.C0102a();
        c0102a.f8491a = false;
        c0102a.b = true;
        c0102a.f8492c = true;
        c0102a.d = 1;
        return c0102a.a();
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public final int getB() {
        return 16777203;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return R.layout.ee7;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "FragmentFilmGallery";
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public final void initView(@NonNull View view) {
        super.initView(view);
        this.f14214a = view;
        this.f14216f = view.findViewById(R.id.vv_updating);
        this.b = view.findViewById(R.id.vv_list_layout);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.vv_list);
        this.f14215c = recyclerView;
        recyclerView.setFocusable(false);
        Context context = getContext();
        this.f14219i = context.getResources().getDisplayMetrics().widthPixels;
        this.f14220j = context.getResources().getDimensionPixelSize(R.dimen.dw0);
        this.f14217g = new C3085a(this);
        C1416a c1416a = ((C2667b) Z.a.d().a(C2667b.class)).f22298a;
        this.e = c1416a;
        if (c1416a != null) {
            Yf();
            return;
        }
        this.b.setVisibility(8);
        this.f14216f.setVisibility(0);
        C2667b c2667b = (C2667b) Z.a.d().a(C2667b.class);
        c2667b.getClass();
        LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<>();
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        c3593b.e.getClass();
        C0491 c0491 = c3593b.e;
        c0491.getClass();
        c0491.getClass();
        c0491.getClass();
        c0491.getClass();
        c0491.getClass();
        p pVar = new p();
        pVar.f11671c = linkedHashMap;
        pVar.d = C1416a.class;
        this.f14222l.add(pVar.g(C1416a.class).map(new b(c2667b, 3)).subscribeOn(Schedulers.io()).observeOn(CameraSchedulers.sMainThreadScheduler).subscribe(new Q(this, 6), new q(this, 4)));
    }

    @Override // V3.InterfaceC1081l0
    public final void l() {
        B.impl().ifPresent(new N0(this, 16));
    }

    @Override // com.android.camera.fragment.BasePanelFragment, V3.Y
    public final boolean onBackEvent(int i10) {
        return false;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int iIntValue = ((Integer) view.getTag()).intValue();
        View viewFindViewById = view.findViewById(R.id.vv_gallery_item_image);
        FragmentFilmPreview fragmentFilmPreview = new FragmentFilmPreview();
        C1416a c1416a = this.e;
        fragmentFilmPreview.d = iIntValue;
        fragmentFilmPreview.e = c1416a;
        fragmentFilmPreview.f14226f = this.f14217g;
        fragmentFilmPreview.registerProtocol();
        getFragmentManager().beginTransaction().addSharedElement(viewFindViewById, ViewCompat.getTransitionName(viewFindViewById)).add(((Integer) InterfaceC1065d0.impl().map(new C0635v(12)).orElse(Integer.valueOf(PsExtractor.VIDEO_STREAM_MASK))).intValue(), fragmentFilmPreview, fragmentFilmPreview.getFragmentTag()).hide(this).commitAllowingStateLoss();
        InterfaceC1065d0.impl().ifPresent(new C0680f(fragmentFilmPreview));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onHiddenChanged(boolean z4) {
        int i10;
        FilmGalleryAdapter filmGalleryAdapter;
        super.onHiddenChanged(z4);
        if (z4 || (i10 = this.f14218h) == -1 || (filmGalleryAdapter = this.d) == null) {
            return;
        }
        filmGalleryAdapter.e(i10, false, null);
        this.f14221k.scrollToPositionWithOffset(this.f14218h, (this.f14219i / 2) - (this.f14220j / 2));
        this.f14218h = -1;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        this.f14222l.clear();
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideAnimateElement(int i10, List<Completable> list, int i11) {
        super.provideAnimateElement(i10, list, i11);
        if (i10 != 211) {
            u.c(getFragmentManager(), String.valueOf(16777203));
            u.c(getFragmentManager(), String.valueOf(16777204));
        }
        if (i10 == 212 || i10 == 189 || i10 == 207 || i10 == 217 || i10 == 208 || i10 == 213) {
            return;
        }
        Z.a.g().s(FilmItem.class);
    }

    @Override // com.android.camera.fragment.BasePanelFragment, com.android.camera.fragment.AbstractFragment
    public final void register(f fVar) {
        super.register(fVar);
        ((g) fVar).a(InterfaceC1081l0.class, this);
    }

    @Override // com.android.camera.fragment.BasePanelFragment, com.android.camera.fragment.AbstractFragment
    public final void unRegister(f fVar) {
        super.unRegister(fVar);
        ((g) fVar).b(InterfaceC1081l0.class, this);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateView(View view, @Nullable Bundle bundle) {
        super.updateView(view, bundle);
        c.b(view);
        Context context = getContext();
        this.f14219i = context.getResources().getDisplayMetrics().widthPixels;
        this.f14220j = context.getResources().getDimensionPixelSize(R.dimen.dw0);
    }
}
