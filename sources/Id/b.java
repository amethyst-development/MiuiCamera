package Id;

import A.Q;
import A.W;
import java.io.File;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f3749a;
    public static final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f3750c;

    static {
        StringBuilder sb2 = new StringBuilder("graphics");
        String str = File.separator;
        f3749a = W.h(sb2, str, "controller_cpp.bundle");
        b = Q.e("model", str, "ai_face_processor_e47_s2.bundle");
        f3750c = Q.e("model", str, "ai_human_processor_driver_mengpai4.bundle");
    }
}
