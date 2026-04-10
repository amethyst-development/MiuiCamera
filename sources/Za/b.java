package Za;

import android.graphics.Rect;
import android.util.Size;
import androidx.annotation.NonNull;
import com.xiaomi.camera.mode.doc.ui.fragments.FragmentDocPreview;
import f0.u0;
import s0.C3290b;

/* JADX INFO: loaded from: classes5.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Size f10549a;
    public final /* synthetic */ FragmentDocPreview b;

    /* JADX DEBUG: Incorrect args count in method signature: ()V */
    public b(FragmentDocPreview fragmentDocPreview, Size size) {
        this.b = fragmentDocPreview;
        this.f10549a = size;
    }

    @NonNull
    public final Rect a() {
        return C3290b.p(((u0) Z.a.i().v(u0.class)).b());
    }
}
