package U1;

import android.content.Context;
import android.util.SparseArray;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.android.camera.R;
import com.android.camera.fragment.modeselector.menu.FragmentBottomMenuBase;
import com.android.camera.jacoco.JacocoForceIgnore;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f8731a;
    public TextView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public LinearLayout f8732c;
    public FragmentBottomMenuBase.a d;

    public void a() {
        TextView textView = this.b;
        if (textView != null) {
            textView.setContentDescription(((Object) this.b.getText()) + ", " + this.b.getResources().getString(R.string.eu1));
        }
    }

    public SparseArray<TextView> b() {
        return null;
    }

    @JacocoForceIgnore
    public void c(Context context, LinearLayout linearLayout, FragmentBottomMenuBase.a aVar) {
        this.f8731a = context;
        this.f8732c = linearLayout;
        if (aVar == null) {
            this.d = new Fc.b(this, 2);
        } else {
            this.d = aVar;
        }
    }

    public void d(int i10) {
    }

    public abstract void e();
}
