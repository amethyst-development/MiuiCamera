package Nc;

import com.google.firebase.crashlytics.internal.persistence.CrashlyticsReportPersistence;
import java.io.File;
import java.util.Comparator;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class r implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5787a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.google.firebase.crashlytics.internal.persistence.CrashlyticsReportPersistence.trimEvents(java.lang.String, int):int] */
    public /* synthetic */ r(int i10) {
        this.f5787a = i10;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f5787a) {
            case 0:
                return Long.compare(((com.xiaomi.microfilm.vlogpro.vp.a) obj2).e, ((com.xiaomi.microfilm.vlogpro.vp.a) obj).e);
            default:
                return CrashlyticsReportPersistence.oldestEventFileFirst((File) obj, (File) obj2);
        }
    }
}
