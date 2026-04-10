package com.android.camera.fragment.dialog;

import V3.Y;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Rect;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.android.camera.Camera;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import s0.C3290b;

/* JADX INFO: loaded from: classes2.dex */
public class CameraBaseDialogFragment extends BaseDialogFragment implements Y {
    public static final String TAG = "CameraBaseDialogFragment";
    private GestureDetector gesture;

    @JacocoIgnore(ignore = false, key = "!isSupportThemeCV", type = 0)
    public class a extends GestureDetector.SimpleOnGestureListener {
        public a() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final boolean onDown(MotionEvent motionEvent) {
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
            CameraBaseDialogFragment.this.onBackEvent(5);
            return super.onScroll(motionEvent, motionEvent2, f10, f11);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final boolean onSingleTapUp(MotionEvent motionEvent) {
            CameraBaseDialogFragment.this.onBackEvent(5);
            return super.onSingleTapUp(motionEvent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$initViewOnTouchListener$0(View view, MotionEvent motionEvent) {
        return this.gesture.onTouchEvent(motionEvent);
    }

    private void skipPreview(boolean z4) {
        Camera camera;
        if (!needBlackPreview() || (camera = (Camera) getActivity()) == null) {
            return;
        }
        camera.G(z4);
    }

    @JacocoIgnore(ignore = false, key = "isSupportedBeautyLens", type = 2)
    public void adjustViewHeight(View view) {
        Rect rectP = C3290b.p(0);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        marginLayoutParams.width = rectP.width();
        marginLayoutParams.height = rectP.height();
        marginLayoutParams.topMargin = rectP.top;
    }

    @Override // androidx.fragment.app.Fragment, V3.Y
    @JacocoForceIgnore
    public boolean canProvide() {
        return false;
    }

    @JacocoIgnore(ignore = false, key = "!isSupportThemeCV", type = 0)
    @SuppressLint({"ClickableViewAccessibility"})
    public void initViewOnTouchListener(View view) {
        this.gesture = new GestureDetector(getActivity(), new a());
        view.setOnTouchListener(new View.OnTouchListener() { // from class: X1.d
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                return this.f10019a.lambda$initViewOnTouchListener$0(view2, motionEvent);
            }
        });
    }

    @Override // com.android.camera.fragment.dialog.BaseDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onAttach(@NonNull @io.reactivex.annotations.NonNull Context context) {
        super.onAttach(context);
        skipPreview(true);
    }

    public boolean onBackEvent(int i10) {
        return false;
    }

    @Override // com.android.camera.fragment.dialog.BaseDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        skipPreview(false);
    }
}
