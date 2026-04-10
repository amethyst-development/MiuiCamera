package f0;

import P5.C0996g;
import android.text.TextUtils;
import androidx.exifinterface.media.ExifInterface;
import b0.C1315o0;
import com.android.camera.jacoco.JacocoIgnore;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import f0.w0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: f0.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2310l extends com.android.camera.data.data.c implements w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f21897a;
    public byte b;

    public C2310l(s0 s0Var) {
        super(s0Var);
        this.f21897a = new ArrayList();
        this.b = (byte) 0;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.android.camera.data.data.p
    public final void c(w0.a aVar) {
        ArrayList<Integer> arrayListK;
        byte b;
        char c6 = 2;
        w0.a aVar2 = aVar;
        C0996g c0996g = aVar2.f12822c;
        this.mItems = null;
        if (aVar2.f12821a != 171) {
            return;
        }
        byte bL = c0996g.l();
        this.b = bL;
        if (bL == 1) {
            ArrayList arrayList = this.f21897a;
            if (arrayList.isEmpty()) {
                com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
                dVar.d = -1;
                dVar.e = -1;
                dVar.f12797i = -1;
                dVar.f12798j = -1;
                dVar.f12814z = 0;
                dVar.f12804p = "4";
                dVar.f12793c = O9.c.ic_beauty_lens_panel_bokeh;
                dVar.f12794f = O9.c.ic_vector_bokeh_cv;
                dVar.f12799k = O9.f.beauty_lens_none;
                com.android.camera.data.data.d dVarB = A.P.b(arrayList, dVar);
                dVarB.d = -1;
                dVarB.e = -1;
                dVarB.f12797i = -1;
                dVarB.f12798j = -1;
                dVarB.f12814z = 0;
                dVarB.f12804p = SessionDescription.SUPPORTED_SDP_VERSION;
                dVarB.f12793c = O9.c.ic_beauty_lens_panel_portrait;
                dVarB.f12794f = O9.c.ic_beauty_lens_1;
                dVarB.f12799k = O9.f.beauty_lens_1;
                com.android.camera.data.data.d dVarB2 = A.P.b(arrayList, dVarB);
                dVarB2.d = -1;
                dVarB2.e = -1;
                dVarB2.f12797i = -1;
                dVarB2.f12798j = -1;
                dVarB2.f12814z = 0;
                dVarB2.f12804p = ExifInterface.GPS_MEASUREMENT_2D;
                dVarB2.f12793c = O9.c.ic_beauty_lens_panel_pet;
                dVarB2.f12794f = O9.c.ic_beauty_lens_2;
                dVarB2.f12799k = O9.f.beauty_lens_2;
                com.android.camera.data.data.d dVarB3 = A.P.b(arrayList, dVarB2);
                dVarB3.d = -1;
                dVarB3.e = -1;
                dVarB3.f12797i = -1;
                dVarB3.f12798j = -1;
                dVarB3.f12814z = 0;
                dVarB3.f12804p = IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE;
                dVarB3.f12793c = O9.c.ic_beauty_lens_panel_food;
                dVarB3.f12794f = O9.c.ic_beauty_lens_3;
                dVarB3.f12799k = O9.f.beauty_lens_3;
                com.android.camera.data.data.d dVarB4 = A.P.b(arrayList, dVarB3);
                dVarB4.d = -1;
                dVarB4.e = -1;
                dVarB4.f12797i = -1;
                dVarB4.f12798j = -1;
                dVarB4.f12814z = 0;
                dVarB4.f12804p = ExifInterface.GPS_MEASUREMENT_3D;
                dVarB4.f12793c = O9.c.ic_beauty_lens_panel_fine;
                dVarB4.f12794f = O9.c.ic_beauty_lens_4;
                dVarB4.f12799k = O9.f.beauty_lens_4;
                arrayList.add(dVarB4);
            }
        } else if (bL == 2) {
            ArrayList arrayList2 = this.f21897a;
            if (arrayList2.isEmpty()) {
                com.android.camera.data.data.d dVar2 = new com.android.camera.data.data.d();
                dVar2.d = -1;
                dVar2.e = -1;
                dVar2.f12797i = -1;
                dVar2.f12798j = -1;
                dVar2.f12814z = 0;
                dVar2.f12804p = SessionDescription.SUPPORTED_SDP_VERSION;
                dVar2.f12793c = O9.c.ic_beauty_lens_normal;
                int i10 = O9.c.ic_vector_cv_lens;
                dVar2.f12794f = i10;
                int i11 = O9.f.cv_lens_standard;
                dVar2.f12799k = i11;
                dVar2.f12801m = i11;
                com.android.camera.data.data.d dVarB5 = A.P.b(arrayList2, dVar2);
                dVarB5.d = -1;
                dVarB5.e = -1;
                dVarB5.f12797i = -1;
                dVarB5.f12798j = -1;
                dVarB5.f12814z = 0;
                dVarB5.f12804p = IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE;
                dVarB5.f12793c = O9.c.ic_beauty_lens_swirly_bokeh;
                dVarB5.f12794f = i10;
                int i12 = O9.f.cv_lens_rotary_focus;
                dVarB5.f12799k = i12;
                dVarB5.f12801m = i12;
                com.android.camera.data.data.d dVarB6 = A.P.b(arrayList2, dVarB5);
                dVarB6.d = -1;
                dVarB6.e = -1;
                dVarB6.f12797i = -1;
                dVarB6.f12798j = -1;
                dVarB6.f12814z = 0;
                dVarB6.f12804p = ExifInterface.GPS_MEASUREMENT_3D;
                dVarB6.f12793c = O9.c.ic_beauty_lens_soft_focus;
                dVarB6.f12794f = i10;
                int i13 = O9.f.cv_lens_soft_focus;
                dVarB6.f12799k = i13;
                dVarB6.f12801m = i13;
                com.android.camera.data.data.d dVarB7 = A.P.b(arrayList2, dVarB6);
                dVarB7.d = -1;
                dVarB7.e = -1;
                dVarB7.f12797i = -1;
                dVarB7.f12798j = -1;
                dVarB7.f12814z = 0;
                dVarB7.f12804p = ExifInterface.GPS_MEASUREMENT_2D;
                dVarB7.f12793c = O9.c.ic_beauty_lens_bubble;
                dVarB7.f12794f = i10;
                int i14 = O9.f.beauty_lens_bubble;
                dVarB7.f12799k = i14;
                dVarB7.f12801m = i14;
                arrayList2.add(dVarB7);
            }
        } else if (bL == 3) {
            ArrayList arrayList3 = this.f21897a;
            if (arrayList3.isEmpty() && (arrayListK = ((b0) Z.a.i().v(b0.class)).k()) != null && !arrayListK.isEmpty()) {
                String[] strArr = (String[]) arrayListK.stream().map(new A3.H(24)).toArray(new C1315o0(1));
                int length = strArr.length;
                int i15 = 0;
                while (i15 < length) {
                    String str = strArr[i15];
                    str.getClass();
                    switch (str.hashCode()) {
                        case 48:
                            b = !str.equals(SessionDescription.SUPPORTED_SDP_VERSION) ? (byte) -1 : (byte) 0;
                            break;
                        case 49:
                            b = !str.equals(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE) ? (byte) -1 : (byte) 1;
                            break;
                        case 50:
                            b = !str.equals(ExifInterface.GPS_MEASUREMENT_2D) ? (byte) -1 : c6;
                            break;
                        case 51:
                            b = !str.equals(ExifInterface.GPS_MEASUREMENT_3D) ? (byte) -1 : (byte) 3;
                            break;
                        case 1569:
                            b = !str.equals("12") ? (byte) -1 : (byte) 4;
                            break;
                        case 1507423:
                            b = !str.equals("1000") ? (byte) -1 : (byte) 5;
                            break;
                        default:
                            b = -1;
                            break;
                    }
                    switch (b) {
                        case 0:
                            com.android.camera.data.data.d dVar3 = new com.android.camera.data.data.d();
                            dVar3.d = -1;
                            dVar3.e = -1;
                            dVar3.f12797i = -1;
                            dVar3.f12798j = -1;
                            dVar3.f12814z = 0;
                            dVar3.f12804p = SessionDescription.SUPPORTED_SDP_VERSION;
                            dVar3.f12793c = O9.c.ic_cv_lens_four_none;
                            dVar3.f12794f = O9.c.ic_vector_cv_lens;
                            int i16 = O9.f.cv_lens_standard;
                            dVar3.f12799k = i16;
                            dVar3.f12801m = i16;
                            arrayList3.add(dVar3);
                            break;
                        case 1:
                            com.android.camera.data.data.d dVar4 = new com.android.camera.data.data.d();
                            dVar4.d = -1;
                            dVar4.e = -1;
                            dVar4.f12797i = -1;
                            dVar4.f12798j = -1;
                            dVar4.f12814z = 0;
                            dVar4.f12804p = IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE;
                            dVar4.f12793c = O9.c.ic_cv_lens_swirly_bokeh;
                            dVar4.f12794f = O9.c.ic_vector_cv_lens;
                            int i17 = O9.f.cv_lens_rotary_focus;
                            dVar4.f12799k = i17;
                            dVar4.f12801m = i17;
                            arrayList3.add(dVar4);
                            break;
                        case 2:
                            com.android.camera.data.data.d dVar5 = new com.android.camera.data.data.d();
                            dVar5.d = -1;
                            dVar5.e = -1;
                            dVar5.f12797i = -1;
                            dVar5.f12798j = -1;
                            dVar5.f12814z = 0;
                            dVar5.f12804p = ExifInterface.GPS_MEASUREMENT_2D;
                            dVar5.f12793c = O9.c.ic_cv_lens_bubble_bokeh;
                            dVar5.f12794f = O9.c.ic_vector_cv_lens;
                            dVar5.f12799k = O9.f.cv_lens_bubble;
                            dVar5.f12801m = O9.f.beauty_lens_bubble;
                            arrayList3.add(dVar5);
                            break;
                        case 3:
                            com.android.camera.data.data.d dVar6 = new com.android.camera.data.data.d();
                            dVar6.d = -1;
                            dVar6.e = -1;
                            dVar6.f12797i = -1;
                            dVar6.f12798j = -1;
                            dVar6.f12814z = 0;
                            dVar6.f12804p = ExifInterface.GPS_MEASUREMENT_3D;
                            dVar6.f12793c = O9.c.ic_cv_lens_soft_focus;
                            dVar6.f12794f = O9.c.ic_vector_cv_lens;
                            int i18 = O9.f.cv_lens_soft_focus;
                            dVar6.f12799k = i18;
                            dVar6.f12801m = i18;
                            arrayList3.add(dVar6);
                            break;
                        case 4:
                            com.android.camera.data.data.d dVar7 = new com.android.camera.data.data.d();
                            dVar7.d = -1;
                            dVar7.e = -1;
                            dVar7.f12797i = -1;
                            dVar7.f12798j = -1;
                            dVar7.f12814z = 0;
                            dVar7.f12804p = "12";
                            dVar7.f12793c = O9.c.ic_cv_lens_wide_screen;
                            dVar7.f12794f = O9.c.ic_vector_cv_lens;
                            int i19 = O9.f.cinematic_flare_oval;
                            dVar7.f12799k = i19;
                            dVar7.f12801m = i19;
                            arrayList3.add(dVar7);
                            break;
                        case 5:
                            com.android.camera.data.data.d dVar8 = new com.android.camera.data.data.d();
                            dVar8.d = -1;
                            dVar8.e = -1;
                            dVar8.f12797i = -1;
                            dVar8.f12798j = -1;
                            dVar8.f12814z = 0;
                            dVar8.f12804p = "1000";
                            dVar8.f12793c = O9.c.ic_effect_off;
                            dVar8.f12794f = O9.c.ic_vector_cv_lens;
                            int i20 = O9.f.lighting_pattern_null;
                            dVar8.f12799k = i20;
                            dVar8.f12801m = i20;
                            arrayList3.add(dVar8);
                            break;
                    }
                    i15++;
                    c6 = 2;
                }
            }
        }
        this.mItems = Collections.unmodifiableList(this.f21897a);
    }

    @Override // com.android.camera.data.data.c
    public final boolean checkValueValid(int i10, String str) {
        List<com.android.camera.data.data.d> list = this.mItems;
        if (list == null) {
            return false;
        }
        Iterator<com.android.camera.data.data.d> it = list.iterator();
        while (it.hasNext()) {
            if (TextUtils.equals(str, it.next().f12804p)) {
                return true;
            }
        }
        return false;
    }

    public final boolean g() {
        return this.b == 3 ? (getComponentValue(171).equals("4") || getComponentValue(171).equals("1000")) ? false : true : (getComponentValue(171).equals("4") || getComponentValue(171).equals(SessionDescription.SUPPORTED_SDP_VERSION)) ? false : true;
    }

    @Override // com.android.camera.data.data.c
    @JacocoIgnore(ignore = false, key = "isSupportBokehAdjust", type = 0)
    public final String getDefaultValue(int i10) {
        return this.b >= 2 ? SessionDescription.SUPPORTED_SDP_VERSION : "4";
    }

    @Override // com.android.camera.data.data.c
    public final int getDisplayTitleString() {
        return 0;
    }

    @Override // com.android.camera.data.data.c
    public final List<com.android.camera.data.data.d> getItems() {
        return this.mItems;
    }

    @Override // com.android.camera.data.data.c
    public final String getKey(int i10) {
        return "pref_portrait_beauty_lens";
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentRunningBeautyLens";
    }

    @Override // com.android.camera.data.data.c
    public final void setComponentValue(int i10, String str) {
        Float f10;
        super.setComponentValue(i10, str);
        if (this.b == 3) {
            C2292E c2292e = (C2292E) Z.a.i().v(C2292E.class);
            int i11 = Integer.parseInt(str);
            HashMap<Integer, Float> map = c2292e.f21755a;
            if (map == null || (f10 = map.get(Integer.valueOf(i11))) == null) {
                return;
            }
            c2292e.f21756c = f10.toString();
        }
    }
}
