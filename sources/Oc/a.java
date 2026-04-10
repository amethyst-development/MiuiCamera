package Oc;

import A.C0594m2;
import A.W;
import android.text.TextUtils;
import com.android.camera.R;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f6183a;
    public static final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f6184c;
    public static final String d;
    public static final String e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f6185f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f6186g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f6187h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f6188i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String f6189j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final String f6190k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final String f6191l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final String f6192m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final HashMap<String, Integer> f6193n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final HashMap<String, Integer> f6194o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final HashMap<String, String> f6195p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final HashMap<Integer, String> f6196q;

    static {
        StringBuilder sb2 = new StringBuilder();
        String str = X.g.f9968a;
        String strH = W.h(sb2, str, "resource/");
        f6183a = strH;
        b = androidx.concurrent.futures.a.g(strH, "filter/");
        String strG = androidx.concurrent.futures.a.g(str, "milive/");
        f6184c = strG;
        d = androidx.concurrent.futures.a.g(strG, "workspace/");
        String strG2 = androidx.concurrent.futures.a.g(str, "music/");
        e = strG2;
        f6185f = androidx.concurrent.futures.a.g(strG2, "template/");
        f6186g = androidx.concurrent.futures.a.g(strG2, "local/");
        f6187h = androidx.concurrent.futures.a.g(strG2, "online/");
        String strG3 = androidx.concurrent.futures.a.g(strG2, "musicCut/");
        f6188i = strG3;
        f6189j = androidx.concurrent.futures.a.g(strG3, "temp/");
        String strG4 = androidx.concurrent.futures.a.g(strG, "effect/");
        f6190k = strG4;
        f6191l = androidx.concurrent.futures.a.g(strG4, "template/");
        f6192m = androidx.concurrent.futures.a.g(str, "dump/");
        HashMap<String, Integer> map = new HashMap<>();
        f6193n = map;
        HashMap<String, Integer> map2 = new HashMap<>();
        f6194o = map2;
        HashMap<String, String> map3 = new HashMap<>();
        f6195p = map3;
        HashMap<Integer, String> map4 = new HashMap<>();
        f6196q = map4;
        C0594m2.l(R.string.fpi, map, "fashion01", R.string.fph, "fashion02");
        C0594m2.l(R.string.fpd, map, "fashion03", R.string.fpc, "fashion04");
        C0594m2.l(R.string.fpj, map, "fashion05", R.string.fpa, "dv01");
        C0594m2.l(R.string.fpb, map, "dv02", R.string.fpk, "dv03");
        C0594m2.l(R.string.fpn, map, "dv04", R.string.fpp, "dv05");
        C0594m2.l(R.string.fpg, map, "kaleidoscope01", R.string.fpe, "kaleidoscope02");
        C0594m2.l(R.string.fpm, map, "kaleidoscope03", R.string.fpf, "kaleidoscope04");
        C0594m2.l(R.string.fpo, map, "kaleidoscope05", R.string.fpl, "kaleidoscope06");
        C0594m2.l(R.string.fps, map2, "music01", R.string.fq6, "music02");
        C0594m2.l(R.string.fq0, map2, "music03", R.string.fqh, "music04");
        C0594m2.l(R.string.fq8, map2, "music05", R.string.fqk, "music06");
        C0594m2.l(R.string.fqg, map2, "music07", R.string.fqe, "music08");
        C0594m2.l(R.string.fqn, map2, "music09", R.string.fql, "music10");
        C0594m2.l(R.string.fq1, map2, "music11", R.string.fq9, "music12");
        C0594m2.l(R.string.fpy, map2, "music13", R.string.fqi, "music14");
        map2.put("music15", Integer.valueOf(R.string.fqm));
        map3.put("fashion01", "fashion_card");
        map3.put("fashion02", "fashion_outdoor");
        map3.put("fashion03", "fashion_fireworks");
        map3.put("fashion04", "fashion_film");
        map3.put("fashion05", "fashion_projector");
        map3.put("dv01", "DV_dreamy");
        map3.put("dv02", "DV_dreamland");
        map3.put("dv03", "DV_vintage");
        map3.put("dv04", "DV_TV");
        map3.put("dv05", "DV_video");
        map3.put("kaleidoscope01", "kaleidscope_polygon");
        map3.put("kaleidoscope02", "kaleidscope_four_prism");
        map3.put("kaleidoscope03", "kaleidscope_box");
        map3.put("kaleidoscope04", "kaleidscope_horizontal");
        map3.put("kaleidoscope05", "kaleidscope_vertical");
        map3.put("kaleidoscope06", "kaleidscope_sapce");
        map4.put(0, "suggest_tab");
        map4.put(1, "like_tab");
        map4.put(2, "local_tab");
    }

    public static int a(String str) {
        Integer num;
        if (TextUtils.isEmpty(str) || (num = f6194o.get(str)) == null) {
            return 0;
        }
        return num.intValue();
    }
}
