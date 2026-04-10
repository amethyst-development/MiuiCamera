package r;

import A3.H2;
import androidx.annotation.ColorInt;
import androidx.annotation.RestrictTo;

/* JADX INFO: renamed from: r.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public final class C3200b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f27779a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f27780c;
    public final a d;
    public final int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f27781f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f27782g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @ColorInt
    public final int f27783h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @ColorInt
    public final int f27784i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f27785j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f27786k;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: r.b$a */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f27787a;
        public static final /* synthetic */ a[] b;

        /* JADX INFO: Fake field, exist only in values array */
        a EF0;

        static {
            a aVar = new a("LEFT_ALIGN", 0);
            a aVar2 = new a("RIGHT_ALIGN", 1);
            a aVar3 = new a("CENTER", 2);
            f27787a = aVar3;
            b = new a[]{aVar, aVar2, aVar3};
        }

        public a() {
            throw null;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) b.clone();
        }
    }

    public C3200b(String str, String str2, float f10, a aVar, int i10, float f11, float f12, @ColorInt int i11, @ColorInt int i12, float f13, boolean z4) {
        this.f27779a = str;
        this.b = str2;
        this.f27780c = f10;
        this.d = aVar;
        this.e = i10;
        this.f27781f = f11;
        this.f27782g = f12;
        this.f27783h = i11;
        this.f27784i = i12;
        this.f27785j = f13;
        this.f27786k = z4;
    }

    public final int hashCode() {
        int iOrdinal = ((this.d.ordinal() + (((int) (H2.b(this.f27779a.hashCode() * 31, 31, this.b) + this.f27780c)) * 31)) * 31) + this.e;
        long jFloatToRawIntBits = Float.floatToRawIntBits(this.f27781f);
        return (((iOrdinal * 31) + ((int) (jFloatToRawIntBits ^ (jFloatToRawIntBits >>> 32)))) * 31) + this.f27783h;
    }
}
