package ff;

import ef.C2270a;
import kotlin.jvm.internal.l;

/* JADX INFO: renamed from: ff.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public class C2601a extends C2270a {

    /* JADX INFO: renamed from: ff.a$a, reason: collision with other inner class name */
    public static final class C0302a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Integer f22160a;

        static {
            Object obj;
            Integer num = null;
            try {
                obj = Class.forName("android.os.Build$VERSION").getField("SDK_INT").get(null);
            } catch (Throwable unused) {
            }
            Integer num2 = obj instanceof Integer ? (Integer) obj : null;
            if (num2 != null && num2.intValue() > 0) {
                num = num2;
            }
            f22160a = num;
        }
    }

    @Override // ef.C2270a
    public final void a(Throwable cause, Throwable exception) {
        l.f(cause, "cause");
        l.f(exception, "exception");
        Integer num = C0302a.f22160a;
        if (num == null || num.intValue() >= 19) {
            cause.addSuppressed(exception);
        } else {
            super.a(cause, exception);
        }
    }
}
