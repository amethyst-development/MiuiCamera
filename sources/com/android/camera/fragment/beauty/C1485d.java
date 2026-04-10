package com.android.camera.fragment.beauty;

import A.C0628t2;
import V3.InterfaceC1092r0;
import android.view.View;
import android.widget.AdapterView;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.R;
import java.util.List;
import v4.C3483a;

/* JADX INFO: renamed from: com.android.camera.fragment.beauty.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1485d implements AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BaseBeautyMakeupFragment f13691a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.android.camera.fragment.beauty.b.onItemClick(android.widget.AdapterView, android.view.View, int, long):void] */
    public /* synthetic */ C1485d(BaseBeautyMakeupFragment baseBeautyMakeupFragment) {
        this.f13691a = baseBeautyMakeupFragment;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
        List<com.android.camera.data.data.w> list;
        List<com.android.camera.data.data.w> list2;
        BaseBeautyMakeupFragment baseBeautyMakeupFragment = this.f13691a;
        if (i10 == 0) {
            baseBeautyMakeupFragment.getClass();
            InterfaceC1092r0 interfaceC1092r0A = InterfaceC1092r0.a();
            if (interfaceC1092r0A != null) {
                interfaceC1092r0A.z1(baseBeautyMakeupFragment.f13559n.get(0).b, baseBeautyMakeupFragment.ah(), baseBeautyMakeupFragment.f13559n.get(0).f12825c, true);
            }
            if (baseBeautyMakeupFragment.f13557l.getVisibility() == 0) {
                baseBeautyMakeupFragment.f13557l.setVisibility(8);
            }
            M.i.c(baseBeautyMakeupFragment.f13566u, 0, 200, 0);
            return;
        }
        baseBeautyMakeupFragment.mi(i10);
        C3483a.a(baseBeautyMakeupFragment.ah(), baseBeautyMakeupFragment.f13559n.get(i10).f12826f);
        C0628t2 c0628t2 = C0628t2.f402f;
        if (c0628t2.d || baseBeautyMakeupFragment.si(i10, baseBeautyMakeupFragment.f13560o, baseBeautyMakeupFragment.f13557l)) {
            int i11 = baseBeautyMakeupFragment.f13561p;
            if (i11 > -1) {
                if (c0628t2.d && (list2 = baseBeautyMakeupFragment.f13559n) != null) {
                    int i12 = list2.get(i11).b;
                    RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = baseBeautyMakeupFragment.f13557l.findViewHolderForAdapterPosition(i11);
                    if (viewHolderFindViewHolderForAdapterPosition != null) {
                        View view2 = viewHolderFindViewHolderForAdapterPosition.itemView;
                        if (i12 <= 0) {
                            i12 = R.string.fow;
                        }
                        view2.setContentDescription(baseBeautyMakeupFragment.getString(i12));
                    }
                }
                baseBeautyMakeupFragment.f13558m.notifyItemChanged(i11, new Object());
            }
            if (i10 > -1) {
                if (c0628t2.d && (list = baseBeautyMakeupFragment.f13559n) != null) {
                    int i13 = list.get(i10).b;
                    RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition2 = baseBeautyMakeupFragment.f13557l.findViewHolderForAdapterPosition(i10);
                    if (viewHolderFindViewHolderForAdapterPosition2 != null && baseBeautyMakeupFragment.isAdded()) {
                        baseBeautyMakeupFragment.f13558m.setAccessible(viewHolderFindViewHolderForAdapterPosition2.itemView, i13, true);
                    }
                }
                baseBeautyMakeupFragment.f13558m.notifyItemChanged(i10, new Object());
            }
        }
    }
}
