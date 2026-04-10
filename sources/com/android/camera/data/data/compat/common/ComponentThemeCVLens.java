package com.android.camera.data.data.compat.common;

import O9.c;
import O9.f;
import androidx.exifinterface.media.ExifInterface;
import com.android.camera.data.data.d;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016¢\u0006\u0002\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/android/camera/data/data/compat/common/ComponentThemeCVLens;", "Lcom/android/camera/data/data/compat/common/IComponentThemeCVLens;", "<init>", "()V", "initCvLens4Items", "", "Lcom/android/camera/data/data/ComponentDataItem;", "cvLensList", "", "", "([Ljava/lang/String;)Ljava/util/List;", "component_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ComponentThemeCVLens implements IComponentThemeCVLens {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.android.camera.data.data.compat.common.IComponentThemeCVLens
    public List<d> initCvLens4Items(String[] cvLensList) {
        l.f(cvLensList, "cvLensList");
        ArrayList arrayList = new ArrayList();
        for (String str : cvLensList) {
            int iHashCode = str.hashCode();
            if (iHashCode != 48) {
                if (iHashCode != 50) {
                    if (iHashCode != 1507423) {
                        switch (iHashCode) {
                            case 52:
                                if (str.equals("4")) {
                                    d dVar = new d();
                                    dVar.f12793c = -1;
                                    dVar.d = -1;
                                    dVar.e = -1;
                                    dVar.f12794f = -1;
                                    dVar.f12797i = -1;
                                    dVar.f12798j = -1;
                                    dVar.f12799k = -1;
                                    dVar.f12814z = 0;
                                    dVar.f12804p = "4";
                                    dVar.f12793c = c.ic_cv_lens_soft_focus;
                                    dVar.f12794f = c.ic_vector_cv_lens;
                                    int i10 = f.cv_lens_soft_focus;
                                    dVar.f12799k = i10;
                                    dVar.f12801m = i10;
                                    arrayList.add(dVar);
                                }
                                break;
                            case 53:
                                if (str.equals("5")) {
                                    d dVar2 = new d();
                                    dVar2.f12793c = -1;
                                    dVar2.d = -1;
                                    dVar2.e = -1;
                                    dVar2.f12794f = -1;
                                    dVar2.f12797i = -1;
                                    dVar2.f12798j = -1;
                                    dVar2.f12799k = -1;
                                    dVar2.f12814z = 0;
                                    dVar2.f12804p = "5";
                                    dVar2.f12793c = c.ic_cv_lens_wide_screen;
                                    dVar2.f12794f = c.ic_vector_cv_lens;
                                    int i11 = f.cinematic_flare_oval;
                                    dVar2.f12799k = i11;
                                    dVar2.f12801m = i11;
                                    arrayList.add(dVar2);
                                }
                                break;
                            case 54:
                                if (str.equals("6")) {
                                    d dVar3 = new d();
                                    dVar3.f12793c = -1;
                                    dVar3.d = -1;
                                    dVar3.e = -1;
                                    dVar3.f12794f = -1;
                                    dVar3.f12797i = -1;
                                    dVar3.f12798j = -1;
                                    dVar3.f12799k = -1;
                                    dVar3.f12814z = 0;
                                    dVar3.f12804p = "6";
                                    dVar3.f12793c = c.ic_cv_lens_bubble_bokeh;
                                    dVar3.f12794f = c.ic_vector_cv_lens;
                                    dVar3.f12799k = f.cv_lens_bubble;
                                    dVar3.f12801m = f.beauty_lens_bubble;
                                    arrayList.add(dVar3);
                                }
                                break;
                        }
                    } else if (str.equals("1000")) {
                        d dVar4 = new d();
                        dVar4.f12793c = -1;
                        dVar4.d = -1;
                        dVar4.e = -1;
                        dVar4.f12794f = -1;
                        dVar4.f12797i = -1;
                        dVar4.f12798j = -1;
                        dVar4.f12799k = -1;
                        dVar4.f12814z = 0;
                        dVar4.f12804p = "1000";
                        dVar4.f12793c = c.ic_effect_off;
                        dVar4.f12794f = c.ic_vector_cv_lens;
                        int i12 = f.lighting_pattern_null;
                        dVar4.f12799k = i12;
                        dVar4.f12801m = i12;
                        arrayList.add(dVar4);
                    }
                } else if (str.equals(ExifInterface.GPS_MEASUREMENT_2D)) {
                    d dVar5 = new d();
                    dVar5.f12793c = -1;
                    dVar5.d = -1;
                    dVar5.e = -1;
                    dVar5.f12794f = -1;
                    dVar5.f12797i = -1;
                    dVar5.f12798j = -1;
                    dVar5.f12799k = -1;
                    dVar5.f12814z = 0;
                    dVar5.f12804p = ExifInterface.GPS_MEASUREMENT_2D;
                    dVar5.f12793c = c.ic_cv_lens_swirly_bokeh;
                    dVar5.f12794f = c.ic_vector_cv_lens;
                    int i13 = f.cv_lens_rotary_focus;
                    dVar5.f12799k = i13;
                    dVar5.f12801m = i13;
                    arrayList.add(dVar5);
                }
            } else if (str.equals(SessionDescription.SUPPORTED_SDP_VERSION)) {
                d dVar6 = new d();
                dVar6.f12793c = -1;
                dVar6.d = -1;
                dVar6.e = -1;
                dVar6.f12794f = -1;
                dVar6.f12797i = -1;
                dVar6.f12798j = -1;
                dVar6.f12799k = -1;
                dVar6.f12814z = 0;
                dVar6.f12804p = SessionDescription.SUPPORTED_SDP_VERSION;
                dVar6.f12793c = c.ic_cv_lens_four_none;
                dVar6.f12794f = c.ic_vector_cv_lens;
                int i14 = f.cv_lens_standard;
                dVar6.f12799k = i14;
                dVar6.f12801m = i14;
                arrayList.add(dVar6);
            }
        }
        return arrayList;
    }
}
