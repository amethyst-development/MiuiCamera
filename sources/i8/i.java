package i8;

import android.util.Log;
import j8.C2805a;
import java.io.IOException;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f22714a;
    public final C2805a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Ue.a f22715c;

    public i(Ue.a aVar) {
        HashMap map = new HashMap();
        this.f22714a = map;
        C2805a c2805a = new C2805a();
        c2805a.f23021a = null;
        this.b = c2805a;
        this.f22715c = aVar;
        map.put(l.class, new l());
        map.put(e.class, new e());
        map.put(C2762a.class, new C2762a());
        map.put(j.class, new j());
        map.put(d.class, new d());
    }

    public final void a(Class<? extends b> cls, byte[] bArr) {
        try {
            b bVar = (b) this.f22714a.get(cls);
            if (bArr != null && bArr.length > bVar.a()) {
                byte[] bArrC = bVar.c();
                int length = bArrC != null ? bArrC.length : 0;
                Ue.a aVar = this.f22715c;
                int length2 = 2 + bArr.length + length;
                if (length2 >= 65535) {
                    aVar.e(length2);
                    throw new IOException("ExifInterface Total Length Overrun Max Size");
                }
                aVar.getClass();
            }
            bVar.h(bArr);
        } catch (IOException e) {
            Log.e("IdentifierInfo", "put " + cls + " error", e);
        }
    }
}
