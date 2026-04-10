package miuix.recyclerview.card.base;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes6.dex */
public abstract class BaseDecoration extends RecyclerView.ItemDecoration {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f26424c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f26423a = new Paint(1);
    public final Path b = new Path();
    public int d = 0;
    public int e = 0;

    public abstract void a(@NonNull Canvas canvas, @NonNull RecyclerView recyclerView, RecyclerView.Adapter adapter);

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void onDraw(@NonNull Canvas canvas, @NonNull RecyclerView recyclerView, @NonNull RecyclerView.State state) {
        super.onDraw(canvas, recyclerView, state);
        a(canvas, recyclerView, recyclerView.getAdapter());
    }
}
