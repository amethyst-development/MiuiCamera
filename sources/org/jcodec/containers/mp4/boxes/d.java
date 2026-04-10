package org.jcodec.containers.mp4.boxes;

import java.util.HashMap;
import oj.f;
import org.jcodec.containers.mp4.boxes.Box;

/* JADX INFO: loaded from: classes7.dex */
public final class d implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final A5.a f27326a;

    public d(A5.a aVar) {
        this.f27326a = aVar;
    }

    @Override // oj.f
    public final Box a(b bVar) {
        Class cls = (Class) ((HashMap) this.f27326a.b).get(bVar.f27322a);
        return cls == null ? new Box.LeafBox(bVar) : (Box) sj.a.c(cls, new Object[]{bVar});
    }
}
