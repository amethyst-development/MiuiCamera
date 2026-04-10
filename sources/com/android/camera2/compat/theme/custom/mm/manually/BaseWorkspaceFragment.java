package com.android.camera2.compat.theme.custom.mm.manually;

import A.C0628t2;
import A.C0644w3;
import A.F;
import A.G;
import A.K1;
import A.K2;
import A.O;
import A.O1;
import A.P;
import A.X;
import A.b4;
import A3.n2;
import T.a;
import V3.InterfaceC1065d0;
import V3.InterfaceC1084n;
import V3.InterfaceC1086o;
import V3.InterfaceC1094s0;
import Xb.C1111a;
import Xb.C1113c;
import Xb.I;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.MimeTypeMap;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.core.math.MathUtils;
import androidx.core.view.GravityCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import b0.T;
import com.android.camera.Camera;
import com.android.camera.R;
import com.android.camera.fragment.BaseViewPagerFragment;
import com.android.camera.fragment.dialog.BaseDialogFragment;
import com.android.camera.fragment.dialog.DetailWorkSpaceDialogFragment;
import com.android.camera.litegallery.GalleryContainerManager;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import com.android.camera.provider.CameraFileProvider;
import com.android.camera.ui.EdgeSpringBackLayout;
import com.android.camera2.compat.theme.MiThemeCompat;
import com.android.camera2.compat.theme.custom.mm.manually.BaseUserWorkspace;
import com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceItem;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.xiaomi.camera.rx.CameraSchedulers;
import com.xiaomi.mimoji.common.widget.baseview.BaseLinearLayoutManager;
import f0.u0;
import g0.C2619b;
import hf.C2712j;
import i2.InterfaceC2750f;
import io.reactivex.Single;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import j6.C2802g;
import j6.EnumC2798c;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import miuix.appcompat.app.AlertDialog;
import s0.C3290b;
import s0.C3294f;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseWorkspaceFragment<I extends BaseWorkspaceItem, W extends BaseUserWorkspace<I>> extends BaseViewPagerFragment implements View.OnClickListener, InterfaceC2750f {
    private static final int DURATION_FIRST_USE_BUBLLE_DISPLAY = 3000;
    private static int MESSAGE_TIMEOUT_SHOW = 1;
    private static final String TAG = "StyleWorkspace";
    protected ImageView mBtActionArrow;
    private Charset mCharset;
    private Disposable mCheckDisposable;
    private Context mContext;
    private TextView mCountTip;
    private I mDefaultItem;
    private BaseDialogFragment mDetailDialog;
    protected AlertDialog mDialog;
    private boolean mDirectlyShowFileExplorer;
    private EditText mEditText;
    protected BaseWorkspaceFragment<I, W>.WorkspaceItemPadding mEffectItemPadding;
    private Handler mHandler = new Handler(Looper.getMainLooper()) { // from class: com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceFragment.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            if (message.what == BaseWorkspaceFragment.MESSAGE_TIMEOUT_SHOW && BaseWorkspaceFragment.this.mStyleWorkspace.isEmpty()) {
                BaseWorkspaceFragment.this.mSpringBackLayout.setVisibility(8);
                BaseWorkspaceFragment.this.mLlProgress.setVisibility(0);
            }
        }
    };
    private int mHashCode;
    protected boolean mIsRTL;
    private boolean mIsSameItem;
    private List<I> mItemList;
    private boolean mJumpToFileExplorer;
    private BaseLinearLayoutManager mLayoutManager;
    private LinearLayout mLlProgress;
    private Disposable mLoadDisposable;
    protected View mRootView;
    private View mRvParent;
    private int mSelectIndex;
    protected EdgeSpringBackLayout mSpringBackLayout;
    private BaseWorkspaceAdapter<I> mStyleAdapter;
    private RecyclerView mStyleRecyclerView;
    protected W mStyleWorkspace;
    private boolean mTouchCancle;
    private TextView mUpdatingTv;
    private RelativeLayout popContainer;
    private LinearLayout popParent;

    /* JADX INFO: renamed from: com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceFragment$11, reason: invalid class name */
    public class AnonymousClass11 implements BaseDialogFragment.a {
        final /* synthetic */ int val$finalIndex;
        final /* synthetic */ BaseWorkspaceItem val$selectedItem;

        /* JADX DEBUG: Incorrect args count in method signature: ()V */
        public AnonymousClass11(BaseWorkspaceItem baseWorkspaceItem, int i10) {
            this.val$selectedItem = baseWorkspaceItem;
            this.val$finalIndex = i10;
        }

        @Override // com.android.camera.fragment.dialog.BaseDialogFragment.a
        public void onDismiss() {
            this.val$selectedItem.setShowMenu(false);
            if (BaseWorkspaceFragment.this.mStyleAdapter != null) {
                BaseWorkspaceFragment.this.mStyleAdapter.notifyItemChanged(this.val$finalIndex);
            }
            if (C3290b.W() && GalleryContainerManager.d().f15487a.size() == 0) {
                InterfaceC1065d0.impl().ifPresent(new f());
            }
            InterfaceC1086o.impl().ifPresent(new g());
            InterfaceC1084n.impl().ifPresent(new h());
            if (BaseWorkspaceFragment.this.isVerType()) {
                return;
            }
            a4.d.impl().ifPresent(new G(27));
        }
    }

    public static class ItemPadding extends RecyclerView.ItemDecoration {
        protected boolean mIsRTL;
        protected Paint mPaint = new Paint();

        public ItemPadding(Context context, boolean z4) {
            this.mIsRTL = I.b(context);
            this.mPaint.setColor(context.getColor(z4 ? R.color.style_dialog_line : R.color.white_alpha_20));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public void onDraw(@NonNull Canvas canvas, @NonNull RecyclerView recyclerView, @NonNull RecyclerView.State state) {
            super.onDraw(canvas, recyclerView, state);
            GridLayoutManager gridLayoutManager = (GridLayoutManager) recyclerView.getLayoutManager();
            int spanCount = gridLayoutManager.getSpanCount();
            int childCount = recyclerView.getChildCount();
            int i10 = 0;
            int i11 = 0;
            for (int i12 = 0; i12 < childCount; i12++) {
                int spanSize = gridLayoutManager.getSpanSizeLookup().getSpanSize(i12);
                i10 += spanSize;
                View childAt = recyclerView.getChildAt(i12);
                if (this.mIsRTL) {
                    canvas.drawRect(childAt.getRight(), ((childAt.getHeight() - C3294f.b(12.0f)) / 2) + childAt.getTop(), childAt.getRight() + ((i10 - spanSize) % spanCount == 0 ? 0 : C3294f.b(0.5f)), childAt.getBottom() - ((childAt.getHeight() - C3294f.b(12.0f)) / 2), this.mPaint);
                } else {
                    canvas.drawRect(childAt.getRight(), ((childAt.getHeight() - C3294f.b(12.0f)) / 2) + childAt.getTop(), childAt.getRight() + (i10 % spanCount == 0 ? 0 : C3294f.b(0.5f)), childAt.getBottom() - ((childAt.getHeight() - C3294f.b(12.0f)) / 2), this.mPaint);
                }
                if (spanSize == spanCount && i11 != 0) {
                    canvas.drawRect(C3294f.b(0.5f) + childAt.getLeft(), C3294f.b(0.5f) + childAt.getTop(), childAt.getRight() - C3294f.b(0.5f), childAt.getTop(), this.mPaint);
                } else if ((i10 - spanSize) % spanCount == 0 && i11 != 0) {
                    canvas.drawRect(childAt.getLeft() + (this.mIsRTL ? 0 : C3294f.b(0.5f)), C3294f.b(0.5f) + childAt.getTop(), childAt.getRight() - (this.mIsRTL ? C3294f.b(0.5f) : 0), childAt.getTop(), this.mPaint);
                } else if (i10 % spanCount == 0) {
                    if (i11 > 0) {
                        canvas.drawRect(childAt.getLeft() + (this.mIsRTL ? C3294f.b(0.5f) : 0), C3294f.b(0.5f) + childAt.getTop(), childAt.getRight() - (this.mIsRTL ? 0 : C3294f.b(0.5f)), childAt.getTop(), this.mPaint);
                    }
                    i11++;
                } else if (i11 > 0) {
                    canvas.drawRect(childAt.getLeft(), C3294f.b(0.5f) + childAt.getTop(), childAt.getRight(), childAt.getTop(), this.mPaint);
                }
            }
        }
    }

    public class OnItemTouchListener implements RecyclerView.OnItemTouchListener {
        float mDownX = 0.0f;
        float mDownY = 0.0f;

        public OnItemTouchListener() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
        public boolean onInterceptTouchEvent(@NonNull RecyclerView recyclerView, @NonNull MotionEvent motionEvent) {
            if (BaseWorkspaceFragment.this.mTouchCancle) {
                BaseWorkspaceFragment.this.mTouchCancle = false;
                return true;
            }
            int action = motionEvent.getAction();
            if (action == 0) {
                if (BaseWorkspaceFragment.this.isVerType()) {
                    InterfaceC1094s0.impl().ifPresent(new i());
                    this.mDownY = motionEvent.getY();
                    return false;
                }
                InterfaceC1094s0.impl().ifPresent(new j());
                this.mDownX = motionEvent.getX();
                return false;
            }
            if (action != 2) {
                if (BaseWorkspaceFragment.this.isVerType()) {
                    InterfaceC1094s0.impl().ifPresent(new o());
                    return false;
                }
                InterfaceC1094s0.impl().ifPresent(new p());
                return false;
            }
            if (BaseWorkspaceFragment.this.isVerType()) {
                if (recyclerView.canScrollVertically(motionEvent.getY() - this.mDownY > 0.0f ? -1 : 1)) {
                    InterfaceC1094s0.impl().ifPresent(new k());
                } else {
                    InterfaceC1094s0.impl().ifPresent(new l());
                }
                this.mDownY = motionEvent.getY();
                return false;
            }
            if (recyclerView.canScrollHorizontally(motionEvent.getX() - this.mDownX > 0.0f ? -1 : 1)) {
                InterfaceC1094s0.impl().ifPresent(new m(0));
            } else {
                InterfaceC1094s0.impl().ifPresent(new n(0));
            }
            this.mDownX = motionEvent.getX();
            return false;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
        public void onRequestDisallowInterceptTouchEvent(boolean z4) {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
        public void onTouchEvent(@NonNull RecyclerView recyclerView, @NonNull MotionEvent motionEvent) {
        }
    }

    public class WorkspaceItemPadding extends RecyclerView.ItemDecoration {
        protected boolean mIsRTL;
        protected boolean mIsVertical;
        protected int marginStart;
        public int padding;

        public WorkspaceItemPadding(Context context, boolean z4) {
            this.mIsRTL = false;
            if (context != null) {
                this.mIsRTL = I.b(context);
                this.marginStart = context.getResources().getDimensionPixelSize(R.dimen.d7y);
                this.padding = context.getResources().getDimensionPixelSize(R.dimen.d7x);
            }
            this.mIsVertical = z4;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
            int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
            int itemCount = recyclerView.getAdapter().getItemCount() - 1;
            if (this.mIsVertical) {
                if (this.mIsRTL && itemCount == childAdapterPosition) {
                    rect.set(0, this.marginStart, 0, this.padding);
                    return;
                } else {
                    rect.set(0, 0, 0, this.padding);
                    return;
                }
            }
            boolean z4 = this.mIsRTL;
            if (!(z4 && itemCount == childAdapterPosition) && (z4 || childAdapterPosition != 0)) {
                rect.set(0, 0, this.padding, 0);
            } else {
                rect.set(this.marginStart, 0, this.padding, 0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkContent(String str, final boolean z4) {
        this.mCheckDisposable = Single.just(str).observeOn(Schedulers.io()).map(new Rc.c(this, 2)).observeOn(CameraSchedulers.sMainThreadScheduler).subscribe(new Consumer() { // from class: com.android.camera2.compat.theme.custom.mm.manually.d
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) throws Exception {
                this.f17306a.lambda$checkContent$9(z4, (String) obj);
            }
        });
    }

    private void createNew(String str) {
        BaseWorkspaceItem baseWorkspaceItemCreateNew = BaseWorkspaceItem.createNew(this.mStyleWorkspace.getFolderName(), this.mStyleWorkspace.getItemClass(), this.mStyleWorkspace.getWorkspaceDir(), str, getContext(), this.mStyleWorkspace.getEnforceParameters(this.mCurrentMode), this.mCurrentMode);
        onNewItemActive(baseWorkspaceItemCreateNew, false, this.mStyleWorkspace.addUserItem(baseWorkspaceItemCreateNew));
    }

    private void deleteActiveItem() {
        dismissDialog();
        BaseWorkspaceItem activeItem = this.mStyleWorkspace.getActiveItem();
        if (activeItem == null) {
            return;
        }
        AlertDialog alertDialogB = Xb.p.b(getContext(), getString(R.string.fsa, activeItem.mDisplayName), null, getString(R.string.fqs), new O1(this, 23), null, null, getString(R.string.ffo), new Hc.a(1));
        this.mDialog = alertDialogB;
        alertDialogB.setOnDismissListener(new com.android.camera2.compat.theme.custom.mm.cinemaster.q(this, 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dismissDialog() {
        AlertDialog alertDialog = this.mDialog;
        if (alertDialog != null) {
            alertDialog.dismiss();
            this.mDialog = null;
        }
    }

    private boolean dismissLockScreen(String str) {
        Camera camera = (Camera) getActivity();
        if (camera == null || !C2802g.d()) {
            return false;
        }
        C2802g.b(camera).subscribe(new K1(camera, 1), new Qc.q(str, 5));
        return true;
    }

    public static Intent getShareMediaIntent(Context context, File file) {
        Intent intent = new Intent("android.intent.action.SEND");
        intent.putExtra("android.intent.extra.STREAM", CameraFileProvider.a(context, file));
        kotlin.jvm.internal.l.f(file, "<this>");
        intent.setType(MimeTypeMap.getSingleton().getMimeTypeFromExtension(C2712j.J(file)));
        intent.addFlags(1);
        return intent;
    }

    private void gotoFileExplorer() {
        if (this.mStyleWorkspace.getList().size() >= 50) {
            b4.e(getContext(), getResources().getQuantityString(R.plurals.ep4, 50, 50), false);
            return;
        }
        if (!C2802g.d()) {
            launchFileExplorer();
            return;
        }
        FragmentActivity activity = getActivity();
        if (activity == null || activity.isFinishing()) {
            return;
        }
        C2802g.b(activity).subscribe(new n2(this, 6), new b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String lambda$checkContent$8(String str) throws Exception {
        Uri uri = Cb.a.f1708a;
        return Cb.a.a(this.mContext, str) ? "" : str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$checkContent$9(boolean z4, String str) throws Exception {
        this.mCheckDisposable = null;
        if (TextUtils.isEmpty(str)) {
            b4.c(getContext(), R.string.fed, false);
            return;
        }
        if (!z4) {
            createNew(str);
            return;
        }
        tractStat("attr_rename_success", this.mStyleWorkspace.getFolderName());
        BaseWorkspaceItem activeItem = this.mStyleWorkspace.getActiveItem();
        if (activeItem != null) {
            activeItem.changeFolderName(this.mStyleWorkspace.getWorkspaceDir(), str);
        }
        this.mStyleAdapter.notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$deleteActiveItem$10() {
        Log.d(TAG, "showDeleteDialog onClick positive", new Object[0]);
        dismissDialog();
        hideDetailDialog();
        this.mStyleWorkspace.remove(this.mStyleWorkspace.getActiveItem());
        onNewItemActive(this.mDefaultItem, false, 0);
        tractStat("attr_delete_success", this.mStyleWorkspace.getFolderName());
        b4.c(getContext(), R.string.fuv, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$deleteActiveItem$11() {
        Log.d(TAG, "showDeleteDialog onClick negative", new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$deleteActiveItem$12(DialogInterface dialogInterface) {
        this.mDialog = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$dismissLockScreen$16(Camera camera, Boolean bool) throws Exception {
        if (bool.booleanValue() || !C2802g.d()) {
            EnumC2798c enumC2798c = EnumC2798c.f23011a;
            camera.getClass();
            Log.d(camera.f12097W0, "onDismissLockScreenSuccess: " + enumC2798c, new Object[0]);
            camera.Vi().c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$dismissLockScreen$17(String str, Throwable th2) throws Exception {
        Log.e(TAG, X.j(th2, androidx.constraintlayout.core.a.g(str)), new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$gotoFileExplorer$5(Boolean bool) throws Exception {
        if (!bool.booleanValue()) {
            Log.d(TAG, "gotoFileExplorer: dismiss lockscreen failed", new Object[0]);
        } else {
            Log.d(TAG, "gotoFileExplorer: dismiss lockscreen succeeded", new Object[0]);
            launchFileExplorer();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$gotoFileExplorer$6(Throwable th2) throws Exception {
        Log.e(TAG, X.j(th2, new StringBuilder("gotoFileExplorer: ")), new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$loadItemListAndJudgeActive$0(Object obj) throws Exception {
        this.mStyleWorkspace = (W) obj;
        onWorkspaceLoadSuccess();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$renameActiveItem$13(DialogInterface dialogInterface) {
        I.f((EditText) ((AlertDialog) dialogInterface).findViewById(R.id.dialog_input_area));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$showAdd$7(DialogInterface dialogInterface) {
        I.f((EditText) ((AlertDialog) dialogInterface).findViewById(R.id.dialog_input_area));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$showDetailLayout$14(InterfaceC1086o interfaceC1086o) {
        interfaceC1086o.q9();
        interfaceC1086o.Lg();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$showImportTipDialog$3(DialogInterface dialogInterface, int i10) {
        LogU.i(TAG, "showTipDialog onClick positive");
        AlertDialog alertDialog = this.mDialog;
        P.i("pref_camera_first_style_show_file_explorer_key", alertDialog != null && alertDialog.g());
        dismissDialog();
        gotoFileExplorer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showImportTipDialog$4(DialogInterface dialogInterface, int i10) {
        LogU.i(TAG, "showTipDialog onClick negative");
        dismissDialog();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateView$1(int i10) {
        setItemInCenter(getStartIndex() + i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateView4Pad$2(int i10) {
        setItemInCenter(getStartIndex() + i10);
    }

    private void launchFileExplorer() {
        if (isAdded()) {
            this.mJumpToFileExplorer = true;
            String[] strArr = {MimeTypeMap.getSingleton().getMimeTypeFromExtension("zip")};
            if (getActivity() != null) {
                C1111a.c(getActivity(), strArr, 35896);
            }
        }
    }

    private void loadDefaultItem(boolean z4) {
        if (!z4 && !new File(this.mStyleWorkspace.getWorkspaceDir()).exists()) {
            e0.q qVarF = Z.a.f();
            qVarF.f();
            qVarF.m(getOfficialLoadKey(), false);
            qVarF.b();
        }
        String folderName = this.mStyleWorkspace.getFolderName();
        Class itemClass = this.mStyleWorkspace.getItemClass();
        String workspaceDir = this.mStyleWorkspace.getWorkspaceDir();
        int i10 = this.mCurrentMode;
        I i11 = (I) BaseWorkspaceItem.createOrLoadDefault(folderName, itemClass, workspaceDir, "Default", z4, i10, true, this.mStyleWorkspace.getDefaultSpecifiedParameters(i10), false);
        this.mDefaultItem = i11;
        if (z4 || !i11.compareComponents(this.mCurrentMode, true)) {
            return;
        }
        this.mDefaultItem.setActiveAndSaveStatus(true);
    }

    private void loadItemListAndJudgeActive() {
        W w5 = (W) Z.a.d().a(getWorkspaceClass());
        this.mStyleWorkspace = w5;
        if (!w5.isEmpty()) {
            this.mStyleWorkspace.setFragmentHashcode(this.mHashCode);
            onWorkspaceLoadSuccess();
        } else {
            Log.d(TAG, "loadItemListAndJudgeActive   ", new Object[0]);
            this.mStyleAdapter = null;
            this.mHandler.sendEmptyMessageDelayed(MESSAGE_TIMEOUT_SHOW, 400L);
            this.mLoadDisposable = this.mStyleWorkspace.getObservable(this.mHashCode).subscribeOn(Schedulers.io()).observeOn(CameraSchedulers.sMainThreadScheduler).subscribe(new G3.d(this, 3));
        }
    }

    private void notifyItemChanged(int i10, int i11) {
        BaseWorkspaceAdapter<I> baseWorkspaceAdapter = this.mStyleAdapter;
        if (baseWorkspaceAdapter == null) {
            Log.e(TAG, "notifyItemChanged when mStyleAdapter is null", new Object[0]);
            return;
        }
        if (i10 > -1) {
            baseWorkspaceAdapter.notifyItemChanged(i10, Boolean.FALSE);
        }
        if (i11 > -1) {
            this.mStyleAdapter.notifyItemChanged(i11, Boolean.TRUE);
        }
    }

    private void onNewItemActive(I i10, boolean z4, int i11) {
        int iIndexOfItem;
        BaseWorkspaceItem activeItemByFile = this.mStyleWorkspace.getActiveItemByFile();
        if (activeItemByFile != null) {
            iIndexOfItem = this.mStyleWorkspace.indexOfItem(activeItemByFile);
            activeItemByFile.setActiveAndSaveStatus(false);
        } else {
            iIndexOfItem = -1;
        }
        I i12 = this.mDefaultItem;
        if (i10 != i12) {
            i12.setActiveAndSaveStatus(false);
        }
        i10.setActiveAndSaveStatus(true);
        if (z4) {
            int startIndex = iIndexOfItem >= 0 ? getStartIndex() + iIndexOfItem : 0;
            scrollIfNeed(i11);
            notifyItemChanged(startIndex, i11);
        } else {
            setItemInCenter(i11);
        }
        onPrepareDataChange(i10);
        C2619b c2619bJ = Z.a.j();
        c2619bJ.f();
        i10.restoreValuesFromParameters(this.mCurrentMode, c2619bJ, false);
        String officialStatName = i10.mIsOfficial ? this.mStyleWorkspace.getOfficialStatName(getContext(), i10.mDisplayName, i10.mCreateTime) : i10.mItemId.equals("Default") ? "Default" : "custom";
        c2619bJ.o(this.mStyleWorkspace.getItemCount(), getWorkspaceTotalCountKey());
        c2619bJ.q(getWorkspaceUsedKey(), officialStatName);
        c2619bJ.b();
        onDataChanged();
    }

    private void onPositionSelected(View view, int i10, boolean z4) {
        int itemViewType = this.mStyleAdapter.getItemViewType(i10);
        Log.i(TAG, C0644w3.i("onClick: ItemViewType is ", itemViewType), new Object[0]);
        switch (itemViewType) {
            case 170:
                hideDetailDialog();
                tractStat("attr_null", this.mStyleWorkspace.getFolderName());
                onNewItemActive(this.mDefaultItem, true, 0);
                break;
            case 171:
                hideDetailDialog();
                if (!dismissLockScreen("onWorkspace add item: ")) {
                    tractStat("attr_add_styles", this.mStyleWorkspace.getFolderName());
                    showAdd();
                    break;
                }
                break;
            case 173:
                hideDetailDialog();
                tractStat("attr_import", this.mStyleWorkspace.getFolderName());
                showImportTipDialog();
                break;
            case 174:
                int startIndex = i10 - getStartIndex();
                BaseWorkspaceItem baseWorkspaceItem = (BaseWorkspaceItem) this.mStyleWorkspace.getList().get(startIndex);
                if (!baseWorkspaceItem.isActive()) {
                    AlertDialog.a firstUseDialog = getFirstUseDialog(startIndex, view, i10);
                    if (firstUseDialog == null) {
                        loadUserItem(startIndex, view, i10);
                    } else {
                        this.mDialog = firstUseDialog.L();
                    }
                } else if (z4) {
                    if (!baseWorkspaceItem.isShowMenu()) {
                        showDetailLayout();
                    } else {
                        hideDetailDialog();
                    }
                }
                break;
        }
    }

    private void onWorkspaceLoadSuccess() {
        boolean z4;
        boolean z7;
        if (isAdded()) {
            Log.d(TAG, "onWorkspaceLoadSuccess   ", new Object[0]);
            if (this.mHandler.hasMessages(MESSAGE_TIMEOUT_SHOW)) {
                this.mHandler.removeMessages(MESSAGE_TIMEOUT_SHOW);
            }
            this.mLlProgress.setVisibility(8);
            this.mSpringBackLayout.setVisibility(0);
            hideDetailDialog();
            this.mDirectlyShowFileExplorer = Z.a.f().g("pref_camera_first_style_show_file_explorer_key", false);
            BaseWorkspaceItem baseWorkspaceItem = null;
            this.mLoadDisposable = null;
            if (this.mStyleAdapter == null) {
                this.mStyleRecyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceFragment.2
                    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                    public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int i10) {
                        super.onScrollStateChanged(recyclerView, i10);
                        BaseWorkspaceFragment.this.hideDetailDialog();
                    }

                    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                    public void onScrolled(@NonNull RecyclerView recyclerView, int i10, int i11) {
                    }
                });
                BaseWorkspaceAdapter<I> baseWorkspaceAdapterCreateAdapter = createAdapter(getActivity(), this.mCurrentMode, this.mStyleWorkspace.getList(), this);
                this.mStyleAdapter = baseWorkspaceAdapterCreateAdapter;
                baseWorkspaceAdapterCreateAdapter.updateDisplayStatus(C3290b.N(), C3290b.P(), C3290b.U());
                this.mStyleRecyclerView.setAdapter(this.mStyleAdapter);
                initViewBackground();
            }
            BaseWorkspaceItem activeItem = this.mStyleWorkspace.getActiveItem();
            if (activeItem == null) {
                activeItem = this.mStyleWorkspace.getActiveItemByFile();
            }
            boolean z10 = true;
            if (activeItem == null || !activeItem.fileExists()) {
                C2619b c2619bJ = Z.a.j();
                c2619bJ.f();
                c2619bJ.q(getWorkspaceUsedKey(), "");
                c2619bJ.b();
                z4 = false;
            } else {
                String strL = Z.a.j().l(getWorkspaceUsedKey(), "");
                if (!activeItem.compareComponents(this.mCurrentMode, false) || TextUtils.isEmpty(strL)) {
                    activeItem.setActiveWithoutSaveStatus(false);
                    z7 = false;
                } else {
                    baseWorkspaceItem = activeItem;
                    z7 = true;
                }
                boolean z11 = z7;
                activeItem = baseWorkspaceItem;
                z4 = z11;
            }
            String targetOfficialIndex = getTargetOfficialIndex();
            if (!TextUtils.isEmpty(targetOfficialIndex)) {
                if (activeItem != null) {
                    activeItem.setActiveAndSaveStatus(false);
                }
                BaseWorkspaceItem officialItem = this.mStyleWorkspace.getOfficialItem(targetOfficialIndex, getResources().getString(R.string.fsi));
                if (officialItem == null) {
                    officialItem = this.mStyleWorkspace.createOfficialItem(Integer.valueOf(targetOfficialIndex).intValue(), getContext(), this.mCurrentMode);
                    this.mStyleWorkspace.getList().add(0, officialItem);
                }
                activeItem = officialItem;
                z4 = true;
            }
            String[] targetOfficialParameters = getTargetOfficialParameters();
            if (targetOfficialParameters != null) {
                String str = Z.a.i().f21943j;
                String[] folderNameInfo = BaseWorkspaceItem.getFolderNameInfo(str);
                String str2 = folderNameInfo[1];
                String strSubstring = str.substring(folderNameInfo[2].length() + folderNameInfo[1].length() + folderNameInfo[0].length() + 3);
                int iIntValue = Integer.valueOf(folderNameInfo[2]).intValue();
                if (iIntValue < 1000) {
                    throw new RuntimeException("index error");
                }
                BaseWorkspaceItem officialItem2 = this.mStyleWorkspace.getOfficialItem(iIntValue + "");
                if (officialItem2 == null) {
                    officialItem2 = this.mStyleWorkspace.createOfficialItemFormParameters(iIntValue, strSubstring, getContext(), this.mCurrentMode, targetOfficialParameters);
                    this.mStyleWorkspace.getList().add(0, officialItem2);
                }
                activeItem = officialItem2;
            } else {
                z10 = z4;
            }
            loadDefaultItem(z10);
            this.mStyleAdapter.setDefaultItem(this.mDefaultItem);
            if (this.mJumpToFileExplorer) {
                this.mJumpToFileExplorer = false;
                return;
            }
            if (activeItem == null) {
                this.mStyleAdapter.notifyDataSetChanged();
                return;
            }
            int iIndexOfItem = this.mStyleWorkspace.indexOfItem(activeItem);
            if (iIndexOfItem >= 0) {
                int startIndex = getStartIndex() + iIndexOfItem;
                if (activeItem.isActive()) {
                    setItemInCenter(startIndex);
                } else {
                    onNewItemActive(activeItem, false, startIndex);
                }
            }
        }
    }

    private void renameActiveItem() {
        dismissDialog();
        Disposable disposable = this.mCheckDisposable;
        if (disposable == null || disposable.isDisposed()) {
            BaseWorkspaceItem activeItem = this.mStyleWorkspace.getActiveItem();
            if (activeItem == null) {
                Log.d(TAG, "renameActiveItem fail cause selectedItem is null", new Object[0]);
                return;
            }
            View viewInitAddOrRenameRecyclerView = initAddOrRenameRecyclerView(activeItem);
            this.mCountTip = (TextView) viewInitAddOrRenameRecyclerView.findViewById(R.id.count_tip);
            EditText editText = (EditText) viewInitAddOrRenameRecyclerView.findViewById(R.id.dialog_input_area);
            this.mEditText = editText;
            editText.setHint(activeItem.mDisplayName);
            this.mEditText.setText(activeItem.mDisplayName);
            this.mEditText.selectAll();
            updateEditState(activeItem.mDisplayName);
            InputFilter inputFilter = new InputFilter() { // from class: com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceFragment.7
                String regEx = "[/\\:*?<>|\"\n\t]";
                final Pattern pattern = Pattern.compile("[/\\:*?<>|\"\n\t]");

                @Override // android.text.InputFilter
                public CharSequence filter(CharSequence charSequence, int i10, int i11, Spanned spanned, int i12, int i13) {
                    if (!this.pattern.matcher(charSequence).find()) {
                        return null;
                    }
                    Log.w(BaseWorkspaceFragment.TAG, "filter: Illegal input", new Object[0]);
                    return "";
                }
            };
            TextWatcher textWatcher = new TextWatcher() { // from class: com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceFragment.8
                @Override // android.text.TextWatcher
                public void afterTextChanged(Editable editable) {
                    if (BaseWorkspaceFragment.this.isAdded()) {
                        BaseWorkspaceFragment.this.updateEditState(editable.toString());
                    }
                }

                @Override // android.text.TextWatcher
                public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
                }

                @Override // android.text.TextWatcher
                public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
                }
            };
            this.mEditText.setFilters(new InputFilter[]{inputFilter, new K2(getResources().getInteger(R.integer.e4n))});
            this.mEditText.addTextChangedListener(textWatcher);
            AlertDialog.a aVar = new AlertDialog.a(getActivity());
            aVar.h();
            aVar.K(viewInitAddOrRenameRecyclerView);
            aVar.s(R.string.ffo, null);
            aVar.B(R.string.fuk, new DialogInterface.OnClickListener() { // from class: com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceFragment.9
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i10) {
                    String strTrim = BaseWorkspaceFragment.this.mEditText.getText().toString().trim();
                    if (TextUtils.isEmpty(strTrim)) {
                        return;
                    }
                    BaseWorkspaceFragment.this.checkContent(strTrim, true);
                }
            });
            hideDetailDialog();
            aVar.x(new DialogInterface.OnDismissListener() { // from class: com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceFragment.10
                @Override // android.content.DialogInterface.OnDismissListener
                public void onDismiss(DialogInterface dialogInterface) {
                    BaseWorkspaceFragment baseWorkspaceFragment = BaseWorkspaceFragment.this;
                    baseWorkspaceFragment.mDialog = null;
                    baseWorkspaceFragment.mCountTip = null;
                }
            });
            aVar.A(new a());
            aVar.a();
            this.mDialog = aVar.L();
        }
    }

    private void scrollIfNeed(int i10) {
        int width;
        if (isVerType()) {
            if (i10 != this.mLayoutManager.findFirstVisibleItemPosition() && i10 != this.mLayoutManager.findFirstCompletelyVisibleItemPosition()) {
                if (i10 == this.mLayoutManager.findLastVisibleItemPosition() || i10 == this.mLayoutManager.findLastCompletelyVisibleItemPosition()) {
                    this.mLayoutManager.scrollToPosition(Math.min(i10 + 1, this.mStyleAdapter.getItemCount() - 1));
                    return;
                }
                return;
            }
            int height = this.mEffectItemPadding.padding;
            View viewFindViewByPosition = this.mLayoutManager.findViewByPosition(i10);
            if (i10 > 0 && viewFindViewByPosition != null) {
                height = (this.mEffectItemPadding.padding * 2) + viewFindViewByPosition.getHeight();
            }
            this.mLayoutManager.scrollToPositionWithOffset(Math.max(0, i10), height);
            return;
        }
        if (i10 != this.mLayoutManager.findFirstVisibleItemPosition() && i10 != this.mLayoutManager.findFirstCompletelyVisibleItemPosition()) {
            if (i10 == this.mLayoutManager.findLastVisibleItemPosition() || i10 == this.mLayoutManager.findLastCompletelyVisibleItemPosition()) {
                this.mLayoutManager.scrollToPosition(Math.min(i10 + 1, this.mStyleAdapter.getItemCount() - 1));
                return;
            }
            return;
        }
        View viewFindViewByPosition2 = this.mLayoutManager.findViewByPosition(i10);
        if (i10 <= 0 || viewFindViewByPosition2 == null) {
            width = 0;
        } else {
            width = viewFindViewByPosition2.getWidth() + this.mEffectItemPadding.padding;
        }
        this.mLayoutManager.scrollToPositionWithOffset(Math.max(0, i10), width);
    }

    private void shareActiveItem() {
        BaseWorkspaceItem activeItem = this.mStyleWorkspace.getActiveItem();
        if (activeItem == null) {
            Log.w(TAG, "shareActiveItem： selectedItem == null", new Object[0]);
            return;
        }
        File fileZipItem = this.mStyleWorkspace.zipItem(activeItem);
        if (!fileZipItem.exists() || fileZipItem.length() <= 50) {
            return;
        }
        Intent shareMediaIntent = getShareMediaIntent(getContext(), fileZipItem);
        List<ResolveInfo> listQueryIntentActivities = getContext().getPackageManager().queryIntentActivities(shareMediaIntent, 65536);
        if (listQueryIntentActivities == null || listQueryIntentActivities.isEmpty()) {
            Log.d(TAG, "no IntentActivities", new Object[0]);
            return;
        }
        hideDetailDialog();
        Intent intentCreateChooser = Intent.createChooser(shareMediaIntent, getString(getShareStringRes()));
        if (dismissLockScreen("onWorkspace share: ")) {
            return;
        }
        try {
            this.mJumpToFileExplorer = true;
            startActivity(intentCreateChooser);
        } catch (ActivityNotFoundException e) {
            Log.e(TAG, "failed to share video shareMore ", e);
        }
    }

    private void showAdd() {
        if (this.mStyleWorkspace.getList().size() >= 50) {
            b4.e(getContext(), getResources().getQuantityString(R.plurals.ep4, 50, 50), false);
            return;
        }
        Disposable disposable = this.mCheckDisposable;
        if (disposable == null || disposable.isDisposed()) {
            BaseWorkspaceItem baseWorkspaceItemCreateFromComponents = BaseWorkspaceItem.createFromComponents(this.mStyleWorkspace.getFolderName(), this.mStyleWorkspace.getItemClass(), this.mCurrentMode);
            if (!TextUtils.isEmpty(this.mStyleWorkspace.getSameParametersItemDisplayName(baseWorkspaceItemCreateFromComponents))) {
                Log.w(TAG, "same parameters, ignore", new Object[0]);
            }
            View viewInitAddOrRenameRecyclerView = initAddOrRenameRecyclerView(baseWorkspaceItemCreateFromComponents);
            this.mCountTip = (TextView) viewInitAddOrRenameRecyclerView.findViewById(R.id.count_tip);
            updateEditState("");
            this.mEditText = (EditText) viewInitAddOrRenameRecyclerView.findViewById(R.id.dialog_input_area);
            String str = getPrefixCreateName() + new SimpleDateFormat("MMdd", Locale.ENGLISH).format(new Date(System.currentTimeMillis()));
            int todayItemCount = this.mStyleWorkspace.getTodayItemCount(str);
            StringBuilder sbG = androidx.constraintlayout.core.a.g(str);
            sbG.append(todayItemCount + 1);
            this.mEditText.setHint(sbG.toString());
            InputFilter inputFilter = new InputFilter() { // from class: com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceFragment.3
                String regEx = "[/\\:*?<>|\"\n\t]";
                final Pattern pattern = Pattern.compile("[/\\:*?<>|\"\n\t]");

                @Override // android.text.InputFilter
                public CharSequence filter(CharSequence charSequence, int i10, int i11, Spanned spanned, int i12, int i13) {
                    if (!this.pattern.matcher(charSequence).find()) {
                        return null;
                    }
                    Log.w(BaseWorkspaceFragment.TAG, "filter: Illegal input", new Object[0]);
                    return "";
                }
            };
            TextWatcher textWatcher = new TextWatcher() { // from class: com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceFragment.4
                @Override // android.text.TextWatcher
                public void afterTextChanged(Editable editable) {
                    if (BaseWorkspaceFragment.this.isAdded()) {
                        BaseWorkspaceFragment.this.updateEditState(editable.toString());
                    }
                }

                @Override // android.text.TextWatcher
                public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
                }

                @Override // android.text.TextWatcher
                public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
                }
            };
            this.mEditText.setFilters(new InputFilter[]{inputFilter, new K2(getResources().getInteger(R.integer.e4n))});
            this.mEditText.addTextChangedListener(textWatcher);
            AlertDialog.a aVar = new AlertDialog.a(getActivity());
            aVar.h();
            aVar.K(viewInitAddOrRenameRecyclerView);
            aVar.s(R.string.ffo, null);
            aVar.B(R.string.fuk, new DialogInterface.OnClickListener() { // from class: com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceFragment.5
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i10) {
                    if (Z3.a.b()) {
                        BaseWorkspaceFragment.this.dismissDialog();
                        Log.w(BaseWorkspaceFragment.TAG, "showAdd onClick positive: isDoingAction", new Object[0]);
                        return;
                    }
                    LogU.i(BaseWorkspaceFragment.TAG, "showAdd onClick positive");
                    String strTrim = BaseWorkspaceFragment.this.mEditText.getText().toString().trim();
                    if (TextUtils.isEmpty(strTrim)) {
                        strTrim = BaseWorkspaceFragment.this.mEditText.getHint().toString().trim();
                    }
                    BaseWorkspaceFragment baseWorkspaceFragment = BaseWorkspaceFragment.this;
                    baseWorkspaceFragment.tractStat("attr_add_confirm", baseWorkspaceFragment.mStyleWorkspace.getFolderName());
                    BaseWorkspaceFragment.this.checkContent(strTrim, false);
                }
            });
            aVar.x(new DialogInterface.OnDismissListener() { // from class: com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceFragment.6
                @Override // android.content.DialogInterface.OnDismissListener
                public void onDismiss(DialogInterface dialogInterface) {
                    BaseWorkspaceFragment baseWorkspaceFragment = BaseWorkspaceFragment.this;
                    baseWorkspaceFragment.mDialog = null;
                    baseWorkspaceFragment.mCountTip = null;
                }
            });
            aVar.A(new e());
            aVar.a();
            this.mDialog = aVar.L();
        }
    }

    private void showDetailLayout() {
        hideDetailDialog();
        BaseWorkspaceItem activeItem = this.mStyleWorkspace.getActiveItem();
        if (activeItem == null) {
            return;
        }
        activeItem.setShowMenu(true);
        int iIndexOfItem = this.mStyleWorkspace.indexOfItem(activeItem);
        if (iIndexOfItem >= 0) {
            iIndexOfItem += getStartIndex();
        }
        this.mStyleAdapter.notifyItemChanged(iIndexOfItem);
        Bundle bundle = new Bundle();
        bundle.putInt(WorkSpaceDetailManager.WORKSPACE_CURRENTMODE, this.mCurrentMode);
        bundle.putSerializable(WorkSpaceDetailManager.WORKSPACE_SELECTITEM, activeItem);
        BaseDialogFragment baseDialogFragment = (BaseDialogFragment) Fragment.instantiate(getContext(), MiThemeCompat.getImpl().getOperationManual().getDetailWorkSpaceDialogFragment(), bundle);
        this.mDetailDialog = baseDialogFragment;
        baseDialogFragment.setStyle(2, R.style.h5z);
        DetailWorkSpaceDialogFragment detailWorkSpaceDialogFragment = (DetailWorkSpaceDialogFragment) this.mDetailDialog;
        AnonymousClass11 anonymousClass11 = new AnonymousClass11(activeItem, iIndexOfItem);
        detailWorkSpaceDialogFragment.f14014h = this;
        detailWorkSpaceDialogFragment.setDismissCallback(anonymousClass11);
        getChildFragmentManager().beginTransaction().add(this.mDetailDialog, "DetailWorkSpaceDialogFragment").commitAllowingStateLoss();
        InterfaceC1086o.impl().ifPresent(new m(1));
        InterfaceC1084n.impl().ifPresent(new n(1));
        if (isVerType()) {
            return;
        }
        a4.d.impl().ifPresent(new F(29));
    }

    private void showImportTipDialog() {
        if (getActivity() == null) {
            return;
        }
        if (this.mDirectlyShowFileExplorer) {
            gotoFileExplorer();
            return;
        }
        AlertDialog.a aVar = new AlertDialog.a(getActivity());
        aVar.H(getImportStringRes());
        aVar.d(true);
        aVar.n(R.string.fsc);
        aVar.e(getString(R.string.gae), false);
        aVar.B(R.string.gah, new c(this, 0));
        aVar.s(R.string.gab, new X1.h(this, 1));
        this.mDialog = aVar.L();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateEditState(String str) {
        if (this.mCountTip == null) {
            return;
        }
        String strJ = Ch.j.j(str);
        if (this.mCharset == null) {
            this.mCharset = Charset.forName(K2.a());
        }
        byte[] bytes = strJ.getBytes(this.mCharset);
        int integer = getResources().getInteger(R.integer.e4n);
        this.mCountTip.setText(getString(R.string.gwt, Integer.valueOf(bytes.length), Integer.valueOf(integer)));
        if (C0628t2.f402f.d) {
            this.mCountTip.setContentDescription(getResources().getString(R.string.ewx, getResources().getQuantityString(R.plurals.eoq, bytes.length, Integer.valueOf(bytes.length)), getResources().getQuantityString(R.plurals.eor, integer, Integer.valueOf(integer))));
        }
    }

    private String updateExternalFiles(String str) {
        return str.replaceFirst("external_files", "storage/emulated/0");
    }

    @Override // com.android.camera.fragment.BaseViewPagerFragment, com.android.camera.fragment.BasePanelFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public T.a constructConfigItem() {
        a.C0102a c0102a = new a.C0102a();
        c0102a.f8491a = false;
        c0102a.b = true;
        c0102a.f8492c = false;
        c0102a.d = 0;
        return c0102a.a();
    }

    public abstract BaseWorkspaceAdapter<I> createAdapter(Activity activity, int i10, List<I> list, View.OnClickListener onClickListener);

    public abstract W createWorkspace();

    public abstract AlertDialog.a getFirstUseDialog(int i10, View view, int i11);

    public abstract Class<W> getGenericsClass();

    public String getImportFileContent(String str) {
        return Xb.t.g(new File(str));
    }

    public abstract int getImportStringRes();

    public BaseWorkspaceFragment<I, W>.WorkspaceItemPadding getItemPadding() {
        return new WorkspaceItemPadding(getContext(), C3290b.U());
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public int getLayoutResourceId() {
        return R.layout.ed0;
    }

    public abstract String getOfficialLoadKey();

    public abstract String getPrefixCreateName();

    public abstract int getShareStringRes();

    public int getStartIndex() {
        return 3;
    }

    public abstract String getTargetOfficialIndex();

    public abstract String[] getTargetOfficialParameters();

    public abstract int getWorkSpaceType();

    public abstract Class<W> getWorkspaceClass();

    public abstract String getWorkspaceTotalCountKey();

    public abstract String getWorkspaceUsedKey();

    public boolean hideDetailDialog() {
        BaseDialogFragment baseDialogFragment = this.mDetailDialog;
        if (baseDialogFragment == null || !baseDialogFragment.isVisible()) {
            return false;
        }
        BaseWorkspaceItem activeItem = this.mStyleWorkspace.getActiveItem();
        if (activeItem != null) {
            activeItem.setShowMenu(false);
        }
        this.mDetailDialog.dismiss();
        return true;
    }

    public void importFileContent(Uri uri) {
        try {
            String strUpdateExternalFiles = updateExternalFiles(new File(uri.getPath()).getAbsolutePath());
            String importFileContent = getImportFileContent(strUpdateExternalFiles);
            String[] folderNameInfo = BaseWorkspaceItem.getFolderNameInfo(importFileContent);
            if (folderNameInfo != null && folderNameInfo[0].equals(this.mStyleWorkspace.getFolderName())) {
                if (new File(strUpdateExternalFiles).length() > 5120) {
                    Log.d(TAG, "import fail: size", new Object[0]);
                    tractStat("attr_import_fail", this.mStyleWorkspace.getFolderName());
                    b4.c(getContext(), R.string.fsd, false);
                    return;
                }
                String sameIdItemDisplayName = this.mStyleWorkspace.getSameIdItemDisplayName(importFileContent);
                if (!TextUtils.isEmpty(sameIdItemDisplayName)) {
                    Log.d(TAG, "import fail: sameItem", new Object[0]);
                    tractStat("attr_import_fail", this.mStyleWorkspace.getFolderName());
                    b4.e(getContext(), getResources().getString(R.string.fs_, sameIdItemDisplayName), false);
                    return;
                }
                String str = this.mStyleWorkspace.getWorkspaceDir() + File.separator + importFileContent;
                File file = new File(str);
                if (!file.exists()) {
                    file.mkdirs();
                }
                C1113c.n(getContext(), uri, str);
                BaseWorkspaceItem baseWorkspaceItemRestoreByParseFolder = BaseWorkspaceItem.restoreByParseFolder(this.mCurrentMode, this.mStyleWorkspace.getFolderName(), this.mStyleWorkspace.getItemClass(), str);
                if (baseWorkspaceItemRestoreByParseFolder == null) {
                    tractStat("attr_import_fail", this.mStyleWorkspace.getFolderName());
                    b4.c(getContext(), R.string.fsd, false);
                    return;
                }
                if (!TextUtils.isEmpty(this.mStyleWorkspace.getSameParametersItemDisplayName(baseWorkspaceItemRestoreByParseFolder))) {
                    Log.w(TAG, "same parameters, ignore", new Object[0]);
                }
                if (baseWorkspaceItemRestoreByParseFolder.mVersion <= this.mStyleWorkspace.getVersion()) {
                    baseWorkspaceItemRestoreByParseFolder.setActiveAndSaveStatus(false);
                    int iAddUserItem = this.mStyleWorkspace.addUserItem(baseWorkspaceItemRestoreByParseFolder);
                    tractStat("attr_import_success", this.mStyleWorkspace.getFolderName());
                    onNewItemActive(baseWorkspaceItemRestoreByParseFolder, false, iAddUserItem);
                    return;
                }
                Log.d(TAG, "import fail: version", new Object[0]);
                tractStat("attr_import_fail", this.mStyleWorkspace.getFolderName());
                b4.c(getContext(), R.string.fsd, false);
                baseWorkspaceItemRestoreByParseFolder.removeSelf();
                return;
            }
            Log.d(TAG, "import fail: idInfo", new Object[0]);
            tractStat("attr_import_fail", this.mStyleWorkspace.getFolderName());
            b4.c(getContext(), R.string.fsd, false);
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e2) {
            throw new RuntimeException(e2);
        }
    }

    public abstract View initAddOrRenameRecyclerView(I i10);

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public void initView(@NonNull View view) {
        super.initView(view);
        Context context = getContext();
        this.mContext = context;
        this.mIsRTL = I.b(context);
        this.mHashCode = hashCode();
        ImageView imageView = (ImageView) view.findViewById(R.id.bt_ugc_action_arrow);
        this.mBtActionArrow = imageView;
        imageView.setOnClickListener(this);
        M.i.j(0.98f, this.mBtActionArrow);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.style_workspace_list);
        this.mStyleRecyclerView = recyclerView;
        recyclerView.addOnItemTouchListener(new OnItemTouchListener());
        this.mStyleRecyclerView.setFocusable(false);
        EdgeSpringBackLayout edgeSpringBackLayout = (EdgeSpringBackLayout) view.findViewById(R.id.rv_springbacklayout);
        this.mSpringBackLayout = edgeSpringBackLayout;
        edgeSpringBackLayout.setEdgeFlags(this.mIsRTL ? 4 : 1);
        this.mRvParent = view.findViewById(R.id.rv_parent);
        this.popParent = (LinearLayout) view.findViewById(R.id.rl_bubble_pop_parent);
        this.mLlProgress = (LinearLayout) view.findViewById(R.id.ll_updating);
        this.mUpdatingTv = (TextView) view.findViewById(R.id.ll_updating_tv);
        this.mSelectIndex = -1;
    }

    public void initViewBackground() {
        int workSpaceItemBg;
        if (this.mStyleAdapter == null) {
            return;
        }
        if (C3290b.U()) {
            workSpaceItemBg = R.drawable.bg_pad_workspace_item;
        } else if (C3290b.Q() || C3290b.P()) {
            workSpaceItemBg = R.drawable.panel_item_bg_white;
        } else if (C3290b.V()) {
            workSpaceItemBg = R.drawable.panel_item_bg;
        } else {
            int iA = C3290b.A() + C3290b.i();
            Rect rectP = C3290b.p(((u0) Z.a.i().v(u0.class)).b.e);
            workSpaceItemBg = (rectP == null || iA > C3294f.f28100f - rectP.bottom) ? MiThemeCompat.getImpl().getOperationManual().getWorkSpaceItemBg(R.drawable.panel_item_bg) : MiThemeCompat.getImpl().getOperationManual().getWorkSpaceItemBg(R.drawable.panel_item_bg_white);
        }
        this.mStyleAdapter.setItemBackgroundResource(workSpaceItemBg);
    }

    public boolean isVerType() {
        return C3290b.U();
    }

    public void loadUserItem(int i10, View view, int i11) {
        BaseWorkspaceItem baseWorkspaceItem = (BaseWorkspaceItem) this.mStyleWorkspace.getList().get(i10);
        hideDetailDialog();
        onNewItemActive(baseWorkspaceItem, true, i11);
        if (C0628t2.f402f.d) {
            view.setContentDescription(baseWorkspaceItem.mDisplayName + getResources().getString(R.string.eu1));
            view.sendAccessibilityEvent(8);
        }
    }

    @Override // com.android.camera.fragment.BaseFragment, com.android.camera.fragment.AbstractFragment
    public void notifyLayoutChange() {
        super.notifyLayoutChange();
        RecyclerView recyclerView = this.mStyleRecyclerView;
        if (recyclerView != null && recyclerView.getScrollState() != 0) {
            this.mTouchCancle = true;
        }
        BaseDialogFragment baseDialogFragment = this.mDetailDialog;
        if (baseDialogFragment == null || !baseDialogFragment.isVisible()) {
            return;
        }
        this.mDetailDialog.notifyLayoutChange();
    }

    @Override // com.android.camera.fragment.BasePanelFragment, V3.Y
    public boolean onBackEvent(int i10) {
        if (i10 != 8 && i10 != 3) {
            return (i10 == 2 || i10 == 1) && hideDetailDialog();
        }
        dismissDialog();
        return false;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (isEnableClick()) {
            if (Z3.a.b()) {
                Log.w(TAG, "onClick: isDoingAction", new Object[0]);
                return;
            }
            if (this.mStyleAdapter == null) {
                Log.w(TAG, "onClick: mStyleAdapter == null", new Object[0]);
                return;
            }
            int iIntValue = ((Integer) view.getTag()).intValue();
            switch (iIntValue) {
                case 186:
                    LogU.i(TAG, "onClick menu rename ");
                    if (!dismissLockScreen("onWorkspace menu rename: ")) {
                        tractStat("attr_rename", this.mStyleWorkspace.getFolderName());
                        renameActiveItem();
                        break;
                    }
                    break;
                case 187:
                    LogU.i(TAG, "onClick menu share ");
                    tractStat("attr_share", this.mStyleWorkspace.getFolderName());
                    shareActiveItem();
                    break;
                case 188:
                    LogU.i(TAG, "onClick menu delete ");
                    tractStat("attr_delete", this.mStyleWorkspace.getFolderName());
                    deleteActiveItem();
                    break;
                case 189:
                    LogU.i(TAG, "onClick menu close ");
                    hideDetailDialog();
                    break;
                default:
                    onPositionSelected(view, iIntValue, true);
                    break;
            }
        }
    }

    @Override // V3.InterfaceC1061b0
    public /* bridge */ /* synthetic */ void onContainerAnimationEnd(int i10, int i11, boolean z4, boolean z7) {
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0037  */
    @Override // i2.InterfaceC2750f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onCustomWheelScroll(com.android.camera.data.data.c cVar, int i10, boolean z4, int i11, int i12) {
        W w5;
        int startIndex;
        if (!isEnableClick()) {
            return false;
        }
        if (Z3.a.b()) {
            Log.w(TAG, "onClick: isDoingAction", new Object[0]);
            return false;
        }
        if (this.mStyleAdapter == null || (w5 = this.mStyleWorkspace) == null) {
            Log.w(TAG, "onClick: mStyleAdapter == null", new Object[0]);
            return false;
        }
        BaseWorkspaceItem activeItem = w5.getActiveItem();
        if (activeItem == null) {
            startIndex = (this.mDefaultItem.isActive() && z4) ? getStartIndex() : 0;
        } else {
            int startIndex2 = getStartIndex() + this.mStyleWorkspace.indexOfItem(activeItem);
            int i13 = z4 ? startIndex2 + 1 : startIndex2 - 1;
            if (i13 >= getStartIndex()) {
                startIndex = i13;
            }
        }
        if (startIndex < 0) {
            return false;
        }
        onPositionSelected(null, MathUtils.clamp(startIndex, 0, this.mStyleAdapter.getItemCount() - 1), false);
        return true;
    }

    public abstract void onDataChanged();

    @Override // com.android.camera.fragment.BaseFragment
    /* JADX INFO: renamed from: onExclusionCallback */
    public void lambda$exclusiveRequest$1(boolean z4) {
        super.lambda$exclusiveRequest$1(z4);
        if (z4) {
            return;
        }
        hideDetailDialog();
    }

    @Override // com.android.camera.fragment.BasePanelFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        dismissDialog();
        Disposable disposable = this.mLoadDisposable;
        if (disposable != null) {
            disposable.dispose();
            this.mLoadDisposable = null;
            this.mLlProgress.setVisibility(8);
        }
        Disposable disposable2 = this.mCheckDisposable;
        if (disposable2 != null) {
            disposable2.dispose();
            this.mCheckDisposable = null;
        }
    }

    public abstract void onPrepareDataChange(I i10);

    @Override // com.android.camera.fragment.BaseViewPagerFragment, com.android.camera.fragment.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        Disposable disposable = this.mLoadDisposable;
        if (disposable == null || disposable.isDisposed()) {
            loadItemListAndJudgeActive();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        this.mHandler.removeCallbacksAndMessages(null);
        boolean z4 = ((Camera) getContext()).f11991m;
        if (this.mJumpToFileExplorer || !z4) {
            return;
        }
        Log.d(TAG, "onStop to resetWorkspace", new Object[0]);
        Disposable disposable = this.mLoadDisposable;
        if (disposable != null && !disposable.isDisposed()) {
            this.mLoadDisposable.isDisposed();
        }
        W w5 = this.mStyleWorkspace;
        if (w5 != null) {
            w5.reset(this.mHashCode);
        }
        RecyclerView recyclerView = this.mStyleRecyclerView;
        if (recyclerView != null) {
            recyclerView.setAdapter(null);
        }
    }

    @Override // com.android.camera.fragment.BaseViewPagerFragment, com.android.camera.fragment.BasePanelFragment, com.android.camera.fragment.BaseFragment, com.android.camera.fragment.AbstractFragment, androidx.fragment.app.Fragment
    @CallSuper
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
    }

    @Override // com.android.camera.fragment.BaseViewPagerFragment
    public void onViewCreatedAndJumpOut() {
        super.onViewCreatedAndJumpOut();
        updateArrow(false, false);
    }

    @Override // com.android.camera.fragment.BaseViewPagerFragment
    public void onViewCreatedAndVisibleToUser(boolean z4) {
        super.onViewCreatedAndVisibleToUser(z4);
        updateArrow(false, false);
    }

    @Override // i2.InterfaceC2750f
    public void refreshFragment(String str, int i10) {
        if (isAdded()) {
            if (isVerType()) {
                a4.d.impl().ifPresent(new F(29));
            }
            if (this.mStyleWorkspace == null || !IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(str)) {
                return;
            }
            boolean zB = I.b(getContext());
            this.mIsRTL = zB;
            this.mSpringBackLayout.setEdgeFlags(zB ? 4 : 1);
            BaseWorkspaceItem activeItem = this.mStyleWorkspace.getActiveItem();
            if (activeItem == null) {
                I i11 = this.mDefaultItem;
                if (i11 != null && i11.isActive() && !this.mDefaultItem.compareComponents(this.mCurrentMode, true)) {
                    this.mDefaultItem.setActiveWithoutSaveStatus(false);
                    notifyItemChanged(0, -1);
                    return;
                }
            } else if (!activeItem.compareComponents(this.mCurrentMode, false)) {
                int iIndexOfItem = this.mStyleWorkspace.indexOfItem(activeItem);
                if (iIndexOfItem >= 0) {
                    iIndexOfItem += getStartIndex();
                }
                activeItem.setActiveWithoutSaveStatus(false);
                hideDetailDialog();
                notifyItemChanged(iIndexOfItem, -1);
                return;
            }
            I i12 = this.mDefaultItem;
            if (i12 == null || i12.isActive() || this.mStyleWorkspace.getActiveItem() != null) {
                return;
            }
            BaseWorkspaceItem activeItemByFile = this.mStyleWorkspace.getActiveItemByFile();
            if (activeItemByFile == null || !activeItemByFile.fileExists()) {
                activeItemByFile = this.mDefaultItem;
            }
            if (activeItemByFile == null || !activeItemByFile.fileExists()) {
                return;
            }
            String strL = Z.a.j().l(getWorkspaceUsedKey(), "");
            if (!activeItemByFile.compareComponents(this.mCurrentMode, false) || TextUtils.isEmpty(strL)) {
                return;
            }
            int iIndexOfItem2 = this.mStyleWorkspace.indexOfItem(activeItemByFile);
            int startIndex = iIndexOfItem2 >= 0 ? getStartIndex() + iIndexOfItem2 : 0;
            activeItemByFile.setActiveAndSaveStatus(true);
            notifyItemChanged(-1, startIndex);
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment, com.android.camera.fragment.InterfaceC1480a
    public void setClickEnable(boolean z4) {
        super.setClickEnable(z4);
        Log.d(TAG, O.b("setClickEnable: ", z4), new Object[0]);
    }

    public void setItemInCenter(int i10) {
        int iWidth;
        int dimensionPixelSize;
        if (isAdded() && this.mStyleAdapter != null) {
            if (isVerType()) {
                iWidth = getResources().getDimensionPixelSize(C3294f.f28108n ? R.dimen.d6l : R.dimen.cbz) / 2;
                dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.djs) / 2;
            } else {
                iWidth = C3290b.g(7).width() / 2;
                dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.dju) / 2;
            }
            int i11 = iWidth - dimensionPixelSize;
            this.mStyleAdapter.notifyDataSetChanged();
            this.mLayoutManager.scrollToPositionWithOffset(i10, i11);
        }
    }

    @Override // i2.InterfaceC2750f
    public /* bridge */ /* synthetic */ void showOrHideExtra(com.android.camera.data.data.c cVar, @StringRes int i10, boolean z4) {
    }

    public abstract boolean supportItemMenuDetail();

    public abstract void tractStat(String str, String str2);

    @Override // i2.InterfaceC2750f
    public void updateArrow(boolean z4, boolean z7) {
        if (isAdded() && this.mBtActionArrow != null) {
            if (!z4) {
                z7 = (this.mIsRTL ? SessionDescription.SUPPORTED_SDP_VERSION : IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE).equals(((T) Z.a.a().v(T.class)).getComponentValue(this.mCurrentMode));
            }
            if (this.mBtActionArrow.getTag() == null || !this.mBtActionArrow.getTag().equals(Boolean.valueOf(z7))) {
                if (this.mIsRTL) {
                    this.mBtActionArrow.setContentDescription(z7 ? getString(R.string.es_) : getString(R.string.es9));
                } else {
                    this.mBtActionArrow.setContentDescription(z7 ? getString(R.string.es9) : getString(R.string.es_));
                }
                this.mBtActionArrow.setTag(Boolean.valueOf(z7));
                if (isVerType()) {
                    this.mBtActionArrow.setImageResource(R.drawable.ic_manually_action_arrow_pad);
                } else {
                    this.mBtActionArrow.setImageResource(MiThemeCompat.getImpl().getOperationManual().getUgceOperationRes(z7 ? R.drawable.ic_ugc_action_arrow : R.drawable.ic_manually_action_arrow));
                }
            }
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public void updateLayout4LaptopMode(View view, @Nullable Bundle bundle) {
        this.popParent.setOrientation(0);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.mRvParent.getLayoutParams();
        layoutParams.width = -2;
        layoutParams.gravity = 16;
        ((LinearLayout.LayoutParams) this.mBtActionArrow.getLayoutParams()).height = -2;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public void updateView(View view, @Nullable Bundle bundle) {
        boolean z4;
        if (C3290b.U()) {
            return;
        }
        BaseLinearLayoutManager baseLinearLayoutManager = this.mLayoutManager;
        if (baseLinearLayoutManager == null || baseLinearLayoutManager.getOrientation() != 0) {
            BaseLinearLayoutManager baseLinearLayoutManager2 = new BaseLinearLayoutManager(getContext());
            this.mLayoutManager = baseLinearLayoutManager2;
            baseLinearLayoutManager2.setReverseLayout(false);
            this.mLayoutManager.setOrientation(0);
            this.mStyleRecyclerView.setLayoutManager(this.mLayoutManager);
            this.popParent.setOrientation(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.mLlProgress.getLayoutParams();
            layoutParams.width = -1;
            layoutParams.height = -1;
            this.mLlProgress.setLayoutParams(layoutParams);
            this.mLlProgress.setOrientation(0);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.mUpdatingTv.getLayoutParams();
            marginLayoutParams.setMarginStart(getResources().getDimensionPixelSize(R.dimen.c42));
            marginLayoutParams.topMargin = 0;
            this.mUpdatingTv.setLayoutParams(marginLayoutParams);
            z4 = true;
        } else {
            z4 = false;
        }
        BaseDialogFragment baseDialogFragment = this.mDetailDialog;
        if (baseDialogFragment != null && baseDialogFragment.isVisible()) {
            this.mDetailDialog.updateView(null, null);
        }
        BaseWorkspaceAdapter<I> baseWorkspaceAdapter = this.mStyleAdapter;
        boolean zUpdateDisplayStatus = baseWorkspaceAdapter != null ? baseWorkspaceAdapter.updateDisplayStatus(C3290b.N(), C3290b.P(), C3290b.U()) : false;
        if (z4 || zUpdateDisplayStatus) {
            initViewBackground();
            if (this.mStyleRecyclerView.getItemDecorationCount() > 0) {
                this.mStyleRecyclerView.removeItemDecoration(this.mEffectItemPadding);
            }
            BaseWorkspaceFragment<I, W>.WorkspaceItemPadding itemPadding = getItemPadding();
            this.mEffectItemPadding = itemPadding;
            this.mStyleRecyclerView.addItemDecoration(itemPadding);
            if (zUpdateDisplayStatus) {
                this.mStyleAdapter.updateDisplayChanged();
            }
            W w5 = this.mStyleWorkspace;
            if (w5 != null) {
                List list = w5.getList();
                for (int i10 = 0; i10 < list.size(); i10++) {
                    if (((BaseWorkspaceItem) list.get(i10)).isActive()) {
                        this.mStyleRecyclerView.post(new com.android.camera2.compat.theme.custom.mm.cinemaster.c(this, i10, 1));
                        return;
                    }
                }
            }
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public void updateView4Pad(View view, @Nullable Bundle bundle) {
        boolean z4;
        BaseLinearLayoutManager baseLinearLayoutManager = this.mLayoutManager;
        if (baseLinearLayoutManager == null || baseLinearLayoutManager.getOrientation() != 1) {
            this.mLayoutManager = new BaseLinearLayoutManager(getContext());
            this.mStyleRecyclerView.setPadding(getResources().getDimensionPixelSize(R.dimen.djn), 0, 0, 0);
            this.mLayoutManager.setOrientation(1);
            this.mLayoutManager.setReverseLayout(true);
            this.mStyleRecyclerView.setLayoutManager(this.mLayoutManager);
            this.popParent.setPadding(0, C3294f.f28108n ? getResources().getDimensionPixelSize(R.dimen.ccn) : getResources().getDimensionPixelSize(R.dimen.ccn), 0, 0);
            this.popParent.setOrientation(1);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.mLlProgress.getLayoutParams();
            layoutParams.height = -1;
            layoutParams.width = getResources().getDimensionPixelSize(R.dimen.dju);
            this.mLlProgress.setLayoutParams(layoutParams);
            this.mLlProgress.setOrientation(1);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.mUpdatingTv.getLayoutParams();
            marginLayoutParams.setMarginStart(0);
            marginLayoutParams.topMargin = getResources().getDimensionPixelSize(R.dimen.c42);
            this.mUpdatingTv.setLayoutParams(marginLayoutParams);
            z4 = true;
        } else {
            z4 = false;
        }
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.mBtActionArrow.getLayoutParams();
        layoutParams2.gravity = 48;
        layoutParams2.leftMargin = getResources().getDimensionPixelSize(R.dimen.djl);
        LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) this.mRvParent.getLayoutParams();
        layoutParams3.width = -2;
        FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) this.mSpringBackLayout.getLayoutParams();
        if (this.mIsRTL) {
            layoutParams4.gravity = GravityCompat.END;
            layoutParams3.gravity = 8388629;
        } else {
            layoutParams4.gravity = GravityCompat.START;
            layoutParams3.gravity = 8388627;
        }
        this.mSpringBackLayout.setEdgeFlags(1);
        BaseDialogFragment baseDialogFragment = this.mDetailDialog;
        if (baseDialogFragment != null && baseDialogFragment.isVisible()) {
            this.mDetailDialog.updateView(null, null);
        }
        BaseWorkspaceAdapter<I> baseWorkspaceAdapter = this.mStyleAdapter;
        boolean zUpdateDisplayStatus = baseWorkspaceAdapter != null ? baseWorkspaceAdapter.updateDisplayStatus(C3290b.N(), C3290b.P(), C3290b.U()) : false;
        if (z4 || zUpdateDisplayStatus) {
            initViewBackground();
            if (this.mStyleRecyclerView.getItemDecorationCount() > 0) {
                this.mStyleRecyclerView.removeItemDecoration(this.mEffectItemPadding);
            }
            BaseWorkspaceFragment<I, W>.WorkspaceItemPadding itemPadding = getItemPadding();
            this.mEffectItemPadding = itemPadding;
            this.mStyleRecyclerView.addItemDecoration(itemPadding);
            if (zUpdateDisplayStatus) {
                this.mStyleAdapter.updateDisplayChanged();
            }
            W w5 = this.mStyleWorkspace;
            if (w5 != null) {
                List list = w5.getList();
                for (int i10 = 0; i10 < list.size(); i10++) {
                    if (((BaseWorkspaceItem) list.get(i10)).isActive()) {
                        this.mStyleRecyclerView.post(new Ai.b(this, i10, 1));
                        return;
                    }
                }
            }
        }
    }
}
