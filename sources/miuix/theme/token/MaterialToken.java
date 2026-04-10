package miuix.theme.token;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes7.dex */
public class MaterialToken implements Parcelable {
    public static final Parcelable.Creator<MaterialToken> CREATOR = new a();

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final int f26544V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final float f26545W;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final float f26546Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final float f26547Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26548a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final float f26549a0;
    public String b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final float f26550b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f26551c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final float f26552c0;
    public int d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final float f26553d0;
    public int[] e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final float f26554e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int[] f26555f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final float f26556f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float[] f26557g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final float f26558g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f26559h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final float f26560h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int[] f26561i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final float f26562i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int[] f26563j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final float f26564j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float[] f26565k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final float f26566k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f26567l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final float f26568l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f26569m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final float f26570m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f26571n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public final float f26572n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f26573o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final float f26574o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f26575p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public final float f26576p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f26577q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public final float f26578q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final float[] f26579r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public final float f26580r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f26581s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f26582t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final float f26583u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final float f26584w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final float f26585x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final float f26586y;

    public class a implements Parcelable.Creator<MaterialToken> {
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final MaterialToken createFromParcel(Parcel parcel) {
            return new MaterialToken(parcel);
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final MaterialToken[] newArray(int i10) {
            return new MaterialToken[i10];
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public MaterialToken(Parcel parcel) {
        this.d = 0;
        this.f26559h = 0;
        this.f26567l = 0;
        this.f26581s = 0;
        this.f26583u = 0.0f;
        this.f26584w = 0.0f;
        this.f26585x = 0.0f;
        this.f26586y = 1.0f;
        this.f26544V = 0;
        this.f26545W = 0.0f;
        this.f26546Y = 0.0f;
        this.f26547Z = 0.0f;
        this.f26549a0 = 0.0f;
        this.f26550b0 = 0.0f;
        this.f26552c0 = 0.0f;
        this.f26553d0 = 0.0f;
        this.f26554e0 = 0.0f;
        this.f26556f0 = 0.0f;
        this.f26558g0 = 0.0f;
        this.f26560h0 = 0.0f;
        this.f26562i0 = 0.0f;
        this.f26564j0 = 0.0f;
        this.f26566k0 = 0.0f;
        this.f26568l0 = 0.0f;
        this.f26570m0 = 0.0f;
        this.f26572n0 = 0.0f;
        this.f26574o0 = 0.0f;
        this.f26576p0 = 0.0f;
        this.f26578q0 = 0.0f;
        this.f26580r0 = 0.0f;
        this.f26548a = parcel.readInt();
        this.b = parcel.readString();
        this.f26551c = parcel.readString();
        int i10 = parcel.readInt();
        this.d = i10;
        if (i10 > 0) {
            int i11 = parcel.readInt();
            if (i11 > 0) {
                int[] iArr = new int[i11];
                this.e = iArr;
                parcel.readIntArray(iArr);
            }
            int i12 = parcel.readInt();
            if (i12 > 0) {
                int[] iArr2 = new int[i12];
                this.f26555f = iArr2;
                parcel.readIntArray(iArr2);
            }
            int i13 = parcel.readInt();
            if (i13 > 0) {
                float[] fArr = new float[i13];
                this.f26557g = fArr;
                parcel.readFloatArray(fArr);
            }
            int i14 = parcel.readInt();
            this.f26559h = i14;
            if (i14 > 0) {
                int i15 = parcel.readInt();
                if (i15 > 0) {
                    int[] iArr3 = new int[i15];
                    this.f26561i = iArr3;
                    parcel.readIntArray(iArr3);
                }
                int i16 = parcel.readInt();
                if (i16 > 0) {
                    int[] iArr4 = new int[i16];
                    this.f26563j = iArr4;
                    parcel.readIntArray(iArr4);
                }
                int i17 = parcel.readInt();
                if (i17 > 0) {
                    float[] fArr2 = new float[i17];
                    this.f26565k = fArr2;
                    parcel.readFloatArray(fArr2);
                }
            }
        }
        int i18 = parcel.readInt();
        this.f26567l = i18;
        if (i18 > 0) {
            this.f26569m = parcel.readInt();
            this.f26571n = parcel.readInt();
            this.f26573o = parcel.readInt();
            this.f26575p = parcel.readInt();
            this.f26577q = parcel.readInt();
            int i19 = parcel.readInt();
            if (i19 > 0) {
                float[] fArr3 = new float[i19];
                this.f26579r = fArr3;
                parcel.readFloatArray(fArr3);
            } else {
                this.f26579r = null;
            }
        }
        int i20 = parcel.readInt();
        this.f26581s = i20;
        if (i20 > 0) {
            this.f26582t = parcel.readInt();
            this.f26583u = parcel.readFloat();
            this.f26584w = parcel.readFloat();
            this.f26585x = parcel.readFloat();
            this.f26586y = parcel.readFloat();
        }
        int i21 = parcel.readInt();
        this.f26544V = i21;
        if (i21 > 0) {
            this.f26545W = parcel.readFloat();
            this.f26546Y = parcel.readFloat();
            this.f26547Z = parcel.readFloat();
            this.f26549a0 = parcel.readFloat();
            this.f26550b0 = parcel.readFloat();
            this.f26552c0 = parcel.readFloat();
            this.f26553d0 = parcel.readFloat();
            this.f26554e0 = parcel.readFloat();
            this.f26556f0 = parcel.readFloat();
            this.f26558g0 = parcel.readFloat();
            this.f26560h0 = parcel.readFloat();
            this.f26562i0 = parcel.readFloat();
            this.f26564j0 = parcel.readFloat();
            this.f26566k0 = parcel.readFloat();
            this.f26568l0 = parcel.readFloat();
            this.f26570m0 = parcel.readFloat();
            this.f26572n0 = parcel.readFloat();
            this.f26574o0 = parcel.readFloat();
            this.f26576p0 = parcel.readFloat();
            this.f26578q0 = parcel.readFloat();
            this.f26580r0 = parcel.readFloat();
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        if (TextUtils.isEmpty(this.b)) {
            return "{no token name}@" + Integer.toHexString(hashCode());
        }
        if (TextUtils.isEmpty(this.f26551c)) {
            return this.b;
        }
        return this.b + "_" + this.f26551c;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int[] iArr;
        int[] iArr2;
        parcel.writeInt(this.f26548a);
        parcel.writeString(TextUtils.isEmpty(this.b) ? "" : this.b);
        parcel.writeString(TextUtils.isEmpty(this.f26551c) ? "" : this.f26551c);
        parcel.writeInt(this.d);
        if (this.d > 0) {
            int[] iArr3 = this.e;
            if (iArr3 == null || iArr3.length <= 0 || (iArr2 = this.f26555f) == null || iArr2.length <= 0) {
                parcel.writeInt(0);
                parcel.writeInt(0);
                parcel.writeInt(0);
            } else {
                parcel.writeInt(iArr3.length);
                parcel.writeIntArray(this.e);
                parcel.writeInt(this.f26555f.length);
                parcel.writeIntArray(this.f26555f);
                float[] fArr = this.f26557g;
                if (fArr != null) {
                    parcel.writeInt(fArr.length);
                    float[] fArr2 = this.f26557g;
                    if (fArr2.length > 0) {
                        parcel.writeFloatArray(fArr2);
                    }
                } else {
                    parcel.writeInt(0);
                }
            }
            parcel.writeInt(this.f26559h);
            if (this.f26559h > 0) {
                int[] iArr4 = this.f26561i;
                if (iArr4 == null || iArr4.length <= 0 || (iArr = this.f26563j) == null || iArr.length <= 0) {
                    parcel.writeInt(0);
                    parcel.writeInt(0);
                    parcel.writeInt(0);
                } else {
                    parcel.writeInt(iArr4.length);
                    parcel.writeIntArray(this.f26561i);
                    parcel.writeInt(this.f26563j.length);
                    parcel.writeIntArray(this.f26563j);
                    float[] fArr3 = this.f26565k;
                    if (fArr3 != null) {
                        parcel.writeInt(fArr3.length);
                        float[] fArr4 = this.f26565k;
                        if (fArr4.length > 0) {
                            parcel.writeFloatArray(fArr4);
                        }
                    } else {
                        parcel.writeInt(0);
                    }
                }
            }
        }
        parcel.writeInt(this.f26567l);
        if (this.f26567l > 0) {
            parcel.writeInt(this.f26569m);
            parcel.writeInt(this.f26571n);
            parcel.writeInt(this.f26573o);
            parcel.writeInt(this.f26575p);
            parcel.writeInt(this.f26577q);
            float[] fArr5 = this.f26579r;
            if (fArr5 != null) {
                parcel.writeInt(fArr5.length);
                if (fArr5.length > 0) {
                    parcel.writeFloatArray(fArr5);
                }
            } else {
                parcel.writeInt(0);
            }
        }
        parcel.writeInt(this.f26581s);
        if (this.f26581s > 0) {
            parcel.writeInt(this.f26582t);
            parcel.writeFloat(this.f26583u);
            parcel.writeFloat(this.f26584w);
            parcel.writeFloat(this.f26585x);
            parcel.writeFloat(this.f26586y);
        }
        int i11 = this.f26544V;
        parcel.writeInt(i11);
        if (i11 > 0) {
            parcel.writeFloat(this.f26545W);
            parcel.writeFloat(this.f26546Y);
            parcel.writeFloat(this.f26547Z);
            parcel.writeFloat(this.f26549a0);
            parcel.writeFloat(this.f26550b0);
            parcel.writeFloat(this.f26552c0);
            parcel.writeFloat(this.f26553d0);
            parcel.writeFloat(this.f26554e0);
            parcel.writeFloat(this.f26556f0);
            parcel.writeFloat(this.f26558g0);
            parcel.writeFloat(this.f26560h0);
            parcel.writeFloat(this.f26562i0);
            parcel.writeFloat(this.f26564j0);
            parcel.writeFloat(this.f26566k0);
            parcel.writeFloat(this.f26568l0);
            parcel.writeFloat(this.f26570m0);
            parcel.writeFloat(this.f26572n0);
            parcel.writeFloat(this.f26574o0);
            parcel.writeFloat(this.f26576p0);
            parcel.writeFloat(this.f26578q0);
            parcel.writeFloat(this.f26580r0);
        }
    }

    public MaterialToken(int i10) {
        this.d = 0;
        this.f26559h = 0;
        this.f26567l = 0;
        this.f26581s = 0;
        this.f26583u = 0.0f;
        this.f26584w = 0.0f;
        this.f26585x = 0.0f;
        this.f26586y = 1.0f;
        this.f26544V = 0;
        this.f26545W = 0.0f;
        this.f26546Y = 0.0f;
        this.f26547Z = 0.0f;
        this.f26549a0 = 0.0f;
        this.f26550b0 = 0.0f;
        this.f26552c0 = 0.0f;
        this.f26553d0 = 0.0f;
        this.f26554e0 = 0.0f;
        this.f26556f0 = 0.0f;
        this.f26558g0 = 0.0f;
        this.f26560h0 = 0.0f;
        this.f26562i0 = 0.0f;
        this.f26564j0 = 0.0f;
        this.f26566k0 = 0.0f;
        this.f26568l0 = 0.0f;
        this.f26570m0 = 0.0f;
        this.f26572n0 = 0.0f;
        this.f26574o0 = 0.0f;
        this.f26576p0 = 0.0f;
        this.f26578q0 = 0.0f;
        this.f26580r0 = 0.0f;
        this.f26548a = i10;
    }
}
