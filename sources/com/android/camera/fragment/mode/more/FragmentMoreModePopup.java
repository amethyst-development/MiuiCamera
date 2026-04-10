package com.android.camera.fragment.mode.more;

import A.C0589l2;
import A.C0628t2;
import A.O;
import A.RunnableC0532a0;
import A.Z;
import Ih.d;
import Ih.i;
import Ri.c;
import S3.f;
import V3.D0;
import V3.U;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.R;
import com.android.camera.fragment.N;
import com.android.camera.fragment.mode.EditCommonModeItemDecoration;
import com.android.camera.fragment.mode.FragmentMoreModeBase;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import com.android.camera.ui.AbstractC1567a;
import com.android.camera.ui.BlurBackgroundView;
import com.android.camera.ui.ConfirmBar;
import com.android.camera.ui.DragLayout;
import com.android.camera.ui.L;
import com.android.camera2.compat.theme.MiThemeCompat;
import com.android.camera2.compat.theme.custom.cv.more.DragAnimationConfigCV;
import com.android.camera2.compat.theme.custom.mm.top.C1638v;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import d3.k;
import d3.m;
import f0.u0;
import g1.C2621b;
import g5.InterfaceC2632a;
import hd.C2701c;
import io.reactivex.Completable;
import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CopyOnWriteArrayList;
import k2.C2830c;
import k2.C2833f;
import k3.l;
import miuix.animation.Folme;
import miuix.animation.base.AnimConfig;
import miuix.animation.controller.AnimState;
import miuix.animation.listener.TransitionListener;
import miuix.animation.listener.UpdateInfo;
import miuix.animation.property.ViewProperty;
import miuix.appcompat.app.AlertDialog;
import s0.C3290b;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentMoreModePopup extends FragmentMoreModeBase implements DragLayout.c, N {

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public boolean f14404V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public boolean f14405W;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public FrameLayout f14407p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public BlurBackgroundView f14408q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public GradientDrawable f14409r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float[] f14410s;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f14413w;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public AbstractC1567a f14415y;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f14411t = 255;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f14412u = false;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final Rect f14414x = new Rect();

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final float f14406Y = 200.0f;

    public class a extends TransitionListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f14416a;

        public a(boolean z4) {
            this.f14416a = z4;
        }

        @Override // miuix.animation.listener.TransitionListener
        public final void onComplete(Object obj) {
            super.onComplete(obj);
            FragmentMoreModePopup.this.f14404V = false;
            if (!Z.a.g().f20609l || this.f14416a) {
                return;
            }
            U.impl().ifPresent(new C2701c(4));
        }

        @Override // miuix.animation.listener.TransitionListener
        public final void onUpdate(Object obj, Collection<UpdateInfo> collection) {
            super.onUpdate(obj, collection);
            UpdateInfo updateInfoFindByName = UpdateInfo.findByName(collection, "bg_alpha");
            if (updateInfoFindByName == null) {
                return;
            }
            float floatValue = updateInfoFindByName.getFloatValue();
            GradientDrawable gradientDrawable = FragmentMoreModePopup.this.f14409r;
            if (gradientDrawable != null) {
                gradientDrawable.setAlpha((int) floatValue);
            }
        }
    }

    public class b extends TransitionListener {
        public b() {
        }

        @Override // miuix.animation.listener.TransitionListener
        public final void onUpdate(Object obj, Collection<UpdateInfo> collection) {
            UpdateInfo updateInfoFindByName;
            GradientDrawable gradientDrawable;
            super.onUpdate(obj, collection);
            UpdateInfo updateInfoFindByName2 = UpdateInfo.findByName(collection, "bg_radius");
            if (updateInfoFindByName2 == null || (updateInfoFindByName = UpdateInfo.findByName(collection, "mode_margin")) == null) {
                return;
            }
            float floatValue = updateInfoFindByName2.getFloatValue();
            int intValue = updateInfoFindByName.getIntValue();
            FragmentMoreModePopup fragmentMoreModePopup = FragmentMoreModePopup.this;
            float[] fArr = fragmentMoreModePopup.f14410s;
            if (fArr != null && (gradientDrawable = fragmentMoreModePopup.f14409r) != null) {
                fArr[4] = floatValue;
                fArr[3] = floatValue;
                fArr[1] = floatValue;
                fArr[0] = floatValue;
                gradientDrawable.setCornerRadii(fArr);
            }
            ((ViewGroup.MarginLayoutParams) ((ViewGroup) fragmentMoreModePopup.f14384h.findViewById(R.id.mode_edit_list_container)).getLayoutParams()).topMargin = intValue;
            fragmentMoreModePopup.f14387k.requestLayout();
        }
    }

    @Override // k2.InterfaceC2832e
    public final DragMoreModeRecycleView E6(View view) {
        return (DragMoreModeRecycleView) view.findViewById(R.id.mode_edit_list);
    }

    @Override // com.android.camera.ui.DragLayout.c
    @JacocoIgnore(ignore = false, key = "isPadOrFoldingPhone", type = 0)
    public final void E8(Z z4) {
    }

    public final int Eg(boolean z4) {
        int i10;
        if (!(C3290b.b() || ((u0) Z.a.i().v(u0.class)).b() == 3) || Y.a.f10219f.b) {
            i10 = 255;
            this.f14411t = 255;
            if (z4 && this.f14412u) {
                return 0;
            }
        } else {
            i10 = 153;
            this.f14411t = 153;
            if (z4) {
                return 0;
            }
        }
        return i10;
    }

    public final void Fh() {
        BlurBackgroundView blurBackgroundView;
        if (d.f3794a.booleanValue() && d.a(getContext()) && (blurBackgroundView = this.f14408q) != null) {
            boolean z4 = Y.a.f10219f.b;
            int[] iArr = z4 ? Ri.b.f8306a : Ri.a.f8305a;
            int[] iArr2 = z4 ? Ri.d.f8308a : c.f8307a;
            i.b(blurBackgroundView);
            for (int i10 = 0; i10 < iArr.length; i10++) {
                i.a(iArr[i10], blurBackgroundView, iArr2[i10]);
            }
        }
    }

    @Override // com.android.camera.fragment.mode.FragmentMoreModeBase
    public final void Gd() {
        D0.impl().ifPresent(new C2621b(5));
        Log.d(this.TAG, "enterEdit: popup", new Object[0]);
    }

    @Override // com.android.camera.ui.DragLayout.c
    public final void L6(boolean z4) {
        if (this.f14407p == null || this.f14384h == null) {
            return;
        }
        if (this.f14409r == null && getContext() != null) {
            GradientDrawable gradientDrawable = (GradientDrawable) getContext().getDrawable(R.drawable.bg_more_modes);
            this.f14409r = gradientDrawable;
            this.f14410s = gradientDrawable.getCornerRadii();
        }
        if (this.f14409r != null) {
            this.f14409r.setColor(Y.d.f10231c.a(R.color.mode_more_bg_popup, Y.a.f10219f.h()));
            this.f14415y.updateBgColor();
            if (d.a(getContext())) {
                this.f14408q.setVisibility(0);
                Fh();
            } else {
                this.f14407p.setBackground(this.f14409r);
            }
            u0 u0Var = (u0) Z.a.i().v(u0.class);
            this.f14412u = C3290b.n().b.a() && (u0Var.b() == 3 || u0Var.b() == 5 || u0Var.b() == 1 || u0Var.b() == 6);
            this.f14409r.setAlpha(Eg(z4));
        }
        if (getDegree() != getCameraMainViewModel().a().f5062j && this.f14388l != null) {
            for (int i10 = 0; i10 < this.f14388l.getChildCount(); i10++) {
                this.f14388l.getChildAt(i10).setRotation(getDegree());
            }
        }
        DragMoreModeRecycleView dragMoreModeRecycleView = this.f14388l;
        if (dragMoreModeRecycleView != null) {
            if (z4) {
                float[] fArr = this.f14410s;
                if (fArr != null) {
                    fArr[3] = 0.0f;
                    fArr[2] = 0.0f;
                    fArr[1] = 0.0f;
                    fArr[0] = 0.0f;
                }
                dragMoreModeRecycleView.scrollToPosition(0);
            }
            DragAnimationConfigCV.onDragStart(this.f14388l, z4, true);
        }
        this.f14413w = true;
    }

    @Override // com.android.camera.ui.DragLayout.c
    @JacocoIgnore(ignore = false, key = "isPadOrFoldingPhone", type = 0)
    public final void T6(RunnableC0532a0 runnableC0532a0) {
    }

    @Override // com.android.camera.fragment.mode.FragmentMoreModeBase
    public final void Td() {
        Optional<D0> optionalImpl = D0.impl();
        if (ma() && optionalImpl.isPresent() && optionalImpl.get().Dg()) {
            optionalImpl.get().J9();
        }
        Log.d(this.TAG, "exitEdit: popup", new Object[0]);
    }

    @Override // k2.InterfaceC2832e
    public final void V2() {
        D0.impl().ifPresent(new g5.c(5));
    }

    @Override // com.android.camera.ui.DragLayout.c
    public final void Z(int i10, boolean z4) {
        if (this.f14413w) {
            if (z4) {
                if (i10 < (-DragLayout.getAnimationConfig().getTotalDragDistance())) {
                    i10 = (int) (-DragLayout.getAnimationConfig().getTotalDragDistance());
                }
            } else if (i10 >= 0) {
                i10 = 0;
            }
        }
        if (this.f14409r != null) {
            if (this.f14410s != null) {
                int totalDragDistance = (int) (DragLayout.getAnimationConfig().getTotalDragDistance() / 2.0f);
                if (Math.abs(i10) > totalDragDistance) {
                    float fFloatValue = ((Float) DragLayout.getAnimationConfig().getCornerRadiusRange().getUpper()).floatValue() * Math.min(1.0f, Math.abs(i10 + totalDragDistance) / totalDragDistance);
                    this.f14408q.setCornerRadius(fFloatValue);
                    float[] fArr = this.f14410s;
                    fArr[3] = fFloatValue;
                    fArr[2] = fFloatValue;
                    fArr[1] = fFloatValue;
                    fArr[0] = fFloatValue;
                }
                this.f14409r.setCornerRadii(this.f14410s);
            }
            int iIntValue = ((Float) DragLayout.getAnimationConfig().getDisplayRange().getUpper()).intValue();
            int totalDragDistance2 = (int) DragLayout.getAnimationConfig().getTotalDragDistance();
            if (totalDragDistance2 < iIntValue) {
                iIntValue = totalDragDistance2;
            }
            int iMin = (int) (Math.min(Math.abs(i10) / iIntValue, 1.0f) * this.f14411t);
            if (this.f14412u) {
                this.f14409r.setAlpha(iMin);
            }
            this.f14408q.setBlurAlpha(iMin / this.f14411t);
            String str = this.TAG;
            StringBuilder sbB = C0589l2.b(i10, iIntValue, "onDragProgress: translationY = ", " distance = ", " alpha = ");
            sbB.append(iMin);
            Log.i(str, sbB.toString(), new Object[0]);
        }
        DragMoreModeRecycleView dragMoreModeRecycleView = this.f14388l;
        if (dragMoreModeRecycleView != null) {
            DragAnimationConfigCV.onDragProgress(dragMoreModeRecycleView, i10, z4, true);
            MiThemeCompat.getImpl().getOperationTab().onDragProgress(this.f14388l, i10, z4, true);
        }
    }

    @Override // com.android.camera.ui.DragLayout.c
    public final void Z5() {
        zh(true);
        this.f14404V = true;
        ah(false);
        yh(false);
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void Zh() {
        if (getView() == null) {
            return;
        }
        getView().requestLayout();
        ke().notifyDataSetChanged();
        if (ke() != null) {
            ke().getClass();
            L.THEME_COLOR = Y.d.f10231c.a(R.color.mode_icon_bg, Y.a.f10219f.h());
        }
        if (this.f14409r != null) {
            this.f14409r.setColor(Y.d.f10231c.a(R.color.mode_more_bg_popup, Y.a.f10219f.h()));
        }
        AbstractC1567a abstractC1567a = this.f14415y;
        if (abstractC1567a != null) {
            abstractC1567a.updateBgColor();
        }
        Fh();
    }

    public final void ah(boolean z4) {
        AnimConfig animConfigAddListeners = new AnimConfig().setEase(18, 500.0f).addListeners(new a(z4));
        AnimState animStateAdd = new AnimState(TtmlNode.START).add("bg_alpha", Eg(false));
        AnimState animStateAdd2 = new AnimState(TtmlNode.END).add("bg_alpha", this.f14406Y);
        if (z4) {
            Folme.useAt(this.f14407p).state().fromTo(animStateAdd, animStateAdd2, animConfigAddListeners);
        } else {
            Folme.useAt(this.f14407p).state().fromTo(animStateAdd2, animStateAdd, animConfigAddListeners);
        }
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public final int getB() {
        return 65526;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return R.layout.eci;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "FragmentMoreModePopup";
    }

    @Override // k2.InterfaceC2832e
    public final int getStyle() {
        return 0;
    }

    @Override // k2.InterfaceC2832e
    public final int getType() {
        return 1;
    }

    @Override // com.android.camera.ui.DragLayout.c
    @SuppressLint({"NotifyDataSetChanged"})
    public final void h0() {
        Log.d(this.TAG, "onExpendToTop: ", new Object[0]);
        this.f14383g = true;
        Cf();
        DragCommonModeRecycleView dragCommonModeRecycleView = this.f14389m;
        Context context = getContext();
        if (dragCommonModeRecycleView.getLayoutManager() == null) {
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context);
            linearLayoutManager.setOrientation(0);
            dragCommonModeRecycleView.setLayoutManager(linearLayoutManager);
        } else {
            ((LinearLayoutManager) dragCommonModeRecycleView.getLayoutManager()).setOrientation(0);
        }
        this.f14389m.b(false);
        DragCommonModeRecycleView dragCommonModeRecycleView2 = this.f14389m;
        getContext();
        dragCommonModeRecycleView2.addItemDecoration(new EditCommonModeItemDecoration());
        this.f14389m.setAdapter(this.e == null ? null : MiThemeCompat.getImpl().getOperationTab().getAdapter(this.e.l(), this, false));
        this.f14389m.setVisibility(0);
        Af();
        ModeAdapter modeAdapterKe = ke();
        modeAdapterKe.h();
        modeAdapterKe.notifyDataSetChanged();
        if (Z.a.g().f20609l) {
            U.impl().ifPresent(new C1638v(7));
        }
        this.f14404V = true;
        ah(true);
        yh(true);
        Folme.useAt(this.f14386j).state().to(ViewProperty.ALPHA, Float.valueOf(1.0f), new AnimConfig().setEase(18, 200.0f));
        this.f14415y.setVisibility(8);
    }

    @Override // com.android.camera.ui.DragLayout.c
    public final void h7(boolean z4) {
        LogU.i(this.TAG, "onDragDone up=" + z4);
        if (!k.d()) {
            m.impl().ifPresent(new i1.b(2));
        }
        if (this.f14384h == null || this.f14407p == null) {
            return;
        }
        DragMoreModeRecycleView dragMoreModeRecycleView = this.f14388l;
        if (dragMoreModeRecycleView != null) {
            if (z4) {
                dragMoreModeRecycleView.setAlpha(1.0f);
                if (C0628t2.f402f.d) {
                    changeCaptureViewViewAccessibility(false);
                    this.f14407p.sendAccessibilityEvent(128);
                }
            } else {
                dragMoreModeRecycleView.setAlpha(0.0f);
                this.f14408q.setBlurRadius(0);
                this.f14408q.setVisibility(4);
                this.f14388l.setVisibility(8);
                this.f14407p.setBackground(null);
                changeCaptureViewViewAccessibility(true);
            }
        }
        if (!z4) {
            AlertDialog alertDialog = this.b;
            if (alertDialog != null) {
                alertDialog.dismiss();
                this.b = null;
            }
            AlertDialog alertDialog2 = this.f14381c;
            if (alertDialog2 != null) {
                alertDialog2.dismiss();
                this.f14381c = null;
            }
        }
        if (this.f14413w) {
            this.f14413w = false;
        } else {
            Log.w(this.TAG, "damn, check this flag.", new Object[0]);
        }
        boolean z7 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        if (C3594c.c() && C3290b.S()) {
            getCameraMainViewModel().f18264g.g(l.f23220i);
        }
    }

    @Override // com.android.camera.ui.DragLayout.c
    public final boolean i8(int i10, int i11) {
        DragMoreModeRecycleView dragMoreModeRecycleView;
        if (this.f14384h == null || (dragMoreModeRecycleView = this.f14388l) == null || dragMoreModeRecycleView.getVisibility() != 0) {
            return false;
        }
        DragMoreModeRecycleView dragMoreModeRecycleView2 = this.f14388l;
        Rect rect = this.f14414x;
        dragMoreModeRecycleView2.getGlobalVisibleRect(rect);
        boolean zContains = rect.contains(i10, i11);
        Log.d(this.TAG, O.b("catchDrag = ", zContains), new Object[0]);
        return zContains;
    }

    @Override // com.android.camera.fragment.mode.FragmentMoreModeBase, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public final void initView(@NonNull View view) {
        super.initView(view);
        this.f14407p = (FrameLayout) this.f14384h.findViewById(R.id.more_mode_container);
        this.f14408q = (BlurBackgroundView) this.f14384h.findViewById(R.id.more_mode_bg);
        AbstractC1567a abstractC1567a = (AbstractC1567a) this.f14407p.findViewById(R.id.drag_bar);
        this.f14415y = abstractC1567a;
        abstractC1567a.setFlatEnable(!C3290b.b());
        this.f14415y.updateBgColor();
        this.f14388l.setVisibility(8);
    }

    @Override // k2.InterfaceC2832e
    public final int m9() {
        return C3290b.n().b.z();
    }

    @Override // com.android.camera.ui.DragLayout.c
    public final boolean na() {
        DragMoreModeRecycleView dragMoreModeRecycleView;
        if (this.f14407p == null || this.f14384h == null || this.f14413w || (dragMoreModeRecycleView = this.f14388l) == null || dragMoreModeRecycleView.getVisibility() != 0) {
            return false;
        }
        boolean zCanScrollVertically = this.f14388l.canScrollVertically(-1);
        Log.d(this.TAG, O.b("canScrollDown = ", zCanScrollVertically), new Object[0]);
        return zCanScrollVertically;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void notifyAfterFrameAvailable(int i10) {
        super.notifyAfterFrameAvailable(i10);
        this.f14405W = false;
        if (Y.a.f10219f.b) {
            Fh();
        }
    }

    /* JADX WARN: Type inference failed for: r7v2, types: [java.lang.Object, java.util.List] */
    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void notifyDataChanged(int i10, int i11) {
        super.notifyDataChanged(i10, i11);
        ?? r72 = ke().d;
        CopyOnWriteArrayList copyOnWriteArrayListN = this.e.n();
        int iMax = Math.max(r72.size(), copyOnWriteArrayListN.size());
        int i12 = 0;
        while (true) {
            if (i12 < iMax) {
                if (i12 >= r72.size() || i12 >= copyOnWriteArrayListN.size() || !((com.android.camera.data.data.d) r72.get(i12)).equals(copyOnWriteArrayListN.get(i12))) {
                    break;
                } else {
                    i12++;
                }
            } else if (i10 != 5) {
                return;
            }
        }
        ke().setItems(copyOnWriteArrayListN);
        if (Y.a.f10219f.b) {
            Zh();
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment, com.android.camera.fragment.InterfaceC1480a
    @JacocoIgnore(ignore = false, key = "isSupportFlashScreenHalo", type = 0)
    public final void notifyThemeChanged(int i10, int i11) {
        Zh();
    }

    @Override // com.android.camera.fragment.mode.FragmentMoreModeBase, V3.Y
    public final boolean onBackEvent(int i10) {
        Optional<D0> optionalImpl = D0.impl();
        if (!optionalImpl.isPresent()) {
            return false;
        }
        D0 d02 = optionalImpl.get();
        if (i10 == 1 && !TextUtils.isEmpty(this.f14382f) && d02.isExpanded()) {
            Yf(this.f14382f, true);
            return true;
        }
        if (d02.isExpanded()) {
            return d02.Sf(i10 != 3);
        }
        if (!d02.Dg() || !ma()) {
            return false;
        }
        if (i10 == 3 || i10 == 8) {
            d02.m4();
            Z5();
        } else {
            ConfirmBar confirmBar = this.f14386j;
            if (confirmBar != null) {
                confirmBar.getB().callOnClick();
            }
        }
        return true;
    }

    @Override // com.android.camera.fragment.mode.FragmentMoreModeBase, android.view.View.OnClickListener
    @SuppressLint({"NonConstantResourceId"})
    public final void onClick(View view) {
        DragMoreModeRecycleView dragMoreModeRecycleView;
        if (this.f14404V || view.getId() != R.id.mode_item || this.f14413w || (dragMoreModeRecycleView = this.f14388l) == null || dragMoreModeRecycleView.getVisibility() != 0 || this.f14388l.getAlpha() != 1.0f || this.f14405W) {
            return;
        }
        super.onClick(view);
    }

    @Override // com.android.camera.fragment.AbstractFragment, androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(@NonNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (d.a(getContext())) {
            this.f14407p.setBackground(null);
        } else {
            GradientDrawable gradientDrawable = this.f14409r;
            if (gradientDrawable != null) {
                gradientDrawable.setAlpha(0);
                this.f14407p.setBackground(this.f14409r);
            }
        }
        onBackEvent(6);
    }

    @Override // com.android.camera.fragment.mode.FragmentMoreModeBase, android.view.View.OnLongClickListener
    @SuppressLint({"NonConstantResourceId"})
    public final boolean onLongClick(View view) {
        if (this.f14383g && !this.f14404V) {
            int id2 = view.getId();
            if (id2 == R.id.mode_item) {
                RecyclerView.ViewHolder childViewHolder = ((RecyclerView) view.getParent()).getChildViewHolder(view);
                this.f14387k.a(childViewHolder, ke().getItem(childViewHolder.getAdapterPosition()), "edit_more_mode_tag", this.f14388l);
                Log.d(this.TAG, "moreModeItem onLongClick: " + childViewHolder.getAdapterPosition(), new Object[0]);
            } else if (id2 == R.id.mode_select_item_layout) {
                RecyclerView.ViewHolder childViewHolder2 = ((RecyclerView) view.getParent()).getChildViewHolder(view);
                this.f14387k.a(childViewHolder2, ((BaseEditCommonModeAdapter) this.f14389m.getAdapter()).getItem(childViewHolder2.getAdapterPosition()), "edit_common_mode_tag", this.f14389m);
                Log.d(this.TAG, "commonModeItem onLongClick: " + childViewHolder2.getAdapterPosition(), new Object[0]);
            }
        }
        return false;
    }

    @Override // com.android.camera.fragment.mode.FragmentMoreModeBase, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        if (C3290b.b()) {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            if (C3593b.T()) {
                return;
            }
        }
        this.f14413w = false;
        this.f14405W = false;
        zh(false);
    }

    @Override // com.android.camera.fragment.mode.FragmentMoreModeBase, com.android.camera.fragment.BaseFragment, com.android.camera.fragment.AbstractFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f14408q.setVisibility(4);
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideAnimateElement(int i10, List<Completable> list, int i11) {
        super.provideAnimateElement(i10, list, i11);
        if (i11 == 64) {
            this.f14405W = true;
        }
        if (this.f14383g) {
            zh(false);
        }
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideRotateItem(List<View> list, int i10) {
        super.provideRotateItem(list, i10);
        if (this.f14388l != null) {
            for (int i11 = 0; i11 < this.f14388l.getChildCount(); i11++) {
                list.add(this.f14388l.getChildAt(i11));
            }
        }
        if (ke() != null) {
            ke().setRotate(i10);
        }
    }

    @Override // com.android.camera.fragment.mode.FragmentMoreModeBase, com.android.camera.fragment.AbstractFragment
    @CallSuper
    public final void register(f fVar) {
        super.register(fVar);
        Log.d(this.TAG, "register", new Object[0]);
        registerBackStack(this);
        InterfaceC2632a.P3(this.TAG, this);
    }

    @Override // com.android.camera.fragment.AbstractFragment, com.android.camera.fragment.InterfaceC1480a
    public final void setClickEnable(boolean z4) {
        super.setClickEnable(z4);
        this.f14387k.setEnabled(z4);
    }

    @Override // com.android.camera.fragment.mode.FragmentMoreModeBase, com.android.camera.fragment.AbstractFragment
    @CallSuper
    public final void unRegister(f fVar) {
        super.unRegister(fVar);
        Log.d(this.TAG, "unRegister", new Object[0]);
        unRegisterBackStack(this);
        InterfaceC2632a.cg(this.TAG, this);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateView(View view, @Nullable Bundle bundle) {
        super.updateView(view, bundle);
        Context context = getContext();
        if (context == null) {
            return;
        }
        Rect rectX = C3290b.x();
        int dimensionPixelOffset = context.getResources().getDimensionPixelOffset(R.dimen.cxa);
        int dimensionPixelOffset2 = context.getResources().getDimensionPixelOffset(R.dimen.cxb);
        int iHeight = rectX.height();
        ((ViewGroup) view.findViewById(R.id.mode_edit_list_container)).getLayoutParams().width = -1;
        this.f14388l.setPadding(dimensionPixelOffset, dimensionPixelOffset2, dimensionPixelOffset, dimensionPixelOffset2);
        this.f14388l.setTag("edit_more_mode_tag");
        ViewGroup.LayoutParams layoutParams = this.f14388l.getLayoutParams();
        layoutParams.width = -1;
        layoutParams.height = iHeight;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.f14385i.getLayoutParams();
        layoutParams2.height = C3290b.E();
        layoutParams2.width = C3290b.l();
        layoutParams2.gravity = 1;
        layoutParams2.topMargin = C3290b.H();
        if (Y.a.f10219f.b) {
            Fh();
        }
    }

    public final void yh(boolean z4) {
        GradientDrawable gradientDrawable = this.f14409r;
        this.f14410s = gradientDrawable != null ? gradientDrawable.getCornerRadii() : null;
        AnimConfig animConfigAddListeners = new AnimConfig().setEase(18, 200.0f).addListeners(new b());
        AnimState animStateAdd = new AnimState("r_start").add("bg_radius", ((Float) DragLayout.getAnimationConfig().getCornerRadiusRange().getUpper()).floatValue()).add("mode_margin", 0);
        AnimState animStateAdd2 = new AnimState("r_end").add("bg_radius", 0.0f).add("mode_margin", C3290b.H() + C3290b.E());
        if (z4) {
            Folme.useAt(this.f14407p).state().fromTo(animStateAdd, animStateAdd2, animConfigAddListeners);
        } else {
            Folme.useAt(this.f14407p).state().fromTo(animStateAdd2, animStateAdd, animConfigAddListeners);
        }
    }

    public final void zh(boolean z4) {
        C2830c c2830c;
        EditDragLayout editDragLayout;
        Log.d(this.TAG, O.b("shrinkPopup: belongAnim = ", z4), new Object[0]);
        ConfirmBar confirmBar = this.f14386j;
        if (confirmBar != null && confirmBar.getD() != null) {
            this.f14386j.getD().dismiss();
        }
        this.f14383g = false;
        this.f14385i.removeAllViews();
        this.f14389m.setAdapter(null);
        this.f14389m.setVisibility(8);
        this.f14388l.setAdapter(null);
        this.f14388l.setAdapter(ud());
        if (!z4) {
            ((ViewGroup.MarginLayoutParams) ((ViewGroup) this.f14384h.findViewById(R.id.mode_edit_list_container)).getLayoutParams()).topMargin = 0;
        }
        C2833f c2833f = this.f14387k.f14401a;
        if (c2833f == null || (c2830c = c2833f.f23152c) == null) {
            return;
        }
        c2833f.d = false;
        C2830c.a aVar = c2830c.f23127a;
        if (aVar != null && (editDragLayout = c2830c.d) != null) {
            editDragLayout.removeView(aVar);
        }
        c2833f.e = "edit_mode_invalid_tag";
        c2833f.f23153f = null;
    }
}
