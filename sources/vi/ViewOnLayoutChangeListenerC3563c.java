package vi;

import android.view.View;
import android.widget.TextView;
import androidx.core.view.GravityCompat;

/* JADX INFO: renamed from: vi.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class ViewOnLayoutChangeListenerC3563c implements View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TextView f29627a;

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        TextView textView = this.f29627a;
        textView.setGravity(textView.getLineCount() > 1 ? GravityCompat.START : 17);
    }
}
