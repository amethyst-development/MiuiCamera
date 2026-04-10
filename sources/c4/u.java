package c4;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.android.camera.log.Log;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public abstract class u<T> extends s<T> {
    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // c4.s
    public final Object k(@Nullable Object obj, String str) throws c {
        try {
            return l(new JSONObject(str), obj);
        } catch (Exception e) {
            Log.w("SimpleNetworkBaseRequest", e);
            c cVar = new c(e.getMessage(), e);
            cVar.f11660a = 2;
            throw cVar;
        }
    }

    public abstract T l(JSONObject jSONObject, @NonNull T t10) throws JSONException, c;
}
