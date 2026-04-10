package A;

import L9.i;
import Me.C0951s;
import P5.AbstractC0984a;
import Xb.C1113c;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.window.layout.SidecarWindowBackend;
import androidx.window.layout.WindowLayoutInfo;
import com.android.camera.Camera;
import com.android.camera.R;
import com.android.camera.fragment.FragmentBottomIntentDone;
import com.android.camera.fragment.FragmentBottomIntentDone.a;
import com.android.camera.fragment.FragmentBottomIntentDone.b;
import com.android.camera.fragment.top.FragmentTopMenu;
import com.android.camera.litegallery.GalleryContainerManager;
import com.android.camera.log.Log;
import com.android.camera.module.Camera2Module;
import com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCinemasterProcess;
import com.google.android.exoplayer2.drm.DrmSessionEventListener;
import com.google.android.exoplayer2.util.NetworkTypeObserver;
import com.xiaomi.renderengine.log.LogRE;
import g1.C2621b;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import miuix.animation.Folme;
import miuix.animation.IHoverStyle;
import miuix.animation.base.AnimConfig;
import miuix.recyclerview.widget.TileItemAnimator;
import o3.C3080c;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import s0.C3290b;
import s3.InterfaceC3314j;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class A1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f4c;

    public /* synthetic */ A1(int i10, Object obj, Object obj2) {
        this.f3a = i10;
        this.b = obj;
        this.f4c = obj2;
    }

    /* JADX DEBUG: Class process forced to load method for inline: androidx.window.layout.SidecarWindowBackend.WindowLayoutChangeCallbackWrapper.a(androidx.window.layout.SidecarWindowBackend$WindowLayoutChangeCallbackWrapper, androidx.window.layout.WindowLayoutInfo):void */
    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCinemasterProcess.wi(com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCinemasterProcess, java.lang.String):void */
    /* JADX DEBUG: Class process forced to load method for inline: com.google.android.exoplayer2.util.NetworkTypeObserver.a(com.google.android.exoplayer2.util.NetworkTypeObserver, com.google.android.exoplayer2.util.NetworkTypeObserver$Listener):void */
    /* JADX DEBUG: Multi-variable search result rejected for r14v55, resolved type: android.view.ViewParent */
    /* JADX DEBUG: Multi-variable search result rejected for r1v39, resolved type: java.lang.Object[] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v15, types: [com.android.camera.fragment.BaseFragment, com.android.camera.litegallery.GalleryContainerManager$a] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // java.lang.Runnable
    public final void run() {
        AbstractC0984a abstractC0984aR;
        String string;
        Response responseExecute = null;
        Object[] objArr = 0;
        switch (this.f3a) {
            case 0:
                Camera camera = (Camera) this.b;
                if (!camera.f12082G1 || (abstractC0984aR = ((InterfaceC3314j) this.f4c).r()) == null) {
                    return;
                }
                boolean zN = abstractC0984aR.N(true);
                String str = camera.f12097W0;
                int i10 = abstractC0984aR.f6950a;
                if (!zN) {
                    Log.d(str, "releasePreview: E", new Object[0]);
                    abstractC0984aR.n0(0);
                    Log.d(str, C0644w3.i("releasePreview: X ", i10), new Object[0]);
                    return;
                } else {
                    Log.d(str, "pausePreview: E", new Object[0]);
                    abstractC0984aR.j0();
                    Log.d(str, "pausePreview: X " + i10, new Object[0]);
                    return;
                }
            case 1:
                TimeInterpolator timeInterpolator = TileItemAnimator.f26455l;
                TileItemAnimator tileItemAnimator = (TileItemAnimator) this.b;
                tileItemAnimator.getClass();
                ArrayList<RecyclerView.ViewHolder> arrayList = (ArrayList) this.f4c;
                for (RecyclerView.ViewHolder viewHolder : arrayList) {
                    View view = viewHolder.itemView;
                    ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
                    tileItemAnimator.f26461h.add(viewHolder);
                    viewPropertyAnimatorAnimate.setInterpolator(TileItemAnimator.f26456m);
                    viewPropertyAnimatorAnimate.alpha(1.0f).setDuration(tileItemAnimator.getAddDuration()).setListener(new Bi.c(view, viewPropertyAnimatorAnimate, viewHolder, tileItemAnimator)).start();
                }
                arrayList.clear();
                tileItemAnimator.e.remove(arrayList);
                return;
            case 2:
                String str2 = (String) this.b;
                i.b bVar = (i.b) this.f4c;
                try {
                    try {
                        Request requestBuild = new Request.Builder().url(str2).head().build();
                        OkHttpClient okHttpClient = L9.i.f4837f;
                        responseExecute = okHttpClient.newCall(requestBuild).execute();
                        if (responseExecute.code() == 405) {
                            responseExecute = okHttpClient.newCall(requestBuild.newBuilder().get().build()).execute();
                        }
                        if (responseExecute.isSuccessful()) {
                            String strHeader = responseExecute.header("Content-Length");
                            Objects.requireNonNull(strHeader);
                            bVar.a(Long.valueOf(Long.parseLong(strHeader)));
                        } else {
                            Log.e("CloudWmUtils", "request " + str2 + " failed, errorCode: " + responseExecute.code(), new Object[0]);
                        }
                    } catch (Exception e) {
                        Log.e("CloudWmUtils", "request " + str2 + " failed, exception: " + e, new Object[0]);
                    }
                    C1113c.b(responseExecute);
                    return;
                } catch (Throwable th2) {
                    C1113c.b(null);
                    throw th2;
                }
            case 3:
                C0951s c0951s = (C0951s) this.b;
                c0951s.getClass();
                StringBuilder sb2 = new StringBuilder("Remove extra renderer ");
                Me.t tVar = (Me.t) this.f4c;
                sb2.append(tVar);
                LogRE.d("PreviewRenderer", sb2.toString());
                tVar.d();
                c0951s.f5553t.remove(tVar);
                tVar.f5555a = false;
                return;
            case 4:
                SidecarWindowBackend.WindowLayoutChangeCallbackWrapper.m25accept$lambda0((SidecarWindowBackend.WindowLayoutChangeCallbackWrapper) this.b, (WindowLayoutInfo) this.f4c);
                return;
            case 5:
                FragmentBottomIntentDone fragmentBottomIntentDone = (FragmentBottomIntentDone) this.b;
                Bitmap bitmap = (Bitmap) this.f4c;
                fragmentBottomIntentDone.getClass();
                int width = bitmap.getWidth();
                int height = bitmap.getHeight();
                if (!C3290b.b()) {
                    Rect rectF = com.android.camera.data.data.v.f();
                    int iWidth = (int) (((rectF.width() * 1.0f) / width) * height);
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) fragmentBottomIntentDone.f13324h.getLayoutParams();
                    layoutParams.width = rectF.width();
                    layoutParams.height = iWidth;
                    layoutParams.topMargin = rectF.top;
                    layoutParams.leftMargin = C3290b.b0() ? 0 : rectF.left;
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) fragmentBottomIntentDone.f13326j.getLayoutParams();
                    layoutParams2.topMargin = ((iWidth / 2) + rectF.top) - (layoutParams2.height / 2);
                    ((FrameLayout.LayoutParams) fragmentBottomIntentDone.f13327k.getLayoutParams()).topMargin = layoutParams.topMargin;
                }
                int width2 = bitmap.getWidth();
                int height2 = bitmap.getHeight();
                if (!C3290b.b()) {
                    Rect rectF2 = com.android.camera.data.data.v.f();
                    int iWidth2 = (int) (((rectF2.width() * 1.0f) / width2) * height2);
                    FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) fragmentBottomIntentDone.f13325i.getLayoutParams();
                    layoutParams3.width = rectF2.width();
                    layoutParams3.height = iWidth2;
                    layoutParams3.topMargin = rectF2.top;
                    layoutParams3.leftMargin = C3290b.b0() ? 0 : rectF2.left;
                }
                fragmentBottomIntentDone.f13324h.setImageBitmap(bitmap);
                fragmentBottomIntentDone.f13324h.setVisibility(0);
                fragmentBottomIntentDone.f13324h.setClickable(true);
                fragmentBottomIntentDone.f13324h.setOnLongClickListener(fragmentBottomIntentDone.new a());
                fragmentBottomIntentDone.f13324h.setOnTouchListener(fragmentBottomIntentDone.new b());
                fragmentBottomIntentDone.f13324h.setAccessibilityDelegate(new FragmentBottomIntentDone.c());
                if (Z.a.f().f21573r == 2) {
                    Y.d.f10231c.c(fragmentBottomIntentDone.f13326j, R.drawable.bg_thumbnail_background_full, R.color.fullscreen_prime, false);
                    Yb.e.a(fragmentBottomIntentDone.f13326j);
                    return;
                }
                return;
            case 6:
                if (((FragmentTopMenu) this.b).isAdded()) {
                    ((ViewGroup) this.f4c).sendAccessibilityEvent(128);
                    return;
                }
                return;
            case 7:
                ((Camera2Module) this.b).lambda$updateDecodePreview$38((AbstractC0984a) this.f4c);
                return;
            case 8:
                ((FragmentCinemasterProcess) this.b).lambda$showRotateToast$23((String) this.f4c);
                return;
            case 9:
                ((DrmSessionEventListener.EventDispatcher) this.b).lambda$drmKeysRestored$3((DrmSessionEventListener) this.f4c);
                return;
            case 10:
                ((NetworkTypeObserver) this.b).lambda$register$0((NetworkTypeObserver.Listener) this.f4c);
                return;
            case 11:
                String str3 = GalleryContainerManager.f15485s;
                GalleryContainerManager galleryContainerManager = (GalleryContainerManager) this.b;
                galleryContainerManager.getClass();
                String str4 = GalleryContainerManager.f15485s;
                Log.d(str4, "showDeleteDialog onClick positive", new Object[0]);
                galleryContainerManager.b();
                com.android.camera.litegallery.a aVar = (com.android.camera.litegallery.a) this.f4c;
                int iC = galleryContainerManager.c(aVar);
                Log.d(str4, C0644w3.i("deleteItem positionInList: ", iC), new Object[0]);
                ?? r62 = galleryContainerManager.f15492i;
                if (r62 != 0) {
                    r62.fa(iC);
                }
                galleryContainerManager.f15487a.remove(aVar);
                galleryContainerManager.b.remove(aVar);
                galleryContainerManager.j(aVar, true);
                Optional.ofNullable(galleryContainerManager.f15492i).filter(new U1.f(galleryContainerManager, 3)).ifPresent(new C2621b(7));
                try {
                    (objArr == true ? 1 : 0).getContentResolver();
                    throw null;
                } catch (Exception e2) {
                    Log.w(str4, S.h(e2, new StringBuilder("deleteItem e:")), new Object[0]);
                    return;
                }
            case 12:
                C3080c c3080c = (C3080c) this.b;
                Runnable runnable = (Runnable) this.f4c;
                if (runnable != null) {
                    c3080c.getClass();
                    runnable.run();
                }
                StringBuilder sb3 = new StringBuilder("commit done,  cfs: ");
                SparseArray<List<T.c>> sparseArray = c3080c.f27055c.f27070c;
                WeakReference<FragmentActivity> weakReference = c3080c.f27057g;
                sb3.append(o3.u.b(sparseArray, c3080c.f27056f, weakReference.get()));
                sb3.append(" hide owner: ");
                SparseArray<Set<Integer>> sparseArray2 = c3080c.f27058h;
                FragmentActivity fragmentActivity = weakReference.get();
                if (sparseArray2 == null || sparseArray2.size() <= 0) {
                    string = "{}";
                } else {
                    SparseArray<Set<Integer>> sparseArrayClone = sparseArray2.clone();
                    int size = sparseArrayClone.size();
                    StringBuilder sb4 = new StringBuilder(size * 28);
                    sb4.append('{');
                    for (int i11 = 0; i11 < size; i11++) {
                        o3.u.a(c3080c.f27056f, fragmentActivity, size, sb4, i11, sparseArrayClone.keyAt(i11), sparseArrayClone.valueAt(i11));
                    }
                    sb4.append('}');
                    string = sb4.toString();
                }
                sb3.append(string);
                Log.v(c3080c.f27054a, sb3.toString());
                return;
            case 13:
                Iterator it = ((ob.q) this.b).b.iterator();
                while (it.hasNext()) {
                    ((ob.k) it.next()).onServerAcceptInvite((String) this.f4c);
                }
                return;
            default:
                Drawable drawableG = Zh.d.g((Context) this.f4c, android.R.attr.homeAsUpIndicator);
                AppCompatImageView appCompatImageView = (AppCompatImageView) this.b;
                appCompatImageView.setImageDrawable(drawableG);
                Folme.useAt(appCompatImageView).hover().setFeedbackRadius(60.0f);
                Folme.useAt(appCompatImageView).hover().setEffect(IHoverStyle.HoverEffect.FLOATED_WRAPPED).handleHoverOf((View) appCompatImageView.getParent(), new AnimConfig[0]);
                return;
        }
    }
}
