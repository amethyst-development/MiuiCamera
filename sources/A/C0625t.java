package A;

import android.net.Uri;
import com.android.camera.ActivityBase;
import java.util.function.Consumer;

/* JADX INFO: renamed from: A.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0625t implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f398a;
    public final /* synthetic */ Uri b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f399c;
    public final /* synthetic */ String d;
    public final /* synthetic */ boolean e;

    public /* synthetic */ C0625t(int i10, Uri uri, String str, boolean z4, boolean z7) {
        this.f398a = i10;
        this.b = uri;
        this.f399c = z4;
        this.d = str;
        this.e = z7;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera.features.mode.capture.CaptureModule.Fi(android.net.Uri, boolean, java.lang.String, boolean, V3.U):void */
    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        boolean z4 = this.e;
        Uri uri = this.b;
        String str = this.d;
        boolean z7 = this.f399c;
        switch (this.f398a) {
            case 0:
                int i10 = ActivityBase.f11951V0;
                ((com.android.camera.module.J) obj).onNewUriArrived(uri, z7, str, z4);
                break;
            default:
                ((V3.U) obj).callRemoteOnCaptureResult(uri, z7, str, z4);
                break;
        }
    }
}
