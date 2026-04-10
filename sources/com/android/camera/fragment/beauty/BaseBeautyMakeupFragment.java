package com.android.camera.fragment.beauty;

import A.C0594m2;
import A.C0628t2;
import A.H0;
import A.N0;
import A.RunnableC0532a0;
import A.b4;
import A3.C0693i0;
import A3.C0727t;
import A3.C0740x0;
import V3.G0;
import V3.InterfaceC1092r0;
import V3.e1;
import android.annotation.SuppressLint;
import android.app.Application;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.R;
import com.android.camera.fragment.BaseViewPagerFragment;
import com.android.camera.fragment.DefaultItemAnimator;
import com.android.camera.fragment.EffectItemAdapter;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera2.compat.theme.custom.mm.beauty.MakeupSelectViewMM;
import com.android.camera2.compat.theme.custom.mm.beauty.MakeupSingleCheckAdapterMM;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.xiaomi.camera.basic.Global;
import f0.d0;
import io.reactivex.Completable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import s0.C3290b;
import s0.C3294f;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseBeautyMakeupFragment extends BaseViewPagerFragment implements MakeupSelectViewMM.onBeautyChangeListener, MakeupSingleCheckAdapterMM.onFunctionClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public MakeupSingleCheckAdapterMM f13549a;
    public AdapterView.OnItemClickListener b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public List<com.android.camera.data.data.w> f13550c;
    public ArrayList d;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f13555j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f13556k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public RecyclerView f13557l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public BeautyExtraDoubleCheckAdapter f13558m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public List<com.android.camera.data.data.w> f13559n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public CenterLayoutManager f13560o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f13562q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f13563r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f13564s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Handler f13565t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public MakeupSelectViewMM f13566u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public LinearLayoutManagerWrapper f13567w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public MakeupSingleCheckAdapterMM.BeautyItemPadding f13568x;
    public int e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f13551f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f13552g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f13553h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f13554i = -1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f13561p = 1;

    public class a implements ViewTreeObserver.OnGlobalLayoutListener {
        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        @JacocoIgnore(ignore = false, key = "isPadOrFoldingPhone", type = 0)
        public final void onGlobalLayout() {
            BaseBeautyMakeupFragment baseBeautyMakeupFragment = BaseBeautyMakeupFragment.this;
            baseBeautyMakeupFragment.f13566u.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            if (baseBeautyMakeupFragment.f13566u.getWidth() == 0) {
                C3290b.l();
            }
            baseBeautyMakeupFragment.f13549a.getItemCount();
            Application application = Global.getApplication();
            if (application != null) {
                application.getResources().getDimensionPixelOffset(R.dimen.bcn);
                application.getResources().getDimensionPixelSize(R.dimen.bco);
            }
            baseBeautyMakeupFragment.getContext().getResources().getDimensionPixelSize(R.dimen.bbt);
        }
    }

    public void Cf() {
        ArrayList arrayList = new ArrayList();
        this.d = arrayList;
        this.f13552g = 0;
        int i10 = this.f13555j;
        if (i10 != -1) {
            com.android.camera.data.data.w wVar = new com.android.camera.data.data.w(-1, -1, (String) null);
            if (i10 == 1) {
                wVar.f12824a = R.drawable.ic_vector_beauty_reset;
                wVar.b = R.string.f3o;
                wVar.f12825c = "RESET";
            } else if (i10 == 3) {
                wVar.f12824a = R.drawable.ic_effect_off;
                wVar.b = R.string.f3c;
                wVar.f12825c = "NONE";
            }
            arrayList.add(wVar);
        }
        int i11 = this.f13556k;
        if (i11 != -1) {
            ArrayList arrayList2 = this.d;
            com.android.camera.data.data.w wVar2 = new com.android.camera.data.data.w(-1, -1, (String) null);
            if (i11 == 1) {
                wVar2.f12824a = R.drawable.ic_vector_beauty_reset;
                wVar2.b = R.string.f3o;
                wVar2.f12825c = "RESET";
            } else if (i11 == 4) {
                wVar2.f12824a = R.drawable.ic_vector_beauty_ai;
                wVar2.b = R.string.f1y;
                wVar2.f12825c = "AI_BEAUTY";
            }
            arrayList2.add(wVar2);
        }
        Iterator<com.android.camera.data.data.w> it = this.f13550c.iterator();
        while (it.hasNext()) {
            this.d.add(it.next());
        }
        this.f13553h = (this.f13550c.size() + this.f13552g) - 1;
        Log.d(this.TAG, C0594m2.i(this.d, new StringBuilder("mAugmentItemList size == ")), new Object[0]);
        this.f13552g = 1;
        this.f13551f = 1;
        this.f13553h = this.f13550c.size();
    }

    @JacocoIgnore(ignore = false, key = "isSupportExtraBeautyPanel", type = 2)
    public List<com.android.camera.data.data.w> Eg(String str) {
        return null;
    }

    public AdapterView.OnItemClickListener Fh() {
        return null;
    }

    public final void Yf(boolean z4) {
        if (com.android.camera.data.data.j.N()) {
            com.android.camera.data.data.j.n0(false);
            if (z4) {
                F.b(false);
            }
            InterfaceC1092r0 interfaceC1092r0A = InterfaceC1092r0.a();
            interfaceC1092r0A.h2(1);
            interfaceC1092r0A.Wg(getContext().getColor(R.color.beauty_func_back_mm), "NONE");
            notifyItemChanged(0, this.f13551f);
        }
    }

    public final void Zh(int i10) {
        int i11 = this.f13555j;
        if ((!(i11 != -1) || i10 != 0) && ((i11 = this.f13556k) == -1 || i10 != 1)) {
            i11 = -1;
        }
        if (i11 == 1) {
            onResetClick();
            Ib.i iVar = new Ib.i();
            iVar.f3746a = "key_beauty_click";
            Ib.g gVar = new Ib.g();
            gVar.f3742a = new LinkedHashMap();
            gVar.b = new LinkedHashMap();
            gVar.e = new LinkedHashMap();
            iVar.b = gVar;
            iVar.a(new x4.b("attr_beauty_reset", null, "click"));
            iVar.d();
            return;
        }
        if (i11 != 3) {
            if (i11 != 4) {
                return;
            }
            if (com.android.camera.data.data.j.A()) {
                com.android.camera.data.data.j.l0(false);
                InterfaceC1092r0.impl().ifPresent(new C0740x0(this, 11));
                InterfaceC1092r0.impl().ifPresent(new C0727t(28));
                return;
            } else {
                Yf(true);
                com.android.camera.data.data.j.l0(true);
                ti();
                InterfaceC1092r0.impl().ifPresent(new Zc.c(4));
                InterfaceC1092r0.impl().ifPresent(new com.android.camera.features.mode.capture.i(3));
                return;
            }
        }
        InterfaceC1092r0 interfaceC1092r0A = InterfaceC1092r0.a();
        if (com.android.camera.data.data.j.N()) {
            com.android.camera.data.data.j.n0(false);
            vi();
            interfaceC1092r0A.h2(1);
            if (Y.a.f10219f.b) {
                interfaceC1092r0A.Wg(getContext().getColor(R.color.beauty_func_back_halo_mm), "NONE");
            } else {
                interfaceC1092r0A.Wg(getContext().getColor(R.color.beauty_func_back_mm), "NONE");
            }
        } else {
            com.android.camera.data.data.j.n0(true);
            ui();
            interfaceC1092r0A.h2(3);
            interfaceC1092r0A.Wg(com.android.camera.data.data.o.x(), "NONE");
        }
        F.b(false);
        Ib.i iVar2 = new Ib.i();
        iVar2.f3746a = "key_beauty_click";
        Ib.g gVar2 = new Ib.g();
        gVar2.f3742a = new LinkedHashMap();
        gVar2.b = new LinkedHashMap();
        gVar2.e = new LinkedHashMap();
        iVar2.b = gVar2;
        iVar2.a(new x4.b("attr_beauty_none", null, "click"));
        iVar2.d();
    }

    public String ah() {
        return null;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return R.layout.e9v;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public final void initView(@NonNull View view) {
        super.initView(view);
        this.f13565t = new Handler(Looper.getMainLooper());
        this.f13566u = (MakeupSelectViewMM) view.findViewById(R.id.makeup_item_list_mm);
        LinearLayoutManagerWrapper linearLayoutManagerWrapper = new LinearLayoutManagerWrapper(getActivity(), "beauty_list");
        this.f13567w = linearLayoutManagerWrapper;
        linearLayoutManagerWrapper.setOrientation(0);
        this.f13567w.setReverseLayout(false);
        this.f13566u.setLayoutManager(this.f13567w);
        this.f13566u.setFocusable(false);
        InterfaceC1092r0 interfaceC1092r0A = InterfaceC1092r0.a();
        this.f13550c = interfaceC1092r0A == null ? null : interfaceC1092r0A.c5(ah(), true);
        yh();
        Cf();
        this.f13566u.init(1, C3290b.l(), this);
        int i10 = getResources().getDisplayMetrics().widthPixels;
        getResources().getDimensionPixelSize(R.dimen.bc9);
        zh();
        this.f13566u.setAdapter(this.f13549a);
        MakeupSingleCheckAdapterMM.BeautyItemPadding beautyItemPadding = new MakeupSingleCheckAdapterMM.BeautyItemPadding(getContext(), 0);
        this.f13568x = beautyItemPadding;
        beautyItemPadding.setDegree(getDegree());
        this.f13566u.addItemDecoration(this.f13568x);
        DefaultItemAnimator defaultItemAnimator = new DefaultItemAnimator();
        defaultItemAnimator.setChangeDuration(150L);
        defaultItemAnimator.setMoveDuration(150L);
        defaultItemAnimator.setAddDuration(150L);
        this.f13566u.setItemAnimator(defaultItemAnimator);
        this.f13549a.notifyDataSetChanged();
        this.f13566u.getViewTreeObserver().addOnGlobalLayoutListener(new a());
    }

    @JacocoIgnore(ignore = false, key = "isSupportExtraBeautyPanel", type = 2)
    public final void mi(int i10) {
        if (this.f13559n == null) {
            return;
        }
        int i11 = this.f13561p;
        this.f13561p = i10;
        V3.B bA = V3.B.a();
        if (bA != null) {
            bA.nf(this.f13559n.get(i10).f12826f);
        }
        if (C0628t2.f402f.d || si(this.f13561p, this.f13560o, this.f13557l)) {
            notifyItemChanged(i11, this.f13561p);
        }
    }

    public final void notifyItemChanged(int i10, int i11) {
        ArrayList arrayList;
        ArrayList arrayList2;
        if (i10 > -1) {
            if (C0628t2.f402f.d && (arrayList2 = this.d) != null) {
                int i12 = ((com.android.camera.data.data.w) arrayList2.get(i10)).b;
                RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = this.f13566u.findViewHolderForAdapterPosition(i10);
                if (viewHolderFindViewHolderForAdapterPosition != null) {
                    View view = viewHolderFindViewHolderForAdapterPosition.itemView;
                    if (i12 <= 0) {
                        i12 = R.string.fow;
                    }
                    view.setContentDescription(getString(i12));
                }
            }
            this.f13549a.notifyItemChanged(i10, new Object());
        }
        if (i11 > -1) {
            if (C0628t2.f402f.d && (arrayList = this.d) != null) {
                int i13 = ((com.android.camera.data.data.w) arrayList.get(i11)).b;
                RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition2 = this.f13566u.findViewHolderForAdapterPosition(i11);
                if (viewHolderFindViewHolderForAdapterPosition2 != null && isAdded()) {
                    this.f13549a.setAccessible(viewHolderFindViewHolderForAdapterPosition2.itemView, i13, true);
                }
            }
            this.f13549a.notifyItemChanged(i11, new Object());
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final boolean notifyLayoutResetType() {
        return true;
    }

    @Override // com.android.camera.fragment.AbstractFragment, com.android.camera.fragment.InterfaceC1480a
    @JacocoIgnore(ignore = false, key = "isSupportFlashScreenHalo", type = 0)
    public final void notifyThemeChanged(int i10, int i11) {
        BeautyExtraDoubleCheckAdapter beautyExtraDoubleCheckAdapter = this.f13558m;
        if (beautyExtraDoubleCheckAdapter != null) {
            beautyExtraDoubleCheckAdapter.notifyDataSetChanged();
        }
        MakeupSingleCheckAdapterMM makeupSingleCheckAdapterMM = this.f13549a;
        if (makeupSingleCheckAdapterMM != null) {
            makeupSingleCheckAdapterMM.notifyDataSetChanged();
        }
    }

    @Override // com.android.camera2.compat.theme.custom.mm.beauty.MakeupSelectViewMM.onBeautyChangeListener
    public void onBeautyItemChange(int i10) {
        int i11 = this.f13551f;
        this.f13554i = i11;
        int i12 = i10 + 1;
        this.f13551f = i12;
        this.e = i10;
        notifyItemChanged(i11, i12);
        this.f13549a.setSelectedPosition(this.f13551f);
    }

    public void onResetClick() {
        Yf(false);
        if (com.android.camera.data.data.j.A()) {
            com.android.camera.data.data.j.l0(false);
            InterfaceC1092r0.impl().ifPresent(new C0693i0(this, 9));
        }
        InterfaceC1092r0.a().h2(2);
    }

    @Override // com.android.camera.fragment.BaseViewPagerFragment
    public final void onViewCreatedAndJumpOut() {
        super.onViewCreatedAndJumpOut();
        MakeupSelectViewMM makeupSelectViewMM = this.f13566u;
        if (makeupSelectViewMM != null) {
            makeupSelectViewMM.setEnabled(false);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.android.camera.fragment.BaseViewPagerFragment
    public void onViewCreatedAndVisibleToUser(boolean z4) {
        byte b = 1;
        super.onViewCreatedAndVisibleToUser(z4);
        if (isAdded()) {
            MakeupSelectViewMM makeupSelectViewMM = this.f13566u;
            if (makeupSelectViewMM != null) {
                makeupSelectViewMM.setEnabled(true);
            }
            List<com.android.camera.data.data.w> list = this.f13550c;
            if (list == null || list.isEmpty()) {
                return;
            }
            String strA = ((d0) Z.a.i().v(d0.class)).A();
            strA.getClass();
            switch (strA.hashCode()) {
                case 49:
                    b = !strA.equals(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE) ? (byte) -1 : (byte) 0;
                    break;
                case 50:
                    if (!strA.equals(ExifInterface.GPS_MEASUREMENT_2D)) {
                        b = -1;
                    }
                    break;
                case 1569:
                    b = !strA.equals("12") ? (byte) -1 : (byte) 2;
                    break;
                case 1509209541:
                    b = !strA.equals("FrontMakeupsCapture") ? (byte) -1 : (byte) 3;
                    break;
                default:
                    b = -1;
                    break;
            }
            switch (b) {
                default:
                    if (com.android.camera.data.data.j.N()) {
                        ui();
                        break;
                    }
                case 0:
                case 1:
                case 2:
                case 3:
                    if (com.android.camera.data.data.j.A() && this.e == 0) {
                        ti();
                    } else {
                        int i10 = this.e;
                        if (i10 >= 0 && i10 < this.f13550c.size()) {
                            com.android.camera.data.data.w wVar = this.f13550c.get(this.e);
                            InterfaceC1092r0 interfaceC1092r0A = InterfaceC1092r0.a();
                            if (interfaceC1092r0A != null) {
                                interfaceC1092r0A.z1(wVar.b, ah(), wVar.f12825c, false);
                            }
                        } else {
                            ui();
                        }
                    }
                    break;
            }
            MakeupSingleCheckAdapterMM makeupSingleCheckAdapterMM = this.f13549a;
            if (makeupSingleCheckAdapterMM != null) {
                makeupSingleCheckAdapterMM.notifyDataSetChanged();
            }
        }
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideAnimateElement(int i10, List<Completable> list, int i11) {
        Handler handler;
        super.provideAnimateElement(i10, list, i11);
        if (((i11 & 512) != 512 && (i11 & 256) != 256) || (handler = this.f13565t) == null || this.f13566u == null) {
            return;
        }
        handler.removeCallbacksAndMessages(null);
        if (C3290b.U()) {
            this.f13566u.post(new RunnableC0532a0(this, 17));
        } else {
            this.f13566u.post(new A3.F(this, 18));
        }
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideRotateItem(List<View> list, int i10) {
        super.provideRotateItem(list, i10);
        if (this.f13557l != null) {
            for (int i11 = 0; i11 < this.f13557l.getChildCount(); i11++) {
                list.add(this.f13557l.getChildAt(i11).findViewById(R.id.container_wrapper));
            }
        }
        MakeupSingleCheckAdapterMM.BeautyItemPadding beautyItemPadding = this.f13568x;
        if (beautyItemPadding != null) {
            beautyItemPadding.setDegree(i10);
        }
        MakeupSingleCheckAdapterMM makeupSingleCheckAdapterMM = this.f13549a;
        if (makeupSingleCheckAdapterMM != null) {
            makeupSingleCheckAdapterMM.setRotation(i10);
            this.f13549a.notifyDataSetChanged();
        }
        BeautyExtraDoubleCheckAdapter beautyExtraDoubleCheckAdapter = this.f13558m;
        if (beautyExtraDoubleCheckAdapter == null) {
            return;
        }
        beautyExtraDoubleCheckAdapter.f13592g = i10;
        int iFindFirstVisibleItemPosition = this.f13560o.findFirstVisibleItemPosition();
        int iFindLastVisibleItemPosition = this.f13560o.findLastVisibleItemPosition();
        for (int i12 = 0; i12 < iFindFirstVisibleItemPosition; i12++) {
            this.f13558m.notifyItemChanged(i12);
        }
        while (true) {
            iFindLastVisibleItemPosition++;
            if (iFindLastVisibleItemPosition >= this.f13558m.f13590c.size()) {
                return;
            } else {
                this.f13558m.notifyItemChanged(iFindLastVisibleItemPosition);
            }
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportExtraBeautyPanel", type = 2)
    public void ri(String str) {
    }

    @Override // com.android.camera.fragment.BasePanelFragment
    public final void showSlideMaskView(boolean z4) {
        if (z4) {
            G0.impl().ifPresent(new H0(this, 13));
        } else {
            G0.impl().ifPresent(new com.android.camera.fragment.s(1, (byte) 0));
        }
    }

    public final boolean si(int i10, CenterLayoutManager centerLayoutManager, RecyclerView recyclerView) {
        if (!this.f13564s) {
            return false;
        }
        if (((i10 == centerLayoutManager.findFirstVisibleItemPosition() || i10 == centerLayoutManager.findFirstCompletelyVisibleItemPosition()) ? Math.max(0, i10 - 1) : (i10 == centerLayoutManager.findLastVisibleItemPosition() || i10 == centerLayoutManager.findLastCompletelyVisibleItemPosition()) ? Math.min(i10 + 1, centerLayoutManager.getItemCount() - 1) : i10) == i10) {
            return false;
        }
        centerLayoutManager.a(recyclerView, i10);
        return true;
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void ti() {
        this.f13554i = this.f13551f;
        this.f13549a.setSelectedPosition(1);
        InterfaceC1092r0.impl().ifPresent(new N0(this, 19));
        MakeupSingleCheckAdapterMM makeupSingleCheckAdapterMM = this.f13549a;
        if (makeupSingleCheckAdapterMM != null) {
            makeupSingleCheckAdapterMM.notifyDataSetChanged();
        }
        this.f13551f = 1;
        this.f13554i = 0;
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void ui() {
        List<com.android.camera.data.data.w> list;
        this.f13554i = this.f13551f;
        this.f13549a.setSelectedPosition(0);
        InterfaceC1092r0 interfaceC1092r0A = InterfaceC1092r0.a();
        if (interfaceC1092r0A != null && (list = this.f13550c) != null && this.f13551f < list.size() && this.f13551f >= 0) {
            interfaceC1092r0A.z1(this.f13550c.get(this.f13551f).b, ah(), "NONE", true);
        }
        MakeupSingleCheckAdapterMM makeupSingleCheckAdapterMM = this.f13549a;
        if (makeupSingleCheckAdapterMM != null) {
            makeupSingleCheckAdapterMM.notifyDataSetChanged();
        }
        this.f13551f = 1;
        this.f13554i = 0;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateLayout4GalleryMode(View view, @Nullable Bundle bundle) {
        this.f13566u.removeItemDecoration(this.f13568x);
        zh();
        this.f13566u.setAdapter(this.f13549a);
        this.f13567w.setOrientation(0);
        this.f13567w.setReverseLayout(false);
        this.f13566u.setLayoutManager(this.f13567w);
        ViewGroup.LayoutParams layoutParams = this.f13566u.getLayoutParams();
        layoutParams.height = -2;
        layoutParams.width = -2;
        this.f13566u.setLayoutParams(layoutParams);
        MakeupSingleCheckAdapterMM.BeautyItemPadding beautyItemPadding = new MakeupSingleCheckAdapterMM.BeautyItemPadding(getContext(), 0);
        this.f13568x = beautyItemPadding;
        this.f13566u.addItemDecoration(beautyItemPadding);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateLayout4LaptopMode(View view, @Nullable Bundle bundle) {
        this.f13566u.removeItemDecoration(this.f13568x);
        zh();
        this.f13566u.setAdapter(this.f13549a);
        this.f13567w.setOrientation(0);
        this.f13567w.setReverseLayout(false);
        this.f13566u.setLayoutManager(this.f13567w);
        ViewGroup.LayoutParams layoutParams = this.f13566u.getLayoutParams();
        layoutParams.height = -2;
        layoutParams.width = -2;
        this.f13566u.setLayoutParams(layoutParams);
        MakeupSingleCheckAdapterMM.BeautyItemPadding beautyItemPadding = new MakeupSingleCheckAdapterMM.BeautyItemPadding(getContext(), 0);
        this.f13568x = beautyItemPadding;
        this.f13566u.addItemDecoration(beautyItemPadding);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateView4Pad(View view, @Nullable Bundle bundle) {
        this.f13566u.removeItemDecoration(this.f13568x);
        zh();
        this.f13566u.setAdapter(this.f13549a);
        this.f13567w.setOrientation(1);
        this.f13567w.setReverseLayout(true);
        this.f13566u.setLayoutManager(this.f13567w);
        ViewGroup.LayoutParams layoutParams = this.f13566u.getLayoutParams();
        layoutParams.height = -2;
        layoutParams.width = getResources().getDimensionPixelSize(R.dimen.cc1);
        this.f13566u.setLayoutParams(layoutParams);
        MakeupSingleCheckAdapterMM.BeautyItemPadding beautyItemPadding = new MakeupSingleCheckAdapterMM.BeautyItemPadding(getContext(), 0);
        this.f13568x = beautyItemPadding;
        this.f13566u.addItemDecoration(beautyItemPadding);
    }

    public final void vi() {
        MakeupSingleCheckAdapterMM makeupSingleCheckAdapterMM = this.f13549a;
        if (makeupSingleCheckAdapterMM != null) {
            makeupSingleCheckAdapterMM.setSelectedPosition(this.f13552g);
        }
        InterfaceC1092r0 interfaceC1092r0A = InterfaceC1092r0.a();
        if (interfaceC1092r0A != null) {
            List<com.android.camera.data.data.w> list = this.f13550c;
            int i10 = this.e;
            if (list != null) {
                int size = list.size();
                if (i10 >= 0 && i10 < size) {
                    interfaceC1092r0A.z1(this.f13550c.get(this.e).b, ah(), this.f13550c.get(this.e).f12825c, true);
                }
            }
        }
        int i11 = this.f13554i;
        int i12 = this.f13551f;
        if (i11 != i12) {
            notifyItemChanged(i11, i12);
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportMakeups2", type = 2)
    public final void wi(String str) {
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.bca);
        if (!C3294f.v()) {
            dimensionPixelSize -= C3294f.i();
        }
        b4.b(getActivity(), dimensionPixelSize - (getResources().getDimensionPixelSize(R.dimen.bc_) / 2), str);
    }

    public abstract void yh();

    public final void zh() {
        this.f13549a = null;
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f13550c);
        arrayList.add(0, new com.android.camera.data.data.w());
        arrayList.add(new com.android.camera.data.data.w());
        FragmentActivity activity = getActivity();
        ArrayList arrayList2 = this.d;
        MakeupSingleCheckAdapterMM makeupSingleCheckAdapterMM = new MakeupSingleCheckAdapterMM(activity, arrayList2, arrayList, this.f13552g, this.f13553h, arrayList2.size() - this.f13550c.size());
        this.f13549a = makeupSingleCheckAdapterMM;
        makeupSingleCheckAdapterMM.setScrollListener(this.f13566u);
        makeupSingleCheckAdapterMM.setFunctionClickListener(this);
        this.f13549a.setRotation(getDegree());
        MakeupSingleCheckAdapterMM.BeautyItemPadding beautyItemPadding = this.f13568x;
        if (beautyItemPadding != null) {
            beautyItemPadding.setDegree(getDegree());
        }
        this.b = Fh();
        this.f13549a.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.android.camera.fragment.beauty.b
            /* JADX WARN: Removed duplicated region for block: B:51:0x0179  */
            @Override // android.widget.AdapterView.OnItemClickListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
                BaseBeautyMakeupFragment baseBeautyMakeupFragment = this.f13689a;
                baseBeautyMakeupFragment.getClass();
                boolean z4 = (view.getTag() == null || !(view.getTag() instanceof com.android.camera.data.data.w)) ? false : ((com.android.camera.data.data.w) view.getTag()).f12827g;
                if (!z4) {
                    baseBeautyMakeupFragment.f13554i = baseBeautyMakeupFragment.f13551f;
                    baseBeautyMakeupFragment.e = i10 - baseBeautyMakeupFragment.f13552g;
                    baseBeautyMakeupFragment.f13551f = i10;
                }
                if (i10 >= baseBeautyMakeupFragment.f13552g && i10 <= baseBeautyMakeupFragment.f13553h) {
                    if (!z4) {
                        baseBeautyMakeupFragment.Yf(true);
                    }
                    AdapterView.OnItemClickListener onItemClickListener = baseBeautyMakeupFragment.b;
                    if (onItemClickListener != null) {
                        onItemClickListener.onItemClick(adapterView, view, baseBeautyMakeupFragment.e, j10);
                    }
                }
                if (C0628t2.f402f.d) {
                    baseBeautyMakeupFragment.notifyItemChanged(baseBeautyMakeupFragment.f13554i, baseBeautyMakeupFragment.f13551f);
                }
                if (i10 >= 0 && i10 < baseBeautyMakeupFragment.d.size() && ((com.android.camera.data.data.w) baseBeautyMakeupFragment.d.get(i10)).d) {
                    View view2 = baseBeautyMakeupFragment.getView();
                    String str = ((com.android.camera.data.data.w) baseBeautyMakeupFragment.d.get(i10)).f12825c;
                    if (baseBeautyMakeupFragment.f13557l == null) {
                        List<com.android.camera.data.data.w> listEg = baseBeautyMakeupFragment.Eg(str);
                        baseBeautyMakeupFragment.f13559n = listEg;
                        if (listEg != null) {
                            CenterLayoutManager centerLayoutManager = new CenterLayoutManager(baseBeautyMakeupFragment.getActivity());
                            baseBeautyMakeupFragment.f13560o = centerLayoutManager;
                            centerLayoutManager.setOrientation(0);
                            baseBeautyMakeupFragment.f13560o.f13633a = true;
                            baseBeautyMakeupFragment.f13563r = baseBeautyMakeupFragment.getResources().getDisplayMetrics().widthPixels;
                            int size = baseBeautyMakeupFragment.f13559n.size();
                            if (size != 0) {
                                int dimensionPixelSize = baseBeautyMakeupFragment.getResources().getDimensionPixelSize(R.dimen.bcn);
                                int integer = (int) ((r0 - dimensionPixelSize) / (baseBeautyMakeupFragment.getResources().getInteger(R.integer.e2z) + 0.5f));
                                int i11 = dimensionPixelSize * 2;
                                int iMax = Math.max((baseBeautyMakeupFragment.f13563r - i11) / size, integer);
                                if (iMax == integer) {
                                    baseBeautyMakeupFragment.f13564s = true;
                                } else {
                                    baseBeautyMakeupFragment.f13564s = false;
                                    iMax = (baseBeautyMakeupFragment.f13563r - i11) / size;
                                }
                                baseBeautyMakeupFragment.f13562q = iMax;
                            }
                            if (!baseBeautyMakeupFragment.f13564s) {
                                baseBeautyMakeupFragment.f13560o.f13633a = false;
                            }
                            RecyclerView recyclerView = (RecyclerView) view2.findViewById(R.id.makeup_extra_item_list);
                            baseBeautyMakeupFragment.f13557l = recyclerView;
                            recyclerView.setLayoutManager(baseBeautyMakeupFragment.f13560o);
                            baseBeautyMakeupFragment.f13557l.setFocusable(false);
                            FragmentActivity activity2 = baseBeautyMakeupFragment.getActivity();
                            List<com.android.camera.data.data.w> list = baseBeautyMakeupFragment.f13559n;
                            BeautyExtraDoubleCheckAdapter beautyExtraDoubleCheckAdapter = new BeautyExtraDoubleCheckAdapter();
                            beautyExtraDoubleCheckAdapter.f13589a = 0;
                            beautyExtraDoubleCheckAdapter.b = 0;
                            beautyExtraDoubleCheckAdapter.d = activity2;
                            beautyExtraDoubleCheckAdapter.f13590c = list;
                            baseBeautyMakeupFragment.f13558m = beautyExtraDoubleCheckAdapter;
                            beautyExtraDoubleCheckAdapter.e = new C1485d(baseBeautyMakeupFragment);
                            baseBeautyMakeupFragment.f13557l.setAdapter(beautyExtraDoubleCheckAdapter);
                            baseBeautyMakeupFragment.f13557l.addItemDecoration(new EffectItemAdapter.EffectItemPadding(baseBeautyMakeupFragment.getContext(), 0));
                            DefaultItemAnimator defaultItemAnimator = new DefaultItemAnimator();
                            defaultItemAnimator.setChangeDuration(150L);
                            defaultItemAnimator.setMoveDuration(150L);
                            defaultItemAnimator.setAddDuration(150L);
                            baseBeautyMakeupFragment.f13557l.setItemAnimator(defaultItemAnimator);
                            if (baseBeautyMakeupFragment.f13558m != null && baseBeautyMakeupFragment.f13559n != null) {
                                baseBeautyMakeupFragment.ri(str);
                                baseBeautyMakeupFragment.f13560o.scrollToPositionWithOffset(baseBeautyMakeupFragment.f13561p, (baseBeautyMakeupFragment.f13563r / 2) - (baseBeautyMakeupFragment.f13562q / 2));
                                BeautyExtraDoubleCheckAdapter beautyExtraDoubleCheckAdapter2 = baseBeautyMakeupFragment.f13558m;
                                beautyExtraDoubleCheckAdapter2.f13589a = baseBeautyMakeupFragment.f13561p;
                                beautyExtraDoubleCheckAdapter2.f13592g = baseBeautyMakeupFragment.getDegree();
                                baseBeautyMakeupFragment.f13558m.notifyDataSetChanged();
                                if (baseBeautyMakeupFragment.f13566u.getVisibility() == 0) {
                                    baseBeautyMakeupFragment.f13566u.setVisibility(8);
                                }
                                M.i.c(baseBeautyMakeupFragment.f13557l, 1, 200, 0);
                            }
                        }
                    } else if (baseBeautyMakeupFragment.f13558m != null) {
                        baseBeautyMakeupFragment.ri(str);
                        baseBeautyMakeupFragment.f13560o.scrollToPositionWithOffset(baseBeautyMakeupFragment.f13561p, (baseBeautyMakeupFragment.f13563r / 2) - (baseBeautyMakeupFragment.f13562q / 2));
                        BeautyExtraDoubleCheckAdapter beautyExtraDoubleCheckAdapter22 = baseBeautyMakeupFragment.f13558m;
                        beautyExtraDoubleCheckAdapter22.f13589a = baseBeautyMakeupFragment.f13561p;
                        beautyExtraDoubleCheckAdapter22.f13592g = baseBeautyMakeupFragment.getDegree();
                        baseBeautyMakeupFragment.f13558m.notifyDataSetChanged();
                        if (baseBeautyMakeupFragment.f13566u.getVisibility() == 0) {
                        }
                        M.i.c(baseBeautyMakeupFragment.f13557l, 1, 200, 0);
                    }
                }
                e1.impl().ifPresent(new com.android.camera.features.mode.capture.p(3));
            }
        });
        this.f13549a.setSelectedPosition(this.f13551f);
    }
}
