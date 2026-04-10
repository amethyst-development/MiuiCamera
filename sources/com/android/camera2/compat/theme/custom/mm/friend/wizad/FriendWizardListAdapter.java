package com.android.camera2.compat.theme.custom.mm.friend.wizad;

import A.C0644w3;
import I0.c;
import M.i;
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
import com.android.camera.R;
import com.android.camera.jacoco.JacocoForceIgnore;
import java.util.List;
import java.util.Objects;
import tb.C3377a;

/* JADX INFO: loaded from: classes2.dex */
public class FriendWizardListAdapter extends RecyclerView.Adapter<RemoteDeviceItemViewHolder> {
    private static final String TAG = "FriendWizardListAdapter";
    private final Context mContext;
    private final int mIconHeight;
    private final int mIconWidth;
    private final View.OnClickListener mOnClickListener;
    private final List<c> mRemoteDeviceList;
    private String mSelectedRemoteDeviceId;

    public static class ItemDecoration extends RecyclerView.ItemDecoration {
        private final int padding;

        public ItemDecoration(Context context) {
            this.padding = context.getResources().getDimensionPixelSize(R.dimen.dcp);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public void getItemOffsets(@NonNull Rect rect, @NonNull View view, RecyclerView recyclerView, @NonNull RecyclerView.State state) {
            int i10 = this.padding;
            rect.set(i10 / 2, 0, i10 / 2, 0);
        }
    }

    public static class RemoteDeviceItemViewHolder extends RecyclerView.ViewHolder {
        private final ImageView mDeviceIcon;
        public String mDeviceId;
        private final TextView mDeviceName;
        private final TextView mDeviceStatus;
        private final int mIconHeight;
        private final int mIconWidth;
        private final View mItemView;
        private final RotateAnimation rotate;

        public RemoteDeviceItemViewHolder(@NonNull View view, int i10, int i11) {
            super(view);
            this.mItemView = view;
            this.mDeviceIcon = (ImageView) view.findViewById(R.id.remote_device_icon);
            this.mDeviceName = (TextView) view.findViewById(R.id.remote_device_name);
            TextView textView = (TextView) view.findViewById(R.id.remote_device_status);
            this.mDeviceStatus = textView;
            textView.setSelected(true);
            this.mDeviceId = "NA";
            this.mIconWidth = i10;
            this.mIconHeight = i11;
            RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
            this.rotate = rotateAnimation;
            rotateAnimation.setInterpolator(new LinearInterpolator());
            rotateAnimation.setDuration(1000L);
            rotateAnimation.setRepeatCount(-1);
            rotateAnimation.setFillAfter(true);
            rotateAnimation.setRepeatMode(1);
        }

        public String getDeviceId() {
            return this.mDeviceId;
        }

        public void setDeviceIcon(Drawable drawable) {
            if (drawable != null) {
                this.mDeviceIcon.setImageDrawable(drawable);
                this.mDeviceIcon.getLayoutParams().width = this.mIconWidth;
                this.mDeviceIcon.getLayoutParams().height = this.mIconHeight;
            }
        }

        public void setDeviceId(String str) {
            this.mDeviceId = str;
        }

        public void setDeviceName(String str) {
            this.mDeviceName.setText(str);
        }

        public void setDeviceStatus(String str) {
            if (str == null || str.length() == 0) {
                this.mDeviceStatus.setText(R.string.gkp);
            } else {
                this.mDeviceStatus.setText(str);
            }
        }

        public void setDeviceStatusTextColor(@ColorInt int i10) {
            this.mDeviceStatus.setTextColor(i10);
        }

        public void setEnabled(boolean z4) {
            this.mItemView.setAlpha(z4 ? 1.0f : 0.6f);
            this.mItemView.setEnabled(z4);
        }

        public void startRotate() {
            this.mDeviceIcon.startAnimation(this.rotate);
        }

        public void stopRotate() {
            this.mDeviceIcon.clearAnimation();
        }
    }

    public FriendWizardListAdapter(Context context, List<c> list, int i10, int i11, View.OnClickListener onClickListener) {
        this.mContext = context;
        this.mRemoteDeviceList = list;
        this.mOnClickListener = onClickListener;
        this.mIconWidth = i10;
        this.mIconHeight = i11;
    }

    @JacocoForceIgnore
    private boolean checkDevice(c cVar, RemoteDeviceItemViewHolder remoteDeviceItemViewHolder) {
        if (cVar != null) {
            return true;
        }
        boolean z4 = C3377a.f28533a;
        Log.println(3, TAG, "onBindViewHolder: null");
        remoteDeviceItemViewHolder.setEnabled(true);
        remoteDeviceItemViewHolder.setDeviceName("UNKNOWN");
        remoteDeviceItemViewHolder.setDeviceId("NA");
        remoteDeviceItemViewHolder.setDeviceStatus(null);
        remoteDeviceItemViewHolder.setDeviceStatusTextColor(this.mContext.getColor(R.color.setup_wizard_device_item_name_text_color));
        remoteDeviceItemViewHolder.setDeviceIcon(this.mContext.getDrawable(R.drawable.ic_remote_device_mi_phone));
        remoteDeviceItemViewHolder.stopRotate();
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.mRemoteDeviceList.size();
    }

