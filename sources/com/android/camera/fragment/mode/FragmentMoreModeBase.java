package com.android.camera.fragment.mode;

import A.B2;
import A.C0644w3;
import A.E2;
import A.b4;
import A3.C0730u;
import A3.C2;
import Tc.f;
import V3.E0;
import V3.InterfaceC1108z0;
import V3.Y;
import V3.e1;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import c5.C1426a;
import com.android.camera.R;
import com.android.camera.data.data.d;
import com.android.camera.data.data.o;
import com.android.camera.data.observeable.RxData;
import com.android.camera.data.observeable.VMFeature;
import com.android.camera.fragment.BaseFragment;
import com.android.camera.fragment.mode.more.BaseEditCommonModeAdapter;
import com.android.camera.fragment.mode.more.DragCommonModeRecycleView;
import com.android.camera.fragment.mode.more.DragMoreModeRecycleView;
import com.android.camera.fragment.mode.more.EditDragLayout;
import com.android.camera.fragment.mode.more.ModeAdapter;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import com.android.camera.ui.ConfirmBar;
import com.android.camera.ui.ViewOnClickListenerC1580k;
import com.android.camera2.compat.theme.MiThemeCompat;
import e0.p;
import g1.C2621b;
import j2.C2788b;
import j2.C2789c;
import j2.e;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import k2.C2833f;
import k2.C2835h;
import k2.InterfaceC2832e;
import kotlin.jvm.internal.l;
import miuix.appcompat.app.AlertDialog;
import s0.C3290b;
import s0.C3294f;

