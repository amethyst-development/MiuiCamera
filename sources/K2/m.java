package K2;

import A.S;
import android.annotation.SuppressLint;
import android.content.Context;
import android.net.Uri;
import com.android.camera.log.Log;
import com.faceunity.core.camera.FUCameraConstants;
import f8.C2347b;
import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f4228a;

    public interface a {
        void a(Uri uri);
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final m f4229a = new m();
    }

    @SuppressLint({"AndroidExifInterface"})
    public static int a(Context context, Uri uri) {
        int i10;
        try {
            InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
            try {
                int iG = new C2347b(inputStreamOpenInputStream).g("Orientation", 0);
                i10 = iG != 3 ? iG != 6 ? iG != 8 ? 0 : FUCameraConstants.FRONT_CAMERA_ORIENTATION : 90 : 180;
                try {
                    inputStreamOpenInputStream.close();
                } catch (Exception e) {
                    e = e;
                    Log.e("WmImageCrop", S.h(e, new StringBuilder("getBitmapDegree E: ")), new Object[0]);
                }
            } finally {
            }
        } catch (Exception e2) {
            e = e2;
            i10 = 0;
            Log.e("WmImageCrop", S.h(e, new StringBuilder("getBitmapDegree E: ")), new Object[0]);
            return i10;
        }
        return i10;
    }
}
