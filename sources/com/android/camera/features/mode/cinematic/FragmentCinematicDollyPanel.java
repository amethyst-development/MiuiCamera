package com.android.camera.features.mode.cinematic;

import A.C0628t2;
import A.C0644w3;
import A.N2;
import A.P;
import A.RunnableC0553e1;
import A3.C0727t;
import Ib.i;
import V3.B;
import V3.InterfaceC1084n;
import V3.InterfaceC1098u0;
import V3.c1;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.ScaleAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.exifinterface.media.ExifInterface;
import androidx.recyclerview.widget.RecyclerView;
import cc.C1439d;
import com.android.camera.R;
import com.android.camera.data.data.v;
import com.android.camera.fragment.BasePanelFragment;
import com.android.camera.fragment.EffectItemAdapter;
import com.android.camera.fragment.beauty.LinearLayoutManagerWrapper;
import com.android.camera.fragment.manually.adapter.n;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import com.android.camera.ui.AbstractC1571c;
import com.android.camera.ui.HorizontalScopeZoomView;
import com.android.camera.ui.ZoomViewMM;
import com.android.camera2.compat.theme.custom.cv.cvlens.CvLensAdapter;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.xiaomi.camera.basic.Global;
import f0.C2313o;
import f0.C2314p;
import f0.C2315q;
import g6.C2634a;
import i2.InterfaceC2753i;
import io.reactivex.Completable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Optional;
import s0.C3290b;
import s0.C3294f;
import z2.C3734a;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentCinematicDollyPanel extends BasePanelFragment implements InterfaceC2753i, View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f13073a;
    public View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ViewGroup f13074c;
    public RecyclerView d;
    public C2313o e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public C2314p f13075f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public C2315q f13076g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public CinematicDollyAdapter f13077h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public LinearLayoutManagerWrapper f13078i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f13079j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f13080k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public LinearLayout f13081l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public LinearLayout f13082m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public TextView f13083n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public TextView f13084o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public LinearLayout f13085p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public TextView f13086q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public TextView f13087r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public ImageView f13088s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public FrameLayout f13089t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public HorizontalScopeZoomView f13090u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public ImageView f13091w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public ZoomViewMM f13092x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public C3734a f13093y;

    public class a implements AbstractC1571c.e {
        public a() {
        }

        @Override // com.android.camera.ui.AbstractC1571c.e
        public final void onTouchUpState(int i10) {
            FragmentCinematicDollyPanel fragmentCinematicDollyPanel = FragmentCinematicDollyPanel.this;
            if (fragmentCinematicDollyPanel.f13090u.getVisibility() == 0) {
                i iVar = new i();
                iVar.f3746a = "key_zoom";
                Ib.g gVar = new Ib.g();
                gVar.f3742a = new LinkedHashMap();
                gVar.b = new LinkedHashMap();
                gVar.e = new LinkedHashMap();
                iVar.b = gVar;
                iVar.c(fragmentCinematicDollyPanel.f13090u.getLeftZoomRatio(), "start_zoom");
                iVar.c(fragmentCinematicDollyPanel.f13090u.getRightZoomRatio(), "attr_zoom_ratio");
                iVar.d();
            }
        }
    }

    public static void Cf(FragmentCinematicDollyPanel fragmentCinematicDollyPanel, View view, int i10) {
        String str;
        CinematicDollyAdapter cinematicDollyAdapter = fragmentCinematicDollyPanel.f13077h;
        if (cinematicDollyAdapter != null) {
            cinematicDollyAdapter.setClickEnable(false);
        }
        if (Z3.a.b() || Z3.a.f() || !fragmentCinematicDollyPanel.isEnableClick()) {
            Log.d(fragmentCinematicDollyPanel.TAG, "ignore click due to doing action", new Object[0]);
            return;
        }
        if (view.getTag() == null) {
            return;
        }
        if (fragmentCinematicDollyPanel.f13079j == i10) {
            if (C0628t2.f402f.d) {
                view.sendAccessibilityEvent(32768);
                return;
            }
            return;
        }
        LogU.i(fragmentCinematicDollyPanel.TAG, "onItemSelected: index = " + i10 + ", fromClick = true");
        B bA = B.a();
        if (bA == null) {
            Log.e(fragmentCinematicDollyPanel.TAG, "onItemSelected: configChanges = null", new Object[0]);
            return;
        }
        try {
            String str2 = fragmentCinematicDollyPanel.e.getItems().get(i10).f12804p;
            int i11 = fragmentCinematicDollyPanel.e.getItems().get(i10).f12799k;
            if (i11 > 0) {
                LogU.i(fragmentCinematicDollyPanel.TAG, "onItemSelected: dollyType = " + str2 + " displayNameRes = " + Global.getApplication().getString(i11));
            }
            bA.R0(str2);
            str2.getClass();
            switch (str2) {
                case "0":
                    str = "attr_none";
                    break;
                case "1":
                    str = "attr_ai_composition";
                    break;
                case "2":
                    str = "attr_auto_zoom";
                    break;
                default:
                    str = "";
                    break;
            }
            G4.a.e("attr_camera_moves", str, "click", "none");
            Z.a.i().m("pref_cinematic_intell_dolly_in_anime", false);
            if (str2.equals(ExifInterface.GPS_MEASUREMENT_2D)) {
                fragmentCinematicDollyPanel.f13081l.setVisibility(0);
                fragmentCinematicDollyPanel.Eg();
            } else {
                if (str2.equals(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE)) {
                    boolean zG = Z.a.i().g("pref_cinematic_intell_dolly_no_bokeh_tips", false);
                    Optional<c1> optionalImpl = c1.impl();
                    if (!zG && optionalImpl.isPresent()) {
                        optionalImpl.get().alertRecommendTipHint(0, fragmentCinematicDollyPanel.getString(R.string.f_d), C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
                        fragmentCinematicDollyPanel.d.postDelayed(new RunnableC0553e1(5), C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
                    }
                }
                fragmentCinematicDollyPanel.f13081l.setVisibility(8);
                fragmentCinematicDollyPanel.f13092x.setVisibility(8);
                fragmentCinematicDollyPanel.f13090u.p();
                O.b.d(fragmentCinematicDollyPanel.f13089t);
            }
            fragmentCinematicDollyPanel.Yf(i10);
        } catch (IndexOutOfBoundsException e) {
            Log.e(fragmentCinematicDollyPanel.TAG, "invalid filter id: " + e.getMessage(), new Object[0]);
        } catch (NumberFormatException e2) {
            Log.e(fragmentCinematicDollyPanel.TAG, "invalid filter id: " + e2.getMessage(), new Object[0]);
        }
    }

    public final void Eg() {
        String[] strArrSplit = this.f13075f.getComponentValue(this.mCurrentMode).split(":");
        this.f13083n.setText(strArrSplit[0] + "X - " + strArrSplit[1] + "X");
        C2315q c2315q = this.f13076g;
        this.f13086q.setText(this.f13076g.getItems().get(c2315q.findIndexOfValue(c2315q.getComponentValue(this.mCurrentMode))).f12802n);
        this.f13090u.r(strArrSplit[0], strArrSplit[1], Float.parseFloat(strArrSplit[0]) > Float.parseFloat(strArrSplit[1]), false);
        ah();
    }

    public final void Yf(int i10) {
        if (i10 != -1) {
            this.f13080k = this.f13079j;
            this.f13079j = i10;
            CinematicDollyAdapter cinematicDollyAdapter = this.f13077h;
            if (cinematicDollyAdapter != null) {
                cinematicDollyAdapter.setClickEnable(true);
            }
            if (i10 == this.f13078i.findFirstVisibleItemPosition() || i10 == this.f13078i.findFirstCompletelyVisibleItemPosition()) {
                this.f13078i.scrollToPosition(Math.max(0, i10 - 1));
            } else if (i10 == this.f13078i.findLastVisibleItemPosition() || i10 == this.f13078i.findLastCompletelyVisibleItemPosition()) {
                this.f13078i.scrollToPosition(Math.min(i10 + 1, this.f13077h.getItemCount() - 1));
            }
            int i11 = this.f13080k;
            int i12 = this.f13079j;
            if (this.f13077h == null) {
                return;
            }
            EffectItemAdapter.b bVar = new EffectItemAdapter.b(false, i11);
            EffectItemAdapter.b bVar2 = new EffectItemAdapter.b(true, i12);
            if (i11 > -1) {
                C2313o c2313o = this.e;
                if (c2313o != null) {
                    int i13 = c2313o.getItems().get(i11).f12799k;
                    RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = this.d.findViewHolderForAdapterPosition(i11);
                    if (viewHolderFindViewHolderForAdapterPosition != null) {
                        View view = viewHolderFindViewHolderForAdapterPosition.itemView;
                        if (i13 <= 0) {
                            i13 = R.string.fow;
                        }
                        view.setContentDescription(getString(i13));
                    }
                }
                this.f13077h.notifyItemChanged(i11, bVar);
            }
            if (i12 > -1) {
                C2313o c2313o2 = this.e;
                if (c2313o2 != null) {
                    int i14 = c2313o2.getItems().get(i12).f12799k;
                    RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition2 = this.d.findViewHolderForAdapterPosition(i12);
                    if (viewHolderFindViewHolderForAdapterPosition2 != null && isAdded()) {
                        this.f13077h.setAccessible(viewHolderFindViewHolderForAdapterPosition2.itemView, i14, true);
                    }
                }
                this.f13077h.notifyItemChanged(i12, bVar2);
            }
        }
    }

    public final void ah() {
        int i10;
        int dimensionPixelSize;
        int dimensionPixelSize2;
        int dimensionPixelSize3;
        if (C3290b.U()) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f13081l.getLayoutParams();
            if (C3294f.f28108n) {
                i10 = C3290b.p(4).left;
                dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.bh9);
            } else {
                i10 = C3290b.p(1).left;
                dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.bh8);
            }
            layoutParams.leftMargin = i10 - dimensionPixelSize;
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ((FrameLayout) this.d.getParent()).getLayoutParams();
            if (this.f13081l.isShown() || this.f13092x.isShown() || this.f13090u.isShown()) {
                if (C3294f.f28108n) {
                    dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.bhl) + C3290b.p(4).left;
                } else {
                    dimensionPixelSize2 = C3290b.p(1).left - getResources().getDimensionPixelSize(R.dimen.bhk);
                }
                layoutParams2.leftMargin = dimensionPixelSize2;
                return;
            }
            if (C3294f.f28108n) {
                dimensionPixelSize3 = getResources().getDimensionPixelSize(R.dimen.bhj) + C3290b.p(4).left;
            } else {
                dimensionPixelSize3 = C3290b.p(1).left - getResources().getDimensionPixelSize(R.dimen.bhi);
            }
            layoutParams2.leftMargin = dimensionPixelSize3;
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
        return 216;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public final int getB() {
        return 212;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return R.layout.e_j;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "FragmentCinematicDollyPanel";
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getPADLayoutResourceId() {
        return R.layout.e_k;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public final void initView(@NonNull View view) {
        super.initView(view);
        this.f13073a = getContext();
        this.b = view;
        this.f13074c = (ViewGroup) view.findViewById(R.id.cinematic_dolly_operation_container);
        this.d = (RecyclerView) view.findViewById(R.id.cinematic_dolly_rv);
        this.f13081l = (LinearLayout) view.findViewById(R.id.cinematic_dolly_operation_panel);
        this.f13088s = (ImageView) view.findViewById(R.id.cinematic_dolly_panel_divider);
        this.f13082m = (LinearLayout) view.findViewById(R.id.operate_scope);
        this.f13084o = (TextView) view.findViewById(R.id.scope_title);
        TextView textView = (TextView) view.findViewById(R.id.scope_value);
        this.f13083n = textView;
        Y.a aVar = Y.a.f10219f;
        boolean z4 = aVar.b;
        int i10 = R.style.h_w;
        Y.d.e(textView, z4 ? R.style.h_z : R.style.h_w);
        Y.d.e(this.f13084o, aVar.b ? R.style.h_z : R.style.h_w);
        this.f13084o.setSelected(true);
        this.f13085p = (LinearLayout) view.findViewById(R.id.operate_speed);
        this.f13087r = (TextView) view.findViewById(R.id.speed_title);
        TextView textView2 = (TextView) view.findViewById(R.id.speed_value);
        this.f13086q = textView2;
        Y.d.e(textView2, aVar.b ? R.style.h_z : R.style.h_w);
        TextView textView3 = this.f13087r;
        if (aVar.b) {
            i10 = R.style.h_z;
        }
        Y.d.e(textView3, i10);
        this.f13087r.setSelected(true);
        C2634a.i(this.f13087r, null, 400);
        C2634a.i(this.f13084o, null, 400);
        this.f13082m.setOnClickListener(this);
        this.f13085p.setOnClickListener(this);
        FrameLayout frameLayout = (FrameLayout) view.findViewById(R.id.scope_adjust_layout);
        this.f13089t = frameLayout;
        frameLayout.setEnabled(false);
        this.f13091w = (ImageView) view.findViewById(R.id.scope_adjust_adverse_button);
        this.f13090u = (HorizontalScopeZoomView) view.findViewById(R.id.scope_adjust_view);
        this.f13092x = (ZoomViewMM) view.findViewById(R.id.speed_adjust_view);
        this.e = (C2313o) Z.a.i().v(C2313o.class);
        this.f13075f = (C2314p) Z.a.i().v(C2314p.class);
        this.f13076g = (C2315q) Z.a.i().v(C2315q.class);
        n nVar = new n(getContext(), this.mCurrentMode, this);
        nVar.f14371a = true;
        HorizontalScopeZoomView horizontalScopeZoomView = this.f13090u;
        int degree = getDegree();
        horizontalScopeZoomView.getClass();
        if (C0628t2.f402f.d) {
            horizontalScopeZoomView.setClickable(true);
        }
        horizontalScopeZoomView.b = nVar;
        float f10 = horizontalScopeZoomView.f16392g;
        if (f10 > 0.0f) {
            nVar.setAvailableWidth(f10);
        }
        horizontalScopeZoomView.setRotate(degree);
        horizontalScopeZoomView.invalidate();
        this.f13090u.setListener(new a());
        this.f13091w.setOnClickListener(this);
        this.f13091w.setContentDescription(getString(R.string.eqp));
        C3734a c3734a = new C3734a(getContext(), this.f13076g.getValueDisplayStringNotFromResource(this.mCurrentMode), this);
        this.f13093y = c3734a;
        s5.d dVar = new s5.d();
        dVar.f28267a = null;
        dVar.b = 0;
        dVar.f28268c = null;
        dVar.d = 1;
        dVar.f28269f = null;
        dVar.e = 6;
        c3734a.initDataList(dVar, this.f13076g.g(), this.f13076g.h());
        this.f13092x.i(this.f13093y, getDegree());
        this.f13092x.j(Math.round(this.f13093y.mapValueToPosition(this.f13076g.getValueDisplayStringNotFromResource(this.mCurrentMode))));
        CinematicDollyAdapter cinematicDollyAdapter = new CinematicDollyAdapter(this.f13073a, this.e);
        cinematicDollyAdapter.f13067a = 2;
        this.f13077h = cinematicDollyAdapter;
        this.f13078i = new LinearLayoutManagerWrapper(this.f13073a, 0, false, "cinematic_dolly_list");
        this.d.setAdapter(this.f13077h);
        this.d.setLayoutManager(this.f13078i);
        this.d.addItemDecoration(new CvLensAdapter.CvLensItemPadding(getContext()));
        this.f13077h.setOnItemSelectListener(new Fc.b(this, 5));
        C2313o c2313o = this.e;
        int iFindIndexOfValue = c2313o.findIndexOfValue(c2313o.getComponentValue(227));
        this.f13079j = iFindIndexOfValue;
        this.f13077h.setSelectedIndex(iFindIndexOfValue);
        if (this.f13079j == Integer.parseInt(ExifInterface.GPS_MEASUREMENT_2D)) {
            this.f13081l.setVisibility(0);
            Eg();
        }
        M.i.i(this.f13082m);
        M.i.i(this.f13085p);
        M.i.i(this.f13091w);
    }

    @Override // com.android.camera.fragment.BaseFragment, com.android.camera.fragment.AbstractFragment
    @JacocoIgnore(ignore = false, key = "isPadOrFoldingPhone", type = 0)
    public final void notifyLayoutChange() {
        super.notifyLayoutChange();
        this.f13090u.p();
        InterfaceC1084n.impl().ifPresent(new C0727t(27));
    }

    @Override // com.android.camera.fragment.BasePanelFragment, V3.Y
    @JacocoForceIgnore
    public final boolean onBackEvent(int i10) {
        c1.impl();
        v.y();
        if (i10 == 2 || i10 == 1) {
            if (this.f13089t.getVisibility() == 0) {
                this.f13081l.setVisibility(0);
                this.f13090u.p();
                O.b.d(this.f13089t);
                Eg();
                return true;
            }
            if (this.f13092x.getVisibility() == 0) {
                this.f13092x.setVisibility(8);
                this.f13081l.setVisibility(0);
                Eg();
                return true;
            }
        }
        return super.onBackEvent(i10);
    }

    @Override // android.view.View.OnClickListener
    @JacocoForceIgnore
    public final void onClick(View view) {
        if (Z3.a.b() || Z3.a.f() || !isEnableClick()) {
            Log.d(this.TAG, "ignore click due to doing action", new Object[0]);
            return;
        }
        ScaleAnimation scaleAnimation = new ScaleAnimation(0.9f, 1.0f, 1.0f, 1.0f, 1, 0.5f, 1, 0.5f);
        scaleAnimation.setDuration(300L);
        scaleAnimation.setInterpolator(new Ui.g());
        int id2 = view.getId();
        if (id2 == R.id.operate_scope) {
            if (this.f13092x.getVisibility() != 0) {
                O.a.d(this.f13089t);
                this.f13089t.startAnimation(scaleAnimation);
                this.f13081l.setVisibility(8);
                return;
            }
            return;
        }
        if (id2 == R.id.operate_speed) {
            if (this.f13089t.getVisibility() != 0) {
                M.i.c(this.f13092x, C3290b.U() ? 0 : 3, 60, 150);
                this.f13081l.setVisibility(8);
                return;
            }
            return;
        }
        if (id2 != R.id.scope_adjust_adverse_button) {
            return;
        }
        String[] strArrSplit = this.f13075f.getComponentValue(this.mCurrentMode).split(":");
        if (this.f13090u.r(strArrSplit[1], strArrSplit[0], Float.parseFloat(strArrSplit[0]) < Float.parseFloat(strArrSplit[1]), true)) {
            this.f13075f.setComponentValue(this.mCurrentMode, strArrSplit[1] + ":" + strArrSplit[0]);
        }
    }

    @Override // com.android.camera.fragment.BaseFragment
    /* JADX INFO: renamed from: onExclusionCallback */
    public final void lambda$exclusiveRequest$1(boolean z4) {
        super.lambda$exclusiveRequest$1(z4);
        if (z4) {
            InterfaceC1084n.impl().ifPresent(new Zc.c(3));
        }
        showSlideMaskView(z4);
    }

    @Override // i2.InterfaceC2753i
    public final void onManuallyDataChanged(String str, int i10) {
        if (this.f13092x.getVisibility() == 0) {
            String strI = this.f13076g.i(str);
            this.f13076g.setComponentValue(this.mCurrentMode, strI);
            Log.d(this.TAG, N2.g("onManuallyDataChanged(): speed = ", str), new Object[0]);
            G4.a.e("attr_zoom_speed", strI, "slide", "none");
            return;
        }
        String leftZoomRatio = this.f13090u.getLeftZoomRatio();
        String rightZoomRatio = this.f13090u.getRightZoomRatio();
        InterfaceC1098u0.impl().ifPresent(new f(str, i10, 0));
        this.f13075f.setComponentValue(this.mCurrentMode, leftZoomRatio + ":" + rightZoomRatio);
        String str2 = this.TAG;
        StringBuilder sbG = P.g("onManuallyDataChanged(): leftZoomRatio = ", leftZoomRatio, " rightZoomRatio = ", rightZoomRatio, " zoomValue = ");
        sbG.append(str);
        Log.d(str2, sbG.toString(), new Object[0]);
    }

    @Override // i2.InterfaceC2753i
    public final void onZoomItemSlideOn(int i10, boolean z4, int i11) {
        if (this.f13090u.getVisibility() == 0 || this.f13092x.getVisibility() == 0) {
            if (z4) {
                C1439d.f().n();
            } else {
                C1439d.f().d();
            }
        }
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideAnimateElement(int i10, List<Completable> list, int i11) {
        Log.d(this.TAG, C0644w3.i("provideAnimateElement(): resetType = ", i11), new Object[0]);
        if (i11 == 8 || i11 == 2 || i11 == 4 || i11 == 16) {
            onBackEvent(6);
        }
        super.provideAnimateElement(i10, list, i11);
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideRotateItem(List<View> list, int i10) {
        super.provideRotateItem(list, i10);
        ZoomViewMM zoomViewMM = this.f13092x;
        if (zoomViewMM != null) {
            zoomViewMM.setRotate(i10);
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment
    @JacocoIgnore(ignore = false, key = "isPadOrFoldingPhone", type = 0)
    public final void updateLayout4GalleryMode(View view, @Nullable Bundle bundle) {
        super.updateLayout4GalleryMode(view, bundle);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f13074c.getLayoutParams();
        layoutParams.height = -2;
        layoutParams.width = -1;
        layoutParams.gravity = 81;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.f13081l.getLayoutParams();
        layoutParams2.height = getResources().getDimensionPixelSize(R.dimen.bh_);
        layoutParams2.width = -1;
        layoutParams2.gravity = 81;
        this.f13081l.setOrientation(0);
        this.f13088s.setRotation(0.0f);
        ViewGroup.LayoutParams layoutParams3 = this.f13088s.getLayoutParams();
        layoutParams3.width = -2;
        layoutParams3.height = -1;
        ViewGroup.LayoutParams layoutParams4 = this.f13082m.getLayoutParams();
        ViewGroup.LayoutParams layoutParams5 = this.f13085p.getLayoutParams();
        layoutParams4.width = 0;
        layoutParams4.height = -1;
        layoutParams5.width = 0;
        layoutParams5.height = -1;
        LinearLayoutManagerWrapper linearLayoutManagerWrapper = new LinearLayoutManagerWrapper(this.f13073a, 0, false, "cinematic_dolly_list");
        this.f13078i = linearLayoutManagerWrapper;
        this.d.setLayoutManager(linearLayoutManagerWrapper);
        FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) this.f13090u.getLayoutParams();
        layoutParams6.height = this.f13073a.getResources().getDimensionPixelSize(R.dimen.dhr);
        layoutParams6.width = C3290b.l() - this.f13073a.getResources().getDimensionPixelSize(R.dimen.bhq);
        this.f13090u.setPadding(this.f13073a.getResources().getDimensionPixelSize(R.dimen.bhr), 0, this.f13073a.getResources().getDimensionPixelSize(R.dimen.bhs), 0);
        layoutParams6.gravity = 8388691;
        layoutParams6.leftMargin = 0;
        layoutParams6.bottomMargin = 0;
        layoutParams6.topMargin = 0;
        layoutParams6.setMarginStart(this.f13073a.getResources().getDimensionPixelSize(R.dimen.bhq));
        this.f13090u.setLayoutParams(layoutParams6);
        HorizontalScopeZoomView horizontalScopeZoomView = this.f13090u;
        AbstractC1571c.b bVar = AbstractC1571c.b.f16843a;
        horizontalScopeZoomView.setLayoutType(bVar);
        FrameLayout.LayoutParams layoutParams7 = (FrameLayout.LayoutParams) this.f13091w.getLayoutParams();
        layoutParams7.leftMargin = this.f13073a.getResources().getDimensionPixelSize(R.dimen.bhv);
        layoutParams7.gravity = 16;
        FrameLayout.LayoutParams layoutParams8 = (FrameLayout.LayoutParams) ((FrameLayout) this.f13092x.getParent()).getLayoutParams();
        layoutParams8.leftMargin = 0;
        layoutParams8.height = this.f13073a.getResources().getDimensionPixelSize(R.dimen.dhr);
        layoutParams8.width = C3290b.l();
        this.f13092x.setLayoutParams(layoutParams8);
        this.f13092x.setLayoutType(bVar);
        FrameLayout.LayoutParams layoutParams9 = (FrameLayout.LayoutParams) ((FrameLayout) this.d.getParent()).getLayoutParams();
        layoutParams9.width = -2;
        layoutParams9.leftMargin = 0;
        layoutParams9.gravity = 49;
        r5.c.c(C3290b.z() - C3290b.w(), this.b);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    @JacocoIgnore(ignore = false, key = "isPadOrFoldingPhone", type = 0)
    public final void updateLayout4LaptopMode(View view, @Nullable Bundle bundle) {
        super.updateLayout4LaptopMode(view, bundle);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f13074c.getLayoutParams();
        layoutParams.height = -2;
        layoutParams.width = -1;
        layoutParams.gravity = 81;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.f13081l.getLayoutParams();
        layoutParams2.height = getResources().getDimensionPixelSize(R.dimen.bh_);
        layoutParams2.width = -1;
        layoutParams2.gravity = 81;
        this.f13081l.setOrientation(0);
        this.f13088s.setRotation(0.0f);
        ViewGroup.LayoutParams layoutParams3 = this.f13088s.getLayoutParams();
        layoutParams3.width = -2;
        layoutParams3.height = -1;
        ViewGroup.LayoutParams layoutParams4 = this.f13082m.getLayoutParams();
        ViewGroup.LayoutParams layoutParams5 = this.f13085p.getLayoutParams();
        layoutParams4.width = 0;
        layoutParams4.height = -1;
        layoutParams5.width = 0;
        layoutParams5.height = -1;
        LinearLayoutManagerWrapper linearLayoutManagerWrapper = new LinearLayoutManagerWrapper(this.f13073a, 0, false, "cinematic_dolly_list");
        this.f13078i = linearLayoutManagerWrapper;
        this.d.setLayoutManager(linearLayoutManagerWrapper);
        FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) this.f13090u.getLayoutParams();
        layoutParams6.height = this.f13073a.getResources().getDimensionPixelSize(R.dimen.dhr);
        layoutParams6.width = C3290b.l() - this.f13073a.getResources().getDimensionPixelSize(R.dimen.bhq);
        this.f13090u.setPadding(this.f13073a.getResources().getDimensionPixelSize(R.dimen.bhr), 0, this.f13073a.getResources().getDimensionPixelSize(R.dimen.bhs), 0);
        layoutParams6.gravity = 8388691;
        layoutParams6.leftMargin = 0;
        layoutParams6.bottomMargin = 0;
        layoutParams6.topMargin = 0;
        layoutParams6.setMarginStart(this.f13073a.getResources().getDimensionPixelSize(R.dimen.bhq));
        this.f13090u.setLayoutParams(layoutParams6);
        HorizontalScopeZoomView horizontalScopeZoomView = this.f13090u;
        AbstractC1571c.b bVar = AbstractC1571c.b.f16843a;
        horizontalScopeZoomView.setLayoutType(bVar);
        FrameLayout.LayoutParams layoutParams7 = (FrameLayout.LayoutParams) this.f13091w.getLayoutParams();
        layoutParams7.leftMargin = this.f13073a.getResources().getDimensionPixelSize(R.dimen.bhv);
        layoutParams7.gravity = 16;
        FrameLayout.LayoutParams layoutParams8 = (FrameLayout.LayoutParams) ((FrameLayout) this.f13092x.getParent()).getLayoutParams();
        layoutParams8.leftMargin = 0;
        layoutParams8.height = this.f13073a.getResources().getDimensionPixelSize(R.dimen.dhr);
        layoutParams8.width = C3290b.l();
        this.f13092x.setLayoutParams(layoutParams8);
        this.f13092x.setLayoutType(bVar);
        FrameLayout.LayoutParams layoutParams9 = (FrameLayout.LayoutParams) ((FrameLayout) this.d.getParent()).getLayoutParams();
        layoutParams9.width = -2;
        layoutParams9.leftMargin = 0;
        layoutParams9.gravity = 49;
        r5.c.c(C3290b.z(), this.b);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateView(View view, @Nullable Bundle bundle) {
        super.updateView(view, bundle);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        layoutParams.height = getHeight();
        layoutParams.width = -1;
        r5.c.c(C3290b.z() - C3290b.w(), this.b);
        ViewGroup.LayoutParams layoutParams2 = this.f13074c.getLayoutParams();
        layoutParams2.height = -1;
        layoutParams2.width = -1;
        this.f13078i = new LinearLayoutManagerWrapper(this.f13073a, 0, false, "cinematic_dolly_list");
        new LinearLayoutManagerWrapper(this.f13073a, 0, false, "speed_adjust_view").setScrollEnabled(false);
        this.d.setLayoutManager(this.f13078i);
        this.f13090u.setPadding(this.f13073a.getResources().getDimensionPixelSize(R.dimen.bhr), 0, this.f13073a.getResources().getDimensionPixelSize(R.dimen.bhs), 0);
        this.f13090u.setLayoutType(AbstractC1571c.b.f16843a);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateView4Flip(View view, @Nullable Bundle bundle, boolean z4) {
        super.updateView4Flip(view, bundle, z4);
        r5.c.c(C3290b.z() - (z4 ? 0 : C3290b.w()), this.b);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateView4Normal(View view, @Nullable Bundle bundle) {
        super.updateView4Normal(view, bundle);
        r5.c.c(C3290b.z() - C3290b.w(), this.b);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    @JacocoIgnore(ignore = false, key = "isPadOrFoldingPhone", type = 0)
    public final void updateView4Pad(View view, @Nullable Bundle bundle) {
        int i10;
        int dimensionPixelSize;
        int i11;
        int dimensionPixelSize2;
        super.updateView4Pad(view, bundle);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        layoutParams.height = -1;
        layoutParams.width = -1;
        layoutParams.leftMargin = 0;
        layoutParams.bottomMargin = 0;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.f13074c.getLayoutParams();
        layoutParams2.height = -2;
        layoutParams2.width = -2;
        layoutParams2.gravity = 16;
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.f13081l.getLayoutParams();
        layoutParams3.height = -1;
        layoutParams3.width = getResources().getDimensionPixelSize(R.dimen.bha);
        layoutParams3.gravity = 16;
        this.f13081l.setOrientation(1);
        ViewGroup.LayoutParams layoutParams4 = this.f13082m.getLayoutParams();
        ViewGroup.LayoutParams layoutParams5 = this.f13085p.getLayoutParams();
        layoutParams4.height = 0;
        layoutParams4.width = -1;
        layoutParams5.height = 0;
        layoutParams5.width = -1;
        this.f13088s.setRotation(90.0f);
        ViewGroup.LayoutParams layoutParams6 = this.f13088s.getLayoutParams();
        layoutParams6.width = -1;
        layoutParams6.height = -2;
        LinearLayoutManagerWrapper linearLayoutManagerWrapper = new LinearLayoutManagerWrapper(this.f13073a, 1, true, "cinematic_dolly_list");
        this.f13078i = linearLayoutManagerWrapper;
        this.d.setLayoutManager(linearLayoutManagerWrapper);
        FrameLayout.LayoutParams layoutParams7 = (FrameLayout.LayoutParams) ((FrameLayout) this.d.getParent()).getLayoutParams();
        layoutParams7.bottomMargin = 0;
        layoutParams7.width = this.f13073a.getResources().getDimensionPixelSize(R.dimen.bhm);
        layoutParams7.gravity = 8388627;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f13090u.getLayoutParams();
        marginLayoutParams.height = this.f13073a.getResources().getDimensionPixelSize(R.dimen.bhp);
        marginLayoutParams.width = this.f13073a.getResources().getDimensionPixelSize(R.dimen.d6d);
        marginLayoutParams.setMargins(0, 0, 0, this.f13073a.getResources().getDimensionPixelSize(R.dimen.d8d));
        this.f13090u.setPadding(0, this.f13073a.getResources().getDimensionPixelSize(R.dimen.cc9), 0, this.f13073a.getResources().getDimensionPixelSize(R.dimen.cc9));
        HorizontalScopeZoomView horizontalScopeZoomView = this.f13090u;
        AbstractC1571c.b bVar = AbstractC1571c.b.b;
        horizontalScopeZoomView.setLayoutType(bVar);
        FrameLayout.LayoutParams layoutParams8 = (FrameLayout.LayoutParams) this.f13091w.getLayoutParams();
        layoutParams8.topMargin = 0;
        layoutParams8.leftMargin = this.f13073a.getResources().getDimensionPixelSize(R.dimen.bhh);
        layoutParams8.gravity = 80;
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.f13092x.getLayoutParams();
        marginLayoutParams2.height = this.f13073a.getResources().getDimensionPixelSize(R.dimen.bhp);
        marginLayoutParams2.width = this.f13073a.getResources().getDimensionPixelSize(R.dimen.d6d);
        this.f13092x.setLayoutType(bVar);
        ah();
        if (C3294f.f28108n) {
            i10 = C3290b.p(4).left;
            dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.bho);
        } else {
            i10 = C3290b.p(1).left;
            dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.bhn);
        }
        marginLayoutParams.leftMargin = i10 - dimensionPixelSize;
        if (C3294f.f28108n) {
            i11 = C3290b.p(4).left;
            dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.bho);
        } else {
            i11 = C3290b.p(1).left;
            dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.bhn);
        }
        marginLayoutParams2.leftMargin = i11 - dimensionPixelSize2;
    }
}
