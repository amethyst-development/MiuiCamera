package V1;

import android.content.Context;
import android.view.View;
import android.widget.RelativeLayout;
import com.android.camera.jacoco.JacocoIgnore;

/* JADX INFO: renamed from: V1.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C1051b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8922a;
    public androidx.constraintlayout.core.state.a b = null;

    /* JADX INFO: renamed from: V1.b$a */
    public static class a<T extends a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f8923a = 1;
        public int b;
    }

    public C1051b(a aVar) {
        this.f8922a = aVar.f8923a;
    }

    public RelativeLayout.LayoutParams a(Context context, int i10, boolean z4) {
        return new RelativeLayout.LayoutParams(-1, -1);
    }

    @JacocoIgnore(ignore = false, key = "isFoldingPhone", type = 0)
    public float b(Context context) {
        return 0.0f;
    }

    public void c(int i10, boolean z4, View view) {
        view.setLayoutParams(a(view.getContext(), i10, z4));
    }
}
