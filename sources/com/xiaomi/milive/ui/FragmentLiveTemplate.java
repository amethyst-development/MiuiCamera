package com.xiaomi.milive.ui;

import A.C0587l0;
import A.C0644w3;
import A.W;
import A.X;
import A.b4;
import A3.C0745z;
import A3.I;
import A3.n2;
import E2.e;
import F3.h;
import Ib.i;
import Qc.m;
import Rc.k;
import S3.f;
import Sc.g;
import V3.InterfaceC1084n;
import V3.InterfaceC1086o;
import a4.d;
import android.annotation.SuppressLint;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import c4.r;
import c4.t;
import com.android.camera.R;
import com.android.camera.data.data.o;
import com.android.camera.data.observeable.VMResource;
import com.android.camera.fragment.BasePanelFragment;
import com.android.camera.fragment.EffectItemAdapter;
import com.android.camera.log.Log;
import com.android.camera.ui.AdaptiveTextView;
import com.xiaomi.camera.base.ui.fragments.BaseFragmentV2;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.milive.data.EffectItem;
import com.xiaomi.milive.data.LiveMasterProcessing;
import com.xiaomi.milive.ui.LiveEffectAdapter;
import f0.Q;
import io.reactivex.Completable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import j6.C2797b;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import miuix.recyclerview.widget.RecyclerView;
import org.apache.poi.ss.usermodel.DateUtil;
import r5.c;
import s0.C3290b;
import s0.C3294f;

