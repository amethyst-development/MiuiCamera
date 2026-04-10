package A;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.android.camera.R;
import com.android.camera.fragment.top.FragmentTopAlert;
import com.android.camera.log.DumpTrace;
import com.android.camera.ui.StrokeAdaptiveTextView;
import com.android.camera2.compat.theme.MiThemeCompat;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;
import com.google.android.exoplayer2.Bundleable;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.text.Cue;
import com.google.firebase.FirebaseCommonRegistrar;
import com.google.firebase.platforminfo.LibraryVersionComponent;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.continuity.netbus.d;
import g6.C2634a;
import java.util.List;
import okio.Path;
import p2.c;
import r2.C3211a;
import r2.g;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class S implements c.b, g.b, Bundleable.Creator, LibraryVersionComponent.VersionExtractor, d.InterfaceC0269d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f147a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.android.camera.fragment.bottom.FragmentBottomPopupTips.ib(int, boolean, boolean, java.lang.Object[]):void, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getVideoPrompterItemBuilder():r2.g$a, com.google.android.exoplayer2.PlaybackException.<clinit>():void, com.google.android.exoplayer2.text.Cue.<clinit>():void, com.google.firebase.FirebaseCommonRegistrar.getComponents():java.util.List<com.google.firebase.components.Component<?>>, com.xiaomi.continuity.netbus.NetBusManager.<init>(android.content.Context):void] */
    public /* synthetic */ S(int i10) {
        this.f147a = i10;
    }

    public static int c(int i10, int i11, List list) {
        return (list.size() * i10) + i11;
    }

    public static View d(FragmentTopAlert fragmentTopAlert, int i10, ViewGroup viewGroup) {
        return LayoutInflater.from(fragmentTopAlert.getContext()).inflate(i10, viewGroup);
    }

    public static String e(float f10, String str) {
        return str + f10;
    }

    public static String f(int i10, String str, int i11) {
        return i10 + str + i11;
    }

    public static String g(int i10, StringBuilder sb2) {
        sb2.append(DumpTrace.getCallers(i10));
        return sb2.toString();
    }

    public static String h(Exception exc, StringBuilder sb2) {
        sb2.append(exc.getMessage());
        return sb2.toString();
    }

    public static String i(String str, int i10, int i11) {
        return str.substring(i11, str.length() - i10);
    }

    public static String j(StringBuilder sb2, boolean z4, String str) {
        sb2.append(z4);
        sb2.append(str);
        return sb2.toString();
    }

    public static String k(Path path, String str) {
        return str + path;
    }

    public static void l(Ib.i iVar, String str, String str2, String str3, String str4) {
        iVar.c(str2, str);
        iVar.c(str4, str3);
        iVar.d();
    }

    public static void m(Exception exc, StringBuilder sb2, String str) {
        sb2.append(exc.getMessage());
        com.xiaomi.onetrack.util.r.b(str, sb2.toString());
    }

    @Override // p2.c.b
    public void a(View view) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        StrokeAdaptiveTextView strokeAdaptiveTextView = (StrokeAdaptiveTextView) view.findViewById(R.id.tip_text);
        ImageView imageView = (ImageView) view.findViewById(R.id.tip_image);
        C2634a.f(strokeAdaptiveTextView, MiThemeCompat.getImpl().getOperationCommon().getCustomFont(), 700);
        Y.a aVar = Y.a.f10219f;
        strokeAdaptiveTextView.setEnableStroke(!aVar.b);
        layoutParams.gravity = 8388691;
        p2.j jVar = (p2.j) view.getTag();
        Object obj = jVar.f27384l;
        if (obj instanceof fb.d) {
            fb.d dVar = (fb.d) obj;
            p2.c cVar = (p2.c) view.getTag();
            jVar.f27422y = dVar.b;
            StrokeAdaptiveTextView strokeAdaptiveTextView2 = (StrokeAdaptiveTextView) view.findViewById(R.id.tip_text);
            C2634a.f(strokeAdaptiveTextView2, MiThemeCompat.getImpl().getOperationCommon().getCustomFont(), 700);
            strokeAdaptiveTextView2.setEnableStroke(!aVar.b);
            strokeAdaptiveTextView2.setTextColor(com.android.camera.data.data.o.x());
            Resources resources = Global.getApplication().getResources();
            String string = resources.getString(R.string.gt0, resources.getString(R.string.gg5));
            String string2 = resources.getString(R.string.gsz, resources.getString(R.string.gg5));
            int i10 = dVar.f22145a;
            if (i10 == 4) {
                view.setVisibility(8);
                view.setEnabled(false);
                view.setImportantForAccessibility(4);
                jVar.f27421x = dVar.f22145a;
            } else {
                if (i10 == 3) {
                    strokeAdaptiveTextView2.setText(strokeAdaptiveTextView2.getResources().getString(R.string.g2j, String.valueOf(jVar.f27422y)));
                    strokeAdaptiveTextView2.setVisibility(8);
                    view.setFocusable(true);
                    view.setContentDescription(string2);
                } else if (i10 == 2) {
                    strokeAdaptiveTextView2.setText(strokeAdaptiveTextView2.getResources().getString(R.string.g2j, String.valueOf(jVar.f27422y)));
                    view.setFocusable(true);
                    view.setContentDescription(string);
                } else {
                    view.setVisibility(8);
                }
                if (C0628t2.f402f.d && jVar.f27419V) {
                    view.sendAccessibilityEvent(128);
                    jVar.f27419V = false;
                }
                view.setEnabled(true);
                view.setImportantForAccessibility(1);
                boolean z4 = dVar.f22145a == 2;
                cVar.f27385m = z4;
                jVar.c(view, z4, false);
                jVar.f27421x = dVar.f22145a;
            }
        }
        com.android.camera.features.mode.capture.A.g(imageView, jVar.f27385m);
        com.android.camera.features.mode.capture.A.e(view);
    }

    @Override // com.xiaomi.continuity.netbus.d.InterfaceC0269d
    public void b(Exception exc) {
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.google.firebase.FirebaseCommonRegistrar.d(android.content.Context):java.lang.String */
    @Override // com.google.firebase.platforminfo.LibraryVersionComponent.VersionExtractor
    public String extract(Object obj) {
        return FirebaseCommonRegistrar.lambda$getComponents$2((Context) obj);
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.google.android.exoplayer2.text.Cue.a(android.os.Bundle):com.google.android.exoplayer2.text.Cue */
    @Override // com.google.android.exoplayer2.Bundleable.Creator
    public Bundleable fromBundle(Bundle bundle) {
        switch (this.f147a) {
            case 11:
                return new PlaybackException(bundle);
            default:
                return Cue.fromBundle(bundle);
        }
    }

    @Override // r2.g.b
    public C3211a updateResource(int i10) {
        switch (this.f147a) {
            case 10:
                return TopConfigItemUtil.getVideoPrompterItemBuilder$lambda$460(i10);
            case 17:
                e0.q qVarF = Z.a.f();
                boolean zX = com.android.camera.data.data.o.X(qVarF.B(qVarF.f21573r));
                int iH = c4.i.f11670a.h();
                C3211a c3211a = new C3211a();
                c3211a.f27802a = iH;
                c3211a.b = 0;
                c3211a.f27803c = R.string.frf;
                c3211a.f27804f = null;
                c3211a.f27805g = zX;
                c3211a.f27806h = true;
                c3211a.f27807i = null;
                c3211a.d = -1;
                c3211a.e = null;
                c3211a.f27808j = false;
                c3211a.f27809k = true;
                return c3211a;
            default:
                boolean zD0 = com.android.camera.data.data.o.d0(i10);
                C3211a c3211a2 = new C3211a();
                c3211a2.f27802a = R.drawable.ic_config_speech_shutter_top_mm;
                c3211a2.b = 0;
                c3211a2.f27803c = R.string.gni;
                c3211a2.f27804f = null;
                c3211a2.f27805g = zD0;
                c3211a2.f27806h = true;
                c3211a2.f27807i = null;
                c3211a2.d = -1;
                c3211a2.e = null;
                c3211a2.f27808j = false;
                c3211a2.f27809k = true;
                return c3211a2;
        }
    }
}
