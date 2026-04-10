package b6;

import android.util.Size;
import com.google.firebase.crashlytics.internal.persistence.CrashlyticsReportPersistence;
import java.io.File;
import java.util.Comparator;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11366a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.google.firebase.crashlytics.internal.persistence.CrashlyticsReportPersistence.<clinit>():void] */
    public /* synthetic */ c(int i10) {
        this.f11366a = i10;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.google.firebase.crashlytics.internal.persistence.CrashlyticsReportPersistence.d(java.io.File, java.io.File):int */
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f11366a) {
            case 0:
                return Integer.compare(((Size) obj2).getWidth(), ((Size) obj).getWidth());
            default:
                return CrashlyticsReportPersistence.lambda$static$0((File) obj, (File) obj2);
        }
    }
}
