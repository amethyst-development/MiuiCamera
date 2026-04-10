package s5;

import android.app.Activity;
import android.view.ViewConfiguration;
import com.android.camera.ui.w0;

/* JADX INFO: loaded from: classes2.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w0.d f28262a;
    public float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f28263c;
    public float d;
    public float e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f28264f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f28265g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f28266h;

    public static class a {
    }

    public c(Activity activity, w0.d dVar) {
        this.f28262a = dVar;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(activity);
        this.f28266h = viewConfiguration.getScaledTouchSlop() * 2;
        viewConfiguration.getScaledMinimumScalingSpan();
    }
}
