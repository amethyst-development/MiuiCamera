package f0;

import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.google.mlkit.common.MlKitException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: f0.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2300b extends com.android.camera.data.data.c implements com.android.camera.data.data.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f21779a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f21780c;
    public ArrayList<com.android.camera.data.data.d> d;
    public boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public H.m f21781f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public H.m f21782g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f21783h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Pair<Float, Float> f21784i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f21785j;

    @Override // com.android.camera.data.data.l
    public final void clear(Object obj) {
        if (this.f21783h == 188) {
            k(true);
        }
    }

    @JacocoForceIgnore
    public final boolean g() {
        e0.q qVarF = Z.a.f();
        if (163 == qVarF.B(qVarF.f21573r)) {
            return false;
        }
        if (this.f21783h == 188) {
            return true;
        }
        try {
            return Boolean.valueOf(getComponentValue(MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR)).booleanValue();
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // com.android.camera.data.data.c
    @NonNull
    public final String getDefaultValue(int i10) {
        return "off";
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final int getDisplayTitleString() {
        return 0;
    }

    @Override // com.android.camera.data.data.c
    public final List<com.android.camera.data.data.d> getItems() {
        return this.d;
    }

    @Override // com.android.camera.data.data.c
    public final String getKey(int i10) {
        return "pref_watermark_key";
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentRunningAIWatermark";
    }

    public final boolean h(int i10) {
        return this.f21783h == 188 || (g() && (i10 == 188 || i10 == 205));
    }

    public final String i() {
        if (this.f21783h == 188 && !TextUtils.equals(this.f21779a, String.valueOf(11))) {
            return this.f21780c;
        }
        return this.b;
    }

    public final H.m j() {
        if (g()) {
            return this.f21781f;
        }
        return null;
    }

    public final void k(boolean z4) {
        if (!z4) {
            l(false);
            this.e = true;
        }
        this.f21781f = null;
        this.f21782g = null;
        if (this.f21783h != 188) {
            this.b = "ai_trigger";
            this.f21779a = String.valueOf(0);
        } else {
            this.b = "super_moon_reset";
            this.f21780c = "super_moon_reset";
            this.f21779a = String.valueOf(11);
        }
    }

    public final void l(boolean z4) {
        setComponentValue(MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR, String.valueOf(z4));
    }
}
