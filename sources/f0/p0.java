package f0;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import f0.w0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class p0 extends com.android.camera.data.data.c implements w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f21908a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public s0 f21909c;
    public HashMap<Integer, List<com.android.camera.data.data.d>> d;

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.android.camera.data.data.p
    public final void c(w0.a aVar) {
        HashMap<Integer, List<com.android.camera.data.data.d>> map = new HashMap<>();
        this.d = map;
        int i10 = aVar.f12821a;
        if (i10 != 167) {
            if (i10 != 225) {
                return;
            }
            String strValueOf = String.valueOf(32);
            com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
            dVar.f12793c = -1;
            dVar.d = -1;
            dVar.e = -1;
            dVar.f12794f = -1;
            dVar.f12797i = -1;
            dVar.f12798j = -1;
            dVar.f12814z = 0;
            dVar.f12804p = strValueOf;
            dVar.f12799k = O9.f.workspace_street_desc_custom_ugc;
            map.put(32, Arrays.asList(dVar));
            return;
        }
        ArrayList arrayList = new ArrayList();
        String strValueOf2 = String.valueOf(2);
        com.android.camera.data.data.d dVar2 = new com.android.camera.data.data.d();
        dVar2.f12793c = -1;
        dVar2.d = -1;
        dVar2.e = -1;
        dVar2.f12794f = -1;
        dVar2.f12797i = -1;
        dVar2.f12798j = -1;
        dVar2.f12814z = 0;
        dVar2.f12804p = strValueOf2;
        dVar2.f12799k = O9.f.manual_picture_style_desc_custom;
        arrayList.add(dVar2);
        String strValueOf3 = String.valueOf(8);
        com.android.camera.data.data.d dVar3 = new com.android.camera.data.data.d();
        dVar3.f12793c = -1;
        dVar3.d = -1;
        dVar3.e = -1;
        dVar3.f12794f = -1;
        dVar3.f12797i = -1;
        dVar3.f12798j = -1;
        dVar3.f12814z = 0;
        dVar3.f12804p = strValueOf3;
        dVar3.f12799k = O9.f.manual_picture_style_desc_custom_ugc;
        arrayList.add(dVar3);
        this.d.put(10, arrayList);
        HashMap<Integer, List<com.android.camera.data.data.d>> map2 = this.d;
        String strValueOf4 = String.valueOf(4);
        com.android.camera.data.data.d dVar4 = new com.android.camera.data.data.d();
        dVar4.f12793c = -1;
        dVar4.d = -1;
        dVar4.e = -1;
        dVar4.f12794f = -1;
        dVar4.f12797i = -1;
        dVar4.f12798j = -1;
        dVar4.f12814z = 0;
        dVar4.f12804p = strValueOf4;
        dVar4.f12799k = O9.f.manual_picture_style;
        map2.put(4, Arrays.asList(dVar4));
        HashMap<Integer, List<com.android.camera.data.data.d>> map3 = this.d;
        String strValueOf5 = String.valueOf(16);
        com.android.camera.data.data.d dVar5 = new com.android.camera.data.data.d();
        dVar5.f12793c = -1;
        dVar5.d = -1;
        dVar5.e = -1;
        dVar5.f12794f = -1;
        dVar5.f12797i = -1;
        dVar5.f12798j = -1;
        dVar5.f12814z = 0;
        dVar5.f12804p = strValueOf5;
        dVar5.f12799k = O9.f.workspace_manually_desc_custom_ugc;
        map3.put(16, Arrays.asList(dVar5));
    }

    public final List<com.android.camera.data.data.d> g() {
        List<com.android.camera.data.data.d> list = this.d.get(Integer.valueOf(this.b));
        if (list != null && list.size() > 0) {
            this.f21908a = list.get(0).f12804p;
            if (!TextUtils.isEmpty(this.f21909c.f21942i) && list.size() >= 2) {
                String str = list.get(1).f12804p;
            }
        }
        return list;
    }

    @Override // com.android.camera.data.data.c
    @NonNull
    public final String getDefaultValue(int i10) {
        return this.f21908a;
    }

    @Override // com.android.camera.data.data.c
    public final int getDisplayTitleString() {
        return 0;
    }

    @Override // com.android.camera.data.data.c
    public final List<com.android.camera.data.data.d> getItems() {
        return null;
    }

    @Override // com.android.camera.data.data.c
    public final String getKey(int i10) {
        return null;
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentRunningWorkSpace";
    }
}
