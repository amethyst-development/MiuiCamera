package A;

import A3.C0713o;
import P5.AbstractC0985a0;
import Rc.g;
import S3.g;
import android.media.SoundPool;
import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.room.QueryInterceptorDatabase;
import androidx.view.Lifecycle;
import com.android.camera.Camera;
import com.android.camera.features.mode.cinemaster.CinemasterModule;
import com.android.camera.fragment.top.FragmentTopConfig;
import com.android.camera.fragment.top.FragmentTopMenu;
import com.android.camera.log.Log;
import com.android.camera.module.Camera2Module;
import com.android.camera.module.DollyZoomModule;
import com.android.camera2.compat.theme.custom.mm.friend.wizad.FriendWizardFragment;
import com.google.android.exoplayer2.audio.AudioRendererEventListener;
import com.xiaomi.camera.common.LifecycleAsyncTask;
import com.xiaomi.milive.data.LiveWorkspaceItem;
import com.xiaomi.milive.mode.MiLiveMasterModule;
import d0.C2190c;
import i2.C2747c;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.IntConsumer;
import l0.C2862b;
import o0.C3074b;
import v3.C3449A;

/* JADX INFO: renamed from: A.q3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0615q3 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f370a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f371c;

    public /* synthetic */ RunnableC0615q3(int i10, Object obj, Object obj2) {
        this.f370a = i10;
        this.b = obj;
        this.f371c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = 4;
        int i11 = 0;
        Object obj = this.f371c;
        Object obj2 = this.b;
        switch (this.f370a) {
            case 0:
                final C0624s3 c0624s3 = (C0624s3) obj2;
                c0624s3.getClass();
                Log.d("MiuiCameraSound", "[WTP]loadCameraSound: E", new Object[0]);
                Arrays.stream((int[]) obj).forEach(new IntConsumer() { // from class: A.r3
                    @Override // java.util.function.IntConsumer
                    public final void accept(int i12) {
                        SoundPool soundPool;
                        C0624s3 c0624s32 = c0624s3;
                        synchronized (c0624s32) {
                            if (i12 >= 0) {
                                if (i12 <= C0624s3.f387r) {
                                    SoundPool soundPool2 = c0624s32.b;
                                    if (soundPool2 == null) {
                                        Log.d("MiuiCameraSound", "mSoundPool has not been init, skip this time", new Object[0]);
                                        return;
                                    }
                                    if (!((i12 == 0 || i12 == 2 || i12 == 3 || i12 == 4 || i12 == 5) ? c0624s32.f394i : false) || (soundPool = c0624s32.f390c) == null) {
                                        c0624s32.g(i12, soundPool2);
                                    } else {
                                        c0624s32.g(i12, soundPool);
                                    }
                                    return;
                                }
                            }
                            throw new RuntimeException("Unknown sound requested: " + i12);
                        }
                    }
                });
                Log.d("MiuiCameraSound", "[WTP]loadCameraSound: X", new Object[0]);
                break;
            case 1:
                AtomicInteger atomicInteger = LifecycleAsyncTask.f18344g;
                LifecycleAsyncTask lifecycleAsyncTask = (LifecycleAsyncTask) obj2;
                lifecycleAsyncTask.getClass();
                WeakReference weakReference = (WeakReference) obj;
                if (weakReference.get() != null) {
                    ((Lifecycle) weakReference.get()).addObserver(lifecycleAsyncTask);
                }
                break;
            case 2:
                AbstractC0985a0 abstractC0985a0 = AbstractC0985a0.this;
                abstractC0985a0.y();
                C3074b c3074bB = C2862b.b();
                String str = abstractC0985a0.f7449l;
                int iB = r9.d.b();
                c3074bB.getClass();
                C3074b.C(iB, str, (String) obj);
                break;
            case 3:
                Rc.e eVar = (Rc.e) obj2;
                g.a aVar = eVar.f8271g;
                if (aVar != null && eVar.d != null) {
                    MiLiveMasterModule.a aVar2 = (MiLiveMasterModule.a) aVar;
                    MiLiveMasterModule miLiveMasterModule = MiLiveMasterModule.this;
                    LiveWorkspaceItem currentWorkspaceItem = miLiveMasterModule.mLiveMasterProcessing.getCurrentWorkspaceItem();
                    i = miLiveMasterModule.mLiveConfigChanges.getTotalRecordingTime() < 500 ? 0 : 1;
                    if (i == 0 || currentWorkspaceItem.isVideoAbandon()) {
                        Log.d(miLiveMasterModule.TAG, "onFinish of no segments !!", new Object[0]);
                        miLiveMasterModule.resetToIdle();
                    } else {
                        Log.d(miLiveMasterModule.TAG, "initReview: ", new Object[0]);
                        Rc.j.impl().ifPresent(new com.android.camera2.compat.theme.custom.mm.top.P0(aVar2, 6));
                    }
                    if (i == 0) {
                        miLiveMasterModule.resetZoomPreview();
                    }
                    ((C2190c) obj).b = false;
                    break;
                }
                break;
            case 4:
                QueryInterceptorDatabase.execSQL$lambda$10((QueryInterceptorDatabase) obj2, (String) obj);
                break;
            case 5:
                if (((FragmentTopConfig) obj2).isAdded()) {
                    ((ImageView) obj).sendAccessibilityEvent(128);
                }
                break;
            case 6:
                if (((FragmentTopMenu) obj2).isAdded()) {
                    ((ViewGroup) obj).sendAccessibilityEvent(128);
                }
                break;
            case 7:
                ((Camera2Module) obj2).lambda$onShutter$27((P5.W0) obj);
                break;
            case 8:
                ((DollyZoomModule) obj2).lambda$onDollyZoomState$0((V3.F) obj);
                break;
            case 9:
                ((FriendWizardFragment) obj2).lambda$onAvailabilityStateChanged$1((I0.c) obj);
                break;
            case 10:
                ((AudioRendererEventListener.EventDispatcher) obj2).lambda$decoderReleased$5((String) obj);
                break;
            case 11:
                ((CinemasterModule) obj2).lambda$onVideoCastStateChanged$2((Bundle) obj);
                break;
            case 12:
                o3.l lVar = (o3.l) obj2;
                lVar.getClass();
                Log.d("FeatureUIManager", "setBasicUICreated", new Object[0]);
                lVar.f27087c = true;
                T1 t1 = lVar.f27090h;
                if (t1 != null) {
                    o3.p pVar = o3.p.f27104a;
                    AtomicBoolean atomicBoolean = Camera.f12073b2;
                    ((Camera) t1.f154a).Ti().ifPresent(new N0(pVar, i11));
                }
                ((U1) obj).run();
                break;
            default:
                C3449A c3449a = (C3449A) obj2;
                if (c3449a.b != -1) {
                    Optional.ofNullable(u9.a.b()).map(new C0597n0(i)).filter(new L0.W(i10)).map(new e0.n(i10)).ifPresent(new C2747c(c3449a, i));
                }
                g.a.f8386a.d(V3.V.class).ifPresent(new C0713o((com.android.camera.module.J) obj, 27));
                break;
        }
    }
}
