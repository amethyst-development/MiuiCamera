package t;

import A.Q;
import android.graphics.PointF;
import java.util.ArrayList;
import java.util.List;
import r.C3199a;

/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f28419a;
    public PointF b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f28420c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public m(PointF pointF, boolean z4, List<C3199a> list) {
        this.b = pointF;
        this.f28420c = z4;
        this.f28419a = new ArrayList(list);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ShapeData{numCurves=");
        sb2.append(this.f28419a.size());
        sb2.append("closed=");
        return Q.g(sb2, this.f28420c, '}');
    }

    public m() {
        this.f28419a = new ArrayList();
    }
}