    public void setSelectDeviceId(String str) {
        this.mSelectedRemoteDeviceId = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: onBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RemoteDeviceItemViewHolder remoteDeviceItemViewHolder, int i10) {
        String strI = C0644w3.i("onBindViewHolder: position = ", i10);
        boolean z4 = C3377a.f28533a;
        Log.println(3, TAG, strI);
        c cVar = this.mRemoteDeviceList.get(i10);
        if (checkDevice(cVar, remoteDeviceItemViewHolder)) {
            String str = this.mSelectedRemoteDeviceId;
            Log.println(3, TAG, "onBindViewHolder: selected id = " + str);
            if (Objects.equals(str, "NA")) {
                Log.println(3, TAG, "onBindViewHolder: unselected state");
                remoteDeviceItemViewHolder.setEnabled(true);
                remoteDeviceItemViewHolder.setDeviceName(cVar.d);
                remoteDeviceItemViewHolder.setDeviceId(cVar.b);
                remoteDeviceItemViewHolder.setDeviceStatus(null);
                remoteDeviceItemViewHolder.setDeviceStatusTextColor(this.mContext.getColor(R.color.setup_wizard_device_item_name_text_color));
                remoteDeviceItemViewHolder.setDeviceIcon(this.mContext.getDrawable(R.drawable.ic_remote_device_mi_phone));
                remoteDeviceItemViewHolder.stopRotate();
                return;
            }
            boolean zEquals = cVar.b.equals(str);
            remoteDeviceItemViewHolder.setEnabled(zEquals);
            remoteDeviceItemViewHolder.setDeviceName(cVar.d);
            remoteDeviceItemViewHolder.setDeviceId(cVar.b);
            Log.println(3, TAG, "onBindViewHolder: selected device: " + cVar);
            if (!zEquals) {
                Log.println(3, TAG, "onBindViewHolder: selected state & unselected item");
                remoteDeviceItemViewHolder.setDeviceStatus(null);
                remoteDeviceItemViewHolder.setDeviceStatusTextColor(this.mContext.getColor(R.color.setup_wizard_device_item_name_text_color));
                remoteDeviceItemViewHolder.setDeviceIcon(this.mContext.getDrawable(R.drawable.ic_remote_device_mi_phone));
                remoteDeviceItemViewHolder.stopRotate();
                return;
            }
            Log.println(3, TAG, "onBindViewHolder: selected state & selected item");
            int i11 = cVar.f3638i;
            if (i11 == 1) {
                remoteDeviceItemViewHolder.setDeviceStatus(this.mContext.getResources().getString(R.string.g26));
                remoteDeviceItemViewHolder.setDeviceStatusTextColor(this.mContext.getColor(R.color.setup_wizard_device_item_name_text_color));
                remoteDeviceItemViewHolder.setDeviceIcon(this.mContext.getDrawable(R.drawable.ic_remote_camera_connection_state));
                remoteDeviceItemViewHolder.startRotate();
                return;
            }
            if (i11 == 7 || i11 == 3) {
                remoteDeviceItemViewHolder.setDeviceStatus(this.mContext.getResources().getString(R.string.g25));
                remoteDeviceItemViewHolder.setDeviceStatusTextColor(this.mContext.getColor(R.color.setup_wizard_connection_error_text_color));
                remoteDeviceItemViewHolder.setDeviceIcon(this.mContext.getDrawable(R.drawable.ic_remote_camera_connection_retry));
                remoteDeviceItemViewHolder.stopRotate();
                return;
            }
            if (i11 == 4) {
                remoteDeviceItemViewHolder.setDeviceStatus(this.mContext.getResources().getString(R.string.g29));
                remoteDeviceItemViewHolder.setDeviceStatusTextColor(this.mContext.getColor(R.color.setup_wizard_connection_error_text_color));
                remoteDeviceItemViewHolder.setDeviceIcon(this.mContext.getDrawable(R.drawable.ic_remote_camera_connection_retry));
                remoteDeviceItemViewHolder.stopRotate();
                return;
            }
            if (i11 != 5) {
                remoteDeviceItemViewHolder.setDeviceStatusTextColor(this.mContext.getColor(R.color.setup_wizard_device_item_name_text_color));
                remoteDeviceItemViewHolder.setDeviceStatus(null);
                remoteDeviceItemViewHolder.setDeviceIcon(this.mContext.getDrawable(R.drawable.ic_remote_device_mi_phone));
                remoteDeviceItemViewHolder.stopRotate();
                return;
            }
            remoteDeviceItemViewHolder.setDeviceStatus(this.mContext.getResources().getString(R.string.g2_));
            remoteDeviceItemViewHolder.setDeviceStatusTextColor(this.mContext.getColor(R.color.setup_wizard_connection_error_text_color));
            remoteDeviceItemViewHolder.setDeviceIcon(this.mContext.getDrawable(R.drawable.ic_remote_camera_connection_retry));
            remoteDeviceItemViewHolder.stopRotate();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: onCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder; */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RemoteDeviceItemViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        View viewInflate = LayoutInflater.from(this.mContext).inflate(R.layout.em7, viewGroup, false);
        i.e(viewInflate);
        viewInflate.setOnClickListener(this.mOnClickListener);
        return new RemoteDeviceItemViewHolder(viewInflate, this.mIconWidth, this.mIconHeight);
    }
}
