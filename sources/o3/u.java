package o3;

import A3.C0;
import V3.InterfaceC1059a0;
import android.app.Activity;
import android.util.SparseArray;
import android.view.View;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import h2.C2674a;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Collectors;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes2.dex */
@JacocoForceIgnore
public final class u {
    public static void a(InterfaceC1059a0 interfaceC1059a0, Activity activity, int i10, StringBuilder sb2, int i11, int i12, Collection<Integer> collection) {
        View viewFindViewById;
        sb2.append("[");
        sb2.append(X.e.a(i12));
        if (activity != null && (viewFindViewById = activity.findViewById(((C2674a) interfaceC1059a0).a(i12))) != null) {
            int visibility = viewFindViewById.getVisibility();
            sb2.append("|");
            sb2.append(visibility);
        }
        sb2.append("|");
        Iterator<Integer> it = collection.iterator();
        if (!it.hasNext()) {
            sb2.append(SessionDescription.SUPPORTED_SDP_VERSION);
            sb2.append("]");
            return;
        }
        StringBuilder sb3 = new StringBuilder("(");
        while (true) {
            sb3.append(Integer.toHexString(it.next().intValue()).toUpperCase(Locale.ROOT));
            if (!it.hasNext()) {
                break;
            } else {
                sb3.append(',');
            }
        }
        sb3.append(')');
        sb2.append((CharSequence) sb3);
        sb2.append("]");
        if (i11 < i10 - 1) {
            sb2.append(" ");
        }
    }

    public static String b(SparseArray<List<T.c>> sparseArray, InterfaceC1059a0 interfaceC1059a0, Activity activity) {
        if (sparseArray == null || sparseArray.size() <= 0) {
            return "{}";
        }
        SparseArray<List<T.c>> sparseArrayClone = sparseArray.clone();
        int size = sparseArrayClone.size();
        StringBuilder sb2 = new StringBuilder(size * 28);
        sb2.append('{');
        for (int i10 = 0; i10 < size; i10++) {
            a(interfaceC1059a0, activity, size, sb2, i10, sparseArrayClone.keyAt(i10), (List) sparseArrayClone.valueAt(i10).stream().map(new C0(26)).collect(Collectors.toList()));
        }
        sb2.append('}');
        return sb2.toString();
    }

    public static <T> String c(Map<Integer, T> map) {
        if (map == null || map.size() <= 0) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(map.size() * 28);
        sb2.append('{');
        for (Integer num : map.keySet()) {
            T t10 = map.get(num);
            if (t10 instanceof List) {
                sb2.append(X.e.a(num.intValue()));
                sb2.append('=');
                List list = (List) t10;
                if (list.isEmpty()) {
                    sb2.append(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI);
                } else {
                    ListIterator listIterator = list.listIterator();
                    StringBuilder sb3 = new StringBuilder("[");
                    while (true) {
                        sb3.append(listIterator.next().toString());
                        if (!listIterator.hasNext()) {
                            break;
                        }
                        sb3.append(", ");
                    }
                    sb3.append(']');
                    sb2.append(sb3.toString());
                    sb2.append(", ");
                }
            } else if (t10 instanceof Map) {
                sb2.append("0x" + Integer.toHexString(num.intValue()).toUpperCase(Locale.ROOT));
                sb2.append('=');
                Map map2 = (Map) t10;
                if (map2.size() == 0) {
                    sb2.append(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI);
                } else {
                    sb2.append(c(map2));
                }
            } else if (t10 != null) {
                sb2.append("[");
                sb2.append(t10);
                sb2.append("], ");
            } else {
                sb2.append(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI);
            }
        }
        sb2.append('}');
        return sb2.toString();
    }
}
