package E3;

import androidx.annotation.NonNull;
import com.android.camera.log.Log;
import com.android.camera.module.J;

/* JADX INFO: loaded from: classes2.dex */
public final class f extends a<J, J> {
    @Override // io.reactivex.functions.Function
    public final Object apply(@NonNull Object obj) throws Exception {
        i lVar = (i) obj;
        synchronized (this) {
            Log.d("FunctionPreviewSetup", "apply", new Object[0]);
            L3.l.g().m("A6:switch_preview_setup");
            if (lVar.b()) {
                J j10 = (J) lVar.get();
                if (j10.getModuleState().isDeparted()) {
                    lVar = new l(225, j10);
                } else if (j10.getModuleState().w()) {
                    L3.l.g().c("A6:switch_preview_setup");
                }
            }
        }
        return lVar;
    }
}
