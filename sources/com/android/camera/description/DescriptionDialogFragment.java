package com.android.camera.description;

import A.X3;
import M9.d;
import O.b;
import U0.c;
import Xb.I;
import android.app.Dialog;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.viewpager2.widget.ViewPager2;
import com.android.camera.ActivityBase;
import com.android.camera.R;
import com.android.camera.data.data.m;
import com.android.camera.description.DescriptionDialogFragment;
import com.android.camera.fragment.dialog.BaseDialogFragment;
import di.f;
import io.reactivex.Completable;
import java.util.ArrayList;
import java.util.Objects;
import miuix.miuixbasewidget.widget.FilterSortView2;

/* JADX INFO: loaded from: classes.dex */
public class DescriptionDialogFragment extends BaseDialogFragment {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TextView f12857c;
    public ScrollableFilterSortView2 d;
    public final ArrayList<Integer> b = m.b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f12856a = new ArrayList();

    public static void Ma(@Nullable String str) {
        G4.a.b(str, "attr_user_guide");
    }

    @Override // com.android.camera.fragment.dialog.BaseDialogFragment
    public final int getBgColor() {
        return Color.argb(255, 0, 0, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00f6  */
    @Override // androidx.fragment.app.Fragment
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        BaseDescriptionFragment fragmentParameterDescription;
        View viewInflate = layoutInflater.cloneInContext(new ContextThemeWrapper(requireActivity(), R.style.hf2)).inflate(R.layout.ea4, viewGroup, false);
        if (getContext() != null) {
            Dialog dialog = getDialog();
            Objects.requireNonNull(dialog);
            dialog.setCanceledOnTouchOutside(false);
            ImageView imageView = (ImageView) viewInflate.findViewById(R.id.description_back);
            if (I.b(getContext())) {
                imageView.setRotation(180.0f);
            }
            imageView.setOnClickListener(new N2.a(this, 7));
            TextView textView = (TextView) viewInflate.findViewById(R.id.ffl);
            this.f12857c = textView;
            textView.setText(R.string.ffl);
            this.f12857c.setTypeface(Typeface.create("sans-serif-light", 0));
            final ViewPager2 viewPager2 = (ViewPager2) viewInflate.findViewById(R.id.view_pager2);
            viewPager2.setUserInputEnabled(false);
            ArrayList arrayList = this.f12856a;
            viewPager2.setAdapter(new DescriptionStateAdapter(this, arrayList));
            ArrayList<Integer> arrayList2 = this.b;
            int size = arrayList2.size();
            ScrollableFilterSortView2 scrollableFilterSortView2 = (ScrollableFilterSortView2) viewInflate.findViewById(R.id.description_filter_sort_view);
            this.d = scrollableFilterSortView2;
            if (size < 2) {
                scrollableFilterSortView2.setVisibility(8);
            } else {
                scrollableFilterSortView2.setTabSize(size);
                for (final int i10 = 0; i10 < size; i10++) {
                    int iIntValue = arrayList2.get(i10).intValue();
                    if (iIntValue == 167) {
                        fragmentParameterDescription = new FragmentParameterDescription();
                        Bundle bundle2 = new Bundle();
                        bundle2.putInt("current_mode", iIntValue);
                        fragmentParameterDescription.setArguments(bundle2);
                    } else if (iIntValue == 169) {
                        fragmentParameterDescription = new FragmentFastMotionDescription();
                    } else if (iIntValue == 171) {
                        fragmentParameterDescription = new FragmentBeautyLensDescription();
                    } else if (iIntValue != 180) {
                        if (iIntValue == 187 || iIntValue == 191) {
                            fragmentParameterDescription = new FragmentAmbilightDescription();
                        } else if (iIntValue != 204) {
                            switch (iIntValue) {
                                case 225:
                                    fragmentParameterDescription = new FragmentStreetDescription();
                                    break;
                                case 226:
                                    fragmentParameterDescription = new FragmentFriendDescription();
                                    break;
                                case 227:
                                    fragmentParameterDescription = new FragmentCinematicDescription();
                                    break;
                                default:
                                    fragmentParameterDescription = null;
                                    break;
                            }
                        } else {
                            fragmentParameterDescription = new FragmentDualVideoDescription();
                        }
                    }
                    arrayList.add(fragmentParameterDescription);
                    c cVarK = Ag.a.k(iIntValue);
                    new Bundle().putInt("current_mode", iIntValue);
                    String string = getString(cVarK.f8730a);
                    ScrollableFilterSortView2 scrollableFilterSortView22 = this.d;
                    FilterSortView2.TabView tabView = (FilterSortView2.TabView) LayoutInflater.from(scrollableFilterSortView22.getContext()).inflate(f.layout_filter_tab_view2, (ViewGroup) null);
                    tabView.setEnabled(scrollableFilterSortView22.f25791c);
                    tabView.setSelected(scrollableFilterSortView22.e);
                    scrollableFilterSortView22.b(tabView, -1);
                    scrollableFilterSortView22.f25790a.add(Integer.valueOf(tabView.getId()));
                    tabView.c(string, true);
                    if (i10 == 0) {
                        this.d.setFilteredTab(tabView);
                        viewPager2.setCurrentItem(i10, false);
                        this.d.setSelectedIndex(i10);
                    }
                    tabView.setOnClickListener(new View.OnClickListener() { // from class: r0.d
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            DescriptionDialogFragment descriptionDialogFragment = this.f27800a;
                            descriptionDialogFragment.getClass();
                            ViewPager2 viewPager22 = viewPager2;
                            int i11 = i10;
                            viewPager22.setCurrentItem(i11, false);
                            descriptionDialogFragment.d.n(i11, true);
                            switch (descriptionDialogFragment.b.get(i11).intValue()) {
                                case R.string.ffc /* 2132018558 */:
                                    DescriptionDialogFragment.Ma("M_ambilight_");
                                    break;
                                case R.string.ffd /* 2132018559 */:
                                    DescriptionDialogFragment.Ma("attr_beauty_lens_id");
                                    break;
                                case R.string.ffe /* 2132018562 */:
                                    DescriptionDialogFragment.Ma("M_dual_video_");
                                    break;
                                case R.string.fff /* 2132018563 */:
                                    DescriptionDialogFragment.Ma("M_fastMotion_");
                                    break;
                                case R.string.ffg /* 2132018564 */:
                                    DescriptionDialogFragment.Ma("attr_remote_control");
                                    break;
                                case R.string.ffi /* 2132018566 */:
                                    DescriptionDialogFragment.Ma("M_manual_");
                                    break;
                                case R.string.ffj /* 2132018567 */:
                                    DescriptionDialogFragment.Ma("M_proVideo_");
                                    break;
                                case R.string.fya /* 2132019634 */:
                                    DescriptionDialogFragment.Ma("M_movie_");
                                    break;
                                case R.string.fyq /* 2132019666 */:
                                    DescriptionDialogFragment.Ma("M_street_");
                                    break;
                            }
                        }
                    });
                }
                this.d.post(new X3(this, 28));
            }
        }
        return viewInflate;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        if (getView() != null) {
            b bVar = new b(getView());
            bVar.f5916c = 300;
            Completable.create(bVar).subscribe();
        }
    }

    @Override // com.android.camera.fragment.dialog.BaseDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onDetach() {
        super.onDetach();
        if (getActivity() instanceof ActivityBase) {
            d dVarD = ((ActivityBase) getActivity()).Si().d();
            dVarD.b = dVarD.f5201a;
            dVarD.f5201a = M9.c.f5193a;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        dismiss();
    }

    @Override // com.android.camera.fragment.dialog.BaseDialogFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        if (view != null) {
            O.a aVar = new O.a(view);
            aVar.f5916c = 300;
            Completable.create(aVar).subscribe();
        }
    }

    @Override // com.android.camera.fragment.dialog.BaseDialogFragment
    public final void setDialogWindowType(Window window) {
    }

    @Override // com.android.camera.fragment.dialog.BaseDialogFragment
    public final void updateView(View view, @Nullable Bundle bundle) {
        super.updateView(view, bundle);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f12857c.getLayoutParams();
        layoutParams.topMargin = getResources().getDimensionPixelSize(R.dimen.bm_);
        this.f12857c.setLayoutParams(layoutParams);
    }
}
