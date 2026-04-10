package com.android.camera.litegallery;

import A.C0644w3;
import A.S;
import Ui.f;
import V2.c;
import Xe.m;
import Zg.d;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewGroupOverlay;
import android.view.ViewTreeObserver;
import android.view.animation.AlphaAnimation;
import android.view.animation.AnimationSet;
import android.view.animation.ScaleAnimation;
import android.view.animation.TranslateAnimation;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.MainThread;
import androidx.core.view.GravityCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import androidx.view.LifecycleOwner;
import androidx.view.OnBackPressedCallback;
import androidx.view.OnBackPressedDispatcher;
import com.android.camera.fragment.BaseFragment;
import com.android.camera.litegallery.GalleryContainerManager;
import com.android.camera.log.Log;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.xiaomi.camera.base.ui.fragments.BaseFragmentV2;
import com.xiaomi.onetrack.api.al;
import java.util.ArrayList;
import java.util.LinkedList;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import m3.AnimationAnimationListenerC2953e;
import m3.C2950b;
import m3.C2951c;
import m3.C2952d;
import m3.g;
import m3.o;
import m3.s;
import m3.t;
import m3.u;
import m3.v;
import m3.w;
import m3.x;
import micamx.compat.ui.widget.bar.MixBar;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000©\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003*\u0001(\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010*\u001a\u00020\tH\u0016J\b\u0010+\u001a\u00020\u001cH\u0014J\u0010\u0010.\u001a\u00020\n2\u0006\u0010/\u001a\u00020\fH\u0014J\u0010\u00100\u001a\u00020\t2\u0006\u00101\u001a\u00020\u001cH\u0002J\u0010\u00102\u001a\u00020\n2\u0006\u00101\u001a\u00020\u001cH\u0002J\b\u00103\u001a\u00020\nH\u0002J\b\u00104\u001a\u00020\nH\u0002J\b\u00105\u001a\u00020\nH\u0002J\u0012\u00106\u001a\u00020\n2\b\u00107\u001a\u0004\u0018\u000108H\u0016J\b\u00109\u001a\u00020\nH\u0016J\b\u0010:\u001a\u00020\nH\u0016J\b\u0010;\u001a\u00020\nH\u0016J\b\u0010<\u001a\u00020\nH\u0016J\b\u0010=\u001a\u00020\nH\u0016J\u001a\u0010>\u001a\u00020\n2\u0006\u0010?\u001a\u00020\f2\b\u00107\u001a\u0004\u0018\u000108H\u0016J\u0018\u0010@\u001a\u00020\n2\u0006\u00101\u001a\u00020\u001c2\u0006\u0010A\u001a\u00020BH\u0016J\u0010\u0010C\u001a\u00020B2\u0006\u00101\u001a\u00020\u001cH\u0002J\b\u0010D\u001a\u00020\nH\u0002J\u0010\u0010E\u001a\u00020\n2\u0006\u00101\u001a\u00020\u001cH\u0002J\u0018\u0010F\u001a\u00020\n2\u0006\u00101\u001a\u00020\u001c2\u0006\u0010A\u001a\u00020BH\u0017J\u0010\u0010G\u001a\u00020\n2\u0006\u00101\u001a\u00020\u001cH\u0016J\u0010\u0010H\u001a\u00020\n2\u0006\u0010I\u001a\u00020\u001cH\u0016J\b\u0010J\u001a\u00020\nH\u0016J\b\u0010K\u001a\u00020\nH\u0016J\u0010\u0010L\u001a\u00020\n2\u0006\u0010M\u001a\u00020NH\u0016J\b\u0010O\u001a\u00020\nH\u0003J\b\u0010P\u001a\u00020\nH\u0002J\u0018\u0010Q\u001a\u00020\n2\u0006\u0010R\u001a\u00020S2\u0006\u0010T\u001a\u00020\fH\u0002J\u0010\u0010U\u001a\u00020\n2\u0006\u0010V\u001a\u00020WH\u0002J\u001c\u0010X\u001a\u000e\u0012\u0004\u0012\u00020Z\u0012\u0004\u0012\u00020Z0Y2\u0006\u0010V\u001a\u00020WH\u0002J\u0018\u0010[\u001a\u00020\n2\u0006\u0010R\u001a\u00020S2\u0006\u0010?\u001a\u00020\fH\u0002J\b\u0010\\\u001a\u00020\nH\u0002R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001b\u001a\u00020\u001c8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u0016\u0010\u001f\u001a\u0004\u0018\u00010 8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u000e\u0010#\u001a\u00020$X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020&X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010'\u001a\u00020(X\u0082\u0004¢\u0006\u0004\n\u0002\u0010)R\u0014\u0010,\u001a\u00020\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b-\u0010\u001e¨\u0006]"}, d2 = {"Lcom/android/camera/litegallery/FragmentGallery2;", "Lcom/android/camera/fragment/BaseFragment;", "Lcom/android/camera/litegallery/GalleryContainerManager$Listener;", "<init>", "()V", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "updater", "Lkotlin/Function1;", "", "", "galleryContent", "Landroid/view/View;", "mixBar", "Lmicamx/compat/ui/widget/bar/MixBar;", "gallery2Empty", "Landroid/widget/TextView;", "linearLayoutManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "galleryAdapter", "Lcom/android/camera/litegallery/GalleryAdapter;", "containerManager", "Lcom/android/camera/litegallery/GalleryContainerManager;", "snapHelper", "Landroidx/recyclerview/widget/PagerSnapHelper;", "galleryItemAnimator", "Lcom/android/camera/litegallery/GalleryItemAnimator;", "currentPosition", "", "getCurrentPosition", "()I", "currentItemPara", "Lcom/android/camera/litegallery/GalleryInnerItemPara;", "getCurrentItemPara", "()Lcom/android/camera/litegallery/GalleryInnerItemPara;", "onScrollListener", "Landroidx/recyclerview/widget/RecyclerView$OnScrollListener;", "onGlobalLayoutListener", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "onChildAttachStateChangeListener", "com/android/camera/litegallery/FragmentGallery2$onChildAttachStateChangeListener$1", "Lcom/android/camera/litegallery/FragmentGallery2$onChildAttachStateChangeListener$1;", "getLogTag", "getLayoutResourceId", "fragmentId", "getFragmentId", "initView", "v", "getCurrentPositionText", "position", "updateCurrentPositionText", "handleOnBackPressed", "handleOnSharePressed", "handleOnDeletePressed", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "onStart", "onStop", "onResume", "onPause", "onViewCreated", al.f19795ah, "onRealJpegLoadSuccess", "needScroll", "", "isNeedScroll", "dynamicAdjustRecycleView", "managerSmoothScrollToPosition", "onNewGalleryInnerItemArrived", "notifyItemRemoved", "notifyItemAllRemoved", "itemCount", "notifyItemsEmpty", "notifyCheckValidDone", "gotoGallery", "uri", "Landroid/net/Uri;", "initActionBar", "startAnimation", "startThumbAnimation", "viewGroupOverlay", "Landroid/view/ViewGroupOverlay;", "thumbOverlay", "startGalleryContentAnimation", "location", "", "getFromXYDelta", "Lkotlin/Pair;", "", "startSelfieContentAnimation", "startActionBarAnimation", "litegallery_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FragmentGallery2 extends BaseFragment implements GalleryContainerManager.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public RecyclerView f15468a;
    public c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public View f15469c;
    public MixBar d;
    public TextView e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public LinearLayoutManager f15470f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public GalleryAdapter f15471g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public GalleryContainerManager f15472h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public PagerSnapHelper f15473i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public AnonymousClass2 f15474j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final FragmentGallery2$onScrollListener$1 f15475k = new RecyclerView.OnScrollListener() { // from class: com.android.camera.litegallery.FragmentGallery2$onScrollListener$1
        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public final void onScrollStateChanged(RecyclerView recyclerView, int newState) {
            l.f(recyclerView, "recyclerView");
            FragmentGallery2 fragmentGallery2 = this.f15481a;
            Log.d(((BaseFragmentV2) fragmentGallery2).TAG, C0644w3.i("onScrollStateChanged newState: ", newState), new Object[0]);
            fragmentGallery2.Td(fragmentGallery2.Zc());
        }
    };

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final a f15476l = new a();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final FragmentGallery2$onChildAttachStateChangeListener$1 f15477m = new RecyclerView.OnChildAttachStateChangeListener() { // from class: com.android.camera.litegallery.FragmentGallery2$onChildAttachStateChangeListener$1
        @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
        public final void onChildViewAttachedToWindow(View view) {
            l.f(view, "view");
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
        public final void onChildViewDetachedFromWindow(View view) {
            l.f(view, "view");
            RecyclerView recyclerView = this.f15480a.f15468a;
            RecyclerView.ViewHolder childViewHolder = recyclerView != null ? recyclerView.getChildViewHolder(view) : null;
            RecyclerBaseItemHolder recyclerBaseItemHolder = childViewHolder instanceof RecyclerBaseItemHolder ? (RecyclerBaseItemHolder) childViewHolder : null;
            if (recyclerBaseItemHolder != null) {
                recyclerBaseItemHolder.a();
            }
        }
    };

    public static final class a implements ViewTreeObserver.OnGlobalLayoutListener {
        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            ViewTreeObserver viewTreeObserver;
            FragmentGallery2 fragmentGallery2 = FragmentGallery2.this;
            Log.d(((BaseFragmentV2) fragmentGallery2).TAG, "onGlobalLayout", new Object[0]);
            RecyclerView recyclerView = fragmentGallery2.f15468a;
            if (recyclerView != null && (viewTreeObserver = recyclerView.getViewTreeObserver()) != null) {
                viewTreeObserver.removeOnGlobalLayoutListener(this);
            }
            fragmentGallery2.Ac();
        }
    }

    public final void Ac() {
        GalleryContainerManager galleryContainerManager = this.f15472h;
        l.c(galleryContainerManager);
        if (galleryContainerManager.f15487a.size() == 0) {
            TextView textView = this.e;
            if (textView != null) {
                textView.setVisibility(0);
            }
            RecyclerView recyclerView = this.f15468a;
            if (recyclerView != null) {
                recyclerView.setVisibility(4);
            }
        } else {
            TextView textView2 = this.e;
            if (textView2 != null) {
                textView2.setVisibility(4);
            }
            RecyclerView recyclerView2 = this.f15468a;
            if (recyclerView2 != null) {
                recyclerView2.setVisibility(0);
            }
        }
        Gd();
    }

    @Override // com.android.camera.litegallery.GalleryContainerManager.a
    public final void E9(Uri uri) {
        l.f(uri, "uri");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v5, types: [micamx.compat.ui.widget.bar.MixBar] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Object, micamx.compat.ui.widget.bar.MixBar$a] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @SuppressLint({"UseCompatLoadingForDrawables"})
    public final void Gd() {
        c cVar;
        ArrayList arrayListC;
        ?? r12;
        Drawable drawable = getResources().getDrawable(u.gallery2_back, null);
        String string = getResources().getString(x.dialog_button_back);
        l.e(string, "getString(...)");
        d dVar = new d(drawable, null, string, GravityCompat.START, 0, new C2952d(0, this, FragmentGallery2.class, "handleOnBackPressed", "handleOnBackPressed()V", 0), 2974);
        GalleryContainerManager galleryContainerManager = this.f15472h;
        l.c(galleryContainerManager);
        if (galleryContainerManager.f15487a.size() == 0) {
            cVar = null;
            arrayListC = m.C(dVar);
        } else {
            d dVar2 = new d(null, ud(Zc()), ud(Zc()), 17, 0, null, 3997);
            Drawable drawable2 = getResources().getDrawable(u.gallery2_share, null);
            String string2 = getResources().getString(x.share);
            l.e(string2, "getString(...)");
            cVar = null;
            d dVar3 = new d(drawable2, null, string2, GravityCompat.END, 1, new C2950b(0, this, FragmentGallery2.class, "handleOnSharePressed", "handleOnSharePressed()V", 0), 2846);
            Drawable drawable3 = getResources().getDrawable(u.gallery2_delete, null);
            String string3 = getResources().getString(x.gallery_delete_dialog_title);
            l.e(string3, "getString(...)");
            arrayListC = m.C(dVar, dVar2, dVar3, new d(drawable3, null, string3, GravityCompat.END, 0, new C2951c(0, this, FragmentGallery2.class, "handleOnDeletePressed", "handleOnDeletePressed()V", 0), 2846));
        }
        Context context = getContext();
        ?? cVar2 = context != null ? new micamx.compat.ui.widget.bar.c(context, arrayListC) : cVar;
        if (cVar2 != 0 && (r12 = this.d) != 0) {
            r12.setAdapter(cVar2);
        }
        if (arrayListC.size() > 1) {
            cVar = new c(cVar2, 2);
        }
        this.b = cVar;
    }

    @Override // com.android.camera.litegallery.GalleryContainerManager.a
    public final void K9(int i10, boolean z4) {
        RecyclerView recyclerView;
        Log.d(this.TAG, C0644w3.i("onRealJpegLoadSuccess position = ", i10), new Object[0]);
        GalleryContainerManager galleryContainerManager = this.f15472h;
        l.c(galleryContainerManager);
        int iE = galleryContainerManager.e(i10);
        GalleryAdapter galleryAdapter = this.f15471g;
        l.c(galleryAdapter);
        galleryAdapter.notifyItemChanged(iE, Boolean.TRUE);
        if (z4) {
            LinearLayoutManager linearLayoutManager = this.f15470f;
            l.c(linearLayoutManager);
            if (iE >= linearLayoutManager.findFirstVisibleItemPosition() || (recyclerView = this.f15468a) == null) {
                return;
            }
            recyclerView.scrollToPosition(iE);
        }
    }

    @Override // com.android.camera.litegallery.GalleryContainerManager.a
    public final void S(int i10) {
        GalleryAdapter galleryAdapter = this.f15471g;
        if (galleryAdapter != null) {
            galleryAdapter.notifyItemRangeRemoved(0, i10);
        }
    }

    public final void Td(int i10) {
        c cVar;
        if (i10 == -1 || (cVar = this.b) == null) {
            return;
        }
        cVar.invoke(ud(i10));
    }

    @Override // com.android.camera.litegallery.GalleryContainerManager.a
    @MainThread
    public final void U7(int i10, boolean z4) {
        RecyclerView recyclerView;
        Log.d(this.TAG, C0644w3.i("onNewGalleryInnerItemArrived positionInList: ", i10), new Object[0]);
        GalleryContainerManager galleryContainerManager = this.f15472h;
        l.c(galleryContainerManager);
        int iE = galleryContainerManager.e(i10);
        AnonymousClass2 anonymousClass2 = this.f15474j;
        l.c(anonymousClass2);
        anonymousClass2.endAnimations();
        Ac();
        if (z4 && iE == 0 && (recyclerView = this.f15468a) != null) {
            recyclerView.scrollToPosition(iE);
        }
        GalleryAdapter galleryAdapter = this.f15471g;
        l.c(galleryAdapter);
        galleryAdapter.notifyItemInserted(iE);
        Td(iE);
    }

    public final int Zc() {
        View viewFindSnapView;
        PagerSnapHelper pagerSnapHelper = this.f15473i;
        if (pagerSnapHelper != null && (viewFindSnapView = pagerSnapHelper.findSnapView(this.f15470f)) != null) {
            RecyclerView recyclerView = this.f15468a;
            Integer numValueOf = recyclerView != null ? Integer.valueOf(recyclerView.getChildAdapterPosition(viewFindSnapView)) : null;
            if (numValueOf != null) {
                return numValueOf.intValue();
            }
        }
        return -1;
    }

    @Override // com.android.camera.litegallery.GalleryContainerManager.a
    public final void fa(int i10) {
        GalleryContainerManager galleryContainerManager = this.f15472h;
        l.c(galleryContainerManager);
        int iE = galleryContainerManager.e(i10);
        GalleryAdapter galleryAdapter = this.f15471g;
        l.c(galleryAdapter);
        galleryAdapter.notifyItemRemoved(iE);
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public final int getB() {
        return 3270;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return w.fragment_gallery2;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    public final String getLogTag() {
        return "FragmentGallery2";
    }

    /* JADX WARN: Type inference failed for: r6v7, types: [com.android.camera.litegallery.FragmentGallery2$initView$2] */
    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public final void initView(View v2) {
        l.f(v2, "v");
        Log.d(this.TAG, "initView", new Object[0]);
        super.initView(v2);
        provideAnimateElement(this.mCurrentMode, null, 2);
        this.f15469c = v2.findViewById(v.gallery_content);
        this.d = (MixBar) v2.findViewById(v.action_bar);
        TextView textView = (TextView) v2.findViewById(v.gallery2_empty);
        textView.setTypeface(Typeface.create(Typeface.create("mipro-regular", 0), 330, false));
        this.e = textView;
        this.f15468a = (RecyclerView) v2.findViewById(v.list_item_recycler);
        this.f15472h = GalleryContainerManager.d();
        this.f15470f = new LinearLayoutManager(getActivity(), 0, false);
        this.f15473i = new PagerSnapHelper();
        this.f15471g = new GalleryAdapter(getActivity(), this.f15470f, o.b);
        this.f15474j = new GalleryItemAnimator() { // from class: com.android.camera.litegallery.FragmentGallery2.initView.2
            @Override // com.android.camera.litegallery.GalleryItemAnimator, androidx.recyclerview.widget.SimpleItemAnimator
            public final void onRemoveFinished(RecyclerView.ViewHolder item) {
                super.onRemoveFinished(item);
                FragmentGallery2 fragmentGallery2 = FragmentGallery2.this;
                fragmentGallery2.Td(fragmentGallery2.Zc());
            }
        };
        RecyclerView recyclerView = this.f15468a;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(this.f15470f);
            RecyclerView.ItemAnimator itemAnimator = recyclerView.getItemAnimator();
            SimpleItemAnimator simpleItemAnimator = itemAnimator instanceof SimpleItemAnimator ? (SimpleItemAnimator) itemAnimator : null;
            if (simpleItemAnimator != null) {
                simpleItemAnimator.setSupportsChangeAnimations(false);
            }
            recyclerView.setItemAnimator(this.f15474j);
        }
        PagerSnapHelper pagerSnapHelper = this.f15473i;
        if (pagerSnapHelper != null) {
            pagerSnapHelper.attachToRecyclerView(this.f15468a);
        }
        Gd();
    }

    @Override // com.android.camera.litegallery.GalleryContainerManager.a
    public final void n3() {
        Log.d(this.TAG, "notifyCheckValidDone", new Object[0]);
        RecyclerView recyclerView = this.f15468a;
        if (recyclerView != null) {
            recyclerView.setAdapter(this.f15471g);
        }
        Ac();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Log.d(this.TAG, "onCreate", new Object[0]);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        Log.d(this.TAG, "onDestroy", new Object[0]);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        Log.d(this.TAG, "onPause", new Object[0]);
        RecyclerView recyclerView = this.f15468a;
        if (recyclerView != null) {
            recyclerView.removeOnScrollListener(this.f15475k);
            recyclerView.removeOnChildAttachStateChangeListener(this.f15477m);
            recyclerView.getViewTreeObserver().removeOnGlobalLayoutListener(this.f15476l);
        }
    }

    @Override // com.android.camera.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        Log.d(this.TAG, "onResume", new Object[0]);
        RecyclerView recyclerView = this.f15468a;
        if (recyclerView != null) {
            recyclerView.addOnScrollListener(this.f15475k);
            recyclerView.addOnChildAttachStateChangeListener(this.f15477m);
            recyclerView.getViewTreeObserver().addOnGlobalLayoutListener(this.f15476l);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        Log.d(this.TAG, "onStart", new Object[0]);
        GalleryContainerManager galleryContainerManager = this.f15472h;
        if (galleryContainerManager != null) {
            galleryContainerManager.a(this);
        }
        GalleryContainerManager.d().f15496m = true;
        GalleryContainerManager.d().o();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        Log.d(this.TAG, "onStop", new Object[0]);
        GalleryContainerManager galleryContainerManager = this.f15472h;
        if (galleryContainerManager != null) {
            galleryContainerManager.a(null);
        }
        RecyclerView recyclerView = this.f15468a;
        if (recyclerView != null) {
            recyclerView.setAdapter(null);
        }
        GalleryContainerManager.d().f15496m = false;
        GalleryContainerManager.d().o();
    }

    @Override // com.android.camera.fragment.BaseFragment, com.android.camera.fragment.AbstractFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle savedInstanceState) {
        ImageView imageView;
        View viewFindViewById;
        View rootView;
        Resources resources;
        View rootView2;
        Resources resources2;
        l.f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            OnBackPressedDispatcher onBackPressedDispatcher = activity.getOnBackPressedDispatcher();
            LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
            l.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            onBackPressedDispatcher.addCallback(viewLifecycleOwner, new OnBackPressedCallback() { // from class: com.android.camera.litegallery.FragmentGallery2$onViewCreated$1$1
                {
                    super(true);
                }

                @Override // androidx.view.OnBackPressedCallback
                public final void handleOnBackPressed() {
                    FragmentGallery2 fragmentGallery2 = this.f15482a;
                    FragmentActivity activity2 = fragmentGallery2.getActivity();
                    if (activity2 != null) {
                        Xb.u.c(activity2.getSupportFragmentManager(), fragmentGallery2.getFragmentTag());
                    }
                }
            });
        }
        if (GalleryContainerManager.d().f15487a.size() == 0) {
            return;
        }
        View view2 = getView();
        int identifier = -1;
        if (view2 == null || (rootView2 = view2.getRootView()) == null) {
            imageView = null;
        } else {
            Context context = getContext();
            String str = g.f24032a;
            imageView = (ImageView) rootView2.findViewById((context == null || (resources2 = context.getResources()) == null) ? -1 : resources2.getIdentifier("v9_thumbnail_image", TtmlNode.ATTR_ID, context.getPackageName()));
        }
        View view3 = getView();
        if (view3 == null || (rootView = view3.getRootView()) == null) {
            viewFindViewById = null;
        } else {
            Context context2 = getContext();
            String str2 = g.f24032a;
            if (context2 != null && (resources = context2.getResources()) != null) {
                identifier = resources.getIdentifier("ll_selfie_content", TtmlNode.ATTR_ID, context2.getPackageName());
            }
            viewFindViewById = rootView.findViewById(identifier);
        }
        View view4 = getView();
        ViewGroup viewGroup = view4 instanceof ViewGroup ? (ViewGroup) view4 : null;
        ViewGroupOverlay overlay = viewGroup != null ? viewGroup.getOverlay() : null;
        if (imageView != null) {
            String str3 = g.f24032a;
            if (imageView.getWidth() <= 0 || imageView.getHeight() <= 0 || viewFindViewById == null || viewFindViewById.getWidth() <= 0 || viewFindViewById.getHeight() <= 0 || overlay == null) {
                return;
            }
            s sVarB = g.b(imageView);
            ImageView imageView2 = sVarB.f24047a;
            overlay.add(imageView2);
            AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
            alphaAnimation.setDuration(200L);
            alphaAnimation.setInterpolator(new f());
            ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, 0.9f, 1.0f, 0.9f, 1, 0.5f, 1, 0.5f);
            scaleAnimation.setDuration(200L);
            scaleAnimation.setInterpolator(new Ui.g());
            AnimationSet animationSet = new AnimationSet(false);
            animationSet.addAnimation(alphaAnimation);
            animationSet.addAnimation(scaleAnimation);
            animationSet.setAnimationListener(new m3.f(imageView2));
            imageView2.clearAnimation();
            imageView2.startAnimation(animationSet);
            AlphaAnimation alphaAnimation2 = new AlphaAnimation(0.0f, 1.0f);
            alphaAnimation2.setDuration(360L);
            ScaleAnimation scaleAnimation2 = new ScaleAnimation(0.5f, 1.0f, 0.5f, 1.0f, 1, 1.0f, 1, 0.0f);
            scaleAnimation2.setDuration(360L);
            int dimensionPixelSize = getResources().getDimensionPixelSize(t.gallery2_content_top_margin);
            int[] iArr = sVarB.b;
            int i10 = iArr[0];
            int i11 = iArr[1];
            LinkedList linkedList = GalleryContainerManager.d().f15487a;
            l.e(linkedList, "getAllItems(...)");
            com.android.camera.litegallery.a aVar = (com.android.camera.litegallery.a) Xe.u.c0(linkedList);
            float width = aVar.f15539f.getWidth();
            float height = aVar.f15539f.getHeight();
            float dimensionPixelSize2 = getResources().getDimensionPixelSize(t.gallery2_current_item_height);
            float f10 = 0.75f * dimensionPixelSize2;
            float fMin = Math.min(f10 / width, dimensionPixelSize2 / height);
            float f11 = width * fMin;
            float f12 = dimensionPixelSize2 - (height * fMin);
            float f13 = 2;
            TranslateAnimation translateAnimation = new TranslateAnimation(i10 - (f10 - ((f10 - f11) / f13)), 0.0f, i11 - (dimensionPixelSize + (f12 / f13)), 0.0f);
            translateAnimation.setDuration(360L);
            AnimationSet animationSet2 = new AnimationSet(true);
            animationSet2.setInterpolator(new Ui.g());
            animationSet2.setStartOffset(150L);
            animationSet2.addAnimation(alphaAnimation2);
            animationSet2.addAnimation(scaleAnimation2);
            animationSet2.addAnimation(translateAnimation);
            View view5 = this.f15469c;
            l.c(view5);
            view5.clearAnimation();
            View view6 = this.f15469c;
            l.c(view6);
            view6.startAnimation(animationSet2);
            ImageView imageView3 = g.b(viewFindViewById).f24047a;
            overlay.add(imageView3);
            AlphaAnimation alphaAnimation3 = new AlphaAnimation(1.0f, 0.0f);
            alphaAnimation3.setDuration(100L);
            alphaAnimation3.setInterpolator(new f());
            alphaAnimation3.setStartOffset(150L);
            alphaAnimation3.setAnimationListener(new AnimationAnimationListenerC2953e(overlay));
            imageView3.clearAnimation();
            imageView3.startAnimation(alphaAnimation3);
            AlphaAnimation alphaAnimation4 = new AlphaAnimation(0.0f, 1.0f);
            alphaAnimation4.setDuration(360L);
            alphaAnimation4.setStartOffset(250L);
            MixBar mixBar = this.d;
            l.c(mixBar);
            mixBar.clearAnimation();
            MixBar mixBar2 = this.d;
            l.c(mixBar2);
            mixBar2.startAnimation(alphaAnimation4);
        }
    }

    public final String ud(int i10) {
        if (i10 != -1) {
            GalleryAdapter galleryAdapter = this.f15471g;
            if ((galleryAdapter != null ? galleryAdapter.f15483a.size() : 0) > 0) {
                GalleryAdapter galleryAdapter2 = this.f15471g;
                l.c(galleryAdapter2);
                return S.f(i10 + 1, "/", galleryAdapter2.f15483a.size());
            }
        }
        return "";
    }

    @Override // com.android.camera.litegallery.GalleryContainerManager.a
    public final void v9() {
        Ac();
    }
}
