package H;

import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class i extends b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public HashMap<String, h> f3224c = new HashMap<>();
    public HashMap<String, h> d = new HashMap<>();

    @Override // H.b
    public final ArrayList<m> a() {
        return b.c(5);
    }

    @Override // H.b
    public final ArrayList<m> b() {
        return b.c(1);
    }

    public final HashMap<String, h> d(int i10) {
        if (i10 != 1) {
            if (i10 != 2) {
                return null;
            }
            if (this.d.isEmpty()) {
                HashMap<String, h> map = new HashMap<>();
                map.put("taj_mahal", new h(27.169956d, 27.1755d, 78.040237d, 78.04369d));
                map.put("red_fort", new h(28.650783d, 28.660576d, 77.237706d, 77.244214d));
                map.put("gateway_mumbai", new h(18.921739d, 18.922262d, 72.834264d, 72.834951d));
                map.put("gateway_delhi", new h(28.612749d, 28.61313d, 77.22937d, 77.229744d));
                map.put("jatrapatti_shiwaji", new h(18.939416d, 18.940478d, 72.834834d, 72.836427d));
                map.put("agra_fort", new h(27.176115d, 27.183133d, 78.017816d, 78.024911d));
                map.put("amber_fort", new h(26.980169d, 26.987746d, 75.850224d, 75.855752d));
                map.put("hawa_mahal", new h(26.923365d, 26.924633d, 75.826361d, 75.827123d));
                this.d = map;
            }
            return this.d;
        }
        if (this.f3224c.isEmpty()) {
            HashMap<String, h> map2 = new HashMap<>();
            map2.put("great_wall", new h(40.352948d, 40.36147d, 116.008341d, 116.02163d));
            map2.put("the_palace_museum", new h(39.911795d, 39.921797d, 116.38528d, 116.396291d));
            map2.put("temple_of_heaven", new h(39.873963d, 39.886436d, 116.398855d, 116.413415d));
            map2.put("the_summer_palace", new h(39.980175d, 40.000908d, 116.261077d, 116.276022d));
            map2.put("west_lake", new h(30.231458d, 30.259842d, 120.131927d, 120.15292d));
            map2.put("suzhou_gardens", new h(31.297664d, 31.324914d, 120.591308d, 120.636326d));
            map2.put("mount_huang", new h(30.083376d, 30.196727d, 118.0883d, 118.219734d));
            map2.put("the_terracotta_army", new h(34.381643d, 34.387646d, 109.27575d, 109.284215d));
            map2.put("zhang_jia_jie", new h(29.007309d, 29.430009d, 110.279177d, 110.672471d));
            map2.put("hang_ya_cave", new h(29.561129d, 29.563247d, 106.57395d, 106.580355d));
            map2.put("tang_paradise", new h(34.209208d, 34.216619d, 108.969443d, 108.979326d));
            map2.put("gu_lang_island", new h(24.436717d, 24.453097d, 118.057854d, 118.077808d));
            map2.put("the_potala_palace", new h(29.652546d, 29.657926d, 91.115778d, 91.121411d));
            map2.put("the_bund", new h(31.231413d, 31.243881d, 121.487579d, 121.49412d));
            map2.put("victoria_harbor", new h(22.282453d, 22.30243d, 114.139181d, 114.201111d));
            this.f3224c = map2;
        }
        return this.f3224c;
    }
}
