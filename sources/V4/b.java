package V4;

import Eg.V;
import Ib.f;
import Ib.g;
import android.text.TextUtils;
import androidx.exifinterface.media.ExifInterface;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements f<a> {
    @Override // Ib.f
    public final String a() {
        return "key_mi_live_video_segment";
    }

    @Override // Ib.f
    public final void b(Object obj, g params) {
        Object obj2;
        a aVar = (a) obj;
        l.f(params, "params");
        params.a(V.p(String.valueOf(aVar.f8961a)), "attr_mi_live_quality");
        params.a(aVar.b ? "front" : "back", "attr_mi_live_facing");
        params.a(String.valueOf(aVar.f8962c), "attr_mi_live_segment_count");
        String str = aVar.d;
        if (TextUtils.isEmpty(str)) {
            str = "none";
        }
        params.a(str, "attr_mi_live_music_name");
        params.a((aVar.e / ((long) 1000)) + ExifInterface.LATITUDE_SOUTH, "attr_mi_live_time");
        params.a(aVar.f8963f, "attr_mi_live_filter_name");
        params.a(aVar.f8964g, "attr_value_filter");
        int i10 = aVar.f8965h;
        if (i10 == 0) {
            obj2 = "Super slow";
        } else if (i10 != 1) {
            obj2 = "Regular";
            if (i10 != 2) {
                if (i10 == 3) {
                    obj2 = "Fast";
                } else if (i10 == 4) {
                    obj2 = "Super fast";
                }
            }
        } else {
            obj2 = "Slow";
        }
        params.a(obj2, "attr_mi_live_speed");
        params.a(V.c(aVar.f8966i), "attr_mi_live_beauty_on");
    }

    @Override // Ib.f
    public final Class<a> c() {
        return a.class;
    }
}
