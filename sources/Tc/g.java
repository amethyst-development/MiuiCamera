package Tc;

import A.X;
import com.android.camera.log.Log;
import io.reactivex.functions.Consumer;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class g implements Consumer {
    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        Log.e("MIMOJI_AvatarRepository", X.j((Throwable) obj, new StringBuilder("downloadItem error: ")), new Object[0]);
    }
}
