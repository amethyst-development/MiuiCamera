package com.android.camera.fragment.watermark.wmSettingV2.signature;

import A.RunnableC0640w;
import A3.Q;
import A3.n2;
import A3.s2;
import Cg.p;
import Da.e;
import N2.d;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.view.ViewCompat;
import androidx.view.OnBackPressedCallback;
import androidx.work.WorkRequest;
import b3.C1349i;
import com.android.camera.R;
import com.android.camera.fragment.watermark.wmSettingV2.signature.SignatureByHandActivity;
import com.android.camera.log.Log;
import com.miui.support.cardview.CardView;
import com.xiaomi.cam.watermark.b;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.hand.signature.SignatureView;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.Callable;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import miuix.appcompat.app.AppCompatActivity;
import n9.C3012E;
import tc.C3381d;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 (2\u00020\u0001:\u0001(B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0014J\u0010\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\u000e\u0010 \u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u001fJ\u0010\u0010!\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\u0012\u0010\"\u001a\u00020\u001a2\b\u0010#\u001a\u0004\u0018\u00010$H\u0002J\b\u0010%\u001a\u00020\u001aH\u0014J\b\u0010&\u001a\u00020\u001aH\u0002J\b\u0010'\u001a\u00020\u001aH\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/android/camera/fragment/watermark/wmSettingV2/signature/SignatureByHandActivity;", "Lmiuix/appcompat/app/AppCompatActivity;", "<init>", "()V", "mHandlerState", "", "mSignatureHandBack", "Landroid/widget/ImageView;", "mSignatureHandSave", "mSignatureHandView", "Lcom/xiaomi/camera/hand/signature/SignatureView;", "mClearSignatureButton", "Landroid/widget/FrameLayout;", "mDisposable", "Lio/reactivex/disposables/Disposable;", "mLoadingLayout", "Lcom/miui/support/cardview/CardView;", "mask", "Landroid/view/View;", "timerHandler", "Landroid/os/Handler;", "timerRunnable", "Ljava/lang/Runnable;", "watermarkItem", "Lcom/xiaomi/cam/watermark/WatermarkItem;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "doPicHF", "bitmap", "Landroid/graphics/Bitmap;", "startTimer", "saveAndFinish", "updateSignature", "uri", "Landroid/net/Uri;", "onDestroy", "remove", "onStart", "Companion", "app_globalRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SignatureByHandActivity extends AppCompatActivity {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ int f15266p = 0;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ImageView f15267f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ImageView f15268g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public SignatureView f15269h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public FrameLayout f15270i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Disposable f15271j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public CardView f15272k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public View f15273l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Handler f15274m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public RunnableC0640w f15275n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final b f15276o = C3012E.f26691a.a();

    public static final class a implements e {
        public a() {
        }

        @Override // Da.e
        public final void a() {
            SignatureByHandActivity signatureByHandActivity = SignatureByHandActivity.this;
            ImageView imageView = signatureByHandActivity.f15268g;
            if (imageView == null) {
                l.n("mSignatureHandSave");
                throw null;
            }
            imageView.setEnabled(false);
            FrameLayout frameLayout = signatureByHandActivity.f15270i;
            if (frameLayout != null) {
                frameLayout.setVisibility(4);
            } else {
                l.n("mClearSignatureButton");
                throw null;
            }
        }

        @Override // Da.e
        public final void b() {
            SignatureByHandActivity signatureByHandActivity = SignatureByHandActivity.this;
            ImageView imageView = signatureByHandActivity.f15268g;
            if (imageView == null) {
                l.n("mSignatureHandSave");
                throw null;
            }
            imageView.setEnabled(true);
            FrameLayout frameLayout = signatureByHandActivity.f15270i;
            if (frameLayout != null) {
                frameLayout.setVisibility(0);
            } else {
                l.n("mClearSignatureButton");
                throw null;
            }
        }
    }

    public final void Ji(final Bitmap bitmap) {
        Handler handler = new Handler(Looper.getMainLooper());
        this.f15274m = handler;
        RunnableC0640w runnableC0640w = new RunnableC0640w(2, this, bitmap);
        this.f15275n = runnableC0640w;
        handler.postDelayed(runnableC0640w, WorkRequest.MIN_BACKOFF_MILLIS);
        this.f15271j = Observable.fromCallable(new Callable() { // from class: N2.c
            @Override // java.util.concurrent.Callable
            public final Object call() {
                int i10 = SignatureByHandActivity.f15266p;
                return C3381d.a(Global.getContext(), bitmap);
            }
        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Q(new d(0, this, bitmap), 2), new n2(new N2.e(0, this, bitmap), 2));
    }

    public final void Ki() {
        Disposable disposable;
        Disposable disposable2 = this.f15271j;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.f15271j) != null) {
            disposable.dispose();
        }
        RunnableC0640w runnableC0640w = this.f15275n;
        if (runnableC0640w != null) {
            Handler handler = this.f15274m;
            if (handler != null) {
                handler.removeCallbacks(runnableC0640w);
            }
            this.f15275n = null;
        }
        SignatureView signatureView = this.f15269h;
        if (signatureView != null) {
            signatureView.setSignatureStateListener(null);
        } else {
            l.n("mSignatureHandView");
            throw null;
        }
    }

    public final void Li(Bitmap bitmap) {
        C3012E c3012e = C3012E.f26691a;
        b bVarA = c3012e.a();
        String strSubstring = null;
        File file = new File(String.valueOf(bVarA != null ? bVarA.f18246a : null), "userData/resource/signature");
        if (!file.exists()) {
            file.mkdirs();
        }
        String absolutePath = file.getAbsolutePath();
        Bitmap bitmapA = C1349i.a(bitmap, -1, false);
        if (bitmapA == null) {
            bitmapA = bitmap;
        }
        Bitmap bitmapA2 = C1349i.a(bitmap, ViewCompat.MEASURED_STATE_MASK, false);
        if (bitmapA2 != null) {
            bitmap = bitmapA2;
        }
        String str = new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.ENGLISH).format(new Date());
        l.c(absolutePath);
        Uri uriB = C1349i.b(bitmapA, absolutePath, str, "white", false);
        Uri uriB2 = C1349i.b(bitmap, absolutePath, str, "black", false);
        Log.d("WmFileUtil", "saveHandSignature->uriWhite:" + uriB + ", uriBlack " + uriB2, new Object[0]);
        b bVarA2 = c3012e.a();
        Integer numValueOf = bVarA2 != null ? Integer.valueOf(Color.parseColor(bVarA2.q())) : null;
        if (numValueOf != null && -16777216 == numValueOf.intValue()) {
            uriB = uriB2;
        }
        if (uriB != null) {
            String path = uriB.getPath();
            if (path != null) {
                strSubstring = path.substring(p.a0(path, '/', 0, 6) + 1);
                l.e(strSubstring, "substring(...)");
            }
            b bVarA3 = c3012e.a();
            if (bVarA3 != null) {
                bVarA3.e(true);
            }
            b bVarA4 = c3012e.a();
            if (bVarA4 != null) {
                bVarA4.L("userData/current/signature/" + strSubstring, false);
            }
            b bVarA5 = c3012e.a();
            if (bVarA5 != null) {
                bVarA5.H();
            }
        }
        Intent intent = new Intent();
        intent.setData(uriB);
        setResult(-1, intent);
        finish();
    }

    @Override // miuix.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.e6w);
        this.f15272k = (CardView) findViewById(R.id.loading_layout);
        this.f15273l = findViewById(R.id.mask);
        CardView cardView = this.f15272k;
        if (cardView != null) {
            cardView.setVisibility(4);
        }
        View view = this.f15273l;
        if (view != null) {
            view.setVisibility(4);
        }
        View viewFindViewById = findViewById(R.id.signature_hand_back);
        l.e(viewFindViewById, "findViewById(...)");
        this.f15267f = (ImageView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.signature_hand_save);
        l.e(viewFindViewById2, "findViewById(...)");
        this.f15268g = (ImageView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.signature_hand_clear);
        l.e(viewFindViewById3, "findViewById(...)");
        FrameLayout frameLayout = (FrameLayout) viewFindViewById3;
        this.f15270i = frameLayout;
        frameLayout.setVisibility(4);
        ImageView imageView = this.f15268g;
        if (imageView == null) {
            l.n("mSignatureHandSave");
            throw null;
        }
        imageView.setEnabled(false);
        ImageView imageView2 = this.f15268g;
        if (imageView2 == null) {
            l.n("mSignatureHandSave");
            throw null;
        }
        imageView2.setOnClickListener(new N2.a(this, 0));
        View viewFindViewById4 = findViewById(R.id.signature_hand_view);
        l.e(viewFindViewById4, "findViewById(...)");
        SignatureView signatureView = (SignatureView) viewFindViewById4;
        this.f15269h = signatureView;
        signatureView.setPenSize(s2.g(this, 12));
        SignatureView signatureView2 = this.f15269h;
        if (signatureView2 == null) {
            l.n("mSignatureHandView");
            throw null;
        }
        signatureView2.setSignatureStateListener(new a());
        ImageView imageView3 = this.f15267f;
        if (imageView3 == null) {
            l.n("mSignatureHandBack");
            throw null;
        }
        imageView3.setOnClickListener(new K2.a(this, 1));
        FrameLayout frameLayout2 = this.f15270i;
        if (frameLayout2 == null) {
            l.n("mClearSignatureButton");
            throw null;
        }
        frameLayout2.setOnClickListener(new N2.b(this, 0));
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback() { // from class: com.android.camera.fragment.watermark.wmSettingV2.signature.SignatureByHandActivity.onCreate.5
            {
                super(true);
            }

            @Override // androidx.view.OnBackPressedCallback
            public final void handleOnBackPressed() {
                remove();
                SignatureByHandActivity.this.finish();
            }
        });
    }

    @Override // miuix.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        Ki();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        super.onStart();
        b bVar = this.f15276o;
        String strZ = bVar != null ? bVar.z() : null;
        b bVarA = C3012E.f26691a.a();
        if (l.a(strZ, bVarA != null ? bVarA.z() : null)) {
            return;
        }
        finish();
    }
}
