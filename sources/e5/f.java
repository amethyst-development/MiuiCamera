package e5;

import com.android.camera.log.Log;
import e5.d;
import java.util.function.BiConsumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class f implements BiConsumer {
    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        d.c cVar = (d.c) obj;
        if (cVar.b) {
            return;
        }
        cVar.b = true;
        Log.d("CameraMainViewModel", "onTTSStarted.", new Object[0]);
    }
}
