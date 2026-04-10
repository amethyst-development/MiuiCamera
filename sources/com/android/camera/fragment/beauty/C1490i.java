package com.android.camera.fragment.beauty;

import V3.InterfaceC1092r0;
import android.view.View;
import android.widget.AdapterView;
import v4.C3483a;

/* JADX INFO: renamed from: com.android.camera.fragment.beauty.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1490i implements AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BeautyJsonParamsFragment f13696a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.android.camera.fragment.beauty.BeautyJsonParamsFragment.Ei():void] */
    public /* synthetic */ C1490i(BeautyJsonParamsFragment beautyJsonParamsFragment) {
        this.f13696a = beautyJsonParamsFragment;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
        BeautyJsonParamsFragment beautyJsonParamsFragment = this.f13696a;
        beautyJsonParamsFragment.getClass();
        if ((view.getTag() instanceof com.android.camera.data.data.w) && ((com.android.camera.data.data.w) view.getTag()).f12827g) {
            beautyJsonParamsFragment.xi(view, i10, beautyJsonParamsFragment.getContext().getString(beautyJsonParamsFragment.zi()));
            return;
        }
        String str = beautyJsonParamsFragment.f13608o.get(beautyJsonParamsFragment.f13610q).f12825c;
        InterfaceC1092r0 interfaceC1092r0A = InterfaceC1092r0.a();
        if (interfaceC1092r0A != null) {
            interfaceC1092r0A.z1(beautyJsonParamsFragment.f13608o.get(beautyJsonParamsFragment.f13610q).b, beautyJsonParamsFragment.Bi(), str, true);
            C3483a.a(beautyJsonParamsFragment.Bi(), str);
        }
    }
}
