package Qc;

import Qc.a;
import com.android.camera.resource.BaseResourceItem;
import com.xiaomi.milive.data.MusicItem;
import io.reactivex.functions.Function;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class p implements Function {
    @Override // io.reactivex.functions.Function
    public final Object apply(Object obj) throws InterruptedException {
        BaseResourceItem baseResourceItem = (BaseResourceItem) obj;
        a.b.f8046a.a((MusicItem) baseResourceItem);
        return baseResourceItem;
    }
}
