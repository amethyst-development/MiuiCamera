package androidx.appcompat.widget;

import A3.C0714o0;
import android.content.Context;
import android.graphics.Paint;
import android.os.IBinder;
import android.os.IInterface;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import b0.C1300h;
import com.android.camera.R;
import com.android.camera.data.data.j;
import com.android.camera.data.data.o;
import com.android.camera.features.mode.capture.y;
import com.android.camera.features.mode.capture.z;
import com.android.camera.ui.StrokeAdaptiveTextView;
import com.android.camera.ui.TopAlertSlideSwitchButton;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;
import com.xiaomi.continuity.netbus.b;
import com.xiaomi.continuity.netbus.d;
import com.xiaomi.idm.api.IDMClient;
import io.reactivex.CompletableEmitter;
import io.reactivex.CompletableOnSubscribe;
import j4.C2792a;
import java.util.List;
import java.util.Optional;
import kotlin.jvm.internal.l;
import p2.c;
import r2.C3211a;
import r2.g;
import y2.f;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements c.b, g.b, d.b, CompletableOnSubscribe {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10999a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.android.camera.fragment.bottom.FragmentBottomPopupTips.ib(int, boolean, boolean, java.lang.Object[]):void, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getPrivacyWatermarkItemBuilder():r2.g$a] */
    public /* synthetic */ a(int i10) {
        this.f10999a = i10;
    }

    public static int b(int i10, int i11, int i12, int i13) {
        return ((i10 - i11) / i12) + i13;
    }

    public static int c(int i10, Context context, int i11) {
        return context.getResources().getDimensionPixelSize(i10) + i11;
    }

    public static View d(ViewGroup viewGroup, int i10, ViewGroup viewGroup2, boolean z4) {
        return LayoutInflater.from(viewGroup.getContext()).inflate(i10, viewGroup2, z4);
    }

    public static String e(IDMClient iDMClient, StringBuilder sb2, String str) {
        sb2.append(iDMClient.getClientId());
        sb2.append(str);
        return sb2.toString();
    }

    public static String f(String str, int i10) {
        StringBuffer stringBuffer = new StringBuffer(str);
        stringBuffer.append(i10);
        return stringBuffer.toString();
    }

    public static String g(String str, String str2, String str3, int i10, String str4) {
        StringBuilder sb2 = new StringBuilder(i10);
        sb2.append(str);
        sb2.append(str2);
        sb2.append(str3);
        sb2.append(str4);
        return sb2.toString();
    }

    public static String h(StringBuilder sb2, String str, char c6) {
        sb2.append(str);
        sb2.append(c6);
        return sb2.toString();
    }

    public static /* synthetic */ void i(int i10, String str) {
        if (i10 != 0) {
            return;
        }
        NullPointerException nullPointerException = new NullPointerException(androidx.concurrent.futures.a.g(str, " must not be null"));
        l.j(nullPointerException, l.class.getName());
        throw nullPointerException;
    }

    public static void j(long j10, String str, StringBuilder sb2) {
        sb2.append(j10);
        Log.d(str, sb2.toString());
    }

    @Override // p2.c.b
    public void a(View view) {
        switch (this.f10999a) {
            case 2:
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
                StrokeAdaptiveTextView strokeAdaptiveTextView = (StrokeAdaptiveTextView) view.findViewById(R.id.smart_scene_text);
                ImageView imageView = (ImageView) view.findViewById(R.id.tip_image);
                p2.d dVar = (p2.d) view.getTag();
                String str = dVar.f27383k;
                imageView.setImageResource(dVar.f27378f);
                strokeAdaptiveTextView.setText(str);
                strokeAdaptiveTextView.setEnableStroke(!Y.a.f10219f.b);
                layoutParams.gravity = 81;
                break;
            default:
                TopAlertSlideSwitchButton topAlertSlideSwitchButton = (TopAlertSlideSwitchButton) view.findViewById(R.id.beauty_mode_switch);
                C1300h c1300h = (C1300h) Z.a.a().v(C1300h.class);
                boolean zM = Y.a.f10219f.m();
                topAlertSlideSwitchButton.setIndicatorColor(Y.d.f10231c.a(R.color.vector_picker_cv, zM));
                topAlertSlideSwitchButton.setBackgroundColor(j.T() ? Y.d.f10231c.a(R.color.beauty_mode_bg_color_square, zM) : Y.d.f10231c.a(R.color.vector_picker_cv, zM));
                topAlertSlideSwitchButton.setNormalColor(Y.d.f10231c.a(R.color.top_alert_slide_switch_normal_color, zM));
                topAlertSlideSwitchButton.setSelectColor(Y.d.f10231c.a(R.color.top_alert_slide_switch_select_color, zM));
                topAlertSlideSwitchButton.getBackgroundPaint().setAlpha(51);
                Paint backgroundPaint = topAlertSlideSwitchButton.getBackgroundPaint();
                backgroundPaint.setStyle(Paint.Style.STROKE);
                backgroundPaint.setStrokeWidth(5.0f);
                topAlertSlideSwitchButton.k(c1300h, 188, true);
                View viewFindViewById = view.findViewById(R.id.focus_area_cl);
                View viewFindViewById2 = view.findViewById(R.id.focus_area_or);
                Optional map = Optional.of(c1300h).map(new C0714o0(16));
                if (map.isPresent() && ((List) map.get()).size() >= 2) {
                    viewFindViewById.setContentDescription(view.getResources().getString(((com.android.camera.data.data.d) ((List) map.get()).get(0)).f12799k));
                    viewFindViewById2.setContentDescription(view.getResources().getString(((com.android.camera.data.data.d) ((List) map.get()).get(1)).f12799k));
                    topAlertSlideSwitchButton.getChildAt(0).setImportantForAccessibility(2);
                    topAlertSlideSwitchButton.getChildAt(1).setImportantForAccessibility(2);
                }
                viewFindViewById.setOnClickListener(new y(0));
                viewFindViewById2.setOnClickListener(new z(0));
                break;
        }
    }

    @Override // com.xiaomi.continuity.netbus.d.b
    public Object asInterface(IBinder iBinder) {
        int i10 = b.a.f18661a;
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.xiaomi.continuity.netbus.IDeviceService");
        if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof com.xiaomi.continuity.netbus.b)) {
            return (com.xiaomi.continuity.netbus.b) iInterfaceQueryLocalInterface;
        }
        b.a.C0267a c0267a = new b.a.C0267a();
        c0267a.f18662a = iBinder;
        return c0267a;
    }

    @Override // io.reactivex.CompletableOnSubscribe
    public void subscribe(CompletableEmitter completableEmitter) {
        f.impl().ifPresent(new com.android.camera.features.mode.capture.f(29));
        completableEmitter.onComplete();
    }

    @Override // r2.g.b
    public C3211a updateResource(int i10) {
        switch (this.f10999a) {
            case 4:
                return TopConfigItemUtil.getPrivacyWatermarkItemBuilder$lambda$296(i10);
            default:
                boolean zG = C2792a.g();
                boolean zA = o.A(i10);
                C3211a c3211a = new C3211a();
                c3211a.f27802a = R.drawable.ic_vector_config_ai_audio_zoom_mm;
                c3211a.b = R.raw.extra_anim_ai_audio_zoom_mm;
                c3211a.f27803c = R.string.gas;
                c3211a.f27804f = null;
                c3211a.f27805g = zA;
                c3211a.f27806h = true;
                c3211a.f27807i = null;
                c3211a.d = -1;
                c3211a.e = null;
                c3211a.f27808j = zG;
                c3211a.f27809k = true;
                return c3211a;
        }
    }
}
