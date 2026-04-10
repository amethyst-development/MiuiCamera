package Vb;

import android.content.Context;
import android.content.SharedPreferences;
import com.faceunity.core.avatar.model.Avatar;
import com.faceunity.core.enumeration.FUAITypeEnum;
import com.xiaomi.camera.upgrade.fragment.UpdateDialogFragment;
import kotlin.jvm.internal.l;
import lf.InterfaceC2906a;
import nd.e;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class c implements InterfaceC2906a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9038a;
    public final /* synthetic */ Object b;

    public /* synthetic */ c(Object obj, int i10) {
        this.f9038a = i10;
        this.b = obj;
    }

    @Override // lf.InterfaceC2906a
    public final Object invoke() throws Throwable {
        switch (this.f9038a) {
            case 0:
                Context contextRequireContext = ((UpdateDialogFragment) this.b).requireContext();
                l.e(contextRequireContext, "requireContext(...)");
                SharedPreferences sharedPreferences = contextRequireContext.getSharedPreferences("com.android.camera.upgrade_preferences", 0);
                l.e(sharedPreferences, "getSharedPreferences(...)");
                return sharedPreferences;
            case 1:
                return "saveHeadCover failed ,msg:" + ((String) this.b);
            default:
                e eVar = (e) this.b;
                eVar.getClass();
                eVar.f26765l.loadAIProcessor(Id.b.f3750c, FUAITypeEnum.FUAITYPE_HUMAN_PROCESSOR);
                eVar.j(eVar.g());
                eVar.f(eVar.f26772s);
                boolean z4 = eVar.f26773t;
                eVar.f26773t = z4;
                eVar.f26765l.setHumanProcessorEnableHandProcessor(z4);
                if (((Avatar) eVar.e.b) != null) {
                    ((Avatar) eVar.e.b).processorConfig.setEnableInstanceRiggingRetargeterBreathPalm(!z4, false);
                }
                eVar.f26761h.set(false);
                return null;
        }
    }
}
