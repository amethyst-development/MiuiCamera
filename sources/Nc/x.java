package Nc;

import Oc.h;
import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.util.Pair;
import com.android.camera.log.Log;
import com.xiaomi.microfilm.vlogpro.vp.VPWorkspaceAdapter;
import h0.C2671f;
import io.reactivex.ObservableSource;
import io.reactivex.functions.Function;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class x implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5791a;
    public final /* synthetic */ Object b;

    public /* synthetic */ x(Object obj, int i10) {
        this.f5791a = i10;
        this.b = obj;
    }

    @Override // io.reactivex.functions.Function
    public final Object apply(Object p02) throws IOException {
        Object obj = this.b;
        switch (this.f5791a) {
            case 0:
                String str = (String) p02;
                VPWorkspaceAdapter vPWorkspaceAdapter = (VPWorkspaceAdapter) obj;
                vPWorkspaceAdapter.getClass();
                Uri uri = Cb.a.f1708a;
                return new Pair(str, Boolean.valueOf(Cb.a.a(vPWorkspaceAdapter.f19155f.getContext(), str)));
            case 1:
                String str2 = (String) p02;
                h.a aVar = (h.a) obj;
                aVar.getClass();
                try {
                    MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                    try {
                        mediaMetadataRetriever.setDataSource(str2);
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
                    Log.e(Oc.h.this.f6230a, "load video: " + str2 + " err, " + e, new Object[0]);
                    return new E3.j(null);
                }
            case 2:
                kotlin.jvm.internal.l.f(p02, "p0");
                return (ObservableSource) ((Bd.a) obj).invoke(p02);
            default:
                p pVar = (p) p02;
                ((C2671f) obj).f22302a = pVar;
                return pVar;
        }
    }
}
