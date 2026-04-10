package b0;

import A.C0644w3;
import P5.C0998h;
import androidx.annotation.NonNull;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import java.util.ArrayList;
import java.util.List;
import w7.C3593b;

/* JADX INFO: loaded from: classes.dex */
public final class P extends com.android.camera.data.data.c implements com.android.camera.data.data.k {
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0069  */
    @Override // com.android.camera.data.data.p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(com.android.camera.data.data.t tVar) {
        String[] strArr;
        com.android.camera.data.data.d dVar;
        com.android.camera.data.data.t tVar2 = tVar;
        if (this.mItems == null) {
            this.mItems = new ArrayList();
        } else {
            this.mItems.clear();
        }
        boolean z4 = tVar2.b == 1;
        int i10 = tVar2.f12821a;
        if (i10 != 163) {
            if (i10 == 171 && z4) {
                boolean z7 = C3593b.f29847h;
                C3593b.C0436b.f29857a.getClass();
                strArr = C3593b.j1() ? X.b.f9946a : C0998h.A2(tVar2.f12822c) ? X.b.f9947c : X.b.b;
            } else {
                strArr = null;
            }
        } else if (z4) {
            boolean z10 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            strArr = C3593b.j1() ? X.b.f9946a : C0998h.A2(tVar2.f12822c) ? X.b.f9947c : X.b.b;
        }
        if (strArr == null) {
            return;
        }
        for (String str : strArr) {
            str.getClass();
            switch (str) {
                case "0":
                    dVar = new com.android.camera.data.data.d();
                    dVar.d = -1;
                    dVar.e = -1;
                    dVar.f12797i = -1;
                    dVar.f12798j = -1;
                    dVar.f12814z = 0;
                    dVar.f12804p = str;
                    int i11 = O9.c.ic_effect_off;
                    dVar.f12793c = i11;
                    dVar.f12794f = i11;
                    dVar.f12799k = O9.f.pref_camera_pro_video_log_lut_invalid;
                    break;
                case "1":
                    dVar = new com.android.camera.data.data.d();
                    dVar.d = -1;
                    dVar.e = -1;
                    dVar.f12797i = -1;
                    dVar.f12798j = -1;
                    dVar.f12814z = 0;
                    dVar.f12804p = str;
                    int i12 = O9.c.ic_beauty_portrait_star_film;
                    dVar.f12793c = i12;
                    dVar.f12794f = i12;
                    dVar.f12799k = O9.f.beauty_portrait_star_film;
                    break;
                case "2":
                    dVar = new com.android.camera.data.data.d();
                    dVar.d = -1;
                    dVar.e = -1;
                    dVar.f12797i = -1;
                    dVar.f12798j = -1;
                    dVar.f12814z = 0;
                    dVar.f12804p = str;
                    int i13 = O9.c.ic_beauty_portrait_star_clear;
                    dVar.f12793c = i13;
                    dVar.f12794f = i13;
                    dVar.f12799k = O9.f.beauty_portrait_star_clear;
                    break;
                case "3":
                    dVar = new com.android.camera.data.data.d();
                    dVar.d = -1;
                    dVar.e = -1;
                    dVar.f12797i = -1;
                    dVar.f12798j = -1;
                    dVar.f12814z = 0;
                    dVar.f12804p = str;
                    int i14 = O9.c.ic_beauty_portrait_star_soft;
                    dVar.f12793c = i14;
                    dVar.f12794f = i14;
                    dVar.f12799k = O9.f.beauty_portrait_star_soft;
                    break;
                case "4":
                    dVar = new com.android.camera.data.data.d();
                    dVar.d = -1;
                    dVar.e = -1;
                    dVar.f12797i = -1;
                    dVar.f12798j = -1;
                    dVar.f12814z = 0;
                    dVar.f12804p = str;
                    int i15 = O9.c.ic_beauty_portrait_star_movie;
                    dVar.f12793c = i15;
                    dVar.f12794f = i15;
                    dVar.f12799k = O9.f.beauty_portrait_star_movie;
                    break;
                case "5":
                    dVar = new com.android.camera.data.data.d();
                    dVar.d = -1;
                    dVar.e = -1;
                    dVar.f12797i = -1;
                    dVar.f12798j = -1;
                    dVar.f12814z = 0;
                    dVar.f12804p = str;
                    int i16 = O9.c.ic_beauty_portrait_star_dream;
                    dVar.f12793c = i16;
                    dVar.f12794f = i16;
                    dVar.f12799k = O9.f.beauty_portrait_star_dream;
                    break;
                case "6":
                    dVar = new com.android.camera.data.data.d();
                    dVar.d = -1;
                    dVar.e = -1;
                    dVar.f12797i = -1;
                    dVar.f12798j = -1;
                    dVar.f12814z = 0;
                    dVar.f12804p = str;
                    int i17 = O9.c.ic_beauty_portrait_star_light;
                    dVar.f12793c = i17;
                    dVar.f12794f = i17;
                    dVar.f12799k = O9.f.beauty_portrait_star_soft;
                    break;
                case "7":
                    dVar = new com.android.camera.data.data.d();
                    dVar.d = -1;
                    dVar.e = -1;
                    dVar.f12797i = -1;
                    dVar.f12798j = -1;
                    dVar.f12814z = 0;
                    dVar.f12804p = str;
                    int i18 = O9.c.ic_beauty_portrait_star_princesses;
                    dVar.f12793c = i18;
                    dVar.f12794f = i18;
                    dVar.f12799k = O9.f.beauty_portrait_star_princesses;
                    break;
                case "8":
                    dVar = new com.android.camera.data.data.d();
                    dVar.d = -1;
                    dVar.e = -1;
                    dVar.f12797i = -1;
                    dVar.f12798j = -1;
                    dVar.f12814z = 0;
                    dVar.f12804p = str;
                    int i19 = O9.c.ic_beauty_portrait_star_queen;
                    dVar.f12793c = i19;
                    dVar.f12794f = i19;
                    dVar.f12799k = O9.f.beauty_portrait_star_queen;
                    break;
                case "9":
                    dVar = new com.android.camera.data.data.d();
                    dVar.d = -1;
                    dVar.e = -1;
                    dVar.f12797i = -1;
                    dVar.f12798j = -1;
                    dVar.f12814z = 0;
                    dVar.f12804p = str;
                    int i20 = O9.c.ic_beauty_portrait_star_comic;
                    dVar.f12793c = i20;
                    dVar.f12794f = i20;
                    dVar.f12799k = O9.f.beauty_portrait_star_comic;
                    break;
                case "10":
                    dVar = new com.android.camera.data.data.d();
                    dVar.d = -1;
                    dVar.e = -1;
                    dVar.f12797i = -1;
                    dVar.f12798j = -1;
                    dVar.f12814z = 0;
                    dVar.f12804p = str;
                    int i21 = O9.c.ic_beauty_portrait_star_purple;
                    dVar.f12793c = i21;
                    dVar.f12794f = i21;
                    dVar.f12799k = O9.f.beauty_portrait_star_purple;
                    break;
                case "11":
                    dVar = new com.android.camera.data.data.d();
                    dVar.d = -1;
                    dVar.e = -1;
                    dVar.f12797i = -1;
                    dVar.f12798j = -1;
                    dVar.f12814z = 0;
                    dVar.f12804p = str;
                    int i22 = O9.c.ic_beauty_portrait_star_wind;
                    dVar.f12793c = i22;
                    dVar.f12794f = i22;
                    dVar.f12799k = O9.f.beauty_portrait_star_wind;
                    break;
                case "12":
                    dVar = new com.android.camera.data.data.d();
                    dVar.d = -1;
                    dVar.e = -1;
                    dVar.f12797i = -1;
                    dVar.f12798j = -1;
                    dVar.f12814z = 0;
                    dVar.f12804p = str;
                    int i23 = O9.c.ic_beauty_portrait_star_lighting;
                    dVar.f12793c = i23;
                    dVar.f12794f = i23;
                    dVar.f12799k = O9.f.beauty_portrait_star_film;
                    break;
                case "13":
                    dVar = new com.android.camera.data.data.d();
                    dVar.d = -1;
                    dVar.e = -1;
                    dVar.f12797i = -1;
                    dVar.f12798j = -1;
                    dVar.f12814z = 0;
                    dVar.f12804p = str;
                    int i24 = O9.c.ic_beauty_portrait_star_lighting;
                    dVar.f12793c = i24;
                    dVar.f12794f = i24;
                    dVar.f12799k = O9.f.portait_effect_entry_japanese;
                    break;
                case "14":
                    dVar = new com.android.camera.data.data.d();
                    dVar.d = -1;
                    dVar.e = -1;
                    dVar.f12797i = -1;
                    dVar.f12798j = -1;
                    dVar.f12814z = 0;
                    dVar.f12804p = str;
                    int i25 = O9.c.ic_beauty_portrait_star_lighting;
                    dVar.f12793c = i25;
                    dVar.f12794f = i25;
                    dVar.f12799k = O9.f.beauty_makeups_rf;
                    break;
                case "15":
                    dVar = new com.android.camera.data.data.d();
                    dVar.d = -1;
                    dVar.e = -1;
                    dVar.f12797i = -1;
                    dVar.f12798j = -1;
                    dVar.f12814z = 0;
                    dVar.f12804p = str;
                    int i26 = O9.c.ic_beauty_portrait_star_lighting;
                    dVar.f12793c = i26;
                    dVar.f12794f = i26;
                    dVar.f12799k = O9.f.beauty_makeups_ny;
                    break;
                case "16":
                    dVar = new com.android.camera.data.data.d();
                    dVar.d = -1;
                    dVar.e = -1;
                    dVar.f12797i = -1;
                    dVar.f12798j = -1;
                    dVar.f12814z = 0;
                    dVar.f12804p = str;
                    int i27 = O9.c.ic_beauty_portrait_star_lighting;
                    dVar.f12793c = i27;
                    dVar.f12794f = i27;
                    dVar.f12799k = O9.f.beauty_makeups_tk;
                    break;
                default:
                    dVar = null;
                    break;
            }
            this.mItems.add(dVar);
        }
    }

    @Override // com.android.camera.data.data.c
    @NonNull
    public final String getDefaultValue(int i10) {
        return SessionDescription.SUPPORTED_SDP_VERSION;
    }

    @Override // com.android.camera.data.data.c
    public final int getDisplayTitleString() {
        return O9.f.camera_guide_animation_portrait_star_new;
    }

    @Override // com.android.camera.data.data.c
    public final List<com.android.camera.data.data.d> getItems() {
        return this.mItems;
    }

    @Override // com.android.camera.data.data.c
    public final String getKey(int i10) {
        return C0644w3.i("pref_beautify_portrait_star_", i10);
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return "portraitStar";
    }

    @Override // com.android.camera.data.data.c
    public final boolean isSwitchOn(int i10) {
        if (isEmpty()) {
            return false;
        }
        return !getComponentValue(i10).equals(SessionDescription.SUPPORTED_SDP_VERSION);
    }
}
