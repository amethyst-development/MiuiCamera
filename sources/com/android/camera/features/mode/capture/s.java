package com.android.camera.features.mode.capture;

import b0.W0;
import com.android.camera.R;
import com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceItem;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import f0.X;
import f0.d0;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class s extends BaseWorkspaceItem {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f13058a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f13059c;
    public String d;
    public String e;

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceItem
    public final void declareComponentList(int i10) {
        if (this.mComponentDataList != null) {
            return;
        }
        this.mComponentDataList = new ArrayList();
        W0 w0A = Z.a.a();
        d0 d0Var = (d0) Z.a.i().v(d0.class);
        ArrayList<com.android.camera.data.data.w> arrayList = ((X) Z.a.i().v(X.class)).f12815a;
        if ((arrayList == null || arrayList.isEmpty()) && d0Var.f21811l) {
            com.android.camera.data.data.w wVar = new com.android.camera.data.data.w(R.drawable.ic_shine_off, R.string.fij, "pref_beautify_skin_smooth_ratio_key");
            arrayList = new ArrayList(1);
            arrayList.add(wVar);
        }
        if (arrayList != null) {
            for (com.android.camera.data.data.w wVar2 : arrayList) {
                List<com.android.camera.data.data.c> list = this.mComponentDataList;
                com.android.camera.data.data.f fVar = new com.android.camera.data.data.f(w0A);
                int i11 = wVar2.b;
                String str = wVar2.f12825c;
                fVar.f12817c = i11;
                fVar.f12816a = str;
                fVar.b = SessionDescription.SUPPORTED_SDP_VERSION;
                list.add(fVar);
            }
        }
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceItem
    public final int getCurrentVersion() {
        return 3;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceItem
    public final String getTag() {
        return "FunctionWorkspaceItem";
    }
}
