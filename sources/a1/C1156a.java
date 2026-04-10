package a1;

import L3.l;
import android.content.Context;
import android.util.SparseArray;
import com.android.camera.features.mode.aiwatermark.AIWaterModuleEntry;
import com.android.camera.features.mode.ambilight.AmbilightModuleEntry;
import com.android.camera.features.mode.capture.CaptureModuleEntry;
import com.android.camera.features.mode.cinemaster.CinemasterModuleEntry;
import com.android.camera.features.mode.cinematic.CinematicModuleEntry;
import com.android.camera.features.mode.clone.CloneModuleEntry;
import com.android.camera.features.mode.cosmeticmirror.CosmeticMirrorModuleEntry;
import com.android.camera.features.mode.doc.DocModuleEntry;
import com.android.camera.features.mode.equipstreet.EquipStreetModuleEntry;
import com.android.camera.features.mode.fast.FastMotionModuleEntry;
import com.android.camera.features.mode.film.delay.LongExpModuleEntry;
import com.android.camera.features.mode.film.dollyzoom.DollyZoomModuleEntry;
import com.android.camera.features.mode.film.dream.DreamModuleEntry;
import com.android.camera.features.mode.film.slowshutter.SlowShutterModuleEntry;
import com.android.camera.features.mode.film.timebackflow.TimeBackflowModuleEntry;
import com.android.camera.features.mode.film.timefreeze.TimeFreezeModuleEntry;
import com.android.camera.features.mode.fun.FunModuleEntry;
import com.android.camera.features.mode.idcard.IDCardModuleEntry;
import com.android.camera.features.mode.moon.MoonModuleEntry;
import com.android.camera.features.mode.more.MoreModuleEntry;
import com.android.camera.features.mode.more.clone.MoreCloneModuleEntry;
import com.android.camera.features.mode.more.film.MoreFilmModuleEntry;
import com.android.camera.features.mode.more.uninstall.MoreUnInstallModuleEntry;
import com.android.camera.features.mode.more.vlog.MoreVVModuleEntry;
import com.android.camera.features.mode.night.photo.NightModuleEntry;
import com.android.camera.features.mode.night.video.NightVideoModuleEntry;
import com.android.camera.features.mode.pano.pano3.PanoModuleEntry;
import com.android.camera.features.mode.pano.wideselfie.WideSelfieModuleEntry;
import com.android.camera.features.mode.pixel.PixelModuleEntry;
import com.android.camera.features.mode.polaroid.PolaroidModuleEntry;
import com.android.camera.features.mode.portrait.PortraitModuleEntry;
import com.android.camera.features.mode.pro.photo.ProModuleEntry;
import com.android.camera.features.mode.pro.rec.ProRecModuleEntry;
import com.android.camera.features.mode.pro.video.ProVideoModuleEntry;
import com.android.camera.features.mode.shothelper.FriendModuleEntry;
import com.android.camera.features.mode.slow.SlowMotionModuleEntry;
import com.android.camera.features.mode.starfield.LongExposureModuleEntry;
import com.android.camera.features.mode.street.StreetModuleEntry;
import com.android.camera.features.mode.video.VideoModuleEntry;
import com.android.camera.log.Log;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.microfilm.dualcam.mode.DualCamModuleEntry;
import com.xiaomi.microfilm.milive.mode.MiLiveModuleEntry;
import com.xiaomi.microfilm.mode.MicroFilmModuleEntry;
import com.xiaomi.microfilm.vlog.mode.VlogModuleEntry;
import com.xiaomi.microfilm.vlogpro.mode.VlogProModuleEntry;
import com.xiaomi.milive.mode.MiLiveMasterModuleEntry;
import com.xiaomi.mimoji.common.module.MimojiModuleEntry;
import com.xiaomi.mimoji.common.module.MimojiVideoModuleEntry;
import e0.p;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import o2.C3077a;
import w7.C3593b;

