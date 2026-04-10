package com.android.camera2.compat.theme.custom.mm.manually;

import Xb.I;
import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.R;
import com.android.camera.fragment.CommonRecyclerViewHolder;
import com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceAdapter;
import com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceItem;
import com.xiaomi.mimoji.common.widget.baseview.BaseNoScrollGridLayoutManager;
import java.util.List;
import miuix.recyclerview.widget.RecyclerView;
import s0.C3294f;

/* JADX INFO: loaded from: classes2.dex */
public class PictureStyleAdapter extends BaseWorkspaceAdapter<PictureStyleWorkspaceItem> {
    public PictureStyleAdapter(Activity activity, int i10, List<PictureStyleWorkspaceItem> list, View.OnClickListener onClickListener) {
        super(activity, i10, list, onClickListener);
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceAdapter
    public void bindGridPanelItemLayout(@NonNull CommonRecyclerViewHolder commonRecyclerViewHolder, BaseWorkspaceItem.SpaceDataItem spaceDataItem) {
        commonRecyclerViewHolder.itemView.setEnabled(false);
        if (!TextUtils.isEmpty(spaceDataItem.mContentDescription)) {
            commonRecyclerViewHolder.itemView.setContentDescription(spaceDataItem.mContentDescription);
        }
        ImageView imageView = (ImageView) commonRecyclerViewHolder.getView(R.id.style_item_icon);
        TextView textView = (TextView) commonRecyclerViewHolder.getView(R.id.style_item_value);
        imageView.setImageResource(spaceDataItem.mKeyIcon);
        textView.setText(spaceDataItem.mValueName);
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceAdapter
    public int getSecondItemLayout() {
        return R.layout.emf;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceAdapter
    public int getUserItemLayout() {
        return R.layout.eer;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceAdapter
    public void setPanelGridRecyclerView(RecyclerView recyclerView, BaseWorkspaceItem baseWorkspaceItem) {
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.android.camera2.compat.theme.custom.mm.manually.PictureStyleAdapter.1
            Paint mPaint = new Paint();

            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public void onDraw(@NonNull Canvas canvas, @NonNull androidx.recyclerview.widget.RecyclerView recyclerView2, @NonNull RecyclerView.State state) {
                super.onDraw(canvas, recyclerView2, state);
                this.mPaint.setColor(recyclerView2.getResources().getColor(R.color.white_alpha_10));
                int childCount = recyclerView2.getChildCount();
                int i10 = 0;
                while (i10 < childCount) {
                    View childAt = recyclerView2.getChildAt(i10);
                    canvas.drawRect(childAt.getLeft(), childAt.getTop(), childAt.getRight(), C3294f.b(1.0f) + childAt.getTop(), this.mPaint);
                    if (I.b(recyclerView2.getContext())) {
                        canvas.drawRect(childAt.getLeft() + (i10 == childCount + (-1) ? 0 : C3294f.b(1.0f)), C3294f.b(1.0f) + childAt.getTop(), childAt.getLeft(), childAt.getBottom(), this.mPaint);
                    } else {
                        canvas.drawRect(childAt.getRight(), C3294f.b(1.0f) + childAt.getTop(), childAt.getRight() + (i10 == childCount + (-1) ? 0 : C3294f.b(1.0f)), childAt.getBottom(), this.mPaint);
                    }
                    i10++;
                }
            }
        });
        List<BaseWorkspaceItem.SpaceDataItem> detailDataList = baseWorkspaceItem.getDetailDataList(this.mCurrentMode);
        recyclerView.setLayoutManager(new BaseNoScrollGridLayoutManager(this.mActivity.getBaseContext(), detailDataList.size()));
        recyclerView.setAdapter(new BaseWorkspaceAdapter.GridPanelAdapter(this.mActivity.getBaseContext(), detailDataList));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: loadUserItemByItem(Lcom/android/camera/fragment/CommonRecyclerViewHolder;Lcom/android/camera2/compat/theme/custom/mm/manually/BaseWorkspaceItem;)V */
    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceAdapter
    public void loadUserItemByItem(CommonRecyclerViewHolder commonRecyclerViewHolder, PictureStyleWorkspaceItem pictureStyleWorkspaceItem) {
        miuix.recyclerview.widget.RecyclerView recyclerView = (miuix.recyclerview.widget.RecyclerView) commonRecyclerViewHolder.getView(R.id.style_item_recyclerview);
        setPanelGridRecyclerView(recyclerView, pictureStyleWorkspaceItem);
        TextView textView = (TextView) commonRecyclerViewHolder.getView(R.id.style_item_name);
        textView.setText(pictureStyleWorkspaceItem.mDisplayName);
        View view = commonRecyclerViewHolder.getView(R.id.style_item_indicator_layout);
        if (pictureStyleWorkspaceItem.isActive()) {
            view.setVisibility(0);
            textView.setEllipsize(TextUtils.TruncateAt.MARQUEE);
            textView.setAlpha(0.7f);
            recyclerView.setAlpha(0.7f);
            return;
        }
        view.setVisibility(8);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setAlpha(1.0f);
        recyclerView.setAlpha(1.0f);
    }
}
