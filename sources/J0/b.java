package J0;

import H.m;
import P5.W0;
import V3.InterfaceC1069f0;
import Xb.I;
import android.content.Context;
import android.graphics.Bitmap;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import android.opengl.Matrix;
import android.view.View;
import android.widget.HorizontalScrollView;
import androidx.fragment.app.DefaultSpecialEffectsController;
import androidx.fragment.app.SpecialEffectsController;
import androidx.work.Data;
import com.android.camera.dualvideo.remote.setupwizard.SetupWizardFragment;
import com.android.camera.fragment.aiwatermark.FragmentAIWatermark;
import com.android.camera.fragment.top.FragmentTopConfig;
import com.android.camera.fragment.watermark.wmSettingV2.preference.WmIconPreference;
import com.android.camera.log.Log;
import com.android.camera.module.Camera2Module;
import com.android.camera.module.VideoBase;
import com.android.camera2.compat.theme.custom.mm.cinemaster.view.StreamTextureView;
import com.google.firebase.crashlytics.internal.common.CrashlyticsCore;
import com.xiaomi.gl.MIGL;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.util.Map;
import kotlin.jvm.internal.l;
import rc.C3240f;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3856a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f3857c;

    public /* synthetic */ b(int i10, Object obj, Object obj2) {
        this.f3856a = i10;
        this.b = obj;
        this.f3857c = obj2;
    }

    /* JADX DEBUG: Class process forced to load method for inline: androidx.fragment.app.DefaultSpecialEffectsController.c(androidx.fragment.app.DefaultSpecialEffectsController, androidx.fragment.app.SpecialEffectsController$Operation):void */
    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.f3857c;
        Object obj2 = this.b;
        switch (this.f3856a) {
            case 0:
                c cVar = ((SetupWizardFragment) obj2).f12915c;
                if (cVar != null) {
                    cVar.onAvailabilityStateChanged((I0.c) obj);
                    return;
                }
                return;
            case 1:
                WmIconPreference wmIconPreference = (WmIconPreference) obj2;
                Context context = wmIconPreference.getContext();
                l.e(context, "getContext(...)");
                View view = (View) obj;
                if (I.b(context)) {
                    HorizontalScrollView horizontalScrollView = wmIconPreference.b;
                    if (horizontalScrollView != null) {
                        horizontalScrollView.smoothScrollTo(view.getLeft(), 0);
                        return;
                    } else {
                        l.n("mScrollView");
                        throw null;
                    }
                }
                HorizontalScrollView horizontalScrollView2 = wmIconPreference.b;
                if (horizontalScrollView2 != null) {
                    horizontalScrollView2.smoothScrollTo(view.getRight(), 0);
                    return;
                } else {
                    l.n("mScrollView");
                    throw null;
                }
            case 2:
                FragmentAIWatermark.mf((FragmentAIWatermark) obj2, (m) obj);
                return;
            case 3:
                DefaultSpecialEffectsController.collectEffects$lambda$2((DefaultSpecialEffectsController) obj2, (SpecialEffectsController.Operation) obj);
                return;
            case 4:
                if (((FragmentTopConfig) obj2).isAdded()) {
                    ((View) obj).sendAccessibilityEvent(128);
                    return;
                }
                return;
            case 5:
                ((Camera2Module) obj2).lambda$onShutter$29((W0) obj);
                return;
            case 6:
                VideoBase.lambda$showAlert$11((InterfaceC1069f0) obj2, (Bitmap) obj);
                return;
            case 7:
                ((StreamTextureView) obj2).lambda$onError$0((String) obj);
                return;
            case 8:
                ((CrashlyticsCore) obj2).lambda$setCustomKeys$6((Map) obj);
                return;
            default:
                float[] fArr = new float[16];
                float[] fArr2 = new float[16];
                U0.c cVar2 = new U0.c();
                cVar2.a("#version 310 es\nprecision highp float;\nuniform sampler2D mainTexture;\nuniform sampler2D LutTexture;\nin vec2 vTextureCoord;\nout vec4 outColor;\nfloat m1 = 2610.0 / 16384.0;\nfloat m2 = 2523.0 / 4096.0 * 128.0;\nfloat c1 = 3423.0 / 4096.0;\nfloat c2 = 2413.0 / 4096.0 * 32.0;\nfloat c3 = 2392.0 / 4096.0 * 32.0;\nfloat linearProc(float src) {    float A = max(pow(src, 1.0 / m2) - c1, 0.0);\n    float B = c2 - c3 * pow(src, 1.0 / m2);\n    return clamp(pow(A / B, (1.0 / m1)) * 10.0 ,0.0,1.0);\n}\nfloat linearProcSimple(float src) {    return clamp(pow(src, 3.2),0.0,1.0);\n}\nvec3 hsv2rgb(vec3 c) {\n  vec4 K = vec4(1.0, 2.0 / 3.0, 1.0 / 3.0, 3.0);\n  vec3 p = abs(fract(c.xxx + K.xyz) * 6.0 - K.www);\n  return c.z * mix(K.xxx, clamp(p - K.xxx, 0.0, 1.0), c.y);\n}\nvec3 rgb2hsv(vec3 c)\n{\n vec4 K = vec4(0.0, -1.0 / 3.0, 2.0 / 3.0, -1.0);\n vec4 p = mix(vec4(c.bg, K.wz), vec4(c.gb, K.xy), step(c.b, c.g));\n vec4 q = mix(vec4(p.xyw, c.r), vec4(c.r, p.yzx), step(p.x, c.r));\n\n float d = q.x - min(q.w, q.y);\n float e = 1.0e-10;\n return vec3(abs(q.z + (q.w - q.y) / (6.0 * d + e)), d / (q.x + e), q.x);\n}\nvec3 applyMat(vec3 incolor){\n   mat3 m = mat3(1.3436,- 0.2822,- 0.0614,-0.0653,1.07578,- 0.0105,-0.0028,- 0.0196,1.0168);\n   vec3 color = clamp(incolor.rgb * m,vec3(0.0),vec3(1.0));\n   return color;\n}\nfloat gammaProc(float src) {\n    return clamp(pow(src, 0.45), 0.0, 1.0);\n}\nfloat PQCurl(float src) {    return texture(LutTexture,vec2(src,0.5)).a;}void main(void) {\n   vec4 x, y, z, u, v;\n   vec2 uv = vTextureCoord;uv.x = 1.0 -uv.x;\n   vec4 result  = texture(mainTexture, uv);\n   result.r = PQCurl(result.r);\n   result.g = PQCurl(result.g);\n   result.b = PQCurl(result.b);\n   result.rgb = applyMat(result.rgb);\n   result.r = gammaProc(result.r);\n   result.g = gammaProc(result.g);\n   result.b = gammaProc(result.b);\n   //vec3 hsv = rgb2hsv(result.rgb);hsv.z += 0.0;\n   //result.rgb = hsv2rgb(hsv);\n   result.a = 1.0;\n   outColor = result;\n}\n");
                ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(8);
                byteBufferAllocateDirect.put(new byte[]{-1, 1, -1, -1, 1, 1, 1, -1}).position(0);
                Matrix.setRotateM(fArr, 0, 180.0f, 0.0f, 0.0f, 1.0f);
                Matrix.scaleM(fArr, 0, 1.0f, -1.0f, 1.0f);
                Matrix.setIdentityM(fArr2, 0);
                Bitmap bitmap = (Bitmap) obj2;
                Ce.b bVar = new Ce.b(bitmap.getWidth(), bitmap.getHeight());
                MIGL.glBindFramebuffer(bVar.f1719c[0]);
                GLES20.glViewport(0, 0, bitmap.getWidth(), bitmap.getHeight());
                int iGlGenTextures = MIGL.glGenTextures("HDR10-OpenGlUtils loadTexture");
                GLES20.glBindTexture(3553, iGlGenTextures);
                GLES20.glTexParameterf(3553, Data.MAX_DATA_BYTES, 9729.0f);
                GLES20.glTexParameterf(3553, 10241, 9729.0f);
                GLES20.glTexParameterf(3553, 10242, 33071.0f);
                GLES20.glTexParameterf(3553, 10243, 33071.0f);
                GLUtils.texImage2D(3553, 0, bitmap, 0);
                bitmap.recycle();
                float[] fArr3 = {0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.07187E-4f, 1.24172E-4f, 1.41156E-4f, 1.5814E-4f, 1.75124E-4f, 2.23127E-4f, 2.7113E-4f, 3.19133E-4f, 3.67136E-4f, 4.34898E-4f, 5.0266E-4f, 5.70421E-4f, 6.38183E-4f, 7.26731E-4f, 8.15279E-4f, 9.03826E-4f, 9.92374E-4f, 0.001044716f, 0.001097057f, 0.001149398f, 0.00120174f, 0.001323033f, 0.001444327f, 0.001565621f, 0.001686915f, 0.001911643f, 0.00213637f, 0.002361098f, 0.002585826f, 0.002672449f, 0.002759072f, 0.002845695f, 0.002932318f, 0.003228283f, 0.003524248f, 0.003820212f, 0.004116177f, 0.004344184f, 0.00457219f, 0.004800197f, 0.005028203f, 0.005559912f, 0.00609162f, 0.006623329f, 0.007155037f, 0.007621651f, 0.008088264f, 0.008554878f, 0.009021492f, 0.00954764f, 0.010073787f, 0.010599935f, 0.011126082f, 0.011712911f, 0.01229974f, 0.012886568f, 0.013473397f, 0.014121973f, 0.014770549f, 0.015419125f, 0.0160677f, 0.017288558f, 0.018509416f, 0.019730274f, 0.020951131f, 0.021769084f, 0.022587037f, 0.02340499f, 0.024222942f, 0.026055055f, 0.027887167f, 0.029719278f, 0.03155139f, 0.032920673f, 0.034289952f, 0.03565923f, 0.037028514f, 0.038909543f, 0.040790573f, 0.0426716f, 0.044552628f, 0.046624877f, 0.048697125f, 0.050769377f, 0.052841626f, 0.05463912f, 0.056436617f, 0.05823411f, 0.060031608f, 0.063480645f, 0.06692969f, 0.07037873f, 0.073827766f, 0.077096134f, 0.08036451f, 0.08363288f, 0.086901255f, 0.091084465f, 0.095267676f, 0.099450886f, 0.1036341f, 0.107541576f, 0.111449055f, 0.115356535f, 0.119264014f, 0.124943085f, 0.13062215f, 0.13630122f, 0.14198029f, 0.14659609f, 0.1512119f, 0.1558277f, 0.16044351f, 0.16794835f, 0.1754532f, 0.18295804f, 0.19046287f, 0.19772708f, 0.2049913f, 0.21225551f, 0.21951972f, 0.22633989f, 0.23316006f, 0.23998025f, 0.24680042f, 0.25840434f, 0.2700083f, 0.28161222f, 0.29321614f, 0.30352655f, 0.313837f, 0.3241474f, 0.3344578f, 0.346787f, 0.35911623f, 0.37144545f, 0.38377464f, 0.39703417f, 0.4102937f, 0.42355323f, 0.43681276f, 0.4539677f, 0.47112262f, 0.48827755f, 0.5054325f, 0.5207768f, 0.53612113f, 0.5514654f, 0.5668097f, 0.5814435f, 0.5960772f, 0.610711f, 0.6253447f, 0.63901365f, 0.65268254f, 0.66635144f, 0.68002033f, 0.6870897f, 0.6941591f, 0.70122844f, 0.7082978f, 0.71552455f, 0.7227513f, 0.729978f, 0.7372048f, 0.7427285f, 0.74825215f, 0.75377584f, 0.7592996f, 0.7649123f, 0.7705251f, 0.7761379f, 0.7817507f, 0.78745276f, 0.7931549f, 0.79885703f, 0.8045591f, 0.8103508f, 0.81614244f, 0.8219341f, 0.82772577f, 0.83360726f, 0.83948874f, 0.8453702f, 0.85125166f, 0.85722315f, 0.8631946f, 0.8691661f, 0.87513757f, 0.8811993f, 0.88726103f, 0.89332277f, 0.8993845f, 0.90347594f, 0.9075673f, 0.9116587f, 0.91575015f, 0.9178109f, 0.91987175f, 0.9219325f, 0.92399335f, 0.9260642f, 0.9281351f, 0.930206f, 0.93227684f, 0.9364489f, 0.9406209f, 0.9447929f, 0.94896495f, 0.9510661f, 0.95316726f, 0.95526844f, 0.95736957f, 0.9616022f, 0.9658349f, 0.97006756f, 0.9743002f, 0.98072517f, 0.9871501f, 0.99357504f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f};
                ByteBuffer byteBufferAllocateDirect2 = ByteBuffer.allocateDirect(256);
                int i10 = 0;
                for (int i11 = 256; i10 < i11; i11 = 256) {
                    byteBufferAllocateDirect2.put((byte) (fArr3[i10] * 255.0f));
                    i10++;
                }
                byteBufferAllocateDirect2.position(0);
                int iGlGenTextures2 = MIGL.glGenTextures("HDR10-OpenGlUtils loadTexture1d");
                GLES20.glBindTexture(3553, iGlGenTextures2);
                GLES20.glTexImage2D(3553, 0, 6406, 256, 1, 0, 6406, 5121, byteBufferAllocateDirect2);
                MIGL.checkGlErrorAndExit("glTexImage2D");
                GLES20.glTexParameterf(3553, 10242, 33071.0f);
                GLES20.glTexParameterf(3553, 10243, 33071.0f);
                GLES20.glTexParameteri(3553, 10241, 9729);
                GLES20.glTexParameteri(3553, Data.MAX_DATA_BYTES, 9729);
                GLES20.glBindTexture(3553, 0);
                MIGL.checkGlErrorAndExit("loadTexture1d");
                GLES20.glUseProgram(cVar2.f8730a);
                int iB = cVar2.b("mainTexture");
                int iB2 = cVar2.b("LutTexture");
                GLES20.glActiveTexture(33984);
                GLES20.glBindTexture(3553, iGlGenTextures);
                GLES20.glUniform1i(iB, 0);
                GLES20.glActiveTexture(33985);
                GLES20.glBindTexture(3553, iGlGenTextures2);
                GLES20.glUniform1i(iB2, 1);
                int iB3 = cVar2.b("uOrientationM");
                int iB4 = cVar2.b("uTransformM");
                GLES20.glUniformMatrix4fv(iB3, 1, false, fArr, 0);
                GLES20.glUniformMatrix4fv(iB4, 1, false, fArr2, 0);
                int iB5 = cVar2.b("aPosition");
                GLES20.glVertexAttribPointer(iB5, 2, 5120, false, 0, (Buffer) byteBufferAllocateDirect);
                GLES20.glEnableVertexAttribArray(iB5);
                GLES20.glDrawArrays(5, 0, 4);
                GLES20.glUseProgram(0);
                MIGL.glDeleteTexture(iGlGenTextures, "HDR10ThumbnailUtil");
                MIGL.glDeleteTexture(iGlGenTextures2, "HDR10ThumbnailUtil");
                ((Bitmap[]) obj)[0] = C3240f.a(-1, Ec.a.g(bitmap.getWidth(), bitmap.getHeight()));
                bVar.e();
                MIGL.glDeleteProgram(cVar2.f8730a, "ShaderProgram");
                cVar2.f8730a = 0;
                bitmap.recycle();
                Log.d("HDR10ThumbnailUtil", "processHdr2SdrSync: done.", new Object[0]);
                return;
        }
    }
}
