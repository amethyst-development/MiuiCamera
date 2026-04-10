package com.android.camera.data.data.compat.common;

import O9.c;
import O9.f;
import P5.C0996g;
import com.android.camera.data.data.h;
import com.android.camera.data.data.w;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import w7.C3593b;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0001\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bH\u0016¨\u0006\f"}, d2 = {"Lcom/android/camera/data/data/compat/common/ComponentThemeMakeup;", "Lcom/android/camera/data/data/compat/common/IComponentThemeMakeup;", "<init>", "()V", "getTypeItem", "Lcom/android/camera/data/data/TypeItem;", "", "category", "", "type", TtmlNode.TAG_P, "Lcom/android/camera2/CameraCapabilities;", "component_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ComponentThemeMakeup implements IComponentThemeMakeup {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.android.camera.data.data.compat.common.IComponentThemeMakeup
    public w<Integer> getTypeItem(String category, String type, C0996g p10) {
        l.f(category, "category");
        l.f(type, "type");
        l.f(p10, "p");
        switch (type.hashCode()) {
            case -1592598477:
                if (type.equals("pref_beautify_solid_ratio_key")) {
                    return new w<>(c.ic_vector_beauty_solid, f.edit_solid, type);
                }
                break;
            case -1006315935:
                if (type.equals("pref_beautify_down_head_narrow")) {
                    return new w<>(c.ic_vector_beauty_head_narrow, f.edit_head_narrow, type);
                }
                break;
            case -142704338:
                if (type.equals("pref_beautify_tooth_white_key")) {
                    return new w<>(c.ic_beauty_teeth_whiten, f.ic_beauty_teeth_whiten, type);
                }
                break;
            case 731247797:
                if (type.equals("pref_beautify_whiten_ratio_key")) {
                    return new w<>(c.ic_vector_beauty_whiten, f.edit_skin_white, type);
                }
                break;
            case 856552187:
                if (type.equals("pref_beautify_hair_puffy_key")) {
                    return new w<>(c.ic_shine_hair_puffy, f.shine_hair_puffy, type);
                }
                break;
            case 894643879:
                if (type.equals("pref_beautify_slim_face_ratio_key")) {
                    return new w<>(c.ic_vector_beauty_face_slender_n, f.edit_face_slender, type);
                }
                break;
            case 917154040:
                if (type.equals("pref_beautify_skin_smooth_ratio_key")) {
                    int i10 = c.ic_vector_beauty_smooth_n;
                    boolean z4 = C3593b.f29847h;
                    C3593b c3593b = C3593b.C0436b.f29857a;
                    return new w<>(i10, c3593b.e1() ? f.edit_skin_smooth : h.d1("female") ? f.beauty_s_cl : h.d1("male") ? !c3593b.O() ? f.beauty_sm_or : f.beauty_sm_texture_cv : f.edit_skin_smooth, type);
                }
                break;
            case 987275939:
                if (type.equals("pref_beautify_nose_ratio_key")) {
                    return new w<>(c.ic_vector_beauty_nose_n, f.edit_nose, type);
                }
                break;
            case 1048736236:
                if (type.equals("pref_beautify_enlarge_eye_ratio_key")) {
                    return new w<>(c.ic_vector_beauty_eye_large_n, f.edit_eye_large, type);
                }
                break;
            case 1440042841:
                if (type.equals("pref_beautify_makeup_ratio_key")) {
                    return new w<>(c.ic_vector_beauty_makeup, p10.m() == 9 ? f.beauty_fx_makeup_cv : f.beauty_makeups_subeffect_makeup, type);
                }
                break;
            case 1659922406:
                if (type.equals("pref_beautify_hairline_ratio_key")) {
                    return new w<>(c.ic_vector_beauty_hair_n, f.edit_hairline, type);
                }
                break;
        }
        throw new IllegalArgumentException("Unsupported beauty type: ".concat(type));
    }
}