/* JADX INFO: renamed from: a1.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1156a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Class<? extends com.android.camera.module.entry.a>[] f10663a = {CaptureModuleEntry.class, VideoModuleEntry.class, ProModuleEntry.class, ProVideoModuleEntry.class, ProRecModuleEntry.class, PortraitModuleEntry.class, NightModuleEntry.class, NightVideoModuleEntry.class, PixelModuleEntry.class, MiLiveModuleEntry.class, MiLiveMasterModuleEntry.class, FunModuleEntry.class, PanoModuleEntry.class, WideSelfieModuleEntry.class, DocModuleEntry.class, IDCardModuleEntry.class, SlowMotionModuleEntry.class, FastMotionModuleEntry.class, MimojiModuleEntry.class, MimojiVideoModuleEntry.class, AIWaterModuleEntry.class, AmbilightModuleEntry.class, LongExposureModuleEntry.class, MoonModuleEntry.class, DualCamModuleEntry.class, VlogModuleEntry.class, VlogProModuleEntry.class, MicroFilmModuleEntry.class, CloneModuleEntry.class, CosmeticMirrorModuleEntry.class, CinemasterModuleEntry.class, StreetModuleEntry.class, EquipStreetModuleEntry.class, CinematicModuleEntry.class, PolaroidModuleEntry.class, FriendModuleEntry.class, LongExpModuleEntry.class, DollyZoomModuleEntry.class, DreamModuleEntry.class, SlowShutterModuleEntry.class, TimeFreezeModuleEntry.class, TimeBackflowModuleEntry.class, MoreModuleEntry.class, MoreFilmModuleEntry.class, MoreCloneModuleEntry.class, MoreVVModuleEntry.class, MoreUnInstallModuleEntry.class};
    public static SparseArray<com.android.camera.module.entry.a> b = new SparseArray<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static ArrayList f10664c = new ArrayList();

    public static ArrayList a(SparseArray sparseArray) {
        ArrayList arrayList = new ArrayList();
        int size = sparseArray.size();
        for (int i10 = 0; i10 < size; i10++) {
            com.android.camera.module.entry.a aVar = (com.android.camera.module.entry.a) sparseArray.valueAt(i10);
            if (aVar != null) {
                int moduleId = aVar.getModuleId();
                int iZ = Z.a.f().z();
                if (moduleId == 169) {
                    boolean z4 = C3593b.f29847h;
                    C3593b.C0436b.f29857a.h1();
                } else if (moduleId == 172) {
                    boolean z7 = C3593b.f29847h;
                    C3593b.C0436b.f29857a.b1(iZ);
                }
                C3077a modeItem = aVar.getModeItem();
                if (modeItem != null) {
                    arrayList.add(new p.a(aVar.getModuleId(), aVar.getSupportIntentType(), modeItem.b, modeItem.f27050a));
                }
            }
        }
        return arrayList;
    }

    public static synchronized SparseArray<com.android.camera.module.entry.a> b() {
        if (b.size() > 0) {
            return b;
        }
        Log.w("FeatureLoader", "Build In Entries is NOT ready.", new Object[0]);
        l.g().m("feature load");
        b = d();
        l.g().c("feature load");
        return b;
    }

    public static com.android.camera.module.entry.a c(int i10) {
        return b().get(i10);
    }

    public static SparseArray<com.android.camera.module.entry.a> d() {
        Context context = Global.getContext();
        SparseArray<com.android.camera.module.entry.a> sparseArray = new SparseArray<>();
        Class<? extends com.android.camera.module.entry.a>[] clsArr = f10663a;
        for (int i10 = 0; i10 < 47; i10++) {
            try {
                com.android.camera.module.entry.a aVar = (com.android.camera.module.entry.a) clsArr[i10].getConstructors()[0].newInstance(context);
                if (aVar.support()) {
                    sparseArray.put(aVar.getModuleId(), aVar);
                }
            } catch (IllegalAccessException | InstantiationException | InvocationTargetException e) {
                Log.w("FeatureLoader", e);
            }
        }
        return sparseArray;
    }
}
