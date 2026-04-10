package A;

import A3.C0668c;
import Dh.n;
import K2.m;
import N0.c;
import V3.InterfaceC1065d0;
import android.content.Context;
import android.content.Intent;
import android.media.SoundPool;
import android.net.Uri;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.view.accessibility.AccessibilityViewCommand;
import androidx.fragment.app.FragmentActivity;
import androidx.view.result.ActivityResult;
import androidx.view.result.ActivityResultCallback;
import com.android.camera.Camera;
import com.android.camera.R;
import com.android.camera.fragment.beauty.BaseBeautyFragment;
import com.android.camera.fragment.film.FragmentTimeBackflowProcess;
import com.android.camera.fragment.modeselector.menu.FragmentBottomMenuBase;
import com.android.camera.fragment.watermark.wmSettingV2.WmSettingFragment;
import com.android.camera.fragment.watermark.wmSettingV2.WmSettingFragment.a;
import com.android.camera.fragment.watermark.wmSettingV2.imageCrop.WmImageCropActivity;
import com.android.camera.log.Log;
import com.android.camera2.compat.theme.common.MiThemeOperationTabIf;
import com.google.android.material.bottomsheet.BottomSheetDragHandleView;
import com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase;
import com.xiaomi.milive.data.LiveWorkspaceItem;
import com.xiaomi.milive.ui.FragmentLiveMasterProcess;
import io.reactivex.CompletableEmitter;
import io.reactivex.CompletableOnSubscribe;
import io.reactivex.FlowableEmitter;
import io.reactivex.FlowableOnSubscribe;
import lc.C2901c;
import p2.c;
import rb.b;
import s0.C3290b;

/* JADX INFO: renamed from: A.j3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0580j3 implements CompletableOnSubscribe, ActivityResultCallback, n.b, c.b, FlowableOnSubscribe, FragmentBottomMenuBase.a, AccessibilityViewCommand, c.a, C2901c.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f326a;
    public final /* synthetic */ Object b;

    public /* synthetic */ C0580j3(Object obj, int i10) {
        this.f326a = i10;
        this.b = obj;
    }

    @Override // p2.c.b
    public void a(View view) {
        Ya.b bVar = (Ya.b) this.b;
        bVar.getClass();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        layoutParams.gravity = 1;
        Context context = bVar.f11609a;
        float dimension = context.getResources().getDimension(Sa.b.popup_tips_super_night_layout_bottom_margin);
        if (((Boolean) T3.b.impl().map(new Ya.a(bVar, 0)).orElse(Boolean.FALSE)).booleanValue()) {
            dimension = C3290b.P() ? context.getResources().getDimension(Sa.b.plane_entrance_stroke_size_with_padding) : (dimension / 2.0f) + context.getResources().getDimension(Sa.b.manually_indicator_layout_height);
        }
        layoutParams.bottomMargin = (int) dimension;
        view.setBackground(ContextCompat.getDrawable(context, Sa.c.btn_bottom_capsule_tip_bg_cv));
    }

    @Override // lc.C2901c.a
    public void b(int i10, String str) {
        ((b.d) this.b).b(i10, str);
    }

    @Override // com.android.camera.fragment.modeselector.menu.FragmentBottomMenuBase.a
    public TextView e(ViewGroup viewGroup) {
        return MiThemeOperationTabIf.lambda$getMenuItemCreator$0((Context) this.b, viewGroup, false);
    }

    @Override // N0.c.a
    public boolean n(MotionEvent motionEvent) {
        return ((DualVideoModuleBase) this.b).lambda$addViewForGestureRecognize$29(motionEvent);
    }

    @Override // androidx.view.result.ActivityResultCallback
    public void onActivityResult(Object obj) {
        ActivityResult activityResult = (ActivityResult) obj;
        int i10 = WmSettingFragment.f15131B0;
        WmSettingFragment wmSettingFragment = (WmSettingFragment) this.b;
        wmSettingFragment.getClass();
        if (activityResult.getData() != null) {
            K2.m mVar = m.b.f4229a;
            FragmentActivity activity = wmSettingFragment.getActivity();
            Uri data = activityResult.getData().getData();
            mVar.f4228a = wmSettingFragment.new a();
            Intent intent = new Intent();
            intent.putExtra("key_select_img_uri", data.toString());
            intent.setClass(activity, WmImageCropActivity.class);
            activity.startActivity(intent);
        }
    }

    @Override // Dh.n.b
    public void onMenuItemClick(MenuItem menuItem) {
        FragmentLiveMasterProcess fragmentLiveMasterProcess = (FragmentLiveMasterProcess) this.b;
        fragmentLiveMasterProcess.getClass();
        int itemId = menuItem.getItemId();
        InterfaceC1065d0.impl().ifPresent(new C0534a2(25));
        LiveWorkspaceItem currentWorkspaceItem = fragmentLiveMasterProcess.d.getCurrentWorkspaceItem();
        if (itemId == R.id.fp_) {
            fragmentLiveMasterProcess.getBaseModule().ifPresent(new C0668c(26));
            currentWorkspaceItem.setVideoAbandon(true);
            fragmentLiveMasterProcess.getBaseModule().ifPresent(new G0(20));
            currentWorkspaceItem.removeSelf(true);
        } else if (itemId == R.id.fqu) {
            fragmentLiveMasterProcess.getBaseModule().ifPresent(new C0587l0(26));
            currentWorkspaceItem.saveWorkspace();
            Z.a.f().Z(true);
            currentWorkspaceItem.setVideoAbandon(true);
            fragmentLiveMasterProcess.getBaseModule().ifPresent(new r(23));
        }
        V3.c1.impl().ifPresent(new A3.B(fragmentLiveMasterProcess, 9));
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.google.android.material.bottomsheet.BottomSheetDragHandleView.a(com.google.android.material.bottomsheet.BottomSheetDragHandleView, android.view.View, androidx.core.view.accessibility.AccessibilityViewCommand$CommandArguments):boolean */
    @Override // androidx.core.view.accessibility.AccessibilityViewCommand
    public boolean perform(View view, AccessibilityViewCommand.CommandArguments commandArguments) {
        return ((BottomSheetDragHandleView) this.b).lambda$onBottomSheetStateChanged$0(view, commandArguments);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // io.reactivex.FlowableOnSubscribe
    public void subscribe(FlowableEmitter flowableEmitter) {
        switch (this.f326a) {
            case 5:
                ((BaseBeautyFragment) this.b).f13544f = flowableEmitter;
                break;
            default:
                ((d2.i) this.b).d = flowableEmitter;
                break;
        }
    }

    @Override // io.reactivex.CompletableOnSubscribe
    public void subscribe(CompletableEmitter completableEmitter) {
        switch (this.f326a) {
            case 0:
                C0624s3 c0624s3 = (C0624s3) this.b;
                Log.d("MiuiCameraSound", "E: stopSound", new Object[0]);
                SoundPool soundPool = c0624s3.b;
                if (soundPool != null) {
                    soundPool.stop(c0624s3.e);
                }
                SoundPool soundPool2 = c0624s3.f390c;
                if (soundPool2 != null) {
                    soundPool2.stop(c0624s3.e);
                }
                Log.d("MiuiCameraSound", "X: stopSound", new Object[0]);
                break;
            default:
                FragmentTimeBackflowProcess fragmentTimeBackflowProcess = (FragmentTimeBackflowProcess) this.b;
                q4.d.b(fragmentTimeBackflowProcess.f14261t);
                ((Camera) fragmentTimeBackflowProcess.getActivity()).Vi().c();
                completableEmitter.onComplete();
                break;
        }
    }
}
