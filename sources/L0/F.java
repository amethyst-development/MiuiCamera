package L0;

import A.C0597n0;
import android.opengl.Matrix;
import android.util.Size;
import com.android.camera.features.mode.cosmeticmirror.CosmeticMirrorModule;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import f6.AbstractC2337b;
import java.util.ArrayList;
import miuix.animation.Folme;
import miuix.animation.base.AnimConfig;
import miuix.animation.listener.TransitionListener;

/* JADX INFO: loaded from: classes.dex */
public final class F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float[] f4502a;
    public final float[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4503c = 0;
    public final ArrayList<C> d = new ArrayList<>();
    public boolean e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f4504f = "rotate_value" + hashCode();

    public F() {
        float[] fArr = new float[16];
        this.f4502a = fArr;
        float[] fArr2 = new float[16];
        this.b = fArr2;
        Matrix.setIdentityM(fArr, 0);
        Matrix.setIdentityM(fArr2, 0);
    }

    public final void a(int i10, int i11) {
        int i12 = i11 - i10;
        if (i12 < -180) {
            i12 += CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY;
        } else if (i12 > 180) {
            i12 -= 360;
        }
        String str = this.f4504f;
        Folme.useValue(str).setFlags(1L).setup("rotate_group").cancel();
        Folme.useValue(str).setFlags(1L).setup("rotate_group").setTo("rotate_tag", 0).to("rotate_tag", 1000, new AnimConfig().setEase(6, 300.0f).removeListeners(new TransitionListener[0]).addListeners(new E(this, i10, i12)));
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0042  */
    @JacocoIgnore(ignore = false, key = "isSupportDualVideoCameraChoose", type = 0)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized AbstractC2337b b(String str) {
        byte b;
        try {
            AbstractC2337b abstractC2337bC = c(str);
            if (abstractC2337bC != null) {
                return abstractC2337bC;
            }
            int iHashCode = str.hashCode();
            if (iHashCode != 97221) {
                if (iHashCode != 101065) {
                    b = (iHashCode == 112597 && str.equals("r_b")) ? (byte) 2 : (byte) -1;
                } else if (str.equals("f_b")) {
                    b = 1;
                }
            } else if (str.equals("b_b")) {
                b = 0;
            }
            if (b != 0 && b != 1 && b != 2) {
                Log.d("MiscTextureManager", "getOrGenBlurTexture: wrong name:".concat(str), new Object[0]);
                return null;
            }
            Size size = d0.f4578f;
            f6.j jVar = new f6.j(size.getWidth(), size.getHeight());
            this.d.add(new C(str, jVar));
            return jVar;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized AbstractC2337b c(String str) {
        return (AbstractC2337b) this.d.stream().filter(new D(str, 0)).findFirst().map(new C0597n0(8)).orElse(null);
    }

    public final synchronized void d(float[] fArr, int i10) {
        if (i10 == 0) {
            return;
        }
        Matrix.translateM(fArr, 0, 0.5f, 0.5f, 0.0f);
        Matrix.rotateM(fArr, 0, i10, 0.0f, 0.0f, 1.0f);
        Matrix.translateM(fArr, 0, -0.5f, -0.5f, 0.0f);
    }
}
