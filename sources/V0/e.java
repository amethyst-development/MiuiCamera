package V0;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.hardware.HardwareBuffer;
import android.util.Size;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f8874a;
    public final f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public HardwareBuffer f8875c;
    public final boolean d;
    public Oe.b e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Size f8876f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Size f8877g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Size f8878h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f8879i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f8880j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f8881k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f8882l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ArrayList<Bitmap> f8883m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Rect f8884n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final ArrayList<String> f8885o;

    public e(f fVar, b bVar, HardwareBuffer hardwareBuffer, boolean z4, Size size, Size size2, int i10, int i11, int i12, int i13, ArrayList arrayList, Rect rect, ArrayList arrayList2) {
        this.b = fVar;
        this.f8875c = hardwareBuffer;
        this.d = z4;
        this.f8876f = size;
        this.f8877g = size2;
        if (this.f8878h == null) {
            this.f8878h = size2;
        }
        this.f8874a = bVar;
        this.f8879i = i10;
        this.f8880j = i11;
        this.f8881k = i12;
        this.b = fVar;
        this.f8882l = i13;
        this.f8883m = arrayList;
        this.f8884n = rect;
        this.f8885o = arrayList2;
    }

    public final boolean a() {
        Size size = this.f8878h;
        return size != null && size.getWidth() == this.f8878h.getHeight();
    }
}
