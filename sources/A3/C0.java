package A3;

import M0.f;
import P5.AbstractC1001i0;
import V3.InterfaceC1065d0;
import V3.InterfaceC1072h;
import a4.InterfaceC1160a;
import com.android.camera.fragment.BaseFragmentPagerAdapter;
import com.android.camera2.compat.theme.custom.mm.top.FragmentMiShotTopAlert;
import com.google.android.material.color.utilities.DynamicScheme;
import com.google.android.material.color.utilities.MaterialDynamicColors;
import java.util.function.Function;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0 implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f447a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [M0.f.e(int):float, P5.Z.n1(boolean):io.reactivex.Completable, P5.g.s():java.lang.Byte, U1.n.updateLayout():void, Z3.a.c():boolean, b0.D.y(int):boolean, com.android.camera.fragment.bottom.FragmentBottomPopupTips.updateLyingDirectHint(boolean, boolean):void, com.android.camera.fragment.top.FragmentTopAlert.alertUpdateValue(int, int, java.lang.String):void, com.android.camera.fragment.top.FragmentTopAlert.alertZoom(boolean):void, com.android.camera.litegallery.b.d():boolean, com.android.camera.module.SuperMoonModule.onKeyUp(int, android.view.KeyEvent):boolean, com.android.camera2.compat.theme.custom.mm.top.FragmentMiShotTopAlert.initTopAlertRotation(boolean, android.view.View, int, int):void, com.google.android.material.color.utilities.MaterialDynamicColors.controlActivated():com.google.android.material.color.utilities.DynamicColor, com.google.android.material.color.utilities.MaterialDynamicColors.onPrimary():com.google.android.material.color.utilities.DynamicColor, com.google.android.material.color.utilities.MaterialDynamicColors.onPrimaryFixed():com.google.android.material.color.utilities.DynamicColor, com.google.android.material.color.utilities.MaterialDynamicColors.primaryFixed():com.google.android.material.color.utilities.DynamicColor, com.google.android.material.color.utilities.MaterialDynamicColors.surfaceContainerLowest():com.google.android.material.color.utilities.DynamicColor, com.google.android.material.color.utilities.MaterialDynamicColors.tertiaryPaletteKeyColor():com.google.android.material.color.utilities.DynamicColor, com.google.android.material.color.utilities.MaterialDynamicColors.textPrimaryInverseDisableOnly():com.google.android.material.color.utilities.DynamicColor, com.google.android.material.color.utilities.MaterialDynamicColors.textSecondaryAndTertiaryInverse():com.google.android.material.color.utilities.DynamicColor, com.xiaomi.mimoji.common.module.MimojiVideoModule.onKeyUp(int, android.view.KeyEvent):boolean, o3.u.b(android.util.SparseArray<java.util.List<T.c>>, V3.a0, android.app.Activity):java.lang.String, ua.a.a.onActionItemClicked(android.view.ActionMode, android.view.MenuItem):boolean] */
    public /* synthetic */ C0(int i10) {
        this.f447a = i10;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera2.compat.theme.custom.mm.top.FragmentMiShotTopAlert.Gj(V3.d0):java.lang.Boolean */
    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f447a) {
            case 0:
                return Boolean.valueOf(!((InterfaceC1065d0) obj).u0(7).isEmpty());
            case 1:
                return Boolean.valueOf(((InterfaceC1065d0) obj).Wb(7, 16777206));
            case 2:
                ((f.a) obj).getClass();
                return Float.valueOf(1.0f);
            case 3:
                return ((L0.X) obj).f4543q;
            case 4:
                return ((w9.b) obj).f29888f;
            case 5:
                return Long.valueOf(((AbstractC1001i0) obj).e());
            case 6:
                return Boolean.valueOf(((a4.d) obj).Vh());
            case 7:
                return 1;
            case 8:
                return Boolean.valueOf(((V3.R0) obj).isDownCapturing());
            case 9:
                return Boolean.valueOf(((InterfaceC1065d0) obj).M8(4, 16));
            case 10:
                return Boolean.valueOf(((T3.a) obj).o9());
            case 11:
                return Boolean.valueOf(((InterfaceC1160a) obj).I5());
            case 12:
                return Boolean.valueOf(((InterfaceC1072h) obj).s1());
            case 13:
                return FragmentMiShotTopAlert.lambda$initTopAlertRotation$0((InterfaceC1065d0) obj);
            case 14:
                return ((DynamicScheme) obj).neutralPalette;
            case 15:
                return ((DynamicScheme) obj).primaryPalette;
            case 16:
                return MaterialDynamicColors.lambda$textSecondaryAndTertiaryInverse$155((DynamicScheme) obj);
            case 17:
                return ((DynamicScheme) obj).primaryPalette;
            case 18:
                return ((DynamicScheme) obj).tertiaryPalette;
            case 19:
                return ((DynamicScheme) obj).primaryPalette;
            case 20:
                return ((DynamicScheme) obj).neutralPalette;
            case 21:
                return MaterialDynamicColors.lambda$primaryFixed$104((DynamicScheme) obj);
            case 22:
                return Integer.valueOf(((InterfaceC1065d0) obj).D4(7));
            case 23:
                InterfaceC1065d0 interfaceC1065d0 = (InterfaceC1065d0) obj;
                return Boolean.valueOf(interfaceC1065d0.Wb(7, 251) || interfaceC1065d0.Wb(7, 4018));
            case 24:
                return ((BaseFragmentPagerAdapter) obj).f13272a;
            case 25:
                return Boolean.valueOf(((V3.R0) obj).isDoingAction());
            case 26:
                return Integer.valueOf(((T.c) obj).f8495a);
            default:
                return ((CharSequence) obj).toString();
        }
    }
}
