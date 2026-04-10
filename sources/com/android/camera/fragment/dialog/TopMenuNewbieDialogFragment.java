package com.android.camera.fragment.dialog;

import Mf.f;
import X1.k;
import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.Color;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import com.airbnb.lottie.LottieAnimationView;
import com.android.camera.R;
import com.android.camera.log.Log;
import s0.C3294f;

/* JADX INFO: loaded from: classes2.dex */
public class TopMenuNewbieDialogFragment extends BaseDialogFragment implements View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f14037a = 0.0f;
    public float b = 0.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public View f14038c = null;

    @Override // com.android.camera.fragment.dialog.BaseDialogFragment
    public final int getBgColor() {
        return Color.argb(0, 0, 0, 0);
    }

    @Override // androidx.fragment.app.DialogFragment
    @NonNull
    public final Dialog onCreateDialog(@Nullable Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.setOnKeyListener(this);
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public final View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.ea_, viewGroup, false);
        this.f14038c = viewInflate;
        viewInflate.setOnClickListener(new k(this, 0));
        this.f14038c.setOnTouchListener(this);
        ((TextView) this.f14038c.findViewById(R.id.gsx)).getPaint().setFakeBoldText(true);
        LottieAnimationView lottieAnimationView = (LottieAnimationView) this.f14038c.findViewById(R.id.top_menu_hint_anim);
        lottieAnimationView.setAnimation(R.raw.topmenu_guide_anim);
        lottieAnimationView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        lottieAnimationView.setRepeatCount(-1);
        lottieAnimationView.playAnimation();
        return this.f14038c;
    }

    @Override // com.android.camera.fragment.dialog.BaseDialogFragment, android.content.DialogInterface.OnKeyListener
    public final boolean onKey(@NonNull DialogInterface dialogInterface, int i10, @NonNull KeyEvent keyEvent) {
        int action = keyEvent.getAction();
        StringBuilder sbG = f.g(i10, "onKeyDown/Up: ", " down/up: ");
        sbG.append(action == 0);
        Log.d("TopMenuNewbieDialogFragment", sbG.toString(), new Object[0]);
        if (i10 == 4) {
            if (action == 1) {
                dismiss();
            }
            return true;
        }
        if (i10 != 24 && i10 != 25) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return false;
        }
        boolean zDispatchTouchEvent = activity.dispatchTouchEvent(motionEvent);
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f14037a = motionEvent.getX();
            this.b = motionEvent.getY();
        } else if (action == 1) {
            view.performClick();
        } else if (action == 2) {
            float fB = C3294f.b(18.181818f);
            if (Math.abs(motionEvent.getX() - this.f14037a) > fB || Math.abs(motionEvent.getY() - this.b) > fB) {
                if (zDispatchTouchEvent) {
                    View view2 = this.f14038c;
                    if (view2 != null) {
                        view2.setVisibility(4);
                    }
                } else {
                    dismiss();
                }
            }
        }
        return true;
    }
}
