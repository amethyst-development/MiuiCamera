package com.android.camera.fragment;

import A.C0555e3;
import A.C0628t2;
import A.C0644w3;
import A.N2;
import A.b4;
import A3.C0693i0;
import A3.C0741x1;
import L0.C0927t;
import V1.C1056g;
import V3.e1;
import V3.i1;
import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.MutableLiveData;
import androidx.view.Observer;
import c5.C1426a;
import com.android.camera.R;
import com.android.camera.fragment.BaseFilterItemAdapter;
import com.android.camera.fragment.beauty.LinearLayoutManagerWrapper;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import com.android.camera.ui.BasePanelSnapHelper;
import com.android.camera.ui.EdgeSpringBackLayout;
import com.android.camera2.compat.theme.custom.cv.FilterSelectedIndicatorView;
import com.android.camera2.compat.theme.custom.mm.filter.MasterFilterSelectView;
import com.android.camera2.compat.theme.custom.mm.filter.StillEffectItemAdapter;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.cloudfilter.entity.CloudFilterItem;
import com.xiaomi.camera.cloudfilter.entity.FilterData;
import f0.W;
import g0.C2619b;
import io.reactivex.Completable;
import java.lang.reflect.GenericDeclaration;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import s0.C3290b;
import s0.C3294f;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class FragmentMasterFilter extends BasePanelFragment implements View.OnClickListener, BaseFilterItemAdapter.c, MasterFilterSelectView.onFilterChangeListener {
    public Integer b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public FilterSelectedIndicatorView f13389c;
    public TextView d;
    public TextView e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public EdgeSpringBackLayout f13390f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public FrameLayout f13391g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public MasterFilterSelectView f13392h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public StillEffectItemAdapter f13393i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public W f13394j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public LinearLayoutManagerWrapper f13395k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f13396l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f13397m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public ArrayList f13398n;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f13401q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f13402r;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f13388a = -1;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f13399o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f13400p = 0;

    public class a extends RecyclerView.OnScrollListener {
    }

    public final ViewGroup.LayoutParams Cf(View view, Context context, boolean z4) {
        if (view == null) {
            return null;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.width = context.getResources().getDimensionPixelSize(R.dimen.bv5);
        layoutParams.height = context.getResources().getDimensionPixelSize(R.dimen.bv1);
        if (view instanceof CardView) {
            ((CardView) view).setRadius(context.getResources().getDimensionPixelSize(R.dimen.bv0));
        }
        layoutParams.width = context.getResources().getDimensionPixelSize(R.dimen.buz);
        layoutParams.height = getResources().getDimensionPixelSize(R.dimen.ddc) + ((int) (getResources().getDimensionPixelSize(R.dimen.dvv) * 1.5f));
        if (z4) {
            ((FrameLayout.LayoutParams) layoutParams).bottomMargin = context.getResources().getDimensionPixelSize(R.dimen.ce6);
        } else {
            ((FrameLayout.LayoutParams) layoutParams).bottomMargin = context.getResources().getDimensionPixelSize(R.dimen.bux);
        }
        return layoutParams;
    }

    @JacocoForceIgnore
    @SuppressLint({"RestrictedApi"})
    public final void Eg(int i10) {
        if (i10 < 0) {
            Log.w(this.TAG, C0644w3.i("setCloudItemText fail, pos is ", i10), new Object[0]);
            return;
        }
        ArrayList arrayList = (ArrayList) this.f13394j.getItems();
        if (arrayList.isEmpty()) {
            return;
        }
        com.android.camera.data.data.b bVar = ((com.android.camera.data.data.d) arrayList.get(i10)).f12792a;
        if (TextUtils.isEmpty(bVar.f12789k)) {
            TextView textView = this.e;
            BaseFilterItemAdapter.setCloudItemStringRes(textView, textView, bVar, new androidx.constraintlayout.core.state.a(this));
            return;
        }
        String str = bVar.f12789k;
        TextView textView2 = this.d;
        if (textView2 != null) {
            textView2.setText(str);
        }
    }

    @JacocoIgnore(ignore = false, key = "!isSupportThemeCV", type = 0)
    @SuppressLint({"RestrictedApi"})
    public final void Yf(int i10, int i11) {
        W w5;
        W w10;
        if (this.f13393i == null) {
            return;
        }
        if (i10 > -1 && C0628t2.f402f.d && (w10 = this.f13394j) != null) {
            if (P0.f.f(((com.android.camera.data.data.d) ((ArrayList) w10.getItems()).get(i10)).f12804p)) {
                RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = this.f13392h.findViewHolderForAdapterPosition(i10);
                com.android.camera.data.data.b bVar = ((com.android.camera.data.data.d) ((ArrayList) this.f13394j.getItems()).get(i10)).f12792a;
                if (viewHolderFindViewHolderForAdapterPosition == null) {
                    return;
                } else {
                    BaseFilterItemAdapter.setCloudItemStringRes(viewHolderFindViewHolderForAdapterPosition.itemView, this.e, bVar, new X0.d(2, this, viewHolderFindViewHolderForAdapterPosition));
                }
            } else {
                int i12 = ((com.android.camera.data.data.d) ((ArrayList) this.f13394j.getItems()).get(i10)).f12799k;
                RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition2 = this.f13392h.findViewHolderForAdapterPosition(i10);
                if (viewHolderFindViewHolderForAdapterPosition2 != null) {
                    View view = viewHolderFindViewHolderForAdapterPosition2.itemView;
                    if (i12 <= 0) {
                        i12 = R.string.fow;
                    }
                    view.setContentDescription(getString(i12));
                }
            }
        }
        if (i11 <= -1 || !C0628t2.f402f.d || (w5 = this.f13394j) == null) {
            return;
        }
        if (P0.f.f(((com.android.camera.data.data.d) ((ArrayList) w5.getItems()).get(i11)).f12804p)) {
            RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition3 = this.f13392h.findViewHolderForAdapterPosition(i11);
            com.android.camera.data.data.b bVar2 = ((com.android.camera.data.data.d) ((ArrayList) this.f13394j.getItems()).get(i11)).f12792a;
            if (viewHolderFindViewHolderForAdapterPosition3 == null) {
                return;
            }
            BaseFilterItemAdapter.setCloudItemStringRes(viewHolderFindViewHolderForAdapterPosition3.itemView, this.e, bVar2, new C(this, viewHolderFindViewHolderForAdapterPosition3));
            return;
        }
        int i13 = ((com.android.camera.data.data.d) ((ArrayList) this.f13394j.getItems()).get(i11)).f12799k;
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition4 = this.f13392h.findViewHolderForAdapterPosition(i11);
        if (viewHolderFindViewHolderForAdapterPosition4 == null || !isAdded()) {
            return;
        }
        this.f13393i.setAccessible(viewHolderFindViewHolderForAdapterPosition4.itemView, i13, true, false);
    }

    public final void ah(int i10, String str, boolean z4) {
        Integer numValueOf = Integer.valueOf(str);
        int iIntValue = numValueOf.intValue();
        selectItem(i10 + 1);
        V3.B bA = V3.B.a();
        if (bA == null) {
            Log.e(this.TAG, "onItemSelected: configChanges = null, set filterId to HAL", new Object[0]);
            if (z4 || !getIsInModeChanging()) {
                return;
            }
            this.b = numValueOf;
            return;
        }
        try {
            bA.J8(iIntValue);
        } catch (IndexOutOfBoundsException | NumberFormatException e) {
            Log.e(this.TAG, "invalid filter id: " + e.getMessage(), new Object[0]);
        }
    }

    @Override // com.android.camera.fragment.BaseFilterItemAdapter.c
    public final int getCurrentIndex() {
        return this.f13400p - 1;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public final int getB() {
        return 16777207;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    @JacocoIgnore(ignore = false, key = "!isSupportThemeCV", type = 0)
    public final int getLayoutResourceId() {
        return R.layout.ec3;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "FragmentMasterFilter";
    }

    @Override // com.android.camera2.compat.theme.custom.mm.filter.MasterFilterSelectView.onFilterChangeListener
    public final int getOnClickIndex() {
        return this.f13400p;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    @JacocoIgnore(ignore = false, key = "!isSupportThemeCV", type = 0)
    public final void initView(@NonNull View view) {
        T9.b bVarI;
        GenericDeclaration genericDeclaration;
        super.initView(view);
        if (this.mCurrentMode != 164) {
            r5.c.b(view);
        } else if (C3290b.b()) {
            r5.c.a((C3290b.i() * 4) / 3, view);
        } else {
            r5.c.a(C3290b.h(), view);
        }
        this.f13391g = (FrameLayout) view;
        boolean z4 = C3593b.f29847h;
        this.f13397m = C3593b.C0436b.f29857a.e.d7();
        if (b0.J.j(this.mCurrentMode)) {
            bVarI = Z.a.a();
            genericDeclaration = b0.J.class;
        } else {
            bVarI = Z.a.i();
            genericDeclaration = W.class;
        }
        W w5 = (W) bVarI.v(genericDeclaration);
        this.f13394j = w5;
        if (this.f13397m) {
            this.f13398n = new ArrayList();
            this.f13394j.mapToCloudItems(this.mCurrentMode, S0.i.b());
            ((ArrayList) this.f13394j.getItems()).forEach(new C0693i0(this, 8));
            S0.r.b.observe(this, new Observer() { // from class: com.android.camera.fragment.E
                @Override // androidx.view.Observer
                public final void onChanged(Object obj) {
                    ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) obj;
                    FragmentMasterFilter fragmentMasterFilter = this.f13296a;
                    fragmentMasterFilter.getClass();
                    if (concurrentHashMap.isEmpty()) {
                        return;
                    }
                    S0.i.a(concurrentHashMap);
                    C2619b c2619bJ = Z.a.j();
                    c2619bJ.f();
                    c2619bJ.q("CLOUD_FILTER", C0555e3.f292a.toJson(concurrentHashMap));
                    c2619bJ.b();
                    fragmentMasterFilter.f13394j.mapToCloudItems(fragmentMasterFilter.mCurrentMode, concurrentHashMap);
                    fragmentMasterFilter.f13398n.clear();
                    ((ArrayList) fragmentMasterFilter.f13394j.getItems()).forEach(new C0741x1(fragmentMasterFilter, 17));
                    fragmentMasterFilter.f13393i.updateData(fragmentMasterFilter.f13394j);
                }
            });
        } else {
            w5.initItems(this.mCurrentMode);
        }
        this.e = (TextView) view.findViewById(R.id.filter_title);
        EdgeSpringBackLayout edgeSpringBackLayout = (EdgeSpringBackLayout) view.findViewById(R.id.master_filter_spring_layout);
        this.f13390f = edgeSpringBackLayout;
        edgeSpringBackLayout.setScrollOrientation(C3290b.U() ? 2 : 1);
        FilterSelectedIndicatorView filterSelectedIndicatorView = (FilterSelectedIndicatorView) view.findViewById(R.id.effect_item_selected_indicator);
        this.f13389c = filterSelectedIndicatorView;
        if (filterSelectedIndicatorView != null) {
            filterSelectedIndicatorView.setSelectedIndicatorViewColor(Y.a.f10219f.h() ? com.android.camera.data.data.o.x() : -1);
        }
        this.d = (TextView) view.findViewById(R.id.master_filter_text_view);
        this.f13391g.setClipChildren(false);
        this.f13389c.setLayoutParams(Cf(this.f13389c, getContext(), false));
        String componentValue = this.f13394j.getComponentValue(this.mCurrentMode);
        int iFindIndexOfValue = this.f13394j.findIndexOfValue(componentValue);
        MasterFilterSelectView masterFilterSelectView = (MasterFilterSelectView) view.findViewById(R.id.master_filter_list);
        this.f13392h = masterFilterSelectView;
        masterFilterSelectView.setFocusable(false);
        this.f13392h.setClipChildren(false);
        this.f13392h.setContentDescription(getString(R.string.f44));
        Context context = getContext();
        this.f13401q = C3290b.l();
        this.f13402r = context.getResources().getDimensionPixelSize(R.dimen.bv3);
        StillEffectItemAdapter stillEffectItemAdapter = new StillEffectItemAdapter(getContext(), this.f13394j, false, false);
        this.f13393i = stillEffectItemAdapter;
        stillEffectItemAdapter.setOnClickListener(this);
        this.f13393i.setOnEffectItemListener(this);
        if (P0.f.f(componentValue)) {
            Eg(iFindIndexOfValue);
        } else {
            String itemText = this.f13393i.getItemText(iFindIndexOfValue + 1);
            TextView textView = this.d;
            if (textView != null) {
                textView.setText(itemText);
            }
        }
        LinearLayoutManagerWrapper linearLayoutManagerWrapper = new LinearLayoutManagerWrapper(getContext(), 0, false, "master_filter_list");
        this.f13395k = linearLayoutManagerWrapper;
        this.f13392h.setLayoutManager(linearLayoutManagerWrapper);
        this.f13392h.setAdapter(this.f13393i);
        this.f13392h.addOnScrollListener(new a());
        DefaultItemAnimator defaultItemAnimator = new DefaultItemAnimator();
        defaultItemAnimator.setChangeDuration(150L);
        defaultItemAnimator.setMoveDuration(150L);
        defaultItemAnimator.setAddDuration(150L);
        this.f13392h.setItemAnimator(defaultItemAnimator);
        this.f13388a = 1;
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void notifyDataChanged(int i10, int i11) {
        super.notifyDataChanged(i10, i11);
        Integer num = this.b;
        if (num != null) {
            int iIntValue = num.intValue();
            this.b = null;
            V3.B bA = V3.B.a();
            if (bA != null) {
                try {
                    bA.J8(iIntValue);
                } catch (IndexOutOfBoundsException | NumberFormatException e) {
                    Log.e(this.TAG, "invalid filter id: " + e.getMessage(), new Object[0]);
                }
            }
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment, com.android.camera.fragment.InterfaceC1480a
    @JacocoIgnore(ignore = false, key = "isSupportFlashScreenHalo", type = 0)
    public final void notifyThemeChanged(int i10, int i11) {
        StillEffectItemAdapter stillEffectItemAdapter = this.f13393i;
        if (stillEffectItemAdapter != null) {
            stillEffectItemAdapter.notifyDataSetChanged();
        }
        FilterSelectedIndicatorView filterSelectedIndicatorView = this.f13389c;
        if (filterSelectedIndicatorView != null) {
            filterSelectedIndicatorView.setSelectedIndicatorViewColor(Y.a.f10219f.h() ? com.android.camera.data.data.o.x() : -1);
        }
    }

    @Override // android.view.View.OnClickListener
    @JacocoIgnore(ignore = false, key = "!isSupportThemeCV", type = 0)
    public final void onClick(View view) {
        W w5;
        boolean z4;
        Log.d(this.TAG, "onClick: ", new Object[0]);
        if (!this.f13392h.isEnabled() || (w5 = this.f13394j) == null) {
            return;
        }
        w5.getItems();
        if (Z3.a.b()) {
            return;
        }
        int iIntValue = ((Integer) view.getTag()).intValue();
        Log.d(this.TAG, A.O.c(new StringBuilder("click to change index, mCurIndex = "), this.f13400p, iIntValue, ", newIndex = "), new Object[0]);
        if (this.f13400p == iIntValue) {
            if (C0628t2.f402f.d && isAdded()) {
                view.sendAccessibilityEvent(32768);
            }
            z4 = this.f13397m && this.f13396l && Eh.a.d();
            if (!z4) {
                return;
            }
        } else {
            z4 = false;
        }
        BasePanelSnapHelper snapHelper = this.f13392h.getSnapHelper();
        if (snapHelper != null) {
            if (iIntValue != this.f13400p || z4) {
                this.f13392h.setOnclickStatus(true);
                int[] iArrCalculateDistanceToFinalSnap = snapHelper.calculateDistanceToFinalSnap(this.f13392h.getLayoutManager(), view);
                this.f13392h.smoothScrollBy(iArrCalculateDistanceToFinalSnap[0], iArrCalculateDistanceToFinalSnap[1], new Ui.g());
                onFilterItemChange(iIntValue - 1, true);
            }
        }
    }

    @Override // com.android.camera2.compat.theme.custom.mm.filter.MasterFilterSelectView.onFilterChangeListener
    public final void onFilterItemChange(final int i10, final boolean z4) {
        if (this.f13397m) {
            Eg(i10);
        } else {
            String itemText = this.f13393i.getItemText(i10 + 1);
            TextView textView = this.d;
            if (textView != null) {
                textView.setText(itemText);
            }
        }
        String str = this.TAG;
        StringBuilder sb2 = new StringBuilder("onItemSelected: index = ");
        sb2.append(i10);
        sb2.append(", fromClick = ");
        sb2.append(z4);
        sb2.append(", mCurrentMode = ");
        sb2.append(this.mCurrentMode);
        sb2.append(", DataRepository.dataItemGlobal().getCurrentMode() = ");
        e0.q qVarF = Z.a.f();
        sb2.append(qVarF.B(qVarF.f21573r));
        LogU.i(str, sb2.toString());
        final String str2 = ((com.android.camera.data.data.d) ((ArrayList) this.f13394j.getItems()).get(i10)).f12804p;
        if (P0.f.f(str2)) {
            com.android.camera.data.data.d dVar = (com.android.camera.data.data.d) ((ArrayList) this.f13394j.getItems()).get(i10);
            com.android.camera.data.data.b bVar = dVar.f12792a;
            int i11 = Integer.parseInt(str2);
            int iD = P9.B.d(7, 0);
            int i12 = bVar.f12782a;
            if (i12 == 17 || i12 == 0 || i11 == iD) {
                ah(i10, str2, z4);
            } else if (Eh.a.d()) {
                this.f13396l = false;
                if (!this.f13398n.isEmpty()) {
                    S0.j.a(dVar, (MutableLiveData) this.f13398n.get(i10));
                    ((MutableLiveData) this.f13398n.get(i10)).observe(this, new Observer() { // from class: com.android.camera.fragment.D
                        @Override // androidx.view.Observer
                        public final void onChanged(Object obj) {
                            com.android.camera.data.data.d dVar2 = (com.android.camera.data.data.d) obj;
                            FragmentMasterFilter fragmentMasterFilter = this.f13277a;
                            fragmentMasterFilter.getClass();
                            Map<Integer, List<FilterData<CloudFilterItem>>> mapB = S0.i.b();
                            fragmentMasterFilter.f13392h.getItemAnimator().endAnimations();
                            StillEffectItemAdapter stillEffectItemAdapter = fragmentMasterFilter.f13393i;
                            W w5 = fragmentMasterFilter.f13394j;
                            int i13 = i10;
                            stillEffectItemAdapter.updateDataItem(w5, i13 + 1);
                            if (dVar2.f12792a.f12782a == 17) {
                                Iterator<Integer> it = mapB.keySet().iterator();
                                while (it.hasNext()) {
                                    mapB.get(it.next()).stream().filter(new C0927t(dVar2, 4)).forEach(new i1(9));
                                }
                                C2619b c2619bJ = Z.a.j();
                                c2619bJ.f();
                                c2619bJ.q("CLOUD_FILTER", C0555e3.f292a.toJson(mapB));
                                c2619bJ.b();
                                fragmentMasterFilter.ah(i13, str2, z4);
                            }
                        }
                    });
                }
            } else {
                this.f13396l = true;
                selectItem(i10 + 1);
                b4.c(getContext(), R.string.fqc, false);
            }
        } else {
            int i13 = ((com.android.camera.data.data.d) ((ArrayList) this.f13394j.getItems()).get(i10)).f12799k;
            if (i13 > 0) {
                String str3 = this.TAG;
                StringBuilder sbI = A.N.i("onItemSelected: filterId = ", str2, " filterName = ");
                sbI.append(Global.getApplication().getString(i13));
                LogU.i(str3, sbI.toString());
            }
            ah(i10, str2, z4);
        }
        e1.impl().ifPresent(new Uc.b(10));
    }

    @Override // com.android.camera2.compat.theme.custom.mm.filter.MasterFilterSelectView.onFilterChangeListener
    public final void onFilterStatsTracked(int i10, boolean z4) {
        ArrayList arrayList = (ArrayList) this.f13394j.getItems();
        if (i10 >= arrayList.size() || i10 < 0) {
            Log.e(this.TAG, "onFilterStatsTracked ArrayIndexOutOfBoundsException", new Object[0]);
            return;
        }
        String str = ((com.android.camera.data.data.d) arrayList.get(i10)).f12804p;
        try {
            if (P0.f.f(str)) {
                G4.a.e("attr_filter", ((com.android.camera.data.data.d) arrayList.get(i10)).f12792a.f12785g, z4 ? "click" : "slide", "icon");
            } else {
                G4.a.e("attr_filter", C1426a.c(Integer.parseInt(str)), z4 ? "click" : "slide", "icon");
            }
        } catch (NumberFormatException unused) {
            Log.e(this.TAG, "onFilterStatsTracked format error", new Object[0]);
        }
    }

    @Override // com.android.camera.fragment.BasePanelFragment, com.android.camera.fragment.BaseFragment, com.android.camera.fragment.AbstractFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        if (this.f13393i != null) {
            com.android.camera.data.data.h.U();
            e0.q qVarF = Z.a.f();
            int iB = qVarF.B(qVarF.f21573r);
            String componentValue = (b0.J.j(iB) ? (b0.J) Z.a.a().v(b0.J.class) : (W) Z.a.i().v(W.class)).getComponentValue(iB);
            int iFindIndexOfValue = this.f13394j.findIndexOfValue(componentValue);
            if (iFindIndexOfValue == -1) {
                Log.w(this.TAG, N2.g("invalid filter ", componentValue), new Object[0]);
                iFindIndexOfValue = 0;
            }
            int i10 = iFindIndexOfValue + 1;
            StillEffectItemAdapter stillEffectItemAdapter = this.f13393i;
            if (stillEffectItemAdapter != null) {
                this.f13400p = i10;
                int i11 = (this.f13401q / 2) - (this.f13402r / 2);
                stillEffectItemAdapter.notifyDataSetChanged();
                this.f13395k.scrollToPositionWithOffset(i10, i11);
            }
        }
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideAnimateElement(int i10, List<Completable> list, int i11) {
        super.provideAnimateElement(i10, list, i11);
        if (this.f13388a == -1 || (i11 & 256) == 256 || i11 == 64) {
            return;
        }
        onBackEvent(4);
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    @JacocoIgnore(ignore = false, key = "!isSupportThemeCV", type = 0)
    public final void provideRotateItem(List<View> list, int i10) {
        TextView textView;
        super.provideRotateItem(list, i10);
        if (C3290b.S() && (textView = this.d) != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) textView.getLayoutParams();
            layoutParams.width = getResources().getDimensionPixelSize(R.dimen.bv9);
            layoutParams.gravity = 81;
            this.d.setGravity(17);
            layoutParams.bottomMargin = getResources().getDimensionPixelSize(R.dimen.bxu);
            if (i10 == 90) {
                this.d.setGravity(5);
                layoutParams.bottomMargin = getResources().getDimensionPixelSize(R.dimen.bv7);
            } else if (i10 == 270) {
                this.d.setGravity(3);
                layoutParams.bottomMargin = getResources().getDimensionPixelSize(R.dimen.bv7);
            }
            this.d.setRotation(i10);
        }
        if (this.f13393i == null) {
            return;
        }
        int iFindFirstVisibleItemPosition = this.f13395k.findFirstVisibleItemPosition();
        int iFindLastVisibleItemPosition = this.f13395k.findLastVisibleItemPosition();
        for (int i11 = 0; i11 < iFindFirstVisibleItemPosition; i11++) {
            this.f13393i.notifyItemChanged(i11);
        }
        while (true) {
            iFindLastVisibleItemPosition++;
            if (iFindLastVisibleItemPosition >= this.f13393i.getItemCount()) {
                return;
            } else {
                this.f13393i.notifyItemChanged(iFindLastVisibleItemPosition);
            }
        }
    }

    @JacocoIgnore(ignore = false, key = "!isSupportThemeCV", type = 0)
    public final void selectItem(int i10) {
        if (i10 != -1) {
            this.f13399o = this.f13400p;
            this.f13400p = i10;
            if (this.f13392h.getScrollState() == 1) {
                Yf(this.f13399o - 1, this.f13400p - 1);
            }
        }
    }

    @Override // com.android.camera2.compat.theme.custom.mm.filter.MasterFilterSelectView.onFilterChangeListener
    public final void setAccessibleWhenStateIdle() {
        Yf(this.f13399o - 1, this.f13400p - 1);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0122  */
    @Override // com.android.camera.fragment.AbstractFragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void updateView(View view, @Nullable Bundle bundle) {
        super.updateView(view, bundle);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f13391g.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new FrameLayout.LayoutParams(-2, -2);
        }
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) Cf(this.f13389c, getContext(), true);
        if (layoutParams2 == null) {
            layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
        }
        if (C3290b.U()) {
            int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.bv2);
            layoutParams2.gravity = 80;
            layoutParams2.bottomMargin = dimensionPixelSize;
            if (C3290b.e()) {
                boolean z4 = C3593b.f29847h;
                C3593b.C0436b.f29857a.getClass();
                if (C3594c.f29859c) {
                    if (C3294f.f28108n) {
                        layoutParams2.leftMargin = C3290b.p(0).left;
                    } else {
                        layoutParams2.leftMargin = C3290b.p(1).left;
                    }
                } else if (C3294f.f28108n) {
                    layoutParams2.leftMargin = C3290b.p(4).left;
                } else {
                    layoutParams2.leftMargin = C3290b.p(0).left;
                }
                layoutParams2.leftMargin = r5.c.j() + layoutParams2.leftMargin;
                int dimensionPixelSize2 = layoutParams2.leftMargin + ((getResources().getDimensionPixelSize(R.dimen.bv3) - layoutParams2.width) / 2);
                layoutParams2.leftMargin = dimensionPixelSize2;
                layoutParams2.rightMargin = dimensionPixelSize2;
                layoutParams.height = dimensionPixelSize * 5;
                layoutParams.gravity = 80;
                if (C3294f.f28108n) {
                    layoutParams.bottomMargin = getResources().getDimensionPixelSize(R.dimen.d44) + androidx.constraintlayout.core.a.d(0, C3294f.f28100f, 2);
                } else {
                    layoutParams.bottomMargin = getResources().getDimensionPixelSize(R.dimen.d43) + androidx.constraintlayout.core.a.d(4, C3294f.f28100f, 2);
                }
                this.f13390f.setScrollOrientation(2);
                this.f13390f.setEdgeFlags(10);
                this.f13392h.setLayoutManager(new LinearLayoutManagerWrapper(getContext(), 1, true, "master_filter_list"));
                FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.f13390f.getLayoutParams();
                layoutParams3.width = -2;
                layoutParams3.gravity = 3;
                if (C3290b.e()) {
                    boolean z7 = C3593b.f29847h;
                    C3593b.C0436b.f29857a.getClass();
                    if (C3594c.f29859c) {
                        if (C3294f.f28108n) {
                            layoutParams3.leftMargin = C3290b.p(0).left;
                        } else {
                            layoutParams3.leftMargin = C3290b.p(1).left;
                        }
                    } else if (C3294f.f28108n) {
                        layoutParams3.leftMargin = C3290b.p(4).left;
                    } else {
                        layoutParams3.leftMargin = C3290b.p(0).left;
                    }
                    int iJ = r5.c.j() + layoutParams3.leftMargin;
                    layoutParams3.leftMargin = iJ;
                    layoutParams3.rightMargin = iJ;
                    FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) this.d.getLayoutParams();
                    layoutParams4.gravity = 83;
                    layoutParams4.leftMargin = getResources().getDimensionPixelSize(R.dimen.bv8) + getResources().getDimensionPixelSize(R.dimen.bv5) + layoutParams3.leftMargin;
                    layoutParams4.bottomMargin = getResources().getDimensionPixelSize(R.dimen.bxu);
                    layoutParams4.height = -2;
                }
            }
        } else {
            layoutParams2.gravity = 81;
            layoutParams2.leftMargin = 0;
            layoutParams2.rightMargin = 0;
            layoutParams.height = -2;
            if (C3290b.S()) {
                layoutParams.height = getResources().getDimensionPixelSize(R.dimen.ce7);
            }
            layoutParams.width = -2;
            layoutParams.gravity = 81;
            if (C3290b.P()) {
                FrameLayout.LayoutParams layoutParamsA = C1056g.a(getContext(), 8, C3294f.f28108n);
                layoutParams.bottomMargin = getResources().getDimensionPixelSize(R.dimen.c1t) + layoutParamsA.bottomMargin + layoutParamsA.height;
            } else {
                layoutParams.bottomMargin = C3290b.i();
            }
            if (this.mCurrentMode == 164) {
                layoutParams.bottomMargin = getResources().getDimensionPixelSize(R.dimen.bh2) + C3290b.h();
            }
            this.f13391g.setTranslationY(0.0f);
            this.f13390f.setScrollOrientation(1);
            this.f13390f.setEdgeFlags(0);
            FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) this.f13390f.getLayoutParams();
            layoutParams5.leftMargin = 0;
            layoutParams5.rightMargin = 0;
            layoutParams5.width = -1;
            layoutParams5.gravity = 80;
            this.f13392h.setLayoutManager(new LinearLayoutManagerWrapper(getContext(), 0, false, "master_filter_list"));
            FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) this.d.getLayoutParams();
            layoutParams6.gravity = 81;
            layoutParams6.width = getResources().getDimensionPixelSize(R.dimen.bv9);
            this.d.setGravity(17);
            this.d.setRotation(getDegree());
            layoutParams6.bottomMargin = getResources().getDimensionPixelSize(R.dimen.bxu);
            if (getDegree() == 90) {
                this.d.setGravity(5);
                layoutParams6.bottomMargin = getResources().getDimensionPixelSize(R.dimen.bv7);
            } else if (getDegree() == 270) {
                this.d.setGravity(3);
                layoutParams6.bottomMargin = getResources().getDimensionPixelSize(R.dimen.bv7);
            }
            layoutParams6.leftMargin = 0;
        }
        this.f13392h.setAdapter(this.f13393i);
        this.f13391g.setLayoutParams(layoutParams);
        this.f13389c.setLayoutParams(layoutParams2);
        String componentValue = this.f13394j.getComponentValue(this.mCurrentMode);
        int iFindIndexOfValue = this.f13394j.findIndexOfValue(componentValue);
        Log.d(this.TAG, "initView currentValue " + componentValue + ", index " + iFindIndexOfValue, new Object[0]);
        this.f13392h.init(this.f13394j, iFindIndexOfValue, this);
        if (P0.f.f(componentValue)) {
            Eg(iFindIndexOfValue);
            return;
        }
        String itemText = this.f13393i.getItemText(iFindIndexOfValue + 1);
        TextView textView = this.d;
        if (textView != null) {
            textView.setText(itemText);
        }
    }
}
