package com.xiaomi.camera.base.ui.fragments;

import F1.y;
import M.g;
import V3.InterfaceC1072h;
import V3.Y;
import We.f;
import We.s;
import Xb.G;
import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.annotation.CallSuper;
import androidx.annotation.IdRes;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.view.ViewModelProvider;
import androidx.view.ViewModelStore;
import androidx.view.viewmodel.CreationExtras;
import com.android.camera.fragment.AbstractFragment;
import com.android.camera.fragment.InterfaceC1480a;
import com.android.camera.log.Log;
import com.xiaomi.camera.base.viewmodels.CameraMainViewModel;
import com.xiaomi.onetrack.api.al;
import io.reactivex.Completable;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;
import k3.j;
import kotlin.Metadata;
import kotlin.jvm.internal.D;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.l;
import lf.InterfaceC2906a;
import n2.C2995a;
import w7.C3593b;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\"\u001a\u00020\u0005H&J\u0006\u0010#\u001a\u00020\u0005J\u0010\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'H\u0016J\b\u0010(\u001a\u00020%H\u0016J\b\u0010)\u001a\u00020\rH\u0014J$\u0010*\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010'2\b\u0010+\u001a\u0004\u0018\u00010,2\u0006\u0010-\u001a\u00020.H\u0016J\u0010\u0010/\u001a\u00020%2\u0006\u00100\u001a\u000201H\u0015J\u0012\u00102\u001a\u00020%2\b\u00103\u001a\u0004\u0018\u000101H\u0017J&\u00104\u001a\u0002012\b\u00103\u001a\u0004\u0018\u0001012\b\b\u0001\u00105\u001a\u00020\u00182\b\b\u0001\u00106\u001a\u00020\u0018H\u0004J\b\u00107\u001a\u00020\rH\u0016J\b\u00108\u001a\u00020\rH\u0016J \u00109\u001a\u00020%2\u000e\u0010:\u001a\n\u0012\u0004\u0012\u000201\u0018\u00010;2\u0006\u0010<\u001a\u00020\u0018H\u0016J(\u0010=\u001a\u00020%2\u0006\u0010>\u001a\u00020\u00182\u000e\u0010?\u001a\n\u0012\u0004\u0012\u00020@\u0018\u00010;2\u0006\u0010A\u001a\u00020\u0018H\u0017J\u0018\u0010B\u001a\u00020%2\u0006\u0010C\u001a\u00020\u00182\u0006\u0010D\u001a\u00020\u0018H\u0017J\u0010\u0010E\u001a\u00020%2\u0006\u0010F\u001a\u00020\u0018H\u0017J\b\u0010G\u001a\u00020%H\u0016J\u0010\u0010H\u001a\u00020%2\u0006\u0010I\u001a\u00020\rH\u0016J\u0012\u0010J\u001a\u00020%2\b\u0010K\u001a\u0004\u0018\u00010LH\u0015J\b\u0010M\u001a\u00020NH\u0014J\u0010\u0010O\u001a\u00020%2\u0006\u0010P\u001a\u00020\u0018H\u0016J\u0010\u0010Q\u001a\u00020%2\u0006\u0010R\u001a\u00020SH\u0004J\u0010\u0010T\u001a\u00020%2\u0006\u0010R\u001a\u00020SH\u0004R\u0010\u0010\u0004\u001a\u00020\u00058\u0004X\u0085\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0006\u001a\u00020\u00078DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u0014\u0010\f\u001a\u00020\r8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u00020\r8EX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000f\"\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0014\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\r@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000fR\u0018\u0010\u0017\u001a\u00020\u0018X¦\u0004¢\u0006\f\u0012\u0004\b\u0019\u0010\u0003\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001c\u001a\u00020\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!¨\u0006U"}, d2 = {"Lcom/xiaomi/camera/base/ui/fragments/BaseFragmentV2;", "Lcom/android/camera/fragment/AbstractFragment;", "<init>", "()V", "TAG", "", "cameraMainViewModel", "Lcom/xiaomi/camera/base/viewmodels/CameraMainViewModel;", "getCameraMainViewModel", "()Lcom/xiaomi/camera/base/viewmodels/CameraMainViewModel;", "cameraMainViewModel$delegate", "Lkotlin/Lazy;", "supportDelayInflate", "", "getSupportDelayInflate", "()Z", "silentRemove", "isSilentRemove", "setSilentRemove", "(Z)V", "isInflateDelayed", "value", "isInModeChanging", "fragmentId", "", "getFragmentId$annotations", "getFragmentId", "()I", "fragmentInfo", "Lcom/android/camera/bean/FragmentInfo;", "getFragmentInfo", "()Lcom/android/camera/bean/FragmentInfo;", "setFragmentInfo", "(Lcom/android/camera/bean/FragmentInfo;)V", "getLogTag", "getFragmentTag", "onAttach", "", "context", "Landroid/content/Context;", "onDetach", "supportAnimationComposite", "asyncInflater", "viewGroup", "Landroid/view/ViewGroup;", "callback", "Ljava/lang/Runnable;", "initView", "v", "Landroid/view/View;", "delayInflatingViews", al.f19795ah, "inflateViewStub", "stubId", "inflateId", "canProvide", "needViewClear", "provideRotateItem", "pendingRotateItems", "", "degree", "provideAnimateElement", "newMode", "animateInElements", "Lio/reactivex/Completable;", "resetType", "notifyDataChanged", "dataChangeType", "currentMode", "notifyAfterFrameAvailable", "arrivedType", "pendingShow", "pendingGone", NotificationCompat.GROUP_KEY_SILENT, "configFragmentData", "exclusionUiDetail", "Lcom/android/camera/bean/ExclusionUiDetail;", "constructConfigItem", "Lcom/android/camera/bean/BaseConfigItem;", "setLastFragmentInfo", "lastFragmentInfo", "registerBackStack", "handleBackTrace", "Lcom/android/camera/protocol/protocols/HandleBackTrace;", "unRegisterBackStack", "base-module_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class BaseFragmentV2 extends AbstractFragment {
    protected final String TAG = getLogTag();
    private final f cameraMainViewModel$delegate = FragmentViewModelLazyKt.createViewModelLazy(this, D.f23411a.b(CameraMainViewModel.class), new a(), new b(), new c());
    private T.c fragmentInfo = new T.c(0, false, 15);
    private boolean isInModeChanging;
    private boolean isInflateDelayed;
    private boolean silentRemove;

    public static final class a extends Lambda implements InterfaceC2906a<ViewModelStore> {
        public a() {
            super(0);
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.InterfaceC2906a
        public final ViewModelStore invoke() {
            ViewModelStore viewModelStore = BaseFragmentV2.this.requireActivity().getViewModelStore();
            l.e(viewModelStore, "requireActivity().viewModelStore");
            return viewModelStore;
        }
    }

    public static final class b extends Lambda implements InterfaceC2906a<CreationExtras> {
        public b() {
            super(0);
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.InterfaceC2906a
        public final CreationExtras invoke() {
            CreationExtras defaultViewModelCreationExtras = BaseFragmentV2.this.requireActivity().getDefaultViewModelCreationExtras();
            l.e(defaultViewModelCreationExtras, "requireActivity().defaultViewModelCreationExtras");
            return defaultViewModelCreationExtras;
        }
    }

    public static final class c extends Lambda implements InterfaceC2906a<ViewModelProvider.Factory> {
        public c() {
            super(0);
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.InterfaceC2906a
        public final ViewModelProvider.Factory invoke() {
            ViewModelProvider.Factory defaultViewModelProviderFactory = BaseFragmentV2.this.requireActivity().getDefaultViewModelProviderFactory();
            l.e(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    public static /* synthetic */ void getFragmentId$annotations() {
    }

    private final boolean getSupportDelayInflate() {
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.e.getClass();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final s registerBackStack$lambda$1(Y y10, InterfaceC1072h interfaceC1072h) {
        interfaceC1072h.U5(y10);
        return s.f9920a;
    }

    private static final void registerBackStack$lambda$3(Y y10) {
        InterfaceC1072h.f8959J.add(y10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final s unRegisterBackStack$lambda$4(Y y10, InterfaceC1072h interfaceC1072h) {
        interfaceC1072h.v3(y10);
        return s.f9920a;
    }

    private static final void unRegisterBackStack$lambda$6(Y y10) {
        InterfaceC1072h.f8959J.remove(y10);
    }

    @Override // com.android.camera.fragment.AbstractFragment, V3.InterfaceC1061b0
    public void asyncInflater(Context context, ViewGroup viewGroup, Runnable callback) {
        CameraMainViewModel cameraMainViewModel;
        l.f(callback, "callback");
        super.asyncInflater(context, viewGroup, callback);
        if (supportAnimationComposite()) {
            if (canProvide()) {
                cameraMainViewModel = getCameraMainViewModel();
            } else {
                l.d(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                G.a();
                cameraMainViewModel = (CameraMainViewModel) new ViewModelProvider((FragmentActivity) context).get(CameraMainViewModel.class);
            }
            cameraMainViewModel.a().d(getFragmentId(), this);
        }
    }

    @Override // androidx.fragment.app.Fragment, V3.Y
    public boolean canProvide() {
        return isAdded();
    }

    @CallSuper
    public void configFragmentData(T.b bVar) {
        T.a aVarConstructConfigItem = constructConfigItem();
        T.c cVar = this.fragmentInfo;
        cVar.getClass();
        l.f(aVarConstructConfigItem, "<set-?>");
        cVar.d = aVarConstructConfigItem;
    }

    public T.a constructConfigItem() {
        return new T.a(0, 0, 0, true, true, true);
    }

    @CallSuper
    public void delayInflatingViews(View view) {
        this.isInflateDelayed = true;
    }

    public final CameraMainViewModel getCameraMainViewModel() {
        return (CameraMainViewModel) this.cameraMainViewModel$delegate.getValue();
    }

    public abstract int getFragmentId();

    public final T.c getFragmentInfo() {
        return this.fragmentInfo;
    }

    @Override // V3.InterfaceC1061b0
    public final String getFragmentTag() {
        return String.valueOf(getFragmentId());
    }

    public abstract String getLogTag();

    public final View inflateViewStub(View view, @IdRes int stubId, @IdRes int inflateId) {
        View view2 = getView();
        if (view2 != null) {
            view = view2;
        }
        if (!isAdded() || view == null) {
            throw new IllegalStateException(androidx.concurrent.futures.a.g(getFragmentTag(), " didn't added!").toString());
        }
        View viewFindViewById = view.findViewById(inflateId);
        if (viewFindViewById != null) {
            return viewFindViewById;
        }
        View viewInflate = ((ViewStub) view.findViewById(stubId)).inflate();
        l.e(viewInflate, "inflate(...)");
        return viewInflate;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    @CallSuper
    public void initView(View v2) {
        l.f(v2, "v");
        super.initView(v2);
        if (getSupportDelayInflate()) {
            return;
        }
        delayInflatingViews(v2);
    }

    /* JADX INFO: renamed from: isInModeChanging, reason: from getter */
    public final boolean getIsInModeChanging() {
        return this.isInModeChanging;
    }

    /* JADX INFO: renamed from: isSilentRemove, reason: from getter */
    public final boolean getSilentRemove() {
        return this.silentRemove;
    }

    public boolean needViewClear() {
        return false;
    }

    @CallSuper
    public void notifyAfterFrameAvailable(int arrivedType) {
        if (!getSupportDelayInflate() || this.isInflateDelayed) {
            return;
        }
        delayInflatingViews(null);
    }

    @CallSuper
    public void notifyDataChanged(int dataChangeType, int currentMode) {
        this.isInModeChanging = false;
    }

    @Override // com.android.camera.fragment.AbstractFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        l.f(context, "context");
        super.onAttach(context);
        T.b bVar = new T.b();
        this.fragmentInfo.f8495a = getFragmentId();
        configFragmentData(bVar);
        T.c cVar = this.fragmentInfo;
        cVar.getClass();
        cVar.f8496c = bVar;
        HashMap map = C2995a.f26659a;
        int fragmentId = getFragmentId();
        T.c fragmentInfo = this.fragmentInfo;
        l.f(fragmentInfo, "fragmentInfo");
        C2995a.f26659a.put(Integer.valueOf(fragmentId), fragmentInfo);
        if (supportAnimationComposite()) {
            getCameraMainViewModel().a().d(getFragmentId(), this);
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment, androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        if (supportAnimationComposite()) {
            g gVarA = getCameraMainViewModel().a();
            int fragmentId = getFragmentId();
            SparseArray<InterfaceC1480a> sparseArray = gVarA.f5056a;
            if (equals(sparseArray.get(fragmentId))) {
                sparseArray.remove(fragmentId);
            }
            SparseArray<j> sparseArray2 = gVarA.b;
            if (equals(sparseArray2.get(fragmentId))) {
                Log.d("AnimationComposite", "remove, key " + fragmentId + ", value " + this, new Object[0]);
                sparseArray2.remove(fragmentId);
            }
        }
    }

    @Override // V3.InterfaceC1061b0
    public void pendingGone(boolean silent) {
        setClickEnable(false);
        this.silentRemove = silent;
    }

    @Override // V3.InterfaceC1061b0
    public void pendingShow() {
        if (canProvide()) {
            setClickEnable(true);
        } else {
            Log.i(this.TAG, "pendingShow: fragment is not added, return.", new Object[0]);
        }
    }

    @CallSuper
    public void provideAnimateElement(int newMode, List<Completable> animateInElements, int resetType) {
        if (animateInElements != null) {
            this.isInModeChanging = true;
        }
    }

    public void provideRotateItem(List<View> pendingRotateItems, int degree) {
    }

    public final void registerBackStack(Y handleBackTrace) {
        l.f(handleBackTrace, "handleBackTrace");
        Optional<InterfaceC1072h> optionalImpl = InterfaceC1072h.impl();
        com.android.camera2.compat.theme.custom.mm.top.editor.b bVar = new com.android.camera2.compat.theme.custom.mm.top.editor.b(handleBackTrace, 1);
        if (optionalImpl.isPresent()) {
            bVar.invoke(optionalImpl.get());
        } else {
            registerBackStack$lambda$3(handleBackTrace);
        }
    }

    public final void setFragmentInfo(T.c cVar) {
        l.f(cVar, "<set-?>");
        this.fragmentInfo = cVar;
    }

    public void setLastFragmentInfo(int lastFragmentInfo) {
    }

    public final void setSilentRemove(boolean z4) {
        this.silentRemove = z4;
    }

    public boolean supportAnimationComposite() {
        return true;
    }

    public final void unRegisterBackStack(Y handleBackTrace) {
        l.f(handleBackTrace, "handleBackTrace");
        Optional<InterfaceC1072h> optionalImpl = InterfaceC1072h.impl();
        y yVar = new y(handleBackTrace, 3);
        if (optionalImpl.isPresent()) {
            yVar.invoke(optionalImpl.get());
        } else {
            unRegisterBackStack$lambda$6(handleBackTrace);
        }
    }
}
