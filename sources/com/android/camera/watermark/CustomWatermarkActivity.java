package com.android.camera.watermark;

import A.A;
import Ch.j;
import D5.a;
import H4.k;
import Ib.g;
import Ib.i;
import S3.g;
import V3.u1;
import android.text.InputFilter;
import android.text.TextUtils;
import com.android.camera.R;
import com.android.camera.data.data.o;
import com.xiaomi.camera.mode.doc.ui.privacywatermark.WatermarkEditActivity;
import e0.q;
import java.util.LinkedHashMap;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes2.dex */
public class CustomWatermarkActivity extends WatermarkEditActivity {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ int f17238o = 0;

    @Override // com.xiaomi.camera.mode.doc.ui.privacywatermark.WatermarkEditActivity
    public final String Ji() {
        return o.g();
    }

    @Override // com.xiaomi.camera.mode.doc.ui.privacywatermark.WatermarkEditActivity
    public final InputFilter Ki() {
        return new a();
    }

    @Override // com.xiaomi.camera.mode.doc.ui.privacywatermark.WatermarkEditActivity
    public final int Li() {
        return 14;
    }

    @Override // com.xiaomi.camera.mode.doc.ui.privacywatermark.WatermarkEditActivity
    public final String Mi() {
        return Z.a.f().l("pref_custom_watermark_edit_history", HttpUrl.PATH_SEGMENT_ENCODE_SET_URI);
    }

    @Override // com.xiaomi.camera.mode.doc.ui.privacywatermark.WatermarkEditActivity
    public final int Ni(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        return j.j(str).length();
    }

    @Override // com.xiaomi.camera.mode.doc.ui.privacywatermark.WatermarkEditActivity
    public final int Oi() {
        return R.string.gci;
    }

    @Override // com.xiaomi.camera.mode.doc.ui.privacywatermark.WatermarkEditActivity
    public final String Qi(String str) {
        String strTrim = str.trim();
        if (TextUtils.isEmpty(strTrim)) {
            strTrim = "";
        }
        if (TextUtils.equals(strTrim, "")) {
            q qVarF = Z.a.f();
            qVarF.f();
            qVarF.r("pref_custom_watermark_time");
            qVarF.b();
        } else {
            q qVarF2 = Z.a.f();
            qVarF2.f();
            qVarF2.q("pref_custom_watermark_time", strTrim);
            qVarF2.b();
        }
        boolean z4 = !TextUtils.equals(strTrim, "");
        i iVar = new i();
        iVar.f3746a = "key_common";
        g gVar = new g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        iVar.a(new k(Boolean.valueOf(z4)));
        iVar.d();
        return strTrim;
    }

    @Override // com.xiaomi.camera.mode.doc.ui.privacywatermark.WatermarkEditActivity
    public final void Ri(String str) {
        q qVarF = Z.a.f();
        qVarF.f();
        if (str == null || str.isEmpty()) {
            qVarF.r("pref_custom_watermark_edit_history");
        } else {
            qVarF.q("pref_custom_watermark_edit_history", str);
        }
        qVarF.b();
    }

    @Override // androidx.core.app.ComponentActivity
    public final void ri() {
        g.a.f8386a.d(u1.class).ifPresent(new A(20));
        finish();
    }
}
