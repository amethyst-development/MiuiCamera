package androidx.profileinstaller;

import A.C0542c0;
import Ad.f;
import Tc.t;
import androidx.profileinstaller.ProfileInstaller;
import androidx.recyclerview.widget.RecyclerView;
import ce.o;
import ce.q;
import com.android.camera.litegallery.GalleryOnItemTouchListener;
import com.android.camera.log.Log;
import com.android.camera.module.LongExposureModule;
import com.faceunity.core.avatar.model.Avatar;
import com.faceunity.core.avatar.model.Scene;
import com.faceunity.core.entity.FUAnimationBundleData;
import com.faceunity.toolbox.media.FUMediaConstants;
import java.util.HashMap;
import java.util.Objects;
import kotlin.jvm.internal.l;
import rd.C3241a;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11127a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f11128c;
    public final /* synthetic */ Object d;

    public /* synthetic */ c(Object obj, int i10, int i11, Object obj2) {
        this.f11127a = i11;
        this.f11128c = obj;
        this.b = i10;
        this.d = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f11127a) {
            case 0:
                ((ProfileInstaller.DiagnosticsCallback) this.f11128c).onResultReceived(this.b, this.d);
                break;
            case 1:
                q qVar = (q) this.f11128c;
                int i10 = this.b;
                o oVar = (o) this.d;
                if (!qVar.f11833k) {
                    HashMap map = qVar.f11829g;
                    String[] strArr = C3241a.f27957a;
                    Kd.b bVar = (Kd.b) map.get(strArr[i10]);
                    Objects.requireNonNull(bVar);
                    FUAnimationBundleData fUAnimationBundleData = bVar.f4368c;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(t.f8599o);
                    sb2.append(System.currentTimeMillis());
                    sb2.append(strArr[i10]);
                    sb2.append("--");
                    int[] iArr = C3241a.b;
                    f fVar = new f(LongExposureModule.NEXT_UPDATE_DELAY, LongExposureModule.NEXT_UPDATE_DELAY, fUAnimationBundleData, C0542c0.k(sb2, FUMediaConstants.IMAGE_FORMAT_PNG, iArr[i10]));
                    fVar.f916j = iArr[i10];
                    if (i10 == 6) {
                        qVar.d.cameraAnimation.setAnimation(new FUAnimationBundleData("pta/camera/cam_quanshen_11.bundle", "camera"), false);
                        Scene scene = qVar.d;
                        scene.replaceAvatar(scene.getAvatars().get(0), qVar.f11832j, null, false);
                    }
                    qVar.d.getAvatars().get(0).animation.removeAllAnimations(false);
                    qVar.d.getAvatars().get(0).animation.resetCurrentAnimation(false);
                    qVar.d.getAvatars().get(0).animation.playAnimation(fUAnimationBundleData, false);
                    Ad.c cVar = qVar.f11827c;
                    Scene scene2 = qVar.d;
                    Avatar targetAvatar = scene2.getAvatars().get(0);
                    cVar.getClass();
                    l.f(targetAvatar, "targetAvatar");
                    if (fVar.f916j > 0) {
                        float animationFps = targetAvatar.animation.getAnimationFps(fUAnimationBundleData);
                        scene2.businessSupport.resetAnimationTime(false);
                        scene2.businessSupport.setEnableSetAnimationTime(true, false);
                        scene2.businessSupport.setAnimationDeltaTime(fVar.f916j / animationFps, false);
                    }
                    Ad.c.a(oVar, fVar);
                    break;
                }
                break;
            default:
                String str = GalleryOnItemTouchListener.e;
                StringBuilder sb3 = new StringBuilder("autoQuitSelectedState mSelectedPosition = ");
                GalleryOnItemTouchListener galleryOnItemTouchListener = (GalleryOnItemTouchListener) this.f11128c;
                sb3.append(galleryOnItemTouchListener.f15509c);
                sb3.append(", selectedPosition: ");
                int i11 = this.b;
                sb3.append(i11);
                Log.d(GalleryOnItemTouchListener.e, sb3.toString(), new Object[0]);
                if (galleryOnItemTouchListener.f15509c == i11 && galleryOnItemTouchListener.b) {
                    galleryOnItemTouchListener.b = false;
                    galleryOnItemTouchListener.b((RecyclerView) this.d, false);
                    galleryOnItemTouchListener.f15509c = -1;
                    break;
                }
                break;
        }
    }
}
