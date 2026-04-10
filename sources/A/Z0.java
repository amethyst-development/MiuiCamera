package A;

import com.android.camera.Camera;
import com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.download.c;
import io.reactivex.functions.Consumer;
import java.util.concurrent.atomic.AtomicBoolean;
import okhttp3.internal.Util;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Z0 implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f222a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [Bd.a.invoke(java.lang.Object):java.lang.Object, com.android.camera.Camera.zj(com.android.camera.Camera, E3.i):void] */
    public /* synthetic */ Z0(int i10) {
        this.f222a = i10;
    }

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        switch (this.f222a) {
            case 0:
                AtomicBoolean atomicBoolean = Camera.f12073b2;
                break;
            default:
                c.a aVar = (c.a) obj;
                Util.closeQuietly(aVar.b);
                Util.closeQuietly(aVar.f15322a);
                break;
        }
    }
}
