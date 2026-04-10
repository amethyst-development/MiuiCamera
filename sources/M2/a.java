package M2;

import Bg.l;
import Ib.g;
import Ib.i;
import V3.H0;
import V3.InterfaceC1065d0;
import V3.c1;
import Zc.n;
import android.graphics.Point;
import android.graphics.RectF;
import com.android.camera.R;
import com.android.camera.fragment.watermark.wmSettingV2.preview.FragmentWatermarkPreview;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import com.android.camera.module.BaseModule;
import com.android.camera.module.pano.PanoramaModule;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.xiaomi.camera.rx.CameraSchedulers;
import com.xiaomi.milive.data.LiveWorkspaceItem;
import com.xiaomi.milive.ui.FragmentLiveMasterReview;
import com.xiaomi.milive.ui.LiveWorkspaceActivity;
import com.xiaomi.milive.ui.LiveWorkspaceAdapter;
import com.xiaomi.mimoji.common.bean.AvatarItem;
import f0.n0;
import hd.f;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5081a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f5082c;

    public /* synthetic */ a(Object obj, int i10, int i11) {
        this.f5081a = i11;
        this.f5082c = obj;
        this.b = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.f5082c;
        final int i10 = this.b;
        switch (this.f5081a) {
            case 0:
                final FragmentWatermarkPreview fragmentWatermarkPreview = (FragmentWatermarkPreview) obj;
                fragmentWatermarkPreview.getClass();
                final boolean zO = Ti.b.o();
                l.u(CameraSchedulers.sMainThreadScheduler, new Runnable() { // from class: M2.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        FragmentWatermarkPreview.ac(fragmentWatermarkPreview, i10, zO);
                    }
                });
                break;
            case 1:
                FragmentLiveMasterReview.wc((FragmentLiveMasterReview) obj, i10);
                break;
            case 2:
                int i11 = LiveWorkspaceActivity.f19336j;
                LiveWorkspaceActivity liveWorkspaceActivity = (LiveWorkspaceActivity) obj;
                liveWorkspaceActivity.getClass();
                LogU.i("VPWorkspaceActivity", "mDeleteDialog onClick positive");
                i iVar = new i();
                iVar.f3746a = "key_vlog2_click";
                g gVar = new g();
                gVar.f3742a = new LinkedHashMap();
                gVar.b = new LinkedHashMap();
                gVar.e = new LinkedHashMap();
                iVar.b = gVar;
                iVar.a(new Ob.a("workspace_delete_confirm", null, null, null, null, null));
                iVar.d();
                LiveWorkspaceAdapter liveWorkspaceAdapter = liveWorkspaceActivity.f19337f;
                List<LiveWorkspaceItem> list = liveWorkspaceAdapter.b;
                list.get(i10).removeSelf(false);
                list.remove(i10);
                liveWorkspaceAdapter.notifyDataSetChanged();
                liveWorkspaceActivity.Ki();
                break;
            case 3:
                final int i12 = TtmlNode.TAG_BODY.equals(((n) obj).e.f8617r) ? i10 == 1 ? R.string.fwy : R.string.fu_ : R.string.fuw;
                c1.impl().ifPresent(new Consumer() { // from class: Zc.l
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj2) {
                        ((c1) obj2).alertFaceDetect(i10 != 0, i12);
                    }
                });
                break;
            case 4:
                PanoramaModule.e eVar = (PanoramaModule.e) obj;
                PanoramaModule panoramaModule = PanoramaModule.this;
                if (!((BaseModule) panoramaModule).mModuleStateMgr.isPaused() && !panoramaModule.isStopping()) {
                    RectF frameRect = eVar.f15681c.getFrameRect();
                    Log.v("PanoramaModule", "updateAttachPosition: frameRect = " + frameRect);
                    final Point point = new Point();
                    if (panoramaModule.mDirection == 3) {
                        point.x = (int) frameRect.right;
                        point.y = (int) frameRect.centerY();
                    } else if (panoramaModule.mDirection == 4) {
                        point.x = (int) frameRect.left;
                        point.y = (int) frameRect.centerY();
                    } else if (panoramaModule.mDirection == 5) {
                        point.x = (int) frameRect.centerX();
                        point.y = (int) frameRect.top;
                    } else if (panoramaModule.mDirection == 6) {
                        point.x = (int) frameRect.centerX();
                        point.y = (int) frameRect.bottom;
                    }
                    if (panoramaModule.mDispPreviewImage != null) {
                        final int width = panoramaModule.mDispPreviewImage.getWidth();
                        final int height = panoramaModule.mDispPreviewImage.getHeight();
                        H0.impl().ifPresent(new Consumer() { // from class: com.android.camera.module.pano.c
                            @Override // java.util.function.Consumer
                            public final void accept(Object obj2) {
                                H0 h02 = (H0) obj2;
                                h02.Y2(point, Math.min(width, height) / 2);
                                if (i10 == 2) {
                                    h02.Q9(PlaybackException.ERROR_CODE_DRM_UNSPECIFIED, true);
                                } else {
                                    h02.Q9(0, false);
                                }
                            }
                        });
                    } else {
                        Log.w("PanoramaModule", "updateAttachPosition: mPreviewImage is null in UiUpdateRunnable", new Object[0]);
                    }
                    break;
                }
                break;
            case 5:
                ((n0) obj).f21904a.restoreWorkspace(i10);
                break;
            default:
                f fVar = (f) obj;
                if (i10 != 204) {
                    fVar.getClass();
                } else {
                    AvatarItem avatarItem = (AvatarItem) fVar.f22474s.a(1);
                    Gd.d dVar = Gd.d.f3091h;
                    dVar.d = dVar.e(avatarItem);
                    InterfaceC1065d0.impl().ifPresent(new com.android.camera.features.mode.capture.f(23));
                }
                break;
        }
    }
}
