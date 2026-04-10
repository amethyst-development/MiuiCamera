package X0;

import We.s;
import Xb.C1114d;
import Xe.m;
import android.view.View;
import b0.U;
import com.android.camera.log.Log;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;
import com.google.mlkit.common.internal.CommonComponentRegistrar;
import com.google.mlkit.common.sdkinternal.MlKitContext;
import com.google.mlkit.vision.barcode.internal.BarcodeRegistrar;
import com.google.mlkit.vision.common.internal.VisionCommonRegistrar;
import com.xiaomi.camera.basic.Global;
import io.reactivex.FlowableEmitter;
import lf.l;
import xa.C3629a;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10010a;
    public final /* synthetic */ Object b;

    public /* synthetic */ c(Object obj, int i10) {
        this.f10010a = i10;
        this.b = obj;
    }

    @Override // lf.l
    public final Object invoke(Object obj) {
        switch (this.f10010a) {
            case 0:
                Boolean bool = (Boolean) obj;
                kotlin.jvm.internal.l.c(bool);
                ((e) this.b).a(bool.booleanValue());
                return s.f9920a;
            case 1:
                return TopConfigItemUtil.getRatioItemBuilder$lambda$322$lambda$320((View) this.b, (U) obj);
            default:
                ya.f fVar = (ya.f) this.b;
                Integer num = (Integer) obj;
                C1114d c1114d = fVar.f30341i;
                kotlin.jvm.internal.l.c(num);
                if ((c1114d.f10116a & num.intValue()) != 0) {
                    C1114d c1114d2 = fVar.f30341i;
                    int[] iArr = {num.intValue()};
                    synchronized (c1114d2) {
                        c1114d2.f10116a = (~iArr[0]) & c1114d2.f10116a;
                    }
                    if (fVar.f30341i.f10116a == 0) {
                        FlowableEmitter<Integer> flowableEmitter = fVar.f30346n;
                        if (flowableEmitter != null) {
                            flowableEmitter.onComplete();
                        }
                        fVar.f30346n = null;
                        if (!C3629a.f30014a) {
                            C3629a.f30014a = true;
                            MlKitContext.initialize(Global.getContext(), m.A(new CommonComponentRegistrar(), new VisionCommonRegistrar(), new BarcodeRegistrar()));
                        }
                        fVar.f30344l = new C3629a.C0446a();
                        Log.d(fVar.e(), "initQRCodeScanner: created", new Object[0]);
                    }
                }
                return s.f9920a;
        }
    }
}
