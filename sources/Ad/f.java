package Ad;

import com.faceunity.core.entity.FUAnimationBundleData;
import com.faceunity.core.entity.FUBundleData;
import com.faceunity.core.entity.FUCoordinate3DData;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes6.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f910a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final FUAnimationBundleData f911c;
    public final String d;
    public FUCoordinate3DData e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Float f912f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public FUAnimationBundleData f913g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public FUBundleData f914h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f915i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f916j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f917k;

    public f(int i10, int i11, FUAnimationBundleData animationBundle, String path) {
        l.f(animationBundle, "animationBundle");
        l.f(path, "path");
        this.f910a = i10;
        this.b = i11;
        this.f911c = animationBundle;
        this.d = path;
        this.f915i = 40;
    }
}
