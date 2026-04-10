package com.xiaomi.camera.base.viewmodels;

import A.C0628t2;
import A.C0644w3;
import H9.c;
import J9.g;
import K4.p;
import M9.d;
import Tg.q;
import We.n;
import We.s;
import Xb.C1113c;
import android.animation.Animator;
import android.app.Application;
import android.os.Bundle;
import android.os.Handler;
import android.speech.tts.TextToSpeech;
import androidx.view.AndroidViewModel;
import c1.l;
import com.android.camera.display.manager.CamLayoutManagerImpl;
import com.android.camera.log.Log;
import com.android.camera.module.C1557u;
import com.android.camera.module.J;
import com.google.android.exoplayer2.util.MimeTypes;
import e5.C2254a;
import e5.d;
import java.util.List;
import java.util.Optional;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u0000 G2\u00020\u0001:\u0001GB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020,2\u0006\u0010>\u001a\u000200J\u0006\u0010?\u001a\u00020<J\u000e\u0010@\u001a\u00020<2\u0006\u0010A\u001a\u00020BJ\u0010\u0010C\u001a\u00020<2\u0006\u0010D\u001a\u00020EH\u0007J\b\u0010F\u001a\u00020<H\u0014R\u001b\u0010\u0006\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u001b\u0010\f\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0011\u001a\u00020\u00128FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u000b\u001a\u0004\b\u0013\u0010\u0014R\u001b\u0010\u0016\u001a\u00020\u00178FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u000b\u001a\u0004\b\u0018\u0010\u0019R\u001b\u0010\u001b\u001a\u00020\u001c8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\u000b\u001a\u0004\b\u001d\u0010\u001eR\u001b\u0010 \u001a\u00020!8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b$\u0010\u000b\u001a\u0004\b\"\u0010#R\u001c\u0010%\u001a\u0004\u0018\u00010&X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\"\u0010-\u001a\u0004\u0018\u00010,2\b\u0010+\u001a\u0004\u0018\u00010,@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\"\u00101\u001a\u0004\u0018\u0001002\b\u0010+\u001a\u0004\u0018\u000100@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u001c\u00104\u001a\r\u0012\t\u0012\u00070,¢\u0006\u0002\b6058F¢\u0006\u0006\u001a\u0004\b7\u00108R\u001c\u00109\u001a\r\u0012\t\u0012\u000700¢\u0006\u0002\b6058F¢\u0006\u0006\u001a\u0004\b:\u00108¨\u0006H"}, d2 = {"Lcom/xiaomi/camera/base/viewmodels/CameraMainViewModel;", "Landroidx/lifecycle/AndroidViewModel;", MimeTypes.BASE_TYPE_APPLICATION, "Landroid/app/Application;", "<init>", "(Landroid/app/Application;)V", "ttsHelper", "Lcom/android/camera/tts/TTSHelper;", "getTtsHelper", "()Lcom/android/camera/tts/TTSHelper;", "ttsHelper$delegate", "Lkotlin/Lazy;", "palmRejectHelper", "Lcom/android/camera/PalmRejectHelper;", "getPalmRejectHelper", "()Lcom/android/camera/PalmRejectHelper;", "palmRejectHelper$delegate", "cameraIntentManager", "Lcom/xiaomi/camera/utils/CameraIntentManager;", "getCameraIntentManager", "()Lcom/xiaomi/camera/utils/CameraIntentManager;", "cameraIntentManager$delegate", "animationComposite", "Lcom/android/camera/animation/AnimationComposite;", "getAnimationComposite", "()Lcom/android/camera/animation/AnimationComposite;", "animationComposite$delegate", "jumpFlagHolder", "Lcom/xiaomi/camera/common/JumpFlagHolder;", "getJumpFlagHolder", "()Lcom/xiaomi/camera/common/JumpFlagHolder;", "jumpFlagHolder$delegate", "previewDecoderMgr", "Lcom/xiaomi/camera/decoder/preview/PreviewDecoderMgr;", "getPreviewDecoderMgr", "()Lcom/xiaomi/camera/decoder/preview/PreviewDecoderMgr;", "previewDecoderMgr$delegate", "layoutManager", "Lcom/android/camera/display/manager/CamLayoutManager;", "getLayoutManager", "()Lcom/android/camera/display/manager/CamLayoutManager;", "setLayoutManager", "(Lcom/android/camera/display/manager/CamLayoutManager;)V", "value", "Lcom/android/camera/features/mode/IModeUI;", "currentModeUI", "getCurrentModeUI", "()Lcom/android/camera/features/mode/IModeUI;", "Lcom/android/camera/module/Module;", "currentModule", "getCurrentModule", "()Lcom/android/camera/module/Module;", "currentModeUIOpt", "Ljava/util/Optional;", "Lkotlin/jvm/internal/EnhancedNullability;", "getCurrentModeUIOpt", "()Ljava/util/Optional;", "currentModuleOpt", "getCurrentModuleOpt", "onSwitchMode", "", "modeUI", "module", "onExitMode", "speakingTextInTalkbackMode", "speakText", "", "updatePalmRejectIfNeed", "hasWindowFocus", "", "onCleared", "Companion", "base-module_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CameraMainViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f18261a;
    public final n b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final n f18262c;
    public final n d;
    public final n e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final n f18263f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile CamLayoutManagerImpl f18264g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile l f18265h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public volatile J f18266i;

    public static final class a {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CameraMainViewModel(Application application) {
        super(application);
        kotlin.jvm.internal.l.f(application, "application");
        this.f18261a = Ag.a.w(new q(this, 1));
        this.b = Ag.a.w(new c(5));
        this.f18262c = Ag.a.w(new J9.c(6));
        this.d = Ag.a.w(new p(6));
        this.e = Ag.a.w(new g(8));
        this.f18263f = Ag.a.w(new C1557u(this, 1));
    }

    public final M.g a() {
        return (M.g) this.d.getValue();
    }

    public final Optional<l> b() {
        Optional<l> optionalOfNullable = Optional.ofNullable(this.f18265h);
        kotlin.jvm.internal.l.e(optionalOfNullable, "ofNullable(...)");
        return optionalOfNullable;
    }

    public final Optional<J> c() {
        Optional<J> optionalOfNullable = Optional.ofNullable(this.f18266i);
        kotlin.jvm.internal.l.e(optionalOfNullable, "ofNullable(...)");
        return optionalOfNullable;
    }

    public final d d() {
        return (d) this.e.getValue();
    }

    public final void e(String speakText) {
        kotlin.jvm.internal.l.f(speakText, "speakText");
        if (C0628t2.f402f.d) {
            n nVar = this.f18261a;
            e5.d dVar = (e5.d) nVar.getValue();
            TextToSpeech textToSpeech = dVar.f21587f.f21583a;
            if (textToSpeech != null) {
                textToSpeech.stop();
            }
            dVar.f21591j = null;
            final e5.d dVar2 = (e5.d) nVar.getValue();
            List listQ = Bg.l.q(speakText);
            a aVar = new a();
            Bundle bundle = new Bundle();
            bundle.putFloat("volume", 1.0f);
            s sVar = s.f9920a;
            dVar2.getClass();
            if (listQ.isEmpty()) {
                throw new IllegalArgumentException("Empty/null textToSpeak");
            }
            C2254a c2254a = dVar2.f21587f;
            c2254a.getClass();
            if (dVar2.f21586c.requestAudioFocus(dVar2.d, 3, 2) != 1) {
                Log.d("CameraMainViewModel", "failed to require audio focus.", new Object[0]);
                return;
            }
            if (!(c2254a.f21583a != null)) {
                Log.d("TTSHelper", "Initializing TTS Engine", new Object[0]);
                TextToSpeech.OnInitListener onInitListener = new TextToSpeech.OnInitListener() { // from class: e5.c
                    @Override // android.speech.tts.TextToSpeech.OnInitListener
                    public final void onInit(int i10) {
                        d dVar3 = dVar2;
                        Log.d("TTSHelper", C0644w3.i("buildRecognizeDataHolder completed: ", i10), new Object[0]);
                        dVar3.f21588g = i10;
                        d.C0294d c0294d = dVar3.f21589h;
                        if (c0294d != null) {
                            dVar3.b(c0294d.f21598a, c0294d.b, null);
                            dVar3.f21589h = null;
                        }
                    }
                };
                if (c2254a.f21583a == null) {
                    c2254a.f21583a = new TextToSpeech(dVar2.b, onInitListener);
                }
                c2254a.f21583a.setOnUtteranceProgressListener(dVar2.f21593l);
            }
            Handler handler = dVar2.f21585a;
            d.a aVar2 = dVar2.f21592k;
            handler.removeCallbacks(aVar2);
            handler.postDelayed(aVar2, dVar2.e);
            if (dVar2.f21588g != -2) {
                dVar2.b(listQ, aVar, bundle);
                return;
            }
            d.C0294d c0294d = dVar2.f21589h;
            if (c0294d != null) {
                dVar2.a(c0294d.b, false);
            }
            dVar2.f21589h = new d.C0294d(listQ, aVar);
        }
    }

    @Override // androidx.view.ViewModel
    public final void onCleared() {
        super.onCleared();
        M.g gVarA = a();
        gVarA.f5057c.set(false);
        C1113c.a(new Animator[]{gVarA.f5059g}, Yb.d.f10301a);
        gVarA.f5059g = null;
        gVarA.f5056a.clear();
        gVarA.b.clear();
        if (gVarA.b()) {
            gVarA.e.onComplete();
            gVarA.e = null;
        }
        e5.d dVar = (e5.d) this.f18261a.getValue();
        dVar.f21585a.removeCallbacksAndMessages(null);
        dVar.c();
    }
}
