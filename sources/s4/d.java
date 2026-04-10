package s4;

import A.RunnableC0578j1;
import Me.C;
import android.opengl.GLES20;
import android.view.Surface;
import android.view.ViewGroup;
import cc.C1439d;
import com.android.camera.data.data.s;
import com.android.camera.fragment.settings.CameraCapturePreferenceFragment;
import com.android.camera.log.Log;
import com.android.camera.module.Camera2Module;
import com.android.camera.ui.seekbar.TimerBurstSeekBar;
import com.faceunity.toolbox.media.FUMediaConstants;
import com.xiaomi.gl.MIGL;
import com.xiaomi.gl.MIGLUtil;
import java.nio.ByteBuffer;
import miuix.appcompat.app.AlertDialog;
import miuix.appcompat.app.AppCompatActivity;
import o5.C3090f;
import rc.C3240f;
import rh.AbstractC3279a;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28224a;
    public final /* synthetic */ Object b;

    public /* synthetic */ d(Object obj, int i10) {
        this.f28224a = i10;
        this.b = obj;
    }

    /* JADX WARN: Type inference failed for: r4v14, types: [java.lang.Object, t2.a] */
    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.b;
        switch (this.f28224a) {
            case 0:
                ViewGroup viewGroup = (ViewGroup) ((TimerBurstSeekBar) obj).getParent();
                if (viewGroup != null) {
                    int iD = s.d();
                    if (iD / 10 == 214748364) {
                        viewGroup.setContentDescription(viewGroup.getContext().getResources().getString(Aa.c.timer_burst_param_total_count) + viewGroup.getContext().getResources().getString(Aa.c.timer_burst_setting_total_count_infinity));
                    } else {
                        viewGroup.setContentDescription(viewGroup.getContext().getResources().getQuantityString(Aa.b.accessibility_timer_burst_count, iD, Integer.valueOf(iD)));
                    }
                    viewGroup.sendAccessibilityEvent(128);
                }
                break;
            case 1:
                AbstractC3279a abstractC3279a = ((AppCompatActivity) obj).b.f24702e0;
                if (abstractC3279a != null) {
                    abstractC3279a.d();
                }
                break;
            case 2:
                final t2.b bVar = (t2.b) obj;
                Ge.i.d(3553, bVar.f28447Z);
                MIGL.checkGlErrorAndExit("createTextures2D");
                if (bVar.f28453d0 != null) {
                    ?? r42 = new C() { // from class: t2.a
                        @Override // Me.C
                        public final void a(Ge.a aVar, Surface surface, int i10, int i11, boolean z4) {
                            b bVar2 = bVar;
                            synchronized (bVar2.f28450b0) {
                                try {
                                    GLES20.glFinish();
                                    GLES20.glBindTexture(3553, bVar2.f28447Z[0]);
                                    bVar2.f28454e0 = aVar;
                                    GLES20.glCopyTexImage2D(3553, 0, z4 ? 32857 : 6408, 0, 0, i10, i11, 0);
                                    GLES20.glFinish();
                                    if (b.f28443f0) {
                                        int i12 = bVar2.f28447Z[0];
                                        int currentFboId = MIGLUtil.getCurrentFboId();
                                        int iGlGenFramebuffers = MIGL.glGenFramebuffers("MIGLDump");
                                        MIGL.glBindFramebuffer(iGlGenFramebuffers);
                                        GLES20.glFramebufferTexture2D(36160, 36064, 3553, i12, 0);
                                        ByteBuffer byteBufferE = C3240f.e(0, 0, i10, i11);
                                        MIGL.glBindFramebuffer(currentFboId);
                                        MIGL.glDeleteFramebuffer(iGlGenFramebuffers, "MIGLDump");
                                        C3240f.f(C3240f.c(i10, i11, "PresentationPreview", FUMediaConstants.IMAGE_FORMAT_JPG), byteBufferE, i10, i11);
                                    }
                                } catch (Throwable th2) {
                                    throw th2;
                                }
                            }
                        }
                    };
                    bVar.f28449a0 = r42;
                    C3090f c3090f = bVar.b.f11988k0;
                    if (c3090f != null) {
                        c3090f.t(new RunnableC0578j1(9, c3090f, r42));
                    }
                }
                boolean z4 = C3593b.f29847h;
                C3593b.C0436b.f29857a.e.getClass();
                Log.d("CameraPresentation", "registerListener isSupport10Bit preview : false", new Object[0]);
                break;
            case 3:
                CameraCapturePreferenceFragment cameraCapturePreferenceFragment = (CameraCapturePreferenceFragment) obj;
                AlertDialog alertDialog = cameraCapturePreferenceFragment.f14563d0;
                if (alertDialog != null) {
                    alertDialog.dismiss();
                    cameraCapturePreferenceFragment.f14563d0 = null;
                }
                break;
            default:
                ((Camera2Module) obj).playCameraSound(4);
                C1439d.f().m();
                break;
        }
    }
}
