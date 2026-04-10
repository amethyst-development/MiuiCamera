package b0;

import P5.C0996g;
import android.content.Context;
import android.media.AudioManager;
import androidx.annotation.NonNull;
import androidx.exifinterface.media.ExifInterface;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import j4.C2792a;
import java.util.Collections;
import java.util.List;
import w7.C3593b;

/* JADX INFO: renamed from: b0.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1292d extends com.android.camera.data.data.c implements com.android.camera.data.data.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f11263a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f11264c;
    public boolean d;
    public double e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public double f11265f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public double f11266g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f11267h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f11268i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f11269j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public C0996g f11270k;

    @JacocoIgnore(ignore = false, key = "isSupportAiAudioGain", type = 0)
    public static void k() {
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.a0();
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.android.camera.data.data.p
    public final void c(com.android.camera.data.data.t tVar) {
        com.android.camera.data.data.t tVar2 = tVar;
        int i10 = tVar2.f12821a;
        int i11 = tVar2.d;
        this.f11270k = tVar2.f12822c;
        this.mCurrentMode = i10;
        this.f11268i = i11 == 0;
        if (isSupportMode(i10)) {
            boolean z4 = C3593b.f29847h;
            C3593b c3593b = C3593b.C0436b.f29857a;
            c3593b.c0();
            this.mItems = Collections.unmodifiableList(Collections.emptyList());
            C0996g c0996g = this.f11270k;
            if (i10 == 162 && c3593b.b0() && !com.android.camera.data.data.v.P(162) && !com.android.camera.data.data.h.e1() && !com.android.camera.data.data.v.g0() && !com.android.camera.data.data.h.p0(i10, null) && !com.android.camera.data.data.v.r(162)) {
                com.android.camera.data.data.j.d0(162, c0996g);
            }
            this.f11269j = C2792a.j();
        }
    }

    public final void g(Context context, boolean z4, int i10, boolean z7, int i11) {
        int i12;
        if (z7) {
            this.b = 1;
            this.f11264c = 4;
            this.f11263a = 1;
            this.d = false;
            if (com.android.camera.data.data.h.c0(i10)) {
                this.f11263a = 3;
            }
            if (com.android.camera.data.data.o.A(i10) || (!C2792a.g() && !com.android.camera.data.data.j.E(i10) && Z.a.f().O() && Z.a.f().g("pref_ai_audio_new", false))) {
                this.f11263a = 2;
            }
            C3593b c3593b = C3593b.C0436b.f29857a;
            c3593b.getClass();
            if (C2792a.e()) {
                this.f11263a = 1;
            }
            if (z4) {
                this.b = 0;
                if (com.android.camera.data.data.v.q(i10)) {
                    i12 = 0;
                } else {
                    i12 = this.f11263a;
                    if (i12 != 3) {
                        i12 = 1;
                    }
                }
                this.f11263a = i12;
            } else if (isSwitchOn(i10)) {
                this.f11263a = Integer.valueOf(getComponentValue(i10)).intValue();
            }
            boolean z10 = z4 && !com.android.camera.data.data.o.J();
            if (i11 == 90) {
                this.f11264c = z10 ? 2 : 1;
            } else if (i11 == 180) {
                this.f11264c = z10 ? 4 : 3;
            } else if (i11 != 270) {
                this.f11264c = z10 ? 3 : 4;
            } else {
                this.f11264c = z10 ? 1 : 2;
            }
            if (com.android.camera.data.data.o.B(this.mCurrentMode) && i10 != 227 && !com.android.camera.data.data.v.A()) {
                this.d = true;
            }
            AudioManager audioManager = (AudioManager) context.getSystemService("audio");
            boolean z11 = audioManager.getMode() == 3 || audioManager.getMode() == 2;
            if (!C2792a.g() && this.f11268i && !com.android.camera.data.data.h.z0(i10)) {
                boolean z12 = C3593b.f29847h;
                c3593b.e.getClass();
                if (!z11) {
                    return;
                }
            }
            this.f11263a = 1;
            this.d = false;
        }
    }

    @Override // com.android.camera.data.data.c
    @NonNull
    public final String getDefaultValue(int i10) {
        return IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE;
    }

    @Override // com.android.camera.data.data.c
    public final int getDisplayTitleString() {
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.c0();
        return O9.f.pref_camera_rec_type_audio_zoom;
    }

    @Override // com.android.camera.data.data.c
    public final List<com.android.camera.data.data.d> getItems() {
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.c0();
        return null;
    }

    @Override // com.android.camera.data.data.c
    public final String getKey(int i10) {
        return i10 != 164 ? i10 != 180 ? i10 != 227 ? "pref_ai_audio_new" : "pref_direction_audio_cinematic" : "pref_direction_audio_pro" : "pref_direction_audio_cine";
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentConfigAiAudioNew";
    }

    @Override // com.android.camera.data.data.c
    public final int getValueSelectedShadowDrawable(int i10) {
        byte b;
        if (this.f11269j) {
            return O9.c.dir_audio_type_all;
        }
        String componentValue = getComponentValue(i10);
        componentValue.getClass();
        switch (componentValue.hashCode()) {
            case 49:
                b = !componentValue.equals(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE) ? (byte) -1 : (byte) 0;
                break;
            case 50:
                b = !componentValue.equals(ExifInterface.GPS_MEASUREMENT_2D) ? (byte) -1 : (byte) 1;
                break;
            case 51:
            default:
                b = -1;
                break;
            case 52:
                b = !componentValue.equals("4") ? (byte) -1 : (byte) 2;
                break;
            case 53:
                b = !componentValue.equals("5") ? (byte) -1 : (byte) 3;
                break;
            case 54:
                b = !componentValue.equals("6") ? (byte) -1 : (byte) 4;
                break;
        }
        switch (b) {
            case 0:
                return O9.c.dir_audio_type_all;
            case 1:
                return O9.c.dir_audio_type_zoom;
            case 2:
                return O9.c.dir_audio_type_front;
            case 3:
                return O9.c.dir_audio_type_back;
            case 4:
                return O9.c.dir_audio_type_dual;
            default:
                return -1;
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportAiAudioType", type = 0)
    public final void h() {
        if (this.mCurrentMode != 180) {
        }
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.c0();
    }

    public final double i(double d, double d10) {
        double d11 = this.f11266g;
        double d12 = this.f11265f;
        double d13 = this.e;
        double d14 = (d12 - d11) / d13;
        double d15 = d10 == 15.0d ? 12.0d : d10;
        double d16 = d <= 12.0d ? d : 12.0d;
        Log.d("ComponentConfigAiAudioNew", "getFocusGain.level = " + d16 + "  maxZoomValue = " + d15, new Object[0]);
        double dLog10 = ((Math.log10(d16) / Math.log10(d15)) * (d13 - 0.0d)) + 0.0d;
        if (d16 == 1.0d) {
            dLog10 = 2.0d;
        }
        if (Z.a.f().z() == 1) {
            dLog10 = 3.0d;
        }
        double d17 = dLog10;
        double d18 = d12 - (d14 * d17);
        Log.d("ComponentConfigAiAudioNew", "getFocusSectorWidth.focusGain = " + d17 + "  focusSectorWidth = " + d18, new Object[0]);
        return d18;
    }

    @Override // com.android.camera.data.data.c
    public final boolean isSupportMode(int i10) {
        if (i10 != 162 && i10 != 164 && i10 != 180 && i10 != 227) {
            return false;
        }
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        return D.a.b();
    }

    @Override // com.android.camera.data.data.c
    public final boolean isSwitchOn(int i10) {
        if (isSupportMode(i10) && this.f11268i) {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            if (D.a.b()) {
                return !getComponentValue(i10).equals(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
            }
        }
        return false;
    }

    public final boolean j(int i10) {
        if (!isSupportMode(i10) || !this.f11268i) {
            return false;
        }
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        return D.a.b() && this.f11263a == 2;
    }

    public final void l(int i10) {
        this.f11267h = i10;
        this.mItems.get(this.f11267h);
    }
}
