package K4;

import A.N2;
import android.content.Context;
import com.android.camera2.compat.theme.custom.mm.top.editor.TopEditor;
import com.faceunity.core.entity.FUAnimationBundleData;
import com.google.firebase.sessions.FirebaseSessionsComponent;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class r implements InterfaceC2906a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4244a;
    public final /* synthetic */ Object b;

    public /* synthetic */ r(Object obj, int i10) {
        this.f4244a = i10;
        this.b = obj;
    }

    @Override // lf.InterfaceC2906a
    public final Object invoke() {
        switch (this.f4244a) {
            case 0:
                return ((q) this.b).invoke("pref_camera_handle_snap");
            case 1:
                return N2.g("onMasterCategorySelected  master:", ((zd.c) this.b).f30763a);
            case 2:
                return TopEditor.TopEditorItemTouchHelperCallback.onSelectedChanged$lambda$13$lambda$12$lambda$11$lambda$10((TopEditor.TopEditorItemTouchHelperCallback) this.b);
            case 3:
                return FirebaseSessionsComponent.MainModule.Companion.sessionDataStore$lambda$3((Context) this.b);
            default:
                return N2.g("onSubItemSelected   playAnimation:", ((FUAnimationBundleData) this.b).getPath());
        }
    }
}
