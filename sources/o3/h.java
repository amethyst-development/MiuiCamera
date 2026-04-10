package o3;

import com.android.camera2.compat.theme.custom.mm.top.P0;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap f27072a;
    public static final HashMap b;

    static {
        HashMap map = new HashMap();
        f27072a = map;
        HashMap map2 = new HashMap();
        b = map2;
        List listAsList = Arrays.asList(10, 20, 5, 9, 21, 11, 2, 1, 6, 4, 7, 22, 8, 13, 32, 33, 12);
        listAsList.forEach(new P0(listAsList, 10));
        map2.clear();
        map2.putAll(map);
    }
}
