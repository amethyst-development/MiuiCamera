package q;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.Nullable;
import java.util.HashMap;
import m.m;
import y.C3648c;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    public static final Object d = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f27592a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f27593c;

    public b(Drawable.Callback callback, String str, HashMap map) {
        this.b = str;
        if (!TextUtils.isEmpty(str) && str.charAt(str.length() - 1) != '/') {
            this.b = str.concat("/");
        }
        if (callback instanceof View) {
            this.f27592a = ((View) callback).getContext();
            this.f27593c = map;
        } else {
            C3648c.b("LottieDrawable must be inside of a view for images to work.");
            this.f27593c = new HashMap();
            this.f27592a = null;
        }
    }

    public final void a(@Nullable Bitmap bitmap, String str) {
        synchronized (d) {
            ((m) this.f27593c.get(str)).d = bitmap;
        }
    }
}
