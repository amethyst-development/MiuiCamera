package b0;

import androidx.annotation.NonNull;
import java.util.List;
import s0.C3294f;
import s0.C3299k;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: renamed from: b0.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1335z extends com.android.camera.data.data.c implements com.android.camera.data.data.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f11328a;

    public C1335z() {
        throw null;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.android.camera.data.data.p
    public final void c(com.android.camera.data.data.t tVar) {
        int i10;
        com.android.camera.data.data.t tVar2 = tVar;
        int i11 = tVar2.f12821a;
        this.f11328a = 0;
        if (tVar2.d == 0) {
            boolean z4 = C3593b.f29847h;
            C3593b c3593b = C3593b.C0436b.f29857a;
            if (c3593b.e.f4() && (i10 = tVar2.b) == 0 && !C3294f.f28109o) {
                if (!C3593b.G()) {
                    if (C3299k.c()) {
                        if (i11 == 163 || i11 == 171 || i11 == 180 || i11 == 167 || i11 == 162) {
                            this.f11328a = 3;
                            return;
                        } else {
                            c3593b.b1(i10);
                            c3593b.h1();
                        }
                    }
                    if (C3299k.f28124a == 2) {
                        if (163 == i11 || 162 == i11 || 171 == i11 || 173 == i11 || 214 == i11 || 175 == i11 || 172 == i11 || 169 == i11) {
                            this.f11328a = 1;
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (C3299k.a() || C3299k.b() || i11 == 186 || i11 == 185 || i11 == 182 || i11 == 179 || i11 == 209 || i11 == 166 || i11 == 211 || i11 == 188 || i11 == 210 || i11 == 176 || i11 == 187 || i11 == 189 || i11 == 213 || i11 == 207 || i11 == 217 || i11 == 212 || i11 == 208 || i11 == 219 || i11 == 220 || i11 == 204 || i11 == 191) {
                    return;
                }
                if (C3594c.c() && (i11 == 227 || i11 == 190 || i11 == 162 || i11 == 172 || i11 == 214)) {
                    return;
                }
                c3593b.t0();
                if (C3594c.c()) {
                    this.f11328a = 3;
                } else {
                    this.f11328a = 1;
                }
            }
        }
    }

    public final boolean g() {
        return this.f11328a == 3;
    }

    @Override // com.android.camera.data.data.c
    @NonNull
    public final String getDefaultValue(int i10) {
        return com.android.camera.data.data.c.VALUE_OFF;
    }

    @Override // com.android.camera.data.data.c
    public final int getDisplayTitleString() {
        return 0;
    }

    @Override // com.android.camera.data.data.c
    public final List<com.android.camera.data.data.d> getItems() {
        return null;
    }

    @Override // com.android.camera.data.data.c
    public final String getKey(int i10) {
        return "pref_camera_e_s_p_key";
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentRunningESPDisplay";
    }
}
