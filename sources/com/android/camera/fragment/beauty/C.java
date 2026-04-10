package com.android.camera.fragment.beauty;

import android.content.Context;
import com.android.camera2.compat.theme.custom.mm.manually.BaseUserWorkspace;
import com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceItem;
import f0.d0;
import org.apache.poi.hssf.record.UnknownRecord;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class C extends BaseUserWorkspace<D> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f13632a = -1;

    public static final int a(String str) {
        str.getClass();
        switch (str) {
            case "1":
            case "2":
            case "3":
            case "4":
                return 60;
            case "6":
                return 80;
            case "10":
                return 70;
            case "11":
            case "12":
            case "13":
                return 60;
            case "14":
            case "15":
                return 80;
            case "16":
                return 60;
            default:
                return 100;
        }
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseUserWorkspace
    public final /* bridge */ /* synthetic */ BaseWorkspaceItem createOfficialItem(int i10, Context context, int i11) {
        return null;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseUserWorkspace
    public final /* bridge */ /* synthetic */ BaseWorkspaceItem createOfficialItemFormParameters(int i10, String str, Context context, int i11, String[] strArr) {
        return null;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseUserWorkspace
    public final String[] getDefaultSpecifiedParameters(int i10) {
        return new String[]{"p_pref_camera_manually_lens_wide", "p_pref_camera_zoom_retain_key_1.0"};
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseUserWorkspace
    public final String[] getEnforceParameters(int i10) {
        return new String[0];
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseUserWorkspace
    public String getFolderName() {
        int i10 = this.f13632a;
        if (i10 != -1) {
            return i10 == 0 ? "StarPortrait" : "StarPortrait100";
        }
        throw new RuntimeException("portrait star unknown intent type");
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseUserWorkspace
    public final Class<D> getItemClass() {
        return D.class;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseUserWorkspace
    public final String getOfficialStatName(Context context, String str, long j10) {
        return str;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseUserWorkspace
    public final int getVersion() {
        return 5;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:83:0x0132. Please report as an issue. */
    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseUserWorkspace
    public final void loadAllOfficialItem(Context context, int i10) {
        String[] strArr;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        String[] strArr2;
        int i20;
        String[] strArr3;
        int i21;
        int i22;
        int i23;
        byte b;
        int i24;
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        for (String str : C3593b.j1() ? X.b.f9946a : ((d0) Z.a.i().v(d0.class)).f21789W ? X.b.f9947c : X.b.b) {
            str.getClass();
            switch (str) {
                case "0":
                    strArr = new String[]{"p_pref_beautify_portrait_star_0", "p_pref_makeups_type_key_0"};
                    strArr2 = strArr;
                    break;
                case "1":
                    String strConcat = "p_pref_beautify_portrait_star_".concat(str);
                    String str2 = "p_sub_makeup_" + a(str);
                    StringBuilder sb2 = new StringBuilder("p_pref_camera_shader_coloreffect_key_");
                    W0.y yVar = W0.y.d;
                    sb2.append(P0.d.b(21, 167));
                    String string = sb2.toString();
                    StringBuilder sb3 = new StringBuilder("p_pref_camera_shader_coloreffect_degree_key_");
                    switch (str) {
                        case "12":
                        case "13":
                        case "15":
                        case "16":
                            i11 = 60;
                            break;
                        default:
                            i11 = 80;
                            break;
                    }
                    sb3.append(i11);
                    strArr = new String[]{strConcat, "p_pref_makeups_type_key_1", str2, string, sb3.toString(), "p_pref_beautify_skin_smooth_ratio_key_50", "p_pref_beautify_slim_face_ratio_key_40", "p_pref_beautify_down_head_narrow_15", "p_pref_beautify_hair_puffy_key_15", "p_pref_beautify_enlarge_eye_ratio_key_20", "p_pref_beautify_nose_ratio_key_10", "p_pref_beautify_nose_tip_10", "p_pref_beautify_cheekbone_15", "p_pref_beautify_jaw_15", "p_pref_beautify_tooth_white_key_20"};
                    strArr2 = strArr;
                    break;
                case "2":
                    String strConcat2 = "p_pref_beautify_portrait_star_".concat(str);
                    String str3 = "p_sub_makeup_" + a(str);
                    StringBuilder sb4 = new StringBuilder("p_pref_camera_shader_coloreffect_key_");
                    W0.y yVar2 = W0.y.d;
                    sb4.append(P0.d.b(21, 168));
                    String string2 = sb4.toString();
                    StringBuilder sb5 = new StringBuilder("p_pref_camera_shader_coloreffect_degree_key_");
                    switch (str) {
                        case "12":
                        case "13":
                        case "15":
                        case "16":
                            i12 = 60;
                            break;
                        default:
                            i12 = 80;
                            break;
                    }
                    sb5.append(i12);
                    strArr = new String[]{strConcat2, "p_pref_makeups_type_key_7", str3, string2, sb5.toString(), "p_pref_beautify_skin_smooth_ratio_key_40", "p_pref_beautify_slim_face_ratio_key_40", "p_pref_beautify_down_head_narrow_20", "p_pref_beautify_hair_puffy_key_20", "p_pref_beautify_enlarge_eye_ratio_key_20", "p_pref_beautify_nose_ratio_key_20", "p_pref_beautify_nose_tip_15", "p_pref_beautify_cheekbone_20", "p_pref_beautify_jaw_15", "p_pref_beautify_chin_ratio_key_-15", "p_pref_beautify_tooth_white_key_20"};
                    strArr2 = strArr;
                    break;
                case "3":
                    String strConcat3 = "p_pref_beautify_portrait_star_".concat(str);
                    String str4 = "p_sub_makeup_" + a(str);
                    StringBuilder sb6 = new StringBuilder("p_pref_camera_shader_coloreffect_key_");
                    W0.y yVar3 = W0.y.d;
                    sb6.append(P0.d.b(21, 169));
                    String string3 = sb6.toString();
                    StringBuilder sb7 = new StringBuilder("p_pref_camera_shader_coloreffect_degree_key_");
                    switch (str) {
                        case "12":
                        case "13":
                        case "15":
                        case "16":
                            i13 = 60;
                            break;
                        default:
                            i13 = 80;
                            break;
                    }
                    sb7.append(i13);
                    strArr = new String[]{strConcat3, "p_pref_makeups_type_key_4", str4, string3, sb7.toString(), "p_pref_beautify_skin_smooth_ratio_key_50", "p_pref_beautify_slim_face_ratio_key_50", "p_pref_beautify_down_head_narrow_25", "p_pref_beautify_hair_puffy_key_25", "p_pref_beautify_enlarge_eye_ratio_key_25", "p_pref_beautify_nose_ratio_key_25", "p_pref_beautify_nose_tip_20", "p_pref_beautify_cheekbone_25", "p_pref_beautify_jaw_20", "p_pref_beautify_chin_ratio_key_-20", "p_pref_beautify_hairline_ratio_key_20", "p_pref_beautify_tooth_white_key_20"};
                    strArr2 = strArr;
                    break;
                case "4":
                    String strConcat4 = "p_pref_beautify_portrait_star_".concat(str);
                    String str5 = "p_sub_makeup_" + a(str);
                    StringBuilder sb8 = new StringBuilder("p_pref_camera_shader_coloreffect_key_");
                    W0.y yVar4 = W0.y.d;
                    sb8.append(P0.d.b(21, 170));
                    String string4 = sb8.toString();
                    StringBuilder sb9 = new StringBuilder("p_pref_camera_shader_coloreffect_degree_key_");
                    switch (str) {
                        case "12":
                        case "13":
                        case "15":
                        case "16":
                            i14 = 60;
                            break;
                        default:
                            i14 = 80;
                            break;
                    }
                    sb9.append(i14);
                    strArr = new String[]{strConcat4, "p_pref_makeups_type_key_5", str5, string4, sb9.toString(), "p_pref_beautify_skin_smooth_ratio_key_40", "p_pref_beautify_slim_face_ratio_key_50", "p_pref_beautify_down_head_narrow_15", "p_pref_beautify_hair_puffy_key_0", "p_pref_beautify_enlarge_eye_ratio_key_20", "p_pref_beautify_nose_ratio_key_10", "p_pref_beautify_cheekbone_10", "p_pref_beautify_jaw_20", "p_pref_beautify_tooth_white_key_20"};
                    strArr2 = strArr;
                    break;
                case "5":
                    String strConcat5 = "p_pref_beautify_portrait_star_".concat(str);
                    String str6 = "p_sub_makeup_" + a(str);
                    StringBuilder sb10 = new StringBuilder("p_pref_camera_shader_coloreffect_key_");
                    W0.y yVar5 = W0.y.d;
                    sb10.append(P0.d.b(21, 171));
                    String string5 = sb10.toString();
                    StringBuilder sb11 = new StringBuilder("p_pref_camera_shader_coloreffect_degree_key_");
                    switch (str) {
                        case "12":
                        case "13":
                        case "15":
                        case "16":
                            i15 = 60;
                            break;
                        default:
                            i15 = 80;
                            break;
                    }
                    sb11.append(i15);
                    strArr = new String[]{strConcat5, "p_pref_makeups_type_key_1", str6, string5, sb11.toString(), "p_pref_beautify_skin_smooth_ratio_key_40", "p_pref_beautify_slim_face_ratio_key_40", "p_pref_beautify_down_head_narrow_20", "p_pref_beautify_hair_puffy_key_20", "p_pref_beautify_enlarge_eye_ratio_key_20", "p_pref_beautify_nose_ratio_key_20", "p_pref_beautify_nose_tip_15", "p_pref_beautify_cheekbone_20", "p_pref_beautify_jaw_15", "p_pref_beautify_chin_ratio_key_-15", "p_pref_beautify_tooth_white_key_20"};
                    strArr2 = strArr;
                    break;
                case "6":
                    String strConcat6 = "p_pref_beautify_portrait_star_".concat(str);
                    String str7 = "p_sub_makeup_" + a(str);
                    StringBuilder sb12 = new StringBuilder("p_pref_camera_shader_coloreffect_key_");
                    W0.y yVar6 = W0.y.d;
                    sb12.append(P0.d.b(21, 169));
                    String string6 = sb12.toString();
                    StringBuilder sb13 = new StringBuilder("p_pref_camera_shader_coloreffect_degree_key_");
                    switch (str) {
                        case "12":
                        case "13":
                        case "15":
                        case "16":
                            i16 = 60;
                            break;
                        default:
                            i16 = 80;
                            break;
                    }
                    sb13.append(i16);
                    strArr = new String[]{strConcat6, "p_pref_makeups_type_key_7", str7, string6, sb13.toString(), "p_pref_beautify_skin_smooth_ratio_key_50", "p_pref_beautify_slim_face_ratio_key_50", "p_pref_beautify_down_head_narrow_25", "p_pref_beautify_hair_puffy_key_25", "p_pref_beautify_enlarge_eye_ratio_key_25", "p_pref_beautify_nose_ratio_key_25", "p_pref_beautify_nose_tip_20", "p_pref_beautify_cheekbone_25", "p_pref_beautify_jaw_20", "p_pref_beautify_chin_ratio_key_-20", "p_pref_beautify_hairline_ratio_key_20", "p_pref_beautify_tooth_white_key_20"};
                    strArr2 = strArr;
                    break;
                case "7":
                    String strConcat7 = "p_pref_beautify_portrait_star_".concat(str);
                    StringBuilder sb14 = new StringBuilder("p_pref_camera_shader_coloreffect_key_");
                    W0.y yVar7 = W0.y.d;
                    sb14.append(P0.d.b(21, 173));
                    String string7 = sb14.toString();
                    StringBuilder sb15 = new StringBuilder("p_pref_camera_shader_coloreffect_degree_key_");
                    switch (str) {
                        case "12":
                        case "13":
                        case "15":
                        case "16":
                            i17 = 60;
                            break;
                        default:
                            i17 = 80;
                            break;
                    }
                    sb15.append(i17);
                    strArr = new String[]{strConcat7, "p_pref_makeups_type_key_13", "p_sub_makeup_-1", string7, sb15.toString(), "p_pref_beautify_skin_smooth_ratio_key_50", "p_pref_beautify_slim_face_ratio_key_40", "p_pref_beautify_down_head_narrow_15", "p_pref_beautify_hair_puffy_key_15", "p_pref_beautify_enlarge_eye_ratio_key_20", "p_pref_beautify_nose_ratio_key_10", "p_pref_beautify_nose_tip_10", "p_pref_beautify_cheekbone_15", "p_pref_beautify_jaw_15", "p_pref_beautify_tooth_white_key_20"};
                    strArr2 = strArr;
                    break;
                case "8":
                    String strConcat8 = "p_pref_beautify_portrait_star_".concat(str);
                    StringBuilder sb16 = new StringBuilder("p_pref_camera_shader_coloreffect_key_");
                    W0.y yVar8 = W0.y.d;
                    sb16.append(P0.d.b(21, 174));
                    String string8 = sb16.toString();
                    StringBuilder sb17 = new StringBuilder("p_pref_camera_shader_coloreffect_degree_key_");
                    switch (str) {
                        case "12":
                        case "13":
                        case "15":
                        case "16":
                            i18 = 60;
                            break;
                        default:
                            i18 = 80;
                            break;
                    }
                    sb17.append(i18);
                    strArr = new String[]{strConcat8, "p_pref_makeups_type_key_14", "p_sub_makeup_-1", string8, sb17.toString(), "p_pref_beautify_skin_smooth_ratio_key_40", "p_pref_beautify_hair_puffy_key_15", "p_pref_beautify_slim_face_ratio_key_40", "p_pref_beautify_down_head_narrow_15", "p_pref_beautify_enlarge_eye_ratio_key_20", "p_pref_beautify_nose_ratio_key_15", "p_pref_beautify_tooth_white_key_20"};
                    strArr2 = strArr;
                    break;
                case "9":
                    String strConcat9 = "p_pref_beautify_portrait_star_".concat(str);
                    StringBuilder sb18 = new StringBuilder("p_pref_camera_shader_coloreffect_key_");
                    W0.y yVar9 = W0.y.d;
                    sb18.append(P0.d.b(21, 175));
                    String string9 = sb18.toString();
                    StringBuilder sb19 = new StringBuilder("p_pref_camera_shader_coloreffect_degree_key_");
                    switch (str) {
                        case "12":
                        case "13":
                        case "15":
                        case "16":
                            i19 = 60;
                            break;
                        default:
                            i19 = 80;
                            break;
                    }
                    sb19.append(i19);
                    strArr = new String[]{strConcat9, "p_pref_makeups_type_key_15", "p_sub_makeup_-1", string9, sb19.toString(), "p_pref_beautify_skin_smooth_ratio_key_40", "p_pref_beautify_hair_puffy_key_15", "p_pref_beautify_slim_face_ratio_key_40", "p_pref_beautify_down_head_narrow_15", "p_pref_beautify_enlarge_eye_ratio_key_20", "p_pref_beautify_nose_ratio_key_15", "p_pref_beautify_tooth_white_key_20"};
                    strArr2 = strArr;
                    break;
                case "10":
                    StringBuilder sb20 = new StringBuilder("p_pref_camera_shader_coloreffect_key_");
                    W0.y yVar10 = W0.y.d;
                    sb20.append(P0.d.b(21, 166));
                    strArr = new String[]{"p_pref_beautify_portrait_star_".concat(str), "p_pref_makeups_type_key_3", "p_sub_makeup_" + a(str), sb20.toString(), "p_pref_camera_shader_coloreffect_degree_key_-1", "p_pref_beautify_skin_smooth_ratio_key_50", "p_pref_beautify_slim_face_ratio_key_50", "p_pref_beautify_down_head_narrow_25", "p_pref_beautify_hair_puffy_key_25", "p_pref_beautify_enlarge_eye_ratio_key_25", "p_pref_beautify_nose_ratio_key_25", "p_pref_beautify_nose_tip_20", "p_pref_beautify_cheekbone_25", "p_pref_beautify_jaw_20", "p_pref_beautify_chin_ratio_key_-20", "p_pref_beautify_hairline_ratio_key_20", "p_pref_beautify_tooth_white_key_20"};
                    strArr2 = strArr;
                    break;
                case "11":
                    StringBuilder sb21 = new StringBuilder("p_pref_camera_shader_coloreffect_key_");
                    W0.y yVar11 = W0.y.d;
                    sb21.append(P0.d.b(21, 166));
                    strArr2 = new String[]{"p_pref_beautify_portrait_star_".concat(str), "p_pref_makeups_type_key_8", "p_sub_makeup_" + a(str), sb21.toString(), "p_pref_camera_shader_coloreffect_degree_key_-1", "p_pref_beautify_skin_smooth_ratio_key_50", "p_pref_beautify_slim_face_ratio_key_40", "p_pref_beautify_down_head_narrow_15", "p_pref_beautify_hair_puffy_key_15", "p_pref_beautify_enlarge_eye_ratio_key_20", "p_pref_beautify_nose_ratio_key_10", "p_pref_beautify_nose_tip_10", "p_pref_beautify_cheekbone_15", "p_pref_beautify_jaw_15", "p_pref_beautify_tooth_white_key_20"};
                    break;
                case "12":
                    String strConcat10 = "p_pref_beautify_portrait_star_".concat(str);
                    String str8 = "p_sub_makeup_" + a(str);
                    StringBuilder sb22 = new StringBuilder("p_pref_camera_shader_coloreffect_key_");
                    W0.y yVar12 = W0.y.d;
                    sb22.append(P0.d.b(21, 232));
                    String string10 = sb22.toString();
                    StringBuilder sb23 = new StringBuilder("p_pref_camera_shader_coloreffect_degree_key_");
                    switch (str) {
                        case "12":
                        case "13":
                        case "15":
                        case "16":
                            i20 = 60;
                            break;
                        default:
                            i20 = 80;
                            break;
                    }
                    sb23.append(i20);
                    strArr3 = new String[]{strConcat10, "p_pref_makeups_type_key_16", str8, string10, sb23.toString(), "p_pref_beautify_skin_smooth_ratio_key_30", "p_pref_beautify_slim_face_ratio_key_40", "p_pref_beautify_down_head_narrow_15", "p_pref_beautify_hair_puffy_key_15", "p_pref_beautify_enlarge_eye_ratio_key_20", "p_pref_beautify_nose_ratio_key_15", "p_pref_beautify_hairline_ratio_key_30", "p_pref_beautify_tooth_white_key_20"};
                    strArr2 = strArr3;
                    break;
                case "13":
                    String strConcat11 = "p_pref_beautify_portrait_star_".concat(str);
                    String str9 = "p_sub_makeup_" + a(str);
                    StringBuilder sb24 = new StringBuilder("p_pref_camera_shader_coloreffect_key_");
                    W0.y yVar13 = W0.y.d;
                    sb24.append(P0.d.b(21, UnknownRecord.BITMAP_00E9));
                    String string11 = sb24.toString();
                    StringBuilder sb25 = new StringBuilder("p_pref_camera_shader_coloreffect_degree_key_");
                    switch (str) {
                        case "12":
                        case "13":
                        case "15":
                        case "16":
                            i21 = 60;
                            break;
                        default:
                            i21 = 80;
                            break;
                    }
                    sb25.append(i21);
                    strArr3 = new String[]{strConcat11, "p_pref_makeups_type_key_17", str9, string11, sb25.toString(), "p_pref_beautify_skin_smooth_ratio_key_30", "p_pref_beautify_slim_face_ratio_key_50", "p_pref_beautify_down_head_narrow_25", "p_pref_beautify_hair_puffy_key_25", "p_pref_beautify_enlarge_eye_ratio_key_25", "p_pref_beautify_nose_ratio_key_25", "p_pref_beautify_hairline_ratio_key_25", "p_pref_beautify_tooth_white_key_20"};
                    strArr2 = strArr3;
                    break;
                case "14":
                    String strConcat12 = "p_pref_beautify_portrait_star_".concat(str);
                    String str10 = "p_sub_makeup_" + a(str);
                    StringBuilder sb26 = new StringBuilder("p_pref_camera_shader_coloreffect_key_");
                    W0.y yVar14 = W0.y.d;
                    sb26.append(P0.d.b(21, 234));
                    String string12 = sb26.toString();
                    StringBuilder sb27 = new StringBuilder("p_pref_camera_shader_coloreffect_degree_key_");
                    switch (str) {
                        case "12":
                        case "13":
                        case "15":
                        case "16":
                            i22 = 60;
                            break;
                        default:
                            i22 = 80;
                            break;
                    }
                    sb27.append(i22);
                    strArr3 = new String[]{strConcat12, "p_pref_makeups_type_key_18", str10, string12, sb27.toString(), "p_pref_beautify_skin_smooth_ratio_key_40", "p_pref_beautify_slim_face_ratio_key_55", "p_pref_beautify_down_head_narrow_30", "p_pref_beautify_hair_puffy_key_25", "p_pref_beautify_enlarge_eye_ratio_key_30", "p_pref_beautify_nose_ratio_key_30", "p_pref_beautify_hairline_ratio_key_40", "p_pref_beautify_tooth_white_key_20"};
                    strArr2 = strArr3;
                    break;
                case "15":
                    String strConcat13 = "p_pref_beautify_portrait_star_".concat(str);
                    String str11 = "p_sub_makeup_" + a(str);
                    StringBuilder sb28 = new StringBuilder("p_pref_camera_shader_coloreffect_key_");
                    W0.y yVar15 = W0.y.d;
                    sb28.append(P0.d.b(21, 235));
                    String string13 = sb28.toString();
                    StringBuilder sb29 = new StringBuilder("p_pref_camera_shader_coloreffect_degree_key_");
                    switch (str) {
                        case "12":
                        case "13":
                        case "15":
                        case "16":
                            i23 = 60;
                            break;
                        default:
                            i23 = 80;
                            break;
                    }
                    sb29.append(i23);
                    strArr3 = new String[]{strConcat13, "p_pref_makeups_type_key_19", str11, string13, sb29.toString(), "p_pref_beautify_skin_smooth_ratio_key_40", "p_pref_beautify_slim_face_ratio_key_20", "p_pref_beautify_down_head_narrow_30", "p_pref_beautify_hair_puffy_key_15", "p_pref_beautify_enlarge_eye_ratio_key_30", "p_pref_beautify_nose_ratio_key_30", "p_pref_beautify_hairline_ratio_key_30", "p_pref_beautify_tooth_white_key_20"};
                    strArr2 = strArr3;
                    break;
                case "16":
                    String strConcat14 = "p_pref_beautify_portrait_star_".concat(str);
                    String str12 = "p_sub_makeup_" + a(str);
                    StringBuilder sb30 = new StringBuilder("p_pref_camera_shader_coloreffect_key_");
                    W0.y yVar16 = W0.y.d;
                    sb30.append(P0.d.b(21, 236));
                    String string14 = sb30.toString();
                    StringBuilder sb31 = new StringBuilder("p_pref_camera_shader_coloreffect_degree_key_");
                    switch (str.hashCode()) {
                        case 1569:
                            b = str.equals("12") ? (byte) 0 : (byte) -1;
                            break;
                        case 1570:
                            b = str.equals("13") ? (byte) 1 : (byte) -1;
                            break;
                        case 1571:
                        default:
                            b = -1;
                            break;
                        case 1572:
                            b = str.equals("15") ? (byte) 2 : (byte) -1;
                            break;
                        case 1573:
                            b = str.equals("16") ? (byte) 3 : (byte) -1;
                            break;
                    }
                    switch (b) {
                        case 0:
                        case 1:
                        case 2:
                        case 3:
                            i24 = 60;
                            break;
                        default:
                            i24 = 80;
                            break;
                    }
                    sb31.append(i24);
                    strArr3 = new String[]{strConcat14, "p_pref_makeups_type_key_20", str12, string14, sb31.toString(), "p_pref_beautify_skin_smooth_ratio_key_40", "p_pref_beautify_slim_face_ratio_key_55", "p_pref_beautify_down_head_narrow_20", "p_pref_beautify_hair_puffy_key_15", "p_pref_beautify_enlarge_eye_ratio_key_30", "p_pref_beautify_nose_ratio_key_20", "p_pref_beautify_hairline_ratio_key_35", "p_pref_beautify_tooth_white_key_20"};
                    strArr2 = strArr3;
                    break;
                default:
                    strArr3 = null;
                    strArr2 = strArr3;
                    break;
            }
            add((D) BaseWorkspaceItem.createOfficialItem(getFolderName(), D.class, getWorkspaceDir(), false, str, str, context, i10, false, strArr2));
        }
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseUserWorkspace
    public final void onDataChanged(int i10) {
    }
}
