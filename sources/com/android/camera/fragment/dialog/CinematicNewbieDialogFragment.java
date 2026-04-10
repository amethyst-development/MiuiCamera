package com.android.camera.fragment.dialog;

import X1.e;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewpager.widget.PagerAdapter;
import com.android.camera.R;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.ui.FastmotionTextureVideoView;
import com.android.camera.ui.MultiDotView;
import com.android.camera.ui.WrapContentHeightViewPager;
import e0.q;
import java.util.ArrayList;
import s0.C3294f;

/* JADX INFO: loaded from: classes2.dex */
public class CinematicNewbieDialogFragment extends AiSceneNewbieDialogFragment implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public WrapContentHeightViewPager f14005a;
    public MultiDotView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a f14006c;
    public ArrayList d;

    public class a extends PagerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ArrayList f14007a;

        public a(ArrayList arrayList) {
            this.f14007a = arrayList;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        @JacocoForceIgnore
        public final void destroyItem(ViewGroup viewGroup, int i10, Object obj) {
            viewGroup.removeView((View) obj);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public final int getCount() {
            CinematicNewbieDialogFragment.this.getClass();
            return this.f14007a.size() - 1;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public final Object instantiateItem(ViewGroup viewGroup, int i10) {
            b bVar = (b) this.f14007a.get(i10);
            View viewD = androidx.appcompat.widget.a.d(viewGroup, R.layout.ea0, viewGroup, false);
            FastmotionTextureVideoView fastmotionTextureVideoView = (FastmotionTextureVideoView) viewD.findViewById(R.id.hint_item_video_view);
            FrameLayout frameLayout = (FrameLayout) viewD.findViewById(R.id.hint_item_video);
            ImageView imageView = (ImageView) viewD.findViewById(R.id.hint_item_video_cover);
            ImageView imageView2 = (ImageView) viewD.findViewById(R.id.hint_item_imageview1);
            TextView textView = (TextView) viewD.findViewById(R.id.hint_item_image_text1);
            ImageView imageView3 = (ImageView) viewD.findViewById(R.id.hint_item_imageview2);
            TextView textView2 = (TextView) viewD.findViewById(R.id.hint_item_image_text2);
            TextView textView3 = (TextView) viewD.findViewById(R.id.hint_item_title);
            TextView textView4 = (TextView) viewD.findViewById(R.id.hint_item_description);
            CinematicNewbieDialogFragment cinematicNewbieDialogFragment = CinematicNewbieDialogFragment.this;
            cinematicNewbieDialogFragment.getClass();
            if (i10 == 0) {
                int i11 = bVar.b;
                viewD.findViewById(R.id.hint_item2).setVisibility(8);
                viewD.findViewById(R.id.hint_item1).setVisibility(8);
                frameLayout.setVisibility(0);
                imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                fastmotionTextureVideoView.setLoop(true);
                fastmotionTextureVideoView.setScaleType(1);
                fastmotionTextureVideoView.setVideoURI(Uri.parse("android.resource://" + cinematicNewbieDialogFragment.getContext().getPackageName() + "/" + i11));
                fastmotionTextureVideoView.setMediaPlayerCallback(new com.android.camera.fragment.dialog.b(imageView));
                fastmotionTextureVideoView.d();
            } else {
                frameLayout.setVisibility(8);
                viewD.findViewById(R.id.hint_item2).setVisibility(0);
                viewD.findViewById(R.id.hint_item1).setVisibility(0);
                imageView2.setImageResource(bVar.b);
                int i12 = bVar.f14009c;
                textView.setText(i12);
                int i13 = i10 + 1;
                int size = cinematicNewbieDialogFragment.d.size() - 1;
                ArrayList arrayList = cinematicNewbieDialogFragment.d;
                b bVar2 = (b) (i13 <= size ? arrayList.get(i13) : arrayList.get(i10));
                imageView3.setImageResource(bVar2.b);
                textView.setText(i12);
                textView2.setText(bVar2.f14009c);
            }
            textView3.setText(bVar.f14008a);
            int i14 = bVar.d;
            textView4.setText(i14);
            viewD.setContentDescription(((Object) cinematicNewbieDialogFragment.getText(R.string.g2b)) + ", " + ((Object) cinematicNewbieDialogFragment.getText(bVar.f14008a)) + ", " + ((Object) cinematicNewbieDialogFragment.getText(i14)));
            viewD.setTag(Integer.valueOf(i10));
            viewGroup.addView(viewD);
            return viewD;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public final boolean isViewFromObject(@NonNull View view, @NonNull Object obj) {
            return view == obj;
        }
    }

    public class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f14008a;
        public final int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f14009c;
        public final int d;

        public b(int i10, int i11, int i12, int i13) {
            this.f14008a = i10;
            this.b = i11;
            this.f14009c = i12;
            this.d = i13;
        }
    }

    public static void hb() {
        q qVarF = Z.a.f();
        qVarF.f();
        qVarF.m("pref_camera_first_cinematic_use_hint_shown_key", false);
        qVarF.b();
        q qVarF2 = Z.a.f();
        qVarF2.f();
        qVarF2.m("pref_camera_first_cclock_use_hint_shown_key", false);
        qVarF2.b();
    }

    @Override // androidx.fragment.app.DialogFragment
    @JacocoForceIgnore
    public final void dismiss() {
        super.dismiss();
        hb();
    }

    @Override // com.android.camera.fragment.dialog.BaseDialogFragment
    public final int getBgColor() {
        return Color.argb(166, 0, 0, 0);
    }

    @Override // com.android.camera.fragment.dialog.BaseDialogFragment
    public final boolean needBlackPreview() {
        return false;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        super.dismiss();
        onBackEvent(5);
        hb();
    }

    @Override // com.android.camera.fragment.dialog.AiSceneNewbieDialogFragment, androidx.fragment.app.Fragment
    @Nullable
    public final View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.e_z, viewGroup, false);
        viewInflate.findViewById(R.id.btn_cancel).setOnClickListener(this);
        this.b = (MultiDotView) viewInflate.findViewById(R.id.cinematic_or_cclock_imageview);
        this.f14005a = (WrapContentHeightViewPager) viewInflate.findViewById(R.id.cinematic_hint_viewpager);
        this.d = new ArrayList();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f14005a.getLayoutParams();
        this.d.add(new b(R.string.f_g, R.drawable.cinematic_auto_focus_cover, R.string.f_f, R.string.f_e));
        this.d.add(new b(R.string.f7m, R.drawable.cclock_intro_image_709, R.string.f7k, R.string.f7j));
        this.d.add(new b(R.string.f7m, R.drawable.cclock_intro_image_cclock, R.string.f7l, R.string.f7j));
        int i10 = (C3294f.f28101g - this.f14005a.getLayoutParams().width) / 2;
        this.f14005a.setOverScrollMode(2);
        MultiDotView multiDotView = this.b;
        multiDotView.f16469c = 0;
        multiDotView.invalidate();
        this.b.setDotRadius(8.0f);
        this.f14005a.addOnPageChangeListener(new e(this));
        this.f14005a.setOnTouchListener(new com.android.camera.fragment.dialog.a(this, i10));
        marginLayoutParams.bottomMargin = getResources().getDimensionPixelSize(R.dimen.bh7);
        a aVar = new a(this.d);
        this.f14006c = aVar;
        this.f14005a.setAdapter(aVar);
        this.f14005a.setOffscreenPageLimit(2);
        this.f14005a.setCurrentItem(0, false);
        return viewInflate;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        hb();
    }
}
