package C3;

import V3.c1;
import android.view.View;
import androidx.datastore.core.CorruptionException;
import b0.C1327v;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;
import com.android.camera2.compat.theme.custom.mm.top.editor.FragmentTopEditor;
import com.google.firebase.sessions.FirebaseSessionsComponent;
import com.google.firebase.sessions.SessionDataSerializer;
import r2.C3211a;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a0 implements lf.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1427a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a0(Object obj, int i10) {
        this.f1427a = i10;
        this.b = obj;
    }

    @Override // lf.l
    public final Object invoke(Object obj) {
        switch (this.f1427a) {
            case 0:
                c1 it = (c1) obj;
                kotlin.jvm.internal.l.f(it, "it");
                it.alertPortraitNearRangeTip(((b0) this.b).f1429h ? 0 : 8);
                return We.s.f9920a;
            case 1:
                return TopConfigItemUtil.getSupportedTimerBurstConfig$lambda$2$lambda$0((C3211a.C0391a) this.b, (d0.d) obj);
            case 2:
                return TopConfigItemUtil.getMotionCaptureItemBuilder$lambda$260$lambda$258$lambda$256((b0.L) this.b, (c1) obj);
            case 3:
                return TopConfigItemUtil.getShineItemBuilder$lambda$347$lambda$345((View) this.b, (V3.B) obj);
            case 4:
                return FragmentTopEditor.provideAnimateElement$lambda$0((FragmentTopEditor) this.b, (C1327v) obj);
            default:
                return FirebaseSessionsComponent.MainModule.Companion.sessionDataStore$lambda$2((SessionDataSerializer) this.b, (CorruptionException) obj);
        }
    }
}
