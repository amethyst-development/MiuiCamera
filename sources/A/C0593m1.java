package A;

import M0.f;
import V3.InterfaceC1065d0;
import V3.InterfaceC1087o0;
import V3.InterfaceC1088p;
import V3.InterfaceC1097u;
import com.android.camera.ThermalDetector;
import com.android.camera.b;
import com.android.camera.features.mode.cinemaster.CinemasterModule;
import com.android.camera.fragment.BaseFragmentPagerAdapter;
import com.android.camera.log.Log;
import com.google.android.exoplayer2.audio.SilenceSkippingAudioProcessor;
import com.google.android.material.color.utilities.DynamicScheme;
import com.google.android.material.color.utilities.MaterialDynamicColors;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.function.Function;
import s3.InterfaceC3314j;

/* JADX INFO: renamed from: A.m1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0593m1 implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f338a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [Tc.s.a.b(boolean):void, com.android.camera.Camera.dispatchTouchEvent(android.view.MotionEvent):boolean, com.android.camera.features.mode.cinemaster.CinemasterModule.onBackPressed():boolean, com.android.camera.litegallery.b.b(com.android.camera.litegallery.a):java.util.concurrent.CompletableFuture, com.android.camera.module.Camera2Module.isBlockSnap():boolean, com.google.android.material.color.utilities.MaterialDynamicColors.onTertiaryFixedVariant():com.google.android.material.color.utilities.DynamicColor, com.google.android.material.color.utilities.MaterialDynamicColors.secondaryFixedDim():com.google.android.material.color.utilities.DynamicColor, com.google.android.material.color.utilities.MaterialDynamicColors.surfaceDim():com.google.android.material.color.utilities.DynamicColor, com.google.android.material.color.utilities.MaterialDynamicColors.surfaceTint():com.google.android.material.color.utilities.DynamicColor, com.google.android.material.color.utilities.MaterialDynamicColors.tertiaryContainer():com.google.android.material.color.utilities.DynamicColor, com.google.android.material.color.utilities.MaterialDynamicColors.tertiaryFixed():com.google.android.material.color.utilities.DynamicColor, com.google.android.material.color.utilities.MaterialDynamicColors.textSecondaryAndTertiaryInverseDisabled():com.google.android.material.color.utilities.DynamicColor] */
    public /* synthetic */ C0593m1(int i10) {
        this.f338a = i10;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera.features.mode.cinemaster.CinemasterModule.qj(V3.u):java.lang.Boolean */
    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        boolean z4;
        switch (this.f338a) {
            case 0:
                return Boolean.valueOf(((V3.e1) obj).isExtraMenuShowing());
            case 1:
                return (ThermalDetector.c) ((WeakReference) obj).get();
            case 2:
                return Boolean.valueOf(((InterfaceC3314j) obj).x0());
            case 3:
                V3.R0 r02 = (V3.R0) obj;
                return Boolean.valueOf((r02.isDoingAction() || r02.isRecording()) ? false : true);
            case 4:
                return Boolean.valueOf(((InterfaceC1065d0) obj).Wb(7, 254));
            case 5:
                b.C0201b c0201b = (b.C0201b) obj;
                boolean z7 = false;
                if (!c0201b.i()) {
                    Iterator<P9.r> itE = c0201b.e();
                    while (true) {
                        if (itE.hasNext()) {
                            P9.r next = itE.next();
                            synchronized (next.f7882m) {
                                try {
                                    long jCurrentTimeMillis = System.currentTimeMillis();
                                    z4 = false;
                                    for (P9.o oVar : next.f7880k.values()) {
                                        if (jCurrentTimeMillis - oVar.f7740I < SilenceSkippingAudioProcessor.DEFAULT_PADDING_SILENCE_US) {
                                            z4 = true;
                                        } else {
                                            Log.e("PostProcessor", "shouldBlockOneByOneCapture : timeout data timestamp = " + oVar.e, new Object[0]);
                                        }
                                    }
                                } finally {
                                }
                                break;
                            }
                            if (z4) {
                                z7 = true;
                            }
                        }
                    }
                }
                return Boolean.valueOf(z7);
            case 6:
                return ((File) obj).getName();
            case 7:
                ((f.a) obj).getClass();
                return Float.valueOf(1.0f);
            case 8:
                return Boolean.valueOf(((InterfaceC1065d0) obj).Wb(7, 65520));
            case 9:
                return Boolean.valueOf(((V3.A) obj).Ob());
            case 10:
                return Boolean.valueOf(((V3.R0) obj).isPrepareRecording());
            case 11:
                return Boolean.valueOf(((InterfaceC1065d0) obj).M8(4, 16));
            case 12:
                return Boolean.valueOf(((InterfaceC1088p) obj).onShutterButtonClick(10));
            case 13:
                return ((DynamicScheme) obj).primaryPalette;
            case 14:
                return ((DynamicScheme) obj).neutralPalette;
            case 15:
                return MaterialDynamicColors.lambda$tertiaryFixed$132((DynamicScheme) obj);
            case 16:
                return ((DynamicScheme) obj).tertiaryPalette;
            case 17:
                return MaterialDynamicColors.lambda$textSecondaryAndTertiaryInverseDisabled$159((DynamicScheme) obj);
            case 18:
                return ((DynamicScheme) obj).secondaryPalette;
            case 19:
                return ((DynamicScheme) obj).tertiaryPalette;
            case 20:
                return CinemasterModule.lambda$onBackPressed$7((InterfaceC1097u) obj);
            case 21:
                return ((BaseFragmentPagerAdapter) obj).f13272a;
            case 22:
                Log.d(com.android.camera.litegallery.b.f15543a, X.j((Throwable) obj, new StringBuilder("getLoadCompletableFuture Exception occurred: ")), new Object[0]);
                return null;
            default:
                return Boolean.valueOf(((InterfaceC1087o0) obj).Ne());
        }
    }
}
