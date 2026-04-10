package gf;

import ff.C2601a;

/* JADX INFO: renamed from: gf.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C2650a extends C2601a {

    /* JADX INFO: renamed from: gf.a$a, reason: collision with other inner class name */
    public static final class C0306a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Integer f22289a;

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
            f22289a = num;
        }
    }
}
