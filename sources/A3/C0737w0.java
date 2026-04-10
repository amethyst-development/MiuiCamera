package A3;

import M0.f;
import V3.InterfaceC1065d0;
import android.app.Activity;
import android.app.Dialog;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import ca.HandlerThreadC1434a;
import com.android.camera.ActivityBase;
import com.android.camera.Camera;
import com.android.camera.features.mode.pro.photo.ProModule;
import com.android.camera.fragment.manually.adapter.ManuallyConfigAdapter;
import com.android.camera.module.BaseModule;
import com.google.android.material.color.utilities.DynamicScheme;
import com.google.android.material.color.utilities.MaterialDynamicColors;
import java.util.function.Function;
import s0.C3294f;
import w9.C3596a;

/* JADX INFO: renamed from: A3.w0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0737w0 implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f834a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [A.N0.accept(java.lang.Object):void, A3.B.accept(java.lang.Object):void, A3.Q0.E8():boolean, F3.k.d(int, int, io.reactivex.Observer<F3.m>, java.lang.String[]):void, L0.e0.a(L0.f, L0.F):android.graphics.Rect, M0.f.b(L0.A):java.util.Optional<java.lang.String>, N0.g.a():L0.F, N0.g.b():java.util.Optional, O5.k.f():void, P5.g.s():java.lang.Byte, Qc.e.a(int, android.view.View):void, ca.a.b.a(java.lang.String):ca.a$a, com.android.camera.effect.EffectController.Q(float, float):void, com.android.camera.features.mode.pro.photo.ProModule.calculateTimeout():long, com.android.camera.fragment.dual.FragmentZoomPanel.Zh(com.android.camera.fragment.dual.FragmentZoomPanel$c):void, com.android.camera.fragment.dual.FragmentZoomPanel.notifyAfterFrameAvailable(int):void, com.android.camera.fragment.dual.FragmentZoomToggle.provideAnimateElement(int, java.util.List<io.reactivex.Completable>, int):void, com.android.camera.fragment.film.FragmentFilmPreview.wc(android.view.View):void, com.android.camera.fragment.top.FragmentTopAlert.alertAudioZoomIndicator(boolean):void, com.android.camera.module.BaseModule.getDisplayRotation():int, com.android.camera.module.BaseModule.lambda$exitAutoHibernation$25():void, com.android.camera.ui.FocusView.t():void, com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCineManually.onRecordingPrepare():void, com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCineManually.updateEVState(int):void, com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCinemasterClient.getModule():java.util.Optional<com.android.camera.module.J>, com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCinemasterProcess.getModule():java.util.Optional<com.android.camera.module.J>, com.android.camera2.compat.theme.custom.mm.friend.FragmentFriendHost.getModule():java.util.Optional<com.android.camera.module.J>, com.google.android.material.color.utilities.MaterialDynamicColors.onError():com.google.android.material.color.utilities.DynamicColor, com.google.android.material.color.utilities.MaterialDynamicColors.onErrorContainer():com.google.android.material.color.utilities.DynamicColor, com.google.android.material.color.utilities.MaterialDynamicColors.onSecondaryContainer():com.google.android.material.color.utilities.DynamicColor, com.google.android.material.color.utilities.MaterialDynamicColors.onSurface():com.google.android.material.color.utilities.DynamicColor, com.google.android.material.color.utilities.MaterialDynamicColors.onTertiaryFixed():com.google.android.material.color.utilities.DynamicColor, com.google.android.material.color.utilities.MaterialDynamicColors.outlineVariant():com.google.android.material.color.utilities.DynamicColor, com.google.android.material.color.utilities.MaterialDynamicColors.secondary():com.google.android.material.color.utilities.DynamicColor, com.google.android.material.color.utilities.MaterialDynamicColors.tertiary():com.google.android.material.color.utilities.DynamicColor, com.xiaomi.milive.music.FragmentLiveBaseMusic.mf(com.xiaomi.milive.data.MusicItem):void, o5.f.A(android.graphics.Rect):void] */
    public /* synthetic */ C0737w0(int i10) {
        this.f834a = i10;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f834a) {
            case 0:
                return Boolean.valueOf(((Rc.i) obj).isShowing());
            case 1:
                return ((ActivityBase) obj).Si().f18265h;
            case 2:
                return ((Camera) obj).Si().f18266i;
            case 3:
                return Long.valueOf(((T3.a) obj).x6());
            case 4:
                return ProModule.lambda$calculateTimeout$1((b0.A0) obj);
            case 5:
                return Integer.valueOf(C3294f.f((Activity) obj));
            case 6:
                return ((f.a) obj).b;
            case 7:
                return ((V3.G) obj).nc();
            case 8:
                return ((C3596a) obj).f29875h;
            case 9:
                return Boolean.valueOf(((Rc.f) obj).m8());
            case 10:
                return ((Dialog) obj).getWindow();
            case 11:
                return Boolean.valueOf(((Rc.h) obj).isShowing());
            case 12:
                return Boolean.valueOf(((V3.l1) obj).li());
            case 13:
                return ((RecyclerView) obj).getAdapter();
            case 14:
                return Integer.valueOf(((ManuallyConfigAdapter) ((RecyclerView.Adapter) obj)).d);
            case 15:
                return Integer.valueOf(((InterfaceC1065d0) obj).D4(7));
            case 16:
                return new HandlerThreadC1434a.C0197a((String) obj);
            case 17:
                return Float.valueOf(((a4.c) obj).l0());
            case 18:
                return BaseModule.lambda$exitAutoHibernation$24((FragmentActivity) obj);
            case 19:
                return BaseModule.lambda$getDisplayRotation$12((com.android.camera.module.K) obj);
            case 20:
                return ((RecyclerView) obj).getAdapter();
            case 21:
                return ((RecyclerView) obj).getAdapter();
            case 22:
                return ((DynamicScheme) obj).secondaryPalette;
            case 23:
                return ((DynamicScheme) obj).secondaryPalette;
            case 24:
                return MaterialDynamicColors.lambda$onErrorContainer$101((DynamicScheme) obj);
            case 25:
                return ((DynamicScheme) obj).tertiaryPalette;
            case 26:
                return MaterialDynamicColors.lambda$onTertiaryFixed$138((DynamicScheme) obj);
            case 27:
                return MaterialDynamicColors.lambda$outlineVariant$45((DynamicScheme) obj);
            case 28:
                return ((DynamicScheme) obj).errorPalette;
            default:
                return MaterialDynamicColors.lambda$onSurface$32((DynamicScheme) obj);
        }
    }
}
