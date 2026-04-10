package f0;

import A.C0542c0;
import P5.C0998h;
import androidx.annotation.NonNull;
import com.android.camera.jacoco.JacocoIgnore;
import s0.C3290b;
import s0.C3294f;

/* JADX INFO: loaded from: classes.dex */
public class N extends M implements com.android.camera.data.data.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f21769a;
    public Boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f21770c;

    public N(s0 s0Var) {
        super(s0Var);
        this.f21769a = P0.d.f6479w;
        this.f21770c = "100";
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.android.camera.data.data.p
    @JacocoIgnore(ignore = false, key = "isSupportVideoFilterIntensity", type = 2)
    public final void c(com.android.camera.data.data.t tVar) {
        this.b = Boolean.valueOf(C0998h.e3(tVar.f12822c));
    }

    public final String g(int i10, int i11) {
        this.mCurrentMode = i10;
        i(i11);
        return super.getComponentValue(i10);
    }

    @Override // f0.M, com.android.camera.data.data.c
    @NonNull
    public String getDefaultValue(int i10) {
        return this.f21770c;
    }

    @Override // f0.M, com.android.camera.data.data.c
    public String getKey(int i10) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(i10);
        sb2.append("_");
        String strK = C0542c0.k(sb2, "_pref_camera_shader_coloreffect_slide_key", this.f21769a);
        return C3294f.w() ? com.android.camera.data.data.c.getKey4ExternalScreen(strK) : strK;
    }

    @Override // f0.M, com.android.camera.data.data.c
    public String getTag() {
        return "ComponentRunningFilterSlide";
    }

    @JacocoIgnore(ignore = false, key = "isSupportVideoFilterIntensity", type = 2)
    public final boolean h() {
        if (this.b == null) {
            this.b = Boolean.valueOf(C0998h.e3(F3.f.T().P()));
        }
        return this.b.booleanValue() && !C3290b.Y();
    }

    public void i(int i10) {
        this.f21769a = i10;
    }
}
