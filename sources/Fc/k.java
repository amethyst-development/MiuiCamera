package Fc;

import A.U3;
import Ab.a;
import Gc.e;
import Me.C;
import Tc.t;
import android.animation.TimeInterpolator;
import android.graphics.Typeface;
import android.hardware.camera2.CameraDevice;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.core.content.res.ResourcesCompat;
import androidx.recyclerview.widget.RecyclerView;
import androidx.window.embedding.ExtensionEmbeddingBackend;
import com.android.camera.description.DescriptionActivity;
import com.android.camera.features.mode.cosmeticmirror.ui.ZoomSeekBarCompat;
import com.android.camera.fragment.aiwatermark.FragmentSuperMoon;
import com.android.camera.fragment.smartComposition.FragmentSmartComposition;
import com.android.camera.log.Log;
import com.android.camera.log.LogK;
import com.android.camera2.compat.theme.custom.mm.top.MainTopBar;
import com.faceunity.core.entity.FUAnimationBundleData;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import com.xiaomi.Video2GifEditer.EffectType;
import com.xiaomi.Video2GifEditer.MediaEffect;
import com.xiaomi.camera.rx.CameraSchedulers;
import com.xiaomi.microfilm.milive.mode.MiLiveModule;
import d0.C2190c;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Timer;
import miuix.animation.utils.EaseManager;
import miuix.appcompat.app.ActionBar;
import miuix.recyclerview.card.CardDefaultItemAnimator;
import o5.C3090f;
import ob.q;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class k implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2858a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2859c;

    public /* synthetic */ k(int i10, Object obj, Object obj2) {
        this.f2858a = i10;
        this.b = obj;
        this.f2859c = obj2;
    }

    /* JADX DEBUG: Class process forced to load method for inline: androidx.window.embedding.ExtensionEmbeddingBackend.SplitListenerWrapper.a(androidx.window.embedding.ExtensionEmbeddingBackend$SplitListenerWrapper, java.util.ArrayList):void */
    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera.features.mode.cosmeticmirror.ui.ZoomSeekBarCompat.a(com.android.camera.features.mode.cosmeticmirror.ui.ZoomSeekBarCompat, java.lang.CharSequence):void */
    @Override // java.lang.Runnable
    public final void run() {
        m mVar;
        Object obj = this.f2859c;
        Object obj2 = this.b;
        switch (this.f2858a) {
            case 0:
                l lVar = (l) obj2;
                e.a aVar = lVar.f2862f;
                if (aVar != null && (mVar = lVar.e) != null) {
                    ((MiLiveModule.a) aVar).a(mVar.d, lVar.f2868l);
                    lVar.e.d.clear();
                    C2190c c2190c = (C2190c) obj;
                    c2190c.b(null, lVar.f2863g.hashCode());
                    c2190c.b = false;
                    break;
                }
                break;
            case 1:
                ((FragmentSuperMoon) obj2).Xc((H.m) obj);
                break;
            case 2:
                ((ResourcesCompat.FontCallback) obj2).lambda$callbackSuccessAsync$0((Typeface) obj);
                break;
            case 3:
                ExtensionEmbeddingBackend.SplitListenerWrapper.m24accept$lambda1((ExtensionEmbeddingBackend.SplitListenerWrapper) obj2, (ArrayList) obj);
                break;
            case 4:
                a.C0001a c0001a = ((ca.f) obj2).f11757a;
                LogK.i("CameraOpenObservable", "onOpened: cid = " + c0001a.f900c + ", listener = " + c0001a.hashCode());
                F3.k.c().getClass();
                CameraSchedulers.assertCameraSetupThread();
                CameraDevice cameraDevice = (CameraDevice) obj;
                LogK.i("Camera2OpenManager", "onOpened: cid = " + cameraDevice.getId() + "|" + cameraDevice);
                if (!c0001a.f901a.get()) {
                    c0001a.d.onSuccess(new F3.m(224, ca.d.c()));
                }
                break;
            case 5:
                ((MainTopBar) obj2).lambda$onCvClick$17((View) obj);
                break;
            case 6:
                ((UserMetadata) obj2).lambda$updateRolloutsState$1((List) obj);
                break;
            case 7:
                gd.g gVar = (gd.g) obj2;
                gVar.c();
                String str = (String) obj;
                gVar.f22262w = str;
                if (!t.a(str) || gVar.f22251k == null) {
                    Log.d("MIMOJI_GifMediaPlayer", "playCameraRecord[] null", new Object[0]);
                    gVar.h();
                } else if (gVar.f22249i == null) {
                    Log.e("MIMOJI_GifMediaPlayer", "playCameraRecord[]  mSurface == nul", new Object[0]);
                } else {
                    gVar.f22252l = gVar.f22250j.AddVideoSource(gVar.f22262w, true);
                    if (gVar.f22245c) {
                        gVar.f22253m = 0L;
                    } else {
                        long jB = gd.g.b(EffectType.VideoSegmentFilter);
                        gVar.f22253m = jB;
                        if (jB != 0) {
                            gVar.a(jB, gVar.f22252l);
                            MediaEffect.SetFilterCallback(gVar.f22253m, gVar.b);
                        }
                    }
                    gVar.f22261u = false;
                    if (gVar.d(4)) {
                        long jB2 = gd.g.b(EffectType.ReverseFilter);
                        gVar.f22254n = jB2;
                        if (jB2 != 0) {
                            gVar.a(jB2, gVar.f22252l);
                        }
                    } else {
                        long j10 = gVar.f22254n;
                        if (j10 != 0) {
                            gVar.j(j10, gVar.f22252l);
                            gVar.f22254n = 0L;
                        }
                    }
                    if (gVar.d(8)) {
                        long jB3 = gd.g.b(EffectType.SetptsExtFilter);
                        gVar.f22255o = jB3;
                        if (jB3 != 0) {
                            gVar.a(jB3, gVar.f22252l);
                        }
                    } else {
                        long j11 = gVar.f22255o;
                        if (j11 != 0) {
                            gVar.j(j11, gVar.f22252l);
                            gVar.f22255o = 0L;
                        }
                    }
                    if (gVar.d(1) && gVar.f22253m != 0) {
                        gVar.f22261u = true;
                        HashMap map = new HashMap();
                        map.put("show_video_segment", String.valueOf(gVar.d(1) ? 1 : 0));
                        MediaEffect.SetParamsForEffect(EffectType.VideoSegmentFilter, gVar.f22253m, map);
                    }
                    gVar.f22264y.post(new U3(gVar, 19));
                }
                break;
            case 8:
                ((ZoomSeekBarCompat) obj2).setAnnounceForAccessibility((CharSequence) obj);
                break;
            case 9:
                ((C3090f) obj2).f27132p.f1129G.f5554u.remove((C) obj);
                break;
            case 10:
                Iterator it = ((q) obj2).b.iterator();
                while (it.hasNext()) {
                    ((ob.k) it.next()).onClientLeave((String) obj);
                }
                break;
            case 11:
                DescriptionActivity descriptionActivity = (DescriptionActivity) obj2;
                descriptionActivity.Li((ActionBar) obj, descriptionActivity.e.size() - 1, false);
                break;
            case 12:
                sd.c cVar = (sd.c) obj2;
                cVar.getClass();
                G3.a aVar2 = new G3.a(cVar, 9);
                Timer timer = cVar.f28336c;
                if (timer != null) {
                    timer.schedule(new sd.b(cVar, aVar2, (FUAnimationBundleData) obj), 10L, 30L);
                }
                break;
            case 13:
                FragmentSmartComposition fragmentSmartComposition = (FragmentSmartComposition) obj2;
                fragmentSmartComposition.getClass();
                fragmentSmartComposition.b.setText("asd: " + ((String) obj));
                break;
            default:
                TimeInterpolator timeInterpolator = CardDefaultItemAnimator.f26388l;
                CardDefaultItemAnimator cardDefaultItemAnimator = (CardDefaultItemAnimator) obj2;
                cardDefaultItemAnimator.getClass();
                ArrayList<CardDefaultItemAnimator.a> arrayList = (ArrayList) obj;
                for (CardDefaultItemAnimator.a aVar3 : arrayList) {
                    RecyclerView.ViewHolder viewHolder = aVar3.f26398a;
                    View view = viewHolder == null ? null : viewHolder.itemView;
                    RecyclerView.ViewHolder viewHolder2 = aVar3.b;
                    View view2 = viewHolder2 != null ? viewHolder2.itemView : null;
                    EaseManager.SpringInterpolator springInterpolator = CardDefaultItemAnimator.f26389m;
                    ArrayList<RecyclerView.ViewHolder> arrayList2 = cardDefaultItemAnimator.f26397k;
                    if (view != null) {
                        ViewPropertyAnimator duration = view.animate().setDuration(cardDefaultItemAnimator.getChangeDuration());
                        arrayList2.add(aVar3.f26398a);
                        duration.setInterpolator(springInterpolator);
                        duration.translationX(aVar3.e - aVar3.f26399c);
                        duration.translationY(aVar3.f26400f - aVar3.d);
                        duration.alpha(0.0f).setListener(new miuix.recyclerview.card.a(cardDefaultItemAnimator, aVar3, duration, view)).start();
                    }
                    if (view2 != null) {
                        ViewPropertyAnimator viewPropertyAnimatorAnimate = view2.animate();
                        arrayList2.add(aVar3.b);
                        viewPropertyAnimatorAnimate.setInterpolator(springInterpolator);
                        viewPropertyAnimatorAnimate.translationX(0.0f).translationY(0.0f).setDuration(cardDefaultItemAnimator.getChangeDuration()).alpha(1.0f).setListener(new miuix.recyclerview.card.b(cardDefaultItemAnimator, aVar3, viewPropertyAnimatorAnimate, view2)).start();
                    }
                }
                arrayList.clear();
                cardDefaultItemAnimator.f26393g.remove(arrayList);
                break;
        }
    }
}
