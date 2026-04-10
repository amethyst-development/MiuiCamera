package Me;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.opengl.GLES20;
import android.os.Trace;
import androidx.annotation.WorkerThread;
import com.xiaomi.gl.MIGL;
import com.xiaomi.gl.ShaderManager;
import com.xiaomi.milab.filtersdk.CandySDK;
import com.xiaomi.renderengine.log.LogRE;
import com.xiaomi.utils.OpenGl3dUtils;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: renamed from: Me.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC0940g extends t {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public int f5437A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public boolean f5438B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public int f5439C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public String f5440D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public boolean f5441E;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public Fe.c f5443G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public FloatBuffer f5444H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public FloatBuffer f5445I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public Bitmap f5446J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public CandySDK f5447K;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public a f5448M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public boolean f5449N;
    public Context d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f5453f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f5454g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f5455h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f5456i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f5457j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f5458k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f5459l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f5460m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f5461n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f5462o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f5463p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f5464q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f5465r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f5466s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f5467t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f5468u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f5469v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f5470w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f5471x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f5472y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f5473z;
    public int e = 0;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final int[] f5442F = new int[1];
    public final AtomicLong L = new AtomicLong();

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public final boolean f5450O = true;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public int f5451P = 100;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public boolean f5452Q = false;

    /* JADX INFO: renamed from: Me.g$a */
    public class a {
        public a() {
        }
    }

    @Override // Me.t
    @WorkerThread
    public void b(Be.k kVar) throws Throwable {
        if (this.b) {
            LogRE.w("FilterBasicRender", "skip onAttach, this renderer already be attached");
            return;
        }
        super.b(kVar);
        if (!this.f5450O) {
            int iA = ShaderManager.a(3);
            this.e = iA;
            if (iA == 0) {
                throw new IllegalArgumentException(getClass() + ": mProgram = 0");
            }
            GLES20.glUseProgram(iA);
            this.f5455h = GLES20.glGetUniformLocation(this.e, "uMVPMatrix");
            this.f5456i = GLES20.glGetUniformLocation(this.e, "uSTMatrix");
            this.f5457j = GLES20.glGetUniformLocation(this.e, "inputImageTexture");
            this.f5458k = GLES20.glGetUniformLocation(this.e, "inputImageTexture2");
            this.f5459l = GLES20.glGetAttribLocation(this.e, "aPosition");
            this.f5460m = GLES20.glGetAttribLocation(this.e, "aTexCoord");
            this.f5461n = GLES20.glGetUniformLocation(this.e, "strength");
            this.f5464q = GLES20.glGetUniformLocation(this.e, "needDark");
            this.f5465r = GLES20.glGetUniformLocation(this.e, "needNoise");
            this.f5462o = GLES20.glGetUniformLocation(this.e, "needSharpen");
            this.f5463p = GLES20.glGetUniformLocation(this.e, "resolution");
            this.f5466s = GLES20.glGetUniformLocation(this.e, "frameNumberCount");
            this.f5467t = GLES20.glGetUniformLocation(this.e, "blockCount");
            this.f5468u = GLES20.glGetUniformLocation(this.e, "blockOffset");
            this.f5469v = GLES20.glGetUniformLocation(this.e, "smoothStartValue");
            this.f5470w = GLES20.glGetUniformLocation(this.e, "falloff");
            this.f5471x = GLES20.glGetUniformLocation(this.e, "smoothEndValue");
            this.f5472y = GLES20.glGetUniformLocation(this.e, "darkStrength");
            this.f5473z = GLES20.glGetUniformLocation(this.e, "noiseStrength");
            this.f5437A = GLES20.glGetUniformLocation(this.e, "sharpenStrength");
            if (this.f5444H == null) {
                this.f5444H = Ge.i.b(Ge.i.b);
            }
            if (this.f5445I == null) {
                this.f5445I = Ge.i.b(Ge.i.d);
            }
        }
        Be.k kVar2 = this.f5556c;
        Context context = kVar2 == null ? this.d : kVar2.f1142a;
        this.d = context;
        String str = this.f5440D;
        if (str != null) {
            int[] iArr = this.f5442F;
            if (iArr[0] == 0) {
                iArr[0] = OpenGl3dUtils.c(context, this.f5443G.f2932k, this.f5441E, str, this.f5439C);
            }
        }
        String str2 = this.f5440D;
        if (str2 != null && this.f5446J == null) {
            this.f5446J = OpenGl3dUtils.a(this.d, str2, this.f5443G.f2932k, this.f5441E);
        }
        this.f5448M = new a();
    }

    @Override // Me.t
    @WorkerThread
    public final void c(A5.a aVar) {
        this.f5443G = (Fe.c) aVar;
    }

    @Override // Me.t
    @WorkerThread
    public void d() {
        if (!this.b) {
            LogRE.w("FilterBasicRender", "skip onDetach, this renderer already be detached");
            return;
        }
        this.b = false;
        MIGL.glDeleteProgram(this.e, "FilterBasicRender");
        this.e = 0;
        CandySDK candySDK = this.f5447K;
        if (candySDK != null) {
            candySDK.e();
            this.f5449N = true;
        }
        int[] iArr = this.f5442F;
        MIGL.glDeleteTextures(iArr, "FilterBasicRender");
        iArr[0] = 0;
        AtomicLong atomicLong = this.L;
        if (atomicLong.get() != 0) {
            atomicLong.set(0L);
        }
    }

    @Override // Me.t
    @SuppressLint({"ClassSimpleName"})
    @WorkerThread
    public final int e(Be.l lVar) {
        int iWidth;
        int iHeight;
        String string;
        String str;
        boolean z4;
        Fe.c cVar = this.f5443G;
        if (cVar == null || cVar.f2926c == null) {
            LogRE.w("FilterBasicRender", "skip render because attribute not ready yet!");
            return lVar.f1167c.c();
        }
        if (Ge.i.f3142a == 3) {
            LogRE.d("FilterBasicRender", "Skip filter rendering");
            return lVar.f1167c.c();
        }
        this.f5453f = lVar.f1168f.width();
        Rect rect = lVar.f1168f;
        this.f5454g = rect.height();
        Trace.beginSection(getClass().getSimpleName().concat("::onRender"));
        if (!this.f5450O) {
            lVar.f1172j.e();
            if (lVar.d == null) {
                MIGL.glBindFramebuffer(0);
                iWidth = lVar.f1169g.getWidth();
                iHeight = lVar.f1169g.getHeight();
            } else {
                lVar.f1172j.b();
                MIGL.glBindFramebuffer(lVar.d.a());
                iWidth = rect.width();
                iHeight = rect.height();
            }
            if (!GLES20.glIsProgram(this.e)) {
                throw new RuntimeException("Invalid shader program. shaderProgram:" + this.e);
            }
            GLES20.glUseProgram(this.e);
            GLES20.glEnableVertexAttribArray(this.f5459l);
            GLES20.glEnableVertexAttribArray(this.f5460m);
            GLES20.glViewport(0, 0, iWidth, iHeight);
            lVar.f1172j.c(iWidth, iHeight);
            lVar.f1172j.f(rect.width(), rect.height());
            g(lVar.f1167c.c(), lVar.f1172j);
            if (this.f5442F[0] == 0) {
                lVar.f1172j.d();
                return lVar.f1167c.c();
            }
            GLES20.glDrawArrays(5, 0, 4);
            MIGL.glBindFramebuffer(0);
            GLES20.glDisableVertexAttribArray(this.f5459l);
            GLES20.glDisableVertexAttribArray(this.f5460m);
            lVar.f1172j.d();
            Trace.endSection();
            Ce.b bVar = lVar.d;
            if (bVar == null) {
                return 0;
            }
            return bVar.c();
        }
        a aVar = this.f5448M;
        Fe.c cVar2 = this.f5443G;
        aVar.getClass();
        if (cVar2 == null) {
            string = null;
        } else {
            StringBuilder sb2 = new StringBuilder();
            int i10 = cVar2.f2937p;
            if (i10 == 1) {
                sb2.append("BlackMistEffect;LumThresh=0.5;Raduis=4.0;MixRatio=1.0");
            } else if (i10 == 2) {
                sb2.append("WhiteMistEffect;LumThresh=0.1;Raduis=4.0;MixRatio=1.0");
            }
            float fMax = AbstractC0940g.this.f5452Q ? 1.0f : Math.max(0, Math.min(r8.f5451P, r8.f5443G.f2927f)) / 100.0f;
            sb2.append("@CubeLutEffect;cube_strength=");
            sb2.append(fMax);
            sb2.append(";");
            float[] fArr = cVar2.f2931j;
            if (fArr == null || fArr.length == 0) {
                fArr = new float[]{1.4f, 1.0f, 0.2f, 1.0f, 0.4f, 0.4f};
            }
            if (cVar2.d || cVar2.f2928g || fArr[3] == 0.0f || fArr[4] == 0.0f) {
                sb2.append("@CvEffect;");
                if (cVar2.d || fArr[3] == 0.0f) {
                    sb2.append("SmoothStartValue=");
                    sb2.append(fArr[0]);
                    sb2.append(";Falloff=");
                    sb2.append(fArr[1]);
                    sb2.append(";SmoothEndValue=");
                    sb2.append(fArr[2]);
                    sb2.append(";DarkStrength=");
                    sb2.append(fArr[3]);
                    sb2.append(";");
                }
                if (cVar2.f2928g || fArr[4] == 0.0f) {
                    sb2.append("NoiseStrength=");
                    sb2.append(fArr[4]);
                    sb2.append(";");
                }
            }
            if (cVar2.f2930i) {
                sb2.append("@SharpenEffect;SharpenIntensity=");
                sb2.append(fArr[5]);
            }
            string = sb2.toString();
        }
        Fe.c cVar3 = this.f5443G;
        boolean z7 = cVar3.f2933l;
        if ((!z7 || this.f5438B == z7) && ((str = cVar3.f2926c) == null || str.equals(this.f5440D))) {
            z4 = false;
        } else {
            Fe.c cVar4 = this.f5443G;
            String str2 = cVar4.f2926c;
            this.f5440D = str2;
            boolean z10 = cVar4.f2929h;
            this.f5441E = z10;
            this.f5438B = cVar4.f2933l;
            this.f5446J = OpenGl3dUtils.a(this.d, str2, cVar4.f2932k, z10);
            z4 = true;
        }
        CandySDK candySDK = this.f5447K;
        if (candySDK == null) {
            CandySDK candySDK2 = new CandySDK(6);
            this.f5447K = candySDK2;
            candySDK2.a(string);
            this.f5447K.g(this.f5446J);
            this.f5449N = false;
        } else if (z4 || this.f5449N) {
            candySDK.e();
            CandySDK candySDK3 = new CandySDK(6);
            this.f5447K = candySDK3;
            candySDK3.a(string);
            this.f5447K.g(this.f5446J);
            this.f5449N = false;
        }
        float[] fArr2 = {0.0f, 0.0f, rect.width(), rect.height()};
        this.f5447K.i(string);
        if (lVar.d == null) {
            this.f5447K.d(lVar.f1172j.e, lVar.f1167c.c(), 0, rect.width(), rect.height(), fArr2);
            return 0;
        }
        this.f5447K.d(lVar.f1172j.e, lVar.f1167c.c(), lVar.d.a(), rect.width(), rect.height(), fArr2);
        MIGL.glBindFramebuffer(0);
        Trace.endSection();
        return lVar.d.c();
    }

    public void g(int i10, Ge.h hVar) {
        String str;
        GLES20.glVertexAttribPointer(this.f5459l, 2, 5126, false, 8, (Buffer) this.f5444H);
        GLES20.glVertexAttribPointer(this.f5460m, 2, 5126, false, 8, (Buffer) this.f5445I);
        GLES20.glUniformMatrix4fv(this.f5455h, 1, false, hVar.a(), 0);
        GLES20.glUniformMatrix4fv(this.f5456i, 1, false, hVar.e, 0);
        Fe.c cVar = this.f5443G;
        boolean z4 = cVar.f2933l;
        int[] iArr = this.f5442F;
        if ((z4 && this.f5438B != z4) || ((str = cVar.f2926c) != null && !str.equals(this.f5440D))) {
            Fe.c cVar2 = this.f5443G;
            this.f5440D = cVar2.f2926c;
            this.f5439C = cVar2.e;
            this.f5438B = cVar2.f2933l;
            this.f5441E = cVar2.f2929h;
            MIGL.glDeleteTexture(iArr[0], "FilterBasicRender");
            Context context = this.d;
            Fe.c cVar3 = this.f5443G;
            iArr[0] = OpenGl3dUtils.c(context, cVar3.f2932k, this.f5441E, this.f5440D, cVar3.e);
        }
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, i10);
        GLES20.glUniform1i(this.f5457j, 0);
        GLES20.glActiveTexture(33986);
        GLES20.glBindTexture(32879, iArr[0]);
        GLES20.glUniform1i(this.f5458k, 2);
        float[] fArr = this.f5443G.f2931j;
        if (fArr == null || fArr.length == 0) {
            fArr = new float[]{1.4f, 1.0f, 0.2f, 1.0f, 0.4f, 0.4f};
        }
        GLES20.glUniform1f(this.f5469v, fArr[0]);
        GLES20.glUniform1f(this.f5470w, fArr[1]);
        GLES20.glUniform1f(this.f5471x, fArr[2]);
        GLES20.glUniform1f(this.f5472y, fArr[3]);
        GLES20.glUniform1f(this.f5473z, fArr[4]);
        GLES20.glUniform1f(this.f5437A, fArr[5]);
        GLES20.glUniform1f(this.f5461n, (this.f5452Q ? 100 : Math.max(0, Math.min(this.f5451P, this.f5443G.f2927f))) / 100.0f);
        this.L.getAndIncrement();
        GLES20.glUniform1f(this.f5466s, r13.get());
        if (hVar.f3138g < 0.95f || hVar.f3139h >= 0.0f) {
            GLES20.glEnable(3042);
            GLES20.glBlendFunc(770, 771);
        } else {
            GLES20.glDisable(3042);
        }
        int i11 = this.f5467t;
        this.f5443G.getClass();
        GLES20.glUniform1f(i11, 0.0f);
        int i12 = this.f5468u;
        this.f5443G.getClass();
        GLES20.glUniform1f(i12, 0.0f);
        GLES20.glUniform2f(this.f5463p, this.f5453f, this.f5454g);
    }
}
