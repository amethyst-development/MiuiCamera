package Ad;

import Xb.C1115e;
import android.graphics.Bitmap;
import com.faceunity.core.media.photo.FUPhotoRecordHelper;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements FUPhotoRecordHelper.OnPhotoRecordingListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f902a;
    public final /* synthetic */ f b;

    public a(e eVar, f fVar) {
        this.f902a = eVar;
        this.b = fVar;
    }

    @Override // com.faceunity.core.media.photo.FUPhotoRecordHelper.OnPhotoRecordingListener
    public final void onRecordSuccess(Bitmap bitmap, String tag) {
        l.f(tag, "tag");
        e eVar = this.f902a;
        if (bitmap == null) {
            eVar.onError("PhotoRecordHelper   Bitmap is null");
            return;
        }
        f fVar = this.b;
        Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.PNG;
        String str = fVar.d;
        C1115e.l(bitmap, str, 0, compressFormat, 2);
        eVar.a(str);
    }
}
