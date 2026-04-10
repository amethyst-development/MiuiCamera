package P3;

import We.j;
import Xe.F;
import Xe.G;
import Xe.u;
import com.android.camera.R;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.jvm.internal.l;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final LinkedHashMap<String, int[]> f6499a;

    static {
        j[] jVarArr = {new j("red", new int[]{R.color.tint_color_red_depth4, R.color.tint_color_red_depth3, R.color.tint_color_red_depth2, R.color.tint_color_red_depth1, R.string.gqd}), new j("orange-red", new int[]{R.color.tint_color_orange_red_depth4, R.color.tint_color_orange_red_depth3, R.color.tint_color_orange_red_depth2, R.color.tint_color_orange_red_depth1, R.string.gq_}), new j("orange", new int[]{R.color.tint_color_orange_depth4, R.color.tint_color_orange_depth3, R.color.tint_color_orange_depth2, R.color.tint_color_orange_depth1, R.string.gq9}), new j("orange-yellow", new int[]{R.color.tint_color_orange_yellow_depth4, R.color.tint_color_orange_yellow_depth3, R.color.tint_color_orange_yellow_depth2, R.color.tint_color_orange_yellow_depth1, R.string.gqa}), new j("yellow", new int[]{R.color.tint_color_yellow_depth4, R.color.tint_color_yellow_depth3, R.color.tint_color_yellow_depth2, R.color.tint_color_yellow_depth1, R.string.gqf}), new j("yellow-green", new int[]{R.color.tint_color_yellow_green_depth4, R.color.tint_color_yellow_green_depth3, R.color.tint_color_yellow_green_depth2, R.color.tint_color_yellow_green_depth1, R.string.gqg}), new j("green", new int[]{R.color.tint_color_green_depth4, R.color.tint_color_green_depth3, R.color.tint_color_green_depth2, R.color.tint_color_green_depth1, R.string.gq7}), new j("cyan", new int[]{R.color.tint_color_cyan_depth4, R.color.tint_color_cyan_depth3, R.color.tint_color_cyan_depth2, R.color.tint_color_cyan_depth1, R.string.gq5}), new j("light-blue", new int[]{R.color.tint_color_light_blue_depth4, R.color.tint_color_light_blue_depth3, R.color.tint_color_light_blue_depth2, R.color.tint_color_light_blue_depth1, R.string.gq8}), new j("blue", new int[]{R.color.tint_color_blue_depth4, R.color.tint_color_blue_depth3, R.color.tint_color_blue_depth2, R.color.tint_color_blue_depth1, R.string.gq4}), new j("purple", new int[]{R.color.tint_color_purple_depth4, R.color.tint_color_purple_depth3, R.color.tint_color_purple_depth2, R.color.tint_color_purple_depth1, R.string.gqc}), new j("pink", new int[]{R.color.tint_color_pink_depth4, R.color.tint_color_pink_depth3, R.color.tint_color_pink_depth2, R.color.tint_color_pink_depth1, R.string.gqb})};
        LinkedHashMap<String, int[]> linkedHashMap = new LinkedHashMap<>(F.H(12));
        G.O(linkedHashMap, jVarArr);
        f6499a = linkedHashMap;
    }

    public static String a(int i10) {
        Set<String> setKeySet = f6499a.keySet();
        l.e(setKeySet, "<get-keys>(...)");
        boolean z4 = C3593b.f29847h;
        if (!C3593b.C0436b.f29857a.v1()) {
            i10++;
        }
        return (String) u.R(setKeySet, i10);
    }
}
