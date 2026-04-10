package com.xiaomi.milive.ui;

import A.G0;
import A.X;
import A3.C0714o0;
import S3.g;
import Sc.f;
import V3.InterfaceC1065d0;
import V3.InterfaceC1083m0;
import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.R;
import com.android.camera.data.data.s;
import com.android.camera.fragment.BasePanelFragment;
import com.android.camera.fragment.beauty.BaseImageTextAdapter;
import com.android.camera.fragment.beauty.LinearLayoutManagerWrapper;
import com.android.camera.log.LogU;
import d0.j;
import g6.C2634a;
import io.reactivex.Completable;
import j6.C2797b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import r5.c;
import s0.C3290b;
import s0.C3294f;

/* JADX INFO: loaded from: classes6.dex */
public class FragmentLiveSpeed extends BasePanelFragment {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final CopyOnWriteArrayList f19310g = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public View f19311a;
    public RecyclerView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a f19312c;
    public SpeedItemAdapter d;
    public String e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f19313f;

    public static class SpeedItemAdapter extends BaseImageTextAdapter<b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f19314a;

        public class SpeedItemHolder extends BaseImageTextAdapter<b>.BaseImageTextViewHolder implements View.OnClickListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public TextView f19315a;

            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, int] */
            @Override // com.android.camera.fragment.beauty.BaseImageTextAdapter.BaseImageTextViewHolder
            public final void setData(b bVar, int i10) {
                b bVar2 = bVar;
                String str = bVar2.b;
                TextView textView = this.f19315a;
                textView.setText(str);
                C2634a.i(textView, null, 1);
                boolean zD = C2797b.d("bo");
                String str2 = bVar2.f19316a;
                if (zD) {
                    this.mNameTextView.setCustomText(str2);
                } else {
                    this.mNameTextView.setText(str2);
                }
            }
        }

        public SpeedItemAdapter(Context context, CopyOnWriteArrayList copyOnWriteArrayList, int i10, f fVar) {
            super(context, i10, copyOnWriteArrayList, fVar);
            this.f19314a = context.getResources().getDimensionPixelSize(R.dimen.d58);
        }

        @Override // com.android.camera.fragment.beauty.BaseImageTextAdapter
        public final BaseImageTextAdapter<b>.BaseImageTextViewHolder onCreateBaseRecyclerViewHolder(View view, int i10) {
            if (C3290b.U()) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                int i11 = this.f19314a;
                marginLayoutParams.topMargin = i11;
                marginLayoutParams.bottomMargin = i11;
            }
            SpeedItemHolder speedItemHolder = new SpeedItemHolder(view);
            speedItemHolder.f19315a = (TextView) view.findViewById(R.id.item_text_view);
            return speedItemHolder;
        }
    }

    public class a extends LinearLayoutManagerWrapper {
        @Override // com.android.camera.fragment.beauty.LinearLayoutManagerWrapper, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
        public final boolean canScrollVertically() {
            return false;
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f19316a;
        public String b;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void Cf(FragmentLiveSpeed fragmentLiveSpeed, int i10) {
        if (i10 >= 0) {
            fragmentLiveSpeed.getClass();
            CopyOnWriteArrayList copyOnWriteArrayList = f19310g;
            if (i10 < copyOnWriteArrayList.size()) {
                String str = ((b) copyOnWriteArrayList.get(i10)).f19316a;
                LogU.i(fragmentLiveSpeed.TAG, "onItemSelected position: " + i10 + ", name= " + str);
            } else {
                X.k(i10, "onItemSelected position= ", fragmentLiveSpeed.TAG);
            }
        }
        String strValueOf = String.valueOf(i10);
        j jVarG = Z.a.g();
        jVarG.f();
        jVarG.q("pref_live_speed_key", strValueOf);
        jVarG.b();
        InterfaceC1083m0 interfaceC1083m0 = (InterfaceC1083m0) g.a.f8386a.c(InterfaceC1083m0.class);
        if (interfaceC1083m0 != null) {
            interfaceC1083m0.setRecordSpeed(i10);
        }
    }

    public final void Yf() {
        Locale locale = Locale.getDefault();
        String language = locale.getLanguage();
        String country = locale.getCountry();
        CopyOnWriteArrayList copyOnWriteArrayList = f19310g;
        if (!copyOnWriteArrayList.isEmpty() && Objects.equals(language, this.e) && Objects.equals(country, this.f19313f)) {
            return;
        }
        this.e = language;
        this.f19313f = country;
        copyOnWriteArrayList.clear();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(getResources().getString(R.string.fqw), "0.33x");
        linkedHashMap.put(getResources().getString(R.string.fr0), "0.5x");
        linkedHashMap.put(getResources().getString(R.string.fqz), "1.0x");
        linkedHashMap.put(getResources().getString(R.string.fqx), "2.0x");
        linkedHashMap.put(getResources().getString(R.string.fqv), "3.0x");
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            b bVar = new b();
            bVar.f19316a = str;
            bVar.b = str2;
            copyOnWriteArrayList.add(bVar);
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
        return 232;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public final int getB() {
        return 4093;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return R.layout.ebe;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "FragmentLiveSpeed";
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getPADLayoutResourceId() {
        return R.layout.ebf;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public final void initView(@NonNull View view) {
        super.initView(view);
        this.f19311a = view;
        Yf();
        RecyclerView recyclerView = (RecyclerView) this.f19311a.findViewById(R.id.live_speed_list);
        this.b = recyclerView;
        recyclerView.setFocusable(false);
        this.d = new SpeedItemAdapter(getContext(), f19310g, Integer.parseInt(s.b()), new f(this, 0));
        this.f19312c = new a(getContext(), "live_speed_list");
        if (!C3290b.U()) {
            this.b.addItemDecoration(new BaseImageTextAdapter.ImageTextItemPadding(getContext()));
        }
        DefaultItemAnimator defaultItemAnimator = new DefaultItemAnimator();
        defaultItemAnimator.setChangeDuration(250L);
        defaultItemAnimator.setMoveDuration(250L);
        defaultItemAnimator.setAddDuration(250L);
        this.b.setItemAnimator(defaultItemAnimator);
        this.d.setRotation(getDegree());
        this.b.setAdapter(this.d);
        showSlideMaskView(true);
    }

    @Override // com.android.camera.fragment.BasePanelFragment
    public final List<String> mapItemsToStringList() {
        Yf();
        ArrayList arrayList = new ArrayList();
        Iterator it = f19310g.iterator();
        while (it.hasNext()) {
            arrayList.add(((b) it.next()).f19316a);
        }
        return arrayList;
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void notifyDataChanged(int i10, int i11) {
        super.notifyDataChanged(i10, i11);
        if (i10 == 4 && Y.a.f10219f.b) {
            showSlideMaskView(true);
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment, com.android.camera.fragment.InterfaceC1480a
    @SuppressLint({"NotifyDataSetChanged"})
    public final void notifyThemeChanged(int i10, int i11) {
        super.notifyThemeChanged(i10, i11);
        this.d.notifyDataSetChanged();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        showSlideMaskView(false);
        super.onDestroy();
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideAnimateElement(int i10, @Nullable List<Completable> list, int i11) {
        super.provideAnimateElement(i10, list, i11);
        if (i11 == 16 && ((Boolean) InterfaceC1065d0.impl().map(new C0714o0(9)).orElse(Boolean.FALSE)).booleanValue()) {
            InterfaceC1065d0.impl().ifPresent(new G0(21));
        }
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideRotateItem(List<View> list, int i10) {
        super.provideRotateItem(list, i10);
        this.d.setRotation(getDegree());
        this.b.setAdapter(this.d);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateView4Normal(View view, @Nullable Bundle bundle) {
        c.b(view);
        this.f19312c.setOrientation(0);
        this.f19312c.setReverseLayout(false);
        this.b.setLayoutManager(this.f19312c);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateView4Pad(View view, @Nullable Bundle bundle) {
        this.f19312c.setOrientation(1);
        this.f19312c.setReverseLayout(true);
        this.b.setLayoutManager(this.f19312c);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f19311a.getLayoutParams();
        layoutParams.width = -2;
        layoutParams.height = -1;
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.d57);
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.b.getLayoutParams();
        if (C3294f.f28108n) {
            layoutParams.leftMargin = getResources().getDimensionPixelSize(R.dimen.d67) - (dimensionPixelSize / 2);
            layoutParams.bottomMargin = 0;
            if (C3290b.e()) {
                View view2 = this.f19311a;
                if (view2 instanceof LinearLayout) {
                    ((LinearLayout) view2).setOrientation(1);
                }
                layoutParams.height = -2;
                if (C3290b.a0(1.0f, 0, getResources().getDimensionPixelSize(R.dimen.bex), false)) {
                    layoutParams.width = (C3290b.p(0).left * 2) + dimensionPixelSize;
                } else {
                    layoutParams.width = C3290b.p(0).left;
                }
                layoutParams.leftMargin = 0;
                layoutParams.topMargin = getResources().getDimensionPixelSize(R.dimen.bdq) / 2;
                layoutParams.gravity = 16;
                layoutParams2.gravity = 49;
            }
        } else {
            layoutParams.leftMargin = getResources().getDimensionPixelSize(R.dimen.d68) - (dimensionPixelSize / 2);
            layoutParams.bottomMargin = 0;
            if (C3290b.e()) {
                View view3 = this.f19311a;
                if (view3 instanceof LinearLayout) {
                    ((LinearLayout) view3).setOrientation(1);
                }
                layoutParams.height = -2;
                layoutParams.width = getResources().getDimensionPixelSize(R.dimen.d42);
                layoutParams.leftMargin = C3290b.p(1).left;
                layoutParams.topMargin = getResources().getDimensionPixelSize(R.dimen.bds) / 2;
                layoutParams.gravity = 16;
                layoutParams2.gravity = 49;
            }
        }
        this.f19311a.setLayoutParams(layoutParams);
        this.b.setLayoutParams(layoutParams2);
    }
}
