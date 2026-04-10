package C3;

import V3.b1;
import V3.s1;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Parcelable;
import com.xiaomi.microfilm.vlogpro.mode.VlogProModule;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class D implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1319a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f1320c;
    public final /* synthetic */ Parcelable d;

    public /* synthetic */ D(Object obj, Object obj2, Parcelable parcelable, int i10) {
        this.f1319a = i10;
        this.b = obj;
        this.f1320c = obj2;
        this.d = parcelable;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f1319a) {
            case 0:
                ((b1) obj).i6((P5.J[]) this.b, (Rect) this.f1320c, (Rect) this.d);
                break;
            default:
                ((VlogProModule) this.b).lambda$onNewUriArrived$8((String) this.f1320c, (Uri) this.d, (s1) obj);
                break;
        }
    }
}
