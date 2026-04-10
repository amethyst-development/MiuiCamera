package p8;

import java.util.ArrayList;
import kotlin.jvm.internal.l;
import p8.C3145c;

/* JADX INFO: renamed from: p8.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3144b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile boolean f27468a;
    public static final ArrayList b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C3145c f27469c;

    static {
        C3145c c3145c = new C3145c();
        c3145c.f27470a = new C3145c.a();
        f27469c = c3145c;
    }

    public static void a(String str) {
        AbstractC3146d abstractC3146d;
        try {
            Object objNewInstance = Class.forName(str).newInstance();
            l.d(objNewInstance, "null cannot be cast to non-null type com.miui.camerainfra.push.core.PushInitializer");
            abstractC3146d = (AbstractC3146d) objNewInstance;
        } catch (Exception unused) {
            abstractC3146d = null;
        }
        if (abstractC3146d != null) {
            b.add(abstractC3146d);
        }
    }
}
