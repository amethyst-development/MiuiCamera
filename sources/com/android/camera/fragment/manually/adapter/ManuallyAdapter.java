package com.android.camera.fragment.manually.adapter;

import A3.H2;
import android.annotation.SuppressLint;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.StringRes;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.recyclerview.widget.RecyclerView;
import b0.A0;
import b0.B0;
import b0.C1299g0;
import b0.C1301h0;
import b0.C1311m0;
import b0.D0;
import b0.E0;
import b0.F0;
import b0.U0;
import com.android.camera.R;
import com.android.camera.data.data.o;
import com.android.camera.data.data.r;
import com.android.camera.fragment.CommonRecyclerViewHolder;
import java.util.List;
import s0.C3294f;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class ManuallyAdapter extends RecyclerView.Adapter<CommonRecyclerViewHolder> {
    public static final int ITEM_TYPE_DIVIDER = 1;
    public static final int ITEM_TYPE_EXPOSURE_MODE = 3;
    public static final int ITEM_TYPE_NORMAL = 0;
    public static final int ITEM_TYPE_RESET = 4;
    protected List<com.android.camera.data.data.c> mComponentDataList;
    protected int mCurrentMode;
    protected float mDegree;
    protected boolean mIsPadMode;
    private List<Integer> mItemTypeList;
    protected int mItemWidth;
    protected View.OnClickListener mOnClickListener;

    @StringRes
    protected int mSelectedTitle;
    protected int mVerticalScreenNormalItemWidth;

    public ManuallyAdapter(int i10, View.OnClickListener onClickListener, List<com.android.camera.data.data.c> list, List<Integer> list2, int i11) {
        this.mCurrentMode = i10;
        this.mOnClickListener = onClickListener;
        this.mComponentDataList = list;
        this.mItemTypeList = list2;
        this.mItemWidth = i11;
    }

    private boolean isChangeParameters() {
        for (int i10 = 0; i10 < this.mComponentDataList.size(); i10++) {
            if (this.mComponentDataList.get(i10) != null && this.mComponentDataList.get(i10).isModified(this.mCurrentMode)) {
                return true;
            }
        }
        return false;
    }

    private void updateDividerLocation(View view, int i10) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
        if (i10 == 90) {
            layoutParams.topMargin = view.getResources().getDimensionPixelSize(R.dimen.cdk);
            layoutParams.bottomMargin = view.getResources().getDimensionPixelSize(R.dimen.cdh);
            layoutParams.leftMargin = view.getResources().getDimensionPixelSize(R.dimen.cdi);
            layoutParams.rightMargin = view.getResources().getDimensionPixelSize(R.dimen.cdj);
        } else if (i10 == 180) {
            layoutParams.topMargin = view.getResources().getDimensionPixelSize(R.dimen.cdc);
            layoutParams.bottomMargin = view.getResources().getDimensionPixelSize(R.dimen.cd_);
            layoutParams.leftMargin = view.getResources().getDimensionPixelSize(R.dimen.cda);
            layoutParams.rightMargin = view.getResources().getDimensionPixelSize(R.dimen.cdb);
        } else if (i10 != 270) {
            layoutParams.topMargin = view.getResources().getDimensionPixelSize(R.dimen.cd9);
            layoutParams.bottomMargin = view.getResources().getDimensionPixelSize(R.dimen.cd6);
            layoutParams.leftMargin = view.getResources().getDimensionPixelSize(R.dimen.cd7);
            layoutParams.rightMargin = view.getResources().getDimensionPixelSize(R.dimen.cd8);
        } else {
            layoutParams.topMargin = view.getResources().getDimensionPixelSize(R.dimen.cdg);
            layoutParams.bottomMargin = view.getResources().getDimensionPixelSize(R.dimen.cdd);
            layoutParams.leftMargin = view.getResources().getDimensionPixelSize(R.dimen.cde);
            layoutParams.rightMargin = view.getResources().getDimensionPixelSize(R.dimen.cdf);
        }
        view.setLayoutParams(layoutParams);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<com.android.camera.data.data.c> list = this.mComponentDataList;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i10) {
        return this.mItemTypeList.get(i10).intValue();
    }

    public String getManuallyValue(com.android.camera.data.data.c cVar, View view, int i10) {
        if (cVar == null) {
            return "";
        }
        boolean zEquals = cVar.getComponentValue(i10).equals(cVar.getDefaultValue(i10));
        switch (cVar.getDisplayTitleString()) {
            case R.string.g5x /* 2132020073 */:
                C1311m0 c1311m0 = (C1311m0) cVar;
                if ((!zEquals || !c1311m0.f21876n0) && c1311m0.mIsDisplayStringFromResourceId) {
                    return view.getResources().getString(c1311m0.getValueDisplayString(i10));
                }
                return c1311m0.b(i10);
            case R.string.g70 /* 2132020174 */:
                D0 d02 = (D0) cVar;
                return (zEquals && d02.j()) ? d02.h(d02.f11195k) : cVar.mIsDisplayStringFromResourceId ? view.getResources().getString(cVar.getValueDisplayString(i10)) : cVar.getValueDisplayStringNotFromResource(i10);
            case R.string.g_d /* 2132020335 */:
                F0 f02 = (F0) cVar;
                if (!zEquals || !f02.e) {
                    return f02.mIsDisplayStringFromResourceId ? view.getResources().getString(f02.getValueDisplayString(i10)) : f02.getValueDisplayStringNotFromResource(i10);
                }
                return Integer.valueOf(f02.d) + "";
            case R.string.g_w /* 2132020370 */:
            case R.string.gbw /* 2132020553 */:
            case R.string.gbx /* 2132020555 */:
                return cVar.getValueDisplayStringNotFromResource(i10);
            case R.string.gd6 /* 2132020638 */:
                U0 u02 = (U0) cVar;
                if (!u02.f11234a) {
                    return u02.getValueDisplayStringNotFromResource(i10);
                }
                return Integer.valueOf(u02.b) + "K";
            case R.string.geb /* 2132020734 */:
                A0 a02 = (A0) cVar;
                if (!zEquals || !a02.e) {
                    return a02.mIsDisplayStringFromResourceId ? view.getResources().getString(a02.getValueDisplayString(i10)) : a02.getValueDisplayStringNotFromResource(i10);
                }
                return a02.b(i10) + "";
            case R.string.gf7 /* 2132020789 */:
                return zEquals ? view.getResources().getString(R.string.gec) : view.getResources().getString(R.string.gee);
            default:
                return "";
        }
    }

    public int getSelectedTitle() {
        return this.mSelectedTitle;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: com.android.camera.data.data.c */
    /* JADX WARN: Multi-variable type inference failed */
    public boolean isProParamAutoMode(com.android.camera.data.data.c cVar) {
        if ((cVar instanceof B0) || (cVar instanceof C1301h0) || (cVar instanceof C1299g0)) {
            return false;
        }
        return cVar instanceof D0 ? ((D0) cVar).j() : ((cVar instanceof C1311m0) || (cVar instanceof E0) || (cVar instanceof U0) || (cVar instanceof A0) || (cVar instanceof F0)) ? ((r) cVar).a() : cVar.getComponentValue(this.mCurrentMode).equals(cVar.getDefaultValue(this.mCurrentMode));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: onCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder; */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public CommonRecyclerViewHolder onCreateViewHolder(ViewGroup viewGroup, int i10) {
        View viewD;
        if (i10 != 1) {
            if (i10 == 3) {
                viewD = androidx.appcompat.widget.a.d(viewGroup, R.layout.eby, viewGroup, false);
                RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) viewD.getLayoutParams();
                if (this.mIsPadMode) {
                    ((ViewGroup.MarginLayoutParams) layoutParams).height = this.mItemWidth;
                    ((ViewGroup.MarginLayoutParams) layoutParams).width = -1;
                } else {
                    ((ViewGroup.MarginLayoutParams) layoutParams).width = this.mItemWidth;
                    ((ViewGroup.MarginLayoutParams) layoutParams).height = -1;
                }
            } else if (i10 != 4) {
                viewD = androidx.appcompat.widget.a.d(viewGroup, R.layout.ebx, viewGroup, false);
                RecyclerView.LayoutParams layoutParams2 = (RecyclerView.LayoutParams) viewD.getLayoutParams();
                if (this.mIsPadMode) {
                    ((ViewGroup.MarginLayoutParams) layoutParams2).height = this.mItemWidth;
                    ((ViewGroup.MarginLayoutParams) layoutParams2).width = -1;
                } else {
                    ((ViewGroup.MarginLayoutParams) layoutParams2).width = this.mVerticalScreenNormalItemWidth;
                    ((ViewGroup.MarginLayoutParams) layoutParams2).height = -2;
                }
            } else {
                viewD = androidx.appcompat.widget.a.d(viewGroup, R.layout.ebz, viewGroup, false);
                RecyclerView.LayoutParams layoutParams3 = (RecyclerView.LayoutParams) viewD.getLayoutParams();
                if (this.mIsPadMode) {
                    ((ViewGroup.MarginLayoutParams) layoutParams3).height = this.mItemWidth;
                    ((ViewGroup.MarginLayoutParams) layoutParams3).width = -1;
                } else {
                    ((ViewGroup.MarginLayoutParams) layoutParams3).width = this.mVerticalScreenNormalItemWidth;
                    ((ViewGroup.MarginLayoutParams) layoutParams3).height = -2;
                }
            }
        } else if (this.mIsPadMode) {
            viewD = androidx.appcompat.widget.a.d(viewGroup, R.layout.ec2, viewGroup, false);
        } else {
            viewD = androidx.appcompat.widget.a.d(viewGroup, R.layout.ec1, viewGroup, false);
            RecyclerView.LayoutParams layoutParams4 = (RecyclerView.LayoutParams) viewD.getLayoutParams();
            ((ViewGroup.MarginLayoutParams) layoutParams4).bottomMargin = C3294f.b(-20.0f);
            viewD.setLayoutParams(layoutParams4);
        }
        return new CommonRecyclerViewHolder(viewD);
    }

    public void setIsPadMode(boolean z4) {
        this.mIsPadMode = z4;
    }

    public void setItemWidth(int i10) {
        this.mItemWidth = i10;
    }

    public void setRotate(int i10) {
        this.mDegree = i10;
    }

    public void setSelectedTitle(@StringRes int i10) {
        this.mSelectedTitle = i10;
    }

    public void setVerticalScreenNormalItemWidth(int i10) {
        this.mVerticalScreenNormalItemWidth = i10;
    }

    public void updateProUIStatus(ImageView imageView, TextView textView, TextView textView2, boolean z4, boolean z7, boolean z10, int i10, Drawable drawable, Drawable drawable2, Drawable drawable3) {
        imageView.setVisibility(z4 ? 0 : 8);
        float f10 = z10 ? 0.5f : 1.0f;
        if (!z10) {
            if (!z7) {
                drawable = drawable2;
            }
            drawable3 = drawable;
        }
        boolean zEquals = drawable3.getConstantState().equals(imageView.getDrawable().getConstantState());
        if (imageView.getVisibility() == 0 && !zEquals) {
            imageView.setImageDrawable(drawable3);
        }
        if (f10 != textView2.getAlpha()) {
            textView2.setAlpha(f10);
            textView.setAlpha(f10);
            imageView.setAlpha(f10);
        }
        if (imageView.getVisibility() == 0 && !zEquals) {
            imageView.setImageDrawable(drawable3);
        }
        textView.setTextColor(z7 ? i10 : -1);
        textView.setActivated(z7);
        if (!z7) {
            i10 = -1;
        }
        textView2.setTextColor(i10);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: onBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V */
    /* JADX DEBUG: Multi-variable search result rejected for r2v9, resolved type: com.android.camera.data.data.c */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @SuppressLint({"ResourceType"})
    public void onBindViewHolder(CommonRecyclerViewHolder commonRecyclerViewHolder, int i10) {
        Drawable drawable;
        int i11;
        if (getItemViewType(i10) == 4) {
            commonRecyclerViewHolder.itemView.setOnClickListener(this.mOnClickListener);
            commonRecyclerViewHolder.itemView.setTag(4);
            commonRecyclerViewHolder.itemView.setRotation(this.mDegree);
            ImageView imageView = (ImageView) commonRecyclerViewHolder.getView(R.id.manually_item_reset);
            boolean zIsChangeParameters = isChangeParameters();
            imageView.setAlpha(zIsChangeParameters ? 1.0f : 0.5f);
            commonRecyclerViewHolder.itemView.setEnabled(zIsChangeParameters);
            return;
        }
        if (getItemViewType(i10) == 3) {
            com.android.camera.data.data.c cVar = this.mComponentDataList.get(i10);
            commonRecyclerViewHolder.itemView.setOnClickListener(this.mOnClickListener);
            commonRecyclerViewHolder.itemView.setTag(cVar);
            commonRecyclerViewHolder.itemView.setRotation(this.mDegree);
            ImageView imageView2 = (ImageView) commonRecyclerViewHolder.getView(R.id.manually_item_exposure_mode_image);
            boolean z4 = cVar instanceof D0;
            boolean z7 = C3593b.f29847h;
            int i12 = C3593b.C0436b.f29857a.v1() ? R.drawable.bg_manually_item_cv : R.drawable.bg_manually_item_cv_yellow;
            boolean z10 = cVar.getDisplayTitleString() == this.mSelectedTitle;
            if (cVar.getDisplayTitleString() > 0) {
                if (cVar.disableUpdate() && !cVar.mIsKeepValueWhenDisabled && z4) {
                    commonRecyclerViewHolder.itemView.setEnabled(true);
                    imageView2.setVisibility(0);
                    imageView2.setBackgroundResource(i12);
                    imageView2.setImageResource(((D0) cVar).g(this.mCurrentMode, z10));
                    return;
                }
                if (z4) {
                    imageView2.setVisibility(0);
                    imageView2.setBackgroundResource(i12);
                    imageView2.setImageResource(((D0) cVar).g(this.mCurrentMode, z10));
                    return;
                }
                return;
            }
            return;
        }
        if (getItemViewType(i10) != 0) {
            if (this.mItemTypeList.get(i10).intValue() == 1) {
                if (this.mIsPadMode) {
                    commonRecyclerViewHolder.itemView.setRotation(this.mDegree);
                    return;
                } else {
                    updateDividerLocation(commonRecyclerViewHolder.itemView.findViewById(R.id.manual_parameter_divider), (int) this.mDegree);
                    return;
                }
            }
            return;
        }
        com.android.camera.data.data.c cVar2 = this.mComponentDataList.get(i10);
        commonRecyclerViewHolder.itemView.setOnClickListener(this.mOnClickListener);
        commonRecyclerViewHolder.itemView.setTag(cVar2);
        commonRecyclerViewHolder.itemView.setRotation(this.mDegree);
        LinearLayout linearLayout = (LinearLayout) commonRecyclerViewHolder.getView(R.id.manually_item_layout);
        TextView textView = (TextView) commonRecyclerViewHolder.getView(R.id.manually_item_value);
        ImageView imageView3 = (ImageView) commonRecyclerViewHolder.getView(R.id.manually_item_value_image);
        TextView textView2 = (TextView) commonRecyclerViewHolder.getView(R.id.manually_item_key);
        int iX = o.x();
        Drawable drawable2 = AppCompatResources.getDrawable(commonRecyclerViewHolder.itemView.getContext(), R.drawable.ic_professional_parameter_auto_normal);
        if (drawable2 != null) {
            drawable2.setBounds(0, 0, drawable2.getIntrinsicWidth(), drawable2.getIntrinsicHeight());
        }
        Drawable drawable3 = AppCompatResources.getDrawable(commonRecyclerViewHolder.itemView.getContext(), R.drawable.ic_professional_parameter_auto_unenable);
        if (drawable3 != null) {
            drawable3.setBounds(0, 0, drawable3.getIntrinsicWidth(), drawable3.getIntrinsicHeight());
        }
        Drawable drawable4 = AppCompatResources.getDrawable(commonRecyclerViewHolder.itemView.getContext(), R.drawable.ic_professional_parameter_auto_normal);
        if (drawable4 != null) {
            drawable4.setColorFilter(Y.a.e(o.x(), true));
        }
        boolean zDisableUpdate = cVar2.disableUpdate();
        boolean z11 = cVar2.getDisplayTitleString() == this.mSelectedTitle;
        if (cVar2.getDisplayTitleString() > 0) {
            textView2.setText(cVar2.getDisplayTitleString());
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) textView2.getLayoutParams();
            boolean z12 = cVar2 instanceof F0;
            if (z12 || (cVar2 instanceof B0)) {
                drawable = drawable3;
                layoutParams.width = commonRecyclerViewHolder.itemView.getResources().getDimensionPixelSize(R.dimen.cdm);
            } else if ((cVar2 instanceof E0) || (cVar2 instanceof A0)) {
                drawable = drawable3;
                layoutParams.width = commonRecyclerViewHolder.itemView.getResources().getDimensionPixelSize(R.dimen.cdn);
            } else {
                layoutParams.width = -2;
                drawable = drawable3;
            }
            textView2.setLayoutParams(layoutParams);
            if (cVar2.disableUpdate() && !cVar2.mIsKeepValueWhenDisabled) {
                if (!(cVar2 instanceof C1311m0) && !(cVar2 instanceof A0) && !z12 && !(cVar2 instanceof E0)) {
                    commonRecyclerViewHolder.itemView.setEnabled(false);
                    linearLayout.setVisibility(0);
                    textView.setText(cVar2.getDefaultValueDisplayString(this.mCurrentMode));
                    updateProUIStatus(imageView3, textView, textView2, isProParamAutoMode(cVar2), z11, zDisableUpdate, iX, drawable4, drawable2, drawable);
                    return;
                }
                r rVar = (r) cVar2;
                commonRecyclerViewHolder.itemView.setEnabled(true);
                linearLayout.setVisibility(0);
                textView.setText(rVar.b(this.mCurrentMode));
                updateProUIStatus(imageView3, textView, textView2, rVar.a(), z11, zDisableUpdate, iX, drawable4, drawable2, drawable);
                return;
            }
            commonRecyclerViewHolder.itemView.setEnabled(true);
        } else {
            drawable = drawable3;
        }
        if (linearLayout.getVisibility() != 0) {
            i11 = 0;
            linearLayout.setVisibility(0);
        } else {
            i11 = 0;
        }
        String manuallyValue = getManuallyValue(cVar2, commonRecyclerViewHolder.itemView, this.mCurrentMode);
        if (TextUtils.isEmpty(manuallyValue)) {
            if (cVar2.getDisplayTitleString() != R.string.gf7) {
                textView.setText("");
            } else if (cVar2.disableUpdate()) {
                textView.setText(commonRecyclerViewHolder.itemView.getContext().getString(R.string.ged));
            } else {
                textView.setText(com.android.camera.data.data.h.x(commonRecyclerViewHolder.itemView.getContext(), Integer.parseInt(cVar2.getComponentValue(this.mCurrentMode))));
            }
            textView.setVisibility(8);
            int valueSelectedDrawable = cVar2.getValueSelectedDrawable(this.mCurrentMode);
            int valueSelectedShadowDrawable = cVar2.getValueSelectedShadowDrawable(this.mCurrentMode);
            if (valueSelectedDrawable == -1 || valueSelectedShadowDrawable == -1) {
                return;
            }
            imageView3.setVisibility(0);
            imageView3.setActivated(z11);
            textView.setBackground(null);
        } else {
            textView.setVisibility(i11);
            textView.setText(manuallyValue);
        }
        String string = cVar2.getContentDescriptionString() > 0 ? commonRecyclerViewHolder.itemView.getContext().getString(cVar2.getContentDescriptionString()) : textView2.getText().toString();
        View view = commonRecyclerViewHolder.itemView;
        StringBuilder sbI = H2.i(string, " ");
        sbI.append((Object) textView.getText());
        sbI.append(" ");
        sbI.append(commonRecyclerViewHolder.itemView.getContext().getString(R.string.esq));
        view.setContentDescription(sbI.toString());
        textView.setContentDescription(textView.getText());
        textView2.setContentDescription(string);
        boolean zIsProParamAutoMode = isProParamAutoMode(cVar2);
        if (zDisableUpdate) {
            commonRecyclerViewHolder.itemView.setEnabled(false);
        }
        updateProUIStatus(imageView3, textView, textView2, zIsProParamAutoMode, z11, zDisableUpdate, iX, drawable4, drawable2, drawable);
    }
}
