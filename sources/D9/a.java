package D9;

import We.k;
import We.l;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import z9.C3766a;

/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public static final boolean a() {
        Object objA;
        Object obj = Boolean.FALSE;
        c.a(Boolean.class);
        try {
            Object obj2 = c.b.get("motionCaptureCompletelyClose");
            boolean z4 = obj2 instanceof Long;
            objA = (Boolean) obj2;
        } catch (Throwable th2) {
            objA = l.a(th2);
        }
        Throwable thA = k.a(objA);
        if (thA != null) {
            C3766a.f30664a.getClass();
            if (!C3766a.b()) {
                thA = null;
            }
            Object obj3 = c.b.get("motionCaptureCompletelyClose");
            Log.w("CameraDynamicRepository", "failed cast " + (obj3 != null ? obj3.getClass() : null) + " to " + Boolean.class, thA);
        }
        if (objA instanceof k.a) {
            objA = null;
        }
        if (objA != null) {
            obj = objA;
        }
        return ((Boolean) obj).booleanValue();
    }

    @JacocoIgnore(ignore = false, key = "isSupportSdsrCapture", type = 2)
    public static final boolean b() {
        Object objA;
        Object obj = Boolean.FALSE;
        c.a(Boolean.class);
        try {
            Object obj2 = c.b.get("removeSdsrRequired");
            boolean z4 = obj2 instanceof Long;
            objA = (Boolean) obj2;
        } catch (Throwable th2) {
            objA = l.a(th2);
        }
        Throwable thA = k.a(objA);
        if (thA != null) {
            C3766a.f30664a.getClass();
            if (!C3766a.b()) {
                thA = null;
            }
            Object obj3 = c.b.get("removeSdsrRequired");
            Log.w("CameraDynamicRepository", "failed cast " + (obj3 != null ? obj3.getClass() : null) + " to " + Boolean.class, thA);
        }
        if (objA instanceof k.a) {
            objA = null;
        }
        if (objA != null) {
            obj = objA;
        }
        return ((Boolean) obj).booleanValue();
    }

    @JacocoIgnore(ignore = false, key = "isSupportSdsrCapture", type = 2)
    public static final boolean c() {
        Object objA;
        Object obj = Boolean.FALSE;
        c.a(Boolean.class);
        try {
            Object obj2 = c.b.get("useAutoWhenSdsrOn");
            boolean z4 = obj2 instanceof Long;
            objA = (Boolean) obj2;
        } catch (Throwable th2) {
            objA = l.a(th2);
        }
        Throwable thA = k.a(objA);
        if (thA != null) {
            C3766a.f30664a.getClass();
            if (!C3766a.b()) {
                thA = null;
            }
            Object obj3 = c.b.get("useAutoWhenSdsrOn");
            Log.w("CameraDynamicRepository", "failed cast " + (obj3 != null ? obj3.getClass() : null) + " to " + Boolean.class, thA);
        }
        if (objA instanceof k.a) {
            objA = null;
        }
        if (objA != null) {
            obj = objA;
        }
        return ((Boolean) obj).booleanValue();
    }
}
