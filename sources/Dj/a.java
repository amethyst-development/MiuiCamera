package Dj;

import android.os.HidlSupport;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2086a = 0;
    public int b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2087c = 0;
    public int d = 0;
    public long e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f2088f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f2089g = new String();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList<d> f2090h = new ArrayList<>();

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || obj.getClass() != a.class) {
            return false;
        }
        a aVar = (a) obj;
        return this.f2086a == aVar.f2086a && this.b == aVar.b && this.f2087c == aVar.f2087c && this.d == aVar.d && this.e == aVar.e && this.f2088f == aVar.f2088f && HidlSupport.deepEquals(this.f2089g, aVar.f2089g) && HidlSupport.deepEquals(this.f2090h, aVar.f2090h);
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(HidlSupport.deepHashCode(Integer.valueOf(this.f2086a))), Integer.valueOf(HidlSupport.deepHashCode(Integer.valueOf(this.b))), Integer.valueOf(HidlSupport.deepHashCode(Integer.valueOf(this.f2087c))), Integer.valueOf(HidlSupport.deepHashCode(Integer.valueOf(this.d))), Integer.valueOf(HidlSupport.deepHashCode(Long.valueOf(this.e))), Integer.valueOf(HidlSupport.deepHashCode(Boolean.valueOf(this.f2088f))), Integer.valueOf(HidlSupport.deepHashCode(this.f2089g)), Integer.valueOf(HidlSupport.deepHashCode(this.f2090h)));
    }

    public final String toString() {
        return "{.cameraId = " + this.f2086a + ", .type = " + this.b + ", .frameNumber = " + this.f2087c + ", .sessionId = " + this.d + ", .timeStampUs = " + this.e + ", .isParallelCamera = " + this.f2088f + ", .metadata = " + this.f2089g + ", .images = " + this.f2090h + "}";
    }
}
