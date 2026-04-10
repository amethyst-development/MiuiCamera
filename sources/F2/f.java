package F2;

import L9.i;
import V3.InterfaceC1069f0;
import V3.InterfaceC1088p;
import V3.j1;
import V3.m1;
import android.content.Context;
import android.database.MatrixCursor;
import android.graphics.Bitmap;
import android.view.View;
import com.android.camera.features.mode.cosmeticmirror.CosmeticMirrorModule;
import com.android.camera.fragment.bottom.action.FragmentBottomAction;
import com.android.camera.fragment.watermark.wmSettingV1.WatermarkTopAdapter;
import com.android.camera.log.Log;
import com.android.camera.provider.VideoRecordInfoProvider;
import f0.C2308j;
import java.util.function.Consumer;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class f implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2655a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2656c;

    public /* synthetic */ f(int i10, Object obj, Object obj2) {
        this.f2655a = i10;
        this.b = obj;
        this.f2656c = obj2;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i10 = 2;
        int i11 = 1;
        int i12 = 0;
        Object obj2 = this.f2656c;
        Object obj3 = this.b;
        switch (this.f2655a) {
            case 0:
                Bitmap bitmap = (Bitmap) obj;
                WatermarkTopAdapter watermarkTopAdapter = (WatermarkTopAdapter) obj3;
                if (bitmap == null) {
                    watermarkTopAdapter.getClass();
                } else {
                    watermarkTopAdapter.h(watermarkTopAdapter.b.indexOf((g) obj2), bitmap);
                    Log.d("WatermarkTopAdapter", "onPunchInLocationChanged: bitmap != null", new Object[0]);
                }
                break;
            case 1:
                if (!i.c((Context) obj3, "watermarks/" + ((K9.a) obj2).f4259a, ((K9.b) obj).f4261a)) {
                    i.f4835a.getAndAdd(1);
                }
                break;
            case 2:
                j1 j1Var = (j1) obj;
                P.c cVar = (P.c) obj3;
                Float f10 = (Float) obj2;
                if (!cVar.f6390f && cVar.f6392h == cVar.e.D() && Float.compare(cVar.f6393i, f10.floatValue()) == 0) {
                    i11 = 0;
                }
                if (j1Var.isShowing() && i11 != 0) {
                    j1Var.refreshTopMenu();
                    j1Var.dismiss(2, 7);
                    cVar.f6393i = f10.floatValue();
                    if (C2308j.f21847r0) {
                        Log.d("ApertureManager", " update normalApertureMode " + cVar.f6393i, new Object[0]);
                    }
                    break;
                }
                break;
            case 3:
                int i13 = FragmentBottomAction.f13776r0;
                FragmentBottomAction fragmentBottomAction = (FragmentBottomAction) obj3;
                fragmentBottomAction.getClass();
                View view = (View) obj2;
                if (!((InterfaceC1088p) obj).onCameraPickerClicked(view)) {
                    fragmentBottomAction.B7(view);
                }
                break;
            case 4:
                m1 m1Var = (m1) obj;
                int i14 = VideoRecordInfoProvider.b;
                ((VideoRecordInfoProvider) obj3).getClass();
                int moduleIndex = m1Var.getModuleIndex();
                int videoQuality = m1Var.getVideoQuality();
                int videoFrameRate = m1Var.getVideoFrameRate();
                String videoQualityDisplayString = m1Var.getVideoQualityDisplayString(videoQuality, videoFrameRate);
                if (!m1Var.isRecording()) {
                    i10 = 0;
                } else if (!m1Var.isRecordingPaused()) {
                    i10 = 1;
                }
                boolean z4 = C3593b.f29847h;
                int[] iArrA0 = C3593b.C0436b.f29857a.e.A0();
                if (iArrA0 != null) {
                    int i15 = iArrA0[0];
                    if (videoQuality <= i15 && (videoQuality != i15 || videoFrameRate < iArrA0[1])) {
                        i11 = 0;
                    }
                    i12 = i11;
                }
                ((MatrixCursor) obj2).newRow().add("camera_video_record_module", Integer.valueOf(moduleIndex)).add("camera_video_record_quality", Integer.valueOf(videoQuality)).add("camera_video_record_fps", Integer.valueOf(videoFrameRate)).add("camera_video_record_quality_fps_display_string", videoQualityDisplayString).add("camera_video_record_state", Integer.valueOf(i10)).add("camera_video_record_high_spec", Integer.valueOf(i12));
                Log.v("VideoRecordInfoProvider", "fill cursor, module: " + moduleIndex + ", size: " + videoQuality + ", fps: " + videoFrameRate + ", string: " + videoQualityDisplayString + ", record state: " + i10 + ", is high spec: " + i12);
                break;
            default:
                ((CosmeticMirrorModule) obj3).lambda$previewCallback$14((Bitmap) obj2, (InterfaceC1069f0) obj);
                break;
        }
    }
}
