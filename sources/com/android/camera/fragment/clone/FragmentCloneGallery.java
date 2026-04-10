package com.android.camera.fragment.clone;

import A.C0628t2;
import A.H0;
import A.RunnableC0633u2;
import A.X;
import Ib.g;
import M.i;
import M.j;
import S3.f;
import T.a;
import V3.B;
import V3.InterfaceC1107z;
import W1.c;
import Xb.I;
import Xb.u;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.Animation;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.R;
import com.android.camera.features.mode.capture.A;
import com.android.camera.fragment.BasePanelFragment;
import com.android.camera.fragment.CommonRecyclerViewHolder;
import com.android.camera.fragment.beauty.LinearLayoutManagerWrapper;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import com.android.camera.ui.TextureVideoView;
import com.xiaomi.fenshen.FenShenCam;
import io.reactivex.Completable;
import java.io.IOException;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import miuix.recyclerview.widget.RecyclerView;
import s0.C3290b;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentCloneGallery extends BasePanelFragment implements View.OnClickListener, InterfaceC1107z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public View f13856a;
    public RecyclerView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public FenShenCam.Mode f13857c;
    public LinearLayoutManagerWrapper d;
    public CloneRecyclerAdapter e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f13858f = -1;

    public static class CloneRecyclerAdapter extends RecyclerView.Adapter<CommonRecyclerViewHolder> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final FragmentCloneGallery f13859a;
        public final b[] b = {new b(null, 1), new b("clone_video_mode.mp4", 2), new b("clone_freeze_frame_mode.mp4", 2)};

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final FragmentCloneGallery f13860c;

        public CloneRecyclerAdapter(FragmentCloneGallery fragmentCloneGallery, FragmentCloneGallery fragmentCloneGallery2) {
            this.f13860c = fragmentCloneGallery;
            this.f13859a = fragmentCloneGallery2;
        }

        public final void e(int i10, boolean z4, View view) {
            if (view.getTag() == null || ((Integer) view.getTag()).intValue() != i10) {
                view.setTag(Integer.valueOf(i10));
                if (i10 == 1) {
                    O.a.d(view);
                } else {
                    O.b.e(view);
                }
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final int getItemCount() {
            return 3;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final int getItemViewType(int i10) {
            b[] bVarArr = this.b;
            return bVarArr[i10 % bVarArr.length].b;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NonNull
        @JacocoIgnore(ignore = false, key = "!isSupportThemeCV", type = 0)
        public final RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
            float dimension = viewGroup.getContext().getResources().getDimension(R.dimen.bja);
            float dimension2 = viewGroup.getContext().getResources().getDimension(R.dimen.bj_);
            ViewGroup viewGroup2 = i10 != 1 ? i10 != 2 ? null : (ViewGroup) androidx.appcompat.widget.a.d(viewGroup, R.layout.e_n, viewGroup, false) : (ViewGroup) androidx.appcompat.widget.a.d(viewGroup, R.layout.e_m, viewGroup, false);
            if (viewGroup2 == null) {
                Log.e("CloneRecyclerAdapter", "onCreateViewHolder: Fail to create rv item view", new Object[0]);
                return new CommonRecyclerViewHolder(null);
            }
            RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) viewGroup2.getLayoutParams();
            ((ViewGroup.MarginLayoutParams) layoutParams).width = (int) dimension;
            ((ViewGroup.MarginLayoutParams) layoutParams).height = (int) dimension2;
            viewGroup2.setLayoutParams(layoutParams);
            return new CommonRecyclerViewHolder(viewGroup2);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i10, @NonNull List list) {
            ImageView imageView;
            View view;
            CommonRecyclerViewHolder commonRecyclerViewHolder = (CommonRecyclerViewHolder) viewHolder;
            Log.v("CloneRecyclerAdapter", "onBindViewHolder() called with: holder = [" + commonRecyclerViewHolder + "], position = [" + i10 + "], payloads = [" + list + "]");
            if (list.isEmpty()) {
                onBindViewHolder(commonRecyclerViewHolder, i10);
                return;
            }
            if (list.get(0) instanceof Boolean) {
                boolean zBooleanValue = ((Boolean) list.get(0)).booleanValue();
                int itemViewType = commonRecyclerViewHolder.getItemViewType();
                String str = ", " + commonRecyclerViewHolder.itemView.getResources().getString(R.string.eu1);
                if (itemViewType == 1) {
                    imageView = (ImageView) commonRecyclerViewHolder.getView(R.id.clone_photo_mode_indicator);
                    view = commonRecyclerViewHolder.getView(R.id.clone_photo_layout);
                } else {
                    if (itemViewType != 2) {
                        return;
                    }
                    imageView = (ImageView) commonRecyclerViewHolder.getView(R.id.clone_video_mode_indicator);
                    TextureVideoView textureVideoView = (TextureVideoView) commonRecyclerViewHolder.getView(R.id.clone_video_video_view);
                    view = commonRecyclerViewHolder.getView(R.id.clone_video_layout);
                    ImageView imageView2 = (ImageView) commonRecyclerViewHolder.getView(R.id.fap);
                    if (zBooleanValue) {
                        try {
                            AssetFileDescriptor assetFileDescriptorOpenFd = textureVideoView.getContext().getApplicationContext().getAssets().openFd(this.b[i10].f13864a);
                            textureVideoView.setVideoFileDescriptor(assetFileDescriptorOpenFd);
                            textureVideoView.setVisibility(0);
                            textureVideoView.setIsNeedAudio(false);
                            textureVideoView.setLoop(true);
                            textureVideoView.setMediaPlayerCallback(new com.android.camera.fragment.clone.b(assetFileDescriptorOpenFd, textureVideoView, imageView2));
                            textureVideoView.setTag(R.id.clone_video_state, 1);
                            textureVideoView.i();
                        } catch (IOException unused) {
                            Log.w("CloneRecyclerAdapter", "open failed", new Object[0]);
                        }
                    } else {
                        imageView2.setVisibility(0);
                        textureVideoView.setTag(R.id.clone_video_state, 2);
                        if (textureVideoView.c()) {
                            textureVideoView.j();
                            textureVideoView.setVisibility(4);
                        }
                    }
                }
                int[] iArr = {R.string.fal, R.string.fap, R.string.f_z};
                if (view != null && C0628t2.f402f.d && i10 < 3) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(view.getResources().getString(iArr[i10]));
                    if (!zBooleanValue) {
                        str = "";
                    }
                    sb2.append(str);
                    view.setContentDescription(sb2.toString());
                    if (zBooleanValue) {
                        view.postDelayed(new RunnableC0633u2(3, this, view), 100L);
                    }
                }
                e(zBooleanValue ? 1 : -1, false, imageView);
            }
        }

        /* JADX DEBUG: Method merged with bridge method: onBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V */
        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @JacocoIgnore(ignore = false, key = "!isSupportThemeCV", type = 0)
        public final void onBindViewHolder(@NonNull CommonRecyclerViewHolder commonRecyclerViewHolder, int i10) {
            View viewFindViewById;
            Log.v("CloneRecyclerAdapter", "onBindViewHolder() called with: holder = [" + commonRecyclerViewHolder + "], pos = [" + i10 + "]");
            View view = commonRecyclerViewHolder.itemView;
            if (i10 == 0) {
                viewFindViewById = view.findViewById(R.id.clone_photo_item);
            } else if (i10 == 1) {
                viewFindViewById = view.findViewById(R.id.clone_video_item);
                ((TextView) viewFindViewById.findViewById(R.id.clone_video_mode_title)).setText(R.string.fap);
            } else if (i10 != 2) {
                viewFindViewById = null;
            } else {
                viewFindViewById = view.findViewById(R.id.clone_video_item);
                ImageView imageView = (ImageView) viewFindViewById.findViewById(R.id.fap);
                ((TextView) viewFindViewById.findViewById(R.id.clone_video_mode_title)).setText(R.string.f_z);
                imageView.setImageResource(R.drawable.clone_copy_mode_bg);
            }
            if (viewFindViewById != null) {
                i.i(viewFindViewById);
                viewFindViewById.setTag(Integer.valueOf(i10));
                viewFindViewById.setOnClickListener(this.f13860c);
            }
            e(-1, false, (ImageView) commonRecyclerViewHolder.getView(commonRecyclerViewHolder.getItemViewType() == 1 ? R.id.clone_photo_mode_indicator : R.id.clone_video_mode_indicator));
        }
    }

    public static class RecyclerDecoration extends RecyclerView.ItemDecoration {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f13861a;
        public int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Boolean f13862c;
        public int d;

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        @JacocoIgnore(ignore = false, key = "!isSupportThemeCV", type = 0)
        public final void getItemOffsets(Rect rect, View view, androidx.recyclerview.widget.RecyclerView recyclerView, RecyclerView.State state) {
            int childLayoutPosition = recyclerView.getChildLayoutPosition(view);
            int itemCount = recyclerView.getAdapter().getItemCount();
            Boolean bool = this.f13862c;
            boolean zBooleanValue = bool.booleanValue();
            int i10 = this.d;
            int i11 = this.b;
            int i12 = this.f13861a;
            if (zBooleanValue) {
                rect.set(childLayoutPosition == itemCount + (-1) ? i10 + i12 : i12, 0, childLayoutPosition == 0 ? i11 + i12 : i12, 0);
            } else {
                rect.set(childLayoutPosition == 0 ? i11 + i12 : i12, 0, childLayoutPosition == itemCount + (-1) ? i10 + i12 : i12, 0);
            }
            if (C3290b.b() && recyclerView.getChildLayoutPosition(view) == 0) {
                if (bool.booleanValue()) {
                    rect.set(i12, 0, i11, 0);
                } else {
                    rect.set(i11, 0, i12, 0);
                }
            }
        }
    }

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f13863a;

        static {
            int[] iArr = new int[FenShenCam.Mode.values().length];
            f13863a = iArr;
            try {
                iArr[FenShenCam.Mode.PHOTO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f13863a[FenShenCam.Mode.VIDEO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f13863a[FenShenCam.Mode.MCOPY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f13864a;
        public final int b;

        public b(String str, int i10) {
            this.f13864a = str;
            this.b = i10;
        }
    }

    public final void Cf(int i10, boolean z4) {
        CloneRecyclerAdapter cloneRecyclerAdapter;
        CloneRecyclerAdapter cloneRecyclerAdapter2;
        Ib.i iVar = new Ib.i();
        iVar.f3746a = "key_clone";
        g gVar = new g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        iVar.c(this.f13857c.name(), "attr_photo_subject_count_template_click");
        iVar.d();
        if (this.f13858f != i10) {
            X.k(i10, "onSelected newIndex=", this.TAG);
            int i11 = this.f13858f;
            this.f13858f = i10;
            LinearLayoutManagerWrapper linearLayoutManagerWrapper = this.d;
            if (linearLayoutManagerWrapper != null && linearLayoutManagerWrapper.findViewByPosition(i10) != null) {
                View viewFindViewByPosition = this.d.findViewByPosition(i10);
                int width = (viewFindViewByPosition == null || i10 != 1) ? 0 : (this.b.getWidth() - viewFindViewByPosition.getWidth()) / 2;
                if (Arrays.asList(Integer.valueOf(this.d.findFirstVisibleItemPosition()), Integer.valueOf(this.d.findFirstCompletelyVisibleItemPosition()), Integer.valueOf(this.d.findLastVisibleItemPosition()), Integer.valueOf(this.d.findLastCompletelyVisibleItemPosition())).contains(Integer.valueOf(i10))) {
                    this.d.scrollToPositionWithOffset(i10, width);
                }
            }
            int i12 = this.f13858f;
            if (i11 > -1 && (cloneRecyclerAdapter2 = this.e) != null) {
                cloneRecyclerAdapter2.notifyItemChanged(i11, Boolean.FALSE);
            }
            if (i12 <= -1 || (cloneRecyclerAdapter = this.e) == null) {
                return;
            }
            cloneRecyclerAdapter.notifyItemChanged(i12, Boolean.TRUE);
        }
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    public final void configFragmentData(@Nullable T.b bVar) {
        super.configFragmentData(bVar);
        bVar.a(1, 241);
        bVar.a(2, 242);
    }

    @Override // com.android.camera.fragment.BasePanelFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final T.a constructConfigItem() {
        a.C0102a c0102a = new a.C0102a();
        c0102a.f8491a = false;
        c0102a.b = true;
        c0102a.f8492c = true;
        c0102a.d = 1;
        return c0102a.a();
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public final int getB() {
        return 1048564;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    @JacocoIgnore(ignore = false, key = "!isSupportThemeCV", type = 0)
    public final int getLayoutResourceId() {
        return R.layout.e_o;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "FragmentCloneGallery";
    }

    @Override // V3.InterfaceC1107z
    public final void hide() {
        u.c(getFragmentManager(), String.valueOf(1048564));
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    @JacocoIgnore(ignore = false, key = "!isSupportThemeCV", type = 0)
    public final void initView(@NonNull View view) {
        super.initView(view);
        this.f13856a = view;
        LinearLayoutManagerWrapper linearLayoutManagerWrapper = new LinearLayoutManagerWrapper(getContext().getApplicationContext(), "clone module");
        this.d = linearLayoutManagerWrapper;
        linearLayoutManagerWrapper.setOrientation(0);
        this.b = (miuix.recyclerview.widget.RecyclerView) view.findViewById(R.id.clone_recycler);
        CloneRecyclerAdapter cloneRecyclerAdapter = new CloneRecyclerAdapter(this, this);
        this.e = cloneRecyclerAdapter;
        this.b.setAdapter(cloneRecyclerAdapter);
        this.d.setScrollEnabled(true);
        this.b.setLayoutManager(this.d);
        Context context = getContext();
        RecyclerDecoration recyclerDecoration = new RecyclerDecoration();
        recyclerDecoration.f13862c = Boolean.FALSE;
        recyclerDecoration.f13861a = context.getResources().getDimensionPixelSize(R.dimen.bjc) / 2;
        recyclerDecoration.b = context.getResources().getDimensionPixelSize(R.dimen.bjb);
        recyclerDecoration.f13862c = Boolean.valueOf(I.b(context));
        recyclerDecoration.f13861a = context.getResources().getDimensionPixelSize(R.dimen.bcr);
        recyclerDecoration.b = context.getResources().getDimensionPixelSize(R.dimen.bcq);
        recyclerDecoration.f13862c = Boolean.valueOf(I.b(context));
        recyclerDecoration.d = context.getResources().getDimensionPixelSize(R.dimen.b_j);
        this.b.addItemDecoration(recyclerDecoration);
        this.b.setSpringEnabled(true);
        ViewParent parent = this.b.getParent();
        if (parent != null) {
            ViewGroup viewGroup = (ViewGroup) parent;
            viewGroup.measure(viewGroup.getWidth(), viewGroup.getHeight());
        }
        A.d(this.b);
    }

    @Override // V3.InterfaceC1107z
    public final boolean isShow() {
        View view = getView();
        return isAdded() && view != null && view.getVisibility() == 0;
    }

    @Override // V3.InterfaceC1107z
    public final boolean l() {
        if (this.f13857c == null) {
            Log.w(this.TAG, "startShot ignore, mSelectedMode is null", new Object[0]);
            return false;
        }
        B.impl().ifPresent(new H0(this, 8));
        return true;
    }

    @Override // com.android.camera.fragment.BasePanelFragment, com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment, androidx.fragment.app.Fragment
    public final void onAttach(@NonNull Context context) {
        super.onAttach(context);
        exclusiveRequest(false);
    }

    @Override // com.android.camera.fragment.BasePanelFragment, V3.Y
    public final boolean onBackEvent(int i10) {
        return false;
    }

    @Override // android.view.View.OnClickListener
    @JacocoIgnore(ignore = false, key = "!isSupportThemeCV", type = 0)
    public final void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.clone_photo_item) {
            LogU.i(this.TAG, "onClick: clone_photo_layout");
            FenShenCam.Mode mode = FenShenCam.Mode.PHOTO;
            this.f13857c = mode;
            c.f9761a = mode;
            Cf(0, true);
            return;
        }
        if (id2 != R.id.clone_video_item) {
            return;
        }
        Integer num = 1;
        if (num.equals(view.getTag())) {
            LogU.i(this.TAG, "onClick: video_copy_layout");
            FenShenCam.Mode mode2 = FenShenCam.Mode.VIDEO;
            this.f13857c = mode2;
            c.f9761a = mode2;
            Cf(1, true);
            return;
        }
        Integer num2 = 2;
        if (num2.equals(view.getTag())) {
            LogU.i(this.TAG, "onClick: clone_copy_layout");
            FenShenCam.Mode mode3 = FenShenCam.Mode.MCOPY;
            this.f13857c = mode3;
            c.f9761a = mode3;
            Cf(2, true);
        }
    }

    @Override // com.android.camera.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        if (isAdded()) {
            FenShenCam.Mode mode = c.f9761a;
            if (mode == null) {
                mode = FenShenCam.Mode.PHOTO;
            }
            int i10 = a.f13863a[mode.ordinal()];
            if (i10 == 1) {
                LogU.i(this.TAG, "onClick: clone_photo_layout");
                FenShenCam.Mode mode2 = FenShenCam.Mode.PHOTO;
                this.f13857c = mode2;
                c.f9761a = mode2;
                Cf(0, true);
                return;
            }
            if (i10 == 2) {
                LogU.i(this.TAG, "onClick: video_copy_layout");
                FenShenCam.Mode mode3 = FenShenCam.Mode.VIDEO;
                this.f13857c = mode3;
                c.f9761a = mode3;
                Cf(1, true);
                return;
            }
            if (i10 != 3) {
                return;
            }
            LogU.i(this.TAG, "onClick: clone_copy_layout");
            FenShenCam.Mode mode4 = FenShenCam.Mode.MCOPY;
            this.f13857c = mode4;
            c.f9761a = mode4;
            Cf(2, true);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        this.f13858f = -1;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        TextureVideoView textureVideoView;
        super.onStop();
        for (int i10 = 0; i10 < this.b.getChildCount(); i10++) {
            View childAt = this.b.getChildAt(i10);
            if (childAt != null && (textureVideoView = (TextureVideoView) childAt.findViewById(R.id.clone_video_video_view)) != null) {
                textureVideoView.setTag(R.id.clone_video_state, 2);
                if (textureVideoView.c()) {
                    textureVideoView.j();
                    textureVideoView.setVisibility(4);
                }
            }
        }
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideAnimateElement(int i10, List<Completable> list, int i11) {
        super.provideAnimateElement(i10, list, i11);
        if (i10 != 210) {
            hide();
        }
    }

    @Override // com.android.camera.fragment.BaseFragment
    @JacocoForceIgnore
    public final Animation provideEnterAnimation(int i10) {
        return j.a(161);
    }

    @Override // com.android.camera.fragment.BaseFragment
    @JacocoForceIgnore
    public final Animation provideExitAnimation(int i10) {
        return j.a(162);
    }

    @Override // com.android.camera.fragment.BasePanelFragment, com.android.camera.fragment.AbstractFragment
    public final void register(f fVar) {
        super.register(fVar);
        ((S3.g) fVar).a(InterfaceC1107z.class, this);
    }

    @Override // com.android.camera.fragment.BasePanelFragment, com.android.camera.fragment.AbstractFragment
    public final void unRegister(f fVar) {
        super.unRegister(fVar);
        ((S3.g) fVar).b(InterfaceC1107z.class, this);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateView(View view, @Nullable Bundle bundle) {
        super.updateView(view, bundle);
        r5.c.b(view);
    }
}
