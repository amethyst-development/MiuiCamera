package b0;

import A.C0644w3;
import P5.C0996g;
import android.content.Context;
import android.hardware.camera2.CameraCharacteristics;
import android.util.SparseBooleanArray;
import androidx.annotation.NonNull;
import com.android.camera.fragment.top.FragmentTopAlert;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import d6.C2215h;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import w7.C3593b;

/* JADX INFO: renamed from: b0.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1329w extends com.android.camera.data.data.c implements com.android.camera.data.data.k, com.android.camera.data.data.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SparseBooleanArray f11323a;
    public C0996g b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f11324c;

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007d  */
    @Override // com.android.camera.data.data.p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(com.android.camera.data.data.t tVar) {
        boolean z4;
        com.android.camera.data.data.t tVar2 = tVar;
        int i10 = tVar2.f12821a;
        int i11 = tVar2.b;
        C0996g c0996g = tVar2.f12822c;
        int i12 = tVar2.d;
        this.b = c0996g;
        if (c0996g.f7214V1 == null) {
            d6.J<CameraCharacteristics.Key<Integer>> j10 = C2215h.f20905F0;
            Integer num = c0996g.B0(j10.b()) ? (Integer) d6.K.g(c0996g.d, j10, 57005) : null;
            c0996g.f7214V1 = Boolean.valueOf(num != null && (num.intValue() & 1) == 1);
        }
        if (!c0996g.f7214V1.booleanValue()) {
            if (c0996g.f7221W1 == null) {
                d6.J<CameraCharacteristics.Key<Integer>> j11 = C2215h.f20905F0;
                Integer num2 = c0996g.B0(j11.b()) ? (Integer) d6.K.g(c0996g.d, j11, 57005) : null;
                c0996g.f7221W1 = Boolean.valueOf(num2 != null && ((num2.intValue() >> 2) & 1) == 1);
            }
            z4 = c0996g.f7221W1.booleanValue();
        }
        this.f11324c = z4;
        this.mCurrentMode = i10;
        ArrayList arrayList = new ArrayList();
        if (i10 == 171 && this.f11324c) {
            com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
            dVar.f12793c = -1;
            dVar.d = -1;
            dVar.e = -1;
            dVar.f12794f = -1;
            dVar.f12797i = -1;
            dVar.f12798j = -1;
            dVar.f12799k = -1;
            dVar.f12814z = 0;
            dVar.f12804p = SessionDescription.SUPPORTED_SDP_VERSION;
            c4.j jVar = c4.i.f11670a;
            dVar.f12793c = jVar.s(SessionDescription.SUPPORTED_SDP_VERSION);
            dVar.f12794f = jVar.s(SessionDescription.SUPPORTED_SDP_VERSION);
            dVar.f12795g = jVar.w(SessionDescription.SUPPORTED_SDP_VERSION);
            dVar.f12799k = O9.f.portrait_mode_item_title1;
            com.android.camera.data.data.d dVarB = A.P.b(arrayList, dVar);
            dVarB.f12793c = -1;
            dVarB.d = -1;
            dVarB.e = -1;
            dVarB.f12794f = -1;
            dVarB.f12797i = -1;
            dVarB.f12798j = -1;
            dVarB.f12799k = -1;
            dVarB.f12814z = 0;
            dVarB.f12804p = IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE;
            dVarB.f12793c = jVar.s(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
            dVarB.f12794f = jVar.s(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
            dVarB.f12795g = jVar.w(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
            dVarB.f12799k = O9.f.portrait_mode_item_title2;
            arrayList.add(dVarB);
        } else if (i12 == 0) {
            boolean z7 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.e.c3() && i11 == 0 && (i10 == 163 || i10 == 167 || i10 == 228 || com.android.camera.module.L.m(i10) || i10 == 173 || i10 == 171)) {
                com.android.camera.data.data.d dVar2 = new com.android.camera.data.data.d();
                dVar2.f12793c = -1;
                dVar2.d = -1;
                dVar2.e = -1;
                dVar2.f12794f = -1;
                dVar2.f12797i = -1;
                dVar2.f12798j = -1;
                dVar2.f12799k = -1;
                dVar2.f12814z = 0;
                dVar2.f12804p = SessionDescription.SUPPORTED_SDP_VERSION;
                c4.j jVar2 = c4.i.f11670a;
                dVar2.f12793c = jVar2.b0(SessionDescription.SUPPORTED_SDP_VERSION);
                dVar2.f12794f = jVar2.b0(SessionDescription.SUPPORTED_SDP_VERSION);
                dVar2.f12795g = jVar2.e(SessionDescription.SUPPORTED_SDP_VERSION);
                dVar2.f12799k = O9.f.cvtype_item_btn_title2;
                com.android.camera.data.data.d dVarB2 = A.P.b(arrayList, dVar2);
                dVarB2.f12793c = -1;
                dVarB2.d = -1;
                dVarB2.e = -1;
                dVarB2.f12794f = -1;
                dVarB2.f12797i = -1;
                dVarB2.f12798j = -1;
                dVarB2.f12799k = -1;
                dVarB2.f12814z = 0;
                dVarB2.f12804p = IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE;
                dVarB2.f12793c = jVar2.b0(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
                dVarB2.f12794f = jVar2.b0(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
                dVarB2.f12795g = jVar2.e(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
                dVarB2.f12799k = O9.f.cvtype_item_btn_title1;
                arrayList.add(dVarB2);
            }
        }
        this.mItems = Collections.unmodifiableList(arrayList);
    }

    @Override // com.android.camera.data.data.l
    public final void clear(Object obj) {
        SparseBooleanArray sparseBooleanArray = this.f11323a;
        if (sparseBooleanArray != null) {
            sparseBooleanArray.clear();
        }
    }

    public final String g(int i10) {
        if (j(this.mCurrentMode)) {
            return SessionDescription.SUPPORTED_SDP_VERSION;
        }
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
    public final String getComponentValue(int i10) {
        if (j(this.mCurrentMode)) {
            return SessionDescription.SUPPORTED_SDP_VERSION;
        }
        return isEmpty() ? SessionDescription.SUPPORTED_SDP_VERSION : super.getComponentValue(this.mCurrentMode);
    }

    @Override // com.android.camera.data.data.c
    public final int getContentDescriptionString() {
        return O9.f.config_name_photography_style;
    }

    @Override // com.android.camera.data.data.c
    @NonNull
    public final String getDefaultValue(int i10) {
        return i10 != 167 ? (i10 == 171 || !(i10 == 225 || i10 == 229)) ? SessionDescription.SUPPORTED_SDP_VERSION : IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE : IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE;
    }

    @Override // com.android.camera.data.data.c
    public final String getDisableReasonString(Context context) {
        int i10;
        if (context == null) {
            return null;
        }
        if (com.android.camera.data.data.j.X()) {
            i10 = ((C1293d0) Z.a.a().v(C1293d0.class)).d;
        } else {
            i10 = com.android.camera.data.data.j.b0(this.mCurrentMode, this.b) ? O9.f.pref_camera_picture_format_ultra_raw : com.android.camera.data.data.j.Q(this.mCurrentMode) ? O9.f.pref_camera_picture_format_raw : 0;
        }
        if (i10 == 0) {
            return null;
        }
        return context.getString(O9.f.cv_type_switch_diabled_tip_content, context.getString(i10));
    }

    @Override // com.android.camera.data.data.c
    public final int getDisplayTitleString() {
        return O9.f.cv_display_title;
    }

    @Override // com.android.camera.data.data.c
    public final List<com.android.camera.data.data.d> getItems() {
        return this.mItems;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x001f  */
    @Override // com.android.camera.data.data.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String getKey(int i10) {
        String strI;
        if (i10 == 167) {
            strI = "pref_camera_cv_type_key";
        } else {
            if (i10 != 171) {
                if (i10 == 225 || i10 == 229) {
                }
            } else if (this.f11324c) {
                strI = C0644w3.i("pref_camera_cv_type_key_", i10);
            }
            strI = "pref_camera_cv_type_key163";
        }
        return com.android.camera.data.data.h.o0() ? com.android.camera.data.data.c.getKey4ExternalScreen(strI) : strI;
    }

    @Override // com.android.camera.data.data.c
    public final String getPersistValue(int i10) {
        return super.getComponentValue(i10);
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentConfigCvType";
    }

    public final com.android.camera.data.data.d h() {
        String componentValue = getComponentValue(FragmentTopAlert.FRAGMENT_INFO);
        for (com.android.camera.data.data.d dVar : this.mItems) {
            if (componentValue.equals(dVar.f12804p)) {
                return dVar;
            }
        }
        return null;
    }

    public final int i(String str) {
        return (this.mCurrentMode == 171 && this.f11324c) ? str.equals(SessionDescription.SUPPORTED_SDP_VERSION) ? O9.f.portrait_cvtype_item_title2 : O9.f.portrait_cvtype_item_title1 : str.equals(SessionDescription.SUPPORTED_SDP_VERSION) ? O9.f.tip_cvtype_title2 : O9.f.tip_cvtype_title1;
    }

    public final boolean j(int i10) {
        SparseBooleanArray sparseBooleanArray = this.f11323a;
        if (sparseBooleanArray == null) {
            return false;
        }
        if (com.android.camera.data.data.h.o0()) {
            i10 = -i10;
        }
        return sparseBooleanArray.get(i10);
    }

    public final void k(int i10, boolean z4) {
        if (this.f11323a == null) {
            this.f11323a = new SparseBooleanArray();
        }
        SparseBooleanArray sparseBooleanArray = this.f11323a;
        if (com.android.camera.data.data.h.o0()) {
            i10 = -i10;
        }
        sparseBooleanArray.put(i10, z4);
    }

    @Override // com.android.camera.data.data.c
    public final void setComponentValue(int i10, String str) {
        if (i10 == 160) {
            i10 = this.mCurrentMode;
        }
        super.setComponentValue(i10, str);
    }
}
