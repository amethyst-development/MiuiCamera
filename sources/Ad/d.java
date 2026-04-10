package Ad;

import android.opengl.GLES20;
import androidx.work.Data;
import ce.p;
import com.faceunity.core.avatar.avatar.Animation;
import com.faceunity.core.avatar.model.Avatar;
import com.faceunity.core.avatar.model.Scene;
import com.faceunity.core.avatar.scene.BusinessSupport;
import com.faceunity.core.entity.FURenderOutputData;
import com.faceunity.core.faceunity.FURenderKit;
import com.faceunity.core.faceunity.FUSceneKit;
import com.faceunity.core.listener.OnExecuteListener;
import com.faceunity.pta_helper.encode.helper.GifEncoderHelper;
import com.faceunity.pta_helper.gles.ProgramTexture2d;
import com.faceunity.pta_helper.gles.core.GlUtil;
import com.xiaomi.gl.MIGL;

/* JADX INFO: loaded from: classes6.dex */
public final class d implements OnExecuteListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Scene f907a;
    public final /* synthetic */ Avatar b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f f908c;
    public final /* synthetic */ c d;
    public final /* synthetic */ p e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Scene f909f;

    public d(Scene scene, Avatar avatar, f fVar, c cVar, p pVar, Scene scene2) {
        this.f907a = scene;
        this.b = avatar;
        this.f908c = fVar;
        this.d = cVar;
        this.e = pVar;
        this.f909f = scene2;
    }

    @Override // com.faceunity.core.listener.OnExecuteListener
    public final void onCompleted() {
        boolean z4;
        Scene scene;
        boolean z7;
        boolean z10;
        int i10;
        f fVar;
        int i11;
        int i12;
        int i13;
        Scene scene2 = this.f907a;
        Avatar avatar = this.b;
        scene2.addAvatar(avatar, null, false);
        Animation animation = avatar.animation;
        f fVar2 = this.f908c;
        int animationFrameNumber = animation.getAnimationFrameNumber(fVar2.f911c);
        float animationFps = avatar.animation.getAnimationFps(fVar2.f911c);
        if (animationFps > 0.0f) {
            if (((int) animationFps) != 1000 / fVar2.f915i) {
                animationFrameNumber = (int) ((r9 * animationFrameNumber) / animationFps);
            }
        }
        scene2.businessSupport.resetAnimationTime(false);
        scene2.businessSupport.setEnableSetAnimationTime(true, false);
        scene2.businessSupport.setAnimationDeltaTime(fVar2.f915i / 1000.0f, false);
        this.d.getClass();
        GifEncoderHelper gifEncoderHelper = new GifEncoderHelper();
        String str = fVar2.d;
        int i14 = fVar2.f910a;
        int i15 = fVar2.b;
        gifEncoderHelper.startRecord(str, i14, i15);
        gifEncoderHelper.setFps((1000 / fVar2.f915i) * 10);
        gifEncoderHelper.setRecordListener(new b(this.e));
        int[] iArr = new int[4];
        int[] iArr2 = new int[1];
        int i16 = animationFrameNumber * 2;
        int[] iArrGlGenFramebuffers = null;
        int[] iArr3 = null;
        ProgramTexture2d programTexture2d = null;
        int[] iArr4 = null;
        int i17 = 0;
        int i18 = 0;
        int i19 = 0;
        while (i18 < i16) {
            int i20 = i16;
            BusinessSupport businessSupport = scene2.businessSupport;
            if (i18 == 0 || i18 >= animationFrameNumber) {
                scene = scene2;
                z7 = false;
                z10 = true;
            } else {
                scene = scene2;
                z7 = false;
                z10 = false;
            }
            businessSupport.setEnableRender(z10, z7);
            FURenderOutputData.FUTexture texture = FURenderKit.INSTANCE.getInstance().renderWithInput(c.b(i14, i15)).getTexture();
            if (texture == null) {
                i10 = animationFrameNumber;
                fVar = fVar2;
                i11 = i14;
            } else {
                int texId = texture.getTexId();
                if (i18 >= animationFrameNumber) {
                    float[] fArr = GlUtil.IDENTITY_MATRIX;
                    int i21 = fVar2.f910a;
                    i10 = animationFrameNumber;
                    int i22 = fVar2.b;
                    if (iArr3 == null || (i19 == i21 && i17 == i22)) {
                        i12 = 1;
                    } else {
                        int[] iArr5 = iArr4;
                        if (iArrGlGenFramebuffers == null || iArr5 == null) {
                            i12 = 1;
                            iArr4 = iArr5;
                        } else {
                            MIGL.glDeleteFramebuffers(iArrGlGenFramebuffers, "FBOUtils");
                            MIGL.glDeleteTextures(iArr3, "FBOUtils");
                            GLES20.glDeleteRenderbuffers(1, iArr5, 0);
                            i12 = 1;
                            iArrGlGenFramebuffers = null;
                            iArr3 = null;
                            iArr4 = null;
                        }
                    }
                    if (iArr3 == null) {
                        int[] iArr6 = new int[i12];
                        iArrGlGenFramebuffers = MIGL.glGenFramebuffers(i12, "FBOUtils");
                        int[] iArrGlGenTextures = MIGL.glGenTextures(i12, "FBOUtils");
                        GLES20.glGenRenderbuffers(i12, iArr6, 0);
                        int i23 = 0;
                        while (i23 < iArrGlGenFramebuffers.length) {
                            MIGL.glBindFramebuffer(iArrGlGenFramebuffers[i23]);
                            GLES20.glBindTexture(3553, iArrGlGenTextures[i23]);
                            GLES20.glTexImage2D(3553, 0, 6408, i21, i22, 0, 6408, 5121, null);
                            GLES20.glTexParameteri(3553, 10242, 33071);
                            GLES20.glTexParameteri(3553, 10243, 33071);
                            GLES20.glTexParameteri(3553, Data.MAX_DATA_BYTES, 9729);
                            GLES20.glTexParameteri(3553, 10241, 9729);
                            GLES20.glBindRenderbuffer(36161, iArr6[i23]);
                            GLES20.glRenderbufferStorage(36161, 33189, i21, i22);
                            GLES20.glFramebufferTexture2D(36160, 36064, 3553, iArrGlGenTextures[i23], 0);
                            GLES20.glFramebufferRenderbuffer(36160, 36096, 36161, iArr6[i23]);
                            GLES20.glBindTexture(3553, 0);
                            GLES20.glBindRenderbuffer(36161, 0);
                            MIGL.glBindFramebuffer(0);
                            i23++;
                            iArrGlGenFramebuffers = iArrGlGenFramebuffers;
                            iArr6 = iArr6;
                            iArrGlGenTextures = iArrGlGenTextures;
                            i14 = i14;
                            fVar2 = fVar2;
                        }
                        fVar = fVar2;
                        i11 = i14;
                        i13 = 0;
                        iArr4 = iArr6;
                        iArr3 = iArrGlGenTextures;
                    } else {
                        fVar = fVar2;
                        i11 = i14;
                        i13 = 0;
                    }
                    GLES20.glGetIntegerv(36006, iArr2, i13);
                    GLES20.glGetIntegerv(2978, iArr, i13);
                    MIGL.glBindFramebuffer(iArrGlGenFramebuffers[i13]);
                    GLES20.glViewport(i13, i13, i21, i22);
                    if (programTexture2d == null) {
                        programTexture2d = new ProgramTexture2d();
                    }
                    ProgramTexture2d programTexture2d2 = programTexture2d;
                    programTexture2d2.drawFrame(texId, fArr, fArr);
                    MIGL.glBindFramebuffer(iArr2[i13]);
                    GLES20.glViewport(iArr[i13], iArr[1], iArr[2], iArr[3]);
                    int i24 = iArr3[i13];
                    float[] fArr2 = GlUtil.IDENTITY_MATRIX;
                    gifEncoderHelper.encodeFrame(i24, fArr2, fArr2);
                    programTexture2d = programTexture2d2;
                    i17 = i22;
                    i19 = i21;
                } else {
                    i10 = animationFrameNumber;
                    fVar = fVar2;
                    i11 = i14;
                }
            }
            i18++;
            i16 = i20;
            scene2 = scene;
            i14 = i11;
            animationFrameNumber = i10;
            fVar2 = fVar;
        }
        Scene scene3 = scene2;
        int[] iArr7 = iArr4;
        gifEncoderHelper.staskEnd();
        if (iArrGlGenFramebuffers == null || iArr3 == null || iArr7 == null) {
            z4 = false;
        } else {
            MIGL.glDeleteFramebuffers(iArrGlGenFramebuffers, "FBOUtils");
            MIGL.glDeleteTextures(iArr3, "FBOUtils");
            z4 = false;
            GLES20.glDeleteRenderbuffers(1, iArr7, 0);
        }
        FUSceneKit.INSTANCE.getInstance().replaceScene(scene3, this.f909f, null, z4);
    }
}
