package ba;

import java.util.Comparator;
import sf.InterfaceC3338j;

/* JADX INFO: loaded from: classes4.dex */
public final class e implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11472a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.android.camera.module.Camera2Module.lambda$updateDecodePreview$37(ba.d, android.media.Image, P5.a, int):boolean, vf.f.c.invoke():java.util.ArrayList<sf.j>] */
    public /* synthetic */ e(int i10) {
        this.f11472a = i10;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f11472a) {
            case 0:
                return Ti.b.c(Integer.valueOf(((AbstractC1364a) obj2).d()), Integer.valueOf(((AbstractC1364a) obj).d()));
            default:
                return Ti.b.c(((InterfaceC3338j) obj).getName(), ((InterfaceC3338j) obj2).getName());
        }
    }
}
