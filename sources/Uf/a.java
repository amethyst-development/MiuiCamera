package Uf;

import Xe.F;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final EnumC0112a f8794a;
    public final Zf.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String[] f8795c;
    public final String[] d;
    public final String[] e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f8796f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f8797g;

    /* JADX INFO: renamed from: Uf.a$a, reason: collision with other inner class name */
    public enum EnumC0112a {
        UNKNOWN(0),
        CLASS(1),
        FILE_FACADE(2),
        SYNTHETIC_CLASS(3),
        MULTIFILE_CLASS(4),
        MULTIFILE_CLASS_PART(5);

        public static final LinkedHashMap b;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f8803a;

        static {
            EnumC0112a[] enumC0112aArrValues = values();
            int iH = F.H(enumC0112aArrValues.length);
            LinkedHashMap linkedHashMap = new LinkedHashMap(iH < 16 ? 16 : iH);
            for (EnumC0112a enumC0112a : enumC0112aArrValues) {
                linkedHashMap.put(Integer.valueOf(enumC0112a.f8803a), enumC0112a);
            }
            b = linkedHashMap;
        }

        EnumC0112a(int i10) {
            this.f8803a = i10;
        }
    }

    public a(EnumC0112a kind, Zf.e eVar, String[] strArr, String[] strArr2, String[] strArr3, String str, int i10) {
        l.f(kind, "kind");
        this.f8794a = kind;
        this.b = eVar;
        this.f8795c = strArr;
        this.d = strArr2;
        this.e = strArr3;
        this.f8796f = str;
        this.f8797g = i10;
    }

    public final String toString() {
        return this.f8794a + " version=" + this.b;
    }
}
