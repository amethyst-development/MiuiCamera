package com.android.camera2.compat.theme.custom.mm.manually;

import A.C0644w3;
import A3.m2;
import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import b0.C1311m0;
import com.android.camera.R;
import com.android.camera.fragment.CommonRecyclerViewHolder;
import com.android.camera.log.Log;
import com.android.camera.ui.ColorImageView;
import com.android.camera2.compat.theme.MiThemeCompat;
import com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceFragment;
import com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceItem;
import com.xiaomi.mimoji.common.widget.baseview.BaseNoScrollGridLayoutManager;
import g6.C2634a;
import java.util.List;
import java.util.Locale;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class WorkSpaceDetailManager {
    private static final String TAG = "WorkSpaceDetailManager";
    public static String WORKSPACE_CURRENTMODE = "currentMode";
    public static final int WORKSPACE_MANUAL = 2;
    public static String WORKSPACE_SELECTITEM = "WorkspaceSelectItem";
    public static final int WORKSPACE_STREET = 1;
    public static final int WORKSPACE_STYLE = 3;
    public static String WORKSPACE_TYPE = "WorkspaceType";

    public static class WorkSpaceDetailAdapter extends RecyclerView.Adapter<CommonRecyclerViewHolder> {
        private Context mContext;
        private boolean mIsLight;
        private List<BaseWorkspaceItem.SpaceDataItem> mItems;
        private int mType;

        public WorkSpaceDetailAdapter(Context context, int i10, List<BaseWorkspaceItem.SpaceDataItem> list, boolean z4) {
            this.mContext = context;
            this.mType = i10;
            this.mItems = list;
            this.mIsLight = z4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void lambda$bindAddOrDetailItemLayout$0(CommonRecyclerViewHolder commonRecyclerViewHolder, String str) {
            commonRecyclerViewHolder.itemView.setContentDescription(str);
        }

        public void bindAddOrDetailItemLayout(@NonNull CommonRecyclerViewHolder commonRecyclerViewHolder, BaseWorkspaceItem.SpaceDataItem spaceDataItem, boolean z4) {
            ColorImageView colorImageView = (ColorImageView) commonRecyclerViewHolder.getView(R.id.manual_item_icon);
            TextView textView = (TextView) commonRecyclerViewHolder.getView(R.id.manual_item_value);
            C2634a.d(textView, MiThemeCompat.getImpl().getOperationCommon().getCustomFont());
            if (!TextUtils.isEmpty(spaceDataItem.mContentDescription)) {
                if (P0.f.f(spaceDataItem.mValue)) {
                    a8.d dVarA = Z7.a.a(commonRecyclerViewHolder.itemView).a(spaceDataItem.mStringResUrl);
                    String identifier = spaceDataItem.mDisplayNameId;
                    kotlin.jvm.internal.l.f(identifier, "identifier");
                    dVarA.e = identifier;
                    String str = spaceDataItem.mDisplayName;
                    kotlin.jvm.internal.l.f(str, "default");
                    dVarA.d = str;
                    Locale locale = Locale.getDefault();
                    kotlin.jvm.internal.l.f(locale, "locale");
                    dVarA.f10776c = locale;
                    dVarA.f10777f = new Fc.b(commonRecyclerViewHolder, 6);
                    dVarA.b();
                } else {
                    commonRecyclerViewHolder.itemView.setContentDescription(spaceDataItem.mContentDescription);
                }
            }
            if (z4) {
                if (spaceDataItem.mLightKeyIcon == 0) {
                    colorImageView.setColor(this.mContext.getResources().getColor(R.color.style_dialog_text));
                }
                textView.setTextColor(this.mContext.getResources().getColor(R.color.style_dialog_text));
            }
            int i10 = this.mType;
            if (i10 != 2 && i10 != 1) {
                colorImageView.setVisibility(0);
                int i11 = spaceDataItem.mLightKeyIcon;
                if (i11 == 0 || !z4) {
                    colorImageView.setImageResource(spaceDataItem.mKeyIcon);
                } else {
                    colorImageView.setImageResource(i11);
                }
                textView.setText(spaceDataItem.mValueName);
                return;
            }
            int i12 = spaceDataItem.mValueIcon;
            if (i12 != 0) {
                colorImageView.setImageResource(i12);
                colorImageView.setVisibility(0);
            } else {
                int i13 = spaceDataItem.mLightKeyIcon;
                if (i13 == 0 || !z4) {
                    int i14 = spaceDataItem.mKeyIcon;
                    if (i14 != 0) {
                        colorImageView.setImageResource(i14);
                        colorImageView.setVisibility(0);
                    }
                } else {
                    colorImageView.setImageResource(i13);
                    colorImageView.setVisibility(0);
                }
            }
            if (!P0.f.f(spaceDataItem.mValue)) {
                textView.setText(spaceDataItem.mValueName);
                return;
            }
            a8.d dVarA2 = Z7.a.a(commonRecyclerViewHolder.itemView).a(spaceDataItem.mStringResUrl);
            String identifier2 = spaceDataItem.mDisplayNameId;
            kotlin.jvm.internal.l.f(identifier2, "identifier");
            dVarA2.e = identifier2;
            String str2 = spaceDataItem.mDisplayName;
            kotlin.jvm.internal.l.f(str2, "default");
            dVarA2.d = str2;
            Locale locale2 = Locale.getDefault();
            kotlin.jvm.internal.l.f(locale2, "locale");
            dVarA2.f10776c = locale2;
            dVarA2.f10777f = new m2(textView);
            dVarA2.b();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.mItems.size();
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX DEBUG: Method merged with bridge method: onCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder; */
        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NonNull
        public CommonRecyclerViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
            return new CommonRecyclerViewHolder(androidx.appcompat.widget.a.d(viewGroup, R.layout.eob, viewGroup, false));
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public /* bridge */ /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i10, @NonNull List list) {
            onBindViewHolder((CommonRecyclerViewHolder) viewHolder, i10, (List<Object>) list);
        }

        /* JADX DEBUG: Method merged with bridge method: onBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V */
        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(@NonNull CommonRecyclerViewHolder commonRecyclerViewHolder, int i10) {
            bindAddOrDetailItemLayout(commonRecyclerViewHolder, this.mItems.get(i10), this.mIsLight);
        }

        public void onBindViewHolder(@NonNull CommonRecyclerViewHolder commonRecyclerViewHolder, int i10, @NonNull List<Object> list) {
            if (list.isEmpty()) {
                onBindViewHolder(commonRecyclerViewHolder, i10);
            } else if (list.get(0) instanceof Boolean) {
                bindAddOrDetailItemLayout(commonRecyclerViewHolder, this.mItems.get(i10), this.mIsLight);
            }
        }
    }

    public static void fillDetail(int i10, BaseWorkspaceItem baseWorkspaceItem, miuix.recyclerview.widget.RecyclerView recyclerView, boolean z4) {
        if (baseWorkspaceItem == null) {
            Log.e(TAG, C0644w3.i("fillDetail selectedItem is null. currentMode is ", i10), new Object[0]);
            return;
        }
        List<BaseWorkspaceItem.SpaceDataItem> detailDataList = baseWorkspaceItem.getDetailDataList(i10);
        if (detailDataList == null) {
            Log.e(TAG, C0644w3.i("fillDetail list is null. currentMode is ", i10), new Object[0]);
            return;
        }
        final int size = detailDataList.size();
        if (i10 == 167) {
            recyclerView.addItemDecoration(new BaseWorkspaceFragment.ItemPadding(recyclerView.getContext(), z4));
            BaseNoScrollGridLayoutManager baseNoScrollGridLayoutManager = new BaseNoScrollGridLayoutManager(recyclerView.getContext(), 60);
            baseNoScrollGridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: com.android.camera2.compat.theme.custom.mm.manually.WorkSpaceDetailManager.2
                @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
                public int getSpanSize(int i11) {
                    boolean z7 = C3593b.f29847h;
                    if (!C3593b.C0436b.f29857a.v1()) {
                        if (!Z.a.i().f21934D) {
                            return i11 < 2 ? 30 : 20;
                        }
                        if (i11 < 2) {
                            return 30;
                        }
                        return i11 < 8 ? 20 : 12;
                    }
                    if (((C1311m0) Z.a.a().v(C1311m0.class)).f21857d0) {
                        if (i11 < 2) {
                            return 30;
                        }
                        return ((i11 < 2 || i11 >= 10) && size % 2 != 0) ? 12 : 15;
                    }
                    if (!Z.a.i().f21935E) {
                        if (i11 < 2) {
                            return 30;
                        }
                        return i11 < 5 ? 20 : 15;
                    }
                    if (i11 < 2) {
                        return 30;
                    }
                    if (i11 < 5) {
                        return 20;
                    }
                    return i11 < 9 ? 15 : 12;
                }
            });
            recyclerView.setLayoutManager(baseNoScrollGridLayoutManager);
            recyclerView.setAdapter(new WorkSpaceDetailAdapter(recyclerView.getContext(), 2, detailDataList, z4));
            return;
        }
        if (i10 != 225) {
            return;
        }
        BaseNoScrollGridLayoutManager baseNoScrollGridLayoutManager2 = new BaseNoScrollGridLayoutManager(recyclerView.getContext(), 6);
        recyclerView.addItemDecoration(new BaseWorkspaceFragment.ItemPadding(recyclerView.getContext(), z4));
        baseNoScrollGridLayoutManager2.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: com.android.camera2.compat.theme.custom.mm.manually.WorkSpaceDetailManager.1
            @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
            public int getSpanSize(int i11) {
                int i12 = size;
                if (i11 >= i12 - 3) {
                    return 2;
                }
                return 6 / (i12 - 3);
            }
        });
        recyclerView.setLayoutManager(baseNoScrollGridLayoutManager2);
        recyclerView.setAdapter(new WorkSpaceDetailAdapter(recyclerView.getContext(), 1, detailDataList, z4));
    }
}
