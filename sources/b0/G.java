package b0;

import A3.s2;
import android.util.Pair;
import androidx.annotation.NonNull;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import java.util.ArrayList;
import java.util.List;
import w7.C3593b;

/* JADX INFO: loaded from: classes.dex */
public final class G extends com.android.camera.data.data.c implements com.android.camera.data.data.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f11210a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f11211c;

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.android.camera.data.data.p
    public final void c(com.android.camera.data.data.t tVar) {
        com.android.camera.data.data.t tVar2 = tVar;
        this.b = false;
        i((Z.a.g().f20609l ? 0 : 2) | 29, false);
        if (s2.p()) {
            this.b = isSupportMode(tVar2.f12821a);
        } else {
            this.b = false;
        }
        if (this.mItems == null) {
            this.mItems = new ArrayList();
        } else {
            this.mItems.clear();
        }
        if (this.b) {
            List<com.android.camera.data.data.d> list = this.mItems;
            com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
            dVar.f12793c = -1;
            dVar.d = -1;
            dVar.e = -1;
            dVar.f12794f = -1;
            dVar.f12797i = -1;
            dVar.f12798j = -1;
            dVar.f12799k = -1;
            dVar.f12814z = 0;
            dVar.f12804p = com.android.camera.data.data.c.VALUE_OFF;
            c4.j jVar = c4.i.f11670a;
            dVar.f12793c = jVar.m(false);
            dVar.e = jVar.m(false);
            dVar.f12794f = jVar.m(false);
            dVar.f12795g = jVar.m(false);
            dVar.f12799k = O9.f.accessibility_camera_liveshot_off;
            list.add(dVar);
            List<com.android.camera.data.data.d> list2 = this.mItems;
            com.android.camera.data.data.d dVar2 = new com.android.camera.data.data.d();
            dVar2.f12793c = -1;
            dVar2.d = -1;
            dVar2.e = -1;
            dVar2.f12794f = -1;
            dVar2.f12797i = -1;
            dVar2.f12798j = -1;
            dVar2.f12799k = -1;
            dVar2.f12814z = 0;
            dVar2.f12804p = com.android.camera.data.data.c.VALUE_ON;
            dVar2.f12793c = jVar.m(true);
            dVar2.e = jVar.m(true);
            dVar2.f12794f = jVar.m(true);
            dVar2.f12795g = jVar.m(true);
            dVar2.f12799k = O9.f.accessibility_camera_liveshot_on;
            list2.add(dVar2);
        }
    }

    @JacocoForceIgnore
    public final void g(T9.a aVar, String str) {
        this.f11211c = 0;
        this.f11210a = false;
        if (str != null && !str.trim().isEmpty()) {
            aVar.q("pref_camera_live_shot_enabled", str);
            return;
        }
        aVar.r("pref_camera_live_shot_enabled");
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        if (C3593b.G()) {
            aVar.r(com.android.camera.data.data.c.getKey4ExternalScreen("pref_camera_live_shot_enabled"));
        }
    }

    @Override // com.android.camera.data.data.c
    public final Pair<Integer, String> getComponentValueJudgeSelect(int i10, String str) {
        int i11;
        if (!this.b || this.f11210a) {
            i11 = 1;
            str = com.android.camera.data.data.c.VALUE_OFF;
        } else {
            i11 = 0;
        }
        return new Pair<>(Integer.valueOf(i11), str);
    }

    @Override // com.android.camera.data.data.c
    @NonNull
    @JacocoForceIgnore
    public final String getDefaultValue(int i10) {
        return com.android.camera.data.data.c.VALUE_OFF;
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final int getDisplayTitleString() {
        return O9.f.pref_retain_live_shot;
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final List<com.android.camera.data.data.d> getItems() {
        return this.mItems;
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final String getKey(int i10) {
        return com.android.camera.data.data.h.o0() ? com.android.camera.data.data.c.getKey4ExternalScreen("pref_camera_live_shot_enabled") : "pref_camera_live_shot_enabled";
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentConfigLiveShot";
    }

    public final void h(boolean z4) {
        this.f11211c = 0;
        this.f11210a = false;
        setComponentValue(this.mCurrentMode, z4 ? com.android.camera.data.data.c.VALUE_ON : com.android.camera.data.data.c.VALUE_OFF);
    }

    @JacocoForceIgnore
    public final boolean i(int i10, boolean z4) {
        if (z4) {
            int i11 = this.f11211c;
            if ((i11 & i10) != 0) {
                return false;
            }
            this.f11211c = i11 | i10;
        } else {
            int i12 = this.f11211c;
            if ((i12 & i10) == 0) {
                return false;
            }
            this.f11211c = i12 & (~i10);
        }
        Log.d("ComponentConfigLiveShot", "trySetClose : mutexType = " + i10 + ", close = " + z4 + ", mMutexState = " + Integer.toBinaryString(this.f11211c), new Object[0]);
        this.f11210a = this.f11211c != 0;
        return true;
    }

    @Override // com.android.camera.data.data.c
    public final boolean isSupportMode(int i10) {
        return i10 == 163;
    }

    @Override // com.android.camera.data.data.c
    public final boolean isSwitchOn(int i10) {
        if (!this.b) {
            return false;
        }
        if (Z.a.f().L()) {
            return true;
        }
        if (this.f11210a) {
            return false;
        }
        return com.android.camera.data.data.c.VALUE_ON.equals(getComponentValue(i10));
    }

    @Override // com.android.camera.data.data.c
    public final boolean onAgentOperation(int i10, String str) {
        super.onAgentOperation(i10, str);
        str.getClass();
        if (str.equals(com.android.camera.data.data.c.VALUE_ON)) {
            setComponentValue(i10, com.android.camera.data.data.c.VALUE_ON);
            return true;
        }
        if (!str.equals(com.android.camera.data.data.c.VALUE_OFF)) {
            return false;
        }
        setComponentValue(i10, com.android.camera.data.data.c.VALUE_OFF);
        return true;
    }
}
