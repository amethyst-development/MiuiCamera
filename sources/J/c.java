package J;

import android.graphics.Rect;
import android.graphics.Typeface;
import android.util.Size;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.android.camera.R;
import java.text.SimpleDateFormat;
import java.util.Locale;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes.dex */
public final class c extends n {
    @Override // J.e
    public final void a(H.m mVar) {
        Locale locale = Locale.ENGLISH;
        String[] strArrSplit = new SimpleDateFormat("dd-MMM", locale).format(Long.valueOf(System.currentTimeMillis())).split("-");
        View view = this.f3848a;
        TextView textView = (TextView) view.findViewById(R.id.extend_day);
        TextView textView2 = (TextView) view.findViewById(R.id.extend_week);
        if (C3594c.f29867m) {
            Typeface typefaceCreate = Typeface.create("sans-serif-light", 1);
            textView.setTextSize(0, view.getResources().getDimension(R.dimen.bto) * 0.85f);
            textView.setTypeface(typefaceCreate);
        } else {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.w();
        }
        textView.setText(strArrSplit[0]);
        textView2.setText(strArrSplit[1].toUpperCase(locale));
    }

    @Override // J.n, J.e
    public final void c(float f10, int i10, H.m mVar, Rect rect) {
        View view = this.f3848a;
        this.d = new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        l(((FrameLayout.LayoutParams) view.getLayoutParams()).gravity, rect, new Size(this.d.width(), this.d.height()));
    }

    @Override // J.e
    public final int d() {
        return R.id.extend_time_watermark_2;
    }

    @Override // J.n, J.e
    public final void f(H.m mVar) {
        this.f3848a.setContentDescription(new SimpleDateFormat("MM-dd", Locale.getDefault()).format(Long.valueOf(System.currentTimeMillis())));
    }

    @Override // J.e
    public final int getId() {
        return R.id.extend_time_2;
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
