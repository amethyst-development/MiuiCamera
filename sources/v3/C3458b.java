package v3;

import A.C0644w3;
import A.N2;
import A3.V;
import P5.C1012o;
import V3.InterfaceC1065d0;
import V3.InterfaceC1086o;
import V3.e1;
import V9.a;
import Xb.C1113c;
import a6.C1164c;
import android.content.res.TypedArray;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.exifinterface.media.ExifInterface;
import b0.C1290c;
import com.android.camera.R;
import com.android.camera.effect.EffectController;
import com.android.camera.log.Log;
import com.android.camera.module.BaseModule;
import com.android.camera.module.Camera2Module;
import com.android.camera.module.J;
import com.android.camera2.compat.theme.custom.mm.top.C1615j;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.rx.CameraSchedulers;
import f0.C2300b;
import f0.C2319v;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.function.Consumer;
import org.apache.poi.hssf.record.UnknownRecord;
import v3.C3458b;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: renamed from: v3.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3458b {
    public static final a e = new a(Looper.getMainLooper());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference<J> f28943a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f28944c;
    public volatile boolean d = false;

    /* JADX INFO: renamed from: v3.b$a */
    public class a extends Handler {
        @Override // android.os.Handler
        public final void handleMessage(@NonNull Message message) {
            Log.d("AiSceneManager", "handleMessage: 2", new Object[0]);
            if (message.what == 2) {
                InterfaceC1086o.impl().ifPresent(new C1615j(15));
            }
        }
    }

    /* JADX INFO: renamed from: v3.b$b, reason: collision with other inner class name */
    public class RunnableC0414b implements Runnable {
        public RunnableC0414b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            C3458b.this.b(0, true);
            C3458b.this.d = true;
        }
    }

    public C3458b(BaseModule baseModule) {
        this.f28943a = new WeakReference<>(baseModule);
    }

    public static int c(int i10) {
        if (i10 != 2) {
            if (i10 == 3) {
                W0.y yVar = W0.y.d;
                return P0.d.b(13, UnknownRecord.PHONETICPR_00EF);
            }
            if (i10 == 6) {
                W0.y yVar2 = W0.y.d;
                return P0.d.b(13, 243);
            }
            if (i10 == 25) {
                W0.y yVar3 = W0.y.d;
                return P0.d.b(13, PsExtractor.VIDEO_STREAM_MASK);
            }
            if (i10 != 9) {
                if (i10 != 10) {
                    if (i10 != 13) {
                        if (i10 != 14) {
                            switch (i10) {
                                case 16:
                                case 17:
                                case 18:
                                    break;
                                default:
                                    W0.y yVar4 = W0.y.d;
                                    return P0.d.b(13, 238);
                            }
                        }
                    }
                }
                W0.y yVar5 = W0.y.d;
                return P0.d.b(13, 241);
            }
        }
        W0.y yVar6 = W0.y.d;
        return P0.d.b(13, 242);
    }

    public static int d(int i10) {
        if (i10 != 2) {
            if (i10 == 3) {
                W0.y yVar = W0.y.d;
                return P0.d.b(13, 146);
            }
            if (i10 == 6) {
                W0.y yVar2 = W0.y.d;
                return P0.d.b(13, 150);
            }
            if (i10 == 25) {
                W0.y yVar3 = W0.y.d;
                return P0.d.b(13, 147);
            }
            if (i10 != 9) {
                if (i10 != 10) {
                    if (i10 != 13) {
                        if (i10 != 14) {
                            switch (i10) {
                                case 16:
                                case 17:
                                case 18:
                                    break;
                                default:
                                    W0.y yVar4 = W0.y.d;
                                    return P0.d.b(13, 145);
                            }
                        }
                    }
                }
                W0.y yVar5 = W0.y.d;
                return P0.d.b(13, 148);
            }
        }
        W0.y yVar6 = W0.y.d;
        return P0.d.b(13, 149);
    }

    public static int e(int i10) {
        if (i10 != 2) {
            if (i10 == 3) {
                W0.y yVar = W0.y.d;
                return P0.d.b(13, 158);
            }
            if (i10 == 6) {
                W0.y yVar2 = W0.y.d;
                return P0.d.b(13, 162);
            }
            if (i10 == 25) {
                W0.y yVar3 = W0.y.d;
                return P0.d.b(13, 159);
            }
            if (i10 != 9) {
                if (i10 != 10) {
                    if (i10 != 13) {
                        if (i10 != 14) {
                            switch (i10) {
                                case 16:
                                case 17:
                                case 18:
                                    break;
                                default:
                                    W0.y yVar4 = W0.y.d;
                                    return P0.d.b(13, 157);
                            }
                        }
                    }
                }
                W0.y yVar5 = W0.y.d;
                return P0.d.b(13, 160);
            }
        }
        W0.y yVar6 = W0.y.d;
        return P0.d.b(13, 161);
    }

    public static int f(int i10) {
        if (i10 != 2) {
            if (i10 == 3) {
                W0.y yVar = W0.y.d;
                return P0.d.b(13, 152);
            }
            if (i10 == 6) {
                W0.y yVar2 = W0.y.d;
                return P0.d.b(13, 156);
            }
            if (i10 == 25) {
                W0.y yVar3 = W0.y.d;
                return P0.d.b(13, 153);
            }
            if (i10 != 9) {
                if (i10 != 10) {
                    if (i10 != 13) {
                        if (i10 != 14) {
                            switch (i10) {
                                case 16:
                                case 17:
                                case 18:
                                    break;
                                default:
                                    W0.y yVar4 = W0.y.d;
                                    return P0.d.b(13, 151);
                            }
                        }
                    }
                }
                W0.y yVar5 = W0.y.d;
                return P0.d.b(13, 154);
            }
        }
        W0.y yVar6 = W0.y.d;
        return P0.d.b(13, 155);
    }

    public static void g(@NonNull InterfaceC1086o interfaceC1086o) {
        interfaceC1086o.ib(33, false, false, new Object[0]);
        interfaceC1086o.ib(32, false, false, new Object[0]);
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.G0() && com.android.camera.data.data.o.S()) {
            a.c.f9011h.b(false);
        }
    }

    public static void k(int i10) {
        TypedArray typedArrayObtainTypedArray = Global.getContext().getResources().obtainTypedArray(R.array.co);
        String string = (i10 < 0 || i10 >= typedArrayObtainTypedArray.length()) ? "unspecified" : typedArrayObtainTypedArray.getString(i10);
        typedArrayObtainTypedArray.recycle();
        G4.a.f("aiScene", string, null, "none");
    }

    public final void a(final int i10) {
        boolean zM = E2.x.m(i10);
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        if ((c3593b.u0() && Z.a.f().O()) || c3593b.l0()) {
            final boolean z7 = false;
            if (!zM) {
                i10 = 0;
            }
            boolean zM2 = E2.x.m(i10);
            if (((Boolean) InterfaceC1065d0.impl().map(new V(23)).orElse(Boolean.FALSE)).booleanValue()) {
                zM2 = false;
            }
            s4.e eVar = (s4.e) Z.a.g().v(s4.e.class);
            if (eVar != null && eVar.b() && !eVar.b) {
                Log.d("AiSceneManager", "[updateTipState]:  isInTimerBurstShotting, do not show tips", new Object[0]);
                zM2 = false;
            }
            if ((i10 == 1 || i10 == 4) && c3593b.G0()) {
                Log.d("AiSceneManager", "updateTipState: has OCR function, do not show doc tip", new Object[0]);
            } else {
                z7 = zM2;
            }
            InterfaceC1086o.impl().ifPresent(new Consumer() { // from class: v3.a
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    InterfaceC1086o interfaceC1086o = (InterfaceC1086o) obj;
                    this.f28941a.getClass();
                    if (com.android.camera.data.data.v.e0()) {
                        C3458b.g(interfaceC1086o);
                        return;
                    }
                    C3458b.a aVar = C3458b.e;
                    if (!z7) {
                        if ((interfaceC1086o.N1(33) || interfaceC1086o.N1(32)) && !aVar.hasMessages(2)) {
                            aVar.sendEmptyMessageDelayed(2, com.google.android.exoplayer2.C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
                            return;
                        }
                        return;
                    }
                    aVar.removeMessages(2);
                    if (interfaceC1086o.N1(34)) {
                        return;
                    }
                    int i11 = i10;
                    if (i11 == 38 && Z.a.f().g("pref_camera_ai_detect_id_card", true)) {
                        interfaceC1086o.ib(33, true, false, new Object[0]);
                    } else if ((i11 == 1 || i11 == 4) && Z.a.f().g("pref_camera_ai_detect_doc", true)) {
                        boolean z10 = C3593b.f29847h;
                        if (C3593b.C0436b.f29857a.l0()) {
                            interfaceC1086o.ib(32, true, false, new Object[0]);
                        }
                    }
                    boolean z11 = C3593b.f29847h;
                    if (C3593b.C0436b.f29857a.G0() && com.android.camera.data.data.o.S()) {
                        if (interfaceC1086o.N1(33) || interfaceC1086o.N1(32)) {
                            a.c.f9011h.a();
                        }
                    }
                }
            });
        }
    }

    @MainThread
    public final void b(int i10, boolean z4) {
        int i11;
        e1 e1VarA;
        int i12 = i10;
        int i13 = 3;
        J j10 = this.f28943a.get();
        if (j10 == null || !this.f28944c) {
            return;
        }
        Camera2Module camera2Module = (Camera2Module) this.f28943a.get();
        if (camera2Module != null) {
            Log.d("AiSceneManager", C0644w3.i("realConsumeAiSceneResult: aiScene ", i12), new Object[0]);
            boolean z7 = C3593b.f29847h;
            C3593b c3593b = C3593b.C0436b.f29857a;
            boolean z10 = true;
            if (c3593b.e.b3() && String.valueOf(com.android.camera.data.data.h.n()).equals(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE)) {
                int iF = c3593b.e.F() == 1 ? f(i10) : c3593b.e.F() == 2 ? e(i10) : c3593b.e.F() == 3 ? c(i10) : d(i10);
                EffectController.q().J(iF);
                if (c3593b.x1()) {
                    C1164c.a(iF);
                }
            } else {
                EffectController.q().J(P0.d.f6481y);
            }
            if ((this.b != i12 || (i12 == 0 && ((e1VarA = e1.a()) == null || e1VarA.getCurrentAiSceneLevel() != i12))) && !camera2Module.isDoingAction() && camera2Module.getModuleState().w() && !camera2Module.getModuleCallback().isActivityPaused() && (!z4 || !this.d)) {
                if (!z4) {
                    this.d = false;
                }
                Log.d("AiSceneManager", "consumeAiSceneResult: " + i12 + "; isReset: " + z4, new Object[0]);
                if (com.android.camera.data.data.h.g(camera2Module.getModuleIndex())) {
                    e1 e1VarA2 = e1.a();
                    V3.B bA = V3.B.a();
                    if (!camera2Module.getCameraManager().x0()) {
                        P5.G gN = camera2Module.getCameraManager().N();
                        boolean z11 = i12 == 25;
                        P5.H h10 = gN.f6521a;
                        if (h10.f6709m1 != z11) {
                            h10.f6709m1 = z11;
                            gN.c().ifPresent(new C1012o(gN, i13));
                        }
                    }
                    if (i12 == 1) {
                        int i14 = Integer.parseInt(com.android.camera.data.data.o.t());
                        if (i14 < 6) {
                            i14 += !C3594c.f29863i ? 1 : 0;
                        }
                        this.b = i12;
                        bA.Ie("e");
                        camera2Module.getCameraManager().N().U(i14);
                    } else if (i12 == 10) {
                        String componentValue = ((b0.D) Z.a.a().v(b0.D.class)).getComponentValue(camera2Module.getModuleIndex());
                        if (c3593b.e.h7() && (componentValue.equals(ExifInterface.GPS_MEASUREMENT_3D) || componentValue.equals(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE))) {
                            bA.fc("e", 193);
                            camera2Module.setFlashMode(SessionDescription.SUPPORTED_SDP_VERSION);
                        }
                        camera2Module.updateMfnr(true);
                        camera2Module.getCameraManager().r0();
                    } else if (i12 == 15 || i12 == 19) {
                        int i15 = Integer.parseInt(com.android.camera.data.data.o.t());
                        if (i15 < 6) {
                            i15 += !C3594c.f29863i ? 1 : 0;
                        }
                        camera2Module.getCameraManager().N().U(i15);
                        this.b = i12;
                        bA.Ie("e");
                    } else if (i12 != 3) {
                        if (i12 == 4) {
                            String str = C3594c.f29864j ? "5" : "-1";
                            String strL = Z.a.f().l("pref_qc_camera_contrast_key", str);
                            String[] stringArray = Global.getApplication().getResources().getStringArray(O9.a.pref_camera_contrast_entryvalues);
                            if (str.equals(strL) || C1113c.c(strL, stringArray)) {
                                str = strL;
                            } else {
                                Log.e("GlobalUtil", N2.g("reset invalid contrast ", strL), new Object[0]);
                                e0.q qVarF = Z.a.f();
                                qVarF.f();
                                qVarF.r("pref_qc_camera_contrast_key");
                                qVarF.b();
                            }
                            camera2Module.getCameraManager().N().t(Integer.parseInt(str));
                            this.b = i12;
                            bA.Ie("e");
                            camera2Module.updatePreferenceTrampoline(30);
                        } else if (i12 == 7 || i12 == 8) {
                            this.b = i12;
                            bA.Ie("e");
                        } else if (i12 == 34) {
                            this.b = i12;
                            z10 = false;
                        } else if (i12 == 35) {
                            z10 = false;
                        } else {
                            if (i12 != 37) {
                                if (i12 != 38) {
                                    int[] iArr = X.j.f10004x;
                                    switch (i12) {
                                        case 25:
                                            if (com.android.camera.data.data.h.g(camera2Module.getModuleIndex()) && camera2Module.getModuleIndex() != 171) {
                                                camera2Module.getModuleIndex();
                                                k(25);
                                                e1VarA2.setAiSceneImageLevel(25);
                                                a(25);
                                                j(25);
                                            }
                                            this.b = i12;
                                            camera2Module.mHdrManager.h();
                                            camera2Module.getCameraManager().B();
                                            bA.Ie("e");
                                            camera2Module.getUserEventMgr().updatePreferenceInWorkThread(new int[0]);
                                            break;
                                        case 26:
                                        case 27:
                                        case 28:
                                        case 29:
                                        case 30:
                                        case 31:
                                            if (c3593b.e.p6() && Wb.f.b("ro.miui.region", "CN").endsWith("IN")) {
                                                this.b = i12;
                                                bA.Ie("e");
                                            } else {
                                                bA.Ie("e");
                                                camera2Module.getUserEventMgr().updatePreferenceInWorkThread(11, 149);
                                                camera2Module.getUserEventMgr().updatePreferenceInWorkThread(iArr);
                                                i12 = 0;
                                            }
                                            break;
                                        default:
                                            camera2Module.mHdrManager.h();
                                            camera2Module.getCameraManager().B();
                                            bA.Ie("e");
                                            camera2Module.getUserEventMgr().updatePreferenceInWorkThread(iArr);
                                            break;
                                    }
                                } else {
                                    boolean zH = ((C2300b) Z.a.i().v(C2300b.class)).h(camera2Module.getModuleIndex());
                                    if (c3593b.u0() && Z.a.f().O() && camera2Module.getModuleIndex() == 163 && !com.android.camera.data.data.h.A0(camera2Module.getModuleIndex()) && !zH) {
                                        camera2Module.getModuleIndex();
                                        k(i10);
                                        e1VarA2.setAiSceneImageLevel(i12);
                                        a(i10);
                                        this.b = i12;
                                    }
                                    i12 = 0;
                                }
                            }
                            this.b = i12;
                            z10 = false;
                        }
                    }
                    if (com.android.camera.data.data.h.g(camera2Module.getModuleIndex())) {
                        camera2Module.getModuleIndex();
                        k(i12);
                        e1VarA2.setAiSceneImageLevel(i12);
                        a(i12);
                        if (z10) {
                            j(i12);
                        }
                    }
                    if (!z4) {
                        this.b = i12;
                    }
                    camera2Module.getUserEventMgr().updatePreferenceInWorkThread(13);
                }
            }
        }
        if (this.b != 35) {
            i11 = 0;
            j10.getCameraManager().N().h(0);
        } else {
            i11 = 0;
        }
        j10.getUserEventMgr().updatePreferenceInWorkThread(new int[i11]);
    }

    public final boolean h() {
        int i10 = this.b;
        Log.d("AiSceneManager", C0644w3.i("restoreAiState: maybe restore ai scene tip:", i10), new Object[0]);
        if (!E2.x.m(i10)) {
            return false;
        }
        a(i10);
        return true;
    }

    public final void i() {
        int i10;
        if (!this.f28944c || this.d || (i10 = this.b) == 0 || i10 != 10) {
            return;
        }
        Bg.l.u(CameraSchedulers.sMainThreadScheduler, new RunnableC0414b());
    }

    public final void j(int i10) {
        boolean z4;
        int iA;
        Log.d("AiSceneManager", C0644w3.i("setAiSceneEffect: ", i10), new Object[0]);
        J j10 = this.f28943a.get();
        if (j10 == null || ((C1290c) Z.a.a().v(C1290c.class)).isEmpty()) {
            return;
        }
        if (EffectController.q().g() == 0) {
            boolean z7 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.e.N5() && Z.a.f().I() && i10 == 25) {
                j(0);
                Log.d("AiSceneManager", "supportAi30: AI 3.0 back camera in HUMAN SCENE not apply filter! reset AiSceneEffect! ", new Object[0]);
                return;
            }
        }
        if (Z.a.f().K() && i10 != 0) {
            Log.d("AiSceneManager", "setAiSceneEffect: front camera nonsupport!", new Object[0]);
            return;
        }
        if (j10.getModuleIndex() == 171) {
            boolean z10 = C3593b.f29847h;
            C3593b.C0436b.f29857a.e.getClass();
        }
        int iK = com.android.camera.data.data.h.K();
        int i11 = P0.d.f6467j;
        if ((iK >> 16) == 5 || iK == P0.d.f6479w) {
            e0.q qVarF = Z.a.f();
            int iB = qVarF.B(qVarF.f21573r);
            C2319v c2319v = (C2319v) Z.a.i().v(C2319v.class);
            if (iB != 163) {
                c2319v.getClass();
                z4 = false;
            } else {
                z4 = c2319v.f21977a;
            }
            if (z4) {
                Log.d("AiSceneManager", "ProColor is enable, disable AI filter", new Object[0]);
                return;
            }
            ArrayList<P0.d> arrayListO = EffectController.q().o(5);
            if (i10 < 0 || i10 >= arrayListO.size()) {
                Log.e("AiSceneManager", C0644w3.i("setAiSceneEffect: scene unknown: ", i10), new Object[0]);
                return;
            }
            int iG = EffectController.q().g();
            if (iG != 1 && iG == 2 && this.f28944c && i10 == 0) {
                W0.y yVar = W0.y.d;
                iA = P0.d.b(5, 33);
            } else {
                iA = arrayListO.get(i10).a();
            }
            boolean z11 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.e.a3() && j10.getModuleIndex() == 175) {
                iA = P0.d.f6479w;
            }
            if (!com.android.camera.data.data.h.g(j10.getModuleIndex())) {
                iA = P0.d.f6479w;
            }
            EffectController.q().I(iA, true);
        }
    }
}
