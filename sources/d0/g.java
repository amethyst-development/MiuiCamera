package d0;

import P5.C0996g;
import P9.B;
import android.graphics.SurfaceTexture;
import android.util.Size;
import androidx.annotation.NonNull;
import com.android.camera.data.data.t;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.xiaomi.camera.basic.Global;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import w7.C3593b;

/* JADX INFO: loaded from: classes.dex */
public final class g extends com.android.camera.data.data.c implements com.android.camera.data.data.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f20603a;

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.android.camera.data.data.p
    public final void c(t tVar) {
        t tVar2 = tVar;
        int i10 = tVar2.f12821a;
        if (i10 == 183 || i10 == 190) {
            ArrayList arrayList = new ArrayList();
            i(tVar2.f12822c, arrayList);
            this.mItems = Collections.unmodifiableList(arrayList);
        }
    }

    @Override // com.android.camera.data.data.c
    public final boolean disableUpdate() {
        return this.mItems == null || this.mItems.size() == 1;
    }

    public final String g(int i10) {
        String str = null;
        if (isEmpty()) {
            return null;
        }
        String componentValue = getComponentValue(i10);
        if (this.mItems.size() < 2) {
            return componentValue;
        }
        int i11 = 0;
        while (i11 < this.mItems.size()) {
            String str2 = this.mItems.get(i11).f12804p;
            int i12 = i11 + 1;
            int i13 = i11 == this.mItems.size() + (-1) ? 0 : i12;
            if (str2.equals(componentValue)) {
                str = this.mItems.get(i13).f12804p;
            }
            i11 = i12;
        }
        return str;
    }

    @Override // com.android.camera.data.data.c
    @NonNull
    public final String getDefaultValue(int i10) {
        return this.f20603a;
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final int getDisplayTitleString() {
        return O9.f.pref_video_quality_title;
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final List<com.android.camera.data.data.d> getItems() {
        if (this.mItems == null) {
            Log.e(this.TAG, "List is empty!", new Object[0]);
        }
        return this.mItems == null ? Collections.emptyList() : this.mItems;
    }

    @Override // com.android.camera.data.data.c
    public final String getKey(int i10) {
        return "pref_mi_live_quality";
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentLiveVideoQuality";
    }

    public final String h(int i10) {
        String componentValue = getComponentValue(i10);
        componentValue.getClass();
        if (componentValue.equals("5") || componentValue.equals("6")) {
            return Global.getApplication().getString(O9.f.video_quality_fps_30);
        }
        return null;
    }

    public final void i(C0996g c0996g, ArrayList arrayList) {
        List listC0 = c0996g.c0(c0996g.b, SurfaceTexture.class);
        if (listC0.contains(new Size(1280, 720))) {
            com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
            dVar.f12793c = -1;
            dVar.d = -1;
            dVar.e = -1;
            dVar.f12794f = -1;
            dVar.f12797i = -1;
            dVar.f12798j = -1;
            dVar.f12799k = -1;
            dVar.f12814z = 0;
            dVar.f12804p = "5";
            c4.j jVar = c4.i.f11670a;
            dVar.f12793c = jVar.B("5", true);
            dVar.f12794f = jVar.B("5", true);
            dVar.f12795g = jVar.B("5", true);
            dVar.f12802n = "720P";
            arrayList.add(dVar);
        }
        if (listC0.contains(new Size(1920, 1080))) {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.e.getClass();
            com.android.camera.data.data.d dVar2 = new com.android.camera.data.data.d();
            dVar2.f12793c = -1;
            dVar2.d = -1;
            dVar2.e = -1;
            dVar2.f12794f = -1;
            dVar2.f12797i = -1;
            dVar2.f12798j = -1;
            dVar2.f12799k = -1;
            dVar2.f12814z = 0;
            dVar2.f12804p = "6";
            c4.j jVar2 = c4.i.f11670a;
            dVar2.f12793c = jVar2.B("6", true);
            dVar2.f12794f = jVar2.B("6", true);
            dVar2.f12795g = jVar2.B("6", true);
            dVar2.f12802n = "1080P";
            arrayList.add(dVar2);
        }
        boolean z7 = C3593b.f29847h;
        C3593b.C0436b.f29857a.e.getClass();
        this.f20603a = B.g(-1898253120, "\uf4f5");
    }

    @Override // com.android.camera.data.data.c
    public final boolean isShowText() {
        return false;
    }

    public final boolean j(int i10, int i11) {
        C0996g c0996gO = F3.f.T().O(i11);
        if (c0996gO == null) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        i(c0996gO, arrayList);
        String componentValue = getComponentValue(i10);
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            if (((com.android.camera.data.data.d) arrayList.get(i12)).f12804p.equals(componentValue)) {
                return true;
            }
        }
        return false;
    }
}
