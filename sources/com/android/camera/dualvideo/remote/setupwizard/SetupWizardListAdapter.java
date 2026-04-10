package com.android.camera.dualvideo.remote.setupwizard;

import A.C0644w3;
import I0.c;
import J0.a;
import K0.b;
import M.i;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.ActivityBase;
import com.android.camera.R;
import java.util.ArrayList;
import tb.C3377a;

/* JADX INFO: loaded from: classes.dex */
public class SetupWizardListAdapter extends RecyclerView.Adapter<RemoteDeviceItemViewHolder> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f12917g = C3377a.a("SetupWizardListAdapter");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f12918a;
    public final ActivityBase b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f12919c;
    public final b d;
    public final int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f12920f;

    public static class ItemDecoration extends RecyclerView.ItemDecoration {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f12921a;

        public ItemDecoration(Context context) {
            this.f12921a = context.getResources().getDimensionPixelSize(R.dimen.dcp);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public final void getItemOffsets(@NonNull Rect rect, @NonNull View view, RecyclerView recyclerView, @NonNull RecyclerView.State state) {
            int i10 = this.f12921a;
            rect.set(i10 / 2, 0, i10 / 2, 0);
        }
    }

    public static class RemoteDeviceItemViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f12922a;
        public final View b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final ImageView f12923c;
        public final TextView d;
        public final TextView e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final RotateAnimation f12924f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f12925g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final int f12926h;

        public RemoteDeviceItemViewHolder(@NonNull View view, int i10, int i11) {
            super(view);
            this.b = view;
            this.f12923c = (ImageView) view.findViewById(R.id.remote_device_icon);
            this.d = (TextView) view.findViewById(R.id.remote_device_name);
            this.e = (TextView) view.findViewById(R.id.remote_device_status);
            this.f12922a = -1;
            this.f12925g = i10;
            this.f12926h = i11;
            RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
            this.f12924f = rotateAnimation;
            rotateAnimation.setInterpolator(new LinearInterpolator());
            rotateAnimation.setDuration(1000L);
            rotateAnimation.setRepeatCount(-1);
            rotateAnimation.setFillAfter(true);
            rotateAnimation.setRepeatMode(1);
        }

        public final void setDeviceIcon(Drawable drawable) {
            ImageView imageView = this.f12923c;
            imageView.setImageDrawable(drawable);
            imageView.getLayoutParams().width = this.f12925g;
            imageView.getLayoutParams().height = this.f12926h;
        }

        public final void setDeviceStatus(String str) {
            TextView textView = this.e;
            if (str == null || str.length() == 0) {
                textView.setText(R.string.gkp);
            } else {
                textView.setText(str);
            }
        }

        public final void setDeviceStatusTextColor(@ColorInt int i10) {
            this.e.setTextColor(i10);
        }

        public final void setEnabled(boolean z4) {
            float f10 = z4 ? 1.0f : 0.6f;
            View view = this.b;
            view.setAlpha(f10);
            view.setEnabled(z4);
        }

        public final void stopRotate() {
            this.f12923c.clearAnimation();
        }
    }

    public SetupWizardListAdapter(a aVar, int i10, int i11, b bVar) {
        this.f12918a = aVar;
        this.b = aVar.f3854a;
        this.f12919c = aVar.b;
        this.d = bVar;
        this.e = i10;
        this.f12920f = i11;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.f12919c.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @SuppressLint({"UseCompatLoadingForDrawables"})
    public final void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i10) {
        RemoteDeviceItemViewHolder remoteDeviceItemViewHolder = (RemoteDeviceItemViewHolder) viewHolder;
        String strI = C0644w3.i("onBindViewHolder: position = ", i10);
        String str = f12917g;
        Log.println(3, str, strI);
        c cVar = (c) this.f12919c.get(i10);
        ActivityBase activityBase = this.b;
        if (cVar == null) {
            Log.println(3, str, "onBindViewHolder: null");
            remoteDeviceItemViewHolder.setEnabled(true);
            remoteDeviceItemViewHolder.d.setText("UNKNOWN");
            remoteDeviceItemViewHolder.f12922a = -1;
            remoteDeviceItemViewHolder.setDeviceStatus(null);
            remoteDeviceItemViewHolder.setDeviceStatusTextColor(activityBase.getColor(R.color.setup_wizard_device_item_name_text_color));
            remoteDeviceItemViewHolder.setDeviceIcon(activityBase.getDrawable(R.drawable.ic_remote_device_mi_phone));
            remoteDeviceItemViewHolder.stopRotate();
            return;
        }
        int i11 = this.f12918a.d;
        Log.println(3, str, "onBindViewHolder: selected id = " + i11);
        int i12 = cVar.f3633a;
        if (i11 == -1) {
            Log.println(3, str, "onBindViewHolder: unselected state");
            remoteDeviceItemViewHolder.setEnabled(true);
            remoteDeviceItemViewHolder.d.setText(cVar.d);
            remoteDeviceItemViewHolder.f12922a = i12;
            remoteDeviceItemViewHolder.setDeviceStatus(null);
            remoteDeviceItemViewHolder.setDeviceStatusTextColor(activityBase.getColor(R.color.setup_wizard_device_item_name_text_color));
            remoteDeviceItemViewHolder.setDeviceIcon(activityBase.getDrawable(R.drawable.ic_remote_device_mi_phone));
            remoteDeviceItemViewHolder.stopRotate();
            return;
        }
        boolean z4 = i12 == i11;
        remoteDeviceItemViewHolder.setEnabled(z4);
        remoteDeviceItemViewHolder.d.setText(cVar.d);
        remoteDeviceItemViewHolder.f12922a = i12;
        Log.println(3, str, "onBindViewHolder: selected device: " + cVar);
        if (!z4) {
            Log.println(3, str, "onBindViewHolder: selected state & unselected item");
            remoteDeviceItemViewHolder.setDeviceStatus(null);
            remoteDeviceItemViewHolder.setDeviceStatusTextColor(activityBase.getColor(R.color.setup_wizard_device_item_name_text_color));
            remoteDeviceItemViewHolder.setDeviceIcon(activityBase.getDrawable(R.drawable.ic_remote_device_mi_phone));
            remoteDeviceItemViewHolder.stopRotate();
            return;
        }
        Log.println(3, str, "onBindViewHolder: selected state & selected item");
        int i13 = cVar.f3638i;
        if (i13 == 1) {
            remoteDeviceItemViewHolder.setDeviceStatus(activityBase.getResources().getString(R.string.g26));
            remoteDeviceItemViewHolder.setDeviceStatusTextColor(activityBase.getColor(R.color.setup_wizard_device_item_name_text_color));
            remoteDeviceItemViewHolder.setDeviceIcon(activityBase.getDrawable(R.drawable.ic_remote_camera_connection_state));
            remoteDeviceItemViewHolder.f12923c.startAnimation(remoteDeviceItemViewHolder.f12924f);
            return;
        }
        if (i13 == 7 || i13 == 3) {
            remoteDeviceItemViewHolder.setDeviceStatus(activityBase.getResources().getString(R.string.g25));
            remoteDeviceItemViewHolder.setDeviceStatusTextColor(activityBase.getColor(R.color.setup_wizard_connection_error_text_color));
            remoteDeviceItemViewHolder.setDeviceIcon(activityBase.getDrawable(R.drawable.ic_remote_camera_connection_retry));
            remoteDeviceItemViewHolder.stopRotate();
            return;
        }
        if (i13 == 4) {
            remoteDeviceItemViewHolder.setDeviceStatus(activityBase.getResources().getString(R.string.g29));
            remoteDeviceItemViewHolder.setDeviceStatusTextColor(activityBase.getColor(R.color.setup_wizard_connection_error_text_color));
            remoteDeviceItemViewHolder.setDeviceIcon(activityBase.getDrawable(R.drawable.ic_remote_camera_connection_retry));
            remoteDeviceItemViewHolder.stopRotate();
            return;
        }
        if (i13 != 5) {
            remoteDeviceItemViewHolder.setDeviceStatusTextColor(activityBase.getColor(R.color.setup_wizard_device_item_name_text_color));
            remoteDeviceItemViewHolder.setDeviceStatus(null);
            remoteDeviceItemViewHolder.setDeviceIcon(activityBase.getDrawable(R.drawable.ic_remote_device_mi_phone));
            remoteDeviceItemViewHolder.stopRotate();
            return;
        }
        remoteDeviceItemViewHolder.setDeviceStatus(activityBase.getResources().getString(R.string.g2_));
        remoteDeviceItemViewHolder.setDeviceStatusTextColor(activityBase.getColor(R.color.setup_wizard_connection_error_text_color));
        remoteDeviceItemViewHolder.setDeviceIcon(activityBase.getDrawable(R.drawable.ic_remote_camera_connection_retry));
        remoteDeviceItemViewHolder.stopRotate();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public final RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        View viewInflate = LayoutInflater.from(this.b).inflate(R.layout.em7, viewGroup, false);
        viewInflate.setOnClickListener(this.d);
        i.e(viewInflate);
        return new RemoteDeviceItemViewHolder(viewInflate, this.e, this.f12920f);
    }
}
