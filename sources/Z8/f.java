package Z8;

import com.xiaomi.onetrack.util.ab;
import f9.C2527t5;
import fc.C2588a;
import java.util.HashSet;
import java.util.concurrent.ConcurrentHashMap;
import k9.C2841a;

/* JADX INFO: loaded from: classes4.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ConcurrentHashMap f10519a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public HashSet f10520c;
    public HashSet d;

    public static boolean b(g9.d dVar) {
        C2527t5 c2527t5;
        C2588a<Boolean> c2588a;
        if (!"SpeechRecognizer.Recognize".equals(((g9.i) dVar.b).a())) {
            g9.i iVar = (g9.i) dVar.b;
            if (!"SpeechSynthesizer.Synthesize".equals(iVar.a()) && !"Nlp.Request".equals(iVar.a()) && !"SpeechRecognizer.DuplexRecognizeStarted".equals(iVar.a()) && (!"SpeechWakeup.Wakeup".equals(iVar.a()) || (c2588a = (c2527t5 = (C2527t5) dVar.f22227c).f22137a) == null || !c2588a.b() || !c2527t5.f22137a.a().booleanValue())) {
                return false;
            }
        }
        return true;
    }

    public final boolean a(g9.f fVar) {
        C2588a<String> c2588aD = fVar.d();
        g9.i iVar = (g9.i) fVar.b;
        if (c2588aD == null) {
            C2841a.d("EventManager", "process:dialogId is null," + iVar.a());
            return true;
        }
        if (!c2588aD.b() || this.d.contains(iVar.a())) {
            return true;
        }
        C2588a<?> c2588a = C2588a.b;
        String str = (String) ((c2588a == null || !c2588a.b()) ? c2588aD.a() : c2588a.a());
        ConcurrentHashMap concurrentHashMap = this.f10519a;
        if (((g9.d) concurrentHashMap.get(str)) == null) {
            C2841a.c("EventManager", "process: not found for instruction " + iVar.a() + ab.b + str);
            return false;
        }
        if ("Dialog.Finish".equals(iVar.a()) && c2588aD.a().equals(str)) {
            C2841a.b("EventManager", "process: remove eventKey=" + str);
            concurrentHashMap.remove(str);
            String str2 = this.b;
            if (str2 != null && str2.equals(str)) {
                this.b = null;
            }
        }
        return true;
    }
}
