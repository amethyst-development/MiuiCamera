package W2;

import A.N2;
import Eg.C0843k;
import a3.C1159b;
import android.graphics.Typeface;
import com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.textstyle.MarketTextStyle;
import com.android.camera.log.Log;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MarketTextStyle f9792a;
    public final /* synthetic */ C0843k b;

    public d(MarketTextStyle marketTextStyle, C0843k c0843k) {
        this.f9792a = marketTextStyle;
        this.b = c0843k;
    }

    public final void a(String url) {
        l.f(url, "url");
        MarketTextStyle marketTextStyle = this.f9792a;
        String strI = marketTextStyle.i();
        Log.d("TextEditDialogViewModel", N2.g("onCompleted: path = ", strI), new Object[0]);
        l.c(strI);
        Typeface typefaceA = C1159b.a(strI);
        C0843k c0843k = this.b;
        if (typefaceA == null) {
            Log.d("TextEditDialogViewModel", "download onCompleted, file doesn't exit", new Object[0]);
            c0843k.resumeWith(We.l.a(new Throwable("file doesn't exit")));
        } else {
            marketTextStyle.f15345f = Typeface.createFromFile(strI);
            Log.d("TextEditDialogViewModel", "download onCompleted, font:%s setState:STATE_DOWNLOAD_SUCCESS:", (String) marketTextStyle.f10413c);
            c0843k.resumeWith(marketTextStyle);
        }
    }

    public final void b(String url) {
        l.f(url, "url");
        Log.d("TextEditDialogViewModel", "download onError, font:%s", (String) this.f9792a.f10413c);
        this.b.resumeWith(We.l.a(new Throwable("download failed")));
    }
}
