package com.xiaomi.microfilm.vlog.vv;

import A.A2;
import A.C0627t1;
import A.W;
import A.W0;
import A.X;
import A.Y0;
import T.a;
import V3.B;
import V3.InterfaceC1064d;
import V3.InterfaceC1065d0;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.R;
import com.android.camera.data.observeable.VMResource;
import com.android.camera.features.mode.capture.A;
import com.android.camera.fragment.BasePanelFragment;
import com.android.camera.fragment.DefaultItemAnimator;
import com.android.camera.fragment.beauty.LinearLayoutManagerWrapper;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import com.android.camera2.compat.theme.custom.cv.EffectItemPaddingCV;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.RequestOptions;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.xiaomi.camera.rx.CameraSchedulers;
import h0.C2672g;
import io.reactivex.Completable;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import org.apache.poi.ss.usermodel.DateUtil;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public class FragmentVVGallery extends BasePanelFragment implements View.OnClickListener, Y3.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public View f18869a;
    public View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public RecyclerView f18870c;
    public VVGalleryAdapter d;
    public p e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public View f18871f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public TextView f18872g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Nf.j f18873h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f18875j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f18876k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public LinearLayoutManagerWrapper f18877l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public VVItem f18879n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public VMResource f18880o;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f18874i = -1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final CompositeDisposable f18878m = new CompositeDisposable();

    public static /* synthetic */ c4.g Cf(FragmentVVGallery fragmentVVGallery, Throwable th2) {
        if (th2 != null) {
            Log.e(fragmentVVGallery.TAG, X.j(th2, new StringBuilder("pullNewList: ")), new Object[0]);
        } else {
            fragmentVVGallery.getClass();
        }
        return new c4.g();
    }

    public static /* synthetic */ void Eg(FragmentVVGallery fragmentVVGallery, boolean z4, Throwable th2) {
        if (z4) {
            fragmentVVGallery.zh();
        }
        if (th2 != null) {
            Log.e(fragmentVVGallery.TAG, X.j(th2, new StringBuilder("pullNewList: ")), new Object[0]);
        } else {
            fragmentVVGallery.getClass();
        }
    }

    public static void ah(VVItem vVItem) {
        if (vVItem == null) {
            return;
        }
        InterfaceC1064d interfaceC1064dA = InterfaceC1064d.a();
        int currentState = vVItem.getCurrentState();
        if (currentState == 5 || currentState == 7) {
            interfaceC1064dA.W9(7);
        } else {
            interfaceC1064dA.W9(0);
        }
    }

    @Override // com.android.camera.fragment.BasePanelFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final T.a constructConfigItem() {
        a.C0102a c0102a = new a.C0102a();
        c0102a.f8491a = true;
        c0102a.b = true;
        c0102a.f8492c = true;
        c0102a.d = 1;
        return c0102a.a();
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public final int getB() {
        return 65531;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return R.layout.ee7;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "FragmentVVGallery";
    }

    @Override // Y3.e
    public final void hide() {
        Xb.u.c(getFragmentManager(), String.valueOf(65531));
        Xb.u.c(getFragmentManager(), String.valueOf(65532));
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public final void initView(@NonNull View view) {
        super.initView(view);
        this.f18869a = view;
        View viewFindViewById = view.findViewById(R.id.vv_updating);
        this.f18871f = viewFindViewById;
        this.f18872g = (TextView) viewFindViewById.findViewById(R.id.vv_updating_text);
        this.b = view.findViewById(R.id.vv_list_layout);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.vv_list);
        this.f18870c = recyclerView;
        recyclerView.setFocusable(false);
        Context context = getContext();
        this.f18875j = context.getResources().getDisplayMetrics().widthPixels;
        this.f18876k = context.getResources().getDimensionPixelSize(R.dimen.dw0);
        C2672g c2672g = (C2672g) Z.a.d().a(C2672g.class);
        c2672g.getClass();
        String country = Locale.getDefault().getCountry();
        p pVar = c2672g.f22303a;
        p pVar2 = (pVar == null || !pVar.d.equals(country)) ? null : c2672g.f22303a;
        this.e = pVar2;
        if (pVar2 != null && !pVar2.f11664c) {
            yh();
            return;
        }
        this.b.setVisibility(8);
        this.f18871f.setVisibility(0);
        this.f18872g.setText(R.string.fr2);
        StringBuilder sb2 = new StringBuilder();
        String str = X.g.f9971g;
        String strH = W.h(sb2, str, "vv/info.json");
        File file = new File(strH);
        boolean zExists = file.exists();
        final boolean z4 = !zExists;
        boolean zD = Eh.a.d();
        if (zExists || !zD) {
            zh();
        }
        if (zD) {
            if (!file.exists() || System.currentTimeMillis() - file.lastModified() >= DateUtil.DAY_MILLISECONDS) {
                File file2 = new File(androidx.concurrent.futures.a.g(str, "vv"));
                if (!file2.exists()) {
                    file2.mkdirs();
                }
                c4.o oVar = new c4.o("https://i.mi.com/gallery/public/resource/info");
                oVar.i(TtmlNode.ATTR_ID, "14689473395228832");
                Observable<List<c4.e>> observableOnErrorReturn = oVar.h(new ArrayList()).onErrorReturn(new b());
                I3.b bVar = new I3.b("https://i.mi.com/gallery/public/resource/download");
                bVar.i(TtmlNode.ATTR_ID, "14689487697936512");
                Observable observableOnErrorReturn2 = bVar.g(I3.a.class).flatMap(new c()).onErrorReturn(new H2.b(this, 1));
                q qVar = new q();
                qVar.f19019a = strH;
                Observable observableZipWith = observableOnErrorReturn.zipWith(observableOnErrorReturn2, qVar);
                if (!zExists) {
                    observableZipWith = observableZipWith.timeout(5L, TimeUnit.SECONDS);
                }
                this.f18878m.add(observableZipWith.subscribe(new Consumer() { // from class: com.xiaomi.microfilm.vlog.vv.d
                    @Override // io.reactivex.functions.Consumer
                    public final void accept(Object obj) {
                        p pVar3 = (p) obj;
                        FragmentVVGallery fragmentVVGallery = this.f18986a;
                        fragmentVVGallery.getClass();
                        Log.e("PullNewOk:", "" + pVar3.f11663a, new Object[0]);
                        p pVar4 = fragmentVVGallery.e;
                        if (!pVar4.f11663a.equals(pVar3.f11663a)) {
                            pVar4.f11664c = true;
                        }
                        if (z4) {
                            fragmentVVGallery.zh();
                        }
                    }
                }, new Consumer() { // from class: com.xiaomi.microfilm.vlog.vv.e
                    @Override // io.reactivex.functions.Consumer
                    public final void accept(Object obj) {
                        FragmentVVGallery.Eg(this.f18987a, z4, (Throwable) obj);
                    }
                }));
            }
        }
    }

    @Override // Y3.e
    public final boolean isShow() {
        return isAdded() && getView().getVisibility() == 0;
    }

    @Override // Y3.e
    public final boolean l() {
        B bA;
        if (this.f18879n == null || (bA = B.a()) == null) {
            return false;
        }
        if (this.f18879n.isCloudItem() && this.f18879n.getCurrentState() != 7) {
            return false;
        }
        Ib.i iVar = new Ib.i();
        iVar.f3746a = "key_vlog";
        Ib.g gVar = new Ib.g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        iVar.c(this.f18879n.f18951a, "attr_vv_template_name_start");
        FragmentVVPreview fragmentVVPreview = (FragmentVVPreview) getFragmentManager().findFragmentByTag(String.valueOf(65532));
        iVar.c((fragmentVVPreview == null || !fragmentVVPreview.isVisible()) ? "false" : com.xiaomi.onetrack.util.a.f20365i, "attr_vv_click_template_preview");
        iVar.d();
        bA.k2(this.f18879n, true, false);
        return true;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void notifyAfterFrameAvailable(int i10) {
        super.notifyAfterFrameAvailable(i10);
        ah(this.f18879n);
    }

    @Override // com.android.camera.fragment.BasePanelFragment, V3.Y
    public final boolean onBackEvent(int i10) {
        return false;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int iIntValue = ((Integer) view.getTag()).intValue();
        X.k(iIntValue, "onClick: index=", this.TAG);
        VVItem vVItemB = this.e.b(iIntValue);
        int currentState = vVItemB.getCurrentState();
        if (currentState == 0) {
            LogU.i(this.TAG, "downloadItem :" + vVItemB.f15870id);
            this.f18880o.startAndGetDownloadDisposable(vVItemB, getActivity(), null, false);
            return;
        }
        if (currentState != 7) {
            return;
        }
        View viewFindViewById = view.findViewById(R.id.vv_gallery_item_image);
        LogU.i(this.TAG, "transformToPreview index=" + iIntValue);
        FragmentVVPreview fragmentVVPreview = new FragmentVVPreview();
        p pVar = this.e;
        fragmentVVPreview.d = iIntValue;
        fragmentVVPreview.e = pVar;
        fragmentVVPreview.f18883f = this.f18873h;
        fragmentVVPreview.registerProtocol();
        getFragmentManager().beginTransaction().addSharedElement(viewFindViewById, ViewCompat.getTransitionName(viewFindViewById)).add(((Integer) InterfaceC1065d0.impl().map(new C0627t1(22)).orElse(Integer.valueOf(PsExtractor.VIDEO_STREAM_MASK))).intValue(), fragmentVVPreview, fragmentVVPreview.getFragmentTag()).hide(this).commitAllowingStateLoss();
        InterfaceC1065d0.impl().ifPresent(new com.xiaomi.microfilm.dualcam.mode.m(fragmentVVPreview));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.f18878m.clear();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onHiddenChanged(boolean z4) {
        int i10;
        VVGalleryAdapter vVGalleryAdapter;
        super.onHiddenChanged(z4);
        if (z4 || (i10 = this.f18874i) == -1 || (vVGalleryAdapter = this.d) == null) {
            return;
        }
        vVGalleryAdapter.f(i10, false, null);
        this.f18877l.scrollToPositionWithOffset(this.f18874i, (this.f18875j / 2) - (this.f18876k / 2));
        this.f18874i = -1;
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideAnimateElement(int i10, List<Completable> list, int i11) {
        super.provideAnimateElement(i10, list, i11);
        if (i10 != 209) {
            hide();
        }
    }

    @Override // com.android.camera.fragment.BasePanelFragment, com.android.camera.fragment.AbstractFragment
    public final void register(S3.f fVar) {
        super.register(fVar);
        ((S3.g) fVar).a(Y3.e.class, this);
        registerBackStack(this);
    }

    @Override // com.android.camera.fragment.BasePanelFragment, com.android.camera.fragment.AbstractFragment
    public final void unRegister(S3.f fVar) {
        super.unRegister(fVar);
        ((S3.g) fVar).b(Y3.e.class, this);
        unRegisterBackStack(this);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateView(View view, @Nullable Bundle bundle) {
        super.updateView(view, bundle);
        r5.c.b(view);
    }

    public final void yh() {
        if (isAdded()) {
            if (!this.e.i() && this.f18880o == null) {
                VMResource vMResource = (VMResource) Z.a.d().a(VMResource.class);
                this.f18880o = vMResource;
                vMResource.startObservable(this, new Y0(this, 8));
            }
            VVItem vVItem = (VVItem) Z.a.g().v(VVItem.class);
            if (vVItem != null) {
                this.f18874i = vVItem.b;
            }
            d0.j jVarG = Z.a.g();
            String str = this.e.f11663a;
            jVarG.f();
            jVarG.q("vv_version", str);
            jVarG.b();
            this.f18873h = new Nf.j(this);
            int i10 = this.f18874i;
            if (i10 < 0 || i10 >= this.e.b.size()) {
                Nf.j jVar = this.f18873h;
                VVItem vVItemB = this.e.b(0);
                ((FragmentVVGallery) jVar.f5872a).f18879n = vVItemB;
                ah(vVItemB);
            } else {
                Nf.j jVar2 = this.f18873h;
                VVItem vVItemB2 = this.e.b(this.f18874i);
                ((FragmentVVGallery) jVar2.f5872a).f18879n = vVItemB2;
                ah(vVItemB2);
            }
            this.b.setVisibility(0);
            this.f18871f.setVisibility(8);
            LinearLayoutManagerWrapper linearLayoutManagerWrapper = new LinearLayoutManagerWrapper(getContext(), "vv_gallery");
            this.f18877l = linearLayoutManagerWrapper;
            linearLayoutManagerWrapper.setOrientation(0);
            EffectItemPaddingCV effectItemPaddingCV = new EffectItemPaddingCV(getContext());
            p pVar = this.e;
            LinearLayoutManagerWrapper linearLayoutManagerWrapper2 = this.f18877l;
            int i11 = this.f18874i;
            Nf.j jVar3 = this.f18873h;
            VVGalleryAdapter vVGalleryAdapter = new VVGalleryAdapter();
            vVGalleryAdapter.f18947a = pVar;
            vVGalleryAdapter.f18949f = linearLayoutManagerWrapper2;
            if (i11 >= 0) {
                vVGalleryAdapter.d = i11;
            }
            vVGalleryAdapter.b = this;
            vVGalleryAdapter.f18948c = jVar3;
            vVGalleryAdapter.f18950g = effectItemPaddingCV;
            RequestOptions requestOptions = new RequestOptions();
            vVGalleryAdapter.e = requestOptions;
            requestOptions.skipMemoryCache(false);
            requestOptions.diskCacheStrategy(DiskCacheStrategy.RESOURCE);
            this.d = vVGalleryAdapter;
            this.f18870c.setLayoutManager(this.f18877l);
            this.f18870c.addItemDecoration(effectItemPaddingCV);
            this.f18870c.setAdapter(this.d);
            int i12 = this.f18874i;
            if (i12 >= 0) {
                this.f18877l.scrollToPositionWithOffset(i12, (this.f18875j / 2) - (this.f18876k / 2));
            }
            DefaultItemAnimator defaultItemAnimator = new DefaultItemAnimator();
            defaultItemAnimator.setChangeDuration(150L);
            defaultItemAnimator.setMoveDuration(150L);
            defaultItemAnimator.setAddDuration(150L);
            this.f18870c.setItemAnimator(defaultItemAnimator);
            A.d(this.f18870c);
        }
    }

    public final void zh() {
        C2672g c2672g = (C2672g) Z.a.d().a(C2672g.class);
        c2672g.getClass();
        this.f18878m.add(new c4.r("vv/info.json", X.g.f9971g, "vv_version").g(p.class).map(new W0(c2672g, 6)).subscribeOn(Schedulers.io()).observeOn(CameraSchedulers.sMainThreadScheduler).subscribe(new A2(this, 5), new Tc.f(this, 5)));
    }
}
