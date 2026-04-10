package A;

import com.android.camera.log.Log;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: renamed from: A.v3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0639v3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f413a;

    public C0639v3() {
        Object objF = null;
        try {
            objF = Ci.a.f(Class.forName("miui.util.ITouchFeature"), null, "getInstance", null, null);
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
            Log.e("PalmRejectHelper", "PalmRejectHelper: iTouchFeature error " + e.getMessage(), new Object[0]);
        }
        this.f413a = objF;
    }
}
