package ba;

import android.graphics.Rect;
import com.android.camera.module.C1557u;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes4.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C1557u f11473a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f11474c;
    public final Rect d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public f(C1557u deviceOrientationProvider, int i10, boolean z4, Rect displayRect) {
        l.f(deviceOrientationProvider, "deviceOrientationProvider");
        l.f(displayRect, "displayRect");
        this.f11473a = deviceOrientationProvider;
        this.b = i10;
        this.f11474c = z4;
        this.d = displayRect;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public f(f params) {
        this(params.f11473a, params.b, params.f11474c, params.d);
        l.f(params, "params");
    }
}
