package k9;

import java.io.PrintWriter;
import java.io.StringWriter;

/* JADX INFO: renamed from: k9.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C2841a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static InterfaceC2842b f23289a = new C0327a();

    /* JADX INFO: renamed from: k9.a$a, reason: collision with other inner class name */
    public static class C0327a implements InterfaceC2842b {
        @Override // k9.InterfaceC2842b
        public final void a(String str, String str2) {
            System.out.println("[ERROR][" + str + "]" + str2);
        }

        @Override // k9.InterfaceC2842b
        public final void b(String str, String str2) {
            System.out.println("[INFO][" + str + "]" + str2);
        }

        @Override // k9.InterfaceC2842b
        public final void c(String str, String str2) {
            System.out.println("[WARN][" + str + "]" + str2);
        }
    }

    public static String a(String str) {
        String name = Thread.currentThread().getName();
        if (name != null && name.length() > 64) {
            name = name.substring(0, 64);
        }
        return "[AIVS " + Thread.currentThread().getId() + "-" + name + "] " + str;
    }

    public static void b(String str, String str2) {
        f23289a.b(a(str), str2);
    }

    public static void c(String str, String str2) {
        f23289a.c(a(str), str2);
    }

    public static void d(String str, String str2) {
        f23289a.a(a(str), str2);
    }

    public static String e(Throwable th2) {
        StringWriter stringWriter = new StringWriter();
        th2.printStackTrace(new PrintWriter(stringWriter));
        return stringWriter.toString();
    }
}
