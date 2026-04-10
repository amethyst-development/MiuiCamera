package r2;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f27833a;
    public int[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String[] f27834c;
    public int d;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f27835f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f27836g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f27837h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f27838i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f27839j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f27840k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f27841l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f27842m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f27843n;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f27844a;
        public int d;
        public int e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public String f27846f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f27847g;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f27849i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public boolean f27850j;
        public final int[] b = new int[2];

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String[] f27845c = new String[2];

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f27848h = true;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f27851k = true;

        public final h a() {
            int i10 = this.f27844a;
            int i11 = this.d;
            int i12 = this.e;
            String str = this.f27846f;
            boolean z4 = this.f27847g;
            boolean z7 = this.f27848h;
            int i13 = this.f27849i;
            boolean z10 = this.f27850j;
            boolean z11 = this.f27851k;
            h hVar = new h();
            hVar.f27833a = i10;
            hVar.d = 0;
            hVar.e = i11;
            hVar.f27835f = i12;
            hVar.f27836g = str;
            hVar.f27837h = z4;
            hVar.f27838i = z7;
            hVar.f27839j = i13;
            hVar.f27840k = null;
            hVar.f27841l = z10;
            hVar.f27842m = true;
            hVar.f27843n = z11;
            hVar.b = this.b;
            hVar.f27834c = this.f27845c;
            return hVar;
        }
    }

    @NonNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("{TopItemResource={");
        sb2.append("newImageResourceId=" + this.f27833a);
        sb2.append(",topSelectedAnimID=" + this.e);
        sb2.append(",mContentDescriptionStringId=" + this.f27835f);
        sb2.append(",contentDescriptString=" + this.f27836g);
        sb2.append(",isActivated=" + this.f27837h);
        sb2.append(",visibility=" + this.f27839j);
        sb2.append(",text=" + this.f27840k);
        sb2.append(",isDisable=" + this.f27841l);
        sb2.append("}}");
        return sb2.toString();
    }
}
