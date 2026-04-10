package com.android.camera.litegallery;

import Ih.e;
import android.annotation.SuppressLint;
import android.os.ParcelFileDescriptor;
import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import com.android.camera.litegallery.RecyclerBaseItemHolder;
import com.android.camera.litegallery.RecyclerImage2ItemHolder;
import com.android.camera.log.Log;
import com.android.camera.ui.TextureVideoView;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import m3.ViewOnTouchListenerC2945A;
import m3.v;
import m3.x;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0017J\b\u0010\u0013\u001a\u00020\u0010H\u0016J\b\u0010\u0014\u001a\u00020\u0010H\u0016J\b\u0010\u0015\u001a\u00020\u0010H\u0002J\b\u0010\u0016\u001a\u00020\u0010H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/android/camera/litegallery/RecyclerImage2ItemHolder;", "Lcom/android/camera/litegallery/RecyclerBaseItemHolder;", "camera", "Landroid/content/Context;", "v", "Landroid/view/View;", "<init>", "(Landroid/content/Context;Landroid/view/View;)V", "imageView", "Landroid/widget/ImageView;", "logoView", "textureVideoView", "Lcom/android/camera/ui/TextureVideoView;", "parcelFileDescriptor", "Landroid/os/ParcelFileDescriptor;", "onBindViewHolder", "", "innerItemPara", "Lcom/android/camera/litegallery/GalleryInnerItemPara;", "onViewRecycled", "onDataReleased", "startLivePhoto", "stopLivePhoto", "litegallery_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RecyclerImage2ItemHolder extends RecyclerBaseItemHolder {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ int f15515j = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final View f15516f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ImageView f15517g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final TextureVideoView f15518h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ParcelFileDescriptor f15519i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecyclerImage2ItemHolder(View v2, FragmentActivity fragmentActivity) {
        super(v2);
        l.f(v2, "v");
        this.f15516f = v2;
        this.b = fragmentActivity;
        View viewFindViewById = v2.findViewById(v.imageView);
        l.e(viewFindViewById, "findViewById(...)");
        this.f15517g = (ImageView) viewFindViewById;
        View viewFindViewById2 = v2.findViewById(v.logo);
        l.e(viewFindViewById2, "findViewById(...)");
        View viewFindViewById3 = v2.findViewById(v.playerView);
        l.e(viewFindViewById3, "findViewById(...)");
        this.f15518h = (TextureVideoView) viewFindViewById3;
        v2.setContentDescription(this.b.getString(x.gallery_title));
    }

    @Override // com.android.camera.litegallery.RecyclerBaseItemHolder, com.android.camera.litegallery.a.InterfaceC0215a
    public final void b() {
        super.b();
        f();
        this.f15517g.setImageBitmap(null);
    }

    @Override // com.android.camera.litegallery.RecyclerBaseItemHolder
    @SuppressLint({"ClickableViewAccessibility"})
    public final void c(a aVar) {
        super.c(aVar);
        this.f15518h.setVisibility(4);
        ImageView imageView = this.f15517g;
        imageView.setVisibility(0);
        if (aVar.b == 2) {
            View.OnLongClickListener onLongClickListener = new View.OnLongClickListener() { // from class: m3.z
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    int i10 = RecyclerImage2ItemHolder.f15515j;
                    RecyclerImage2ItemHolder recyclerImage2ItemHolder = this.f24050a;
                    recyclerImage2ItemHolder.getClass();
                    String str = RecyclerBaseItemHolder.d;
                    Log.d(str, "startLivePhoto", new Object[0]);
                    recyclerImage2ItemHolder.f15513a.getClass();
                    Log.i(str, "startLivePhoto livePhotoInfo == null", new Object[0]);
                    return false;
                }
            };
            View view = this.f15516f;
            view.setOnLongClickListener(onLongClickListener);
            view.setOnTouchListener(new ViewOnTouchListenerC2945A(this, 0));
        }
        b.g(aVar, imageView);
    }

    @Override // com.android.camera.litegallery.RecyclerBaseItemHolder
    public final void e() {
        StringBuilder sb2 = new StringBuilder("onViewRecycled mImageView: ");
        ImageView imageView = this.f15517g;
        sb2.append(imageView);
        Log.d(RecyclerBaseItemHolder.d, sb2.toString(), new Object[0]);
        f();
        imageView.setImageBitmap(null);
        super.e();
    }

    public final void f() {
        Log.d(RecyclerBaseItemHolder.d, "stopLivePhoto", new Object[0]);
        TextureVideoView textureVideoView = this.f15518h;
        textureVideoView.j();
        e.a(this.f15519i);
        textureVideoView.setVisibility(4);
        this.f15517g.setVisibility(0);
    }
}
