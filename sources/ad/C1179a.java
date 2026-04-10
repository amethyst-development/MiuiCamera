package ad;

import com.faceunity.core.entity.FUBundleData;
import java.util.ArrayList;
import kotlin.jvm.internal.l;

/* JADX INFO: renamed from: ad.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C1179a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList<FUBundleData> f10842a;
    public final String b;

    public C1179a(ArrayList<FUBundleData> avatarItem, String str) {
        l.f(avatarItem, "avatarItem");
        this.f10842a = avatarItem;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1179a)) {
            return false;
        }
        C1179a c1179a = (C1179a) obj;
        return l.a(this.f10842a, c1179a.f10842a) && l.a(this.b, c1179a.b);
    }

    public final int hashCode() {
        int iHashCode = this.f10842a.hashCode() * 31;
        String str = this.b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "KeyEditSaveBean(avatarItem=" + this.f10842a + ", editCount=" + this.b + ")";
    }
}
