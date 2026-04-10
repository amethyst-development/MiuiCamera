package a7;

import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f10713a;
    public final Class<?> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ArrayList<k> f10714c;

    public c(c cVar, Class<?> cls) {
        this.f10713a = cVar;
        this.b = cls;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("[ClassStack (self-refs: ");
        ArrayList<k> arrayList = this.f10714c;
        sb2.append(arrayList == null ? SessionDescription.SUPPORTED_SDP_VERSION : String.valueOf(arrayList.size()));
        sb2.append(')');
        while (this != null) {
            sb2.append(' ');
            sb2.append(this.b.getName());
            this = this.f10713a;
        }
        sb2.append(']');
        return sb2.toString();
    }
}
