package com.android.camera;

import A.V3;
import A.d4;
import Xb.C1116f;
import android.os.Bundle;
import android.view.KeyEvent;
import android.webkit.WebView;
import miuix.appcompat.app.AppCompatActivity;
import w7.C3593b;

/* JADX INFO: loaded from: classes.dex */
public class WebViewActivity extends AppCompatActivity {
    public WebView e;

    @Override // miuix.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.e6n);
        if (C1116f.n(getIntent())) {
            setShowWhenLocked(true);
        }
        WebView webView = (WebView) findViewById(R.id.cta_webview);
        this.e = webView;
        webView.getSettings().setJavaScriptEnabled(true);
        this.e.getSettings().setAllowContentAccess(false);
        this.e.setWebViewClient(new d4(this));
        this.e.loadUrl(getIntent().getStringExtra("cta_url"));
    }

    @Override // miuix.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i10, KeyEvent keyEvent) {
        if (i10 != 4) {
            return true;
        }
        if (!this.e.canGoBack()) {
            super.onKeyDown(i10, keyEvent);
            return true;
        }
        if (this.e.copyBackForwardList().getSize() < 2) {
            super.onKeyDown(i10, keyEvent);
            return true;
        }
        this.e.goBack();
        return true;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.t1()) {
            V3.b(getApplication(), false);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.t1()) {
            V3.b(getApplication(), true);
        }
    }
}
