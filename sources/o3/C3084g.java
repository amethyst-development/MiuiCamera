package o3;

import com.android.camera.jacoco.JacocoForceIgnore;
import java.util.Objects;

/* JADX INFO: renamed from: o3.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@JacocoForceIgnore
public final class C3084g extends C3081d implements Cloneable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public q f27071i;

    /* JADX DEBUG: Method merged with bridge method: clone()Ljava/lang/Object; */
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final C3084g clone() {
        try {
            C3084g c3084g = (C3084g) super.clone();
            c3084g.f27071i = this.f27071i.mo48clone();
            return c3084g;
        } catch (CloneNotSupportedException unused) {
            throw new AssertionError();
        }
    }

    @Override // o3.C3081d
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C3084g.class == obj.getClass() && super.equals(obj)) {
            return Objects.equals(this.f27071i, ((C3084g) obj).f27071i);
        }
        return false;
    }

    @Override // o3.C3081d
    public final int hashCode() {
        int iHashCode = super.hashCode() * 961;
        q qVar = this.f27071i;
        return iHashCode + (qVar != null ? qVar.hashCode() : 0);
    }

    @Override // o3.C3081d
    public final String toString() {
        return "Dynamic opt{t=false, d=" + this.f27071i + "} " + super.toString();
    }
}
