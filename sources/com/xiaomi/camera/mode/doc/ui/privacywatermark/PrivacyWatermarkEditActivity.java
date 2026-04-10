package com.xiaomi.camera.mode.doc.ui.privacywatermark;

import A.K2;
import A3.C0671c2;
import Ch.j;
import Sa.e;
import Sa.h;
import Y9.d;
import android.graphics.Insets;
import android.text.InputFilter;
import android.text.TextUtils;
import android.view.View;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import com.android.camera.ui.privacylogo.PrivacyLogoView;
import com.xiaomi.camera.mode.doc.ui.privacywatermark.PrivacyWatermarkEditActivity;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes5.dex */
public class PrivacyWatermarkEditActivity extends WatermarkEditActivity {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ int f18503p = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public K2 f18504o;

    @Override // com.xiaomi.camera.mode.doc.ui.privacywatermark.WatermarkEditActivity
    public final String Ji() {
        return C0671c2.j();
    }

    @Override // com.xiaomi.camera.mode.doc.ui.privacywatermark.WatermarkEditActivity
    public final InputFilter Ki() {
        if (this.f18504o == null) {
            this.f18504o = new K2(Li());
        }
        return this.f18504o;
    }

    @Override // com.xiaomi.camera.mode.doc.ui.privacywatermark.WatermarkEditActivity
    public final int Li() {
        return getResources().getInteger(e.max_length_common_edit_text);
    }

    @Override // com.xiaomi.camera.mode.doc.ui.privacywatermark.WatermarkEditActivity
    public final String Mi() {
        return (String) d.b().a(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI, "pref_privacy_watermark_edit_history");
    }

    @Override // com.xiaomi.camera.mode.doc.ui.privacywatermark.WatermarkEditActivity
    public final int Ni(String str) {
        K2 k22 = this.f18504o;
        k22.getClass();
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        return j.j(str).getBytes(k22.b).length;
    }

    @Override // com.xiaomi.camera.mode.doc.ui.privacywatermark.WatermarkEditActivity
    public final int Oi() {
        return h.pref_privacy_watermark_edit_title;
    }

    @Override // com.xiaomi.camera.mode.doc.ui.privacywatermark.WatermarkEditActivity
    public final void Pi() {
        super.Pi();
        final PrivacyLogoView privacyLogoView = (PrivacyLogoView) findViewById(Sa.d.bottom_privacy_logo);
        privacyLogoView.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: ab.b
            @Override // android.view.View.OnApplyWindowInsetsListener
            public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                int i10 = PrivacyWatermarkEditActivity.f18503p;
                PrivacyWatermarkEditActivity privacyWatermarkEditActivity = this.f10836a;
                privacyWatermarkEditActivity.getClass();
                Insets insets = windowInsets.getInsets(WindowInsets.Type.navigationBars());
                PrivacyLogoView privacyLogoView2 = privacyLogoView;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) privacyLogoView2.getLayoutParams();
                layoutParams.bottomMargin = androidx.appcompat.widget.a.b((int) privacyWatermarkEditActivity.getResources().getDimension(Sb.c.bottom_privacy_logo_total_height), (int) privacyWatermarkEditActivity.getResources().getDimension(Sb.c.bottom_privacy_logo_height), 2, insets.bottom);
                privacyLogoView2.setLayoutParams(layoutParams);
                return windowInsets;
            }
        });
    }

    @Override // com.xiaomi.camera.mode.doc.ui.privacywatermark.WatermarkEditActivity
    public final String Qi(String str) {
        String strJ = C0671c2.j();
        if (str == null || str.length() <= 0) {
            d.b().remove("pref_privacy_watermark");
        } else {
            d.b().b("pref_privacy_watermark", str);
        }
        if (TextUtils.isEmpty(str)) {
            d.b().b("pref_privacy_watermark_enabled", Boolean.FALSE);
        } else if (strJ.isEmpty()) {
            d.b().b("pref_privacy_watermark_enabled", Boolean.TRUE);
        }
        return str;
    }

    @Override // com.xiaomi.camera.mode.doc.ui.privacywatermark.WatermarkEditActivity
    public final void Ri(String str) {
        if (str == null || str.length() <= 0) {
            d.b().remove("pref_privacy_watermark_edit_history");
        } else {
            d.b().b("pref_privacy_watermark_edit_history", str);
        }
    }
}
