package Vd;

import java.util.Arrays;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f9043a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f9044c;
    public int d;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f9045f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f9046g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f9047h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float[] f9048i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int[] f9049j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public double[] f9050k;

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("PTAAvatarBean{gender=");
        sb2.append(this.f9043a);
        sb2.append(", face_label=");
        sb2.append(this.b);
        sb2.append(", eye_label='");
        sb2.append(this.f9044c);
        sb2.append(", mouth_label=");
        sb2.append(this.d);
        sb2.append(", nose_label=");
        sb2.append(this.e);
        sb2.append(", brow_label=");
        sb2.append(this.f9045f);
        sb2.append(", hair_label=");
        sb2.append(this.f9046g);
        sb2.append(", glasses_label=");
        sb2.append(this.f9047h);
        sb2.append(", dst_transfer_color=");
        float[] fArr = this.f9048i;
        sb2.append(fArr == null ? null : Arrays.toString(fArr));
        sb2.append(", mouth_color=");
        int[] iArr = this.f9049j;
        sb2.append(iArr == null ? null : Arrays.toString(iArr));
        sb2.append(", hair_color=");
        double[] dArr = this.f9050k;
        return androidx.appcompat.widget.a.h(sb2, dArr != null ? Arrays.toString(dArr) : null, '}');
    }
}
