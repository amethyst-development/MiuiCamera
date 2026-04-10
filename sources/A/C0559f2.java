package A;

import F3.m;
import I2.InterfaceC0884a;
import android.content.Context;
import android.graphics.Canvas;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.android.camera.ActivityBase;
import com.android.camera.Camera;
import com.android.camera.R;
import com.android.camera.fragment.FragmentPanorama;
import com.android.camera.fragment.FragmentWideSelfie;
import com.android.camera.fragment.modeselector.menu.FragmentBottomMenuBase;
import com.android.camera.fragment.watermark.wmSettingV2.preference.WmIconPreference;
import com.android.camera.log.LogU;
import com.android.camera.module.BaseModule;
import com.android.camera.ui.GLTextureView;
import com.android.camera2.compat.theme.custom.cv.ui.BottomMenuTextView;
import com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCinemasterProcess;
import com.android.camera2.compat.theme.custom.mm.cinemaster.view.CinePopupView;
import com.google.android.material.canvas.CanvasCompat;
import com.google.android.material.navigation.NavigationView;
import com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase;
import h2.C2676c;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.functions.BiFunction;
import javax.microedition.khronos.egl.EGLContext;
import miuix.visual.check.VisualCheckBox;
import miuix.visual.check.VisualCheckGroup;
import n9.C3012E;
import r2.C3211a;
import r2.g;
import xc.C3634a;

