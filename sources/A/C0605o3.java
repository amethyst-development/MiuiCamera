package A;

import A.C0624s3;
import com.android.camera.log.Log;
import com.android.camera.module.video.FilmExposureDelayModule;
import io.reactivex.functions.Consumer;

/* JADX INFO: renamed from: A.o3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0605o3 implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f360a;
    public final /* synthetic */ Object b;

    public /* synthetic */ C0605o3(Object obj, int i10) {
        this.f360a = i10;
        this.b = obj;
    }

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) throws Exception {
        switch (this.f360a) {
            case 0:
                C0624s3.b bVar = (C0624s3.b) obj;
                C0624s3 c0624s3 = (C0624s3) this.b;
                c0624s3.getClass();
                Log.d("MiuiCameraSound", C0542c0.k(new StringBuilder("E: play sound(soundId = "), ")", bVar.f397a), new Object[0]);
                int i10 = bVar.f397a;
                float f10 = bVar.b;
                if ((i10 == 0 || i10 == 2 || i10 == 3 || i10 == 4 || i10 == 5) ? c0624s3.f394i : false) {
                    c0624s3.h(i10, c0624s3.f390c, f10);
                } else if (c0624s3.f395j.getRingerMode() == 2) {
                    c0624s3.h(i10, c0624s3.b, f10);
                }
                Log.d("MiuiCameraSound", C0542c0.k(new StringBuilder("X: play sound(soundId = "), ")", bVar.f397a), new Object[0]);
                break;
            case 1:
                ((Bd.a) this.b).invoke(obj);
                break;
            default:
                ((FilmExposureDelayModule) this.b).lambda$onStartRecorderExposureFilmMode$1((Integer) obj);
                break;
        }
    }
}
