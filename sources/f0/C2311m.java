package f0;

import P5.C0996g;
import android.content.res.Resources;
import androidx.annotation.NonNull;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.xiaomi.camera.basic.Global;
import d6.C2215h;
import f0.w0;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: f0.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2311m extends com.android.camera.data.data.c implements w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f21899a;
    public float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f21900c;
    public String d;
    public String e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f21901f;

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.android.camera.data.data.p
    public final void c(w0.a aVar) {
        w0.a aVar2 = aVar;
        boolean zQ0 = aVar2.f12822c.q0();
        this.f21899a = zQ0;
        if (zQ0) {
            Resources resources = Global.getApplication().getResources();
            int i10 = O9.f.top_operational_tip_on;
            int i11 = O9.f.clear_subject_capture;
            this.f21900c = resources.getString(i10, resources.getString(i11));
            this.d = resources.getString(O9.f.top_operational_tip_off, resources.getString(i11));
            this.f21901f = resources.getString(O9.f.accessibility_desc_res_on_state, resources.getString(i11));
            this.e = resources.getString(O9.f.accessibility_desc_res_off_state, resources.getString(i11));
            this.mCurrentMode = aVar2.f12821a;
            C0996g c0996g = aVar2.f12822c;
            if (c0996g.f7146L5 == null) {
                if (c0996g.q0()) {
                    byte[] bArr = (byte[]) d6.K.g(c0996g.d, C2215h.m4, 57005);
                    ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(bArr.length).order(ByteOrder.LITTLE_ENDIAN);
                    byteBufferOrder.put(bArr, 4, 4);
                    byteBufferOrder.rewind();
                    c0996g.f7146L5 = Float.valueOf(byteBufferOrder.getFloat());
                } else {
                    c0996g.f7146L5 = Float.valueOf(-1.0f);
                }
            }
            this.b = c0996g.f7146L5.floatValue();
            this.mItems = new ArrayList();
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
            dVar.f12804p = com.android.camera.data.data.c.VALUE_ON;
            c4.j jVar = c4.i.f11670a;
            dVar.f12793c = jVar.I(com.android.camera.data.data.c.VALUE_ON);
            dVar.e = jVar.I(com.android.camera.data.data.c.VALUE_ON);
            dVar.f12794f = jVar.I(com.android.camera.data.data.c.VALUE_ON);
            dVar.f12799k = i11;
            dVar.f12810v = this.f21901f;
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
            dVar2.f12804p = com.android.camera.data.data.c.VALUE_OFF;
            dVar2.f12793c = jVar.I(com.android.camera.data.data.c.VALUE_OFF);
            dVar2.e = jVar.I(com.android.camera.data.data.c.VALUE_OFF);
            dVar2.f12794f = jVar.I(com.android.camera.data.data.c.VALUE_OFF);
            dVar2.f12799k = i11;
            dVar2.f12810v = this.e;
            list2.add(dVar2);
            b0.L l8 = (b0.L) Z.a.a().v(b0.L.class);
            if (l8 == null || !l8.isSwitchOn(this.mCurrentMode)) {
                return;
            }
            setComponentValue(this.mCurrentMode, com.android.camera.data.data.c.VALUE_OFF);
        }
    }

    public final com.android.camera.data.data.d g() {
        if (this.mItems == null || this.mItems.isEmpty()) {
            return null;
        }
        String componentValue = getComponentValue(getCurrentMode());
        for (com.android.camera.data.data.d dVar : this.mItems) {
            if (componentValue.equals(dVar.f12804p)) {
                return dVar;
            }
        }
        return null;
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final int getContentDescriptionString() {
        return O9.f.clear_subject_capture;
    }

    @Override // com.android.camera.data.data.c
    @NonNull
    public final String getDefaultValue(int i10) {
        return com.android.camera.data.data.c.VALUE_OFF;
    }

    @Override // com.android.camera.data.data.c
    public final int getDisplayTitleString() {
        return O9.f.clear_subject_capture;
    }

    @Override // com.android.camera.data.data.c
    public final List<com.android.camera.data.data.d> getItems() {
        return this.mItems;
    }

    @Override // com.android.camera.data.data.c
    public final String getKey(int i10) {
        return "pref_car_panning_capture";
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentRunningCarPanning";
    }

    public final int h() {
        com.android.camera.data.data.d dVarG = g();
        if (dVarG != null) {
            return dVarG.f12793c;
        }
        return -1;
    }

    @Override // com.android.camera.data.data.c
    public final boolean isSwitchOn(int i10) {
        return com.android.camera.data.data.c.VALUE_ON.equals(getComponentValue(i10));
    }
}
