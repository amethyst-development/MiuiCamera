package com.android.camera.fragment.beauty;

import A.C0542c0;
import A.C0594m2;
import A.C0628t2;
import A.E2;
import A.H2;
import A.O1;
import A.W2;
import A.X;
import A.b4;
import A3.B2;
import A3.C0670c1;
import A3.C0690h1;
import A3.C0722r0;
import A3.C2;
import S3.g;
import V3.InterfaceC1078k;
import V3.InterfaceC1092r0;
import V3.e1;
import Xb.C1116f;
import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Html;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.URLSpan;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.R;
import com.android.camera.fragment.DefaultItemAnimator;
import com.android.camera.fragment.dialog.RotatableDialogFragment;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import com.android.camera.ui.CombineSlideView;
import com.android.camera2.compat.theme.MiThemeCompat;
import com.android.camera2.compat.theme.custom.mm.beauty.MakeupSelectViewMM;
import com.android.camera2.compat.theme.custom.mm.beauty.MakeupSingleCheckAdapterMM;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import f0.d0;
import io.reactivex.Completable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Consumer;
import miuix.animation.ITouchStyle;
import miuix.animation.listener.TransitionListener;
import s0.C3290b;
import s0.C3294f;
import s5.C3316a;
import v4.C3483a;
import v4.C3484b;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public class BeautyJsonParamsFragment extends BaseBeautyFragment implements MakeupSelectViewMM.onBeautyChangeListener, MakeupSingleCheckAdapterMM.onFunctionClickListener, InterfaceC1078k, View.OnClickListener {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final String[] f13598b0 = {"pref_beautify_whiten_ratio_key", "pref_beautify_solid_ratio_key", "pref_beautify_makeup_ratio_key"};

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public Handler f13599V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public MakeupSelectViewMM f13600W;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public LinearLayoutManagerWrapper f13601Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public MakeupSingleCheckAdapterMM.BeautyItemPadding f13602Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public boolean f13603a0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f13604k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public K5.a f13605l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public MakeupSingleCheckAdapterMM f13606m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public C1490i f13607n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public List<com.android.camera.data.data.w> f13608o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ArrayList f13609p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f13610q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f13611r = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f13612s = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f13613t = 0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f13614u = -1;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f13615w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f13616x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f13617y;

    public class a implements ViewTreeObserver.OnGlobalLayoutListener {
        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        @JacocoIgnore(ignore = false, key = "isPadOrFoldingPhone", type = 0)
        public final void onGlobalLayout() {
            BeautyJsonParamsFragment beautyJsonParamsFragment = BeautyJsonParamsFragment.this;
            beautyJsonParamsFragment.f13600W.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            if (C3290b.Z()) {
                beautyJsonParamsFragment.f13617y = -beautyJsonParamsFragment.getContext().getResources().getDimensionPixelSize(R.dimen.bbt);
                if (beautyJsonParamsFragment.getDegree() == 270 || beautyJsonParamsFragment.getDegree() == 90) {
                    beautyJsonParamsFragment.f13601Y.scrollToPositionWithOffset(0, beautyJsonParamsFragment.f13617y);
                }
            }
        }
    }

    public class b implements C3316a.b {
        public b() {
        }

        @Override // s5.C3316a.b
        public final void a(View view) {
            d0 d0Var = BeautyJsonParamsFragment.this.f13543c;
            d dVar = new d();
            dVar.f13620a = new WeakReference<>(d0Var);
            M.i.f(view, dVar);
        }
    }

    public class c implements C3316a.b {
        @Override // s5.C3316a.b
        public final void a(View view) {
            M.i.f(view, null);
        }
    }

    public static class d extends TransitionListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public WeakReference<d0> f13620a;
        public boolean b;

        @Override // miuix.animation.listener.TransitionListener
        public final void onBegin(Object obj) {
            d0 d0Var = this.f13620a.get();
            if (d0Var == null) {
                return;
            }
            if (this.b) {
                this.b = false;
                Log.d("BeautyTransitionListene", "clickingQuickly：handleTouchTint is canceled ", new Object[0]);
                return;
            }
            if (obj == ITouchStyle.TouchType.DOWN) {
                d0Var.f21812l0 = true;
                Ib.i iVar = new Ib.i();
                iVar.f3746a = "key_beauty_click";
                Ib.g gVar = new Ib.g();
                gVar.f3742a = new LinkedHashMap();
                gVar.b = new LinkedHashMap();
                gVar.e = new LinkedHashMap();
                iVar.b = gVar;
                iVar.a(new x4.b("attr_compare_button", null, "click"));
                iVar.d();
            } else {
                d0Var.f21812l0 = false;
            }
            Log.d("BeautyTransitionListene", C0594m2.e(obj, "handleTouchTint onBegin:"), new Object[0]);
            F.b(false);
        }

        @Override // miuix.animation.listener.TransitionListener
        public final void onCancel(Object obj) {
            d0 d0Var = this.f13620a.get();
            if (d0Var == null) {
                return;
            }
            Log.d("BeautyTransitionListene", C0594m2.e(obj, "handleTouchTint onCancel:"), new Object[0]);
            d0Var.f21812l0 = false;
            F.b(false);
            this.b = true;
        }
    }

    public BeautyJsonParamsFragment(String str) {
        this.f13604k = str;
    }

    public static /* synthetic */ void si(BeautyJsonParamsFragment beautyJsonParamsFragment, boolean z4, com.android.camera.data.data.w wVar) {
        beautyJsonParamsFragment.getClass();
        if (!Arrays.asList(f13598b0).contains(wVar.f12825c)) {
            wVar.f12827g = false;
            return;
        }
        if (!z4) {
            wVar.f12827g = false;
            return;
        }
        Log.d(beautyJsonParamsFragment.TAG, "disable mutex item :" + wVar.f12825c, new Object[0]);
        wVar.f12827g = true;
    }

    public static /* synthetic */ void ti(BeautyJsonParamsFragment beautyJsonParamsFragment, com.android.camera.data.data.w wVar) {
        Log.d(beautyJsonParamsFragment.TAG, "restoreBeautyMutexItem:" + wVar.f12825c, new Object[0]);
        wVar.f12827g = false;
    }

    public static void ui(BeautyJsonParamsFragment beautyJsonParamsFragment) {
        beautyJsonParamsFragment.getClass();
        Ib.i iVar = new Ib.i();
        iVar.f3746a = "key_beauty_click";
        Ib.g gVar = new Ib.g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        LinkedHashMap linkedHashMap = C3484b.f29088a;
        iVar.a(new x4.b("attr_click_false", String.valueOf(false), "click"));
        iVar.d();
        LogU.i(beautyJsonParamsFragment.TAG, "showResetConfirm onClick negative");
    }

    public String Ai() {
        return ((d0) Z.a.i().v(d0.class)).f21791Z ? com.android.camera.data.data.j.n() : this.f13604k;
    }

    @Override // V3.InterfaceC1078k
    @JacocoIgnore(ignore = false, key = "isTopTextureBeautyMode", type = 0)
    @SuppressLint({"NotifyDataSetChanged"})
    public final void Bf() {
        if (isVisible()) {
            this.f13606m.notifyDataSetChanged();
            S5.a aVar = this.f13545g;
            com.android.camera.data.data.j.e();
            aVar.getClass();
            this.d.d(this.f13545g, true, false);
            mi();
        }
    }

    public String Bi() {
        return Ai();
    }

    public final void Ci() {
        if (this.f13608o == null) {
            this.f13608o = c5(Bi(), true);
        }
        Di();
        if (this.f13609p == null) {
            ArrayList arrayList = new ArrayList();
            this.f13609p = arrayList;
            this.f13612s = 0;
            int i10 = this.f13615w;
            if (i10 != -1) {
                com.android.camera.data.data.w wVar = new com.android.camera.data.data.w(-1, -1, (String) null);
                if (i10 == 1) {
                    wVar.f12824a = R.drawable.ic_vector_beauty_reset;
                    wVar.b = R.string.f3o;
                    wVar.f12825c = "RESET";
                } else if (i10 == 3) {
                    wVar.f12824a = MiThemeCompat.getImpl().getOperationPopUpNewStyle().getBeautyNeDrawable();
                    wVar.b = R.string.f3c;
                    wVar.f12825c = "NONE";
                }
                arrayList.add(wVar);
            }
            int i11 = this.f13616x;
            if (i11 != -1) {
                ArrayList arrayList2 = this.f13609p;
                com.android.camera.data.data.w wVar2 = new com.android.camera.data.data.w(-1, -1, (String) null);
                if (i11 == 1) {
                    wVar2.f12824a = R.drawable.ic_vector_beauty_reset;
                    wVar2.b = R.string.f3o;
                    wVar2.f12825c = "RESET";
                } else if (i11 == 4) {
                    wVar2.f12824a = MiThemeCompat.getImpl().getOperationPopUpNewStyle().getBeautyAIDrawable();
                    wVar2.b = R.string.f1y;
                    wVar2.f12825c = "AI_BEAUTY";
                }
                arrayList2.add(wVar2);
            }
            Iterator<com.android.camera.data.data.w> it = this.f13608o.iterator();
            while (it.hasNext()) {
                this.f13609p.add(it.next());
            }
            this.f13613t = (this.f13608o.size() + this.f13612s) - 1;
            Log.d(this.TAG, C0594m2.i(this.f13609p, new StringBuilder("mAugmentItemList size == ")), new Object[0]);
            this.f13612s = 1;
            this.f13611r = 1;
            this.f13613t = this.f13608o.size();
        }
    }

    public void Di() {
        this.f13615w = 3;
        this.f13616x = -1;
        if (((d0) Z.a.i().v(d0.class)).f21794b0) {
            this.f13616x = 4;
        }
    }

    @Override // com.android.camera.fragment.beauty.BaseBeautyFragment
    public final void Eg() {
        this.mCombineSlideView.i(5, this.f13543c.f21793a0);
        this.mCombineSlideView.i(4, this.f13543c.f21794b0 ? true ^ com.android.camera.data.data.j.A() : true);
    }

    public final void Ei() {
        this.f13606m = null;
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f13608o);
        arrayList.add(0, new com.android.camera.data.data.w());
        arrayList.add(new com.android.camera.data.data.w());
        FragmentActivity activity = getActivity();
        ArrayList arrayList2 = this.f13609p;
        MakeupSingleCheckAdapterMM makeupSingleCheckAdapterMM = new MakeupSingleCheckAdapterMM(activity, arrayList2, arrayList, this.f13612s, this.f13613t, arrayList2.size() - this.f13608o.size());
        this.f13606m = makeupSingleCheckAdapterMM;
        makeupSingleCheckAdapterMM.setScrollListener(this.f13600W);
        this.f13606m.setTextCount(getHeight() == getTwoLinesHeight() ? 2 : 1);
        this.f13606m.setFunctionClickListener(this);
        this.f13606m.setRotation(getDegree());
        MakeupSingleCheckAdapterMM.BeautyItemPadding beautyItemPadding = this.f13602Z;
        if (beautyItemPadding != null) {
            beautyItemPadding.setDegree(getDegree());
        }
        this.f13607n = new C1490i(this);
        this.f13606m.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.android.camera.fragment.beauty.h
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
                BeautyJsonParamsFragment beautyJsonParamsFragment = this.f13695a;
                beautyJsonParamsFragment.getClass();
                boolean z4 = view.getTag() instanceof com.android.camera.data.data.w ? ((com.android.camera.data.data.w) view.getTag()).f12827g : false;
                if (!z4) {
                    beautyJsonParamsFragment.f13614u = beautyJsonParamsFragment.f13611r;
                    beautyJsonParamsFragment.f13610q = i10 - beautyJsonParamsFragment.f13612s;
                    beautyJsonParamsFragment.f13611r = i10;
                }
                if (i10 >= beautyJsonParamsFragment.f13612s && i10 <= beautyJsonParamsFragment.f13613t) {
                    if (!z4) {
                        beautyJsonParamsFragment.yi(true);
                    }
                    C1490i c1490i = beautyJsonParamsFragment.f13607n;
                    if (c1490i != null) {
                        c1490i.onItemClick(adapterView, view, i10, j10);
                    }
                }
                if (C0628t2.f402f.d) {
                    beautyJsonParamsFragment.Hi(beautyJsonParamsFragment.f13614u, beautyJsonParamsFragment.f13611r);
                }
                e1.impl().ifPresent(new com.android.camera.features.mode.capture.i(4));
            }
        });
        this.f13606m.setSelectedPosition(this.f13611r);
    }

    public final boolean Fi() {
        return Arrays.asList(B.f13531p).contains(((b0.P) Z.a.a().v(b0.P.class)).getComponentValue(this.mCurrentMode));
    }

    @Override // com.android.camera.fragment.beauty.InterfaceC1498q
    @JacocoForceIgnore
    public String G3() {
        return Ai();
    }

    public final boolean Gi() {
        return !TextUtils.equals(SessionDescription.SUPPORTED_SDP_VERSION, ((b0.P) Z.a.a().v(b0.P.class)).getComponentValue(this.mCurrentMode));
    }

    public final void Hi(int i10, int i11) {
        ArrayList arrayList;
        ArrayList arrayList2;
        if (i10 > -1) {
            if (C0628t2.f402f.d && (arrayList2 = this.f13609p) != null) {
                int i12 = ((com.android.camera.data.data.w) arrayList2.get(i10)).b;
                RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = this.f13600W.findViewHolderForAdapterPosition(i10);
                if (viewHolderFindViewHolderForAdapterPosition != null) {
                    View view = viewHolderFindViewHolderForAdapterPosition.itemView;
                    if (i12 <= 0) {
                        i12 = R.string.fow;
                    }
                    view.setContentDescription(getString(i12));
                }
            }
            this.f13606m.notifyItemChanged(i10, new Object());
        }
        if (i11 > -1) {
            if (C0628t2.f402f.d && (arrayList = this.f13609p) != null) {
                int i13 = ((com.android.camera.data.data.w) arrayList.get(i11)).b;
                RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition2 = this.f13600W.findViewHolderForAdapterPosition(i11);
                if (viewHolderFindViewHolderForAdapterPosition2 != null && isAdded()) {
                    this.f13606m.setAccessible(viewHolderFindViewHolderForAdapterPosition2.itemView, i13, true);
                }
            }
            this.f13606m.notifyItemChanged(i11, new Object());
        }
    }

    public void Ii() {
        if (Fi()) {
            xi(null, this.f13611r, getContext().getString(zi()));
        }
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void Ji(boolean z4) {
        if (z4) {
            ch();
        }
        this.f13614u = this.f13611r;
        this.f13606m.setSelectedPosition(0);
        z1(R.string.f1y, Bi(), "AI_BEAUTY", true);
        MakeupSingleCheckAdapterMM makeupSingleCheckAdapterMM = this.f13606m;
        if (makeupSingleCheckAdapterMM != null) {
            makeupSingleCheckAdapterMM.notifyDataSetChanged();
        }
        this.f13611r = 1;
        this.f13614u = 0;
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void Ki() {
        this.f13614u = this.f13611r;
        if (this.f13616x != -1) {
            this.f13611r = 1;
        } else {
            this.f13611r = this.f13606m.getSelectedItem();
        }
        this.f13606m.setSelectedPosition(0);
        z1(((com.android.camera.data.data.w) this.f13609p.get(0)).b, Bi(), "NONE", true);
        MakeupSingleCheckAdapterMM makeupSingleCheckAdapterMM = this.f13606m;
        if (makeupSingleCheckAdapterMM != null) {
            makeupSingleCheckAdapterMM.notifyDataSetChanged();
        }
        this.f13614u = 0;
    }

    @Override // com.android.camera.fragment.beauty.InterfaceC1498q
    @JacocoIgnore(ignore = false, key = "isSupportMakeups2", type = 2)
    public boolean L2() {
        return false;
    }

    public final void Li() {
        int i10 = this.f13610q;
        if (i10 < 0 || i10 >= this.f13608o.size()) {
            Log.e(this.TAG, C0542c0.k(new StringBuilder("select invalid "), " item", this.f13610q), new Object[0]);
            return;
        }
        this.f13606m.setSelectedPosition(this.f13611r);
        z1(this.f13608o.get(this.f13610q).b, Bi(), this.f13608o.get(this.f13610q).f12825c, true);
        int i11 = this.f13614u;
        int i12 = this.f13611r;
        if (i11 != i12) {
            Hi(i11, i12);
        }
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void Mi(boolean z4, boolean z7) {
        if (((d0) Z.a.i().v(d0.class)).f21794b0) {
            if (!z4 && z7) {
                com.android.camera.data.data.j.k0(-1);
                ((d0) Z.a.i().v(d0.class)).Q(this.f13604k);
                InterfaceC1092r0 interfaceC1092r0A = InterfaceC1092r0.a();
                if (interfaceC1092r0A != null) {
                    interfaceC1092r0A.xe(true);
                }
                InterfaceC1092r0.impl().ifPresent(new a2.e(9));
                Li();
            }
            com.android.camera.data.data.j.l0(z4);
            F.d();
            MakeupSingleCheckAdapterMM makeupSingleCheckAdapterMM = this.f13606m;
            if (makeupSingleCheckAdapterMM != null) {
                makeupSingleCheckAdapterMM.notifyDataSetChanged();
            }
            int iD = com.android.camera.data.data.j.d();
            if (z7 && z4 && iD != -1) {
                V3.B.impl().ifPresent(new E2.j(iD, 4));
            }
        }
    }

    @JacocoIgnore(ignore = false, key = "isFlipPhone", type = 0)
    public final void Ni() {
        int childCount = this.f13600W.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = this.f13600W.getChildAt(i10);
            RecyclerView.ViewHolder childViewHolder = this.f13600W.getChildViewHolder(childAt);
            int childAdapterPosition = this.f13600W.getChildAdapterPosition(childAt);
            if (childViewHolder instanceof MakeupSingleCheckAdapterMM.SingleCheckSideViewHolderMM) {
                ((MakeupSingleCheckAdapterMM.SingleCheckSideViewHolderMM) childViewHolder).updateItemView(childViewHolder.itemView, childAdapterPosition);
            } else if (childViewHolder instanceof MakeupSingleCheckAdapterMM.SingleCheckViewHolderMM) {
                ((MakeupSingleCheckAdapterMM.SingleCheckViewHolderMM) childViewHolder).updateItemView(childViewHolder.itemView, childAdapterPosition);
            }
        }
    }

    @Override // V3.InterfaceC1078k
    public final void Od(boolean z4) {
        Mi(z4, true);
    }

    @Override // com.android.camera.fragment.beauty.BaseBeautyFragment
    public final boolean ah() {
        return true;
    }

    @Override // V3.InterfaceC1078k
    @SuppressLint({"NotifyDataSetChanged"})
    public final void ch() {
        CombineSlideView combineSlideView;
        InterfaceC1092r0.impl().ifPresent(new V1.v(13));
        h2(2);
        if (this.f13611r != 1) {
            z1(this.f13608o.get(this.f13610q).b, Bi(), this.f13608o.get(this.f13610q).f12825c, true);
        }
        MakeupSingleCheckAdapterMM makeupSingleCheckAdapterMM = this.f13606m;
        if (makeupSingleCheckAdapterMM != null) {
            makeupSingleCheckAdapterMM.notifyDataSetChanged();
            if (com.android.camera.data.data.j.A() && (combineSlideView = this.mCombineSlideView) != null && combineSlideView.getVisibility() == 0) {
                this.mCombineSlideView.k(this.mSlidingAdapter.mapValueToPosition(String.valueOf(com.android.camera.data.data.h.q(String.valueOf(this.f13608o.get(this.f13611r - 1).f12825c), this.f13543c.f21803h))), true);
            }
        }
    }

    @Override // com.android.camera2.compat.theme.custom.mm.beauty.MakeupSelectViewMM.onBeautyChangeListener
    public final void closeExtraNoneBeauty() {
        yi(true);
    }

    @Override // V3.InterfaceC1078k
    public final void d0() {
        int i10 = 2;
        boolean z4 = true;
        if (!V3.B.impl().isPresent()) {
            Log.d(this.TAG, "ignore onBeautyNoneClick, restart mode not completed!", new Object[0]);
            return;
        }
        LogU.i(this.TAG, "onBeautyNoneClick");
        InterfaceC1092r0 interfaceC1092r0A = InterfaceC1092r0.a();
        if (com.android.camera.data.data.j.N()) {
            com.android.camera.data.data.j.n0(false);
            Li();
            interfaceC1092r0A.h2(1);
        } else {
            com.android.camera.data.data.j.n0(true);
            Ki();
            interfaceC1092r0A.h2(3);
            if (((d0) Z.a.i().v(d0.class)).f21794b0) {
                F.d();
            }
        }
        if (((d0) Z.a.i().v(d0.class)).f21818q) {
            com.android.camera.data.data.j.C0(!com.android.camera.data.data.j.N());
        }
        com.android.camera.data.data.j.D0(!com.android.camera.data.data.j.N());
        F.b(false);
        Ib.i iVar = new Ib.i();
        iVar.f3746a = "key_beauty_click";
        Ib.g gVar = new Ib.g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        iVar.a(new x4.b("attr_beauty_none", null, "click"));
        iVar.d();
        String str = this.f13604k;
        str.getClass();
        switch (str) {
            case "FrontFoldedRecordVideo":
            case "FrontShortVideo":
            case "FrontRecordVideo":
            case "RearRecordVideo":
            case "RearShortVideo":
                V3.B.impl().ifPresent(new C0722r0(z4, i10));
                break;
        }
        if (((d0) Z.a.i().v(d0.class)).f21794b0) {
            F.d();
        }
    }

    @Override // com.android.camera.fragment.beauty.BaseSlideViewPagerFragment
    @Nullable
    public final C3316a[] getButtons() {
        int buttonsBg = MiThemeCompat.getImpl().getOperationPopUpNewStyle().getButtonsBg();
        ArrayList arrayList = new ArrayList();
        C3316a.C0399a c0399a = new C3316a.C0399a(5);
        c0399a.f28250f = false;
        c0399a.e = false;
        c0399a.f28256l = buttonsBg;
        c0399a.f28253i = 2;
        c0399a.f28254j = MiThemeCompat.getImpl().getOperationSeekbar().getSeekbarButtonId(5);
        c0399a.f28251g = false;
        c0399a.f28259o = getResources().getDimensionPixelSize(R.dimen.dk1);
        Y.a aVar = Y.a.f10219f;
        c0399a.f28257m = aVar.h();
        r rVar = this.d;
        c0399a.d = rVar == null || rVar.m();
        c0399a.f28249c = R.string.eq7;
        c0399a.f28252h = getDegree();
        c0399a.f28258n = new b();
        c0399a.f28248a = this;
        arrayList.add(new C3316a(c0399a));
        C3316a.C0399a c0399a2 = new C3316a.C0399a(4);
        c0399a2.f28250f = false;
        c0399a2.e = false;
        c0399a2.f28256l = buttonsBg;
        c0399a2.f28253i = 1;
        c0399a2.f28254j = MiThemeCompat.getImpl().getOperationSeekbar().getSeekbarButtonId(4);
        c0399a2.f28259o = getResources().getDimensionPixelSize(R.dimen.dk1);
        c0399a2.f28257m = aVar.h();
        c0399a2.f28251g = false;
        r rVar2 = this.d;
        c0399a2.d = rVar2 == null || rVar2.m();
        c0399a2.f28249c = R.string.eqa;
        c0399a2.f28252h = getDegree();
        c0399a2.f28258n = new c();
        c0399a2.f28248a = this;
        arrayList.add(new C3316a(c0399a2));
        return (C3316a[]) arrayList.toArray(new C3316a[2]);
    }

    @Override // com.android.camera.fragment.BasePanelFragment
    public final float getItemWidth() {
        return X.f(R.dimen.bbz);
    }

    @Override // com.android.camera.fragment.beauty.BaseSlideViewPagerFragment, com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return C3290b.Y() ? R.layout.e9w : R.layout.e9v;
    }

    @Override // com.android.camera.fragment.BaseViewPagerFragment
    public final View getListView() {
        return this.f13600W;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "BeautyJsonParamsFragment";
    }

    @Override // com.android.camera2.compat.theme.custom.mm.beauty.MakeupSelectViewMM.onBeautyChangeListener
    public final int getOnClickIndex() {
        return 0;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getPADLayoutResourceId() {
        return C3290b.U() ? R.layout.e9w : R.layout.e9v;
    }

    @Override // com.android.camera.fragment.beauty.BaseBeautyFragment, com.android.camera.fragment.beauty.BaseSlideViewPagerFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    @SuppressLint({"NotifyDataSetChanged"})
    public final void initView(@NonNull View view) {
        super.initView(view);
        this.f13599V = new Handler(Looper.getMainLooper());
        this.f13600W = (MakeupSelectViewMM) view.findViewById(R.id.makeup_item_list_mm);
        LinearLayoutManagerWrapper linearLayoutManagerWrapper = new LinearLayoutManagerWrapper(getActivity(), "beauty_list");
        this.f13601Y = linearLayoutManagerWrapper;
        linearLayoutManagerWrapper.setOrientation(0);
        this.f13601Y.setReverseLayout(false);
        this.f13600W.setLayoutManager(this.f13601Y);
        this.f13600W.setFocusable(false);
        Ci();
        this.f13600W.init((this.f13616x == -1 && com.android.camera.data.data.j.N()) ? 2 : 1, C3290b.l(), this);
        int i10 = getResources().getDisplayMetrics().widthPixels;
        getResources().getDimensionPixelSize(R.dimen.bc9);
        Ei();
        this.f13600W.setAdapter(this.f13606m);
        MakeupSingleCheckAdapterMM.BeautyItemPadding beautyItemPadding = new MakeupSingleCheckAdapterMM.BeautyItemPadding(getContext(), 0);
        this.f13602Z = beautyItemPadding;
        beautyItemPadding.setDegree(getDegree());
        this.f13600W.addItemDecoration(this.f13602Z);
        DefaultItemAnimator defaultItemAnimator = new DefaultItemAnimator();
        defaultItemAnimator.setChangeDuration(150L);
        defaultItemAnimator.setMoveDuration(150L);
        defaultItemAnimator.setAddDuration(150L);
        this.f13600W.setItemAnimator(defaultItemAnimator);
        this.f13606m.notifyDataSetChanged();
        this.f13600W.getViewTreeObserver().addOnGlobalLayoutListener(new a());
    }

    @Override // V3.InterfaceC1092r0
    @SuppressLint({"NotifyDataSetChanged"})
    public final void j0() {
        this.f13606m.notifyDataSetChanged();
    }

    @Override // V3.InterfaceC1078k
    public final void l5() {
        if (com.android.camera.data.data.j.A()) {
            this.f13606m.setSelectedPosition(this.f13611r);
        }
        ch();
        Fh(true, true);
        this.mCombineSlideView.k(this.mSlidingAdapter.mapValueToPosition(String.valueOf(com.android.camera.data.data.h.q(String.valueOf(this.f13608o.get(this.f13611r - 1).f12825c), ((d0) Z.a.i().v(d0.class)).f21803h))), true);
    }

    @Override // com.android.camera.fragment.BasePanelFragment
    public final List<String> mapItemsToStringList() {
        this.f13543c = (d0) Z.a.i().v(d0.class);
        if (this.f13548j == null) {
            this.f13548j = new Ef.F();
        }
        Ci();
        return BaseBeautyFragment.Yf(this.f13609p);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final boolean notifyLayoutResetType() {
        return true;
    }

    @Override // com.android.camera.fragment.beauty.BaseBeautyFragment, com.android.camera.fragment.beauty.BaseSlideViewPagerFragment, com.android.camera.fragment.AbstractFragment, com.android.camera.fragment.InterfaceC1480a
    @JacocoIgnore(ignore = false, key = "isSupportFlashScreenHalo", type = 0)
    @SuppressLint({"NotifyDataSetChanged"})
    public final void notifyThemeChanged(int i10, int i11) {
        ri();
        MakeupSingleCheckAdapterMM makeupSingleCheckAdapterMM = this.f13606m;
        if (makeupSingleCheckAdapterMM != null) {
            makeupSingleCheckAdapterMM.notifyDataSetChanged();
        }
    }

    @Override // V3.InterfaceC1078k
    public final void oi() {
        if (this.f13616x != -1) {
            ((d0) Z.a.i().v(d0.class)).Q(this.f13604k);
            onResetClick();
            Mi(true, true);
            Ji(true);
            return;
        }
        if (com.android.camera.data.data.j.N()) {
            this.f13600W.setCurrentIndex(1);
            this.f13600W.moveToPosition(true);
        }
        onResetClick();
    }

    @Override // com.android.camera2.compat.theme.custom.mm.beauty.MakeupSelectViewMM.onBeautyChangeListener
    public final void onBeautyItemChange(int i10) {
        if (i10 < 0 || i10 >= this.f13608o.size()) {
            return;
        }
        com.android.camera.data.data.w wVar = this.f13608o.get(i10);
        z1(wVar.b, Bi(), wVar.f12825c, false);
        int i11 = this.f13611r;
        this.f13614u = i11;
        int i12 = i10 + 1;
        this.f13611r = i12;
        this.f13610q = i10;
        Hi(i11, i12);
        this.f13606m.setSelectedPosition(this.f13611r);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i10 = ((C3316a) view.getTag()).f28236a;
        if (i10 != 4) {
            if (i10 != 5 || view.getAlpha() >= 1.0f) {
                return;
            }
            Ii();
            return;
        }
        if (view.getAlpha() < 1.0f) {
            Ii();
            return;
        }
        if (!this.f13603a0) {
            int i11 = 15;
            RotatableDialogFragment rotatableDialogFragment = new RotatableDialogFragment(getContext(), null, new RunnableC1486e(), new W2(this, i11), new B2(this, i11));
            rotatableDialogFragment.hb(-1, R.string.f3q, R.string.f3p, R.string.ffs, R.string.ffo);
            rotatableDialogFragment.setDismissCallback(new C1491j(0, this, rotatableDialogFragment));
            Xb.u.a(getParentFragmentManager(), rotatableDialogFragment, "tag_dialog_fragment_beauty_reset");
            this.f13603a0 = true;
        }
        Ib.i iVar = new Ib.i();
        iVar.f3746a = "key_beauty_click";
        Ib.g gVar = new Ib.g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        iVar.a(new x4.b("attr_beauty_reset", null, "click"));
        iVar.d();
    }

    @Override // com.android.camera2.compat.theme.custom.mm.beauty.MakeupSingleCheckAdapterMM.onFunctionClickListener
    public final void onFunctionClick(AdapterView<?> adapterView, View view, int i10, long j10) {
        if (Fi()) {
            xi(null, this.f13611r, getContext().getString(zi()));
            return;
        }
        int i11 = this.f13615w;
        if ((!(i11 != -1) || i10 != 0) && ((i11 = this.f13616x) == -1 || i10 != 1)) {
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
        if (i11 == 3) {
            d0();
            return;
        }
        if (i11 != 4) {
            return;
        }
        if (!V3.B.impl().isPresent()) {
            Log.d(this.TAG, "ignore onAIBeautyClick, restart mode not completed !", new Object[0]);
            return;
        }
        LogU.i(this.TAG, "onAIBeautyClick");
        if (com.android.camera.data.data.j.A()) {
            Mi(false, true);
            Li();
            InterfaceC1092r0.impl().ifPresent(new C0690h1(this, 9));
            InterfaceC1092r0.impl().ifPresent(new V1.x(11));
        } else {
            yi(true);
            Mi(true, true);
            Ji(true);
            InterfaceC1092r0.impl().ifPresent(new Wc.a(9));
            InterfaceC1092r0.impl().ifPresent(new P.a(12));
        }
        Ib.i iVar2 = new Ib.i();
        iVar2.f3746a = "key_beauty_click";
        Ib.g gVar2 = new Ib.g();
        gVar2.f3742a = new LinkedHashMap();
        gVar2.b = new LinkedHashMap();
        gVar2.e = new LinkedHashMap();
        iVar2.b = gVar2;
        iVar2.a(new x4.b("attr_ai_beauty", null, "click"));
        iVar2.d();
    }

    @Override // com.android.camera.fragment.beauty.BaseBeautyFragment, i2.InterfaceC2753i
    public final void onManuallyDataChanged(String str, int i10) {
        super.onManuallyDataChanged(str, i10);
        if (com.android.camera.data.data.j.A()) {
            String strA = this.f13543c.A();
            if (TextUtils.equals(strA, "FrontCapture") || TextUtils.equals(strA, "FrontPortrait") || TextUtils.equals(strA, "FrontPolaroid") || TextUtils.equals(strA, "FrontSuperNight") || TextUtils.equals(strA, "FrontFoldedCapture") || TextUtils.equals(strA, "FrontFoldedPortrait") || TextUtils.equals(strA, "FrontFoldedPolaroid")) {
                Mi(false, false);
                d5(4, true);
            }
        }
    }

    @Override // com.android.camera.fragment.beauty.BaseSlideViewPagerFragment, com.android.camera.fragment.BasePanelFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        DialogFragment dialogFragment = (DialogFragment) getParentFragmentManager().findFragmentByTag("tag_dialog_fragment_beauty_reset");
        if (dialogFragment != null) {
            dialogFragment.dismissAllowingStateLoss();
            this.f13603a0 = false;
        }
        K5.a aVar = this.f13605l;
        if (aVar != null) {
            aVar.cancel();
            this.f13605l = null;
        }
    }

    public final void onResetClick() {
        if (!V3.B.impl().isPresent()) {
            Log.d(this.TAG, "ignore onResetClick, restart mode not completed !", new Object[0]);
            return;
        }
        LogU.i(this.TAG, "onResetClick");
        com.android.camera.data.data.j.w0(SessionDescription.SUPPORTED_SDP_VERSION);
        yi(false);
        if (com.android.camera.data.data.j.A()) {
            Mi(false, false);
        }
        InterfaceC1092r0.a().h2(2);
        InterfaceC1092r0 interfaceC1092r0A = InterfaceC1092r0.a();
        if (interfaceC1092r0A != null) {
            interfaceC1092r0A.xe(true);
        }
        Li();
        List<com.android.camera.data.data.w> list = this.f13608o;
        if (list == null || list.isEmpty()) {
            return;
        }
        String string = getResources().getString(R.string.f3r);
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.bca);
        if (!C3294f.v()) {
            dimensionPixelSize -= C3294f.i();
        }
        b4.b(getActivity(), dimensionPixelSize - (getResources().getDimensionPixelSize(R.dimen.bc_) / 2), string);
    }

    @Override // com.android.camera.fragment.BaseViewPagerFragment, com.android.camera.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        registerProtocol();
    }

    @Override // com.android.camera.fragment.beauty.BaseBeautyFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        unRegisterProtocol();
    }

    @Override // com.android.camera.fragment.beauty.BaseSlideViewPagerFragment, com.android.camera.fragment.BaseViewPagerFragment
    public final void onViewCreatedAndJumpOut() {
        super.onViewCreatedAndJumpOut();
        MakeupSelectViewMM makeupSelectViewMM = this.f13600W;
        if (makeupSelectViewMM != null) {
            makeupSelectViewMM.setEnabled(false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x014d  */
    @Override // com.android.camera.fragment.beauty.BaseSlideViewPagerFragment, com.android.camera.fragment.BaseViewPagerFragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onViewCreatedAndVisibleToUser(boolean z4) {
        if (isAdded()) {
            String str = this.f13604k;
            if (str.equals("FrontCapture") || str.equals("FrontClassicalCapture") || str.equals("FrontTextureCapture") || str.equals("FrontPortrait") || str.equals("FrontPolaroid") || str.equals("FrontSuperNight") || str.equals("FrontAIWatermark")) {
                d0 d0Var = (d0) Z.a.i().v(d0.class);
                S5.b bVar = d0Var == null ? null : d0Var.f21803h;
                if (bVar != null && bVar.f8390a != -1) {
                    com.android.camera.data.data.j.n0(!com.android.camera.data.data.j.O());
                }
            } else if (str.equals("FrontRecordVideo") || str.equals("RearRecordVideo") || str.equals("RearShortVideo") || str.equals("FrontShortVideo") || str.equals("FrontFoldedRecordVideo")) {
                com.android.camera.data.data.j.n0(!com.android.camera.data.data.h.g1());
            }
            super.onViewCreatedAndVisibleToUser(z4);
            MakeupSelectViewMM makeupSelectViewMM = this.f13600W;
            if (makeupSelectViewMM != null) {
                makeupSelectViewMM.setEnabled(true);
            }
            List<com.android.camera.data.data.w> list = this.f13608o;
            if (list == null || list.isEmpty()) {
                return;
            }
            List<com.android.camera.data.data.w> list2 = this.f13608o;
            if (!list2.isEmpty()) {
                if (Fi()) {
                    this.f13609p.stream().forEach(new a2.i(5));
                } else {
                    this.f13609p.stream().forEach(new V1.x(12));
                    list2.stream().forEach(new H2(com.android.camera.data.data.h.s0(this.mCurrentMode) ? Arrays.asList(f13598b0) : null, 11));
                }
            }
            MakeupSingleCheckAdapterMM makeupSingleCheckAdapterMM = this.f13606m;
            if (makeupSingleCheckAdapterMM != null) {
                makeupSingleCheckAdapterMM.notifyDataSetChanged();
            }
            d0 d0Var2 = (d0) Z.a.i().v(d0.class);
            if (d0Var2 != null && d0Var2.A() != null) {
                String strA = d0Var2.A();
                strA.getClass();
                switch (strA) {
                }
            } else if (com.android.camera.data.data.j.N()) {
                Li();
                Ki();
                return;
            }
            if (com.android.camera.data.data.j.A() && this.f13610q == 0) {
                Ji(false);
                return;
            }
            int i10 = this.f13610q;
            if (i10 < 0 || i10 >= this.f13608o.size()) {
                Ki();
            } else {
                com.android.camera.data.data.w wVar = this.f13608o.get(this.f13610q);
                z1(wVar.b, Bi(), wVar.f12825c, false);
            }
        }
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideAnimateElement(int i10, List<Completable> list, int i11) {
        Handler handler;
        super.provideAnimateElement(i10, list, i11);
        if (((i11 & 512) != 512 && (i11 & 256) != 256) || (handler = this.f13599V) == null || this.f13600W == null) {
            return;
        }
        handler.removeCallbacksAndMessages(null);
        if (C3290b.U()) {
            this.f13600W.post(new C2(this, 9));
        } else {
            this.f13600W.post(new E2(this, 14));
        }
    }

    @Override // com.android.camera.fragment.beauty.BaseSlideViewPagerFragment, com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    @SuppressLint({"NotifyDataSetChanged"})
    public final void provideRotateItem(List<View> list, int i10) {
        super.provideRotateItem(list, i10);
        MakeupSingleCheckAdapterMM.BeautyItemPadding beautyItemPadding = this.f13602Z;
        if (beautyItemPadding != null) {
            beautyItemPadding.setDegree(i10);
        }
        MakeupSingleCheckAdapterMM makeupSingleCheckAdapterMM = this.f13606m;
        if (makeupSingleCheckAdapterMM != null) {
            makeupSingleCheckAdapterMM.setRotation(i10);
            this.f13606m.notifyDataSetChanged();
        }
    }

    @Override // com.android.camera.fragment.beauty.BaseBeautyFragment, com.android.camera.fragment.BasePanelFragment, com.android.camera.fragment.AbstractFragment
    @CallSuper
    public final void register(S3.f fVar) {
        super.register(fVar);
        g.a.f8386a.a(InterfaceC1078k.class, this);
    }

    @Override // V3.InterfaceC1078k
    public final void sb(int i10, int i11, String str) {
        int iIndexOf;
        Iterator<com.android.camera.data.data.w> it = this.f13608o.iterator();
        while (true) {
            if (!it.hasNext()) {
                iIndexOf = -1;
                break;
            }
            com.android.camera.data.data.w next = it.next();
            if (next.f12825c.equals(str)) {
                iIndexOf = this.f13608o.indexOf(next);
                break;
            }
        }
        if (iIndexOf < 0) {
            return;
        }
        this.f13601Y.scrollToPositionWithOffset(iIndexOf + 1, (getResources().getDisplayMetrics().widthPixels / 2) - ((getResources().getDimensionPixelSize(R.dimen.bc9) * 3) / 4));
        onBeautyItemChange(iIndexOf);
        Fh(true, true);
        this.mCombineSlideView.k(this.mSlidingAdapter.mapValueToPosition(String.valueOf(i11)), true);
        this.mCurrentMode = i10;
        S5.a aVar = this.f13545g;
        aVar.f8388a = i10;
        aVar.b = true;
        aVar.f8389c = str;
        this.d.d(aVar, true, false);
        onManuallyDataChanged(String.valueOf(i11), 18);
    }

    @Override // com.android.camera2.compat.theme.custom.mm.beauty.MakeupSelectViewMM.onBeautyChangeListener
    public final void setAccessibleWhenStateIdle() {
    }

    @Override // com.android.camera.fragment.beauty.BaseBeautyFragment, com.android.camera.fragment.BasePanelFragment, com.android.camera.fragment.AbstractFragment
    @CallSuper
    public final void unRegister(S3.f fVar) {
        super.unRegister(fVar);
        g.a.f8386a.b(InterfaceC1078k.class, this);
    }

    @Override // com.android.camera.fragment.beauty.BaseBeautyFragment, com.android.camera.fragment.beauty.BaseSlideViewPagerFragment, com.android.camera.fragment.AbstractFragment
    public final void updateLayout4GalleryMode(View view, @Nullable Bundle bundle) {
        super.updateLayout4GalleryMode(view, bundle);
        this.f13600W.removeItemDecoration(this.f13602Z);
        Ei();
        this.f13600W.setAdapter(this.f13606m);
        this.f13601Y.setOrientation(0);
        this.f13601Y.setReverseLayout(false);
        this.f13600W.setLayoutManager(this.f13601Y);
        View viewFindViewById = view.findViewById(R.id.makeup_item_list);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewFindViewById.getLayoutParams();
        layoutParams.gravity = 48;
        layoutParams.leftMargin = 0;
        viewFindViewById.setLayoutParams(layoutParams);
        ViewGroup.LayoutParams layoutParams2 = this.f13600W.getLayoutParams();
        layoutParams2.height = -2;
        layoutParams2.width = -2;
        this.f13600W.setLayoutParams(layoutParams2);
        MakeupSingleCheckAdapterMM.BeautyItemPadding beautyItemPadding = new MakeupSingleCheckAdapterMM.BeautyItemPadding(getContext(), 0);
        this.f13602Z = beautyItemPadding;
        this.f13600W.addItemDecoration(beautyItemPadding);
        ViewGroup viewGroup = (ViewGroup) view.findViewById(R.id.header_recyclerView_mm);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams3.gravity = 1;
        viewGroup.setLayoutParams(layoutParams3);
        FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) this.mCombineSlideView.getLayoutParams();
        layoutParams4.gravity = 80;
        layoutParams4.width = C3290b.l();
        layoutParams4.leftMargin = 0;
    }

    @Override // com.android.camera.fragment.beauty.BaseBeautyFragment, com.android.camera.fragment.beauty.BaseSlideViewPagerFragment, com.android.camera.fragment.AbstractFragment
    public final void updateLayout4LaptopMode(View view, @Nullable Bundle bundle) {
        super.updateLayout4LaptopMode(view, bundle);
        this.f13600W.removeItemDecoration(this.f13602Z);
        Ei();
        this.f13600W.setAdapter(this.f13606m);
        this.f13601Y.setOrientation(0);
        this.f13601Y.setReverseLayout(false);
        this.f13600W.setLayoutManager(this.f13601Y);
        View viewFindViewById = view.findViewById(R.id.makeup_item_list);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewFindViewById.getLayoutParams();
        layoutParams.gravity = 48;
        layoutParams.leftMargin = 0;
        viewFindViewById.setLayoutParams(layoutParams);
        ViewGroup.LayoutParams layoutParams2 = this.f13600W.getLayoutParams();
        layoutParams2.height = -2;
        layoutParams2.width = -2;
        this.f13600W.setLayoutParams(layoutParams2);
        MakeupSingleCheckAdapterMM.BeautyItemPadding beautyItemPadding = new MakeupSingleCheckAdapterMM.BeautyItemPadding(getContext(), 0);
        this.f13602Z = beautyItemPadding;
        this.f13600W.addItemDecoration(beautyItemPadding);
        ViewGroup viewGroup = (ViewGroup) view.findViewById(R.id.header_recyclerView_mm);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams3.gravity = 1;
        viewGroup.setLayoutParams(layoutParams3);
        FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) this.mCombineSlideView.getLayoutParams();
        layoutParams4.gravity = 80;
        layoutParams4.leftMargin = 0;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateView4Flip(View view, @Nullable Bundle bundle, boolean z4) {
        Ni();
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateView4Normal(View view, @Nullable Bundle bundle) {
        ViewGroup.LayoutParams layoutParams = this.f13600W.getLayoutParams();
        layoutParams.width = -1;
        layoutParams.height = -2;
        this.f13600W.setLayoutParams(layoutParams);
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        if (C3594c.c()) {
            Ni();
        }
    }

    @Override // com.android.camera.fragment.beauty.BaseBeautyFragment, com.android.camera.fragment.beauty.BaseSlideViewPagerFragment, com.android.camera.fragment.AbstractFragment
    public final void updateView4Pad(View view, @Nullable Bundle bundle) {
        super.updateView4Pad(view, bundle);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.mCombineSlideView.getLayoutParams();
        layoutParams.height = getResources().getDimensionPixelSize(R.dimen.d69);
        layoutParams.gravity = 16;
        layoutParams.leftMargin = getResources().getDimensionPixelSize(R.dimen.d6f);
        this.f13600W.removeItemDecoration(this.f13602Z);
        Ei();
        this.f13600W.setAdapter(this.f13606m);
        this.f13601Y.setOrientation(1);
        this.f13601Y.setReverseLayout(true);
        this.f13600W.setLayoutManager(this.f13601Y);
        View viewFindViewById = view.findViewById(R.id.makeup_item_list);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) viewFindViewById.getLayoutParams();
        layoutParams2.gravity = C3294f.f28108n ? 16 : 80;
        Context context = view.getContext();
        kotlin.jvm.internal.l.f(context, "context");
        layoutParams2.leftMargin = getResources().getDimensionPixelSize(R.dimen.d6d) + context.getResources().getDimensionPixelSize(C3290b.e() ? R.dimen.box : R.dimen.bp3);
        viewFindViewById.setLayoutParams(layoutParams2);
        ViewGroup viewGroup = (ViewGroup) view.findViewById(R.id.header_recyclerView_mm);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -2);
        layoutParams3.gravity = C3294f.f28108n ? 16 : 80;
        viewGroup.setLayoutParams(layoutParams3);
        ViewGroup.LayoutParams layoutParams4 = this.f13600W.getLayoutParams();
        layoutParams4.height = -2;
        layoutParams4.width = getResources().getDimensionPixelSize(R.dimen.cc1);
        this.f13600W.setLayoutParams(layoutParams4);
        MakeupSingleCheckAdapterMM.BeautyItemPadding beautyItemPadding = new MakeupSingleCheckAdapterMM.BeautyItemPadding(getContext(), 0);
        this.f13602Z = beautyItemPadding;
        this.f13600W.addItemDecoration(beautyItemPadding);
    }

    @Override // com.android.camera.fragment.beauty.BaseBeautyFragment, com.android.camera.fragment.beauty.BaseSlideViewPagerFragment, com.android.camera.fragment.AbstractFragment
    public final void updateView4SecondScreen(View view, @Nullable Bundle bundle) {
        super.updateView4SecondScreen(view, bundle);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.mCombineSlideView.getLayoutParams();
        layoutParams.height = -1;
        layoutParams.gravity = 16;
        layoutParams.rightMargin = getResources().getDimensionPixelSize(R.dimen.d5y);
        this.f13600W.removeItemDecoration(this.f13602Z);
        Ei();
        this.f13600W.setAdapter(this.f13606m);
        this.f13601Y.setOrientation(1);
        this.f13601Y.setReverseLayout(true);
        this.f13600W.setLayoutManager(this.f13601Y);
        View viewFindViewById = view.findViewById(R.id.makeup_item_list);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) viewFindViewById.getLayoutParams();
        layoutParams2.gravity = C3294f.f28108n ? 16 : 80;
        Context context = view.getContext();
        kotlin.jvm.internal.l.f(context, "context");
        layoutParams2.rightMargin = getResources().getDimensionPixelSize(R.dimen.d6d) + context.getResources().getDimensionPixelSize(C3290b.e() ? R.dimen.box : R.dimen.bp3);
        viewFindViewById.setLayoutParams(layoutParams2);
        ViewGroup viewGroup = (ViewGroup) view.findViewById(R.id.header_recyclerView_mm);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) viewGroup.getLayoutParams();
        if (layoutParams3 == null) {
            layoutParams3 = new FrameLayout.LayoutParams(-1, -2);
        }
        layoutParams3.gravity = C3294f.f28108n ? 16 : 80;
        viewGroup.setLayoutParams(layoutParams3);
        ViewGroup.LayoutParams layoutParams4 = this.f13600W.getLayoutParams();
        layoutParams4.height = -2;
        layoutParams4.width = getResources().getDimensionPixelSize(R.dimen.cc1);
        this.f13600W.setLayoutParams(layoutParams4);
    }

    @Override // com.android.camera.fragment.beauty.InterfaceC1498q
    @JacocoIgnore(ignore = false, key = "isSupportMakeups2", type = 2)
    @SuppressLint({"NotifyDataSetChanged"})
    public void v4(int i10, boolean z4) {
        List<com.android.camera.data.data.w> list = this.f13608o;
        if (list == null || list.isEmpty()) {
            Log.e(this.TAG, "handleMutex fail, item is not available!", new Object[0]);
            return;
        }
        list.stream().forEach(new C0670c1(this, z4, 1));
        if (Arrays.asList(f13598b0).contains(list.get(this.f13610q).f12825c)) {
            int i11 = this.f13612s;
            this.f13611r = i11;
            this.f13610q = 0;
            this.f13606m.setSelectedPosition(i11);
            this.f13601Y.scrollToPosition(this.f13611r);
        }
        MakeupSingleCheckAdapterMM makeupSingleCheckAdapterMM = this.f13606m;
        if (makeupSingleCheckAdapterMM != null) {
            makeupSingleCheckAdapterMM.notifyDataSetChanged();
        }
    }

    @Override // com.android.camera.fragment.beauty.InterfaceC1498q
    @JacocoIgnore(ignore = false, key = "isSupportMakeups2", type = 2)
    public String[] x2() {
        return new String[]{"FrontMakeupsCapture"};
    }

    @JacocoIgnore(ignore = false, key = "isSupportMakeups2", type = 2)
    @SuppressLint({"ToastUsage"})
    public final void xi(View view, int i10, String str) {
        K5.a aVar = this.f13605l;
        if (aVar != null) {
            aVar.show();
            return;
        }
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.bc3);
        if (C3294f.v()) {
            dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.bc2);
        }
        final Spanned spannedFromHtml = Html.fromHtml(str);
        URLSpan[] uRLSpanArr = (URLSpan[]) spannedFromHtml.getSpans(0, str.length(), URLSpan.class);
        K5.a aVar2 = new K5.a(getContext(), getActivity() != null ? C1116f.n(getActivity().getIntent()) : false);
        this.f13605l = aVar2;
        aVar2.setDuration(1);
        this.f13605l.setText(spannedFromHtml);
        final TextView textView = this.f13605l.b;
        final SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(spannedFromHtml);
        final AtomicInteger atomicInteger = new AtomicInteger();
        final AtomicInteger atomicInteger2 = new AtomicInteger();
        Arrays.stream(uRLSpanArr).forEach(new Consumer() { // from class: com.android.camera.fragment.beauty.f
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                URLSpan uRLSpan = (URLSpan) obj;
                spannableStringBuilder.removeSpan(uRLSpan);
                Spanned spanned = spannedFromHtml;
                atomicInteger.set(spanned.getSpanStart(uRLSpan));
                atomicInteger2.set(spanned.getSpanEnd(uRLSpan));
            }
        });
        final C1492k c1492k = new C1492k(this, i10, view);
        spannableStringBuilder.setSpan(c1492k, atomicInteger.get(), atomicInteger2.get(), 33);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        textView.setText(spannableStringBuilder);
        if (C0628t2.f402f.d) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.android.camera.fragment.beauty.g
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    c1492k.onClick(textView);
                }
            });
        } else {
            textView.setOnClickListener(null);
        }
        this.f13605l.setGravity(80, 0, dimensionPixelSize);
        this.f13605l.show();
    }

    public final void yi(boolean z4) {
        int i10 = 2;
        boolean z7 = false;
        if (com.android.camera.data.data.j.N()) {
            com.android.camera.data.data.j.n0(false);
            if (((d0) Z.a.i().v(d0.class)).f21818q) {
                com.android.camera.data.data.j.C0(!com.android.camera.data.data.j.N());
            }
            com.android.camera.data.data.j.D0(true);
            if (z4) {
                F.b(false);
            }
            InterfaceC1092r0.a().h2(1);
            Hi(0, this.f13611r);
            String str = this.f13604k;
            str.getClass();
            switch (str) {
                case "FrontFoldedRecordVideo":
                case "FrontShortVideo":
                case "FrontRecordVideo":
                case "RearRecordVideo":
                case "RearShortVideo":
                    V3.B.impl().ifPresent(new C0722r0(z7, i10));
                    break;
            }
        }
    }

    @Override // com.android.camera.fragment.beauty.BaseBeautyFragment, V3.InterfaceC1092r0
    public final void z1(int i10, String str, String str2, boolean z4) {
        if (this.d == null || this.f13543c == null) {
            return;
        }
        String str3 = this.TAG;
        StringBuilder sbI = A.N.i("onMakeupItemSelected beautyType=", str2, ", displayNameRes=");
        sbI.append(getResources().getString(i10));
        LogU.i(str3, sbI.toString());
        d0 d0Var = this.f13543c;
        if (d0Var.f21793a0 || d0Var.f21794b0) {
            d5(5, !com.android.camera.data.data.j.N());
            if (this.f13543c.f21794b0) {
                d5(4, !com.android.camera.data.data.j.A());
            }
        } else {
            d5(5, false);
        }
        if (TextUtils.equals(str2, "pref_beautify_color_skin_ratio_key")) {
            if (z4) {
                return;
            }
            Fh(false, false);
        } else {
            Zh(i10, str2, z4);
            if (TextUtils.equals(str2, "NONE") || TextUtils.equals(str2, "AI_BEAUTY")) {
                Fh(false, false);
            } else {
                super.z1(i10, str, str2, z4);
            }
        }
    }

    @Override // com.android.camera.fragment.beauty.BaseBeautyFragment
    public final void zh(@NonNull Integer num) {
        r rVar;
        super.zh(num);
        if (num.intValue() == 0 && (rVar = this.d) != null && rVar.h()) {
            this.f13599V.post(new O1(this, 18));
        }
    }

    public final int zi() {
        if (Gi()) {
            C3483a.c(this.mCurrentMode, "attr_portrait_star_close_show", null);
            return R.string.g55;
        }
        C3483a.c(this.mCurrentMode, "attr_makeup_close_show", null);
        return R.string.f3b;
    }
}
