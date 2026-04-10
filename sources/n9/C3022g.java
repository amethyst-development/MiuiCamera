package n9;

import java.util.Comparator;

/* JADX INFO: renamed from: n9.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3022g<T> implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.xiaomi.cam.watermark.a f26711a;

    public C3022g(com.xiaomi.cam.watermark.a aVar) {
        this.f26711a = aVar;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r1v2, resolved type: B */
    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r2v2, resolved type: B */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Comparator
    public final int compare(T t10, T t11) {
        int iIntValue = ((Number) ((We.j) t10).b).intValue();
        com.xiaomi.cam.watermark.a aVar = this.f26711a;
        return Ti.b.c(Float.valueOf(com.xiaomi.cam.watermark.a.a(aVar, iIntValue)), Float.valueOf(com.xiaomi.cam.watermark.a.a(aVar, ((Number) ((We.j) t11).b).intValue())));
    }
}
