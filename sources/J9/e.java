package J9;

import Eg.C0843k;
import com.android.camera.log.Log;
import com.xiaomi.camera.cloudwatermark.entity.CloudWatermarkData;

/* JADX INFO: loaded from: classes4.dex */
public final class e implements D7.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f4049a;
    public final /* synthetic */ C0843k b;

    public e(String str, C0843k c0843k) {
        this.f4049a = str;
        this.b = c0843k;
    }

    @Override // D7.e
    public final void onRequestResult(D7.i<G7.i> iVar) {
        boolean zA = iVar.a();
        C0843k c0843k = this.b;
        if (!zA) {
            Log.e("WMDataSource", "loadwatermarkModule fail ", new Object[0]);
            c0843k.resumeWith(null);
            return;
        }
        try {
            CloudWatermarkData cloudWatermarkData = (CloudWatermarkData) D7.b.a(CloudWatermarkData.class, this.f4049a, "model_config");
            Log.v("WMDataSource", "loadwatermarkModule success");
            c0843k.resumeWith(cloudWatermarkData);
        } catch (Exception e) {
            Log.e("WMDataSource", "loadwatermarkModule exception ", e);
            c0843k.resumeWith(null);
        }
    }
}
