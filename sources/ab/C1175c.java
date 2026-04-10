package ab;

import android.net.Uri;
import android.view.KeyEvent;
import android.widget.LinearLayout;
import com.xiaomi.camera.mode.doc.ui.privacywatermark.WatermarkEditActivity;
import io.reactivex.functions.Function;

/* JADX INFO: renamed from: ab.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class C1175c implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10837a;
    public final /* synthetic */ KeyEvent.Callback b;

    public /* synthetic */ C1175c(KeyEvent.Callback callback, int i10) {
        this.f10837a = i10;
        this.b = callback;
    }

    @Override // io.reactivex.functions.Function
    public final Object apply(Object obj) {
        KeyEvent.Callback callback = this.b;
        switch (this.f10837a) {
            case 0:
                return ((WatermarkEditActivity) callback).f18507g.getText().toString().trim();
            default:
                Uri uri = Cb.a.f1708a;
                return Boolean.valueOf(Cb.a.a(((LinearLayout) callback).getContext(), (String) obj));
        }
    }
}
