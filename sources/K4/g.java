package K4;

import A.C0594m2;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import com.faceunity.toolbox.async.FUSerialScheduler;
import com.xiaomi.camera.basic.Global;
import j6.C2800e;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class g implements InterfaceC2906a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4233a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [K4.u.<clinit>():void, ce.l.<init>(com.xiaomi.mimoji.mimojifu2.ui.fragment.FragmentFu2Edit):void, com.android.camera2.compat.theme.custom.mm.top.editor.TopEditor.TopEditorItemTouchHelperCallback.onSelectedChanged(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void, yd.c.<init>(com.faceunity.core.avatar.model.Avatar):void] */
    public /* synthetic */ g(int i10) {
        this.f4233a = i10;
    }

    @Override // lf.InterfaceC2906a
    public final Object invoke() {
        switch (this.f4233a) {
            case 0:
                return Boolean.valueOf(com.android.camera.data.data.o.d0(163));
            case 1:
                return Boolean.valueOf(com.android.camera.data.data.j.H());
            case 2:
                return C0594m2.b("pref_camera_pro_video_waveform_graph", true);
            case 3:
                return new FUSerialScheduler();
            case 4:
                return We.s.f9920a;
            case 5:
                PackageManager packageManager = Global.getContext().getPackageManager();
                We.n nVar = C2800e.f23013a;
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setData(Uri.parse("google://lens"));
                intent.setPackage("com.google.android.googlequicksearchbox");
                return Boolean.valueOf(packageManager.resolveActivity(intent, 0) != null);
            default:
                return new yd.d();
        }
    }
}
