package q;

import android.content.res.AssetManager;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.HashMap;
import r.C3207i;
import y.C3648c;

/* JADX INFO: renamed from: q.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3169a {
    public final AssetManager d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3207i<String> f27590a = new C3207i<>();
    public final HashMap b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f27591c = new HashMap();
    public final String e = ".ttf";

    public C3169a(Drawable.Callback callback) {
        if (callback instanceof View) {
            this.d = ((View) callback).getContext().getAssets();
        } else {
            C3648c.b("LottieDrawable must be inside of a view for images to work.");
            this.d = null;
        }
    }
}
