package nd;

import com.faceunity.core.avatar.model.Avatar;
import com.faceunity.core.enumeration.FUAITypeEnum;
import com.faceunity.core.faceunity.FURenderKit;
import com.xiaomi.ocr.sdk_ocr.OCRData;
import lf.InterfaceC2906a;
import qa.C3189a;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class d implements InterfaceC2906a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26756a;
    public final /* synthetic */ Object b;

    public /* synthetic */ d(Object obj, int i10) {
        this.f26756a = i10;
        this.b = obj;
    }

    @Override // lf.InterfaceC2906a
    public final Object invoke() throws Throwable {
        switch (this.f26756a) {
            case 0:
                e eVar = (e) this.b;
                eVar.f26765l.loadAIProcessor(Id.b.f3750c, FUAITypeEnum.FUAITYPE_HUMAN_PROCESSOR);
                eVar.b.processorConfig.setEnableFaceProcessor(false, false);
                eVar.b.processorConfig.setEnableARModel(false, false);
                eVar.b.businessSupport.setEnableTrigger(false, false);
                if (((Avatar) eVar.e.b) != null) {
                    ((Avatar) eVar.e.b).animation.removeAllAnimations(false);
                    ((Avatar) eVar.e.b).animationGraph.setAnimationGraphParam("ItemAnimActive", false, false);
                    ((Avatar) eVar.e.b).animation.resetCurrentAnimation(false);
                    ((Avatar) eVar.e.b).processorConfig.setEnableFaceProcessorRotateByHeadCenter(false, false);
                }
                FURenderKit.getInstance().setInputCameraTextureCacheCount(3);
                eVar.j(eVar.g());
                eVar.f(true);
                eVar.f26761h.set(false);
                return null;
            default:
                C3189a c3189a = C3189a.f27673g;
                int i10 = ((ba.f) this.b).b;
                c3189a.getClass();
                return i10 != 0 ? i10 != 180 ? i10 != 270 ? OCRData.RotateFlags.ROTATE_90 : OCRData.RotateFlags.ROTATE_270 : OCRData.RotateFlags.ROTATE_180 : OCRData.RotateFlags.ROTATE_0;
        }
    }
}
