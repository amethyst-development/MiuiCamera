package com.android.camera.fragment.beauty;

import b0.W0;
import com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceItem;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import f0.X;
import f0.q0;
import f0.s0;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class D extends BaseWorkspaceItem {
    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceItem
    public final void declareComponentList(int i10) {
        if (this.mComponentDataList != null) {
            return;
        }
        this.mComponentDataList = new ArrayList();
        s0 s0VarI = Z.a.i();
        W0 w0A = Z.a.a();
        this.mComponentDataList.add((b0.P) Z.a.a().v(b0.P.class));
        b0.I i11 = (b0.I) Z.a.a().v(b0.I.class);
        com.android.camera.data.data.f fVar = new com.android.camera.data.data.f(s0VarI);
        i11.getClass();
        int i12 = O9.f.beauty_fragment_tab_name_makeups;
        String key = i11.getKey(163);
        fVar.f12817c = i12;
        fVar.f12816a = key;
        fVar.b = SessionDescription.SUPPORTED_SDP_VERSION;
        fVar.d = true;
        this.mComponentDataList.add(fVar);
        com.android.camera.data.data.f fVar2 = new com.android.camera.data.data.f(s0VarI);
        fVar2.f12817c = i12;
        fVar2.f12816a = "sub_makeup";
        fVar2.b = "80";
        fVar2.d = true;
        this.mComponentDataList.add(fVar2);
        for (com.android.camera.data.data.w wVar : ((X) Z.a.i().v(X.class)).f12815a) {
            com.android.camera.data.data.f fVar3 = new com.android.camera.data.data.f(w0A);
            int i13 = wVar.b;
            String str = wVar.f12825c;
            fVar3.f12817c = i13;
            fVar3.f12816a = str;
            fVar3.b = SessionDescription.SUPPORTED_SDP_VERSION;
            fVar3.d = true;
            this.mComponentDataList.add(fVar3);
        }
        this.mComponentDataList.add((com.android.camera.data.data.c) Z.a.i().v(f0.L.class));
        this.mComponentDataList.add((com.android.camera.data.data.c) Z.a.i().v(f0.M.class));
        this.mComponentDataList.add((com.android.camera.data.data.c) Z.a.i().v(q0.class));
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceItem
    public final int getCurrentVersion() {
        return 5;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceItem
    public final String getTag() {
        return "PortraitStartWorkspaceItem";
    }
}
