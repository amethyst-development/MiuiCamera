package com.android.camera2.compat.theme.custom.mm.top.topbarview.expandview;

import M.i;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.a;
import androidx.core.internal.view.SupportMenu;
import androidx.core.view.InputDeviceCompat;
import com.android.camera.R;
import com.android.camera.data.data.d;
import com.android.camera2.compat.theme.MiThemeCompat;
import java.util.List;
import java.util.Random;

/* JADX INFO: loaded from: classes2.dex */
public class TopBarExpandAdapter {
    private static final float VIEW_DISABLE_STATE_ALPHA = 0.4f;
    private static final float VIEW_ENABLE_STATE_ALPHA = 1.0f;
    private String mCurrentSelectValue;
    private int mDegree;
    List<d> mItems;
    private final View.OnClickListener mOnClickListener;
    private int mViewType;

    public TopBarExpandAdapter(List<d> list, String str, int i10, View.OnClickListener onClickListener) {
        this.mItems = list;
        this.mViewType = i10;
        this.mOnClickListener = onClickListener;
        this.mCurrentSelectValue = str;
    }

    public static View createView(@NonNull ViewGroup viewGroup, int i10) {
        return i10 != 5 ? a.d(viewGroup, R.layout.en7, viewGroup, false) : a.d(viewGroup, R.layout.en8, viewGroup, false);
    }

    private int getRandomColor() {
        int iNextInt = new Random().nextInt(6);
        if (iNextInt == 0) {
            return -16711681;
        }
        if (iNextInt == 1) {
            return -16776961;
        }
        if (iNextInt == 2) {
            return -16711936;
        }
        if (iNextInt == 3) {
            return -3355444;
        }
        if (iNextInt != 4) {
            return iNextInt != 5 ? InputDeviceCompat.SOURCE_ANY : SupportMenu.CATEGORY_MASK;
        }
        return -12303292;
    }

    public String getCurrentSelectValue() {
        return this.mCurrentSelectValue;
    }

    public int getItemCount() {
        List<d> list = this.mItems;
        if (list == null || list.size() <= 0) {
            return 0;
        }
        return this.mItems.size();
    }

    public void onBindView(@NonNull View view, int i10, boolean z4) {
        String string;
        List<d> list = this.mItems;
        if (list == null || list.size() <= 0 || view == null) {
            return;
        }
        view.setOnClickListener(this.mOnClickListener);
        d dVar = this.mItems.get(i10);
        view.setTag(dVar);
        if (dVar.f12801m != 0) {
            string = view.getResources().getString(dVar.f12801m);
        } else if (TextUtils.isEmpty(dVar.f12810v)) {
            string = dVar.f12802n;
            if (string == null) {
                string = view.getResources().getString(dVar.f12799k);
            }
        } else {
            string = dVar.f12810v;
        }
        view.setContentDescription(string);
        boolean z7 = TextUtils.equals(dVar.f12804p, this.mCurrentSelectValue) ? !z4 ? dVar.f12791A : true : false;
        int topBarSelectColor = z7 ? MiThemeCompat.getImpl().getOperationNewTopMenu().getTopBarSelectColor() : Y.d.f10231c.a(R.color.top_config_color_mm, true);
        if (z4 && z7) {
            MiThemeCompat.getImpl().getOperationNewTopMenu().setTopSelectBg(view);
        }
        int i11 = this.mViewType;
        if (i11 == 4) {
            ImageView imageView = (ImageView) view;
            imageView.setImageResource(dVar.f12793c);
            imageView.setColorFilter(Y.a.c(topBarSelectColor, true));
        } else if (i11 == 5) {
            TextView textView = (TextView) view;
            if (!TextUtils.isEmpty(dVar.f12802n)) {
                textView.setText(dVar.f12802n);
            } else if (dVar.f12799k != -1) {
                textView.setText(textView.getResources().getString(dVar.f12799k));
            }
            textView.setTextColor(topBarSelectColor);
        }
        if (dVar.f12807s) {
            view.setAlpha(VIEW_DISABLE_STATE_ALPHA);
        } else {
            view.setAlpha(1.0f);
            i.j(0.8f, view);
        }
        view.setEnabled(!dVar.f12807s);
        view.setRotation(this.mDegree);
    }

    @NonNull
    public View onCreateView(@NonNull ViewGroup viewGroup) {
        return createView(viewGroup, this.mViewType);
    }

    public void setCurrentSelectValue(String str) {
        this.mCurrentSelectValue = str;
    }

    public void setDegree(int i10) {
        this.mDegree = i10;
    }
}
