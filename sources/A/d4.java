package A;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.core.net.MailTo;
import com.android.camera.WebViewActivity;
import com.android.camera.log.Log;

/* JADX INFO: loaded from: classes.dex */
public final class d4 extends WebViewClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WebViewActivity f285a;

    public d4(WebViewActivity webViewActivity) {
        this.f285a = webViewActivity;
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        String string = webResourceRequest.getUrl().toString();
        if (!string.startsWith(MailTo.MAILTO_SCHEME)) {
            return false;
        }
        try {
            Intent intent = new Intent();
            intent.setAction("android.intent.action.SENDTO");
            intent.setData(Uri.parse(string));
            this.f285a.startActivity(intent);
            return true;
        } catch (ActivityNotFoundException e) {
            Log.w("WebViewActivity", e);
            return true;
        }
    }
}