/* JADX INFO: loaded from: classes6.dex */
public class FragmentLiveTemplate extends BasePanelFragment implements k, LiveEffectAdapter.a, View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public LinearLayout f19317a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f19318c;
    public int d;
    public RecyclerView e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f19319f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public LiveEffectAdapter f19320g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public g f19321h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ImageView f19322i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Pc.a f19323j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final CompositeDisposable f19324k = new CompositeDisposable();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public View f19325l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public View f19326m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public LiveMasterProcessing f19327n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public VMResource f19328o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public EffectItem f19329p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public LiveEffectItemPadding f19330q;

    public class a implements ViewTreeObserver.OnGlobalLayoutListener {
        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            FragmentLiveTemplate fragmentLiveTemplate = FragmentLiveTemplate.this;
            fragmentLiveTemplate.e.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            if (fragmentLiveTemplate.e.getWidth() == 0) {
                Log.d(((BaseFragmentV2) fragmentLiveTemplate).TAG, "onGlobalLayout.width = 0", new Object[0]);
                Log.d(((BaseFragmentV2) fragmentLiveTemplate).TAG, C0644w3.i("onGlobalLayout.width.after = ", C3290b.l()), new Object[0]);
            }
            int iL = (C3294f.f28101g > C3294f.f28100f ? C3294f.f28103i : C3290b.l()) - c.h(fragmentLiveTemplate.f19320g.getItemCount());
            if (iL <= 0 || C3290b.U()) {
                return;
            }
            fragmentLiveTemplate.e.removeItemDecoration(fragmentLiveTemplate.f19330q);
            fragmentLiveTemplate.e.addItemDecoration(new EffectItemAdapter.EffectItemPadding(fragmentLiveTemplate.getContext(), iL / 2));
        }
    }

    public class b extends RecyclerView.OnScrollListener {
        public b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public final void onScrolled(@NonNull androidx.recyclerview.widget.RecyclerView recyclerView, int i10, int i11) {
            super.onScrolled(recyclerView, i10, i11);
            int iFindFirstCompletelyVisibleItemPosition = ((LinearLayoutManager) recyclerView.getLayoutManager()).findFirstCompletelyVisibleItemPosition();
            FragmentLiveTemplate fragmentLiveTemplate = FragmentLiveTemplate.this;
            int itemViewType = fragmentLiveTemplate.f19320g.getItemViewType(iFindFirstCompletelyVisibleItemPosition);
            fragmentLiveTemplate.f19327n.setCurrentType(String.valueOf(itemViewType));
            InterfaceC1084n.impl().ifPresent(new I(itemViewType, 1));
        }
    }

    public static /* synthetic */ void Yf(FragmentLiveTemplate fragmentLiveTemplate, Throwable th2) {
        fragmentLiveTemplate.Fh();
        Log.e(fragmentLiveTemplate.TAG, X.j(th2, new StringBuilder("PullNewError: ")), new Object[0]);
    }

    public final void Fh() {
        Pc.c cVar = (Pc.c) Z.a.d().a(Pc.c.class);
        String str = Oc.a.f6190k;
        cVar.getClass();
        this.f19324k.add(new r("effect.json", str, "effect_version").g(Pc.a.class).map(new G3.c(cVar, 1)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new n2(this, 4), new h(this, 2)));
    }

    public final void Zh(int i10) {
        X.k(i10, "select effectItem ", this.TAG);
        EffectItem effectItemB = this.f19323j.b(i10);
        int currentState = effectItemB.getCurrentState();
        Log.d(this.TAG, C0644w3.i("checkDownloadState: ", currentState), new Object[0]);
        if (currentState == 0) {
            if (effectItemB.getCurrentState() != 0) {
                return;
            }
            if (!Eh.a.d()) {
                Log.d(this.TAG, "check network", new Object[0]);
                b4.c(getContext(), R.string.fqc, false);
                return;
            }
            this.f19329p = effectItemB;
            if (this.f19328o == null) {
                VMResource vMResource = (VMResource) Z.a.d().a(VMResource.class);
                this.f19328o = vMResource;
                vMResource.startObservable(this, new e(this, 2));
            }
            this.f19328o.startAndGetDownloadDisposable(effectItemB, (FragmentActivity) new WeakReference(getContext()).get(), null, true);
            return;
        }
        if (currentState == 2 || currentState == 5) {
            return;
        }
        this.f19329p = effectItemB;
        int i11 = this.f19319f;
        this.f19322i.setVisibility(8);
        this.f19319f = i10;
        this.f19320g.setSelectedIndex(i10);
        LiveEffectAdapter liveEffectAdapter = this.f19320g;
        Boolean bool = Boolean.TRUE;
        liveEffectAdapter.notifyItemChanged(i11, bool);
        this.f19320g.notifyItemChanged(this.f19319f, bool);
        int i12 = this.f19319f;
        int iMax = (i12 == this.f19321h.findFirstVisibleItemPosition() || i12 == this.f19321h.findFirstCompletelyVisibleItemPosition()) ? Math.max(0, i12 - 1) : (i12 == this.f19321h.findLastVisibleItemPosition() || i12 == this.f19321h.findLastCompletelyVisibleItemPosition()) ? Math.min(i12 + 1, this.f19321h.getItemCount() - 1) : i12;
        if (iMax != i12) {
            this.f19321h.scrollToPosition(iMax);
        }
        EffectItem currentEffect = this.f19327n.getCurrentEffect();
        if (currentEffect == null || !currentEffect.f15870id.equals(effectItemB.f15870id)) {
            ((Q) Z.a.i().v(Q.class)).h(effectItemB.getFilter());
            this.f19327n.setCurrentEffect(effectItemB);
            int itemViewType = this.f19320g.getItemViewType(i10);
            if (itemViewType == 1 || itemViewType == 2 || itemViewType == 3) {
                Rc.a.impl().ifPresent(new C0745z(effectItemB, 7));
            }
            i iVar = new i();
            iVar.f3746a = "M_miLive_";
            Ib.g gVar = new Ib.g();
            gVar.f3742a = new LinkedHashMap();
            gVar.b = new LinkedHashMap();
            gVar.e = new LinkedHashMap();
            iVar.b = gVar;
            iVar.c(effectItemB.f15870id, "attr_mi_live_kaleidoscope_name");
            iVar.d();
        }
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    public final void configFragmentData(T.b bVar) {
        super.configFragmentData(bVar);
        bVar.a(4, new int[0]);
        bVar.a(6, new int[0]);
        bVar.a(2, new int[0]);
    }

    @Override // com.android.camera.fragment.BasePanelFragment
    public final int getBottomMenuInfo() {
        return 214;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public final int getB() {
        return 215;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return R.layout.ebg;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "FragmentLiveTemplate";
    }

    @Override // com.android.camera.fragment.BasePanelFragment
    public final int getSingleLineHeight() {
        return Global.getApplication().getResources().getDimensionPixelSize(R.dimen.dhr) + X.f(R.dimen.ddp);
    }

    @Override // com.android.camera.fragment.BasePanelFragment
    public final int getTwoLinesHeight() {
        return Global.getApplication().getResources().getDimensionPixelSize(R.dimen.dhr) + X.f(R.dimen.ddq);
    }

    @Override // V3.InterfaceC1102w0
    public final void h8(String str) {
        if (this.f19323j == null) {
            return;
        }
        this.f19327n.setCurrentType(str);
        int i10 = Integer.parseInt(str);
        Pc.a aVar = this.f19323j;
        int i11 = aVar.e;
        int i12 = aVar.d;
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) this.e.getLayoutManager();
        if (linearLayoutManager == null) {
            return;
        }
        if (i10 == 1) {
            linearLayoutManager.scrollToPositionWithOffset(0, 0);
        } else if (i10 == 2) {
            linearLayoutManager.scrollToPositionWithOffset(i12 + 1, 0);
        } else {
            if (i10 != 3) {
                return;
            }
            linearLayoutManager.scrollToPositionWithOffset(i12 + i11 + 2, 0);
        }
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public final void initView(@NonNull View view) {
        int i10 = 1;
        super.initView(view);
        Log.d(this.TAG, "initView", new Object[0]);
        this.f19317a = (LinearLayout) view;
        this.f19327n = (LiveMasterProcessing) Z.a.d().a(LiveMasterProcessing.class);
        this.b = getResources().getDimensionPixelSize(R.dimen.ddd);
        this.f19318c = getResources().getDisplayMetrics().widthPixels;
        this.f19326m = view.findViewById(R.id.live_effect_updating);
        ((TextView) view.findViewById(R.id.live_effect_updating_text)).setText(R.string.fr2);
        this.e = (miuix.recyclerview.widget.RecyclerView) view.findViewById(R.id.live_effect_list);
        this.f19325l = view.findViewById(R.id.effect_close_item);
        this.f19322i = (ImageView) view.findViewById(R.id.close_indicator);
        Pc.c cVar = (Pc.c) Z.a.d().a(Pc.c.class);
        Pc.a aVar = cVar.f7930a;
        if (aVar == null) {
            aVar = null;
        }
        this.f19323j = aVar;
        if (aVar != null && !aVar.f11664c && !cVar.b) {
            zh();
            return;
        }
        this.f19326m.setVisibility(0);
        String strH = W.h(new StringBuilder(), Oc.a.f6190k, "effect.json");
        String strH2 = W.h(new StringBuilder(), Oc.a.f6191l, "effect.json");
        String str = Pc.b.f7929a;
        String strH3 = W.h(new StringBuilder("https://cdn.cnbj1.fds.api.mi-img.com/cloud/effect/"), Pc.b.f7929a, "effect.json");
        File file = new File(strH);
        if (file.exists() && System.currentTimeMillis() - file.lastModified() < DateUtil.DAY_MILLISECONDS) {
            Fh();
            return;
        }
        if (Eh.a.d()) {
            cVar.b = false;
            this.f19324k.add(new t(strH3, strH2).h(strH2).subscribe(new m(this, strH2, file, i10), new A3.Q(this, 5)));
        } else {
            Log.d(this.TAG, "pullNewList: network is unavailable", new Object[0]);
            Fh();
            cVar.b = true;
        }
    }

    @Override // com.android.camera.fragment.BasePanelFragment
    public final List<String> mapItemsToStringList() {
        ArrayList arrayList = new ArrayList();
        Pc.c cVar = (Pc.c) Z.a.d().a(Pc.c.class);
        Pc.a aVar = cVar.f7930a;
        if (aVar == null) {
            aVar = null;
        }
        this.f19323j = aVar;
        if (aVar != null && !aVar.f11664c && !cVar.b) {
            for (EffectItem effectItem : aVar.b) {
                if (effectItem.getType() != 0) {
                    Integer num = Oc.a.f6193n.get(effectItem.f15870id);
                    arrayList.add(Global.getApplication().getString(num != null ? num.intValue() : 0));
                }
            }
            arrayList.add(Global.getApplication().getString(R.string.fow));
        }
        return arrayList;
    }

    @Override // com.android.camera.fragment.AbstractFragment, com.android.camera.fragment.InterfaceC1480a
    public final void notifyThemeChanged(int i10, int i11) {
        int i12;
        super.notifyThemeChanged(i10, i11);
        Drawable drawable = AppCompatResources.getDrawable(getContext(), R.drawable.effect_filter_item_selector_cv);
        drawable.setTint(Y.a.f10219f.b ? o.x() : -1);
        this.f19322i.setImageDrawable(drawable);
        LiveEffectAdapter liveEffectAdapter = this.f19320g;
        if (liveEffectAdapter == null || (i12 = this.f19319f) == -1) {
            return;
        }
        liveEffectAdapter.notifyItemChanged(i12);
    }

    @Override // com.android.camera.fragment.BasePanelFragment, V3.Y
    public final boolean onBackEvent(int i10) {
        unloadFragment();
        InterfaceC1086o.impl().ifPresent(new com.android.camera.features.mode.capture.i(27));
        d.impl().ifPresent(new C0587l0(27));
        return true;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        LiveEffectAdapter liveEffectAdapter;
        if (view.getId() != R.id.close_item_image || (liveEffectAdapter = this.f19320g) == null) {
            return;
        }
        int itemViewType = liveEffectAdapter.getItemViewType(this.f19319f);
        if (itemViewType == 1 || itemViewType == 2 || itemViewType == 3) {
            Rc.a.impl().ifPresent(new A.r(24));
        }
        this.f19327n.setCurrentEffect(null);
        this.f19320g.setSelectedIndex(-1);
        this.f19320g.notifyItemChanged(this.f19319f);
        this.f19322i.setVisibility(0);
        this.f19319f = -1;
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideAnimateElement(int i10, List<Completable> list, int i11) {
        super.provideAnimateElement(i10, list, i11);
        if (i11 == 16) {
            onBackEvent(i11);
        }
    }

    @Override // com.android.camera.fragment.BasePanelFragment, com.android.camera.fragment.AbstractFragment
    @CallSuper
    public final void register(f fVar) {
        super.register(fVar);
        Log.d(this.TAG, "register", new Object[0]);
        ((S3.g) fVar).a(k.class, this);
        registerBackStack(this);
    }

    @Override // com.android.camera.fragment.BasePanelFragment, com.android.camera.fragment.AbstractFragment
    @CallSuper
    public final void unRegister(f fVar) {
        super.unRegister(fVar);
        Log.d(this.TAG, "unRegister", new Object[0]);
        ((S3.g) fVar).b(k.class, this);
        unRegisterBackStack(this);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    @SuppressLint({"NotifyDataSetChanged"})
    public final void updateView4Normal(View view, @Nullable Bundle bundle) {
        c.c(C3290b.z(), view);
        LiveEffectAdapter liveEffectAdapter = this.f19320g;
        if (liveEffectAdapter != null) {
            liveEffectAdapter.notifyDataSetChanged();
        }
        yh(this.f19325l);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    @SuppressLint({"RtlHardcoded"})
    public final void updateView4Pad(View view, @Nullable Bundle bundle) {
        this.d = C3294f.f28108n ? getResources().getDimensionPixelSize(R.dimen.buz) : getResources().getDimensionPixelSize(R.dimen.br0);
        yh(this.f19325l);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        if (layoutParams == null) {
            view.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
            layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        }
        int dimensionPixelSize = ((C3294f.f28101g - getResources().getDimensionPixelSize(R.dimen.d5f)) - getResources().getDimensionPixelSize(R.dimen.d5e)) - getResources().getDimensionPixelSize(R.dimen.cuy);
        int dimensionPixelSize2 = C3294f.f28108n ? getResources().getDimensionPixelSize(R.dimen.bv1) : getResources().getDimensionPixelSize(R.dimen.bv5);
        if (C3294f.f28108n) {
            if (C3290b.e()) {
                ((LinearLayout) view).setOrientation(0);
                layoutParams.width = -2;
                layoutParams.leftMargin = (dimensionPixelSize - (dimensionPixelSize2 / 2)) - getResources().getDimensionPixelSize(R.dimen.d3z);
                layoutParams.topMargin = getResources().getDimensionPixelSize(R.dimen.bdq) / 2;
                layoutParams.gravity = 16;
            } else {
                layoutParams.gravity = 80;
                layoutParams.bottomMargin = getResources().getDimensionPixelSize(R.dimen.dte);
                layoutParams.leftMargin = getResources().getDimensionPixelSize(R.dimen.d67) - (getResources().getDimensionPixelSize(R.dimen.bv1) / 2);
            }
        } else if (C3290b.e()) {
            ((LinearLayout) view).setOrientation(0);
            layoutParams.width = -2;
            layoutParams.leftMargin = ((dimensionPixelSize - (dimensionPixelSize2 / 2)) - C3290b.p(1).left) - getResources().getDimensionPixelSize(R.dimen.d40);
        } else {
            layoutParams.gravity = 80;
            layoutParams.height = getResources().getDimensionPixelSize(R.dimen.dda);
            layoutParams.bottomMargin = getResources().getDimensionPixelSize(R.dimen.dte);
            layoutParams.leftMargin = getResources().getDimensionPixelSize(R.dimen.d68) - (getResources().getDimensionPixelSize(R.dimen.bv5) / 2);
        }
        view.setLayoutParams(layoutParams);
    }

    public final void yh(View view) {
        ImageView imageView = (ImageView) view.findViewById(R.id.close_item_image);
        imageView.setImageResource(R.drawable.ic_effect_off);
        imageView.setOnClickListener(this);
        AdaptiveTextView adaptiveTextView = (AdaptiveTextView) view.findViewById(R.id.name_text_view);
        if (C2797b.d("bo")) {
            adaptiveTextView.setCustomText(getString(R.string.fow));
        } else {
            adaptiveTextView.setText(getString(R.string.fow));
        }
        Y.a aVar = Y.a.f10219f;
        if (aVar.b) {
            adaptiveTextView.setTextColor(getContext().getColor(R.color.black));
            adaptiveTextView.setShadowLayer(0.0f, 0.0f, 0.0f, getContext().getColor(R.color.alpha24_black));
        } else {
            adaptiveTextView.setTextColor(getContext().getColor(R.color.white));
            adaptiveTextView.setShadowLayer(getContext().getResources().getFloat(R.dimen.ddw), 0.0f, 0.0f, getContext().getColor(R.color.alpha24_black));
        }
        if (C2797b.d("bo")) {
            adaptiveTextView.setLineSpacing(1.0f, 1.2f);
            adaptiveTextView.setTextSize(0, adaptiveTextView.getResources().getDimensionPixelSize(R.dimen.ddn));
        }
        M.i.j(0.98f, view);
        Drawable drawable = AppCompatResources.getDrawable(getContext(), R.drawable.effect_filter_item_selector_cv);
        drawable.setTint(aVar.b ? o.x() : -1);
        this.f19322i.setImageDrawable(drawable);
        if (C3290b.S() || C3294f.f28108n) {
            imageView.setBackgroundResource(R.drawable.makeup_item_bg_mm);
        } else {
            imageView.setBackgroundResource(R.drawable.effect_item_bg_pad_portrait);
        }
        if (C3290b.L()) {
            imageView.setBackgroundResource(R.drawable.effect_item_bg_pad_portrait);
        }
    }

    public final void zh() {
        Log.d(this.TAG, "initList: ", new Object[0]);
        EffectItem currentEffect = this.f19327n.getCurrentEffect();
        this.f19319f = -1;
        if (this.f19323j.b.size() > 0) {
            int i10 = 0;
            while (true) {
                if (i10 >= this.f19323j.b.size()) {
                    break;
                }
                EffectItem effectItemB = this.f19323j.b(i10);
                if (currentEffect != null && currentEffect.f15870id.equals(effectItemB.f15870id)) {
                    this.f19319f = i10;
                    break;
                }
                i10++;
            }
        }
        this.f19326m.setVisibility(8);
        this.f19325l.setVisibility(0);
        this.f19322i.setVisibility(this.f19319f == -1 ? 0 : 8);
        LiveEffectAdapter liveEffectAdapter = new LiveEffectAdapter(getContext(), this.f19319f, this.f19323j.b, new H1.d(this, 4));
        this.f19320g = liveEffectAdapter;
        liveEffectAdapter.f19333a = this;
        this.f19330q = new LiveEffectItemPadding(getContext(), this.f19323j);
        this.f19321h = new g(getContext(), "effect_list");
        getContext();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f19317a.getLayoutParams();
        this.e.addItemDecoration(this.f19330q);
        if (C3290b.U()) {
            this.f19321h.setOrientation(1);
            this.f19321h.setReverseLayout(true);
        } else {
            layoutParams.height = getHeight() - getResources().getDimensionPixelSize(R.dimen.dhr);
            this.f19321h.setOrientation(0);
            this.f19321h.setReverseLayout(false);
        }
        this.f19317a.setLayoutParams(layoutParams);
        this.e.setLayoutManager(this.f19321h);
        this.e.setAdapter(this.f19320g);
        int i11 = this.f19319f;
        int i12 = C3290b.U() ? 0 - (this.d / 2) : (this.f19318c / 2) - (this.b / 2);
        g gVar = this.f19321h;
        if (gVar != null) {
            gVar.scrollToPositionWithOffset(i11, i12);
        }
        this.e.getViewTreeObserver().addOnGlobalLayoutListener(new a());
        this.e.addOnScrollListener(new b());
        h8(this.f19327n.getType());
    }
}
