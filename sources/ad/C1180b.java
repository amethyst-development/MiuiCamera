package ad;

import Cg.p;
import Ib.f;
import Ib.g;
import com.faceunity.core.entity.FUBundleData;
import java.io.File;
import java.util.Iterator;
import kotlin.jvm.internal.l;

/* JADX INFO: renamed from: ad.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C1180b implements f<C1179a> {
    @Override // Ib.f
    public final String a() {
        return "key_mimoji_edit_save";
    }

    @Override // Ib.f
    public final void b(Object obj, g params) {
        C1179a c1179a = (C1179a) obj;
        l.f(params, "params");
        Iterator<FUBundleData> it = c1179a.f10842a.iterator();
        l.e(it, "iterator(...)");
        while (it.hasNext()) {
            FUBundleData next = it.next();
            l.e(next, "next(...)");
            FUBundleData fUBundleData = next;
            String path = fUBundleData.getPath();
            String separator = File.separator;
            l.e(separator, "separator");
            String strSubstring = path.substring(p.Z(6, path, separator));
            l.e(strSubstring, "substring(...)");
            params.a(strSubstring, "attr_" + fUBundleData.getName());
        }
        params.a("person", "attr_mimoji_type");
        params.a(c1179a.b, "attr_mimoji_edit_count");
    }

    @Override // Ib.f
    public final Class<C1179a> c() {
        return C1179a.class;
    }
}
