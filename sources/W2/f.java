package W2;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.view.LifecycleOwner;
import com.android.camera.R;

/* JADX INFO: loaded from: classes2.dex */
public abstract class f<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LifecycleOwner f9793a;
    public final View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ViewGroup f9794c;
    public final TextView d;
    public final ImageView e;

    public f(Context context, LifecycleOwner lifecycleOwner, ViewGroup viewGroup, int i10, int i11, boolean z4) {
        this.f9793a = lifecycleOwner;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.egk, (ViewGroup) null);
        this.d = (TextView) viewInflate.findViewById(R.id.text_edit_dialog_navigation_button);
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.text_edit_dialog_navigation_icon_iv);
        this.e = imageView;
        imageView.setBackground(context.getResources().getDrawable(i11));
        this.d.setText(context.getString(i10));
        this.b = viewInflate;
        this.f9794c = a(context, viewGroup);
    }

    public abstract ViewGroup a(Context context, ViewGroup viewGroup);

    public abstract void b(E e);

    public void c() {
    }

    public void d(boolean z4) {
        this.d.setSelected(z4);
        this.e.setSelected(z4);
    }
}
