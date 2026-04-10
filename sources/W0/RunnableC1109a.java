package W0;

import android.content.Context;
import com.xiaomi.gl.MIGL;
import com.xiaomi.utils.OpenGl3dUtils;

/* JADX INFO: renamed from: W0.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC1109a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f9471a;
    public final /* synthetic */ C1110b b;

    /* JADX DEBUG: Incorrect args count in method signature: ()V */
    public RunnableC1109a(C1110b c1110b, Context context) {
        this.b = c1110b;
        this.f9471a = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C1110b c1110b = this.b;
        MIGL.glDeleteTexture(c1110b.f9479p, "ColorLookupFilter");
        c1110b.f9479p = OpenGl3dUtils.c(this.f9471a, c1110b.f9476m, false, c1110b.f9473j, c1110b.f9472i);
    }
}
