package com.android.camera.fragment.beauty;

import V3.InterfaceC1084n;
import android.animation.ArgbEvaluator;
import android.animation.FloatEvaluator;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.core.math.MathUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.R;
import com.android.camera.fragment.BaseViewPagerFragment;
import com.android.camera.fragment.beauty.LevelBeautyAdapter;
import com.android.camera.log.LogU;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Optional;

/* JADX INFO: loaded from: classes2.dex */
public class BeautyLevelFragment extends BaseViewPagerFragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public RecyclerView f13621a;
    public LevelBeautyAdapter b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public MyLayoutManager f13622c;

    public class MyLayoutManager extends LinearLayoutManager {
    }

    public static void Cf(BeautyLevelFragment beautyLevelFragment, int i10) {
        beautyLevelFragment.getClass();
        boolean zEquals = "i:0".equals(com.android.camera.data.data.h.t());
        Optional<InterfaceC1084n> optionalImpl = InterfaceC1084n.impl();
        if (optionalImpl.isPresent()) {
            if (zEquals && i10 > 0) {
                optionalImpl.get().yd(false);
            } else if (!zEquals && i10 == 0) {
                optionalImpl.get().yd(true);
            }
        }
        LogU.i(beautyLevelFragment.TAG, "onClick: level=" + i10);
        Ib.i iVar = new Ib.i();
        iVar.f3746a = "key_beauty_click";
        Ib.g gVar = new Ib.g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        iVar.c(String.valueOf(i10), "attr_beauty_level");
        iVar.d();
        com.android.camera.data.data.h.n1(i10, "pref_old_beautify_level_key_capture");
        F.b(false);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return R.layout.e9u;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "BeautyLevelFragment";
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public final void initView(@NonNull View view) {
        super.initView(view);
        this.f13621a = (RecyclerView) view.findViewById(R.id.beauty_level_item_list);
        MyLayoutManager myLayoutManager = new MyLayoutManager(getActivity());
        this.f13622c = myLayoutManager;
        myLayoutManager.setOrientation(0);
        this.f13621a.setLayoutManager(this.f13622c);
        this.f13621a.setFocusable(false);
        String[] stringArray = getResources().getStringArray(R.array.cs);
        ArrayList arrayList = new ArrayList();
        LevelBeautyAdapter.a aVar = new LevelBeautyAdapter.a();
        aVar.f13651a = R.drawable.ic_vector_beauty_level_none;
        arrayList.add(aVar);
        arrayList.add(new LevelBeautyAdapter.a(stringArray[0]));
        arrayList.add(new LevelBeautyAdapter.a(stringArray[1]));
        arrayList.add(new LevelBeautyAdapter.a(stringArray[2]));
        arrayList.add(new LevelBeautyAdapter.a(stringArray[3]));
        arrayList.add(new LevelBeautyAdapter.a(stringArray[4]));
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f13621a.getLayoutParams();
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.bci);
        marginLayoutParams.setMarginStart((getResources().getDisplayMetrics().widthPixels - (arrayList.size() * ((dimensionPixelSize * 2) + getResources().getDimensionPixelSize(R.dimen.bcj)))) / 2);
        FragmentActivity activity = getActivity();
        LevelBeautyAdapter levelBeautyAdapter = new LevelBeautyAdapter();
        levelBeautyAdapter.f13644a = 0;
        levelBeautyAdapter.b = 0;
        levelBeautyAdapter.f13649i = true;
        levelBeautyAdapter.d = arrayList;
        levelBeautyAdapter.f13645c = dimensionPixelSize;
        levelBeautyAdapter.f13647g = new ArgbEvaluator();
        new FloatEvaluator();
        levelBeautyAdapter.f13648h = activity;
        this.b = levelBeautyAdapter;
        levelBeautyAdapter.e = new C1493l(this);
        int iClamp = MathUtils.clamp(com.android.camera.data.data.h.k(), 0, arrayList.size() - 1);
        LevelBeautyAdapter levelBeautyAdapter2 = this.b;
        levelBeautyAdapter2.f13644a = iClamp;
        this.f13621a.setAdapter(levelBeautyAdapter2);
        this.b.notifyDataSetChanged();
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideRotateItem(List<View> list, int i10) {
        super.provideRotateItem(list, i10);
        if (this.f13621a != null) {
            for (int i11 = 0; i11 < this.f13621a.getChildCount(); i11++) {
                list.add(this.f13621a.getChildAt(i11));
            }
        }
        LevelBeautyAdapter levelBeautyAdapter = this.b;
        if (levelBeautyAdapter == null) {
            return;
        }
        levelBeautyAdapter.f13650j = i10;
        int iFindFirstVisibleItemPosition = this.f13622c.findFirstVisibleItemPosition();
        int iFindLastVisibleItemPosition = this.f13622c.findLastVisibleItemPosition();
        for (int i12 = 0; i12 < iFindFirstVisibleItemPosition; i12++) {
            this.b.notifyItemChanged(i12);
        }
        while (true) {
            iFindLastVisibleItemPosition++;
            if (iFindLastVisibleItemPosition >= this.b.d.size()) {
                return;
            } else {
                this.b.notifyItemChanged(iFindLastVisibleItemPosition);
            }
        }
    }

    @Override // com.android.camera.fragment.BaseViewPagerFragment, androidx.fragment.app.Fragment
    public final void setUserVisibleHint(boolean z4) {
        super.setUserVisibleHint(z4);
        if (z4) {
            LevelBeautyAdapter levelBeautyAdapter = this.b;
            if (levelBeautyAdapter != null) {
                levelBeautyAdapter.f13649i = true;
                return;
            }
            return;
        }
        LevelBeautyAdapter levelBeautyAdapter2 = this.b;
        if (levelBeautyAdapter2 != null) {
            levelBeautyAdapter2.f13649i = false;
        }
    }
}
