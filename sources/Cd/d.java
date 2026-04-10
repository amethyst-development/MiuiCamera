package Cd;

import A.C0594m2;
import A.S;
import A.ThreadFactoryC0575i3;
import F1.A;
import P9.B;
import We.s;
import android.app.Application;
import android.content.Context;
import com.android.camera.data.data.h;
import com.android.camera.data.data.o;
import com.android.camera.features.mode.polaroid.ImagePrinterManger;
import com.faceunity.core.faceunity.FUSceneKit;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.xiaomi.camera.basic.Global;
import h0.AbstractC2668c;
import java.util.concurrent.Executors;
import kotlin.jvm.internal.l;
import lf.InterfaceC2906a;
import vj.v;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class d implements InterfaceC2906a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1713a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [Cd.e.<init>():void, K4.u.<clinit>():void, Nf.j.onRenderBefore(com.faceunity.core.entity.FURenderInputData):void, Pa.c.<init>(Cd.f):void, Y9.d.<clinit>():void, com.android.camera.base.activity.BaseActivityViewModel.<init>(androidx.lifecycle.SavedStateHandle, com.android.camera.SensorStateManager):void, com.android.camera.features.mode.polaroid.ImagePrinterManger.<clinit>():void, com.android.camera2.compat.theme.custom.mm.top.editor.TopEditor.initData.2.onItemRangeInserted(int, int):void, md.a.<init>():void] */
    public /* synthetic */ d(int i10) {
        this.f1713a = i10;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera2.compat.theme.custom.mm.top.editor.TopEditor.initData.2.f():We.s */
    @Override // lf.InterfaceC2906a
    public final Object invoke() {
        switch (this.f1713a) {
            case 0:
                return FUSceneKit.INSTANCE.getInstance();
            case 1:
                ImagePrinterManger imagePrinterManger = ImagePrinterManger.f13154a;
                AbstractC2668c abstractC2668cA = Z.a.d().a(A.class);
                l.e(abstractC2668cA, "get(...)");
                return (A) abstractC2668cA;
            case 2:
                return Boolean.valueOf(o.a());
            case 3:
                int iC = h.C();
                return iC == 0 ? S.f(iC, "_", Z.a.f().i("pref_more_mode_tab_style", 0)) : Integer.valueOf(iC);
            case 4:
                return C0594m2.b("pred_retain_pro_params_key", true);
            case 5:
                return l.a(Z.a.a().l("pref_metering_weight", Global.getApplication().getResources().getStringArray(O9.a.pref_camera_metering_weight_entry_values)[0]), SessionDescription.SUPPORTED_SDP_VERSION) ? "face_priority" : "environment_priority";
            case 6:
                Object value = new Qa.a().b.getValue();
                l.e(value, B.g(-1898253120, "\uf4a7\uf4a5\uf4b4\uf496\uf4a1\uf4ac\uf4b5\uf4a5\uf4e8\uf4ee\uf4ee\uf4ee\uf4e9"));
                return (Qa.c) ((v) value).b(Qa.c.class);
            case 7:
                return new S.e();
            case 8:
                Application application = Y9.d.f10293a;
                if (application == null) {
                    l.n("app");
                    throw null;
                }
                Context contextCreateDeviceProtectedStorageContext = application.createDeviceProtectedStorageContext();
                l.e(contextCreateDeviceProtectedStorageContext, "createDeviceProtectedStorageContext(...)");
                return new Y9.a(new X9.d(contextCreateDeviceProtectedStorageContext, "camera_direct_boot_prefs", 0));
            case 9:
                return "saveCover";
            case 10:
                return s.f9920a;
            default:
                return Executors.newSingleThreadExecutor(new ThreadFactoryC0575i3("mimojiStateExecutor", 5));
        }
    }
}
