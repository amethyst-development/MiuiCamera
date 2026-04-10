package W5;

import V3.InterfaceC1065d0;
import android.view.View;
import com.android.camera.features.mode.capture.f;
import com.android.camera.fragment.top.FragmentTopAlert;
import com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCinemasterProcess;
import com.android.camera2.compat.theme.custom.mm.friend.wizad.screen.NoWifiScreen;
import com.xiaomi.camera.mode.doc.ui.privacywatermark.WatermarkEditActivity;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9803a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a(Object obj, int i10) {
        this.f9803a = i10;
        this.b = obj;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera2.compat.theme.custom.mm.friend.wizad.screen.NoWifiScreen.b(com.android.camera2.compat.theme.custom.mm.friend.wizad.screen.NoWifiScreen, android.view.View):void */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f9803a) {
            case 0:
                ((NoWifiScreen) this.b).lambda$onResume$0(view);
                break;
            case 1:
                WatermarkEditActivity watermarkEditActivity = (WatermarkEditActivity) this.b;
                LinkedList linkedList = watermarkEditActivity.e;
                linkedList.clear();
                watermarkEditActivity.f18511k.submitList(linkedList);
                watermarkEditActivity.Si();
                watermarkEditActivity.Ri(watermarkEditActivity.f18506f.toJson(linkedList));
                watermarkEditActivity.Si();
                break;
            case 2:
                ((FragmentTopAlert) this.b).lambda$initView$0(view);
                break;
            case 3:
                ((FragmentCinemasterProcess) this.b).lambda$initView$1(view);
                break;
            default:
                ((com.xiaomi.milive.mode.a) this.b).getClass();
                T4.a.b("mi_live_click_kaleidoscope");
                InterfaceC1065d0.impl().ifPresent(new f(20));
                break;
        }
    }
}
