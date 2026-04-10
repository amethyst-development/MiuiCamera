package com.xiaomi.milive.music;

import A3.C0665b0;
import M.j;
import Qc.k;
import Qc.l;
import Qc.w;
import Qc.x;
import Rc.i;
import S3.f;
import S3.g;
import Xb.u;
import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.VelocityTracker;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.widget.Button;
import android.widget.CheckBox;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.res.ResourcesCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.view.Lifecycle;
import androidx.view.LifecycleRegistry;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.android.camera.R;
import com.android.camera.fragment.BaseFragment;
import com.android.camera.log.Log;
import com.xiaomi.milive.data.LiveMasterProcessing;
import io.reactivex.Completable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import s0.C3290b;
import s0.C3294f;

/* JADX INFO: loaded from: classes6.dex */
public class FragmentMusicPopup extends BaseFragment implements View.OnClickListener, i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LifecycleRegistry f19223a = new LifecycleRegistry(this);
    public Button b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Button f19224c;
    public Button d;
    public ViewPager2 e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public MusicSelectAdapter f19225f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public View f19226g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public View f19227h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public CheckBox f19228i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public VelocityTracker f19229j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f19230k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f19231l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f19232m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f19233n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public FragmentLiveMasterMusicCut f19234o;

    public static class MusicSelectAdapter extends FragmentStateAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ArrayList f19235a;

        public MusicSelectAdapter(FragmentManager fragmentManager, ArrayList arrayList, @NonNull Lifecycle lifecycle) {
            super(fragmentManager, lifecycle);
            this.f19235a = arrayList;
        }

        @Override // androidx.viewpager2.adapter.FragmentStateAdapter
        @NonNull
        public final Fragment createFragment(int i10) {
            return (Fragment) this.f19235a.get(i10);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final int getItemCount() {
            return this.f19235a.size();
        }
    }

    public class a extends ViewPager2.OnPageChangeCallback {
        public a() {
        }

        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        public final void onPageSelected(int i10) {
            super.onPageSelected(i10);
            FragmentMusicPopup.this.wc(i10);
        }
    }

    public final void Ac() {
        ViewPager2 viewPager2 = this.e;
        if (viewPager2 != null) {
            viewPager2.setAdapter(new MusicSelectAdapter(getChildFragmentManager(), new ArrayList(), this.f19223a));
        }
        MusicSelectAdapter musicSelectAdapter = this.f19225f;
        if (musicSelectAdapter != null) {
            FragmentManager childFragmentManager = getChildFragmentManager();
            ArrayList arrayList = musicSelectAdapter.f19235a;
            if (arrayList != null) {
                FragmentTransaction fragmentTransactionBeginTransaction = childFragmentManager.beginTransaction();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    fragmentTransactionBeginTransaction.remove((Fragment) it.next());
                }
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            }
            this.f19225f = null;
        }
        if (this.f19234o != null) {
            u.c(getActivity().getSupportFragmentManager(), this.f19234o.getFragmentTag());
            this.f19234o.unRegisterProtocol();
        }
    }

    public final void Zc(Button button) {
        button.setBackground(ResourcesCompat.getDrawable(getResources(), R.drawable.shape_btn_music_select, null));
        button.setTextColor(getResources().getColor(R.color.slide_beauty_level1_mm, null));
    }

    @Override // X3.a
    public final boolean dismiss(int i10, int i11) {
        AnimationSet animationSetA = j.a(168);
        this.f19226g.setAnimation(animationSetA);
        this.f19226g.setVisibility(8);
        animationSetA.setDuration(250L);
        animationSetA.start();
        return false;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public final int getB() {
        return 220;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return R.layout.eb9;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "FragmentMusicPopup";
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public final void initView(@NonNull View view) {
        super.initView(view);
        this.f19226g = view;
        this.b = (Button) view.findViewById(R.id.music_recommend);
        this.f19224c = (Button) view.findViewById(R.id.music_local);
        this.d = (Button) view.findViewById(R.id.music_favorite);
        this.e = (ViewPager2) view.findViewById(R.id.music_viewpager);
        this.f19227h = view.findViewById(R.id.original_sound_select_layout);
        this.f19228i = (CheckBox) view.findViewById(R.id.original_sound_checkbox);
        view.setOnClickListener(this);
        this.b.setOnClickListener(this);
        this.f19224c.setOnClickListener(this);
        this.d.setOnClickListener(this);
        x xVar = new x(getContext());
        ArrayList arrayList = new ArrayList();
        int containerType = getContainerType();
        FragmentMusicRecommend fragmentMusicRecommend = new FragmentMusicRecommend(xVar);
        fragmentMusicRecommend.f19239o = new ArrayList();
        fragmentMusicRecommend.setContainerType(containerType);
        arrayList.add(fragmentMusicRecommend);
        FragmentMusicFavorite fragmentMusicFavorite = new FragmentMusicFavorite(xVar);
        fragmentMusicFavorite.setContainerType(containerType);
        arrayList.add(fragmentMusicFavorite);
        FragmentMusicLocal fragmentMusicLocal = new FragmentMusicLocal(xVar);
        fragmentMusicLocal.setContainerType(containerType);
        arrayList.add(fragmentMusicLocal);
        MusicSelectAdapter musicSelectAdapter = new MusicSelectAdapter(getChildFragmentManager(), arrayList, this.f19223a);
        this.f19225f = musicSelectAdapter;
        this.e.setAdapter(musicSelectAdapter);
        int i10 = w.b;
        this.e.setCurrentItem(i10);
        wc(i10);
        this.e.registerOnPageChangeCallback(new a());
        if (((Boolean) Rc.j.impl().map(new C0665b0(1)).orElse(Boolean.FALSE)).booleanValue()) {
            boolean zHasOriginalSound = ((LiveMasterProcessing) Z.a.d().a(LiveMasterProcessing.class)).getCurrentWorkspaceItem().hasOriginalSound();
            this.f19227h.setVisibility(0);
            if (zHasOriginalSound) {
                this.f19228i.setEnabled(true);
                this.f19228i.setClickable(true);
                this.f19228i.setTextColor(getResources().getColor(R.color.slide_beauty_level1_mm));
            } else {
                this.f19228i.setEnabled(false);
                this.f19228i.setClickable(false);
                this.f19228i.setTextColor(getResources().getColor(R.color.top_expend_disable_color));
            }
            this.f19228i.post(new k(this, zHasOriginalSound, 0));
            this.f19228i.setOnCheckedChangeListener(new l());
        } else {
            this.f19227h.setVisibility(8);
        }
        this.f19226g.setOnTouchListener(new Qc.j(this, 0));
        provideAnimateElement(this.mCurrentMode, null, 2);
    }

    @Override // androidx.fragment.app.Fragment, V3.InterfaceC1069f0
    public final boolean isShowing() {
        return isAdded() && this.f19226g.getVisibility() == 0;
    }

    @Override // android.view.View.OnClickListener
    @SuppressLint({"NonConstantResourceId"})
    public final void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.music_favorite) {
            this.e.setCurrentItem(1);
        } else if (id2 == R.id.music_local) {
            this.e.setCurrentItem(2);
        } else {
            if (id2 != R.id.music_recommend) {
                return;
            }
            this.e.setCurrentItem(0);
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        Ac();
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideAnimateElement(int i10, List<Completable> list, int i11) {
        super.provideAnimateElement(i10, list, i11);
        if (i11 == 4) {
            Ac();
            return;
        }
        FragmentLiveMasterMusicCut fragmentLiveMasterMusicCut = this.f19234o;
        if (fragmentLiveMasterMusicCut == null || !fragmentLiveMasterMusicCut.isAdded()) {
            FragmentLiveMasterMusicCut fragmentLiveMasterMusicCut2 = new FragmentLiveMasterMusicCut();
            this.f19234o = fragmentLiveMasterMusicCut2;
            fragmentLiveMasterMusicCut2.setContainerType(getContainerType());
            FragmentManager supportFragmentManager = getActivity().getSupportFragmentManager();
            FragmentLiveMasterMusicCut fragmentLiveMasterMusicCut3 = this.f19234o;
            u.b(supportFragmentManager, R.id.music_cut_container, fragmentLiveMasterMusicCut3, fragmentLiveMasterMusicCut3.getFragmentTag());
            this.f19234o.registerProtocol();
        }
    }

    @Override // com.android.camera.fragment.BaseFragment
    public final Animation provideEnterAnimation(int i10) {
        AnimationSet animationSetA = j.a(161, 167);
        animationSetA.setDuration(250L);
        return animationSetA;
    }

    @Override // com.android.camera.fragment.BaseFragment
    public final Animation provideExitAnimation(int i10) {
        AnimationSet animationSetA = j.a(162, 168);
        animationSetA.setDuration(250L);
        return animationSetA;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    @CallSuper
    public final void register(f fVar) {
        super.register(fVar);
        Log.d(this.TAG, "register", new Object[0]);
        ((g) fVar).a(i.class, this);
    }

    @Override // X3.a
    public final void show() {
        if (isAdded()) {
            AnimationSet animationSetA = j.a(161, 167);
            this.f19226g.setAnimation(animationSetA);
            this.f19226g.setVisibility(0);
            animationSetA.setDuration(250L);
            animationSetA.start();
        }
    }

    public final void ud(Button button) {
        if (C3290b.L()) {
            button.setBackground(ResourcesCompat.getDrawable(getResources(), R.drawable.shape_btn_music_unselect_grey, null));
        } else {
            button.setBackground(ResourcesCompat.getDrawable(getResources(), R.drawable.shape_btn_music_unselect_black, null));
        }
        button.setTextColor(getResources().getColor(R.color.scale_zoom_view_normal_line_color, null));
    }

    @Override // com.android.camera.fragment.AbstractFragment
    @CallSuper
    public final void unRegister(f fVar) {
        super.unRegister(fVar);
        Log.d(this.TAG, "unRegister", new Object[0]);
        ((g) fVar).b(i.class, this);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateView(View view, @Nullable Bundle bundle) {
        super.updateView(view, bundle);
        if (C3290b.L()) {
            view.setBackground(ResourcesCompat.getDrawable(getResources(), R.drawable.bg_music_select_grey, null));
        } else {
            view.setBackground(ResourcesCompat.getDrawable(getResources(), R.drawable.bg_music_select_black, null));
        }
        view.setPadding(0, 0, 0, C3294f.i());
        wc(this.e.getCurrentItem());
    }

    public final void wc(int i10) {
        if (i10 == 0) {
            Zc(this.b);
            ud(this.f19224c);
            ud(this.d);
        } else if (i10 == 1) {
            Zc(this.d);
            ud(this.b);
            ud(this.f19224c);
        } else {
            if (i10 != 2) {
                return;
            }
            Zc(this.f19224c);
            ud(this.b);
            ud(this.d);
        }
    }
}
