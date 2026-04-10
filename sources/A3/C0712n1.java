package A3;

import A.RunnableC0648x2;
import V3.InterfaceC1067e0;
import android.view.View;
import android.widget.ImageView;
import com.android.camera.R;
import com.android.camera.log.Log;
import com.android.camera2.compat.theme.custom.mm.top.extratopbar.IExtraTopBarLayout;
import com.xiaomi.camera.rx.CameraSchedulers;
import java.util.function.Consumer;

/* JADX INFO: renamed from: A3.n1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0712n1 implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f776a;
    public final /* synthetic */ int b;

    public /* synthetic */ C0712n1(int i10, int i11) {
        this.f776a = i11;
        this.b = i10;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f776a) {
            case 0:
                com.android.camera.data.data.v.t0(((com.android.camera.module.J) obj).getModuleIndex(), true);
                a4.c.impl().ifPresent(new C0747z1(this.b, 0));
                break;
            case 1:
                ((V3.n1) obj).T8(this.b);
                break;
            case 2:
                ((V3.c1) obj).alertAutoHibernationDescTip("auto_hibernation_desc", 0, this.b, 5000L);
                break;
            case 3:
                int i10 = this.b;
                V3.c1 c1Var = (V3.c1) obj;
                InterfaceC1067e0 videoTag = c1Var.getVideoTag();
                if (videoTag != null) {
                    if (i10 == 0) {
                        com.android.camera.ui.B0 b02 = (com.android.camera.ui.B0) videoTag;
                        Log.d("VideoTagView", "handleTagRecordingPrepare: ", new Object[0]);
                        b02.f15936a = 0;
                        b02.d = 0L;
                        b02.e = 0L;
                        b02.f15944l = true;
                        b02.f15938f = false;
                        b02.f15939g = true;
                        b02.b();
                        b02.f15942j.setTextColor(Y.d.f10231c.a(R.color.menu_text_normal, true));
                        b02.f15943k.getDrawable().setTint(Y.d.f10231c.a(R.color.menu_text_normal, true));
                        ImageView imageView = b02.f15943k;
                        Y.a aVar = Y.a.f10219f;
                        imageView.setBackgroundResource(aVar.b ? 0 : R.drawable.video_tag);
                        b02.f15946n.setBackgroundResource(aVar.b ? R.drawable.bg_video_tag_light_cv : R.drawable.bg_video_tag_cv);
                        b02.f15942j.setShadowLayer(aVar.b ? 0.0f : 2.0f, 0.0f, 0.0f, Integer.MIN_VALUE);
                        if (b02.b.length() != 0) {
                            StringBuilder sb2 = b02.b;
                            sb2.delete(0, sb2.length());
                        }
                        View view = b02.f15946n;
                        view.setContentDescription(view.getContext().getString(R.string.gwd));
                        c1Var.updateEndGravityTip(true);
                        break;
                    } else if (i10 == 1) {
                        Log.d("VideoTagView", "handleTagRecordingStart: ", new Object[0]);
                        ((com.android.camera.ui.B0) videoTag).e = System.currentTimeMillis();
                        break;
                    } else if (i10 == 2) {
                        com.android.camera.ui.B0 b03 = (com.android.camera.ui.B0) videoTag;
                        Log.d("VideoTagView", "handleTagRecordingPause: ", new Object[0]);
                        b03.f15938f = true;
                        b03.f15940h = 0;
                        b03.f15937c = System.currentTimeMillis();
                        break;
                    } else if (i10 == 3) {
                        com.android.camera.ui.B0 b04 = (com.android.camera.ui.B0) videoTag;
                        Log.d("VideoTagView", "handleTagRecordingResume: ", new Object[0]);
                        b04.f15938f = false;
                        b04.d = (System.currentTimeMillis() - b04.f15937c) + b04.d;
                        break;
                    } else if (i10 == 4) {
                        com.android.camera.ui.B0 b05 = (com.android.camera.ui.B0) videoTag;
                        Log.d("VideoTagView", "handleTagRecordingStop: ", new Object[0]);
                        b05.f15938f = false;
                        b05.f15936a = 0;
                        b05.f15939g = false;
                        Bg.l.u(CameraSchedulers.sMainThreadScheduler, new RunnableC0648x2(b05, 20));
                        c1Var.updateEndGravityTip(false);
                        break;
                    }
                }
                break;
            default:
                ((IExtraTopBarLayout) obj).notifyItemChanged(this.b);
                break;
        }
    }
}
