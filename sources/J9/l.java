package J9;

import cf.AbstractC1446c;
import cf.InterfaceC1448e;
import com.xiaomi.camera.cloudwatermark.entity.CloudWatermarkData;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC1448e(c = "com.xiaomi.camera.cloudwatermark.WatermarkRepository", f = "WatermarkRepository.kt", l = {79, 80}, m = "loadSupportedCloudWatermark")
public final class l extends AbstractC1446c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f4057a;
    public CloudWatermarkData b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f4058c;
    public final /* synthetic */ n d;
    public int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(n nVar, AbstractC1446c abstractC1446c) {
        super(abstractC1446c);
        this.d = nVar;
    }

    @Override // cf.AbstractC1444a
    public final Object invokeSuspend(Object obj) {
        this.f4058c = obj;
        this.e |= Integer.MIN_VALUE;
        return n.a(this.d, 0.0f, this);
    }
}
