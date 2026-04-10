package Nc;

import A.W;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f5782a;
    public long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList<a> f5783c = new ArrayList<>();
    public final ArrayList<a> d = new ArrayList<>();
    public final ArrayList<a> e = new ArrayList<>();

    public class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f5784a;
        public String b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f5785c;

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("Filter{filterIsFile=");
            sb2.append(this.f5784a);
            sb2.append(", filterParam='");
            sb2.append(this.b);
            sb2.append("', filterName='");
            return W.h(sb2, this.f5785c, "'}");
        }
    }

    public final String toString() {
        return "FVDataInfo{index=" + this.f5782a + ", duration=" + this.b + ", transList=" + this.d.toString() + ", filterList=" + this.f5783c.toString() + '}';
    }
}
