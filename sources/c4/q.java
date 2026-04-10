package c4;

import com.android.camera.log.Log;
import com.android.camera.resource.BaseResourceItem;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public final class q<T extends BaseResourceItem> extends AbstractC1425b<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f11672c;
    public String d;

    @Override // c4.AbstractC1425b
    public final void f(n nVar, Object obj) {
        BaseResourceItem baseResourceItem = (BaseResourceItem) obj;
        String str = this.d;
        try {
            Xb.t.m(new File(this.f11672c), new File(str));
            baseResourceItem.onDecompressFinished(str, true);
        } catch (IOException e) {
            Log.w("SimpleNativeDecompressRequest", e);
            ((AbstractC1425b) nVar).e(3, e.getMessage());
        }
        ((AbstractC1425b) nVar).d(baseResourceItem, false);
    }
}
