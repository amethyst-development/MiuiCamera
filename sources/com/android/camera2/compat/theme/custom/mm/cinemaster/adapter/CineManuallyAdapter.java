package com.android.camera2.compat.theme.custom.mm.cinemaster.adapter;

import A3.H2;
import android.annotation.SuppressLint;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.a;
import b0.A0;
import b0.C1311m0;
import b0.D0;
import b0.F0;
import com.android.camera.R;
import com.android.camera.data.data.c;
import com.android.camera.data.data.h;
import com.android.camera.data.data.o;
import com.android.camera.data.data.r;
import com.android.camera.fragment.BaseFragment;
import com.android.camera.fragment.CommonRecyclerViewHolder;
import com.android.camera.fragment.manually.adapter.ManuallyAdapter;
import java.util.List;
import java.util.Optional;
import s0.C3290b;
import s0.C3294f;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public class CineManuallyAdapter extends ManuallyAdapter {
    private static final String TAG = "com.android.camera2.compat.theme.custom.mm.cinemaster.adapter.CineManuallyAdapter";
    private View mHolderView;
    private boolean mIsMarquee;

    public CineManuallyAdapter(int i10, View.OnClickListener onClickListener, List<c> list, List<Integer> list2, int i11, float f10) {
        super(i10, onClickListener, list, list2, i11);
        this.mIsMarquee = false;
        this.mDegree = f10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$onBindViewHolder$0(boolean z4, View view, LinearLayout.LayoutParams layoutParams) {
        if (z4) {
            if (C3290b.U()) {
                updateLayoutForFatDisplay(layoutParams);
            } else {
                layoutParams.width = BaseFragment.isLandScape((int) this.mDegree) ? view.getResources().getDimensionPixelOffset(R.dimen.bgj) : C3294f.f28101g / getItemCount();
            }
        }
        layoutParams.gravity = 17;
        view.setLayoutParams(layoutParams);
    }

    private void updateDividerLocation(View view, int i10) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
        if (i10 == 90) {
            layoutParams.topMargin = view.getResources().getDimensionPixelSize(R.dimen.bgh);
            layoutParams.bottomMargin = view.getResources().getDimensionPixelSize(R.dimen.bgg);
        } else if (i10 == 180) {
            layoutParams.topMargin = view.getResources().getDimensionPixelSize(R.dimen.bgd);
            layoutParams.bottomMargin = view.getResources().getDimensionPixelSize(R.dimen.bgc);
        } else if (i10 != 270) {
            layoutParams.topMargin = view.getResources().getDimensionPixelSize(R.dimen.bgb);
            layoutParams.bottomMargin = view.getResources().getDimensionPixelSize(R.dimen.bga);
        } else {
            layoutParams.topMargin = view.getResources().getDimensionPixelSize(R.dimen.bgf);
            layoutParams.bottomMargin = view.getResources().getDimensionPixelSize(R.dimen.bge);
        }
        view.setLayoutParams(layoutParams);
    }

    private void updateLayoutForFatDisplay(LinearLayout.LayoutParams layoutParams) {
        if (C3290b.e()) {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            if (C3594c.f29859c) {
                layoutParams.width = C3294f.f28108n ? this.mHolderView.getResources().getDimensionPixelOffset(R.dimen.bgj) : C3290b.l() / getItemCount();
                return;
            }
        }
        if (C3290b.d()) {
            layoutParams.width = C3294f.f28108n ? this.mHolderView.getResources().getDimensionPixelOffset(R.dimen.bgj) : C3290b.p(1).width() / getItemCount();
        } else {
            layoutParams.width = C3294f.f28108n ? this.mHolderView.getResources().getDimensionPixelOffset(R.dimen.bgj) : C3290b.p(1).width() / getItemCount();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: onCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder; */
    @Override // com.android.camera.fragment.manually.adapter.ManuallyAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public CommonRecyclerViewHolder onCreateViewHolder(ViewGroup viewGroup, int i10) {
        View viewD;
        if (i10 == 1) {
            viewD = a.d(viewGroup, R.layout.ec1, viewGroup, false);
        } else if (i10 != 3) {
            viewD = a.d(viewGroup, R.layout.e_e, viewGroup, false);
            viewD.getLayoutParams().width = this.mVerticalScreenNormalItemWidth;
            viewD.getLayoutParams().height = -2;
        } else {
            viewD = a.d(viewGroup, R.layout.e_b, viewGroup, false);
            if (C3290b.U()) {
                viewD.getLayoutParams().height = this.mItemWidth;
                viewD.getLayoutParams().width = -1;
            } else {
                viewD.getLayoutParams().width = this.mItemWidth;
                viewD.getLayoutParams().height = -1;
            }
        }
        this.mHolderView = viewD;
        return new CommonRecyclerViewHolder(viewD);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: onBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V */
    /* JADX DEBUG: Multi-variable search result rejected for r2v6, resolved type: com.android.camera.data.data.c */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.android.camera.fragment.manually.adapter.ManuallyAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    @SuppressLint({"ResourceType"})
    public void onBindViewHolder(CommonRecyclerViewHolder commonRecyclerViewHolder, int i10) {
        boolean z4;
        if (getItemViewType(i10) == 3) {
            c cVar = this.mComponentDataList.get(i10);
            commonRecyclerViewHolder.itemView.setOnClickListener(this.mOnClickListener);
            commonRecyclerViewHolder.itemView.setTag(cVar);
            ImageView imageView = (ImageView) commonRecyclerViewHolder.getView(R.id.cine_manually_item_exposure_mode_image);
            boolean z7 = cVar instanceof D0;
            boolean z10 = C3593b.f29847h;
            int i11 = C3593b.C0436b.f29857a.v1() ? R.drawable.bg_manually_item_cv : R.drawable.bg_manually_item_cv_yellow;
            boolean z11 = cVar.getDisplayTitleString() == this.mSelectedTitle;
            if (cVar.getDisplayTitleString() > 0) {
                if (cVar.disableUpdate() && !cVar.mIsKeepValueWhenDisabled && z7) {
                    commonRecyclerViewHolder.itemView.setEnabled(true);
                    imageView.setVisibility(0);
                    imageView.setBackgroundResource(i11);
                    imageView.setImageResource(((D0) cVar).g(this.mCurrentMode, z11));
                    return;
                }
                if (z7) {
                    imageView.setVisibility(0);
                    imageView.setBackgroundResource(i11);
                    imageView.setImageResource(((D0) cVar).g(this.mCurrentMode, z11));
                    return;
                }
                return;
            }
            return;
        }
        if (getItemViewType(i10) != 0) {
            if (getItemViewType(i10) == 1) {
                updateDividerLocation(commonRecyclerViewHolder.itemView.findViewById(R.id.manual_parameter_divider), (int) this.mDegree);
                return;
            }
            return;
        }
        c cVar2 = this.mComponentDataList.get(i10);
        commonRecyclerViewHolder.itemView.setOnClickListener(this.mOnClickListener);
        commonRecyclerViewHolder.itemView.setTag(cVar2);
        TextView textView = (TextView) commonRecyclerViewHolder.getView(R.id.cine_manually_item_value);
        ImageView imageView2 = (ImageView) commonRecyclerViewHolder.getView(R.id.cine_manually_item_value_image);
        TextView textView2 = (TextView) commonRecyclerViewHolder.getView(R.id.cine_manually_item_key);
        Drawable drawable = AppCompatResources.getDrawable(commonRecyclerViewHolder.itemView.getContext(), R.drawable.ic_professional_parameter_auto_normal);
        if (drawable != null) {
            drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        }
        Drawable drawable2 = AppCompatResources.getDrawable(commonRecyclerViewHolder.itemView.getContext(), R.drawable.ic_professional_parameter_auto_unenable);
        if (drawable2 != null) {
            drawable2.setBounds(0, 0, drawable2.getIntrinsicWidth(), drawable2.getIntrinsicHeight());
        }
        Drawable drawable3 = AppCompatResources.getDrawable(commonRecyclerViewHolder.itemView.getContext(), R.drawable.ic_professional_parameter_auto_normal);
        if (drawable3 != null) {
            drawable3.setColorFilter(Y.a.e(o.x(), true));
        }
        int iX = o.x();
        View[] viewArr = {textView2, textView, imageView2};
        int i12 = 0;
        for (int i13 = 3; i12 < i13; i13 = 3) {
            View view = viewArr[i12];
            Optional.ofNullable((LinearLayout.LayoutParams) view.getLayoutParams()).ifPresent(new F2.c(this, view instanceof ViewGroup, view));
            i12++;
        }
        if (BaseFragment.isRightLandScape((int) this.mDegree) || BaseFragment.isFlipRotate((int) this.mDegree)) {
            commonRecyclerViewHolder.itemView.setRotation(180.0f);
        } else {
            commonRecyclerViewHolder.itemView.setRotation(0.0f);
        }
        boolean zDisableUpdate = cVar2.disableUpdate();
        boolean z12 = cVar2.getDisplayTitleString() == this.mSelectedTitle;
        if (cVar2.getDisplayTitleString() > 0) {
            textView2.setText(cVar2.getDisplayTitleString());
            if (cVar2.disableUpdate() && !cVar2.mIsKeepValueWhenDisabled) {
                if ((cVar2 instanceof C1311m0) || (cVar2 instanceof A0) || (cVar2 instanceof F0)) {
                    r rVar = (r) cVar2;
                    commonRecyclerViewHolder.itemView.setEnabled(true);
                    textView.setText(rVar.b(this.mCurrentMode));
                    updateProUIStatus(imageView2, textView, textView2, rVar.a(), z12, zDisableUpdate, iX, drawable3, drawable, drawable2);
                } else {
                    commonRecyclerViewHolder.itemView.setEnabled(false);
                    int defaultValueDisplayString = cVar2.getDefaultValueDisplayString(this.mCurrentMode);
                    CharSequence valueDisplayStringNotFromResource = cVar2.getValueDisplayStringNotFromResource(this.mCurrentMode);
                    if (defaultValueDisplayString == 0) {
                        textView.setText(valueDisplayStringNotFromResource);
                    } else {
                        textView.setText(defaultValueDisplayString);
                    }
                    imageView2.setVisibility(isProParamAutoMode(cVar2) ? 0 : 8);
                    if (z12) {
                        drawable = drawable3;
                    }
                    imageView2.setImageDrawable(drawable);
                    textView.setTextColor(iX);
                    textView2.setTextColor(iX);
                }
                textView.setVisibility(0);
                textView2.setTextColor(-1);
                textView.setTextColor(-1);
                textView2.setAlpha(0.5f);
                textView.setAlpha(0.5f);
                imageView2.setAlpha(0.5f);
                textView.setActivated(false);
                return;
            }
            z4 = false;
            commonRecyclerViewHolder.itemView.setEnabled(true);
        } else {
            z4 = false;
        }
        if (cVar2.disableUpdate()) {
            commonRecyclerViewHolder.itemView.setEnabled(z4);
            textView2.setAlpha(0.5f);
            textView.setAlpha(0.5f);
            imageView2.setAlpha(0.5f);
        } else {
            textView2.setAlpha(1.0f);
            textView.setAlpha(1.0f);
            imageView2.setAlpha(1.0f);
        }
        imageView2.setVisibility(isProParamAutoMode(cVar2) ? 0 : 8);
        String manuallyValue = getManuallyValue(cVar2, commonRecyclerViewHolder.itemView, this.mCurrentMode);
        if (TextUtils.isEmpty(manuallyValue)) {
            if (cVar2.getDisplayTitleString() != R.string.gf7) {
                textView.setText("");
            } else if (cVar2.disableUpdate()) {
                textView.setText(commonRecyclerViewHolder.itemView.getContext().getString(R.string.ged));
            } else {
                textView.setText(h.x(commonRecyclerViewHolder.itemView.getContext(), Integer.parseInt(cVar2.getComponentValue(this.mCurrentMode))));
            }
            textView.setVisibility(8);
            int valueSelectedDrawable = cVar2.getValueSelectedDrawable(this.mCurrentMode);
            int valueSelectedShadowDrawable = cVar2.getValueSelectedShadowDrawable(this.mCurrentMode);
            if (valueSelectedDrawable == -1 || valueSelectedShadowDrawable == -1) {
                return;
            } else {
                textView.setBackground(null);
            }
        } else {
            textView.setVisibility(0);
            textView.setText(manuallyValue);
            textView.setActivated(z12);
            int iX2 = z12 ? o.x() : -1;
            textView.setTextColor(iX2);
            textView2.setTextColor(iX2);
        }
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.MARQUEE;
        textView2.setEllipsize(truncateAt);
        textView2.setSingleLine(true);
        textView2.setSelected(true);
        textView2.setFocusable(true);
        textView2.setFocusableInTouchMode(true);
        textView.setEllipsize(truncateAt);
        textView.setSingleLine(true);
        textView.setSelected(true);
        textView.setFocusable(true);
        textView.setFocusableInTouchMode(true);
        boolean zIsProParamAutoMode = isProParamAutoMode(cVar2);
        if (z12) {
            textView2.setMarqueeRepeatLimit(2);
            textView.setMarqueeRepeatLimit(2);
            imageView2.setVisibility(zIsProParamAutoMode ? 0 : 8);
            imageView2.setImageDrawable(drawable3);
            textView.setTextColor(iX);
            textView2.setTextColor(iX);
        } else {
            textView2.setMarqueeRepeatLimit(0);
            textView.setMarqueeRepeatLimit(0);
            imageView2.setVisibility(zIsProParamAutoMode ? 0 : 8);
            imageView2.setImageDrawable(drawable);
            textView.setTextColor(-1);
            textView2.setTextColor(-1);
        }
        String string = cVar2.getContentDescriptionString() > 0 ? commonRecyclerViewHolder.itemView.getContext().getString(cVar2.getContentDescriptionString()) : textView2.getText().toString();
        StringBuilder sbI = H2.i(string, " ");
        sbI.append((Object) textView.getText());
        sbI.append(" ");
        sbI.append(commonRecyclerViewHolder.itemView.getContext().getString(R.string.esq));
        commonRecyclerViewHolder.itemView.setContentDescription(sbI.toString());
        textView.setContentDescription(textView.getText());
        textView2.setContentDescription(string);
    }
}
