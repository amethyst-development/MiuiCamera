package J;

import android.graphics.Rect;
import android.util.Size;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.android.camera.R;
import java.text.SimpleDateFormat;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class d extends n {
    @Override // J.e
    public final void a(H.m mVar) {
        ((TextView) this.f3848a.findViewById(R.id.extend_year)).setText(new SimpleDateFormat("'—\u3000'yyyy'\u3000—'", Locale.ENGLISH).format(Long.valueOf(System.currentTimeMillis())));
    }

    @Override // J.n, J.e
    public final void c(float f10, int i10, H.m mVar, Rect rect) {
        View view = this.f3848a;
        this.d = new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        l(((FrameLayout.LayoutParams) view.getLayoutParams()).gravity, rect, new Size(this.d.width(), this.d.height()));
    }

    @Override // J.e
    public final int d() {
        return R.id.extend_time_watermark_3;
    }

    @Override // J.e
    public final int getId() {
        return R.id.extend_time_3;
    }

    @Override // J.n
    public final void l(int i10, Rect rect, Size size) {
        this.d.bottom = rect.height() - this.f3848a.getResources().getDimensionPixelSize(R.dimen.btx);
        Rect rect2 = this.d;
        rect2.top = rect2.bottom - size.getHeight();
        this.d.left = Math.round((rect.width() - size.getWidth()) / 2.0f);
        Rect rect3 = this.d;
        rect3.right = size.getWidth() + rect3.left;
    }
}
