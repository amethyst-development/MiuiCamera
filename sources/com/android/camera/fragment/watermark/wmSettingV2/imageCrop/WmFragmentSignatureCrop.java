package com.android.camera.fragment.watermark.wmSettingV2.imageCrop;

import A.N2;
import A.Q;
import Be.f;
import Eg.J;
import H1.g;
import K2.m;
import We.s;
import Xb.u;
import android.content.ContentResolver;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.view.OnBackPressedCallback;
import androidx.view.OnBackPressedDispatcher;
import com.android.camera.R;
import com.android.camera.log.Log;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.miui.support.cardview.CardView;
import com.xiaomi.onetrack.api.al;
import io.reactivex.disposables.Disposable;
import java.io.IOException;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import miuix.appcompat.app.ActionBar;
import miuix.appcompat.app.Fragment;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 12\u00020\u0001:\u00011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J&\u0010\u001c\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J\u001a\u0010!\u001a\u00020\u00192\u0006\u0010\"\u001a\u00020\u00132\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J\b\u0010#\u001a\u00020\u0019H\u0002J\u0010\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'H\u0016J\u0018\u0010(\u001a\u00020\u00192\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\u000bH\u0002J\u000e\u0010,\u001a\u00020\u00192\u0006\u0010+\u001a\u00020\u000bJ\u0010\u0010-\u001a\u00020\u00192\u0006\u0010.\u001a\u00020\u000bH\u0002J\b\u0010/\u001a\u00020\u0019H\u0002J\b\u00100\u001a\u00020\u0019H\u0016R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00062"}, d2 = {"Lcom/android/camera/fragment/watermark/wmSettingV2/imageCrop/WmFragmentSignatureCrop;", "Lmiuix/appcompat/app/Fragment;", "<init>", "()V", "mActionBar", "Lmiuix/appcompat/app/ActionBar;", "signatureLayout", "Landroidx/constraintlayout/widget/ConstraintLayout;", "mCropView", "Lcom/android/camera/fragment/watermark/wmSettingV2/imageCrop/WmSignatureCropView;", "mImageUri", "Landroid/net/Uri;", "mHandlerState", "", "mDisposable", "Lio/reactivex/disposables/Disposable;", "mLoadingLayout", "Lcom/miui/support/cardview/CardView;", "mask", "Landroid/view/View;", "timerHandler", "Landroid/os/Handler;", "timerRunnable", "Ljava/lang/Runnable;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onInflateView", "inflater", "Landroid/view/LayoutInflater;", TtmlNode.RUBY_CONTAINER, "Landroid/view/ViewGroup;", "onViewInflated", al.f19795ah, "initActionBar", "onOptionsItemSelected", "", "item", "Landroid/view/MenuItem;", "doPicHF", "bitmap", "Landroid/graphics/Bitmap;", "uri", "startTimer", "navigateToPreview", "croppedUri", "onRemove", "onStop", "Companion", "app_globalRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class WmFragmentSignatureCrop extends Fragment {
    public ActionBar e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ConstraintLayout f15186f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public WmSignatureCropView f15187g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Uri f15188h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f15189i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Disposable f15190j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public CardView f15191k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public View f15192l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Handler f15193m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public f f15194n;

    public final void Ma(Uri uri) {
        f fVar = this.f15194n;
        if (fVar != null) {
            Handler handler = this.f15193m;
            if (handler != null) {
                handler.removeCallbacks(fVar);
            }
            this.f15194n = null;
        }
        WmFragmentSignaturePreview wmFragmentSignaturePreview = new WmFragmentSignaturePreview();
        Bundle bundle = new Bundle();
        bundle.putParcelable("cropped_uri", uri);
        wmFragmentSignaturePreview.setArguments(bundle);
        FragmentActivity activity = getActivity();
        u.b(activity != null ? activity.getSupportFragmentManager() : null, R.id.crop_layout_root, wmFragmentSignaturePreview, wmFragmentSignaturePreview.getTag());
    }

    @Override // miuix.appcompat.app.Fragment, miuix.appcompat.app.w
    public final void Of(View view) {
        InputStream inputStreamOpenInputStream;
        int i10 = 1;
        l.f(view, "view");
        ActionBar actionBar = this.f24601a.getActionBar();
        this.e = actionBar;
        if (actionBar == null) {
            Log.w("WmFragmentSignatureCrop", "actionBar is null", new Object[0]);
        } else {
            actionBar.m();
            ActionBar actionBar2 = this.e;
            if (actionBar2 != null) {
                actionBar2.o(false);
            }
            ActionBar actionBar3 = this.e;
            if (actionBar3 != null) {
                actionBar3.setTitle(R.string.gxz);
            }
            ImageView imageView = new ImageView(requireContext());
            imageView.setImageResource(R.drawable.miuix_appcompat_action_mode_title_button_confirm);
            imageView.setContentDescription(getString(R.string.gu8));
            ActionBar actionBar4 = this.e;
            if (actionBar4 != null) {
                actionBar4.l(imageView);
            }
            imageView.setOnClickListener(new g(this, i10));
        }
        this.f15186f = (ConstraintLayout) view.findViewById(R.id.signatureLayout);
        this.f15187g = (WmSignatureCropView) view.findViewById(R.id.signatureCropView);
        this.f15192l = view.findViewById(R.id.mask);
        this.f15191k = (CardView) view.findViewById(R.id.loading_layout);
        if (this.f15188h != null) {
            WmSignatureCropView wmSignatureCropView = this.f15187g;
            l.c(wmSignatureCropView);
            Uri uri = this.f15188h;
            l.c(uri);
            ContentResolver contentResolver = wmSignatureCropView.getContext().getContentResolver();
            int iA = m.a(wmSignatureCropView.getContext(), uri);
            Bitmap bitmap = null;
            try {
                inputStreamOpenInputStream = contentResolver.openInputStream(uri);
            } catch (IOException e) {
                e = e;
            }
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                int iA2 = wmSignatureCropView.a(uri);
                options.inSampleSize = iA2;
                options.inJustDecodeBounds = false;
                Log.d("WmSignatureCropView", "inSampleSize:" + iA2, new Object[0]);
                Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpenInputStream, null, options);
                if (iA != 0) {
                    try {
                        Matrix matrix = new Matrix();
                        matrix.postRotate(iA);
                        bitmapDecodeStream = Bitmap.createBitmap(bitmapDecodeStream, 0, 0, bitmapDecodeStream.getWidth(), bitmapDecodeStream.getHeight(), matrix, true);
                    } catch (Throwable th2) {
                        th = th2;
                        bitmap = bitmapDecodeStream;
                        Throwable th3 = th;
                        try {
                            throw th3;
                        } catch (Throwable th4) {
                            J.b(inputStreamOpenInputStream, th3);
                            throw th4;
                        }
                    }
                }
                s sVar = s.f9920a;
                try {
                    J.b(inputStreamOpenInputStream, null);
                } catch (IOException e2) {
                    e = e2;
                    bitmap = bitmapDecodeStream;
                    Log.e("WmSignatureCropView", N2.g("get null bitmap due to ", e.getMessage()), new Object[0]);
                    bitmapDecodeStream = bitmap;
                }
                wmSignatureCropView.setImageBitmap(bitmapDecodeStream);
            } catch (Throwable th5) {
                th = th5;
            }
        }
        ConstraintLayout constraintLayout = this.f15186f;
        l.d(constraintLayout, "null cannot be cast to non-null type android.view.View");
        ViewCompat.setOnApplyWindowInsetsListener(constraintLayout, new Q(1));
    }

    @Override // miuix.appcompat.app.Fragment, miuix.appcompat.app.w
    public final View ae(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        l.f(inflater, "inflater");
        return inflater.inflate(R.layout.eeo, viewGroup, false);
    }

    public final void hb() {
        Disposable disposable;
        Disposable disposable2 = this.f15190j;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.f15190j) != null) {
            disposable.dispose();
        }
        f fVar = this.f15194n;
        if (fVar != null) {
            Handler handler = this.f15193m;
            if (handler != null) {
                handler.removeCallbacks(fVar);
            }
            this.f15194n = null;
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    @Override // miuix.appcompat.app.Fragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle savedInstanceState) {
        OnBackPressedDispatcher onBackPressedDispatcher;
        super.onCreate(savedInstanceState);
        this.f24601a.f24746Y = R.style.heg;
        FragmentActivity activity = getActivity();
        Intent intent = activity != null ? activity.getIntent() : null;
        this.f15188h = Uri.parse(intent != null ? intent.getStringExtra("key_select_img_uri") : null);
        FragmentActivity activity2 = getActivity();
        if (activity2 == null || (onBackPressedDispatcher = activity2.getOnBackPressedDispatcher()) == null) {
            return;
        }
        onBackPressedDispatcher.addCallback(this, new OnBackPressedCallback() { // from class: com.android.camera.fragment.watermark.wmSettingV2.imageCrop.WmFragmentSignatureCrop.onCreate.1
            {
                super(true);
            }

            @Override // androidx.view.OnBackPressedCallback
            public final void handleOnBackPressed() {
                WmFragmentSignatureCrop.this.hb();
            }
        });
    }

    @Override // miuix.appcompat.app.Fragment, androidx.fragment.app.Fragment
    public final boolean onOptionsItemSelected(MenuItem item) {
        l.f(item, "item");
        if (item.getItemId() == 16908332) {
            hb();
        }
        return super.onOptionsItemSelected(item);
    }

    @Override // miuix.appcompat.app.Fragment, androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        this.f15189i = 0;
    }
}
