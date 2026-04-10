package com.xiaomi.microfilm.milive;

import android.graphics.SurfaceTexture;
import com.xiaomi.microfilm.milive.FragmentLiveReview;
import d0.k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p4.C3134a;

/* JADX INFO: loaded from: classes6.dex */
public interface b {

    public interface a {
        void a();

        void b(String str);

        void c();

        default void d() {
        }

        void e(SurfaceTexture surfaceTexture);

        void f();

        void g(int i10, int i11, int i12, int i13, ArrayList arrayList, String str, int i14, SurfaceTexture surfaceTexture);

        void h(C3134a c3134a);

        void i(FragmentLiveReview.b bVar);

        void j();

        default void k() {
        }

        default void release() {
        }
    }

    /* JADX INFO: renamed from: com.xiaomi.microfilm.milive.b$b, reason: collision with other inner class name */
    public interface InterfaceC0272b {
        void a1(int i10);
    }

    public interface c {
    }

    static long a(List<k> list) {
        long duration = 0;
        if (list != null && !list.isEmpty()) {
            Iterator<k> it = list.iterator();
            while (it.hasNext()) {
                duration += it.next().getDuration();
            }
        }
        return duration;
    }
}
