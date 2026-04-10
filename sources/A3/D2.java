package A3;

import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import com.android.camera.log.Log;
import io.reactivex.functions.Function;
import java.io.IOException;
import rc.RunnableC3235a;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class D2 implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f454a;
    public final /* synthetic */ Object b;

    public /* synthetic */ D2(Object obj, int i10) {
        this.f454a = i10;
        this.b = obj;
    }

    @Override // io.reactivex.functions.Function
    public final Object apply(Object obj) throws IOException {
        switch (this.f454a) {
            case 0:
                String str = (String) obj;
                ((G2) this.b).getClass();
                try {
                    MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                    try {
                        mediaMetadataRetriever.setDataSource(str);
                        MediaMetadataRetriever.BitmapParams bitmapParams = new MediaMetadataRetriever.BitmapParams();
                        bitmapParams.setPreferredConfig(Bitmap.Config.ARGB_8888);
                        E3.j jVar = new E3.j(mediaMetadataRetriever.getFrameAtTime(0L, 2, bitmapParams));
                        mediaMetadataRetriever.close();
                        return jVar;
                    } finally {
                        try {
                            break;
                        } catch (Throwable th2) {
                        }
                    }
                } catch (RuntimeException e) {
                    Log.e("VlogProConfigChangeImpl", "load video: " + str + " err, " + e, new Object[0]);
                    return new E3.j(null);
                }
            case 1:
                Pc.d dVar = (Pc.d) obj;
                ((Pc.f) this.b).f7932a = dVar;
                return dVar;
            default:
                Rc.e eVar = (Rc.e) this.b;
                eVar.f8268a.f11988k0.f27132p.l(new RunnableC3235a(new Rc.b(0)), 0L);
                Oc.c cVar = eVar.f8273i;
                if (cVar != null) {
                    cVar.release();
                }
                return Boolean.TRUE;
        }
    }
}
