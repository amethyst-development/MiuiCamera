package com.android.camera.fragment.watermark.wmSettingV2.imageCrop;

import A.N2;
import Be.d;
import Cg.p;
import Eg.J;
import K2.m;
import We.s;
import android.content.ContentResolver;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.concurrent.futures.a;
import androidx.fragment.app.FragmentActivity;
import androidx.view.OnBackPressedCallback;
import androidx.view.OnBackPressedDispatcher;
import com.android.camera.R;
import com.android.camera.log.Log;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.miui.support.cardview.CardView;
import com.xiaomi.cam.watermark.b;
import com.xiaomi.onetrack.api.al;
import io.reactivex.disposables.Disposable;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import miuix.appcompat.app.ActionBar;
import miuix.appcompat.app.Fragment;
import n9.C3012E;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 -2\u00020\u0001:\u0001-B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J&\u0010\u001a\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J\u001a\u0010\u001f\u001a\u00020\u00172\u0006\u0010 \u001a\u00020\u00112\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J\b\u0010!\u001a\u00020\u0017H\u0002J\u0010\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%H\u0016J\u0010\u0010&\u001a\u00020\u00172\u0006\u0010'\u001a\u00020(H\u0002J\u000e\u0010)\u001a\u00020\u00172\u0006\u0010'\u001a\u00020(J\u0010\u0010*\u001a\u00020\u00172\u0006\u0010'\u001a\u00020(H\u0002J\b\u0010+\u001a\u00020\u0017H\u0002J\b\u0010,\u001a\u00020\u0017H\u0016R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006."}, d2 = {"Lcom/android/camera/fragment/watermark/wmSettingV2/imageCrop/WmFragmentIconCrop;", "Lmiuix/appcompat/app/Fragment;", "<init>", "()V", "mActionBar", "Lmiuix/appcompat/app/ActionBar;", "mWmIconCropView", "Lcom/android/camera/fragment/watermark/wmSettingV2/imageCrop/WmIconCropView;", "mImageUri", "Landroid/net/Uri;", "mHandlerState", "", "mDisposable", "Lio/reactivex/disposables/Disposable;", "mLoadingLayout", "Lcom/miui/support/cardview/CardView;", "mask", "Landroid/view/View;", "timerHandler", "Landroid/os/Handler;", "timerRunnable", "Ljava/lang/Runnable;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onInflateView", "inflater", "Landroid/view/LayoutInflater;", TtmlNode.RUBY_CONTAINER, "Landroid/view/ViewGroup;", "onViewInflated", al.f19795ah, "initActionBar", "onOptionsItemSelected", "", "item", "Landroid/view/MenuItem;", "doPicHF", "bitmap", "Landroid/graphics/Bitmap;", "startTimer", "doSave", "onRemove", "onStop", "Companion", "app_globalRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class WmFragmentIconCrop extends Fragment {
    public ActionBar e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public WmIconCropView f15177f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Uri f15178g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f15179h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Disposable f15180i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public CardView f15181j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public View f15182k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Handler f15183l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public d f15184m;

    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    public final void Ma(Bitmap bitmap) {
        Uri uriFromFile;
        b bVarA = C3012E.f26691a.a();
        String strSubstring = null;
        File file = new File(String.valueOf(bVarA != null ? bVarA.f18246a : null), "userData/resource/icon");
        if (!file.exists()) {
            file.mkdirs();
        }
        String absolutePath = file.getAbsolutePath();
        l.c(absolutePath);
        if (absolutePath.length() == 0) {
            uriFromFile = null;
        } else {
            Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.PNG;
            Bitmap.CompressFormat compressFormat2 = Bitmap.CompressFormat.WEBP_LOSSY;
            File file2 = new File(absolutePath, a.g(new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.ENGLISH).format(new Date()), ".webp"));
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                try {
                    bitmap.compress(compressFormat2, 100, fileOutputStream);
                    fileOutputStream.flush();
                    file2.getAbsolutePath();
                    J.b(fileOutputStream, null);
                    uriFromFile = Uri.fromFile(file2);
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        J.b(fileOutputStream, th2);
                        throw th3;
                    }
                }
            } catch (FileNotFoundException e) {
                Log.e("WmFileUtil", "File not found: " + file2.getAbsolutePath(), e);
                uriFromFile = null;
            } catch (Exception e2) {
                Log.e("WmFileUtil", "Failed to save image: " + file2.getAbsolutePath(), e2);
                uriFromFile = null;
            }
        }
        Log.d("WmFileUtil", N2.d(uriFromFile, "saveCropImage->uri:"), new Object[0]);
        if (uriFromFile != null) {
            String path = uriFromFile.getPath();
            if (path != null) {
                strSubstring = path.substring(p.a0(path, '/', 0, 6) + 1);
                l.e(strSubstring, "substring(...)");
            }
            C3012E c3012e = C3012E.f26691a;
            b bVarA2 = c3012e.a();
            if (bVarA2 != null) {
                bVarA2.J("userData/current/icon/" + strSubstring, false);
            }
            b bVarA3 = c3012e.a();
            if (bVarA3 != null) {
                bVarA3.d(true);
            }
            b bVarA4 = c3012e.a();
            if (bVarA4 != null) {
                bVarA4.H();
            }
            m.a aVar = m.b.f4229a.f4228a;
            if (aVar != null) {
                aVar.a(uriFromFile);
            }
            hb();
        }
    }

    @Override // miuix.appcompat.app.Fragment, miuix.appcompat.app.w
    public final void Of(View view) {
        WmIconCropView wmIconCropView;
        InputStream inputStreamOpenInputStream;
        int i10 = 0;
        l.f(view, "view");
        ActionBar actionBar = this.f24601a.getActionBar();
        this.e = actionBar;
        if (actionBar == null) {
            Log.w("WmFragmentIconCrop", "actionBar is null", new Object[0]);
        } else {
            actionBar.m();
            ActionBar actionBar2 = this.e;
            if (actionBar2 != null) {
                actionBar2.o(false);
            }
            ActionBar actionBar3 = this.e;
            if (actionBar3 != null) {
                actionBar3.setTitle(R.string.gsd);
            }
            ImageView imageView = new ImageView(requireContext());
            imageView.setImageResource(R.drawable.miuix_appcompat_action_mode_title_button_confirm);
            ActionBar actionBar4 = this.e;
            if (actionBar4 != null) {
                actionBar4.l(imageView);
            }
            imageView.setContentDescription(getResources().getString(R.string.gu8));
            imageView.setOnClickListener(new K2.a(this, i10));
        }
        this.f15177f = (WmIconCropView) view.findViewById(R.id.imageCropView);
        this.f15182k = view.findViewById(R.id.mask);
        this.f15181j = (CardView) view.findViewById(R.id.loading_layout);
        Uri uri = this.f15178g;
        if (uri == null || (wmIconCropView = this.f15177f) == null) {
            return;
        }
        ContentResolver contentResolver = wmIconCropView.getContext().getContentResolver();
        int iA = m.a(wmIconCropView.getContext(), uri);
        Bitmap bitmap = null;
        try {
            inputStreamOpenInputStream = contentResolver.openInputStream(uri);
        } catch (IOException e) {
            e = e;
        }
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inSampleSize = wmIconCropView.a(uri);
            options.inJustDecodeBounds = false;
            Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpenInputStream, null, options);
            if (iA != 0 && bitmapDecodeStream != null) {
                try {
                    Matrix matrix = new Matrix();
                    matrix.postRotate(iA);
                    bitmapDecodeStream = Bitmap.createBitmap(bitmapDecodeStream, 0, 0, bitmapDecodeStream.getWidth(), bitmapDecodeStream.getHeight(), matrix, true);
                } catch (Throwable th2) {
                    th = th2;
                    bitmap = bitmapDecodeStream;
                    try {
                        throw th;
                    } catch (Throwable th3) {
                        J.b(inputStreamOpenInputStream, th);
                        throw th3;
                    }
                }
            }
            s sVar = s.f9920a;
            try {
                J.b(inputStreamOpenInputStream, null);
            } catch (IOException e2) {
                e = e2;
                bitmap = bitmapDecodeStream;
                Log.e("WmIconCropView", N2.g("get null bitmap due to ", e.getMessage()), new Object[0]);
                bitmapDecodeStream = bitmap;
            }
            if (bitmapDecodeStream != null) {
                wmIconCropView.setImageBitmap(bitmapDecodeStream);
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    @Override // miuix.appcompat.app.Fragment, miuix.appcompat.app.w
    public final View ae(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        l.f(inflater, "inflater");
        return inflater.inflate(R.layout.een, viewGroup, false);
    }

    public final void hb() {
        Disposable disposable;
        Disposable disposable2 = this.f15180i;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.f15180i) != null) {
            disposable.dispose();
        }
        d dVar = this.f15184m;
        if (dVar != null) {
            Handler handler = this.f15183l;
            if (handler != null) {
                handler.removeCallbacks(dVar);
            }
            this.f15184m = null;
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
        String stringExtra = intent != null ? intent.getStringExtra("key_select_img_uri") : null;
        this.f15178g = TextUtils.isEmpty(stringExtra) ? null : Uri.parse(stringExtra);
        FragmentActivity activity2 = getActivity();
        if (activity2 == null || (onBackPressedDispatcher = activity2.getOnBackPressedDispatcher()) == null) {
            return;
        }
        onBackPressedDispatcher.addCallback(this, new OnBackPressedCallback() { // from class: com.android.camera.fragment.watermark.wmSettingV2.imageCrop.WmFragmentIconCrop.onCreate.1
            {
                super(true);
            }

            @Override // androidx.view.OnBackPressedCallback
            public final void handleOnBackPressed() {
                WmFragmentIconCrop.this.hb();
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
        this.f15179h = 0;
    }
}
