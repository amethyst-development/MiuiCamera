package s2;

import V1.A;
import android.net.Uri;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String[] f28144a = {"Innervation", "Cheerful"};
    public static final String[] b = {"Smooth", "Autumn", "City", "Sports", "Cheerful", "Morning", "Lovely", "Dynamic", "Fashion", "Chic"};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Uri f28145c = Uri.parse("content://media/external/audio/albumart");
    public static final ArrayList d;
    public static final ArrayList e;

    static {
        ArrayList arrayList = new ArrayList(6);
        d = arrayList;
        arrayList.add("mp3");
        arrayList.add("aac");
        arrayList.add("flac");
        arrayList.add("wav");
        arrayList.add("mkv");
        ArrayList arrayList2 = new ArrayList(5);
        e = arrayList2;
        arrayList2.add("mp3");
        arrayList2.add("aac");
        arrayList2.add("mkv");
    }

    public static String a(long j10) {
        long j11 = j10 / 1000;
        long j12 = j11 / 60;
        String strC = j12 < 10 ? A.c(j12, SessionDescription.SUPPORTED_SDP_VERSION) : A.c(j12, "");
        long j13 = j11 % 60;
        if (j13 < 10) {
            return strC + " : 0" + j13;
        }
        return strC + " : " + j13;
    }
}
