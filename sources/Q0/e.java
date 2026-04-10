package Q0;

import A.Q;
import android.graphics.Rect;
import androidx.annotation.Nullable;
import f6.C2341f;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class e extends n {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float[] f7955c;
    public C2341f d;
    public final boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public Ge.a f7956f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public Ge.a f7957g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f7958h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Rect f7959i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public e() {
        this.e = false;
        this.f7956f = null;
        this.f7957g = null;
        this.f7959i = new Rect();
        this.f7951a = 8;
    }

    public final void a(C2341f c2341f, float[] fArr, Rect rect) {
        this.b.set(rect);
        this.d = c2341f;
        this.f7955c = fArr;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("DrawExtTexAttribute{");
        sb2.append(this.b.toShortString());
        sb2.append(", mTextureTransform=");
        sb2.append(Arrays.toString(this.f7955c));
        sb2.append(", mExtTexture=");
        sb2.append(this.d);
        sb2.append(", mEffectPopup=");
        return Q.g(sb2, this.e, '}');
    }

    public e(int i10) {
        this.e = false;
        this.f7956f = null;
        this.f7957g = null;
        this.f7959i = new Rect();
        this.e = true;
        this.f7951a = 8;
    }

    public e(C2341f c2341f, float[] fArr, Rect rect) {
        this.e = false;
        this.f7956f = null;
        this.f7957g = null;
        this.f7959i = new Rect();
        a(c2341f, fArr, rect);
        this.f7951a = 8;
    }
}
