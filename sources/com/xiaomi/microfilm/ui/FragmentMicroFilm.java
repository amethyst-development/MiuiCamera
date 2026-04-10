package com.xiaomi.microfilm.ui;

import A.C0569h2;
import A.W;
import A.X;
import A.Y0;
import A3.C0726s1;
import A3.C0727t;
import A3.C0742y;
import A3.n2;
import G1.f;
import Ib.i;
import Lc.b;
import Nc.p;
import Nc.q;
import Nc.x;
import S3.g;
import T.a;
import V3.A0;
import V3.B;
import V3.InterfaceC1064d;
import V3.o1;
import V3.r1;
import X.g;
import Xb.I;
import Xb.u;
import Z.a;
import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.res.ResourcesCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import c4.r;
import c4.t;
import com.android.camera.Camera;
import com.android.camera.R;
import com.android.camera.data.observeable.VMResource;
import com.android.camera.data.observeable.e;
import com.android.camera.fragment.BasePanelFragment;
import com.android.camera.fragment.DefaultItemAnimator;
import com.android.camera.fragment.beauty.LinearLayoutManagerWrapper;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import com.android.camera.module.C1540c;
import com.android.camera.module.loader.base.StartControl;
import com.android.camera.ui.EdgeGradientView;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.RequestOptions;
import com.xiaomi.camera.rx.CameraSchedulers;
import com.xiaomi.microfilm.ui.FragmentMicroFilm;
import com.xiaomi.microfilm.vlogpro.vp.VPItem;
import com.xiaomi.microfilm.vlogpro.vp.VlogProGalleryItemPadding;
import d0.j;
import h0.C2671f;
import io.reactivex.Completable;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import org.apache.poi.ss.usermodel.DateUtil;
import r5.c;
import s0.C3290b;
import w7.C3593b;

