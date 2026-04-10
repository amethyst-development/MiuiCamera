package com.android.camera.fragment;

import A.C0628t2;
import A.O1;
import A3.C0671c2;
import C5.c;
import V3.Y;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.core.view.GravityCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.R;
import com.android.camera.fragment.clone.VideoRecyclerViewAdapter;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import com.android.camera.videoplayer.ui.VideoPlayerView;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import java.util.ArrayList;
import java.util.List;
import o5.C3093i;
import s0.C3294f;
import v5.C3485a;
import v5.InterfaceC3486b;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class BaseFragmentUseGuide extends BaseFragment implements Y {
    private ImageView mBackButton;
    private C5.a mItemsPositionGetter;
    private LinearLayoutManager mLayoutManager;
    private final List<W1.b> mList;
    private final b mPlayerItemChangeListenerImpl;
    private RecyclerView mRecyclerView;
    private int mScrollState;
    protected final InterfaceC3486b<C3093i> mVideoPlayerManager;
    private final A5.b mVideoVisibilityCalculator;

    public class a extends RecyclerView.OnScrollListener {
        public a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public final void onScrollStateChanged(RecyclerView recyclerView, int i10) {
            BaseFragmentUseGuide baseFragmentUseGuide = BaseFragmentUseGuide.this;
            baseFragmentUseGuide.mScrollState = i10;
            if (i10 != 0 || baseFragmentUseGuide.mList.isEmpty()) {
                return;
            }
            ((A5.c) baseFragmentUseGuide.mVideoVisibilityCalculator).g(baseFragmentUseGuide.mItemsPositionGetter, baseFragmentUseGuide.mLayoutManager.findFirstVisibleItemPosition(), baseFragmentUseGuide.mLayoutManager.findLastVisibleItemPosition());
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public final void onScrolled(RecyclerView recyclerView, int i10, int i11) {
            BaseFragmentUseGuide baseFragmentUseGuide = BaseFragmentUseGuide.this;
            if (baseFragmentUseGuide.mList.isEmpty()) {
                return;
            }
            A5.b bVar = baseFragmentUseGuide.mVideoVisibilityCalculator;
            C5.a aVar = baseFragmentUseGuide.mItemsPositionGetter;
            int iFindFirstVisibleItemPosition = baseFragmentUseGuide.mLayoutManager.findFirstVisibleItemPosition();
            baseFragmentUseGuide.mLayoutManager.findLastVisibleItemPosition();
            baseFragmentUseGuide.mLayoutManager.findFirstVisibleItemPosition();
            int i12 = baseFragmentUseGuide.mScrollState;
            A5.a aVar2 = (A5.a) bVar;
            C5.c cVar = (C5.c) aVar2.b;
            View childAt = ((LinearLayoutManager) ((C5.b) aVar).f1660a).getChildAt(0);
            int top = childAt != null ? childAt.getTop() : 0;
            int i13 = cVar.f1662c;
            c.a aVar3 = c.a.b;
            c.a aVar4 = c.a.f1663a;
            A5.a aVar5 = cVar.f1661a;
            if (iFindFirstVisibleItemPosition == i13) {
                int i14 = cVar.b;
                if (top > i14) {
                    if (cVar.d != aVar4) {
                        cVar.d = aVar4;
                        ((A5.c) aVar5).e = aVar4;
                    }
                } else if (top < i14 && cVar.d != aVar3) {
                    cVar.d = aVar3;
                    ((A5.c) aVar5).e = aVar3;
                }
            } else if (iFindFirstVisibleItemPosition < i13) {
                if (cVar.d != aVar4) {
                    cVar.d = aVar4;
                    ((A5.c) aVar5).e = aVar4;
                }
            } else if (cVar.d != aVar3) {
                cVar.d = aVar3;
                ((A5.c) aVar5).e = aVar3;
            }
            cVar.b = top;
            cVar.f1662c = iFindFirstVisibleItemPosition;
            if (i12 == 1) {
                aVar2.e(aVar);
            } else {
                if (i12 != 2) {
                    return;
                }
                aVar2.e(aVar);
            }
        }
    }

    public static class b {
    }

    public BaseFragmentUseGuide() {
        ArrayList arrayList = new ArrayList();
        this.mList = arrayList;
        this.mScrollState = 0;
        this.mVideoVisibilityCalculator = new A5.c(new Ti.b(), arrayList);
        b bVar = new b();
        this.mPlayerItemChangeListenerImpl = bVar;
        this.mVideoPlayerManager = new C3485a(bVar);
    }

    private void initAdapter() {
        fillList(this.mList);
        this.mRecyclerView.setHasFixedSize(true);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getActivity());
        this.mLayoutManager = linearLayoutManager;
        linearLayoutManager.setOrientation(1 ^ (C3294f.f28108n ? 1 : 0));
        this.mRecyclerView.setLayoutManager(this.mLayoutManager);
        this.mRecyclerView.setAdapter(new VideoRecyclerViewAdapter(this.mVideoPlayerManager, getActivity(), this.mList));
        this.mRecyclerView.addOnScrollListener(new a());
        LinearLayoutManager linearLayoutManager2 = this.mLayoutManager;
        RecyclerView recyclerView = this.mRecyclerView;
        C5.b bVar = new C5.b();
        bVar.f1660a = linearLayoutManager2;
        bVar.b = recyclerView;
        this.mItemsPositionGetter = bVar;
        new PagerSnapHelper().attachToRecyclerView(this.mRecyclerView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$1(View view) {
        LogU.i(this.TAG, "onClick BackButton");
        onBackEvent(6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$onResume$0() {
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        ((A5.c) this.mVideoVisibilityCalculator).g(this.mItemsPositionGetter, this.mLayoutManager.findFirstVisibleItemPosition(), this.mLayoutManager.findLastVisibleItemPosition());
        if (C0628t2.f402f.d && (viewHolderFindViewHolderForAdapterPosition = this.mRecyclerView.findViewHolderForAdapterPosition(0)) != null && isAdded()) {
            viewHolderFindViewHolderForAdapterPosition.itemView.sendAccessibilityEvent(128);
        }
    }

    @JacocoForceIgnore
    public void fillList(List<W1.b> list) {
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @JacocoForceIgnore
    /* JADX INFO: renamed from: getFragmentId */
    public int getB() {
        return PsExtractor.VIDEO_STREAM_MASK;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public int getLayoutResourceId() {
        return R.layout.e9r;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public String getLogTag() {
        return "BaseFragmentUseGuide";
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x007d  */
    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void initView(@NonNull View view) {
        super.initView(view);
        Log.d(this.TAG, "initView", new Object[0]);
        int i10 = 1;
        view.setClickable(true);
        boolean z4 = C3294f.f28108n;
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.base_use_guide_container);
        this.mRecyclerView = (RecyclerView) view.findViewById(R.id.clone_guide_recyclerView);
        ImageView imageView = (ImageView) view.findViewById(R.id.clone_guide_back);
        this.mBackButton = imageView;
        imageView.setRotation(z4 ? 0.0f : 90.0f);
        this.mBackButton.setImageResource(R.drawable.ic_description_back);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.mBackButton.getLayoutParams();
        if (z4) {
            boolean z7 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            if (C3593b.T()) {
                linearLayout.setOrientation(0);
                layoutParams.gravity = 48;
                layoutParams.topMargin = getResources().getDimensionPixelOffset(R.dimen.bm2);
                layoutParams.setMarginStart(getResources().getDimensionPixelOffset(R.dimen.bm1));
            } else {
                linearLayout.setOrientation(1);
                layoutParams.gravity = GravityCompat.END;
                layoutParams.setMarginEnd(getResources().getDimensionPixelOffset(R.dimen.bm2));
                layoutParams.topMargin = getResources().getDimensionPixelOffset(R.dimen.bm1);
            }
        }
        this.mBackButton.setOnClickListener(new R1.a(this, i10));
        initAdapter();
    }

    @Override // V3.Y
    @JacocoForceIgnore
    public boolean onBackEvent(int i10) {
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        Log.d(this.TAG, "onDestroy", new Object[0]);
        C3485a c3485a = (C3485a) this.mVideoPlayerManager;
        u5.b bVar = c3485a.f29090a;
        u5.d dVar = bVar.b;
        C0671c2.g("b", ">> terminate lock");
        bVar.f28740c.interrupt();
        try {
            try {
                dVar.a();
                bVar.f28739a.clear();
                dVar.b.signal();
            } catch (InterruptedException unused) {
                C0671c2.g("b", "Interrupted when try to terminate.");
                if (dVar.f28760a.isHeldByCurrentThread()) {
                }
            }
            c3485a.f29091c = null;
        } finally {
            if (dVar.f28760a.isHeldByCurrentThread()) {
                dVar.b();
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        Log.d(this.TAG, "onPause", new Object[0]);
    }

    @Override // com.android.camera.fragment.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        Log.d(this.TAG, "onResume", new Object[0]);
        if (this.mList.isEmpty()) {
            return;
        }
        this.mRecyclerView.post(new O1(this, 17));
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        C3485a c3485a = (C3485a) this.mVideoPlayerManager;
        VideoPlayerView videoPlayerView = c3485a.f29091c;
        if (videoPlayerView == null || c3485a.d == null || videoPlayerView.getAssetFileDescriptorDataSource() == null) {
            return;
        }
        C3093i c3093i = c3485a.d;
        VideoPlayerView videoPlayerView2 = c3485a.f29091c;
        c3485a.f(c3093i, videoPlayerView2, videoPlayerView2.getAssetFileDescriptorDataSource());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Failed to find switch 'out' block (already processed)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.calcSwitchOut(SwitchRegionMaker.java:217)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:68)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:112)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:123)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:71)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:112)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:48)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onStop() {
        /*
            r5 = this;
            super.onStop()
            v5.b<o5.i> r5 = r5.mVideoPlayerManager
            v5.a r5 = (v5.C3485a) r5
            boolean r0 = v5.C3485a.f29089f
            java.lang.String r1 = "a"
            if (r0 == 0) goto L20
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = ">> resetMediaPlayer, mCurrentPlayerState "
            r2.<init>(r3)
            u5.c r3 = r5.e
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            A3.C0671c2.G(r1, r2)
        L20:
            u5.b r2 = r5.f29090a
            r2.c()
            if (r0 == 0) goto L3a
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "resetMediaPlayer, mCurrentPlayerState "
            r3.<init>(r4)
            u5.c r4 = r5.e
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            A3.C0671c2.G(r1, r3)
        L3a:
            r2.b()
            if (r0 == 0) goto L5c
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "resetReleaseClearCurrentPlayer, mCurrentPlayerState "
            r3.<init>(r4)
            u5.c r4 = r5.e
            r3.append(r4)
            java.lang.String r4 = ", mCurrentPlayer "
            r3.append(r4)
            com.android.camera.videoplayer.ui.VideoPlayerView r4 = r5.f29091c
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            A3.C0671c2.G(r1, r3)
        L5c:
            u5.c r3 = r5.e
            int r3 = r3.ordinal()
            switch(r3) {
                case 2: goto L7f;
                case 3: goto L7f;
                case 4: goto L7f;
                case 5: goto L7f;
                case 6: goto L7f;
                case 7: goto L7f;
                case 8: goto L7f;
                case 9: goto L7f;
                case 10: goto L7f;
                case 11: goto L93;
                case 12: goto L93;
                case 13: goto L89;
                case 14: goto L89;
                default: goto L65;
            }
        L65:
            switch(r3) {
                case 21: goto L7f;
                case 22: goto L69;
                case 23: goto L7f;
                default: goto L68;
            }
        L68:
            goto L9d
        L69:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "unhandled "
            r1.<init>(r2)
            u5.c r5 = r5.e
            r1.append(r5)
            java.lang.String r5 = r1.toString()
            r0.<init>(r5)
            throw r0
        L7f:
            x5.g r3 = new x5.g
            com.android.camera.videoplayer.ui.VideoPlayerView r4 = r5.f29091c
            r3.<init>(r4, r5)
            r2.a(r3)
        L89:
            x5.f r3 = new x5.f
            com.android.camera.videoplayer.ui.VideoPlayerView r4 = r5.f29091c
            r3.<init>(r4, r5)
            r2.a(r3)
        L93:
            x5.a r3 = new x5.a
            com.android.camera.videoplayer.ui.VideoPlayerView r4 = r5.f29091c
            r3.<init>(r4, r5)
            r2.a(r3)
        L9d:
            r2.d()
            if (r0 == 0) goto Lb5
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "<< resetMediaPlayer, mCurrentPlayerState "
            r0.<init>(r2)
            u5.c r5 = r5.e
            r0.append(r5)
            java.lang.String r5 = r0.toString()
            A3.C0671c2.G(r1, r5)
        Lb5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.camera.fragment.BaseFragmentUseGuide.onStop():void");
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public void provideRotateItem(List<View> list, int i10) {
        super.provideRotateItem(list, i10);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public void register(S3.f fVar) {
        super.register(fVar);
        registerBackStack(this);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public void unRegister(S3.f fVar) {
        super.unRegister(fVar);
        unRegisterBackStack(this);
    }
}