/* JADX INFO: renamed from: A.f2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0559f2 implements BiFunction, VisualCheckGroup.b, GLTextureView.g, ObservableOnSubscribe, CinePopupView.ClickEventListener, CanvasCompat.CanvasOperation, SingleOnSubscribe, FragmentBottomMenuBase.a, g.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f299a;
    public final /* synthetic */ Object b;

    public /* synthetic */ C0559f2(Object obj, int i10) {
        this.f299a = i10;
        this.b = obj;
    }

    @Override // com.android.camera.ui.GLTextureView.g
    public EGLContext a() {
        switch (this.f299a) {
            case 2:
                Context context = ((FragmentPanorama) this.b).getContext();
                if (context == null) {
                    return null;
                }
                return ((ActivityBase) context).f11988k0.f27132p.f1145g;
            default:
                return ((ActivityBase) ((FragmentWideSelfie) this.b).getContext()).f11988k0.f27132p.f1145g;
        }
    }

    @Override // io.reactivex.functions.BiFunction
    public Object apply(Object obj, Object obj2) throws m.a {
        E3.i iVar = (E3.i) obj;
        Camera.Aj((Camera) this.b, iVar, (F3.m) obj2);
        return iVar;
    }

    @Override // miuix.visual.check.VisualCheckGroup.b
    public void c(VisualCheckGroup visualCheckGroup, int i10) {
        C3634a c3634a;
        ImageView imageView;
        C3634a c3634a2;
        ImageView imageView2;
        C3634a c3634a3;
        ImageView imageView3;
        WmIconPreference wmIconPreference = (WmIconPreference) this.b;
        if (i10 == R.id.wm_icon_off) {
            LogU.i("WmIconPreference", "click close icon");
            VisualCheckBox visualCheckBox = wmIconPreference.f15230f;
            if (visualCheckBox == null || visualCheckBox.getId() != i10) {
                com.xiaomi.cam.watermark.b bVarA = C3012E.f26691a.a();
                kotlin.jvm.internal.l.c(bVarA);
                if (!bVarA.E()) {
                    b4.c(wmIconPreference.getContext(), R.string.gjz, false);
                    VisualCheckBox visualCheckBox2 = wmIconPreference.f15230f;
                    if (visualCheckBox2 != null) {
                        visualCheckBox2.setChecked(true);
                        return;
                    }
                    return;
                }
            }
            VisualCheckBox visualCheckBox3 = (VisualCheckBox) visualCheckGroup.findViewById(i10);
            VisualCheckBox visualCheckBox4 = wmIconPreference.f15230f;
            if (visualCheckBox4 != null && (imageView3 = (ImageView) visualCheckBox4.findViewById(R.id.watermark_icon_item_delete_icon)) != null) {
                imageView3.setVisibility(4);
            }
            wmIconPreference.f15230f = visualCheckBox3;
            C3012E c3012e = C3012E.f26691a;
            com.xiaomi.cam.watermark.b bVarA2 = c3012e.a();
            if (bVarA2 != null) {
                bVarA2.d(false);
            }
            com.xiaomi.cam.watermark.b bVarA3 = c3012e.a();
            if (bVarA3 != null) {
                bVarA3.J(null, false);
            }
            com.xiaomi.cam.watermark.b bVarA4 = c3012e.a();
            if (bVarA4 != null && (c3634a3 = bVarA4.l().f28812c) != null) {
                G4.a.h("image_off", c3634a3.a());
            }
        } else if (i10 == R.id.wm_icon_default) {
            LogU.i("WmIconPreference", "click default icon");
            VisualCheckBox visualCheckBox5 = (VisualCheckBox) visualCheckGroup.findViewById(i10);
            VisualCheckBox visualCheckBox6 = wmIconPreference.f15230f;
            if (visualCheckBox6 != null && (imageView2 = (ImageView) visualCheckBox6.findViewById(R.id.watermark_icon_item_delete_icon)) != null) {
                imageView2.setVisibility(4);
            }
            wmIconPreference.f15230f = visualCheckBox5;
            C3012E c3012e2 = C3012E.f26691a;
            com.xiaomi.cam.watermark.b bVarA5 = c3012e2.a();
            if (bVarA5 != null) {
                com.xiaomi.cam.watermark.b bVarA6 = c3012e2.a();
                bVarA5.J(bVarA6 != null ? bVarA6.r() : null, false);
            }
            com.xiaomi.cam.watermark.b bVarA7 = c3012e2.a();
            if (bVarA7 != null) {
                bVarA7.d(true);
            }
            com.xiaomi.cam.watermark.b bVarA8 = c3012e2.a();
            if (bVarA8 != null && (c3634a2 = bVarA8.l().f28812c) != null) {
                G4.a.h("image_default", c3634a2.a());
            }
        } else if (wmIconPreference.f15232h.contains(Integer.valueOf(i10))) {
            int iIndexOf = wmIconPreference.f15232h.indexOf(Integer.valueOf(i10));
            VisualCheckBox visualCheckBox7 = (VisualCheckBox) visualCheckGroup.findViewById(i10);
            VisualCheckBox visualCheckBox8 = wmIconPreference.f15230f;
            if (visualCheckBox8 != null && (imageView = (ImageView) visualCheckBox8.findViewById(R.id.watermark_icon_item_delete_icon)) != null) {
                imageView.setVisibility(4);
            }
            ((ImageView) visualCheckBox7.findViewById(R.id.watermark_icon_item_delete_icon)).setVisibility(0);
            wmIconPreference.f15230f = visualCheckBox7;
            Object tag = visualCheckBox7.getTag();
            String str = tag instanceof String ? (String) tag : null;
            if (str != null) {
                strSubstring = str.substring(Cg.p.a0(str, '/', 0, 6) + 1);
                kotlin.jvm.internal.l.e(strSubstring, "substring(...)");
            }
            C3012E c3012e3 = C3012E.f26691a;
            com.xiaomi.cam.watermark.b bVarA9 = c3012e3.a();
            if (bVarA9 != null) {
                bVarA9.J("userData/current/icon/" + strSubstring, false);
            }
            com.xiaomi.cam.watermark.b bVarA10 = c3012e3.a();
            if (bVarA10 != null) {
                bVarA10.d(true);
            }
            com.xiaomi.cam.watermark.b bVarA11 = c3012e3.a();
            if (bVarA11 != null) {
                bVarA11.H();
            }
            LogU.i("WmIconPreference", "click custom icon item , fileName: " + strSubstring);
            com.xiaomi.cam.watermark.b bVarA12 = c3012e3.a();
            if (bVarA12 != null && (c3634a = bVarA12.l().f28812c) != null) {
                G4.a.h("image_customize_" + (iIndexOf + 1), c3634a.a());
            }
        }
        InterfaceC0884a interfaceC0884a = wmIconPreference.f15234j;
        if (interfaceC0884a != null) {
            interfaceC0884a.T4(true);
        }
    }

    @Override // com.android.camera.fragment.modeselector.menu.FragmentBottomMenuBase.a
    public TextView e(ViewGroup viewGroup) {
        BottomMenuTextView bottomMenuTextView = (BottomMenuTextView) LayoutInflater.from(((C2676c) this.b).f22306a).inflate(R.layout.e7k, viewGroup, false);
        bottomMenuTextView.needAlpha(false);
        return bottomMenuTextView;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.cinemaster.view.CinePopupView.ClickEventListener
    public void onStartBtnClick(int i10, boolean z4, boolean z7, boolean z10) {
        ((FragmentCinemasterProcess) this.b).lambda$initListener$2(i10, z4, z7, z10);
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.google.android.material.navigation.NavigationView.a(com.google.android.material.navigation.NavigationView, android.graphics.Canvas):void */
    @Override // com.google.android.material.canvas.CanvasCompat.CanvasOperation
    public void run(Canvas canvas) {
        ((NavigationView) this.b).lambda$dispatchDraw$0(canvas);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // io.reactivex.ObservableOnSubscribe
    public void subscribe(ObservableEmitter observableEmitter) {
        ((BaseModule) this.b).createUpdateEmitter(observableEmitter);
    }

    @Override // r2.g.b
    public C3211a updateResource(int i10) {
        b0.K k10 = (b0.K) this.b;
        int selectedTopMenuDrawable = k10.getSelectedTopMenuDrawable(i10);
        int iK = k10.k(i10);
        C3211a c3211a = new C3211a();
        c3211a.f27802a = selectedTopMenuDrawable;
        c3211a.b = 0;
        c3211a.f27803c = R.string.g67;
        c3211a.f27804f = null;
        c3211a.f27805g = false;
        c3211a.f27806h = true;
        c3211a.f27807i = null;
        c3211a.d = iK;
        c3211a.e = null;
        c3211a.f27808j = false;
        c3211a.f27809k = true;
        return c3211a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // io.reactivex.SingleOnSubscribe
    public void subscribe(SingleEmitter singleEmitter) throws Exception {
        ((DualVideoModuleBase) this.b).lambda$stopRecorder$43(singleEmitter);
    }
}
