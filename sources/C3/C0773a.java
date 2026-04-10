package C3;

import A.B2;
import A.C0542c0;
import A.C0589l2;
import androidx.annotation.NonNull;
import com.android.camera.effect.EffectController;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogC;
import com.android.camera.module.BaseModule;
import com.android.camera.module.Camera2Module;
import com.android.camera.module.VideoModule;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import j6.C2797b;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import tv.danmaku.ijk.media.player.IjkMediaMeta;
import v3.C3451C;
import v3.C3460d;
import w7.C3593b;

/* JADX INFO: renamed from: C3.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0773a extends B3.j<BaseModule> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public byte[] f1424g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1425h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f1426i = -1;

    @Override // B3.d
    public final void a() {
        byte[] bArr = this.f1424g;
        if (bArr == null || bArr.length != 16) {
            Log.d("AiAlgoSceneMultipleASD", "acceptResult, mSceneResult: " + Arrays.toString(this.f1424g), new Object[0]);
            this.f1425h = -1;
            return;
        }
        ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.nativeOrder());
        int i10 = byteBufferOrder.getInt();
        float f10 = byteBufferOrder.getFloat();
        LogC.v("AiAlgoSceneMultipleASD", "acceptResult, firstAiAlgoScene: " + i10 + ", firstConfidence: " + f10, new Object[0]);
        if (f10 > 0.8f) {
            this.f1425h = i10;
        } else {
            this.f1425h = -1;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0051  */
    @Override // B3.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b() {
        if (this.f1426i != this.f1425h || C2797b.L) {
            Log.d("AiAlgoSceneMultipleASD", "ai algo scene detected: " + this.f1425h, new Object[0]);
            BaseModule baseModule = this.f1067a;
            C3451C smartSceneManager = baseModule instanceof Camera2Module ? ((Camera2Module) baseModule).getSmartSceneManager() : baseModule instanceof VideoModule ? ((VideoModule) baseModule).getSmartSceneManager() : null;
            if (smartSceneManager != null) {
                int i10 = this.f1425h;
                if (i10 == 3) {
                    BaseModule baseModule2 = smartSceneManager.f28932a;
                    if (baseModule2 instanceof Camera2Module) {
                        C3460d hdrColorReproduction = ((Camera2Module) baseModule2).getHdrColorReproduction();
                        hdrColorReproduction.b = i10;
                        int iK = EffectController.q().k();
                        W0.y yVar = W0.y.d;
                        int iB = P0.d.b(1, IjkMediaMeta.FF_PROFILE_H264_HIGH_444_PREDICTIVE);
                        StringBuilder sbB = C0589l2.b(iK, iB, "update hdr color reproduction, effect id: ", ", hdr effect id: ", ", cv type: ");
                        String str = hdrColorReproduction.f28949a;
                        sbB.append(str);
                        sbB.append(", ai algo scene: ");
                        Log.d("HdrColorReproduction", C0542c0.k(sbB, ", ev value: 0", hdrColorReproduction.b), new Object[0]);
                        boolean z4 = str.equals(SessionDescription.SUPPORTED_SDP_VERSION) && hdrColorReproduction.b == 3;
                        if (C2797b.L || z4) {
                            int i11 = P0.d.f6479w;
                            if (iK == i11) {
                                Log.d("HdrColorReproduction", B2.e(iB, i11, "for high dynamic color, effectId: ", ", id none: "), new Object[0]);
                                EffectController.q().L(iB);
                            }
                        } else if (iK == iB) {
                            StringBuilder sb2 = new StringBuilder("for high dynamic color, restore effectId: ");
                            int i12 = P0.d.f6479w;
                            sb2.append(i12);
                            Log.d("HdrColorReproduction", sb2.toString(), new Object[0]);
                            EffectController.q().L(i12);
                        }
                    }
                } else if (i10 != 9) {
                    switch (i10) {
                        case 16:
                        case 17:
                        case 18:
                            smartSceneManager.a(i10, 3);
                            break;
                        case 19:
                            smartSceneManager.a(i10, 2);
                            break;
                    }
                }
            }
            this.f1426i = this.f1425h;
        }
    }

    @Override // B3.d
    public final boolean c() {
        return true;
    }

    @Override // B3.d
    public final int d() {
        return 30;
    }

    @Override // B3.d
    @NonNull
    public final String f() {
        return "AiAlgoSceneMultipleASD";
    }

    @Override // B3.d
    @JacocoIgnore(ignore = false, key = "isSupportHighDynamicColorRepFromFilter", type = 2)
    public final boolean g() {
        int moduleIndex = this.f1067a.getModuleIndex();
        if (moduleIndex != 163 && moduleIndex != 162 && moduleIndex != 175) {
            return false;
        }
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.e.getClass();
        return false;
    }

    @Override // B3.d
    public final boolean h() {
        return true;
    }

    @Override // B3.j
    public final void q() {
        n(d6.I.f20712E2.a());
    }

    @Override // B3.j
    public final void s() {
        this.f1424g = (byte[]) r(0, null);
        LogC.v("AiAlgoSceneMultipleASD", "tagValueAutomaticParsed, result: " + Arrays.toString(this.f1424g), new Object[0]);
    }
}
