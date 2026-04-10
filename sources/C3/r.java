package C3;

import A.C0644w3;
import A.N1;
import A3.C0747z1;
import Ab.a;
import P9.n;
import S3.g;
import android.animation.TimeInterpolator;
import android.app.Activity;
import android.content.Intent;
import android.hardware.camera2.CameraDevice;
import android.net.Uri;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.room.MultiInstanceInvalidationClient;
import androidx.room.MultiInstanceInvalidationClient$callback$1;
import androidx.room.TransactionExecutor;
import com.android.camera.Camera;
import com.android.camera.b;
import com.android.camera.description.DescriptionActivity;
import com.android.camera.fragment.aiwatermark.adapter.WatermarkAdapter;
import com.android.camera.fragment.smartComposition.FragmentSmartComposition;
import com.android.camera.fragment.top.FragmentTopConfig;
import com.android.camera.litegallery.GalleryContainerManager;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import com.android.camera.module.BaseModule;
import com.xiaomi.camera.rx.CameraSchedulers;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicBoolean;
import miuix.appcompat.app.ActionBar;
import miuix.appcompat.app.AlertDialog;
import miuix.recyclerview.card.CardDefaultItemAnimator;
import o5.C3090f;
import o5.InterfaceC3094j;
import yi.C3729b;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class r implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1567a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f1568c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ r(int i10, Object obj, Object obj2) {
        this.f1567a = i10;
        this.b = obj;
        this.f1568c = obj2;
    }

    /* JADX DEBUG: Class process forced to load method for inline: androidx.room.MultiInstanceInvalidationClient$callback$1.u0(androidx.room.MultiInstanceInvalidationClient, java.lang.String[]):void */
    /* JADX WARN: Type inference failed for: r13v24, types: [com.android.camera.module.BaseModule, o5.j] */
    @Override // java.lang.Runnable
    public final void run() {
        int i10;
        switch (this.f1567a) {
            case 0:
                ((C0790s) this.b).getClass();
                int iIntValue = ((Integer) this.f1568c).intValue();
                WeakReference<Activity> weakReferenceB = u9.a.b();
                Optional.ofNullable(weakReferenceB != null ? (FragmentActivity) weakReferenceB.get() : null).ifPresent(new C0747z1(iIntValue, 1));
                return;
            case 1:
                WatermarkAdapter watermarkAdapter = (WatermarkAdapter) this.b;
                watermarkAdapter.getClass();
                LogU.i("WatermarkAdapter", "onClick startActivity Settings.ACTION_APPLICATION_DETAILS_SETTINGS positive");
                X3.g gVar = (X3.g) g.a.f8386a.c(X3.g.class);
                if (gVar != null) {
                    gVar.o1();
                }
                StringBuilder sb2 = new StringBuilder("package:");
                FragmentActivity fragmentActivity = (FragmentActivity) this.f1568c;
                sb2.append(fragmentActivity.getPackageName());
                fragmentActivity.startActivity(new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse(sb2.toString())));
                AlertDialog alertDialog = watermarkAdapter.f13516c;
                if (alertDialog != null) {
                    alertDialog.dismiss();
                    watermarkAdapter.f13516c = null;
                    return;
                }
                return;
            case 2:
                MultiInstanceInvalidationClient$callback$1.onInvalidation$lambda$0((MultiInstanceInvalidationClient) this.b, (String[]) this.f1568c);
                return;
            case 3:
                TransactionExecutor.execute$lambda$1$lambda$0((Runnable) this.b, (TransactionExecutor) this.f1568c);
                return;
            case 4:
                ca.f fVar = (ca.f) this.b;
                CameraDevice cameraDevice = (CameraDevice) this.f1568c;
                a.C0001a c0001a = fVar.f11757a;
                Log.d("CameraOpenObservable", "onClosed: cid = " + c0001a.f900c + ", listener = " + c0001a.hashCode(), new Object[0]);
                F3.k kVarC = F3.k.c();
                kVarC.getClass();
                CameraSchedulers.assertCameraSetupThread();
                Log.d("Camera2OpenManager", "onClosed: cid = " + cameraDevice.getId() + "|" + cameraDevice, new Object[0]);
                N1 n12 = kVarC.f2690g;
                if (n12 != null) {
                    int iHashCode = cameraDevice.hashCode();
                    WeakReference weakReference = (WeakReference) n12.f112a;
                    AtomicBoolean atomicBoolean = Camera.f12073b2;
                    Camera camera = (Camera) weakReference.get();
                    if (camera != null) {
                        camera.f12015y0.sendEmptyMessage(12);
                    }
                    b.C0201b c0201bA = b.c.f12763a.a();
                    if (c0201bA != null) {
                        Log.d("LocalParallelService", C0644w3.i("onCameraClosed: E. token=", iHashCode), new Object[0]);
                        ArrayList<P9.r> arrayList = new ArrayList();
                        synchronized (c0201bA) {
                            for (P9.r rVar : c0201bA.f12760a) {
                                synchronized (rVar.f7879j) {
                                    i10 = rVar.f7885p;
                                    break;
                                }
                                if (iHashCode == i10) {
                                    arrayList.add(rVar);
                                }
                            }
                        }
                        for (P9.r rVar2 : arrayList) {
                            rVar2.p();
                            ArrayList arrayList2 = new ArrayList();
                            synchronized (rVar2.f7882m) {
                                try {
                                    for (P9.o oVar : rVar2.f7880k.values()) {
                                        if (oVar.f7803z) {
                                            Log.i("PostProcessor", "clearFrontProcessingTask: timestamp = " + oVar.e, new Object[0]);
                                            n.e.f7730a.f(new P9.s(oVar.e, rVar2.f7868B, false));
                                            arrayList2.add(Long.valueOf(oVar.e));
                                        }
                                    }
                                } catch (Throwable th2) {
                                    throw th2;
                                }
                                break;
                            }
                            Iterator it = arrayList2.iterator();
                            while (it.hasNext()) {
                                rVar2.y(((Long) it.next()).longValue());
                            }
                            rVar2.A();
                        }
                        Log.d("LocalParallelService", "onCameraClosed: X", new Object[0]);
                    }
                    kVarC.f2690g = null;
                    return;
                }
                return;
            case 5:
                if (((FragmentTopConfig) this.b).isAdded()) {
                    ((ImageView) this.f1568c).sendAccessibilityEvent(128);
                    return;
                }
                return;
            case 6:
                StringBuilder sb3 = new StringBuilder("showBitmap: ");
                com.android.camera.litegallery.a aVar = (com.android.camera.litegallery.a) this.b;
                sb3.append(aVar.f15542i);
                sb3.append(", positionInList: ");
                sb3.append(GalleryContainerManager.d().c(aVar));
                Log.d(com.android.camera.litegallery.b.f15543a, sb3.toString(), new Object[0]);
                if (aVar.f15542i != null) {
                    ((ImageView) this.f1568c).setImageBitmap(aVar.a());
                    return;
                }
                return;
            case 7:
                C3090f c3090f = (C3090f) this.b;
                ((BaseModule) this.f1568c).onSurfaceChanged(c3090f.f27134r.getWidth(), c3090f.f27134r.getHeight());
                return;
            case 8:
                Iterator it2 = ((ob.q) this.b).b.iterator();
                while (it2.hasNext()) {
                    ((ob.k) it2.next()).onServerRejectInvite((String) this.f1568c);
                }
                return;
            case 9:
                DescriptionActivity descriptionActivity = (DescriptionActivity) this.b;
                descriptionActivity.Li((ActionBar) this.f1568c, descriptionActivity.f12852f, false);
                return;
            case 10:
                FragmentSmartComposition fragmentSmartComposition = (FragmentSmartComposition) this.b;
                fragmentSmartComposition.getClass();
                fragmentSmartComposition.f14610c.setText("update: " + ((String) this.f1568c));
                return;
            default:
                TimeInterpolator timeInterpolator = CardDefaultItemAnimator.f26388l;
                CardDefaultItemAnimator cardDefaultItemAnimator = (CardDefaultItemAnimator) this.b;
                cardDefaultItemAnimator.getClass();
                ArrayList<RecyclerView.ViewHolder> arrayList3 = (ArrayList) this.f1568c;
                for (RecyclerView.ViewHolder viewHolder : arrayList3) {
                    View view = viewHolder.itemView;
                    ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
                    cardDefaultItemAnimator.f26394h.add(viewHolder);
                    viewPropertyAnimatorAnimate.setInterpolator(CardDefaultItemAnimator.f26389m);
                    viewPropertyAnimatorAnimate.alpha(1.0f).setDuration(cardDefaultItemAnimator.getAddDuration()).setListener(new C3729b(view, viewPropertyAnimatorAnimate, viewHolder, cardDefaultItemAnimator)).start();
                }
                arrayList3.clear();
                cardDefaultItemAnimator.e.remove(arrayList3);
                return;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: o5.j */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ r(C3090f c3090f, InterfaceC3094j interfaceC3094j) {
        this.f1567a = 7;
        this.b = c3090f;
        this.f1568c = (BaseModule) interfaceC3094j;
    }
}
