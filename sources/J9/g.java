package J9;

import K4.u;
import We.s;
import com.android.camera.data.data.o;
import com.xiaomi.camera.cloudfilter.database.base.FilterDatabase;
import java.util.LinkedHashMap;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class g implements InterfaceC2906a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4051a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [J9.n.<clinit>():void, K4.u.<clinit>():void, Nf.j.onSurfaceCreated():void, com.android.camera2.compat.theme.custom.mm.top.editor.TopEditor.createBlankViews():void, com.xiaomi.camera.base.viewmodels.CameraMainViewModel.<init>(android.app.Application):void, com.xiaomi.camera.cloudfilter.database.base.FilterDatabase.<clinit>():void] */
    public /* synthetic */ g(int i10) {
        this.f4051a = i10;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.xiaomi.camera.cloudfilter.database.base.FilterDatabase.a():com.xiaomi.camera.cloudfilter.database.base.FilterDatabase */
    @Override // lf.InterfaceC2906a
    public final Object invoke() {
        switch (this.f4051a) {
            case 0:
                return new n();
            case 1:
                return Boolean.valueOf(o.m0(163));
            case 2:
                LinkedHashMap linkedHashMap = u.f4247a;
                return null;
            case 3:
                return Boolean.valueOf(o.W(163));
            case 4:
                return String.valueOf(Z.a.j().i("pref_camera_manual_workspace_sum_key", 1));
            case 5:
                return "bindPreviewScene";
            case 6:
                return s.f9920a;
            case 7:
                return FilterDatabase.instance_delegate$lambda$0();
            default:
                return new M9.d();
        }
    }
}
