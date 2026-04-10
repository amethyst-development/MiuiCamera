package com.android.camera.features.mode.street.ui;

import A.C0587l0;
import A.N2;
import A.O;
import A.S;
import A.r;
import A3.C0668c;
import O1.o;
import O1.p;
import O1.q;
import P4.c;
import P5.C0998h;
import S3.f;
import V3.InterfaceC1065d0;
import V3.InterfaceC1098u0;
import V3.J;
import V3.W0;
import V3.n1;
import V3.x1;
import Wb.g;
import Xb.I;
import Xb.x;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.util.SparseArray;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import b0.C1309l0;
import c3.InterfaceC1422f;
import com.android.camera.ActivityBase;
import com.android.camera.R;
import com.android.camera.data.data.h;
import com.android.camera.data.data.j;
import com.android.camera.data.data.m;
import com.android.camera.features.mode.street.ui.BaseFragmentStreetZoomRing;
import com.android.camera.fragment.BaseFragment;
import com.android.camera.fragment.beauty.LinearLayoutManagerWrapper;
import com.android.camera.fragment.zoomring.ZoomRingAdapter;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import com.android.camera.module.L;
import f0.C2311m;
import f0.q0;
import f0.u0;
import io.reactivex.Completable;
import io.reactivex.annotations.NonNull;
import io.reactivex.annotations.Nullable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import s0.C3290b;
import s0.C3294f;
import w7.C3593b;
import y7.C3698a;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseFragmentStreetZoomRing extends BaseFragment implements x1, InterfaceC1422f, View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public LinearLayoutManagerWrapper f13226a;
    public View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public RecyclerView f13227c;
    public ZoomRingAdapter d;
    public ValueAnimator e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ItemPadding f13228f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f13229g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f13230h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f13231i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public x.a f13232j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public x.a f13233k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final HashMap<String, SparseArray<C3698a>> f13234l = new HashMap<>();

    public static class ItemPadding extends RecyclerView.ItemDecoration {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f13235a;
        public boolean b;

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
            boolean z4 = this.b;
            int i10 = this.f13235a;
            if (!z4) {
                rect.set(i10, 0, i10, 0);
                return;
            }
            if (recyclerView.getChildAdapterPosition(view) == recyclerView.getAdapter().getItemCount() - 1) {
                rect.set(i10, 0, 0, 0);
            } else if (recyclerView.getChildAdapterPosition(view) == 0) {
                rect.set(0, 0, i10, 0);
            } else {
                rect.set(i10, 0, i10, 0);
            }
        }
    }

    public static /* synthetic */ void wc(BaseFragmentStreetZoomRing baseFragmentStreetZoomRing, boolean z4, J j10) {
        int iC2 = j10.C2(j.j(baseFragmentStreetZoomRing.mCurrentMode), z4, false);
        float fCi = j10.ci(iC2);
        if (iC2 < 0 || fCi <= 0.0f) {
            return;
        }
        baseFragmentStreetZoomRing.ng((int) fCi, 15);
    }

    @Override // V3.x1
    public final void Eb(boolean z4) {
        float fJ = h.J(this.mCurrentMode);
        this.f13231i = fJ;
        this.f13230h = j.i(fJ, this.mCurrentMode);
        if (L.m(this.mCurrentMode) && j.v()) {
            g.j(this.f13231i);
            throw null;
        }
        Log.d(this.TAG, "updateZoomRatio mZoomRatio = " + this.f13231i, new Object[0]);
    }

    public final void Gd(int i10, int i11, final int i12, boolean z4) {
        x.a aVar;
        SparseArray<C3698a> sparseArrayUc = Uc(this.mCurrentMode);
        if (sparseArrayUc == null || sparseArrayUc.get(i10) == null || sparseArrayUc.get(i11) == null) {
            return;
        }
        this.f13229g = i11;
        C3698a c3698a = sparseArrayUc.get(i10);
        float f10 = j.v() ? c3698a.f30299a : c3698a.b;
        C3698a c3698a2 = sparseArrayUc.get(i11);
        final float f11 = j.v() ? c3698a2.f30299a : c3698a2.b;
        Log.d(this.TAG, "srcZoomRatio = " + f10 + " dstZoomRatio = " + f11, new Object[0]);
        if (L.m(this.mCurrentMode)) {
            if (j.v()) {
                sparseArrayUc.get(i11).getClass();
                j.z0(Float.toString(0.0f));
            }
            if (f10 == f11) {
                ((C1309l0) Z.a.a().v(C1309l0.class)).setComponentValue(this.mCurrentMode, Float.toString(f11));
                if (C0998h.Q2()) {
                    T8(i11);
                }
            }
            if (this.e != null && (aVar = this.f13232j) != null && this.f13233k != null) {
                float f12 = this.f13231i;
                if (f12 != f11) {
                    float fB = aVar.b(f12);
                    float fB2 = this.f13232j.b(f11);
                    this.e.removeAllUpdateListeners();
                    this.e.removeAllListeners();
                    this.e.setInterpolator(new LinearInterpolator());
                    this.e.setFloatValues(fB, fB2);
                    this.e.setDuration(Math.abs(Math.round(fB2 - fB)));
                    if (i12 != 0) {
                        this.e.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: O1.n
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                BaseFragmentStreetZoomRing baseFragmentStreetZoomRing = this.f5946a;
                                baseFragmentStreetZoomRing.getClass();
                                float fB3 = baseFragmentStreetZoomRing.f13233k.b(((Float) valueAnimator.getAnimatedValue()).floatValue());
                                float f13 = baseFragmentStreetZoomRing.f13231i;
                                float f14 = f11;
                                if (fB3 < Math.min(f13, f14) || fB3 > Math.max(baseFragmentStreetZoomRing.f13231i, f14)) {
                                    return;
                                }
                                InterfaceC1098u0.impl().ifPresent(new o(baseFragmentStreetZoomRing, fB3, i12));
                            }
                        });
                    }
                    this.e.addListener(new q(this, f11, i11, i12, fB2));
                    this.e.start();
                }
            }
        }
        if (z4) {
            c.c(i11, i12 == 14 ? "grip" : "click", f11);
        }
    }

    @Override // V3.x1
    public final boolean J7() {
        return false;
    }

    @JacocoForceIgnore
    public final void T8(int i10) {
        com.android.camera.module.J j10;
        ActivityBase activityBase = (ActivityBase) getActivity();
        if (activityBase == null || (j10 = activityBase.Si().f18266i) == null) {
            return;
        }
        j10.getUserEventMgr().updatePreferenceInWorkThread(127);
        n1.impl().ifPresent(new E2.j(i10, 2));
    }

    public final void Td(float f10, int i10, int i11, boolean z4) {
        if (isAdded()) {
            if (!z4) {
                InterfaceC1098u0.impl().ifPresent(new o(this, f10, i11));
                Log.d(this.TAG, S.e(f10, "onScrollEnd targetZoomRatio = "), new Object[0]);
            }
            j.E0(0.0f);
            a4.c.impl().ifPresent(new r(21));
            if (C0998h.Q2()) {
                T8(i10);
            }
        }
    }

    @Override // V3.x1
    public final SparseArray<C3698a> Uc(int i10) {
        String strValueOf = String.valueOf(Z.a.f().z());
        HashMap<String, SparseArray<C3698a>> map = this.f13234l;
        if (map.containsKey(strValueOf) && !m.g()) {
            Log.d(this.TAG, N2.g("getZoomRatioSparseArray: cameraId = ", strValueOf), new Object[0]);
            return map.get(strValueOf);
        }
        SparseArray<C3698a> sparseArray = new SparseArray<>();
        if (!L.m(i10)) {
            map.put(strValueOf, sparseArray);
            return sparseArray;
        }
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.b();
        float f10 = ((C2311m) Z.a.i().v(C2311m.class)).b;
        throw null;
    }

    @Override // V3.x1
    public final void V8() {
        if (this.b != null) {
            Log.d(this.TAG, "hideZoomRing", new Object[0]);
            animateViews(-1, (List<Completable>) null, this.b);
        }
    }

    @Override // V3.x1
    @JacocoForceIgnore
    public final void hi(boolean z4) {
        J.impl().ifPresent(new p(this, z4, 0));
    }

    @SuppressLint({"RtlHardcoded"})
    public final void ie() {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        layoutParams.topMargin = 0;
        int i10 = this.mCurrentMode;
        if (i10 == 225) {
            layoutParams.width = C3290b.l();
            layoutParams.leftMargin = 0;
            layoutParams.bottomMargin = C3290b.i();
            layoutParams.gravity = 81;
        } else if (i10 == 229) {
            this.b.setLayoutDirection(0);
            this.f13227c.setLayoutDirection(0);
            Rect rectD = ((u0) Z.a.i().v(u0.class)).b.d();
            layoutParams.width = rectD.width();
            layoutParams.leftMargin = rectD.left;
            layoutParams.bottomMargin = (C3294f.f28100f - rectD.bottom) - getResources().getDimensionPixelSize(R.dimen.bs2);
            layoutParams.gravity = 83;
        }
        ItemPadding itemPadding = this.f13228f;
        if (itemPadding != null) {
            this.f13227c.removeItemDecoration(itemPadding);
        }
        Context context = getContext();
        C3290b.U();
        boolean z4 = this.mCurrentMode == 229;
        ItemPadding itemPadding2 = new ItemPadding();
        I.b(context);
        itemPadding2.b = z4;
        boolean z7 = C3593b.f29847h;
        C3593b.C0436b.f29857a.E();
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.dji);
        itemPadding2.f13235a = dimensionPixelSize;
        if (z4) {
            itemPadding2.f13235a = dimensionPixelSize * 2;
        }
        this.f13228f = itemPadding2;
        this.f13227c.addItemDecoration(itemPadding2);
        layoutParams.height = C3290b.A();
        layoutParams.rightMargin = 0;
        this.b.setLayoutParams(layoutParams);
    }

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
    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public void initView(@NonNull View view) {
        super.initView(view);
        Log.d(this.TAG, "initView " + hashCode(), new Object[0]);
        this.b = view.findViewById(R.id.zoom_ring_layout);
        this.f13227c = (RecyclerView) view.findViewById(R.id.zoom_ring_view);
        LinearLayoutManagerWrapper linearLayoutManagerWrapper = new LinearLayoutManagerWrapper(getContext(), "manually_recycler_view");
        this.f13226a = linearLayoutManagerWrapper;
        linearLayoutManagerWrapper.setScrollEnabled(false);
        this.f13226a.setOrientation(C3290b.U() ? 1 : 0);
        this.f13226a.setReverseLayout(C3290b.U());
        this.f13227c.setItemAnimator(null);
        this.f13227c.setLayoutManager(this.f13226a);
        this.e = new ValueAnimator();
    }

    @Override // V3.x1
    public final void ng(int i10, int i11) {
        if (this.d != null) {
            Log.d(this.TAG, "onFocalLengthChanged", new Object[0]);
            this.d.g(i10, i11, false, false);
        }
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public void notifyAfterFrameAvailable(int i10) {
        super.notifyAfterFrameAvailable(i10);
        Log.d(this.TAG, "notifyAfterFrameAvailable:  mZoomRatio = " + this.f13231i, new Object[0]);
        ZoomRingAdapter zoomRingAdapter = this.d;
        if (zoomRingAdapter != null) {
            int i11 = this.f13230h;
            if (i11 == zoomRingAdapter.d) {
                zoomRingAdapter.notifyDataSetChanged();
            } else {
                Log.d("ZoomRingAdapter", O.c(new StringBuilder("mCurrentFocalLength = "), zoomRingAdapter.d, i11, " focalLength = "), new Object[0]);
                zoomRingAdapter.f(zoomRingAdapter.d, 10, false, true);
            }
        }
    }

    public void onClick(View view) {
        int i10 = 23;
        if (isEnableClick() && view.getId() == R.id.eme && !Z3.a.b()) {
            Object tag = view.getTag();
            boolean z4 = C3593b.f29847h;
            int i11 = C3593b.C0436b.f29857a.i();
            if (tag != null) {
                i11 = ((Integer) tag).intValue();
            }
            LogU.i(this.TAG, "click focal length " + i11 + "mm");
            ZoomRingAdapter zoomRingAdapter = this.d;
            if (zoomRingAdapter.d != i11) {
                zoomRingAdapter.g(i11, 10, true, true);
                W0.impl().ifPresent(new C0668c(i10));
            }
            if (((Boolean) InterfaceC1065d0.impl().map(new A.J(7)).orElse(Boolean.FALSE)).booleanValue()) {
                InterfaceC1065d0.impl().ifPresent(new C0587l0(i10));
            }
        }
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public void provideAnimateElement(int i10, List<Completable> list, int i11) {
        super.provideAnimateElement(i10, list, i11);
        if (com.android.camera.fragment.zoomring.a.a(i10).f15391a != 1 || !L.m(L.f15593a)) {
            V8();
            return;
        }
        w1();
        ie();
        Eb(i11 != 128);
        SparseArray<C3698a> sparseArrayUc = Uc(i10);
        if (sparseArrayUc == null) {
            Log.w(this.TAG, "updateData: invalid data! sparseArray is null", new Object[0]);
            return;
        }
        ArrayList arrayList = new ArrayList();
        SparseArray<C3698a> sparseArrayUc2 = Uc(this.mCurrentMode);
        for (int i12 = 0; i12 < sparseArrayUc2.size(); i12++) {
            C3698a c3698aValueAt = sparseArrayUc2.valueAt(i12);
            float f10 = j.v() ? c3698aValueAt.f30299a : c3698aValueAt.b;
            if (!arrayList.contains(Float.valueOf(f10))) {
                arrayList.add(Float.valueOf(f10));
            }
        }
        int size = arrayList.size();
        float[] fArr = new float[size];
        for (int i13 = 0; i13 < arrayList.size(); i13++) {
            fArr[i13] = ((Float) arrayList.get(i13)).floatValue();
        }
        if (size <= 1) {
            Log.w(this.TAG, "updateData: invalid data!", new Object[0]);
            return;
        }
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        float[] fArrCopyOf = Arrays.copyOf(c3593b.e.F0(), size);
        if (L.m(this.mCurrentMode)) {
            this.f13232j = x.a(fArr, fArrCopyOf);
            this.f13233k = x.a(fArrCopyOf, fArr);
        }
        if (this.f13227c != null) {
            int i14 = c3593b.i();
            q0 q0VarL = h.l(i10);
            float f11 = q0VarL != null ? Float.parseFloat(q0VarL.getComponentValue(i10)) : 0.0f;
            for (int i15 = 0; i15 < sparseArrayUc.size(); i15++) {
                if (sparseArrayUc.valueAt(i15).b == f11) {
                    i14 = sparseArrayUc.keyAt(i15);
                }
            }
            Context context = getContext();
            int i16 = this.mCurrentMode;
            int degree = getDegree();
            ZoomRingAdapter zoomRingAdapter = new ZoomRingAdapter();
            zoomRingAdapter.f15372a = context;
            zoomRingAdapter.f15375g = i16;
            zoomRingAdapter.b = sparseArrayUc;
            zoomRingAdapter.d = i14;
            zoomRingAdapter.f15373c = this;
            zoomRingAdapter.f15374f = this;
            if (i16 == 229) {
                degree = 90;
            }
            zoomRingAdapter.e = degree;
            this.d = zoomRingAdapter;
            this.f13227c.setAdapter(zoomRingAdapter);
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public void register(f fVar) {
        super.register(fVar);
        ((S3.g) fVar).a(x1.class, this);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void setUIType(o3.p pVar) {
        super.setUIType(pVar);
        if (pVar == o3.p.b || pVar == o3.p.f27104a) {
            setClickEnable(false);
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public void unRegister(f fVar) {
        super.unRegister(fVar);
        ((S3.g) fVar).b(x1.class, this);
    }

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
    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateView(View view, @Nullable Bundle bundle) {
        Log.d(this.TAG, "updateView", new Object[0]);
        ie();
        this.f13226a.setOrientation(C3290b.U() ? 1 : 0);
        this.f13226a.setReverseLayout(C3290b.U());
        this.f13227c.setLayoutManager(this.f13226a);
    }

    @Override // V3.x1
    public final void w1() {
        if (this.b != null) {
            Log.d(this.TAG, "showZoomRing", new Object[0]);
            animateViews(1, (List<Completable>) null, this.b);
        }
    }

    @Override // V3.x1
    public final void xc() {
        if (this.d != null) {
            Log.d(this.TAG, "resetZoomRingSelectedFocalLength", new Object[0]);
            ZoomRingAdapter zoomRingAdapter = this.d;
            boolean z4 = C3593b.f29847h;
            zoomRingAdapter.g(C3593b.C0436b.f29857a.i(), 0, false, false);
        }
    }
}
