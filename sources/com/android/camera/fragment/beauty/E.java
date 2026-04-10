package com.android.camera.fragment.beauty;

import V3.InterfaceC1092r0;
import android.view.View;
import android.widget.AdapterView;
import java.util.List;
import ui.C3440h;
import v4.C3483a;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class E implements AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13634a;
    public final /* synthetic */ Object b;

    public /* synthetic */ E(Object obj, int i10) {
        this.f13634a = i10;
        this.b = obj;
    }

    /* JADX WARN: Type inference failed for: r8v13, types: [android.widget.Adapter, java.lang.Object] */
    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
        Object obj = this.b;
        switch (this.f13634a) {
            case 0:
                List<com.android.camera.data.data.w> list = RemodelingParamsFragment.f13661y;
                RemodelingParamsFragment remodelingParamsFragment = (RemodelingParamsFragment) obj;
                String str = remodelingParamsFragment.f13550c.get(i10).f12825c;
                InterfaceC1092r0 interfaceC1092r0A = InterfaceC1092r0.a();
                if (interfaceC1092r0A != null) {
                    interfaceC1092r0A.z1(remodelingParamsFragment.f13550c.get(i10).b, "4", str, true);
                    C3483a.a("4", str);
                }
                break;
            case 1:
                ((VideoBokehColorRetentionFragment) obj).getClass();
                Object tag = view.getTag();
                if (tag != null && (tag instanceof com.android.camera.data.data.w)) {
                    com.android.camera.data.data.w wVar = (com.android.camera.data.data.w) tag;
                    InterfaceC1092r0 interfaceC1092r0A2 = InterfaceC1092r0.a();
                    if (interfaceC1092r0A2 != null) {
                        interfaceC1092r0A2.z1(wVar.b, "8", wVar.f12825c, true);
                    }
                    break;
                }
                break;
            default:
                C3440h c3440h = (C3440h) obj;
                int headerViewsCount = i10 - c3440h.f28893f.getHeaderViewsCount();
                if (c3440h.f28913x != null && headerViewsCount >= 0 && headerViewsCount < c3440h.f28889c.getCount()) {
                    c3440h.f28913x.onItemClick(adapterView, view, headerViewsCount, j10);
                    break;
                }
                break;
        }
    }
}
