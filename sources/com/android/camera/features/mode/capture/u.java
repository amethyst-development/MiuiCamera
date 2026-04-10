package com.android.camera.features.mode.capture;

import b0.B0;
import b0.C1284B;
import b0.C1291c0;
import b0.C1296f;
import b0.C1297f0;
import b0.C1302i;
import b0.C1305j0;
import b0.C1329w;
import b0.C1333y;
import b0.F;
import b0.G;
import b0.H;
import b0.L;
import b0.O;
import b0.U;
import b0.W0;
import com.android.camera.R;
import com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceItem;
import com.android.camera2.compat.theme.custom.mm.manually.ManualWorkspace;
import com.android.camera2.compat.theme.custom.mm.manually.ManualWorkspaceItem;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import d0.C2189b;
import f0.C2292E;
import f0.C2295H;
import f0.C2297J;
import f0.C2308j;
import f0.C2311m;
import f0.X;
import f0.Y;
import f0.d0;
import f0.l0;
import java.util.ArrayList;
import java.util.List;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public final class u extends BaseWorkspaceItem {
    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceItem
    public final void declareComponentList(int i10) {
        if (this.mComponentDataList != null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        this.mComponentDataList = arrayList;
        if (i10 == 162) {
            arrayList.add((com.android.camera.data.data.c) Z.a.a().v(C1297f0.class));
            this.mComponentDataList.add((com.android.camera.data.data.c) Z.a.a().v(C1302i.class));
        } else if (i10 != 163) {
            if (i10 == 167) {
                ManualWorkspaceItem manualWorkspaceItem = new ManualWorkspaceItem();
                manualWorkspaceItem.setFolderName(ManualWorkspace.PREFIX_FOLDER_NAME);
                this.mComponentDataList.addAll(manualWorkspaceItem.getComponentDataList(i10));
                this.mComponentDataList.add((com.android.camera.data.data.c) Z.a.a().v(C1291c0.class));
                this.mComponentDataList.add((com.android.camera.data.data.c) Z.a.a().v(U.class));
                this.mComponentDataList.add((com.android.camera.data.data.c) Z.a.g().v(C2189b.class));
                this.mComponentDataList.add((com.android.camera.data.data.c) Z.a.i().v(l0.class));
                return;
            }
            if (i10 == 169) {
                this.mComponentDataList.add((C2297J) Z.a.i().v(C2297J.class));
                this.mComponentDataList.add((C2295H) Z.a.i().v(C2295H.class));
                this.mComponentDataList.add((com.android.camera.data.data.c) Z.a.a().v(C1297f0.class));
                return;
            }
            if (i10 != 171) {
                if (i10 == 173) {
                    arrayList.add((com.android.camera.data.data.c) Z.a.a().v(C1329w.class));
                    this.mComponentDataList.add(com.android.camera.data.data.h.l(i10));
                    return;
                }
                if (i10 == 180) {
                    arrayList.add((com.android.camera.data.data.c) Z.a.a().v(C1297f0.class));
                    ManualWorkspaceItem manualWorkspaceItem2 = new ManualWorkspaceItem();
                    manualWorkspaceItem2.setFolderName(ManualWorkspace.PREFIX_FOLDER_NAME);
                    this.mComponentDataList.addAll(manualWorkspaceItem2.getComponentDataList(i10));
                    this.mComponentDataList.add((com.android.camera.data.data.c) Z.a.a().v(U.class));
                    this.mComponentDataList.add((com.android.camera.data.data.c) Z.a.g().v(C2189b.class));
                    return;
                }
                if (i10 == 191) {
                    arrayList.add((com.android.camera.data.data.c) Z.a.a().v(H.class));
                    return;
                }
                if (i10 == 225) {
                    O1.B b = new O1.B();
                    b.setFolderName("Street");
                    this.mComponentDataList.addAll(b.getComponentDataList(i10));
                    this.mComponentDataList.add((com.android.camera.data.data.c) Z.a.a().v(U.class));
                    this.mComponentDataList.add((com.android.camera.data.data.c) Z.a.g().v(C2189b.class));
                    this.mComponentDataList.add((com.android.camera.data.data.c) Z.a.a().v(C1305j0.class));
                    this.mComponentDataList.add((com.android.camera.data.data.c) Z.a.a().v(L.class));
                    this.mComponentDataList.add((com.android.camera.data.data.c) Z.a.i().v(C2311m.class));
                    return;
                }
                if (i10 != 186) {
                    if (i10 != 187) {
                        return;
                    }
                    arrayList.add((com.android.camera.data.data.c) Z.a.a().v(C1296f.class));
                    return;
                }
            }
        }
        this.mComponentDataList.add((com.android.camera.data.data.c) Z.a.a().v(C1329w.class));
        this.mComponentDataList.add((com.android.camera.data.data.c) Z.a.a().v(F.class));
        List<Integer> list = C1284B.e;
        this.mComponentDataList.add((f0.L) Z.a.a().v(C1284B.class));
        this.mComponentDataList.add((com.android.camera.data.data.c) Z.a.a().v(B0.class));
        this.mComponentDataList.add(com.android.camera.data.data.h.l(i10));
        this.mComponentDataList.add((com.android.camera.data.data.c) Z.a.a().v(G.class));
        this.mComponentDataList.add((com.android.camera.data.data.c) Z.a.a().v(C1291c0.class));
        this.mComponentDataList.add((com.android.camera.data.data.c) Z.a.a().v(L.class));
        if (((C2308j) Z.a.i().v(C2308j.class)).f21857d0) {
            this.mComponentDataList.add((com.android.camera.data.data.c) Z.a.i().v(C2308j.class));
        }
        this.mComponentDataList.add((com.android.camera.data.data.c) Z.a.a().v(C1329w.class));
        this.mComponentDataList.add((com.android.camera.data.data.c) Z.a.a().v(O.class));
        this.mComponentDataList.add((com.android.camera.data.data.c) Z.a.i().v(C2292E.class));
        this.mComponentDataList.add((com.android.camera.data.data.c) Z.a.i().v(Y.class));
        this.mComponentDataList.add((com.android.camera.data.data.c) Z.a.a().v(U.class));
        this.mComponentDataList.add((com.android.camera.data.data.c) Z.a.g().v(C2189b.class));
        this.mComponentDataList.add((com.android.camera.data.data.c) Z.a.i().v(l0.class));
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.z();
        W0 w0A = Z.a.a();
        d0 d0Var = (d0) Z.a.i().v(d0.class);
        ArrayList<com.android.camera.data.data.w> arrayList2 = ((X) Z.a.i().v(X.class)).f12815a;
        if ((arrayList2 == null || arrayList2.isEmpty()) && d0Var.f21811l) {
            com.android.camera.data.data.w wVar = new com.android.camera.data.data.w(R.drawable.ic_shine_off, R.string.fij, "pref_beautify_skin_smooth_ratio_key");
            arrayList2 = new ArrayList(1);
            arrayList2.add(wVar);
        }
        if (arrayList2 != null) {
            for (com.android.camera.data.data.w wVar2 : arrayList2) {
                List<com.android.camera.data.data.c> list2 = this.mComponentDataList;
                com.android.camera.data.data.f fVar = new com.android.camera.data.data.f(w0A);
                int i11 = wVar2.b;
                String str = wVar2.f12825c;
                fVar.f12817c = i11;
                fVar.f12816a = str;
                fVar.b = SessionDescription.SUPPORTED_SDP_VERSION;
                list2.add(fVar);
            }
        }
        this.mComponentDataList.add((C1333y) Z.a.a().v(C1333y.class));
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceItem
    public final int getCurrentVersion() {
        return 3;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceItem
    public final String getTag() {
        return "GlobalWorkspaceItem";
    }
}