/* JADX INFO: loaded from: classes6.dex */
public class FragmentMicroFilm extends BasePanelFragment implements View.OnClickListener, o1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public View f18831a;
    public RecyclerView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public MicroFilmGalleryAdapter f18832c;
    public p d;
    public boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public View f18833f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public TextView f18834g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f18836i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f18837j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public LinearLayoutManagerWrapper f18838k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public WeakReference<Context> f18839l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public EdgeGradientView f18841n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public VPItem f18842o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public VMResource f18843p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ArrayList f18844q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f18845r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f18846s;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f18835h = -1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final CompositeDisposable f18840m = new CompositeDisposable();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f18847t = -1;

    public static /* synthetic */ void Cf(FragmentMicroFilm fragmentMicroFilm) {
        int i10 = fragmentMicroFilm.f18846s - fragmentMicroFilm.f18845r;
        if (i10 < 0) {
            Log.w(fragmentMicroFilm.TAG, "do not play preview when index is less than 0", new Object[0]);
        } else {
            fragmentMicroFilm.Zh(i10);
        }
    }

    public static /* synthetic */ void Yf(FragmentMicroFilm fragmentMicroFilm, Throwable th2) {
        fragmentMicroFilm.zh();
        Log.e(fragmentMicroFilm.TAG, X.j(th2, new StringBuilder("PullNewError: ")), new Object[0]);
    }

    public static void ah(VPItem vPItem) {
        if (vPItem == null) {
            return;
        }
        int currentState = vPItem.getCurrentState();
        if (currentState == 5 || currentState == 7) {
            InterfaceC1064d.impl().ifPresent(new C0727t(16));
        } else {
            InterfaceC1064d.impl().ifPresent(new C0742y(17));
        }
    }

    public final void Fh() {
        C2671f c2671f = (C2671f) a.d().a(C2671f.class);
        c2671f.getClass();
        String country = Locale.getDefault().getCountry();
        p pVar = c2671f.f22302a;
        p pVar2 = (pVar == null || !pVar.d.equals(country)) ? null : c2671f.f22302a;
        this.d = pVar2;
        if (pVar2 != null && !pVar2.f11664c) {
            yh();
            return;
        }
        this.f18831a.setVisibility(8);
        this.f18833f.setVisibility(0);
        this.f18834g.setText(R.string.fr2);
        String str = g.f9970f;
        this.e = !new File(str).exists();
        String strG = androidx.concurrent.futures.a.g(str, "vp/info.json");
        final String strH = W.h(new StringBuilder(), g.b, "info.json");
        StringBuilder sb2 = new StringBuilder();
        String str2 = q.f5786a;
        sb2.append("https://cdn.cnbj1.fds.api.mi-img.com/cloud/vlogpro/" + q.f5786a);
        sb2.append("info.json");
        String string = sb2.toString();
        final File file = new File(strG);
        file.exists();
        if (!Eh.a.d()) {
            Log.d(this.TAG, "pullNewList: network is unavailable", new Object[0]);
            zh();
        } else if (!file.exists() || System.currentTimeMillis() - file.lastModified() >= DateUtil.DAY_MILLISECONDS) {
            this.f18840m.add(new t(string, strH).h(strH).subscribe(new Consumer() { // from class: Lc.c
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) throws IOException {
                    FragmentMicroFilm fragmentMicroFilm = this.f4943a;
                    fragmentMicroFilm.getClass();
                    String str3 = strH;
                    Xb.t.a(new File(str3), file, false);
                    Xb.t.b(str3);
                    fragmentMicroFilm.zh();
                }
            }, new Y0(this, 2)));
        } else {
            zh();
        }
    }

    public final void Zh(int i10) {
        X.k(i10, "transformToPreview index=", this.TAG);
        g.a.f8386a.d(r1.class).ifPresent(new C0726s1(this, i10, 1));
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
        return 194;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return R.layout.ec5;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "FragmentMicroFilm";
    }

    @Override // V3.o1
    public final void hide() {
        u.c(getFragmentManager(), String.valueOf(194));
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public final void initView(@NonNull View view) {
        super.initView(view);
        View viewFindViewById = view.findViewById(R.id.vlog_pro_updating);
        this.f18833f = viewFindViewById;
        this.f18834g = (TextView) viewFindViewById.findViewById(R.id.vlog_pro_updating_text);
        this.f18831a = view.findViewById(R.id.vlog_pro_list_layout);
        this.b = (RecyclerView) view.findViewById(R.id.vlog_pro_list);
        this.f18841n = (EdgeGradientView) view.findViewById(R.id.vlog_spring_layout);
        this.b.setFocusable(false);
        this.f18838k = new LinearLayoutManagerWrapper(getContext(), "vp_gallery");
        Context context = getContext();
        Objects.requireNonNull(context);
        this.f18836i = context.getResources().getDisplayMetrics().widthPixels;
        this.f18837j = context.getResources().getDimensionPixelSize(R.dimen.dw0);
        if (C3290b.S() || C3290b.U()) {
            Fh();
        }
    }

    @Override // V3.o1
    public final boolean l() {
        B bA;
        if (this.f18842o == null || (bA = B.a()) == null) {
            return false;
        }
        if (this.f18842o.isCloudItem() && this.f18842o.getCurrentState() != 7) {
            return false;
        }
        if (this.f18833f.getVisibility() == 0) {
            Log.w(this.TAG, "startShot ignore item is not ready", new Object[0]);
            return false;
        }
        i iVar = new i();
        iVar.f3746a = "key_vlog2_click";
        Ib.g gVar = new Ib.g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        iVar.a(new Ob.a("click_template_start", this.f18842o.f19133a, null, null, null, null));
        iVar.d();
        bA.m2(this.f18842o, true, false);
        return true;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void notifyAfterFrameAvailable(int i10) {
        super.notifyAfterFrameAvailable(i10);
        ah(this.f18842o);
    }

    @Override // com.android.camera.fragment.BaseFragment, com.android.camera.fragment.AbstractFragment
    public final void notifyLayoutChange() {
        super.notifyLayoutChange();
        if (C3290b.S() || C3290b.U()) {
            Fh();
        }
    }

    @Override // com.android.camera.fragment.BasePanelFragment, V3.Y
    public final boolean onBackEvent(int i10) {
        return false;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int iIntValue = ((Integer) view.getTag()).intValue();
        X.k(iIntValue, "onClick: index=", this.TAG);
        this.f18846s = iIntValue;
        VPItem vPItem = (VPItem) this.f18844q.get(iIntValue);
        if (iIntValue < this.f18845r) {
            String str = vPItem.f19133a;
            int i10 = getResources().getString(R.string.fyf).endsWith(str) ? 183 : (getResources().getString(R.string.gdr).endsWith(str) || getResources().getString(R.string.fyj).endsWith(str)) ? 204 : 0;
            e eVar = (e) Z.a.d().a(e.class);
            eVar.rollbackData();
            eVar.b = null;
            Z.a.f().Y(i10);
            ((Camera) requireContext()).ac(StartControl.create(i10).setResetType(8).setNeedBlurAnimation(true).setViewConfigType(2));
            A0 a0A = A0.a();
            if (a0A != null) {
                a0A.Oh(0, true);
                return;
            }
            return;
        }
        int currentState = vPItem.getCurrentState();
        if (currentState != 0) {
            if (currentState != 7) {
                return;
            }
            Zh(iIntValue - this.f18845r);
            return;
        }
        LogU.i(this.TAG, "downloadItem :" + vPItem.f15870id);
        WeakReference<Context> weakReference = new WeakReference<>(getActivity());
        this.f18839l = weakReference;
        if (weakReference.get() == null) {
            return;
        }
        this.f18840m.add(Observable.create(new b(0, this, vPItem)).observeOn(CameraSchedulers.sMainThreadScheduler).subscribe(new f(this, 1)));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.f18840m.clear();
    }

    @Override // androidx.fragment.app.Fragment
    @JacocoForceIgnore
    public final void onHiddenChanged(boolean z4) {
        int i10;
        MicroFilmGalleryAdapter microFilmGalleryAdapter;
        super.onHiddenChanged(z4);
        if (z4 || (i10 = this.f18835h) == -1 || (microFilmGalleryAdapter = this.f18832c) == null) {
            return;
        }
        microFilmGalleryAdapter.e(i10, false, null);
        this.f18838k.scrollToPositionWithOffset(this.f18835h, (this.f18836i / 2) - (this.f18837j / 2));
        this.f18835h = -1;
    }

    @Override // com.android.camera.fragment.BasePanelFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        FragmentActivity activity = getActivity();
        if (activity == null || this.f18847t == -1) {
            return;
        }
        C1540c.a();
        activity.setVolumeControlStream(this.f18847t);
    }

    @Override // com.android.camera.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        FragmentActivity activity = getActivity();
        if (activity != null) {
            C1540c.b();
            this.f18847t = activity.getVolumeControlStream();
            activity.setVolumeControlStream(3);
        }
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideAnimateElement(int i10, List<Completable> list, int i11) {
        super.provideAnimateElement(i10, list, i11);
        if (i10 != 220) {
            hide();
        }
    }

    @Override // com.android.camera.fragment.BasePanelFragment, com.android.camera.fragment.AbstractFragment
    public final void register(S3.f fVar) {
        super.register(fVar);
        ((S3.g) fVar).a(o1.class, this);
    }

    @Override // com.android.camera.fragment.BasePanelFragment, com.android.camera.fragment.AbstractFragment
    public final void unRegister(S3.f fVar) {
        super.unRegister(fVar);
        ((S3.g) fVar).b(o1.class, this);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    @SuppressLint({"NotifyDataSetChanged"})
    public final void updateView(View view, @Nullable Bundle bundle) {
        super.updateView(view, bundle);
        if (!C3290b.U()) {
            c.b(view);
            this.f18841n.setEdgeFlags(0);
            this.f18838k.setReverseLayout(false);
            this.b.setLayoutManager(this.f18838k);
            return;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        layoutParams.gravity = 80;
        layoutParams.bottomMargin = getResources().getDimensionPixelSize(R.dimen.dte);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.f18831a.getLayoutParams();
        layoutParams2.setMargins(getResources().getDimensionPixelSize(R.dimen.dw6), 0, 0, 0);
        this.f18831a.setLayoutParams(layoutParams2);
        this.f18841n.setEdgeHeight(getResources().getDimensionPixelSize(R.dimen.b9e));
        this.f18841n.setEdgeFlags(10);
        this.f18838k.setReverseLayout(true);
        this.b.setLayoutManager(this.f18838k);
        this.f18838k.setOrientation(1);
        MicroFilmGalleryAdapter microFilmGalleryAdapter = this.f18832c;
        if (microFilmGalleryAdapter != null) {
            microFilmGalleryAdapter.notifyDataSetChanged();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0094  */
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
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void yh() {
        int i10 = 1;
        if (isAdded()) {
            Iterator it = this.d.b.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                VPItem vPItem = (VPItem) it.next();
                if (vPItem.isCloudItem() && vPItem.getCurrentState() != 5) {
                    if (this.f18843p == null) {
                        VMResource vMResource = (VMResource) Z.a.d().a(VMResource.class);
                        this.f18843p = vMResource;
                        vMResource.startObservable(this, new C0569h2(this, i10));
                    }
                }
            }
            VPItem vPItem2 = (VPItem) Z.a.g().v(VPItem.class);
            this.f18835h = 0;
            if (vPItem2 != null) {
                this.f18835h = vPItem2.b;
            }
            j jVarG = Z.a.g();
            String str = this.d.f11663a;
            jVarG.f();
            jVarG.q("vp_version", str);
            jVarG.b();
            Fc.b bVar = new Fc.b(this, i10);
            int i11 = this.f18835h;
            if (i11 >= this.f18845r) {
                int size = this.d.b.size();
                int i12 = this.f18845r;
                if (i11 < size + i12) {
                    VPItem vPItemB = this.d.b(this.f18835h - i12);
                    this.f18842o = vPItemB;
                    ah(vPItemB);
                } else {
                    VPItem vPItemB2 = this.d.b(0);
                    this.f18842o = vPItemB2;
                    ah(vPItemB2);
                }
            }
            this.f18831a.setVisibility(0);
            this.f18833f.setVisibility(8);
            this.f18838k.setOrientation(C3290b.U() ? 1 : 0);
            Context context = getContext();
            VlogProGalleryItemPadding vlogProGalleryItemPadding = new VlogProGalleryItemPadding();
            vlogProGalleryItemPadding.f19163c = I.b(context);
            vlogProGalleryItemPadding.b = context.getResources().getDimensionPixelSize(R.dimen.dtg);
            vlogProGalleryItemPadding.f19162a = context.getResources().getDimensionPixelSize(R.dimen.dta);
            this.f18844q = new ArrayList();
            for (int i13 = 0; i13 < this.d.b.size(); i13++) {
                this.f18844q.add(this.d.b(i13));
            }
            this.f18845r = 0;
            boolean z4 = C3593b.f29847h;
            C3593b c3593b = C3593b.C0436b.f29857a;
            if (c3593b.e.e3()) {
                c3593b.n0();
                this.f18844q.add(0, new VPItem(getResources().getString(R.string.gdr), ResourcesCompat.getDrawable(getResources(), R.drawable.ic_dualvideo_icon, null)));
                this.f18845r++;
            }
            if (c3593b.C0() || c3593b.D0()) {
                this.f18844q.add(0, new VPItem(getResources().getString(R.string.fyf), ResourcesCompat.getDrawable(getResources(), R.drawable.ic_milive_icon, null)));
                this.f18845r++;
            }
            int i14 = this.f18835h;
            int i15 = this.f18845r;
            int i16 = i14 + i15;
            this.f18835h = i16;
            if (this.f18832c == null) {
                ArrayList arrayList = this.f18844q;
                LinearLayoutManagerWrapper linearLayoutManagerWrapper = this.f18838k;
                MicroFilmGalleryAdapter microFilmGalleryAdapter = new MicroFilmGalleryAdapter();
                microFilmGalleryAdapter.f18852h = i15;
                microFilmGalleryAdapter.f18848a = arrayList;
                microFilmGalleryAdapter.f18850f = linearLayoutManagerWrapper;
                if (i16 >= 0) {
                    microFilmGalleryAdapter.d = i16;
                }
                microFilmGalleryAdapter.b = this;
                microFilmGalleryAdapter.f18849c = bVar;
                microFilmGalleryAdapter.f18851g = vlogProGalleryItemPadding;
                RequestOptions requestOptions = new RequestOptions();
                microFilmGalleryAdapter.e = requestOptions;
                requestOptions.skipMemoryCache(false);
                requestOptions.diskCacheStrategy(DiskCacheStrategy.RESOURCE);
                this.f18832c = microFilmGalleryAdapter;
            }
            this.b.setLayoutManager(this.f18838k);
            if (this.b.getItemDecorationCount() == 0) {
                this.b.addItemDecoration(vlogProGalleryItemPadding);
            }
            this.b.setAdapter(this.f18832c);
            int i17 = this.f18835h;
            if (i17 > this.f18845r) {
                this.f18838k.scrollToPositionWithOffset(i17, (this.f18836i / 2) - (this.f18837j / 2));
            }
            DefaultItemAnimator defaultItemAnimator = new DefaultItemAnimator();
            defaultItemAnimator.setChangeDuration(150L);
            defaultItemAnimator.setMoveDuration(150L);
            defaultItemAnimator.setAddDuration(150L);
            this.b.setItemAnimator(defaultItemAnimator);
            M.i.c(this.b, C3290b.U() ? 0 : 3, 60, 150);
            Zh(this.f18835h - this.f18845r);
        }
    }

    public final void zh() {
        Log.d(this.TAG, "initResource firstLoad: " + this.e, new Object[0]);
        C2671f c2671f = (C2671f) Z.a.d().a(C2671f.class);
        c2671f.getClass();
        this.f18840m.add(new r("vp/info.json", X.g.f9970f, "vp_version").g(p.class).map(new x(c2671f, 3)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new n2(this, 1), new Lc.a(this, 0)));
    }
}
