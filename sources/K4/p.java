package K4;

import A.C0594m2;
import Xb.C1113c;
import android.content.Context;
import com.android.camera.handgesture.HandGesture;
import com.android.camera.log.Log;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.cloudfilter.FilterRepository;
import com.xiaomi.camera.perftools.memory.loader.CamLibLoader;
import e3.C2253a;
import java.io.File;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class p implements InterfaceC2906a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4242a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [K4.u.<clinit>():void, aa.e.a.a():void, com.android.camera2.compat.theme.custom.mm.top.editor.TopEditor.createBlankViews():void, com.xiaomi.camera.base.viewmodels.CameraMainViewModel.<init>(android.app.Application):void, com.xiaomi.camera.cloudfilter.FilterRepository.<init>():void] */
    public /* synthetic */ p(int i10) {
        this.f4242a = i10;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.xiaomi.camera.cloudfilter.FilterRepository.a():com.xiaomi.camera.cloudfilter.FilterDataSource */
    @Override // lf.InterfaceC2906a
    public final Object invoke() {
        switch (this.f4242a) {
            case 0:
                return Boolean.valueOf(com.android.camera.data.data.h.u0());
            case 1:
                return C0594m2.b("pref_camera_proximity_lock_key", true);
            case 2:
                return String.valueOf(Z.a.j().i("pref_camera_style_workspace_sum_key", 1));
            case 3:
                File file = aa.e.d;
                String parent = file.getParent();
                if (parent != null) {
                    Context context = Global.getContext();
                    kotlin.jvm.internal.l.e(context, "<get-context>(...)");
                    if (!C1113c.o(context, "hand_gesture_model", parent)) {
                        Log.d("HandGestureManager", "checkAndFixModelFile: verifyAssetMD5 fail, copy some model files.", new Object[0]);
                        Context context2 = Global.getContext();
                        kotlin.jvm.internal.l.e(context2, "<get-context>(...)");
                        C1113c.f(context2, "hand_gesture_model", parent);
                    }
                }
                C2253a c2253a = aa.e.f10832a;
                String absolutePath = file.getAbsolutePath();
                synchronized (c2253a) {
                    if (!c2253a.b) {
                        CamLibLoader.loadLibrary("camera_mi_handgesture", HandGesture.class);
                        c2253a.f21582a.init(absolutePath);
                        c2253a.b = true;
                    }
                    break;
                }
                return We.s.f9920a;
            case 4:
                return We.s.f9920a;
            case 5:
                return FilterRepository.dataSource_delegate$lambda$0();
            default:
                return new M.g();
        }
    }
}
