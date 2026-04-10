package O1;

import A.N2;
import android.content.res.Resources;
import b0.B0;
import b0.C1284B;
import b0.C1289b0;
import b0.C1309l0;
import b0.C1324t0;
import b0.C1329w;
import b0.C1334y0;
import b0.H0;
import b0.J0;
import b0.N0;
import b0.Q;
import b0.S;
import com.android.camera.R;
import com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceItem;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.xiaomi.camera.basic.Global;
import f0.C2311m;
import f0.d0;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class B extends BaseWorkspaceItem {
    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceItem
    public final void declareComponentList(int i10) {
        if (this.mComponentDataList != null) {
            return;
        }
        ArrayList arrayList = new ArrayList(7);
        this.mComponentDataList = arrayList;
        arrayList.add((com.android.camera.data.data.c) Z.a.a().v(C1329w.class));
        this.mComponentDataList.add((com.android.camera.data.data.c) Z.a.a().v(C1284B.class));
        if (((d0) Z.a.i().v(d0.class)).f21808j0) {
            this.mComponentDataList.add((com.android.camera.data.data.c) Z.a.a().v(Q.class));
            this.mComponentDataList.add((com.android.camera.data.data.c) Z.a.a().v(S.class));
            this.mComponentDataList.add((com.android.camera.data.data.c) Z.a.a().v(C1324t0.class));
            this.mComponentDataList.add((com.android.camera.data.data.c) Z.a.a().v(C1334y0.class));
            this.mComponentDataList.add((com.android.camera.data.data.c) Z.a.a().v(H0.class));
            this.mComponentDataList.add((com.android.camera.data.data.c) Z.a.a().v(J0.class));
            this.mComponentDataList.add((com.android.camera.data.data.c) Z.a.a().v(N0.class));
        }
        this.mComponentDataList.add((com.android.camera.data.data.c) Z.a.a().v(C1289b0.class));
        this.mComponentDataList.add((com.android.camera.data.data.c) Z.a.a().v(C1309l0.class));
        this.mComponentDataList.add((com.android.camera.data.data.c) Z.a.a().v(B0.class));
        this.mComponentDataList.add((com.android.camera.data.data.c) Z.a.i().v(C2311m.class));
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceItem
    public final int getCurrentVersion() {
        return 3;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceItem
    public final List<BaseWorkspaceItem.SpaceDataItem> getDetailDataList(int i10) {
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < this.mComponentDataList.size(); i11++) {
            String key = this.mComponentDataList.get(i11).getKey(i10);
            getComponentConfigCvType(i10, arrayList, key);
            C1284B c1284b = (C1284B) Z.a.a().v(C1284B.class);
            if (key.equals(c1284b.getKey(i10))) {
                BaseWorkspaceItem.SpaceDataItem spaceDataItem = new BaseWorkspaceItem.SpaceDataItem(key, 0, 0, "");
                if (!this.mDataItems.get(key).equals(c1284b.getDefaultValue(i10)) && !String.valueOf(0).equals(this.mDataItems.get(key))) {
                    spaceDataItem.mKeyIcon = R.drawable.ic_workspace_street_filter;
                    int valueDisplayString = c1284b.getValueDisplayString(i10, this.mDataItems.get(key));
                    if (valueDisplayString > 0) {
                        spaceDataItem.mValueName = Global.getApplication().getString(valueDisplayString);
                    } else {
                        com.android.camera.data.data.d componentDataItem = c1284b.getComponentDataItem(i10, this.mDataItems.get(key));
                        if (componentDataItem != null) {
                            com.android.camera.data.data.b bVar = componentDataItem.f12792a;
                            spaceDataItem.mStringResUrl = bVar.b;
                            spaceDataItem.mDisplayNameId = bVar.d;
                            spaceDataItem.mDisplayName = bVar.f12785g;
                            spaceDataItem.mValue = componentDataItem.f12804p;
                        }
                        spaceDataItem.mValueName = spaceDataItem.mDisplayName;
                    }
                    spaceDataItem.mContentDescription = getDescription(c1284b.getContentDescriptionString(), spaceDataItem.mValueName);
                    arrayList.add(spaceDataItem);
                }
            }
            Q q10 = (Q) Z.a.a().v(Q.class);
            q10.getClass();
            if (key.equals("portrait_style_cover")) {
                BaseWorkspaceItem.SpaceDataItem spaceDataItem2 = new BaseWorkspaceItem.SpaceDataItem(key, 0, 0, "");
                if (!this.mDataItems.get(key).equals(String.valueOf(P0.d.f6466Y))) {
                    spaceDataItem2.mKeyIcon = R.drawable.ic_workspace_street_portrait;
                    int valueDisplayString2 = q10.getValueDisplayString(i10, this.mDataItems.get(key));
                    if (valueDisplayString2 > 0) {
                        spaceDataItem2.mValueName = Global.getApplication().getString(R.string.gyb, new Object[]{Global.getApplication().getString(valueDisplayString2)});
                    } else {
                        com.android.camera.data.data.d componentDataItem2 = q10.getComponentDataItem(i10, this.mDataItems.get(key));
                        if (componentDataItem2 != null) {
                            com.android.camera.data.data.b bVar2 = componentDataItem2.f12792a;
                            spaceDataItem2.mStringResUrl = bVar2.b;
                            spaceDataItem2.mDisplayNameId = bVar2.d;
                            spaceDataItem2.mDisplayName = bVar2.f12785g;
                            spaceDataItem2.mValue = componentDataItem2.f12804p;
                        }
                        spaceDataItem2.mValueName = Global.getApplication().getString(R.string.gyb, new Object[]{spaceDataItem2.mDisplayName});
                    }
                    spaceDataItem2.mContentDescription = getDescription(q10.getContentDescriptionString(), spaceDataItem2.mValueName);
                    arrayList.add(spaceDataItem2);
                }
            }
            C1289b0 c1289b0 = (C1289b0) Z.a.a().v(C1289b0.class);
            c1289b0.getClass();
            if (key.equals("pref_street_mode_key")) {
                BaseWorkspaceItem.SpaceDataItem spaceDataItem3 = new BaseWorkspaceItem.SpaceDataItem(key, 0, 0, "");
                String str = this.mDataItems.get(key);
                spaceDataItem3.mKeyIcon = R.drawable.ic_workspace_focus;
                spaceDataItem3.mValueName = this.mDataItems.get(key).equals(SessionDescription.SUPPORTED_SDP_VERSION) ? "AF" : androidx.concurrent.futures.a.g(str, "m");
                spaceDataItem3.mContentDescription = getDescription(c1289b0.getContentDescriptionString(), spaceDataItem3.mValueName);
                arrayList.add(spaceDataItem3);
            }
            C1309l0 c1309l0 = (C1309l0) Z.a.a().v(C1309l0.class);
            if (key.equals(c1309l0.getKey(i10))) {
                BaseWorkspaceItem.SpaceDataItem spaceDataItem4 = new BaseWorkspaceItem.SpaceDataItem(key, 0, 0, "");
                String strValueOf = String.valueOf(com.android.camera.data.data.j.i(Float.parseFloat(this.mDataItems.get(key)), i10));
                spaceDataItem4.mKeyIcon = R.drawable.ic_workspace_lens;
                spaceDataItem4.mValueName = androidx.concurrent.futures.a.g(strValueOf, "mm");
                spaceDataItem4.mContentDescription = getDescription(c1309l0.getContentDescriptionString(), spaceDataItem4.mValueName);
                arrayList.add(spaceDataItem4);
            }
            getComponentManuallyEV(i10, arrayList, key);
        }
        return arrayList;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceItem
    public final String getTag() {
        return "StreetWorkspaceItem";
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceItem
    public final List<BaseWorkspaceItem.SpaceDataItem> getpanelGridDataList(int i10) {
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < this.mComponentDataList.size(); i11++) {
            String key = this.mComponentDataList.get(i11).getKey(i10);
            C1289b0 c1289b0 = (C1289b0) Z.a.a().v(C1289b0.class);
            c1289b0.getClass();
            if (key.equals("pref_street_mode_key")) {
                BaseWorkspaceItem.SpaceDataItem spaceDataItem = new BaseWorkspaceItem.SpaceDataItem(key, 0, 0, "");
                spaceDataItem.mValueName = this.mDataItems.get(key).equals(SessionDescription.SUPPORTED_SDP_VERSION) ? "AF\nF" : androidx.concurrent.futures.a.g(this.mDataItems.get(key), "m\nF");
                spaceDataItem.mContentDescription = getDescription(c1289b0.getContentDescriptionString(), spaceDataItem.mValueName);
                arrayList.add(spaceDataItem);
            }
            C1309l0 c1309l0 = (C1309l0) Z.a.a().v(C1309l0.class);
            if (key.equals(c1309l0.getKey(i10))) {
                BaseWorkspaceItem.SpaceDataItem spaceDataItem2 = new BaseWorkspaceItem.SpaceDataItem(key, 0, 0, "");
                spaceDataItem2.mValueName = androidx.concurrent.futures.a.g(String.valueOf(com.android.camera.data.data.j.i(Float.parseFloat(this.mDataItems.get(key)), i10)), "mm\nLENS");
                spaceDataItem2.mContentDescription = getDescription(c1309l0.getContentDescriptionString(), spaceDataItem2.mValueName);
                arrayList.add(spaceDataItem2);
            }
            if (key.equals(((B0) Z.a.a().v(B0.class)).getKey(i10))) {
                BaseWorkspaceItem.SpaceDataItem spaceDataItem3 = new BaseWorkspaceItem.SpaceDataItem(key, 0, 0, "");
                String strG = this.mDataItems.get(key);
                Resources resources = Global.getApplication().getResources();
                if (Float.valueOf(strG).floatValue() > 0.0f) {
                    strG = N2.g("+", strG);
                }
                String string = resources.getString(R.string.gya, strG);
                spaceDataItem3.mValueName = string;
                spaceDataItem3.mContentDescription = getDescription(O9.f.parameter_exposure_title, string);
                arrayList.add(spaceDataItem3);
            }
        }
        return arrayList;
    }
}
