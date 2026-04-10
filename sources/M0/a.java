package M0;

import M0.f;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.trackselection.BaseTrackSelection;
import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5067a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [M0.f.<init>():void, com.google.android.exoplayer2.trackselection.BaseTrackSelection.<init>(com.google.android.exoplayer2.source.TrackGroup, int[], int):void] */
    public /* synthetic */ a(int i10) {
        this.f5067a = i10;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.google.android.exoplayer2.trackselection.BaseTrackSelection.a(com.google.android.exoplayer2.Format, com.google.android.exoplayer2.Format):int */
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f5067a) {
            case 0:
                ((f.a) obj).getClass();
                ((f.a) obj2).getClass();
                return Float.compare(1.0f, 1.0f);
            default:
                return BaseTrackSelection.lambda$new$0((Format) obj, (Format) obj2);
        }
    }
}