/* JADX INFO: loaded from: classes2.dex */
public abstract class FragmentMoreModeBase extends BaseFragment implements InterfaceC2832e, Y, View.OnClickListener, View.OnLongClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public VMFeature f14380a;
    public AlertDialog b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public AlertDialog f14381c;
    public p e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f14382f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f14383g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public View f14384h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public FrameLayout f14385i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ConfirmBar f14386j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public EditDragLayout f14387k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public DragMoreModeRecycleView f14388l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public DragCommonModeRecycleView f14389m;
    public int d = -1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f14390n = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f14391o = false;

    public static class a implements DialogInterface.OnDismissListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WeakReference<FragmentMoreModeBase> f14392a;

        public a(FragmentMoreModeBase fragmentMoreModeBase) {
            this.f14392a = new WeakReference<>(fragmentMoreModeBase);
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public final void onDismiss(DialogInterface dialogInterface) {
            FragmentMoreModeBase fragmentMoreModeBase = this.f14392a.get();
            if (fragmentMoreModeBase == null) {
                Log.d("DialogDissmissListener", "dismiss reference null", new Object[0]);
            } else {
                LogU.i("DialogDissmissListener", "onClick showDownloadCancelDialog cancel");
                fragmentMoreModeBase.f14381c = null;
            }
        }
    }

    public static class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WeakReference<FragmentMoreModeBase> f14393a;

        public b(FragmentMoreModeBase fragmentMoreModeBase) {
            this.f14393a = new WeakReference<>(fragmentMoreModeBase);
        }

        @Override // java.lang.Runnable
        public final void run() {
            FragmentMoreModeBase fragmentMoreModeBase = this.f14393a.get();
            if (fragmentMoreModeBase == null) {
                Log.d("DownloadCancelRunnable", "cancel reference null", new Object[0]);
            } else {
                LogU.i("DownloadCancelRunnable", "onClick showDownloadCancelDialog cancel");
                fragmentMoreModeBase.f14382f = null;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0024  */
    /* JADX WARN: Type inference failed for: r6v10, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r6v12, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r6v14, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r6v16, types: [java.lang.Object, java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void Ac(FragmentMoreModeBase fragmentMoreModeBase) {
        d dVar;
        ModeAdapter modeAdapterKe;
        BaseEditCommonModeAdapter baseEditCommonModeAdapter;
        ArrayList arrayList;
        int[] iArrL = o.l();
        if (fragmentMoreModeBase.f14383g) {
            int size = fragmentMoreModeBase.e.getItems().size();
            List<d> items = fragmentMoreModeBase.e.getItems();
            Object obj = null;
            if (items.isEmpty()) {
                dVar = null;
                modeAdapterKe = fragmentMoreModeBase.ke();
                if (modeAdapterKe.f14423i.ma()) {
                    if (modeAdapterKe.d.size() == 0) {
                        ?? r62 = modeAdapterKe.d;
                        p pVar = modeAdapterKe.f14419c;
                        r62.add(pVar.getItems().get(pVar.getItems().size() - 1));
                        obj = modeAdapterKe.d;
                    } else {
                        if (modeAdapterKe.d.size() > 0) {
                            ?? r63 = modeAdapterKe.d;
                            if (Integer.parseInt(((d) r63.get(r63.size() - 1)).f12804p) != 255) {
                            }
                        }
                        obj = modeAdapterKe.d;
                    }
                }
                baseEditCommonModeAdapter = (BaseEditCommonModeAdapter) fragmentMoreModeBase.f14389m.getAdapter();
                arrayList = new ArrayList();
                if (baseEditCommonModeAdapter != null) {
                    arrayList = baseEditCommonModeAdapter.f14396a;
                }
                arrayList.add(dVar);
                arrayList.addAll(obj);
                if (size == arrayList.size()) {
                    fragmentMoreModeBase.Td();
                    Log.w(fragmentMoreModeBase.TAG, "The size were wrong after being edit ", new Object[0]);
                } else {
                    int size2 = arrayList.size();
                    int[] iArr = new int[size2];
                    for (int i10 = 0; i10 < size2; i10++) {
                        iArr[i10] = Integer.parseInt(((d) arrayList.get(i10)).f12804p);
                    }
                    fragmentMoreModeBase.e.B(true, iArr);
                    fragmentMoreModeBase.e.x(true);
                    if (fragmentMoreModeBase.getType() == 1 && !fragmentMoreModeBase.e.v(fragmentMoreModeBase.mCurrentMode)) {
                        e1.impl().ifPresent(new C2621b(4));
                        InterfaceC1108z0.impl().ifPresent(new V1.p(0));
                    }
                    fragmentMoreModeBase.Td();
                }
            } else {
                int i11 = 0;
                while (items.size() > i11 && Integer.parseInt(items.get(i11).f12804p) != 254) {
                    i11++;
                }
                if (i11 != items.size()) {
                    dVar = items.get(i11);
                }
                modeAdapterKe = fragmentMoreModeBase.ke();
                if (modeAdapterKe.f14423i.ma()) {
                }
                baseEditCommonModeAdapter = (BaseEditCommonModeAdapter) fragmentMoreModeBase.f14389m.getAdapter();
                arrayList = new ArrayList();
                if (baseEditCommonModeAdapter != null) {
                }
                arrayList.add(dVar);
                arrayList.addAll(obj);
                if (size == arrayList.size()) {
                }
            }
        }
        int[] iArrL2 = o.l();
        int i12 = 0;
        while (true) {
            if (i12 >= iArrL.length) {
                i12 = 0;
                break;
            } else if (iArrL[i12] == 254) {
                break;
            } else {
                i12++;
            }
        }
        int i13 = 0;
        while (true) {
            if (i13 >= iArrL2.length) {
                i13 = 0;
                break;
            } else if (iArrL2[i13] == 254) {
                break;
            } else {
                i13++;
            }
        }
        if (iArrL2.length <= 0 || iArrL.length <= 0) {
            return;
        }
        for (int i14 = 0; i14 < i13; i14++) {
            int i15 = 0;
            while (i15 < i12 && iArrL[i15] != iArrL2[i14]) {
                i15++;
            }
            if (i15 == i12) {
                G4.a.b(C1426a.j(iArrL2[i14]), "attr_move_to_common_mode");
            }
        }
        for (int i16 = 0; i16 < i12; i16++) {
            int i17 = 0;
            while (i17 < i13 && iArrL[i16] != iArrL2[i17]) {
                i17++;
            }
            if (i17 == i13) {
                G4.a.b(C1426a.j(iArrL[i16]), "attr_move_to_more");
            }
        }
    }

    public static void wc(FragmentMoreModeBase fragmentMoreModeBase, RxData.c cVar) {
        int i10;
        fragmentMoreModeBase.getClass();
        HashMap map = (HashMap) cVar.f12835a;
        if (fragmentMoreModeBase.isAdded()) {
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                int iIntValue = ((Integer) entry.getValue()).intValue();
                int localModeByFeatureName = VMFeature.getLocalModeByFeatureName(str);
                int scope = VMFeature.getScope(iIntValue);
                if (scope == 16) {
                    Log.d(fragmentMoreModeBase.TAG, B2.e(iIntValue, localModeByFeatureName, "onStateChange = ", ", mode = "), new Object[0]);
                    if (iIntValue != 22) {
                        switch (iIntValue) {
                            case 17:
                                int iIe = fragmentMoreModeBase.ie(localModeByFeatureName);
                                fragmentMoreModeBase.d = iIe;
                                fragmentMoreModeBase.mf(localModeByFeatureName, iIe, 0, iIntValue);
                                break;
                            case 18:
                                fragmentMoreModeBase.mf(localModeByFeatureName, fragmentMoreModeBase.ie(localModeByFeatureName), 0, iIntValue);
                                break;
                            case 19:
                                fragmentMoreModeBase.f14382f = null;
                                fragmentMoreModeBase.mf(localModeByFeatureName, fragmentMoreModeBase.d, 0, iIntValue);
                                fragmentMoreModeBase.ke().notifyDataSetChanged();
                                fragmentMoreModeBase.d = -1;
                                break;
                        }
                    } else {
                        fragmentMoreModeBase.ke().notifyDataSetChanged();
                        fragmentMoreModeBase.d = -1;
                        fragmentMoreModeBase.sf(localModeByFeatureName, true);
                    }
                } else if (scope == 256) {
                    Log.d(fragmentMoreModeBase.TAG, C0644w3.i("onStateError: ", iIntValue), new Object[0]);
                    fragmentMoreModeBase.mf(localModeByFeatureName, fragmentMoreModeBase.d, 0, iIntValue);
                    fragmentMoreModeBase.ke().notifyDataSetChanged();
                    fragmentMoreModeBase.d = -1;
                    fragmentMoreModeBase.f14382f = null;
                    AlertDialog alertDialog = fragmentMoreModeBase.f14381c;
                    if (alertDialog != null) {
                        alertDialog.dismiss();
                        fragmentMoreModeBase.f14381c = null;
                    }
                    b4.c(fragmentMoreModeBase.getContext(), R.string.fqc, false);
                } else if (scope == 4096) {
                    if (fragmentMoreModeBase.f14382f == null || (i10 = fragmentMoreModeBase.d) == -1 || i10 == -2) {
                        fragmentMoreModeBase.d = fragmentMoreModeBase.ie(localModeByFeatureName);
                        fragmentMoreModeBase.rf(str);
                    }
                    fragmentMoreModeBase.mf(localModeByFeatureName, fragmentMoreModeBase.d, VMFeature.getDownloadingProgress(iIntValue), iIntValue);
                }
            }
        }
    }

    public final void Af() {
        DragCommonModeRecycleView dragCommonModeRecycleView = this.f14389m;
        if (dragCommonModeRecycleView == null || dragCommonModeRecycleView.getAdapter() == null) {
            return;
        }
        ArrayList arrayList = ((BaseEditCommonModeAdapter) this.f14389m.getAdapter()).f14396a;
        int iIndexOf = 1;
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                d dVar = (d) it.next();
                if (Integer.parseInt(dVar.f12804p) == 163) {
                    iIndexOf = 1 + arrayList.indexOf(dVar);
                    break;
                }
            }
        }
        int iMax = Math.max(iIndexOf, 0);
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) this.f14389m.getLayoutManager();
        if (linearLayoutManager != null) {
            linearLayoutManager.scrollToPositionWithOffset(iMax, (C3290b.x().width() / 2) - (((BaseEditCommonModeAdapter) this.f14389m.getAdapter()).e(iMax) / 2));
        }
    }

    public final void Cf() {
        if (getContext() == null || C3290b.P()) {
            return;
        }
        if (this.f14386j == null) {
            Context context = getContext();
            l.f(context, "context");
            this.f14386j = new ConfirmBar(context, null, 6, 0);
            if (C3290b.H() == 0) {
                ((ViewGroup.MarginLayoutParams) this.f14386j.getLayoutParams()).topMargin = C3294f.m();
            }
            this.f14386j.setConfirmCallback(new C2(this, 15));
            ConfirmBar confirmBar = this.f14386j;
            E2 e2 = new E2(this, 29);
            C2789c c2789c = new C2789c(this, 0);
            confirmBar.getClass();
            confirmBar.b.setOnClickListener(new ViewOnClickListenerC1580k(c2789c, e2, confirmBar));
            this.f14385i.addView(this.f14386j);
        }
        if (this.f14385i.getChildCount() == 0) {
            this.f14385i.addView(this.f14386j);
        }
        animateViews(1, false, (View) this.f14386j);
        this.f14388l.setAccessibilityTraversalAfter(R.id.btn_confirm);
        this.f14386j.setAccessibilityHeading(true);
        this.f14386j.requestFocus();
        Y.a aVar = Y.a.f10219f;
        boolean z4 = (!aVar.h() || this.f14390n || this.f14391o) ? false : true;
        int color = ContextCompat.getColor(getContext(), R.color.white);
        if (z4) {
            color = aVar.f(R.color.white);
        }
        this.f14386j.setConfirmImageColor(color);
        this.f14386j.setCancelImageColor(color);
        this.f14386j.setTitleTextColor(color);
    }

    public abstract void Gd();

    public abstract void Td();

    public final boolean We(int i10) {
        E0 e0A;
        String featureNameByLocalMode = VMFeature.getFeatureNameByLocalMode(i10);
        if (TextUtils.isEmpty(featureNameByLocalMode) || (e0A = E0.a()) == null || e0A.Kd(featureNameByLocalMode)) {
            return false;
        }
        return this.f14380a.getState().get(featureNameByLocalMode) == null || this.f14380a.getState().get(featureNameByLocalMode).intValue() != 22;
    }

    public final void Yf(String str, boolean z4) {
        Log.d(this.TAG, "showDownloadCancelDialog", new Object[0]);
        AlertDialog alertDialogG0 = E0.a().G0(str, z4, getContext(), true, new b(this));
        this.f14381c = alertDialogG0;
        if (alertDialogG0 != null) {
            alertDialogG0.setOnDismissListener(new a(this));
        }
    }

    public final int ie(int i10) {
        int i11 = 0;
        while (true) {
            if (i11 >= this.e.n().size()) {
                break;
            }
            if (!((d) this.e.n().get(i11)).f12804p.equals(String.valueOf(i10))) {
                i11++;
            } else {
                if (getType() == 0) {
                    return i11 + 1;
                }
                if (getType() == 1) {
                    return i11;
                }
            }
        }
        return -2;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public void initView(@NonNull View view) {
        super.initView(view);
        this.f14384h = view;
        this.f14385i = (FrameLayout) view.findViewById(R.id.more_mode_header);
        EditDragLayout editDragLayout = (EditDragLayout) view.findViewById(R.id.more_mode_drag_layout);
        this.f14387k = editDragLayout;
        editDragLayout.b = (RecyclerView) editDragLayout.findViewById(R.id.mode_edit_list);
        editDragLayout.f14402c = (RecyclerView) editDragLayout.findViewById(R.id.mode_edit_list_new);
        editDragLayout.d = (DragCommonModeRecycleView) editDragLayout.findViewById(R.id.common_mode_edit_list_layout);
        editDragLayout.e = (ViewGroup) editDragLayout.findViewById(R.id.mode_edit_list_container);
        editDragLayout.f14403f = (ViewGroup) editDragLayout.findViewById(R.id.mode_edit_list_new_container);
        C2833f c2833f = new C2833f(editDragLayout);
        editDragLayout.f14401a = c2833f;
        c2833f.f23151a = new C2835h();
        DragMoreModeRecycleView dragMoreModeRecycleViewE6 = E6(view);
        this.f14388l = dragMoreModeRecycleViewE6;
        dragMoreModeRecycleViewE6.setLayoutManager(new GridLayoutManager(getContext(), m9(), 1, false));
        if (this.f14388l.getItemDecorationCount() == 0) {
            this.f14388l.addItemDecoration(MiThemeCompat.getImpl().getOperationTab().getItemDecoration(getContext(), this));
        }
        ModeAdapter modeAdapterUd = ud();
        modeAdapterUd.setRotate(getCameraMainViewModel().a().f5062j);
        this.f14388l.setAdapter(modeAdapterUd);
        this.f14388l.setClickable(false);
        this.f14389m = (DragCommonModeRecycleView) view.findViewById(R.id.common_mode_edit_list_layout);
    }

    public final ModeAdapter ke() {
        View view = this.f14384h;
        if (view != null) {
            return (ModeAdapter) E6(view).getAdapter();
        }
        return null;
    }

    public final boolean ma() {
        return this.f14383g || this.f14390n;
    }

    public final void mf(int i10, int i11, int i12, int i13) {
        ModeAdapter.b bVar = new ModeAdapter.b();
        bVar.f14429a = i12;
        bVar.b = i13;
        ModeAdapter modeAdapterKe = ke();
        if (i11 == -1 || i11 == -2) {
            i11 = ie(i10);
            Log.d(this.TAG, C0644w3.i("start down position ", i11), new Object[0]);
        }
        if (i11 == -1 || i11 == -2 || modeAdapterKe == null) {
            return;
        }
        Log.d(this.TAG, C0644w3.i("notifyItemChanged ", i11), new Object[0]);
        ke().notifyItemChanged(i11, bVar);
    }

    @Override // V3.Y
    public boolean onBackEvent(int i10) {
        if (i10 != 1 || TextUtils.isEmpty(this.f14382f)) {
            return false;
        }
        Yf(this.f14382f, true);
        return true;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() != R.id.mode_item || this.f14383g) {
            return;
        }
        int i10 = Integer.parseInt(((d) view.getTag()).f12804p);
        boolean z4 = true;
        if (!TextUtils.isEmpty(this.f14382f)) {
            Object tag = view.findViewById(R.id.mode_name).getTag();
            if ((tag instanceof Integer ? ((Integer) tag).intValue() : 100) < 100) {
                String featureNameByLocalMode = VMFeature.getFeatureNameByLocalMode(i10);
                Integer num = this.f14380a.getState().get(featureNameByLocalMode);
                if (!TextUtils.isEmpty(featureNameByLocalMode) && this.f14382f.equals(featureNameByLocalMode)) {
                    if (this.f14381c == null) {
                        Yf(this.f14382f, true);
                        return;
                    }
                    return;
                } else if (num != null && 18 == num.intValue()) {
                    Yf(featureNameByLocalMode, false);
                    return;
                }
            }
        }
        LogU.i(this.TAG, String.format(Locale.ENGLISH, "onClick mode_item 0x%x", Integer.valueOf(i10)));
        if (i10 == 255) {
            if (TextUtils.isEmpty(this.f14382f)) {
                Gd();
                return;
            } else {
                b4.c(getContext(), R.string.fh1, false);
                return;
            }
        }
        String featureNameByLocalMode2 = VMFeature.getFeatureNameByLocalMode(i10);
        if (!TextUtils.isEmpty(featureNameByLocalMode2) && !E0.a().e1(featureNameByLocalMode2)) {
            LogU.i(this.TAG, "confirmDownload: " + featureNameByLocalMode2);
            AlertDialog alertDialogQe = E0.a().Qe(featureNameByLocalMode2, getContext(), true, new j2.d(this, featureNameByLocalMode2));
            this.b = alertDialogQe;
            if (alertDialogQe != null) {
                alertDialogQe.setOnDismissListener(new e(this));
            }
            z4 = false;
        }
        if (z4) {
            sf(i10, false);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.e = (p) Z.a.f().v(p.class);
        E0.impl().ifPresent(new C2788b(0));
        this.f14380a = (VMFeature) Z.a.d().a(VMFeature.class);
    }

    @Override // com.android.camera.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final Animation onCreateAnimation(int i10, boolean z4, int i11) {
        return null;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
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

    @Override // com.android.camera.fragment.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        String str = this.f14382f;
        if (str != null) {
            int localModeByFeatureName = VMFeature.getLocalModeByFeatureName(str);
            String featureNameByLocalMode = VMFeature.getFeatureNameByLocalMode(localModeByFeatureName);
            Log.d(this.TAG, "on resume, downloading feature: " + this.f14382f + ", mode: " + localModeByFeatureName + ", name: " + featureNameByLocalMode, new Object[0]);
            E0.impl().ifPresent(new C0730u(this, featureNameByLocalMode, 4));
        }
    }

    @Override // com.android.camera.fragment.BaseFragment, com.android.camera.fragment.AbstractFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f14380a.startObservable(this, new f(this, 6));
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public void register(S3.f fVar) {
        super.register(fVar);
        registerBackStack(this);
    }

    public final void rf(String str) {
        Log.d(this.TAG, "onDownloadStart", new Object[0]);
        this.f14382f = str;
    }

    public final void sf(int i10, boolean z4) {
        InterfaceC1108z0 interfaceC1108z0A;
        this.f14382f = null;
        AlertDialog alertDialog = this.f14381c;
        if (alertDialog != null) {
            alertDialog.dismiss();
            this.f14381c = null;
        }
        if (!isResumed() || z4 || (interfaceC1108z0A = InterfaceC1108z0.a()) == null) {
            return;
        }
        V2();
        interfaceC1108z0A.ub(i10, this.e.k(i10, true));
    }

    public final ModeAdapter ud() {
        Context context = getContext();
        int degree = getDegree();
        ModeAdapter modeAdapter = new ModeAdapter();
        modeAdapter.f14426l = null;
        modeAdapter.f14427m = 0;
        modeAdapter.b = context;
        p pVar = this.e;
        modeAdapter.f14419c = pVar;
        modeAdapter.e = this;
        int type = getType();
        modeAdapter.f14420f = type;
        modeAdapter.f14421g = getStyle();
        modeAdapter.f14423i = this;
        modeAdapter.f14425k = this;
        if (ma() || C3290b.P() || C3290b.L()) {
            modeAdapter.d = new ArrayList(modeAdapter.e());
        } else {
            modeAdapter.d = new ArrayList(pVar.n());
        }
        if (type == 0) {
            modeAdapter.f14427m = 1;
        }
        if (ma()) {
            modeAdapter.setRotate(0);
        } else {
            modeAdapter.setRotate(degree);
        }
        return modeAdapter;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public void unRegister(S3.f fVar) {
        super.unRegister(fVar);
        unRegisterBackStack(this);
    }
}
