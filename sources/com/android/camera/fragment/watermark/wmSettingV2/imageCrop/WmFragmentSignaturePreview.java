package com.android.camera.fragment.watermark.wmSettingV2.imageCrop;

import A3.s2;
import Eg.C0833f;
import Eg.X;
import K2.i;
import K2.k;
import Xb.u;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.view.LifecycleOwnerKt;
import androidx.view.OnBackPressedCallback;
import androidx.view.OnBackPressedDispatcher;
import com.android.camera.R;
import com.android.camera.log.Log;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.xiaomi.onetrack.api.al;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import miuix.appcompat.app.ActionBar;
import miuix.appcompat.app.Fragment;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 %2\u00020\u0001:\u0001%B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J&\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\u001a\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u00152\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\b\u0010\u001c\u001a\u00020\u0011H\u0002J\b\u0010\u001d\u001a\u00020\u0011H\u0002J\u0012\u0010\u001e\u001a\u00020\u00112\b\u0010\u001f\u001a\u0004\u0018\u00010\tH\u0002J\u0010\u0010 \u001a\u00020\u000f2\u0006\u0010!\u001a\u00020\"H\u0016J\b\u0010#\u001a\u00020\u0011H\u0016J\b\u0010$\u001a\u00020\u0011H\u0016R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/android/camera/fragment/watermark/wmSettingV2/imageCrop/WmFragmentSignaturePreview;", "Lmiuix/appcompat/app/Fragment;", "<init>", "()V", "mActionBar", "Lmiuix/appcompat/app/ActionBar;", "mHandlerState", "", "mCroppedUri", "Landroid/net/Uri;", "mSignaturePreview", "Landroid/widget/ImageView;", "mPreviewBitmap", "Landroid/graphics/Bitmap;", "isDarkMode", "", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onInflateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", TtmlNode.RUBY_CONTAINER, "Landroid/view/ViewGroup;", "onViewInflated", al.f19795ah, "doPhotoExtraction", "initActionBar", "updateSignature", "uri", "onOptionsItemSelected", "item", "Landroid/view/MenuItem;", "onStop", "onDestroy", "Companion", "app_globalRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class WmFragmentSignaturePreview extends Fragment {
    public ActionBar e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f15196f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Uri f15197g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ImageView f15198h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Bitmap f15199i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f15200j;

    @Override // miuix.appcompat.app.Fragment, miuix.appcompat.app.w
    public final void Of(View view) {
        l.f(view, "view");
        ActionBar actionBar = this.f24601a.getActionBar();
        this.e = actionBar;
        if (actionBar == null) {
            Log.w("WmFragmentSignaturePreview", "actionBar is null", new Object[0]);
        } else {
            actionBar.m();
            ActionBar actionBar2 = this.e;
            if (actionBar2 != null) {
                actionBar2.o(false);
            }
            ActionBar actionBar3 = this.e;
            if (actionBar3 != null) {
                actionBar3.setTitle(R.string.gy1);
            }
            ImageView imageView = new ImageView(requireContext());
            imageView.setImageResource(R.drawable.miuix_appcompat_action_mode_title_button_confirm);
            imageView.setContentDescription(getString(R.string.gu8));
            ActionBar actionBar4 = this.e;
            if (actionBar4 != null) {
                actionBar4.l(imageView);
            }
            imageView.setOnClickListener(new i(this, 0));
        }
        this.f15200j = s2.n(requireContext());
        this.f15198h = (ImageView) view.findViewById(R.id.signature_preview);
        Uri uri = this.f15197g;
        if (uri != null) {
            C0833f.b(LifecycleOwnerKt.getLifecycleScope(this), X.f2441a, new k(this, uri, null), 2);
        }
    }

    @Override // miuix.appcompat.app.Fragment, miuix.appcompat.app.w
    public final View ae(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        l.f(inflater, "inflater");
        return inflater.inflate(R.layout.eep, viewGroup, false);
    }

    @Override // miuix.appcompat.app.Fragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle savedInstanceState) {
        OnBackPressedDispatcher onBackPressedDispatcher;
        super.onCreate(savedInstanceState);
        this.f24601a.f24746Y = R.style.heg;
        Bundle arguments = getArguments();
        this.f15197g = arguments != null ? (Uri) arguments.getParcelable("cropped_uri") : null;
        FragmentActivity activity = getActivity();
        if (activity == null || (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) == null) {
            return;
        }
        onBackPressedDispatcher.addCallback(this, new OnBackPressedCallback() { // from class: com.android.camera.fragment.watermark.wmSettingV2.imageCrop.WmFragmentSignaturePreview.onCreate.1
            {
                super(true);
            }

            @Override // androidx.view.OnBackPressedCallback
            public final void handleOnBackPressed() {
                WmFragmentSignatureCrop wmFragmentSignatureCrop = new WmFragmentSignatureCrop();
                FragmentActivity activity2 = WmFragmentSignaturePreview.this.getActivity();
                u.b(activity2 != null ? activity2.getSupportFragmentManager() : null, R.id.crop_layout_root, new WmFragmentSignatureCrop(), wmFragmentSignatureCrop.getTag());
            }
        });
    }

    @Override // miuix.appcompat.app.Fragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        Bitmap bitmap = this.f15199i;
        if (bitmap != null) {
            bitmap.recycle();
        }
    }

    @Override // miuix.appcompat.app.Fragment, androidx.fragment.app.Fragment
    public final boolean onOptionsItemSelected(MenuItem item) {
        l.f(item, "item");
        if (item.getItemId() == 16908332) {
            WmFragmentSignatureCrop wmFragmentSignatureCrop = new WmFragmentSignatureCrop();
            FragmentActivity activity = getActivity();
            u.b(activity != null ? activity.getSupportFragmentManager() : null, R.id.crop_layout_root, new WmFragmentSignatureCrop(), wmFragmentSignatureCrop.getTag());
        }
        return super.onOptionsItemSelected(item);
    }

    @Override // miuix.appcompat.app.Fragment, androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        this.f15196f = 0;
    }
}
