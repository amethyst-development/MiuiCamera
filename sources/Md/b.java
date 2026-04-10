package Md;

import androidx.annotation.Nullable;
import com.faceunity.toolbox.utils.FUDecimalUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f5256a;
    public String b;
    public int[] d;
    public int[] e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ArrayList f5260h;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5257c = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public HashMap f5258f = new HashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public HashMap f5259g = new HashMap();

    public b(String str) {
        this.f5256a = str;
    }

    /* JADX DEBUG: Method merged with bridge method: clone()Ljava/lang/Object; */
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final b clone() {
        String str = this.b;
        int i10 = this.f5257c;
        b bVar = new b();
        bVar.f5257c = -1;
        bVar.f5258f = new HashMap();
        bVar.f5259g = new HashMap();
        bVar.f5256a = this.f5256a;
        bVar.b = str;
        bVar.f5257c = i10;
        int[] iArr = this.d;
        if (iArr != null) {
            bVar.d = FUDecimalUtils.copyArray(iArr);
        }
        int[] iArr2 = this.e;
        if (iArr2 != null) {
            bVar.e = FUDecimalUtils.copyArray(iArr2);
        }
        for (Map.Entry entry : this.f5258f.entrySet()) {
            bVar.f5258f.put((String) entry.getKey(), (String) entry.getValue());
        }
        for (Map.Entry entry2 : this.f5259g.entrySet()) {
            bVar.f5259g.put((String) entry2.getKey(), ((b) entry2.getValue()).clone());
        }
        if (this.f5260h != null) {
            bVar.f5260h = new ArrayList(this.f5260h);
        }
        return bVar;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        return this.f5256a.equals(((b) obj).f5256a);
    }
}
