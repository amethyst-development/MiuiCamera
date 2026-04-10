package s2;

import android.widget.TextView;
import com.android.camera.fragment.music.FragmentLiveMusicLocal;

/* JADX INFO: loaded from: classes2.dex */
public final class e implements miuix.appcompat.app.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FragmentLiveMusicLocal f28129a;

    public e(FragmentLiveMusicLocal fragmentLiveMusicLocal) {
        this.f28129a = fragmentLiveMusicLocal;
    }

    @Override // miuix.appcompat.app.e
    public final void a(int i10) {
        TextView textView = this.f28129a.f14493r;
        if (textView == null) {
            return;
        }
        if (i10 == 0) {
            textView.setGravity(17);
        } else if (i10 == 1) {
            textView.setGravity(8388627);
        }
    }
}
