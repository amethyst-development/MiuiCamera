package c2;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.media.MediaMetadataRetriever;
import io.reactivex.functions.Function;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11634a;

    @Override // io.reactivex.functions.Function
    public final Object apply(Object obj) throws IOException {
        int i10;
        E3.j jVar;
        String str = (String) obj;
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            mediaMetadataRetriever.setDataSource(str);
            Bitmap frameAtTime = mediaMetadataRetriever.getFrameAtTime(0L);
            if (frameAtTime == null || (i10 = this.f11634a) == 0) {
                jVar = new E3.j(frameAtTime);
            } else {
                int width = frameAtTime.getWidth();
                int height = frameAtTime.getHeight();
                Matrix matrix = new Matrix();
                matrix.setRotate(i10, width / 2.0f, height / 2.0f);
                try {
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(frameAtTime, 0, 0, width, height, matrix, true);
                    if (frameAtTime != bitmapCreateBitmap) {
                        frameAtTime.recycle();
                        frameAtTime = bitmapCreateBitmap;
                    }
                } catch (Exception | OutOfMemoryError unused) {
                    frameAtTime = null;
                }
                jVar = new E3.j(frameAtTime);
            }
            mediaMetadataRetriever.close();
            return jVar;
        } catch (Throwable th2) {
            try {
                mediaMetadataRetriever.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }
}
