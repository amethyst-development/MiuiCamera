package b2;

import V3.N0;
import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import com.android.camera.fragment.manually.adapter.ManuallyConfigAdapter;
import com.android.camera.module.VideoBase;
import com.android.camera2.compat.theme.custom.mm.top.IStrikethrough;
import com.android.camera2.compat.theme.custom.mm.top.StrikethroughDrawable;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class f implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11343a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f11344c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ f(int i10, Intent intent) {
        this.f11343a = 1;
        this.b = i10;
        this.f11344c = intent;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f11343a) {
            case 0:
                ((N0) obj).updateData();
                ManuallyConfigAdapter manuallyConfigAdapter = (ManuallyConfigAdapter) this.f11344c;
                manuallyConfigAdapter.d = this.b;
                manuallyConfigAdapter.notifyDataSetChanged();
                break;
            case 1:
                VideoBase.lambda$doReturnToCaller$14(this.b, (Intent) this.f11344c, (FragmentActivity) obj);
                break;
            default:
                ((StrikethroughDrawable) obj).showStrikethrough((IStrikethrough.IStrikethroughCallable) this.f11344c, this.b);
                break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ f(Object obj, int i10, int i11) {
        this.f11343a = i11;
        this.f11344c = obj;
        this.b = i10;
    }
}
