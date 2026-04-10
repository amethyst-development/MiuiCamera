package miuix.appcompat.app;

import A.C0589l2;
import A.W;
import A3.H2;
import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.Insets;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.Log;
import android.util.TypedValue;
import android.view.Display;
import android.view.DisplayCutout;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CheckedTextView;
import android.widget.CursorAdapter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RadioButton;
import android.widget.SimpleCursorAdapter;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.content.ContextCompat;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import ii.C2780a;
import ii.C2781b;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import miuix.appcompat.app.AlertDialog;
import miuix.appcompat.internal.widget.DialogButtonPanel;
import miuix.appcompat.internal.widget.DialogParentPanel2;
import miuix.appcompat.internal.widget.DialogRootView;
import miuix.appcompat.internal.widget.NestedScrollViewExpander;
import miuix.core.util.SystemProperties;
import miuix.internal.widget.GroupButton;
import miuix.view.HapticCompat;
import oh.C3113a;
import th.C3397c;

/* JADX INFO: loaded from: classes6.dex */
public final class AlertController {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final p f24457A;

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public final Point f24458A0;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final s f24459B;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    public final Point f24460B0;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final TextWatcher f24461C;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    public final Point f24462C0;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public Button f24463D;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    public final Rect f24464D0;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public CharSequence f24465E;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    public Configuration f24466E0;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public Message f24467F;

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    public boolean f24468F0;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public Button f24469G;

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    public CharSequence f24470G0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public CharSequence f24471H;

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    public boolean f24472H0;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public Message f24473I;

    /* JADX INFO: renamed from: I0, reason: collision with root package name */
    public boolean f24474I0;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public Button f24475J;

    /* JADX INFO: renamed from: J0, reason: collision with root package name */
    public boolean f24476J0;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public CharSequence f24477K;

    /* JADX INFO: renamed from: K0, reason: collision with root package name */
    public AlertDialog.d f24478K0;
    public Message L;

    /* JADX INFO: renamed from: L0, reason: collision with root package name */
    public final AlertDialog.d f24479L0;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public ArrayList f24480M;

    /* JADX INFO: renamed from: M0, reason: collision with root package name */
    public boolean f24481M0;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public int f24482N;

    /* JADX INFO: renamed from: N0, reason: collision with root package name */
    public final Thread f24483N0;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public Drawable f24484O;

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    public boolean f24485O0;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public boolean f24486P;

    /* JADX INFO: renamed from: P0, reason: collision with root package name */
    public boolean f24487P0;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public int f24488Q;

    /* JADX INFO: renamed from: Q0, reason: collision with root package name */
    public boolean f24489Q0;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public int f24490R;

    /* JADX INFO: renamed from: R0, reason: collision with root package name */
    public boolean f24491R0;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public TextView f24492S;

    /* JADX INFO: renamed from: S0, reason: collision with root package name */
    public boolean f24493S0;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public TextView f24494T;

    /* JADX INFO: renamed from: T0, reason: collision with root package name */
    public final View.OnClickListener f24495T0;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public TextView f24496U;

    /* JADX INFO: renamed from: U0, reason: collision with root package name */
    public int f24497U0;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public View f24498V;

    /* JADX INFO: renamed from: V0, reason: collision with root package name */
    public boolean f24499V0;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public TextView f24500W;

    /* JADX INFO: renamed from: W0, reason: collision with root package name */
    public boolean f24501W0;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public ListAdapter f24502X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public int f24503Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final int f24504Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f24505a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final int f24506a0;
    public boolean b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final int f24507b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f24508c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final int f24509c0;
    public final AlertDialog d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final int f24510d0;
    public final Window e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final boolean f24511e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f24512f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final Handler f24513f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f24514g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final Dh.b f24515g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f24516h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public DialogRootView f24517h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f24518i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public View f24519i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f24520j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public DialogParentPanel2 f24521j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public CharSequence f24522k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public boolean f24523k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public CharSequence f24524l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final LayoutChangeListener f24525l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public CharSequence f24526m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public boolean f24527m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public ListView f24528n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public boolean f24529n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public View f24530o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public boolean f24531o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f24532p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public int f24533p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public View f24534q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public boolean f24535q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f24536r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public boolean f24537r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f24538s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public boolean f24539s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f24540t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public int f24541t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public final WindowManager f24543u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public int f24545v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public final float f24547w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public DisplayCutout f24548x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public final float f24549x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final long f24550y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public final float f24551y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public float f24553z0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f24542u = -1;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f24544v = false;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f24546w = -2;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public long f24552z = 0;

    /* JADX INFO: renamed from: miuix.appcompat.app.AlertController$10, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass10 {
        static final /* synthetic */ int[] $SwitchMap$miuix$appcompat$app$AlertController$AlertParams$ItemType;

        static {
            int[] iArr = new int[AlertParams.ItemType.values().length];
            $SwitchMap$miuix$appcompat$app$AlertController$AlertParams$ItemType = iArr;
            try {
                iArr[AlertParams.ItemType.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$miuix$appcompat$app$AlertController$AlertParams$ItemType[AlertParams.ItemType.CHOICE_SINGLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$miuix$appcompat$app$AlertController$AlertParams$ItemType[AlertParams.ItemType.CHOICE_MULTI.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: renamed from: miuix.appcompat.app.AlertController$2, reason: invalid class name */
    public class AnonymousClass2 implements AlertDialog.d {
        public AnonymousClass2() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onShowAnimComplete$0() {
            AlertController.this.d.dismiss();
        }

        @Override // miuix.appcompat.app.AlertDialog.d
        public void onShowAnimComplete() {
            Window window;
            AlertController alertController = AlertController.this;
            alertController.f24539s0 = false;
            AlertDialog.d dVar = alertController.f24478K0;
            if (dVar != null) {
                dVar.onShowAnimComplete();
            }
            AlertController alertController2 = AlertController.this;
            if (!alertController2.f24472H0 || alertController2.d == null || (window = alertController2.e) == null) {
                return;
            }
            window.getDecorView().post(new Runnable() { // from class: miuix.appcompat.app.f
                @Override // java.lang.Runnable
                public final void run() {
                    this.f24654a.lambda$onShowAnimComplete$0();
                }
            });
        }

        @Override // miuix.appcompat.app.AlertDialog.d
        public void onShowAnimStart() {
            AlertController alertController = AlertController.this;
            alertController.f24539s0 = true;
            AlertDialog.d dVar = alertController.f24478K0;
            if (dVar != null) {
                dVar.onShowAnimStart();
            }
        }
    }

    /* JADX INFO: renamed from: miuix.appcompat.app.AlertController$8, reason: invalid class name */
    class AnonymousClass8 implements View.OnApplyWindowInsetsListener {
        public AnonymousClass8() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onApplyWindowInsets$0(View view) {
            WindowInsets rootWindowInsets = view.getRootWindowInsets();
            if (rootWindowInsets != null) {
                AlertController.this.E(rootWindowInsets);
            }
        }

        @Override // android.view.View.OnApplyWindowInsetsListener
        @RequiresApi(api = 30)
        public WindowInsets onApplyWindowInsets(final View view, WindowInsets windowInsets) {
            if (AlertController.this.f24505a) {
                Log.d("AlertController", "onApplyWindowInsets insets " + windowInsets);
            }
            AlertController.this.f24497U0 = (int) (AlertController.this.f24521j0.getTranslationY() + r0.i());
            if (view != null && windowInsets != null) {
                LayoutChangeListener layoutChangeListener = AlertController.this.f24525l0;
                if (layoutChangeListener != null) {
                    layoutChangeListener.updateLayout(view);
                }
                AlertController.this.E(windowInsets);
                view.post(new Runnable() { // from class: miuix.appcompat.app.g
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f24690a.lambda$onApplyWindowInsets$0(view);
                    }
                });
            }
            return WindowInsets.CONSUMED;
        }
    }

    public static class AlertParams {
        int iconHeight;
        int iconWidth;
        ListAdapter mAdapter;
        boolean mAsyncInflatePanelEnabled;
        boolean mButtonForceVertical;
        CharSequence mCheckBoxMessage;
        boolean[] mCheckedItems;
        CharSequence mComment;
        AlertDialog.c mConfigurationChangedListener;
        final Context mContext;
        Cursor mCursor;
        View mCustomTitleView;
        boolean mDiscardImeAnimEnabled;
        boolean mEnableDialogImmersive;
        boolean mEnableEnterAnim;
        List<ButtonInfo> mExtraButtonList;
        boolean mHapticFeedbackEnabled;
        Drawable mIcon;
        final LayoutInflater mInflater;
        boolean mIsChecked;
        String mIsCheckedColumn;
        boolean mIsMultiChoice;
        boolean mIsSingleChoice;
        CharSequence[] mItems;
        InterfaceC2990a mItemsProvider;
        String mLabelColumn;
        int mLiteVersion;
        CharSequence mMessage;
        DialogInterface.OnClickListener mNegativeButtonListener;
        CharSequence mNegativeButtonText;
        DialogInterface.OnClickListener mNeutralButtonListener;
        CharSequence mNeutralButtonText;
        int mNonImmersiveDialogHeight;
        DialogInterface.OnCancelListener mOnCancelListener;
        DialogInterface.OnMultiChoiceClickListener mOnCheckboxClickListener;
        DialogInterface.OnClickListener mOnClickListener;
        AlertDialog.d mOnDialogShowAnimListener;
        DialogInterface.OnDismissListener mOnDismissListener;
        AdapterView.OnItemSelectedListener mOnItemSelectedListener;
        DialogInterface.OnKeyListener mOnKeyListener;
        OnPrepareListViewListener mOnPrepareListViewListener;
        DialogInterface.OnShowListener mOnShowListener;
        AlertDialog.e mPanelSizeChangedListener;
        DialogInterface.OnClickListener mPositiveButtonListener;
        CharSequence mPositiveButtonText;
        boolean mPreferLandscape;
        boolean mSmallIcon;
        CharSequence mTitle;
        boolean mUseForceFlipCutout;
        View mView;
        int mViewLayoutResId;
        int mIconId = 0;
        int mIconAttrId = 0;
        int mCheckedItem = -1;
        boolean mPrimaryButtonFirstEnabled = false;
        boolean mCancelable = true;

        public enum ItemType {
            DEFAULT,
            CHOICE_SINGLE,
            CHOICE_MULTI
        }

        public interface OnPrepareListViewListener {
            void onPrepareListView(ListView listView);
        }

        public AlertParams(Context context) {
            this.mContext = context;
            this.mEnableDialogImmersive = (bc.f.n() || (C2780a.f22801g && C2781b.c(context))) ? false : true;
            this.mNonImmersiveDialogHeight = -2;
            int iD = Lh.a.d();
            this.mLiteVersion = iD;
            if (iD < 0) {
                this.mLiteVersion = 0;
            }
            this.mEnableEnterAnim = true;
            this.mExtraButtonList = new ArrayList();
            this.mInflater = (LayoutInflater) context.getSystemService("layout_inflater");
        }

        private void createListView(final AlertController alertController) {
            ItemType itemType;
            int i10;
            ListAdapter listAdapter;
            final ListView listView = (ListView) this.mInflater.inflate(alertController.f24506a0, (ViewGroup) null);
            if (!this.mIsMultiChoice) {
                if (this.mIsSingleChoice) {
                    itemType = ItemType.CHOICE_SINGLE;
                    i10 = alertController.f24509c0;
                } else {
                    itemType = ItemType.DEFAULT;
                    i10 = alertController.f24510d0;
                }
                final ItemType itemType2 = itemType;
                int i11 = i10;
                if (this.mCursor != null) {
                    listAdapter = new SimpleCursorAdapter(this.mContext, i11, this.mCursor, new String[]{this.mLabelColumn}, new int[]{R.id.text1}) { // from class: miuix.appcompat.app.AlertController.AlertParams.4
                        @Override // android.widget.CursorAdapter, android.widget.Adapter
                        public View getView(int i12, View view, ViewGroup viewGroup) {
                            View view2 = super.getView(i12, view, viewGroup);
                            if (view == null) {
                                Zh.b.b(view2);
                            }
                            ItemType itemType3 = itemType2;
                            AlertParams.this.getClass();
                            AlertParams.setAccessibilityDelegate(view2, itemType3, null);
                            return view2;
                        }
                    };
                } else {
                    ListAdapter listAdapter2 = this.mAdapter;
                    listAdapter = listAdapter2;
                    if (listAdapter2 == null) {
                        CheckedItemAdapter checkedItemAdapter = new CheckedItemAdapter(this.mContext, i11, R.id.text1, this.mItems);
                        checkedItemAdapter.setItemsProvider(null);
                        checkedItemAdapter.setItemType(itemType2);
                        listAdapter = checkedItemAdapter;
                    }
                }
            } else if (this.mCursor == null) {
                listAdapter = new ArrayAdapter<CharSequence>(this.mContext, alertController.f24507b0, R.id.text1, this.mItems) { // from class: miuix.appcompat.app.AlertController.AlertParams.2
                    @Override // android.widget.ArrayAdapter, android.widget.Adapter
                    public View getView(int i12, View view, ViewGroup viewGroup) {
                        View view2 = super.getView(i12, view, viewGroup);
                        boolean[] zArr = AlertParams.this.mCheckedItems;
                        if (zArr != null && zArr[i12]) {
                            listView.setItemChecked(i12, true);
                        }
                        view2.setForceDarkAllowed(false);
                        ItemType itemType3 = ItemType.CHOICE_MULTI;
                        AlertParams.this.getClass();
                        AlertParams.setAccessibilityDelegate(view2, itemType3, null);
                        return view2;
                    }
                };
            } else {
                listAdapter = new CursorAdapter(this.mContext, this.mCursor, false) { // from class: miuix.appcompat.app.AlertController.AlertParams.3
                    private final int mIsCheckedIndex;
                    private final int mLabelIndex;

                    {
                        Cursor cursor = getCursor();
                        this.mLabelIndex = cursor.getColumnIndexOrThrow(AlertParams.this.mLabelColumn);
                        this.mIsCheckedIndex = cursor.getColumnIndexOrThrow(AlertParams.this.mIsCheckedColumn);
                    }

                    @Override // android.widget.CursorAdapter
                    public void bindView(View view, Context context, Cursor cursor) {
                        ((CheckedTextView) view.findViewById(R.id.text1)).setText(cursor.getString(this.mLabelIndex));
                        listView.setItemChecked(cursor.getPosition(), cursor.getInt(this.mIsCheckedIndex) == 1);
                        ItemType itemType3 = ItemType.CHOICE_MULTI;
                        AlertParams.this.getClass();
                        AlertParams.setAccessibilityDelegate(view, itemType3, null);
                    }

                    @Override // android.widget.CursorAdapter
                    public View newView(Context context, Cursor cursor, ViewGroup viewGroup) {
                        View viewInflate = AlertParams.this.mInflater.inflate(alertController.f24507b0, viewGroup, false);
                        viewInflate.setForceDarkAllowed(false);
                        return viewInflate;
                    }
                };
            }
            OnPrepareListViewListener onPrepareListViewListener = this.mOnPrepareListViewListener;
            if (onPrepareListViewListener != null) {
                onPrepareListViewListener.onPrepareListView(listView);
            }
            alertController.f24502X = listAdapter;
            alertController.f24503Y = this.mCheckedItem;
            if (this.mOnClickListener != null) {
                listView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: miuix.appcompat.app.AlertController.AlertParams.5
                    @Override // android.widget.AdapterView.OnItemClickListener
                    public void onItemClick(AdapterView<?> adapterView, View view, int i12, long j10) {
                        AlertParams.this.mOnClickListener.onClick(alertController.d, i12);
                        if (AlertParams.this.mIsSingleChoice) {
                            return;
                        }
                        alertController.d.dismiss();
                    }
                });
            } else if (this.mOnCheckboxClickListener != null) {
                listView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: miuix.appcompat.app.AlertController.AlertParams.6
                    @Override // android.widget.AdapterView.OnItemClickListener
                    public void onItemClick(AdapterView<?> adapterView, View view, int i12, long j10) {
                        boolean[] zArr = AlertParams.this.mCheckedItems;
                        if (zArr != null) {
                            zArr[i12] = listView.isItemChecked(i12);
                        }
                        AlertParams.this.mOnCheckboxClickListener.onClick(alertController.d, i12, listView.isItemChecked(i12));
                    }
                });
            }
            AdapterView.OnItemSelectedListener onItemSelectedListener = this.mOnItemSelectedListener;
            if (onItemSelectedListener != null) {
                listView.setOnItemSelectedListener(onItemSelectedListener);
            }
            if (this.mIsSingleChoice) {
                listView.setChoiceMode(1);
            } else if (this.mIsMultiChoice) {
                listView.setChoiceMode(2);
            }
            alertController.f24528n = listView;
        }

        private static AccessibilityDelegateCompat getDefaultAccessibilityDelegateCompat(final ItemType itemType) {
            return new AccessibilityDelegateCompat() { // from class: miuix.appcompat.app.AlertController.AlertParams.1
                @Override // androidx.core.view.AccessibilityDelegateCompat
                public void onInitializeAccessibilityNodeInfo(@NonNull View view, @NonNull AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                    super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
                    int i10 = AnonymousClass10.$SwitchMap$miuix$appcompat$app$AlertController$AlertParams$ItemType[itemType.ordinal()];
                    if (i10 == 1) {
                        accessibilityNodeInfoCompat.addAction(16);
                        return;
                    }
                    if (i10 != 2) {
                        if (i10 != 3) {
                            return;
                        }
                        accessibilityNodeInfoCompat.setClassName(CheckBox.class.getName());
                        accessibilityNodeInfoCompat.addAction(16);
                        return;
                    }
                    accessibilityNodeInfoCompat.setCheckable(true);
                    accessibilityNodeInfoCompat.setClassName(RadioButton.class.getName());
                    if (view instanceof miuix.androidbasewidget.widget.CheckedTextView) {
                        boolean zIsChecked = ((miuix.androidbasewidget.widget.CheckedTextView) view).isChecked();
                        accessibilityNodeInfoCompat.setChecked(zIsChecked);
                        accessibilityNodeInfoCompat.setClickable(!zIsChecked);
                        if (zIsChecked) {
                            accessibilityNodeInfoCompat.removeAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_CLICK);
                        }
                    }
                }
            };
        }

        public static void setAccessibilityDelegate(View view, ItemType itemType, InterfaceC2990a interfaceC2990a) {
            AccessibilityDelegateCompat defaultAccessibilityDelegateCompat;
            if (interfaceC2990a != null) {
                defaultAccessibilityDelegateCompat = interfaceC2990a.a();
            } else {
                Log.i("AlertController", "type=" + itemType);
                defaultAccessibilityDelegateCompat = getDefaultAccessibilityDelegateCompat(itemType);
            }
            if (defaultAccessibilityDelegateCompat != null) {
                ViewCompat.setAccessibilityDelegate(view, defaultAccessibilityDelegateCompat);
            }
        }

        public void apply(AlertController alertController) {
            int i10;
            View view = this.mCustomTitleView;
            if (view != null) {
                alertController.f24498V = view;
            } else {
                CharSequence charSequence = this.mTitle;
                if (charSequence != null) {
                    alertController.f24522k = charSequence;
                    TextView textView = alertController.f24492S;
                    if (textView != null) {
                        textView.setText(charSequence);
                    }
                }
                Drawable drawable = this.mIcon;
                if (drawable != null) {
                    alertController.f24484O = drawable;
                    alertController.f24482N = 0;
                }
                int i11 = this.mIconId;
                if (i11 != 0) {
                    alertController.f24484O = null;
                    alertController.f24482N = i11;
                }
                int i12 = this.mIconAttrId;
                if (i12 != 0) {
                    alertController.getClass();
                    TypedValue typedValue = new TypedValue();
                    alertController.f24508c.getTheme().resolveAttribute(i12, typedValue, true);
                    int i13 = typedValue.resourceId;
                    alertController.f24484O = null;
                    alertController.f24482N = i13;
                }
                if (this.mSmallIcon) {
                    alertController.f24486P = true;
                }
                int i14 = this.iconWidth;
                if (i14 != 0 && (i10 = this.iconHeight) != 0) {
                    alertController.f24488Q = i14;
                    alertController.f24490R = i10;
                }
            }
            CharSequence charSequence2 = this.mMessage;
            if (charSequence2 != null) {
                alertController.f24524l = charSequence2;
                TextView textView2 = alertController.f24494T;
                if (textView2 != null) {
                    textView2.setText(charSequence2);
                }
            }
            CharSequence charSequence3 = this.mComment;
            if (charSequence3 != null) {
                alertController.f24526m = charSequence3;
                TextView textView3 = alertController.f24496U;
                if (textView3 != null) {
                    textView3.setText(charSequence3);
                }
            }
            CharSequence charSequence4 = this.mPositiveButtonText;
            if (charSequence4 != null) {
                alertController.x(-1, charSequence4, this.mPositiveButtonListener);
            }
            CharSequence charSequence5 = this.mNegativeButtonText;
            if (charSequence5 != null) {
                alertController.x(-2, charSequence5, this.mNegativeButtonListener);
            }
            CharSequence charSequence6 = this.mNeutralButtonText;
            if (charSequence6 != null) {
                alertController.x(-3, charSequence6, this.mNeutralButtonListener);
            }
            if (this.mExtraButtonList != null) {
                alertController.f24480M = new ArrayList(this.mExtraButtonList);
            }
            if (this.mItems != null || this.mCursor != null || this.mAdapter != null) {
                createListView(alertController);
            }
            View view2 = this.mView;
            if (view2 != null) {
                alertController.f24530o = view2;
                alertController.f24532p = 0;
            } else {
                int i15 = this.mViewLayoutResId;
                if (i15 != 0) {
                    alertController.f24530o = null;
                    alertController.f24532p = i15;
                }
            }
            CharSequence charSequence7 = this.mCheckBoxMessage;
            if (charSequence7 != null) {
                alertController.f24537r0 = this.mIsChecked;
                alertController.f24470G0 = charSequence7;
            }
            alertController.f24531o0 = this.mHapticFeedbackEnabled;
            alertController.f24481M0 = this.mEnableDialogImmersive;
            alertController.f24546w = this.mNonImmersiveDialogHeight;
            alertController.f24485O0 = this.mPreferLandscape;
            alertController.f24487P0 = this.mButtonForceVertical;
            alertController.f24491R0 = this.mPrimaryButtonFirstEnabled;
            alertController.f24489Q0 = this.mAsyncInflatePanelEnabled;
            alertController.f24493S0 = this.mDiscardImeAnimEnabled;
            alertController.f24520j = this.mEnableEnterAnim;
            alertController.f24474I0 = this.mUseForceFlipCutout;
        }
    }

    public static final class ButtonHandler extends Handler {
        private static final int MSG_DISMISS_DIALOG = -1651327837;
        private static final int MSG_RUN_ON_CLICK = -1651327821;
        private final WeakReference<DialogInterface> mDialog;

        public ButtonHandler(DialogInterface dialogInterface) {
            this.mDialog = new WeakReference<>(dialogInterface);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            DialogInterface dialogInterface = this.mDialog.get();
            int i10 = message.what;
            if (i10 == MSG_DISMISS_DIALOG) {
                if (dialogInterface != null) {
                    dialogInterface.dismiss();
                }
            } else {
                Object obj = message.obj;
                if (obj instanceof DialogInterface.OnClickListener) {
                    ((DialogInterface.OnClickListener) obj).onClick(dialogInterface, i10);
                }
            }
        }
    }

    public static class CheckedItemAdapter extends ArrayAdapter<CharSequence> {
        private InterfaceC2990a mItemsProvider;
        private AlertParams.ItemType mType;

        public CheckedItemAdapter(Context context, int i10, int i11, CharSequence[] charSequenceArr) {
            super(context, i10, i11, charSequenceArr);
            this.mType = AlertParams.ItemType.DEFAULT;
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public long getItemId(int i10) {
            return i10;
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        @NonNull
        public View getView(int i10, @Nullable View view, @NonNull ViewGroup viewGroup) {
            View view2 = super.getView(i10, view, viewGroup);
            if (view == null) {
                Zh.b.b(view2);
            }
            AlertParams.setAccessibilityDelegate(view2, this.mType, null);
            return view2;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public boolean hasStableIds() {
            return true;
        }

        public void setItemType(AlertParams.ItemType itemType) {
            this.mType = itemType;
        }

        public void setItemsProvider(InterfaceC2990a interfaceC2990a) {
        }
    }

    public static class LayoutChangeListener implements View.OnLayoutChangeListener {
        private final WeakReference<AlertController> mHost;
        private final Rect mCutoutInsets = new Rect();
        private final Rect mWindowVisibleFrame = new Rect();

        public LayoutChangeListener(AlertController alertController) {
            this.mHost = new WeakReference<>(alertController);
        }

        private void changeViewPadding(View view, int i10, int i11) {
            view.setPadding(i10, 0, i11, 0);
        }

        private void handleImeChange(View view, Rect rect, AlertController alertController) {
            int height = view.getHeight();
            alertController.getClass();
            int i10 = height - rect.bottom;
            if (i10 > 0) {
                int i11 = -i10;
                int i12 = Build.VERSION.SDK_INT;
                WindowInsets rootWindowInsets = view.getRootWindowInsets();
                systemWindowInsetBottom = (rootWindowInsets != null ? i12 >= 30 ? rootWindowInsets.getInsets(WindowInsets.Type.systemBars()).bottom : rootWindowInsets.getSystemWindowInsetBottom() : 0) + i11;
                Eh.b bVar = alertController.f24515g0.f1996a;
                if (bVar != null) {
                    bVar.b();
                }
            }
            alertController.D(systemWindowInsetBottom);
        }

        private void handleMultiWindowLandscapeChange(AlertController alertController, int i10) {
            if (!Ih.k.j(alertController.f24508c)) {
                DialogRootView dialogRootView = alertController.f24517h0;
                if (dialogRootView.getPaddingLeft() > 0 || dialogRootView.getPaddingRight() > 0) {
                    changeViewPadding(dialogRootView, 0, 0);
                    return;
                }
                return;
            }
            boolean z4 = Build.VERSION.SDK_INT >= 36;
            Rect rect = this.mCutoutInsets;
            boolean z7 = (rect.left > 0 || rect.right > 0) && z4;
            Rect rect2 = this.mWindowVisibleFrame;
            if (rect2.left <= 0 || z7) {
                changeViewPadding(alertController.f24517h0, 0, 0);
                return;
            }
            int iWidth = i10 - rect2.width();
            if (this.mWindowVisibleFrame.right == i10) {
                changeViewPadding(alertController.f24517h0, iWidth, 0);
            } else {
                changeViewPadding(alertController.f24517h0, 0, iWidth);
            }
        }

        private void updateCutoutInsets(View view, Rect rect) {
            WindowInsets rootWindowInsets = view != null ? view.getRootWindowInsets() : null;
            if (rootWindowInsets == null) {
                return;
            }
            Insets insets = Build.VERSION.SDK_INT >= 30 ? rootWindowInsets.getInsets(WindowInsets.Type.displayCutout()) : null;
            if (insets != null) {
                rect.left = insets.left;
                rect.top = insets.top;
                rect.right = insets.right;
                rect.bottom = insets.bottom;
            }
        }

        public boolean hasNavigationBarHeightInMultiWindowMode() {
            Ih.o.b(this.mHost.get().f24508c, this.mHost.get().f24462C0);
            Rect rect = this.mWindowVisibleFrame;
            return (rect.left == 0 && rect.right == this.mHost.get().f24462C0.x && this.mWindowVisibleFrame.top <= Ih.a.c(this.mHost.get().f24508c)) ? false : true;
        }

        public boolean isInMultiScreenTop() {
            AlertController alertController = this.mHost.get();
            if (alertController == null) {
                return false;
            }
            Point point = alertController.f24462C0;
            Ih.o.b(alertController.f24508c, point);
            Rect rect = this.mWindowVisibleFrame;
            if (rect.left == 0 && rect.right == point.x) {
                return rect.top >= 0 && rect.bottom <= ((int) (((float) point.y) * 0.75f));
            }
            return false;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            AlertController alertController = this.mHost.get();
            if (alertController != null) {
                view.getWindowVisibleDisplayFrame(this.mWindowVisibleFrame);
                updateCutoutInsets(view, this.mCutoutInsets);
                handleMultiWindowLandscapeChange(alertController, i12);
                if (Build.VERSION.SDK_INT < 30) {
                    if (view.findFocus() != null) {
                        if (Ih.a.f(alertController.f24508c)) {
                            return;
                        }
                        handleImeChange(view, this.mWindowVisibleFrame, alertController);
                    } else if (alertController.f24521j0.getTranslationY() < 0.0f) {
                        alertController.D(0);
                    }
                }
            }
        }

        public void updateLayout(View view) {
            AlertController alertController = this.mHost.get();
            if (alertController != null) {
                view.getWindowVisibleDisplayFrame(this.mWindowVisibleFrame);
                updateCutoutInsets(view, this.mCutoutInsets);
                handleMultiWindowLandscapeChange(alertController, view.getWidth());
            }
        }
    }

    public AlertController(Context context, AlertDialog alertDialog, Window window) {
        this.f24505a = false;
        p pVar = new p();
        pVar.d = -1;
        this.f24457A = pVar;
        s sVar = new s();
        this.f24459B = sVar;
        this.f24461C = new TextWatcher() { // from class: miuix.appcompat.app.AlertController.1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                DialogParentPanel2 dialogParentPanel2 = AlertController.this.f24521j0;
                if (dialogParentPanel2 != null) {
                    int i10 = C3113a.h.buttonPanel;
                    if (dialogParentPanel2.findViewById(i10) != null) {
                        AlertController.this.f24521j0.findViewById(i10).requestLayout();
                    }
                }
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            }
        };
        this.f24482N = 0;
        this.f24500W = null;
        this.f24503Y = -1;
        this.f24515g0 = new Dh.b();
        this.f24527m0 = true;
        this.f24529n0 = true;
        this.f24533p0 = 0;
        this.f24547w0 = 18.0f;
        this.f24549x0 = 16.0f;
        this.f24551y0 = 13.0f;
        this.f24553z0 = 18.0f;
        this.f24458A0 = new Point();
        this.f24460B0 = new Point();
        this.f24462C0 = new Point();
        this.f24464D0 = new Rect();
        this.f24472H0 = false;
        this.f24474I0 = false;
        this.f24476J0 = false;
        this.f24479L0 = new AnonymousClass2();
        this.f24491R0 = false;
        this.f24493S0 = false;
        this.f24495T0 = new View.OnClickListener() { // from class: miuix.appcompat.app.AlertController.3
            /* JADX WARN: Removed duplicated region for block: B:43:0x0087  */
            @Override // android.view.View.OnClickListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void onClick(View view) {
                boolean z4;
                int i10 = miuix.view.g.f26606g;
                AlertController alertController = AlertController.this;
                if (view == alertController.f24463D) {
                    Message message = alertController.f24467F;
                    messageObtain = message != null ? Message.obtain(message) : null;
                    i10 = miuix.view.g.f26605f;
                } else if (view == alertController.f24469G) {
                    Message message2 = alertController.f24473I;
                    if (message2 != null) {
                        messageObtain = Message.obtain(message2);
                    }
                } else if (view == alertController.f24475J) {
                    Message message3 = alertController.L;
                    if (message3 != null) {
                        messageObtain = Message.obtain(message3);
                    }
                } else {
                    ArrayList arrayList = alertController.f24480M;
                    if (arrayList != null && !arrayList.isEmpty()) {
                        Iterator it = AlertController.this.f24480M.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            ButtonInfo buttonInfo = (ButtonInfo) it.next();
                            if (view == buttonInfo.mButton) {
                                Message messageObtain = buttonInfo.mMsg;
                                if (messageObtain != null) {
                                    messageObtain = Message.obtain(messageObtain);
                                }
                                messageObtain = messageObtain;
                            }
                        }
                    }
                    if ((view instanceof GroupButton) && ((GroupButton) view).f25717m) {
                        i10 = miuix.view.g.f26605f;
                    }
                }
                HapticCompat.performHapticFeedbackAsync(view, miuix.view.g.f26625z, i10);
                if (messageObtain != null) {
                    messageObtain.sendToTarget();
                    Bundle data = messageObtain.getData();
                    z4 = (data == null || !data.containsKey("BUTTON_CLICK_AUTO_DISMISSIBLE")) ? true : data.getBoolean("BUTTON_CLICK_AUTO_DISMISSIBLE");
                }
                AlertController.this.f24513f0.sendEmptyMessage(z4 ? -1651327837 : -1651327821);
            }
        };
        this.f24499V0 = false;
        sVar.b = new C3397c();
        sVar.f24743a = new Ae.b();
        this.f24508c = context;
        this.f24545v0 = context.getResources().getConfiguration().densityDpi;
        this.d = alertDialog;
        this.e = window;
        this.f24520j = true;
        this.f24550y = context.getResources().getInteger(C3113a.i.dialog_enter_duration);
        this.f24513f0 = new ButtonHandler(alertDialog);
        this.f24525l0 = new LayoutChangeListener(this);
        this.b = C2780a.f22801g && C2781b.c(context);
        this.f24481M0 = (bc.f.n() || this.b) ? false : true;
        boolean zB = C2781b.b(context, null);
        this.f24514g = zB;
        if (zB) {
            this.f24516h = true;
        } else {
            this.f24516h = C2781b.e(context);
        }
        this.f24543u0 = (WindowManager) context.getSystemService("window");
        I();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, C3113a.m.AlertDialog, R.attr.alertDialogStyle, 0);
        this.f24504Z = typedArrayObtainStyledAttributes.getResourceId(C3113a.m.AlertDialog_layout, 0);
        this.f24506a0 = typedArrayObtainStyledAttributes.getResourceId(C3113a.m.AlertDialog_listLayout, 0);
        this.f24507b0 = typedArrayObtainStyledAttributes.getResourceId(C3113a.m.AlertDialog_multiChoiceItemLayout, 0);
        this.f24509c0 = typedArrayObtainStyledAttributes.getResourceId(C3113a.m.AlertDialog_singleChoiceItemLayout, 0);
        this.f24510d0 = typedArrayObtainStyledAttributes.getResourceId(C3113a.m.AlertDialog_listItemLayout, 0);
        this.f24511e0 = typedArrayObtainStyledAttributes.getBoolean(C3113a.m.AlertDialog_showTitle, true);
        typedArrayObtainStyledAttributes.recycle();
        alertDialog.supportRequestWindowFeature(1);
        H(context.getResources());
        this.f24535q0 = context.getResources().getBoolean(C3113a.d.treat_as_land);
        this.f24483N0 = Thread.currentThread();
        String str = "";
        try {
            String str2 = SystemProperties.get("log.tag.alertdialog.ime.debug.enable");
            if (str2 != null) {
                str = str2;
            }
        } catch (Exception e) {
            Log.i("AlertController", "can not access property log.tag.alertdialog.ime.enable, undebugable", e);
        }
        Log.d("AlertController", "Alert dialog ime debugEnable = ".concat(str));
        boolean zEquals = TextUtils.equals(com.xiaomi.onetrack.util.a.f20365i, str);
        this.f24505a = zEquals;
        if (zEquals) {
            W.l(new StringBuilder("create Dialog mCurrentDensityDpi "), "AlertController", this.f24545v0);
        }
    }

    public static void a(AlertController alertController, ViewGroup viewGroup, ViewGroup viewGroup2) {
        int iN = alertController.n();
        Point point = new Point();
        Context context = alertController.f24508c;
        Ih.o.b(context, point);
        DialogButtonPanel dialogButtonPanel = (DialogButtonPanel) viewGroup;
        boolean z4 = ((float) alertController.f24458A0.y) <= ((float) Math.max(point.x, point.y)) * 0.33f || alertController.b(dialogButtonPanel, iN);
        dialogButtonPanel.setForceVertical(alertController.f24487P0 || alertController.f24523k0 || (alertController.b && (context.getResources().getConfiguration().orientation == 1)) || (Ih.k.e(context) == 2));
        if (!z4) {
            v(viewGroup, alertController.f24521j0);
        } else {
            v(viewGroup, viewGroup2);
            ((NestedScrollViewExpander) viewGroup2).setExpandView(null);
        }
    }

    public static boolean c(View view) {
        if (view.onCheckIsTextEditor()) {
            return true;
        }
        if (!(view instanceof ViewGroup)) {
            return false;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        while (childCount > 0) {
            childCount--;
            if (c(viewGroup.getChildAt(childCount))) {
                return true;
            }
        }
        return false;
    }

    public static void d(View view) {
        if ((view instanceof DialogParentPanel2) || view == null) {
            return;
        }
        int i10 = 0;
        view.setFitsSystemWindows(false);
        if (!(view instanceof ViewGroup)) {
            return;
        }
        while (true) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (i10 >= viewGroup.getChildCount()) {
                return;
            }
            d(viewGroup.getChildAt(i10));
            i10++;
        }
    }

    public static boolean g(Activity activity, int i10) {
        if (activity != null && activity.getWindow() != null && Build.VERSION.SDK_INT >= 30) {
            View decorView = activity.getWindow().getDecorView();
            WindowInsets rootWindowInsets = decorView != null ? decorView.getRootWindowInsets() : null;
            if (rootWindowInsets != null) {
                return rootWindowInsets.isVisible(i10);
            }
        }
        return true;
    }

    public static void v(View view, ViewGroup viewGroup) {
        ViewGroup viewGroup2 = (ViewGroup) view.getParent();
        if (viewGroup2 == viewGroup) {
            return;
        }
        if (viewGroup2 != null) {
            viewGroup2.removeView(view);
        }
        viewGroup.addView(view);
    }

    public static void w(View view) {
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (viewGroup != null) {
            viewGroup.removeView(view);
        }
    }

    public final void A() {
        Point pointH = h();
        F(pointH);
        int iC = this.f24538s;
        Context context = this.f24508c;
        if (iC == -1) {
            iC = Ih.k.c(context, pointH.x) - (this.f24540t * 2);
        }
        if (this.f24505a) {
            Log.d("AlertController", "setupNonImmersiveWindow: windowWidth = " + iC);
            Log.d("AlertController", "setupNonImmersiveWindow: availableWindowSizeDp = " + pointH);
            W.l(new StringBuilder("setupNonImmersiveWindow: horizontalMargin = "), "AlertController", this.f24540t);
        }
        int i10 = this.f24546w;
        int i11 = (i10 <= 0 || i10 < this.f24458A0.y) ? i10 : -1;
        int i12 = q() ? 17 : 81;
        Window window = this.e;
        window.setGravity(i12);
        WindowManager.LayoutParams attributes = window.getAttributes();
        if ((i12 & 80) == 80) {
            boolean z4 = this.b;
            p pVar = this.f24457A;
            int i13 = z4 ? pVar.f24726f : pVar.d;
            boolean zM = Ih.k.m(context);
            boolean z7 = Ih.k.j(context) && !this.f24544v && C2781b.d(context);
            if ((this.f24544v || (z7 && zM)) && Build.VERSION.SDK_INT >= 30) {
                Insets insetsF = f(WindowInsets.Type.captionBar());
                int i14 = pVar.f24729i;
                int i15 = insetsF != null ? insetsF.bottom : 0;
                i13 = i15 == 0 ? i13 + i14 : i13 + i15;
            }
            int i16 = attributes.flags;
            if ((i16 & 134217728) != 0) {
                window.clearFlags(134217728);
            }
            if ((i16 & 67108864) != 0) {
                window.clearFlags(67108864);
            }
            attributes.verticalMargin = (i13 * 1.0f) / r5.y;
        }
        attributes.layoutInDisplayCutoutMode = 2;
        window.setAttributes(attributes);
        window.addFlags(2);
        window.addFlags(262144);
        window.setDimAmount(Zh.h.d(context) ? 0.6f : 0.3f);
        window.setLayout(iC, i11);
        window.setBackgroundDrawableResource(C3113a.e.miuix_appcompat_transparent);
        DialogParentPanel2 dialogParentPanel2 = this.f24521j0;
        if (dialogParentPanel2 != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) dialogParentPanel2.getLayoutParams();
            layoutParams.width = iC;
            layoutParams.height = -2;
            if (!p() && this.f24546w != -2) {
                layoutParams.gravity = q() ? 17 : 81;
            }
            this.f24521j0.setLayoutParams(layoutParams);
            this.f24521j0.setTag(null);
        }
        if (!this.f24520j) {
            window.setWindowAnimations(0);
        } else if (q()) {
            window.setWindowAnimations(C3113a.l.Animation_Dialog_Center);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:194:0x047a  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x047d  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0545  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x057c  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0589  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x05be  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void B(final float f10, boolean z4) {
        View view;
        int i10;
        boolean z7;
        ViewStub viewStub;
        ListAdapter listAdapter;
        int i11;
        boolean z10;
        View childAt;
        boolean zP = p();
        Context context = this.f24508c;
        int i12 = -2;
        if (zP) {
            this.f24519i0.setOnClickListener(new K2.a(this, 6));
            F(h());
            int iC = this.f24538s;
            if (iC == -1) {
                iC = Ih.k.c(context, r1.x) - (this.f24540t * 2);
            }
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iC, -2);
            layoutParams.gravity = q() ? 17 : 81;
            if (this.f24538s == -1) {
                int i13 = this.f24540t;
                layoutParams.leftMargin = i13;
                layoutParams.rightMargin = i13;
            }
            this.f24521j0.setLayoutParams(layoutParams);
        } else {
            if (!p() && this.f24546w != -2) {
                this.f24517h0.setOnClickListener(new N2.b(this, 4));
            }
            this.f24519i0.setVisibility(8);
        }
        if (z4 || this.f24485O0) {
            ViewGroup viewGroup = (ViewGroup) this.f24521j0.findViewById(C3113a.h.topPanel);
            ViewGroup viewGroup2 = (ViewGroup) this.f24521j0.findViewById(C3113a.h.contentPanel);
            ViewGroup viewGroup3 = (ViewGroup) this.f24521j0.findViewById(C3113a.h.buttonPanel);
            p pVar = this.f24457A;
            float f11 = 1.0f;
            if (viewGroup2 != null) {
                FrameLayout frameLayout = (FrameLayout) viewGroup2.findViewById(R.id.custom);
                if (frameLayout != null) {
                    frameLayout.setLayoutTransition(null);
                }
                if (this.f24528n == null) {
                    ViewGroup viewGroup4 = (ViewGroup) viewGroup2.findViewById(C3113a.h.contentView);
                    if (viewGroup4 != null) {
                        y(viewGroup4);
                    }
                    if (frameLayout != null) {
                        z10 = z(frameLayout);
                        if (z10 && (childAt = frameLayout.getChildAt(0)) != null) {
                            ViewCompat.setNestedScrollingEnabled(childAt, true);
                        }
                    } else {
                        z10 = false;
                    }
                    NestedScrollViewExpander nestedScrollViewExpander = (NestedScrollViewExpander) viewGroup2;
                    if (!z10) {
                        frameLayout = null;
                    }
                    nestedScrollViewExpander.setExpandView(frameLayout);
                } else if (frameLayout != null ? z(frameLayout) : false) {
                    int i14 = C3113a.h.contentView;
                    viewGroup2.removeView(viewGroup2.findViewById(i14));
                    w(frameLayout);
                    LinearLayout linearLayout = new LinearLayout(viewGroup2.getContext());
                    linearLayout.setOrientation(1);
                    w(this.f24528n);
                    ViewCompat.setNestedScrollingEnabled(this.f24528n, true);
                    linearLayout.addView(this.f24528n, 0, new ViewGroup.MarginLayoutParams(-1, -2));
                    boolean zR = r();
                    if (zR) {
                        u();
                        linearLayout.addView(frameLayout, new LinearLayout.LayoutParams(-1, -2, 0.0f));
                    } else {
                        ViewGroup.LayoutParams layoutParams2 = this.f24528n.getLayoutParams();
                        layoutParams2.height = -2;
                        this.f24528n.setLayoutParams(layoutParams2);
                        linearLayout.addView(frameLayout, new LinearLayout.LayoutParams(-1, 0, 1.0f));
                    }
                    viewGroup2.addView(linearLayout, 0, new ViewGroup.MarginLayoutParams(-1, -2));
                    ViewGroup viewGroup5 = (ViewGroup) viewGroup2.findViewById(i14);
                    if (viewGroup5 != null) {
                        y(viewGroup5);
                    }
                    NestedScrollViewExpander nestedScrollViewExpander2 = (NestedScrollViewExpander) viewGroup2;
                    if (zR) {
                        linearLayout = null;
                    }
                    nestedScrollViewExpander2.setExpandView(linearLayout);
                } else {
                    viewGroup2.removeView(viewGroup2.findViewById(C3113a.h.contentView));
                    if (frameLayout != null) {
                        w(frameLayout);
                    }
                    w(this.f24528n);
                    this.f24528n.setMinimumHeight(Zh.d.f(context, C3113a.c.dialogListPreferredItemHeight));
                    ViewCompat.setNestedScrollingEnabled(this.f24528n, true);
                    ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -2);
                    if (n() > 0 && !C()) {
                        marginLayoutParams.bottomMargin = pVar.f24725c;
                    }
                    viewGroup2.addView(this.f24528n, 0, marginLayoutParams);
                    ((NestedScrollViewExpander) viewGroup2).setExpandView(this.f24528n);
                }
            }
            if (viewGroup3 instanceof DialogButtonPanel) {
                DialogButtonPanel dialogButtonPanel = (DialogButtonPanel) viewGroup3;
                dialogButtonPanel.f25482l = C();
                dialogButtonPanel.setPrimaryButtonFirstEnabled(this.f24491R0);
                Button button = (Button) viewGroup3.findViewById(R.id.button1);
                this.f24463D = button;
                View.OnClickListener onClickListener = this.f24495T0;
                button.setOnClickListener(onClickListener);
                Button button2 = this.f24463D;
                TextWatcher textWatcher = this.f24461C;
                button2.removeTextChangedListener(textWatcher);
                this.f24463D.addTextChangedListener(textWatcher);
                if (TextUtils.isEmpty(this.f24465E)) {
                    this.f24463D.setVisibility(8);
                    i11 = 0;
                } else {
                    this.f24463D.setText(this.f24465E);
                    this.f24463D.setVisibility(0);
                    this.f24463D.setForceDarkAllowed(false);
                    i11 = 1;
                }
                Button button3 = (Button) viewGroup3.findViewById(R.id.button2);
                this.f24469G = button3;
                button3.setOnClickListener(onClickListener);
                this.f24469G.removeTextChangedListener(textWatcher);
                this.f24469G.addTextChangedListener(textWatcher);
                if (TextUtils.isEmpty(this.f24471H)) {
                    this.f24469G.setVisibility(8);
                } else {
                    this.f24469G.setText(this.f24471H);
                    this.f24469G.setVisibility(0);
                    i11++;
                    this.f24469G.setForceDarkAllowed(false);
                }
                Button button4 = (Button) viewGroup3.findViewById(R.id.button3);
                this.f24475J = button4;
                button4.setOnClickListener(onClickListener);
                this.f24475J.removeTextChangedListener(textWatcher);
                this.f24475J.addTextChangedListener(textWatcher);
                if (TextUtils.isEmpty(this.f24477K)) {
                    this.f24475J.setVisibility(8);
                } else {
                    this.f24475J.setText(this.f24477K);
                    this.f24475J.setVisibility(0);
                    i11++;
                    this.f24475J.setForceDarkAllowed(false);
                }
                ArrayList arrayList = this.f24480M;
                if (arrayList != null && !arrayList.isEmpty()) {
                    for (ButtonInfo buttonInfo : this.f24480M) {
                        if (buttonInfo.mButton != null) {
                            w(buttonInfo.mButton);
                        }
                    }
                    for (ButtonInfo buttonInfo2 : this.f24480M) {
                        if (buttonInfo2.mButton == null) {
                            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(0, i12, f11);
                            buttonInfo2.mButton = new GroupButton(context, null, buttonInfo2.mStyle);
                            buttonInfo2.mButton.setText(buttonInfo2.mText);
                            buttonInfo2.mButton.setOnClickListener(onClickListener);
                            buttonInfo2.mButton.setLayoutParams(layoutParams3);
                            buttonInfo2.mButton.setMaxLines(1);
                            buttonInfo2.mButton.setGravity(17);
                        }
                        if (buttonInfo2.mMsg == null) {
                            buttonInfo2.mMsg = this.f24513f0.obtainMessage(buttonInfo2.mWhich, buttonInfo2.mOnClickListener);
                        }
                        if (buttonInfo2.mButton.getVisibility() != 8) {
                            i11++;
                            buttonInfo2.mButton.setForceDarkAllowed(false);
                        }
                        viewGroup3.addView(buttonInfo2.mButton);
                        i12 = -2;
                        f11 = 1.0f;
                    }
                }
                boolean z11 = viewGroup3 instanceof DialogButtonPanel;
                if (z11) {
                    dialogButtonPanel.setHorizontalPositionConfirmed(false);
                    dialogButtonPanel.setVerticalPositionConfirmed(false);
                }
                if (Ec.a.j() > 2 || this.f24491R0) {
                    if (z11 && (this.f24463D instanceof GroupButton)) {
                        dialogButtonPanel.f25483m.clear();
                        dialogButtonPanel.f25483m.add((GroupButton) this.f24463D);
                    }
                    if (z11 && (this.f24469G instanceof GroupButton)) {
                        dialogButtonPanel.f25484n.clear();
                        dialogButtonPanel.f25484n.add((GroupButton) this.f24469G);
                    }
                    if (z11 && (this.f24475J instanceof GroupButton)) {
                        dialogButtonPanel.f25485o.clear();
                        dialogButtonPanel.f25485o.add((GroupButton) this.f24475J);
                    }
                    ArrayList arrayList2 = this.f24480M;
                    if (arrayList2 != null && !arrayList2.isEmpty()) {
                        for (ButtonInfo buttonInfo3 : this.f24480M) {
                            if (buttonInfo3 != null && buttonInfo3.mButton != null && z11) {
                                if (buttonInfo3.mStyle == 16843913 || buttonInfo3.mStyle == C3113a.c.buttonBarPrimaryButtonStyle) {
                                    dialogButtonPanel.f25483m.add(buttonInfo3.mButton);
                                } else {
                                    if (buttonInfo3.mStyle != 16843915) {
                                        int i15 = buttonInfo3.mStyle;
                                        int i16 = C3113a.c.buttonBarButtonStyle;
                                        if (i15 != i16 && buttonInfo3.mStyle != 16843567) {
                                            if (buttonInfo3.mStyle == 16843914 || buttonInfo3.mStyle == i16) {
                                                dialogButtonPanel.f25485o.add(buttonInfo3.mButton);
                                            }
                                        }
                                    }
                                    dialogButtonPanel.f25484n.add(buttonInfo3.mButton);
                                }
                            }
                        }
                    }
                }
                if (i11 == 0) {
                    viewGroup3.setVisibility(8);
                } else {
                    dialogButtonPanel.setForceVertical(this.f24487P0 || this.f24523k0 || (this.b && Ih.o.e(context)) || (Ih.k.e(context) == 2));
                }
                Point point = new Point();
                Ih.o.b(context, point);
                int iMax = Math.max(point.x, point.y);
                ViewGroup viewGroup6 = (ViewGroup) this.f24521j0.findViewById(C3113a.h.contentPanel);
                boolean z12 = ((float) this.f24458A0.y) <= ((float) iMax) * 0.33f || b(dialogButtonPanel, i11);
                if (this.f24523k0) {
                    view = null;
                    if (viewGroup != null) {
                        Window window = this.e;
                        ImageView imageView = (ImageView) window.findViewById(R.id.icon);
                        View view2 = this.f24498V;
                        if (view2 != null) {
                            w(view2);
                            viewGroup.addView(this.f24498V, 0, new ViewGroup.LayoutParams(-1, -2));
                            i10 = 8;
                            window.findViewById(C3113a.h.alertTitle).setVisibility(8);
                            imageView.setVisibility(8);
                        } else if (TextUtils.isEmpty(this.f24522k) || !this.f24511e0) {
                            i10 = 8;
                            window.findViewById(C3113a.h.alertTitle).setVisibility(8);
                            imageView.setVisibility(8);
                            viewGroup.setVisibility(8);
                        } else {
                            TextView textView = (TextView) window.findViewById(C3113a.h.alertTitle);
                            this.f24492S = textView;
                            textView.setText(this.f24522k);
                            int i17 = this.f24482N;
                            if (i17 != 0) {
                                imageView.setImageResource(i17);
                            } else {
                                Drawable drawable = this.f24484O;
                                if (drawable != null) {
                                    imageView.setImageDrawable(drawable);
                                } else {
                                    this.f24492S.setPadding(imageView.getPaddingLeft(), imageView.getPaddingTop(), imageView.getPaddingRight(), imageView.getPaddingBottom());
                                    imageView.setVisibility(8);
                                }
                            }
                            if (this.f24486P) {
                                ViewGroup.LayoutParams layoutParams4 = imageView.getLayoutParams();
                                layoutParams4.width = pVar.f24730j;
                                layoutParams4.height = pVar.f24731k;
                            }
                            if (this.f24488Q != 0 && this.f24490R != 0) {
                                ViewGroup.LayoutParams layoutParams5 = imageView.getLayoutParams();
                                layoutParams5.width = this.f24488Q;
                                layoutParams5.height = this.f24490R;
                            }
                            if (this.f24524l == null) {
                                i10 = 8;
                            } else if (viewGroup.getVisibility() != 8) {
                                TextView textView2 = this.f24492S;
                                textView2.setPadding(textView2.getPaddingLeft(), textView2.getPaddingTop(), textView2.getPaddingRight(), 0);
                                i10 = 8;
                            } else {
                                i10 = 8;
                            }
                        }
                        if (viewGroup != null && viewGroup.getVisibility() != i10) {
                            View viewFindViewById = (this.f24524l == null && this.f24528n == null) ? view : viewGroup.findViewById(C3113a.h.titleDividerNoCustom);
                            if (viewFindViewById != null) {
                                viewFindViewById.setVisibility(0);
                            }
                        }
                        ListView listView = this.f24528n;
                        if (listView == null || (listAdapter = this.f24502X) == null) {
                            z7 = true;
                            viewStub = (ViewStub) this.f24521j0.findViewById(C3113a.h.checkbox_stub);
                            if (viewStub != null) {
                                DialogParentPanel2 dialogParentPanel2 = this.f24521j0;
                                if (this.f24470G0 != null) {
                                    viewStub.inflate();
                                    CheckBox checkBox = (CheckBox) dialogParentPanel2.findViewById(R.id.checkbox);
                                    checkBox.setVisibility(0);
                                    checkBox.setChecked(this.f24537r0);
                                    checkBox.setText(this.f24470G0);
                                }
                                TextAlignLayout textAlignLayout = (TextAlignLayout) dialogParentPanel2.findViewById(C3113a.h.textAlign);
                                if (textAlignLayout != null) {
                                    textAlignLayout.setDialogPanelHasCheckbox(this.f24470G0 != null ? z7 : false);
                                }
                            }
                            if (!z4) {
                                this.d.getClass();
                            }
                        } else {
                            listView.setAdapter(listAdapter);
                            int i18 = this.f24503Y;
                            if (i18 > -1) {
                                z7 = true;
                                listView.setItemChecked(i18, true);
                                listView.setSelection(i18);
                            }
                            viewStub = (ViewStub) this.f24521j0.findViewById(C3113a.h.checkbox_stub);
                            if (viewStub != null) {
                            }
                            if (!z4) {
                            }
                        }
                    }
                } else if (z12) {
                    v(viewGroup3, viewGroup6);
                    view = null;
                    ((NestedScrollViewExpander) viewGroup6).setExpandView(null);
                    if (viewGroup != null) {
                    }
                } else {
                    v(viewGroup3, this.f24521j0);
                    view = null;
                    if (viewGroup != null) {
                    }
                }
            }
        } else {
            this.f24521j0.post(new Runnable() { // from class: miuix.appcompat.app.AlertController.6
                @Override // java.lang.Runnable
                public void run() {
                    TextView textView3;
                    ViewGroup viewGroup7 = (ViewGroup) AlertController.this.f24521j0.findViewById(C3113a.h.contentPanel);
                    DialogParentPanel2 dialogParentPanel22 = AlertController.this.f24521j0;
                    int i19 = C3113a.h.buttonPanel;
                    ViewGroup viewGroup8 = (ViewGroup) dialogParentPanel22.findViewById(i19);
                    boolean z13 = false;
                    boolean z14 = true;
                    if (viewGroup7 != null) {
                        AlertController alertController = AlertController.this;
                        alertController.getClass();
                        FrameLayout frameLayout2 = (FrameLayout) viewGroup7.findViewById(R.id.custom);
                        boolean z15 = frameLayout2 != null && frameLayout2.getChildCount() > 0;
                        ListView listView2 = alertController.f24528n;
                        if (listView2 == null) {
                            if (z15) {
                                ViewCompat.setNestedScrollingEnabled(frameLayout2.getChildAt(0), true);
                            }
                            NestedScrollViewExpander nestedScrollViewExpander3 = (NestedScrollViewExpander) viewGroup7;
                            if (!z15) {
                                frameLayout2 = null;
                            }
                            nestedScrollViewExpander3.setExpandView(frameLayout2);
                        } else if (!z15) {
                            ((NestedScrollViewExpander) viewGroup7).setExpandView(listView2);
                        } else if (alertController.r()) {
                            alertController.u();
                            LinearLayout.LayoutParams layoutParams6 = (LinearLayout.LayoutParams) frameLayout2.getLayoutParams();
                            layoutParams6.height = -2;
                            layoutParams6.weight = 0.0f;
                            frameLayout2.setLayoutParams(layoutParams6);
                            ((NestedScrollViewExpander) viewGroup7).setExpandView(null);
                            viewGroup7.requestLayout();
                        } else {
                            ViewGroup.LayoutParams layoutParams7 = alertController.f24528n.getLayoutParams();
                            layoutParams7.height = -2;
                            alertController.f24528n.setLayoutParams(layoutParams7);
                            LinearLayout.LayoutParams layoutParams8 = (LinearLayout.LayoutParams) frameLayout2.getLayoutParams();
                            layoutParams8.height = 0;
                            layoutParams8.weight = 1.0f;
                            frameLayout2.setLayoutParams(layoutParams8);
                            ((NestedScrollViewExpander) viewGroup7).setExpandView((View) frameLayout2.getParent());
                            viewGroup7.requestLayout();
                        }
                        if (viewGroup8 != null) {
                            AlertController alertController2 = AlertController.this;
                            if (!alertController2.f24485O0) {
                                AlertController.a(alertController2, viewGroup8, viewGroup7);
                            }
                        }
                    }
                    float f12 = f10;
                    if (f12 != 1.0f) {
                        AlertController alertController3 = AlertController.this;
                        DialogParentPanel2 dialogParentPanel23 = alertController3.f24521j0;
                        if (dialogParentPanel23 != null) {
                            miuix.view.c.b(dialogParentPanel23, f12);
                        }
                        TextView textView4 = alertController3.f24492S;
                        if (textView4 != null) {
                            textView4.setTextSize(2, alertController3.f24547w0);
                        }
                        TextView textView5 = alertController3.f24494T;
                        if (textView5 != null) {
                            textView5.setTextSize(2, alertController3.f24549x0);
                        }
                        TextView textView6 = alertController3.f24496U;
                        if (textView6 != null) {
                            textView6.setTextSize(2, alertController3.f24551y0);
                            miuix.view.c.b(alertController3.f24496U, f12);
                        }
                        if (alertController3.f24498V != null && (textView3 = alertController3.f24500W) != null) {
                            float f13 = alertController3.f24553z0;
                            if (Build.VERSION.SDK_INT >= 30) {
                                textView3.setTextSize(textView3.getTextSizeUnit(), f13);
                            } else {
                                textView3.setTextSize(2, f13);
                            }
                        }
                        Window window2 = alertController3.e;
                        View viewFindViewById2 = window2.findViewById(i19);
                        if (viewFindViewById2 != null) {
                            miuix.view.c.a(viewFindViewById2, f12);
                        }
                        ViewGroup viewGroup9 = (ViewGroup) window2.findViewById(C3113a.h.topPanel);
                        if (viewGroup9 != null) {
                            miuix.view.c.b(viewGroup9, f12);
                        }
                        View viewFindViewById3 = window2.findViewById(C3113a.h.contentView);
                        if (viewFindViewById3 != null) {
                            miuix.view.c.a(viewFindViewById3, f12);
                        }
                        CheckBox checkBox2 = (CheckBox) window2.findViewById(R.id.checkbox);
                        if (checkBox2 != null) {
                            miuix.view.c.a(checkBox2, f12);
                        }
                        ImageView imageView2 = (ImageView) window2.findViewById(R.id.icon);
                        if (imageView2 != null) {
                            ViewGroup.LayoutParams layoutParams9 = imageView2.getLayoutParams();
                            int i20 = layoutParams9.width;
                            if (i20 > 0) {
                                layoutParams9.width = (int) (i20 * f12);
                                z13 = true;
                            }
                            int i21 = layoutParams9.height;
                            if (i21 > 0) {
                                layoutParams9.height = (int) (i21 * f12);
                            } else {
                                z14 = z13;
                            }
                            if (z14) {
                                imageView2.setLayoutParams(layoutParams9);
                            }
                            miuix.view.c.a(imageView2, f12);
                        }
                    }
                }
            });
        }
        this.f24521j0.post(new gd.h(this, 3));
    }

    public final boolean C() {
        if (n() == 0) {
            return false;
        }
        Point point = this.f24458A0;
        int i10 = point.x;
        return i10 >= this.f24457A.b && i10 * 2 > point.y && this.f24485O0;
    }

    public final void D(int i10) {
        if (this.f24505a) {
            H2.m(i10, "The DialogPanel transitionY for : ", "AlertController");
        }
        this.f24521j0.animate().cancel();
        this.f24521j0.setTranslationY(i10);
    }

    @RequiresApi(api = 30)
    public final void E(@NonNull WindowInsets windowInsets) {
        J(windowInsets);
        Context context = this.f24508c;
        boolean zJ = Ih.k.j(context);
        int i10 = context.getResources().getConfiguration().keyboard;
        byte b = 1;
        boolean z4 = i10 == 2 || i10 == 3;
        boolean z7 = C2780a.b;
        if (!zJ || Ih.a.f(context)) {
            b = -1;
        } else if (C2781b.d(context)) {
            b = 0;
        }
        if (this.f24539s0) {
            if ((z7 && z4) || b != 0) {
                return;
            }
        } else {
            if ((z7 && z4) || !this.f24501W0) {
                return;
            }
            if (!this.f24499V0 && !zJ) {
                return;
            }
        }
        boolean zJ2 = Ih.k.j(context);
        Insets insets = windowInsets.getInsets(WindowInsets.Type.ime());
        Insets insets2 = windowInsets.getInsets(WindowInsets.Type.navigationBars());
        if (this.f24505a) {
            Log.d("AlertController", "======================Debug for checkTranslateDialogPanel======================");
            Log.d("AlertController", "The mPanelAndImeMargin: " + this.f24497U0);
            Log.d("AlertController", "The imeInsets info: " + insets.toString());
            Log.d("AlertController", "The navigationBarInsets info: " + insets2.toString());
            Log.d("AlertController", "The insets info: " + windowInsets);
        }
        boolean zQ = q();
        if (!zQ) {
            G(insets.bottom);
        }
        int i11 = insets.bottom;
        if (zJ2 && !zQ) {
            i11 -= insets2.bottom;
        }
        if (i11 > 0) {
            int i12 = (int) (i() + this.f24521j0.getTranslationY());
            this.f24497U0 = i12;
            if (i12 <= 0) {
                this.f24497U0 = 0;
            }
            if (this.f24505a) {
                StringBuilder sb2 = new StringBuilder("updateDialogPanelTranslationYByIme mPanelAndImeMargin ");
                sb2.append(this.f24497U0);
                sb2.append(" isMultiWindowMode ");
                sb2.append(zJ2);
                sb2.append(" imeBottom ");
                W.l(sb2, "AlertController", i11);
            }
            int i13 = (!zQ || i11 >= this.f24497U0) ? (!zJ2 || zQ) ? (-i11) + this.f24497U0 : -i11 : 0;
            if (this.f24539s0) {
                if (this.f24505a) {
                    H2.m(i13, "updateDialogPanelTranslationYByIme anim translateDialogPanel Y=", "AlertController");
                }
                this.f24521j0.animate().cancel();
                this.f24521j0.animate().setDuration(200L).translationY(i13).start();
            } else {
                if (this.f24505a) {
                    H2.m(i13, "updateDialogPanelTranslationYByIme translateDialogPanel Y=", "AlertController");
                }
                D(i13);
            }
        } else {
            if (this.f24505a) {
                Log.d("AlertController", "updateDialogPanelTranslationYByIme imeBottom <= 0");
            }
            if (this.f24521j0.getTranslationY() < 0.0f) {
                D(0);
            }
        }
        if (this.f24505a) {
            Log.d("AlertController", "===================End of Debug for checkTranslateDialogPanel===================");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x009f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void F(@Nullable Point point) {
        int i10;
        int i11;
        int i12;
        int i13;
        View viewInflate;
        Point point2 = new Point();
        Point point3 = new Point();
        Point point4 = new Point();
        point3.set(point.x, point.y);
        Point point5 = this.f24458A0;
        point2.set(point5.x, point5.y);
        Context context = this.f24508c;
        Ih.o.b(context, point4);
        boolean z4 = this.f24535q0;
        boolean z7 = this.f24544v;
        int iM = m();
        boolean z10 = this.f24514g;
        boolean z11 = this.f24516h;
        s sVar = this.f24459B;
        C3397c c3397c = sVar.b;
        boolean z12 = c3397c != null && (z4 || (!z7 ? !(iM == 2 && (z10 || z11 ? point4.x > point4.y : !((i10 = point3.x) < 394 || i10 <= point3.y))) : !((i11 = point2.x) > (i12 = point2.y) || (i11 >= i12 && iM == 2))));
        int i14 = point.x;
        boolean z13 = c3397c == null || i14 >= 394;
        if (this.f24505a) {
            Log.d("AlertController", "updateDialogPanelLayoutParams isLandScape " + z12);
            Log.d("AlertController", "updateDialogPanelLayoutParams shouldLimitWidth " + z13);
        }
        p pVar = this.f24457A;
        if (!z13) {
            i13 = (sVar.b != null && i14 >= 360) ? i14 <= 394 ? pVar.f24727g : 0 : pVar.f24726f;
        }
        this.f24512f = z12;
        r rVar = new r();
        boolean z14 = this.f24485O0 && C();
        boolean z15 = this.f24514g;
        boolean z16 = this.f24535q0;
        int i15 = this.f24541t0;
        boolean z17 = this.f24505a;
        rVar.f24739a = z14;
        rVar.b = z12;
        rVar.f24740c = z15;
        rVar.d = z16;
        rVar.e = i14;
        rVar.f24741f = i15;
        rVar.f24742g = z17;
        this.f24538s = sVar.a(rVar, pVar);
        this.f24523k0 = false;
        int i16 = C3113a.j.miuix_appcompat_alert_dialog_content;
        if (this.f24485O0 && C()) {
            i16 = C3113a.j.miuix_appcompat_alert_dialog_content_land;
            this.f24523k0 = true;
        }
        if (this.f24536r != i16) {
            this.f24536r = i16;
            DialogParentPanel2 dialogParentPanel2 = this.f24521j0;
            if (dialogParentPanel2 != null) {
                this.f24517h0.removeView(dialogParentPanel2);
            }
            if (this.f24489Q0) {
                Zh.c cVar = Zh.c.b;
                int i17 = this.f24536r;
                Integer numValueOf = Integer.valueOf(i17);
                DialogRootView dialogRootView = this.f24517h0;
                cVar.getClass();
                if (dialogRootView != null) {
                    HashMap<Integer, List<View>> map = cVar.f10630a;
                    List<View> list = map.get(numValueOf);
                    if (list == null || list.isEmpty()) {
                        viewInflate = LayoutInflater.from(context).inflate(i17, (ViewGroup) dialogRootView, false);
                    } else {
                        viewInflate = list.remove(0);
                        if (list.isEmpty()) {
                            map.remove(numValueOf);
                        }
                    }
                } else {
                    viewInflate = null;
                }
                this.f24521j0 = (DialogParentPanel2) viewInflate;
                if (this.f24505a) {
                    Log.w("AlertController", "inflateDialogLayout: parentPanel.getParent = " + this.f24521j0.getParent());
                    Log.w("AlertController", "inflateDialogLayout: mParentPanel.getTag = " + this.f24521j0.getTag());
                }
                DialogParentPanel2 dialogParentPanel22 = this.f24521j0;
                if (dialogParentPanel22 != null && dialogParentPanel22.getParent() != null) {
                    this.f24521j0 = (DialogParentPanel2) LayoutInflater.from(context).inflate(this.f24536r, (ViewGroup) this.f24517h0, false);
                }
            } else {
                this.f24521j0 = (DialogParentPanel2) LayoutInflater.from(context).inflate(this.f24536r, (ViewGroup) this.f24517h0, false);
            }
            this.f24521j0.setIsInTinyScreen(this.b);
            this.f24521j0.setIsDebugEnabled(this.f24505a);
            this.f24521j0.setPanelMaxLimitHeight(l(null));
            this.f24517h0.addView(this.f24521j0);
        }
        this.f24540t = i13;
    }

    public final void G(int i10) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f24519i0.getLayoutParams();
        if (marginLayoutParams.bottomMargin != i10) {
            marginLayoutParams.bottomMargin = i10;
            this.f24519i0.requestLayout();
        }
    }

    public final void H(Resources resources) {
        int dimensionPixelSize = resources.getDimensionPixelSize(C3113a.f.miuix_appcompat_dialog_max_width);
        p pVar = this.f24457A;
        pVar.f24724a = dimensionPixelSize;
        pVar.b = resources.getDimensionPixelSize(C3113a.f.miuix_appcompat_dialog_max_width_land);
        pVar.f24725c = resources.getDimensionPixelSize(C3113a.f.miuix_appcompat_dialog_list_view_margin_bottom);
        pVar.d = resources.getDimensionPixelSize(C3113a.f.miuix_appcompat_dialog_ime_margin);
        pVar.e = resources.getDimensionPixelSize(C3113a.f.fake_landscape_screen_minor_size);
        pVar.f24726f = resources.getDimensionPixelSize(C3113a.f.miuix_appcompat_dialog_width_small_margin);
        pVar.f24727g = resources.getDimensionPixelSize(C3113a.f.miuix_appcompat_dialog_width_margin);
        pVar.f24728h = resources.getDimensionPixelSize(C3113a.f.miuix_appcompat_dialog_freeform_bottom_height_tablet_t);
        pVar.f24729i = resources.getDimensionPixelSize(C3113a.f.miuix_appcompat_dialog_freeform_bottom_height_phone_t);
        pVar.f24730j = resources.getDimensionPixelSize(C3113a.f.miuix_appcompat_dialog_icon_drawable_width_small);
        pVar.f24731k = resources.getDimensionPixelSize(C3113a.f.miuix_appcompat_dialog_icon_drawable_height_small);
    }

    public final void I() {
        Configuration configuration = this.f24508c.getResources().getConfiguration();
        int iMin = (int) ((configuration.densityDpi / 160.0f) * Math.min(configuration.screenWidthDp, configuration.screenHeightDp));
        if (iMin > 0) {
            this.f24541t0 = iMin;
            return;
        }
        Point point = new Point();
        this.f24543u0.getDefaultDisplay().getSize(point);
        this.f24541t0 = Math.min(point.x, point.y);
    }

    @RequiresApi(api = 30)
    public final void J(WindowInsets windowInsets) {
        int i10;
        int i11;
        int i12;
        int i13;
        Rect rect;
        int i14;
        int i15;
        Rect rect2;
        boolean z4;
        int i16;
        int i17;
        if (q() || windowInsets == null) {
            return;
        }
        Insets insets = this.f24476J0 ? windowInsets.getInsets(WindowInsets.Type.systemBars()) : windowInsets.getInsetsIgnoringVisibility(WindowInsets.Type.systemBars());
        Rect rect3 = new Rect();
        if (insets != null) {
            rect3.left = insets.left;
            rect3.top = insets.top;
            rect3.right = insets.right;
            rect3.bottom = insets.bottom;
        }
        Insets insets2 = windowInsets.getInsets(WindowInsets.Type.displayCutout());
        Rect rect4 = this.f24464D0;
        rect4.setEmpty();
        int width = this.f24517h0.getWidth();
        int height = this.f24517h0.getHeight();
        Point point = this.f24458A0;
        if (point.x == 0 || point.y == 0) {
            K();
            width = point.x;
            height = point.y;
        }
        if (insets2 != null && !this.f24544v) {
            rect4.set(insets2.left, insets2.top, insets2.right, insets2.bottom);
        }
        if (this.b) {
            Rect rectK = k(windowInsets, false);
            rect4.set(rectK.left, rectK.top, rectK.right, rectK.bottom);
        }
        Rect rect5 = new Rect();
        rect5.left = Math.max(rect3.left, rect4.left);
        rect5.top = Math.max(rect3.top, rect4.top);
        rect5.right = Math.max(rect3.right, rect4.right);
        rect5.bottom = Math.max(rect3.bottom, rect4.bottom);
        if (this.f24505a) {
            Log.d("AlertController", "updateParentPanelMargin systemBarInsets: " + insets);
            Log.d("AlertController", "updateParentPanelMargin mDisplayCutoutSafeInsets: " + rect4);
            Log.d("AlertController", "updateParentPanelMargin boundInsets = " + rect5);
        }
        Point point2 = new Point(point.x, point.y);
        if (width != 0 && width != point2.x) {
            point2.x = width;
            point2.y = height;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f24521j0.getLayoutParams();
        Point point3 = new Point();
        Point point4 = new Point();
        Point point5 = new Point();
        Context context = this.f24508c;
        Point pointE = Ih.a.e(context);
        boolean z7 = this.f24535q0;
        boolean z10 = this.f24544v;
        int iM = m();
        boolean z11 = this.f24514g;
        Insets insets3 = insets;
        boolean z12 = this.f24516h;
        point3.set(pointE.x, pointE.y);
        Ih.o.b(context, point5);
        float f10 = context.getResources().getDisplayMetrics().densityDpi / 160.0f;
        int i18 = (point2.x - rect5.left) - rect5.right;
        int i19 = (point2.y - rect5.top) - rect5.bottom;
        int iP = Ih.k.p(f10, i18);
        point4.set(iP, Ih.k.p(f10, i19));
        s sVar = this.f24459B;
        boolean z13 = true;
        boolean z14 = sVar.b != null && (z7 || (!z10 ? !(iM == 2 && (z11 || z12 ? point5.x > point5.y : !((i10 = point4.x) < 394 || i10 <= point4.y))) : !((i11 = point3.x) > (i12 = point3.y) || (i11 >= i12 && iM == 2))));
        r rVar = new r();
        boolean z15 = this.f24485O0 && C();
        boolean z16 = this.f24514g;
        boolean z17 = this.f24535q0;
        int i20 = this.f24541t0;
        boolean z18 = this.f24505a;
        rVar.f24739a = z15;
        rVar.b = z14;
        rVar.f24740c = z16;
        rVar.d = z17;
        rVar.e = iP;
        rVar.f24741f = i20;
        rVar.f24742g = z18;
        p pVar = this.f24457A;
        int iA = sVar.a(rVar, pVar);
        q qVar = new q();
        Rect rect6 = new Rect();
        qVar.f24738j = rect6;
        rect6.set(rect5.left, rect5.top, rect5.right, rect5.bottom);
        int paddingLeft = this.f24517h0.getPaddingLeft();
        int paddingRight = this.f24517h0.getPaddingRight();
        int i21 = point.x;
        boolean z19 = this.b;
        boolean z20 = this.f24505a;
        qVar.f24732a = paddingLeft;
        qVar.b = paddingRight;
        qVar.f24733c = width;
        qVar.d = iA;
        qVar.e = iP;
        qVar.f24734f = i18;
        qVar.f24735g = i21;
        qVar.f24736h = z19;
        qVar.f24737i = z20;
        Rect rect7 = new Rect();
        int i22 = -1;
        if (sVar.b == null) {
            i13 = iA;
            rect = rect5;
        } else {
            int iMax = Math.max(qVar.f24735g, qVar.f24733c);
            boolean z21 = qVar.f24732a + qVar.b > 0;
            int i23 = qVar.d;
            int i24 = qVar.e;
            int i25 = i24 < 360 ? pVar.f24726f : i24 <= 394 ? pVar.f24727g : 0;
            if (i23 == -1) {
                i23 = qVar.f24734f - (i25 * 2);
            }
            int i26 = qVar.f24736h ? pVar.f24726f : pVar.d;
            int iMax2 = Math.max(rect6.top, i26);
            int i27 = rect6.left;
            int i28 = rect6.right;
            i13 = iA;
            int i29 = (i27 + i28) / 2;
            int i30 = i23;
            int i31 = (iMax - i23) / 2;
            boolean z22 = i31 < i27 || i31 < i28;
            if (qVar.f24737i) {
                rect = rect5;
                Log.d("IPanelBehavior", "calcPanelPosition: panelPosSpec = " + qVar);
                Log.d("IPanelBehavior", "calcPanelPosition: avoidMoved = " + i29);
                Log.d("IPanelBehavior", "calcPanelPosition: horizontalMargin = " + i25);
                Log.d("IPanelBehavior", "calcPanelPosition: centerBlankSpace = " + i31);
                W.l(new StringBuilder("calcPanelPosition: widthSmallMargin = "), "IPanelBehavior", pVar.f24726f);
            } else {
                rect = rect5;
            }
            if (i29 == 0 || !z22 || z21) {
                i14 = i25;
                i15 = i14;
            } else {
                int i32 = rect6.left;
                int i33 = rect6.right;
                if (i32 > i33) {
                    i14 = i29 + i25;
                    i15 = i25;
                } else if (i32 < i33) {
                    i15 = i29 + i25;
                    i14 = i25;
                } else {
                    i14 = i25;
                    i15 = i14;
                }
                if (qVar.f24737i) {
                    Log.d("IPanelBehavior", "calcPanelPosition: leftMargin = " + i14);
                    Log.d("IPanelBehavior", "calcPanelPosition: rightMargin = " + i15);
                    Log.d("IPanelBehavior", "calcPanelPosition: realRootViewWidth = " + iMax);
                }
            }
            boolean z23 = i31 < i29;
            int i34 = z23 ? qVar.f24734f - (i25 * 2) : i30;
            if (qVar.f24737i) {
                Log.d("IPanelBehavior", "calcPanelPosition: isOverflow = " + z23);
                Log.d("IPanelBehavior", "calcPanelPosition: panelWidth = " + i34);
            }
            rect7.left = i14;
            rect7.top = iMax2;
            rect7.right = i15;
            rect7.bottom = i26;
            i22 = i34;
        }
        layoutParams.width = i22;
        int i35 = rect7.bottom;
        boolean z24 = Ih.k.j(context) && !this.f24544v && C2781b.d(context);
        if ((this.f24544v || z24) && insets3.bottom == 0) {
            Insets insetsF = f(WindowInsets.Type.captionBar());
            int i36 = pVar.f24729i;
            int i37 = insetsF != null ? insetsF.bottom : 0;
            int i38 = i37 == 0 ? i36 + i35 : i35 + i37;
            Insets insets4 = windowInsets.getInsets(WindowInsets.Type.ime());
            if ((insets4 != null ? insets4.bottom : 0) <= 0) {
                i35 = i38;
            }
            rect2 = rect;
        } else {
            boolean z25 = this.b;
            if (z25 && (i17 = rect4.bottom) > 0) {
                rect2 = rect;
            } else if (z25) {
                rect2 = rect;
                i17 = 0;
            } else {
                rect2 = rect;
                i17 = rect2.bottom;
            }
            i35 += i17;
        }
        int i39 = layoutParams.topMargin;
        int i40 = rect7.top;
        if (i39 != i40) {
            layoutParams.topMargin = i40;
            z4 = true;
        } else {
            z4 = false;
        }
        if (layoutParams.bottomMargin != i35) {
            layoutParams.bottomMargin = i35;
            z4 = true;
        }
        int i41 = layoutParams.leftMargin;
        int i42 = rect7.left;
        if (i41 != i42) {
            layoutParams.leftMargin = i42;
            z4 = true;
        }
        int i43 = layoutParams.rightMargin;
        int i44 = rect7.right;
        if (i43 != i44) {
            layoutParams.rightMargin = i44;
            i16 = i13;
            z4 = true;
        } else {
            i16 = i13;
        }
        if (i16 != i22) {
            z4 = true;
        }
        int iL = l(rect2);
        if (iL != this.f24521j0.getPanelMaxLimitHeight()) {
            this.f24521j0.setPanelMaxLimitHeight(iL);
        } else {
            z13 = z4;
        }
        if (z13) {
            this.f24521j0.requestLayout();
        }
    }

    public final void K() {
        boolean z4 = this.b;
        Context context = this.f24508c;
        Ih.n nVarD = z4 ? Ih.a.d(context, null) : Ih.a.d(context, null);
        Point point = this.f24460B0;
        Point point2 = nVarD.d;
        point.x = point2.x;
        point.y = point2.y;
        Point point3 = this.f24458A0;
        Point point4 = nVarD.f3835c;
        point3.x = point4.x;
        point3.y = point4.y;
        if (this.f24505a) {
            Log.d("AlertController", "updateRootViewSize mRootViewSizeDp " + point + " mRootViewSize " + point3);
        }
    }

    public final void L() {
        int iM = m();
        if (this.f24533p0 != iM) {
            this.f24533p0 = iM;
            AlertDialog alertDialog = this.d;
            Activity activityF = alertDialog.f();
            Window window = this.e;
            if (activityF == null) {
                i = m() == 2 ? 2 : 1;
                if (window.getAttributes().layoutInDisplayCutoutMode != i) {
                    window.getAttributes().layoutInDisplayCutoutMode = i;
                    View decorView = window.getDecorView();
                    if (alertDialog.isShowing() && decorView.isAttachedToWindow()) {
                        this.f24543u0.updateViewLayout(window.getDecorView(), window.getAttributes());
                        return;
                    }
                    return;
                }
                return;
            }
            int i10 = activityF.getWindow().getAttributes().layoutInDisplayCutoutMode;
            if (i10 != 0) {
                i = i10;
            } else if (iM == 2) {
                i = 2;
            }
            if (window.getAttributes().layoutInDisplayCutoutMode != i) {
                window.getAttributes().layoutInDisplayCutoutMode = i;
                View decorView2 = window.getDecorView();
                if (alertDialog.isShowing() && decorView2.isAttachedToWindow()) {
                    this.f24543u0.updateViewLayout(window.getDecorView(), window.getAttributes());
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(DialogButtonPanel dialogButtonPanel, int i10) {
        int height;
        int buttonFullyVisibleHeight = dialogButtonPanel.getButtonFullyVisibleHeight();
        ViewGroup viewGroup = (ViewGroup) this.f24521j0.findViewById(C3113a.h.topPanel);
        int height2 = viewGroup != null ? viewGroup.getHeight() : 0;
        Context context = this.f24508c;
        int i11 = Ih.a.e(context).y;
        boolean z4 = Ih.k.e(context) == 2;
        o oVar = new o();
        oVar.f24717a = 0;
        oVar.b = 0;
        oVar.f24718c = 0;
        oVar.d = 0;
        int height3 = dialogButtonPanel.getHeight();
        boolean z7 = this.b;
        int iM = m();
        int i12 = this.f24460B0.y;
        boolean z10 = this.f24528n != null;
        oVar.f24717a = buttonFullyVisibleHeight;
        oVar.b = height3;
        oVar.f24718c = i11;
        oVar.d = height2;
        oVar.e = z7;
        oVar.f24719f = iM;
        oVar.f24720g = i10;
        oVar.f24721h = i12;
        oVar.f24722i = z4;
        oVar.f24723j = z10;
        if (this.f24505a) {
            Log.d("AlertController", "buttonNeedScrollable: buttonScrollSpec = " + oVar);
        }
        DialogParentPanel2 dialogParentPanel2 = this.f24521j0;
        if (dialogParentPanel2 != null && viewGroup != null && !this.f24523k0 && (height = dialogParentPanel2.getHeight()) != 0) {
            int paddingTop = this.f24521j0.getPaddingTop();
            int paddingBottom = this.f24521j0.getPaddingBottom();
            int height4 = viewGroup.getHeight();
            int height5 = dialogButtonPanel.getHeight();
            ViewGroup.LayoutParams layoutParams = dialogButtonPanel.getLayoutParams();
            int i13 = layoutParams instanceof ViewGroup.MarginLayoutParams ? ((ViewGroup.MarginLayoutParams) layoutParams).topMargin : 0;
            if (this.f24505a) {
                StringBuilder sbB = C0589l2.b(height4, height5, "ifNeedMoveButtonToContentPanel: topPanelHeight = ", ", buttonPanelHeight = ", ", buttonPanelMarginTop = ");
                androidx.concurrent.futures.a.h(sbB, i13, ", parentPanelPaddingTop = ", paddingTop, ", parentPanelPaddingBottom = ");
                sbB.append(paddingBottom);
                sbB.append(", parentPanelHeight = ");
                sbB.append(height);
                Log.d("AlertController", sbB.toString());
            }
            if (height4 + height5 + i13 + paddingTop + paddingBottom <= height) {
            }
        } else {
            if (this.f24459B.f24743a == null || oVar.f24717a <= 0) {
                return false;
            }
            float fMax = Math.max(oVar.f24718c, 1);
            float fMax2 = (Math.max(oVar.b, oVar.f24717a) * 1.0f) / fMax;
            float f10 = (oVar.d * 1.0f) / fMax;
            boolean z11 = oVar.e;
            boolean z12 = z11 && oVar.f24719f == 2;
            boolean z13 = !oVar.f24723j && (z11 || oVar.f24721h <= 480) && oVar.f24720g >= 3;
            boolean z14 = oVar.f24722i;
            float f11 = z14 ? 0.3f : 0.4f;
            float f12 = z14 ? 0.35f : 0.45f;
            if (fMax2 < f11 && f10 < f12 && !z13 && !z12) {
                return false;
            }
        }
        return true;
    }

    public final void e(h hVar) {
        int i10 = Build.VERSION.SDK_INT;
        Window window = this.e;
        if (i10 >= 30 && this.f24501W0) {
            window.getDecorView().setWindowInsetsAnimationCallback(null);
            window.getDecorView().setOnApplyWindowInsetsListener(null);
            this.f24501W0 = false;
        }
        if (this.f24521j0 == null) {
            if (hVar != null) {
                hVar.end();
                return;
            }
            return;
        }
        if (this.f24519i0 != null) {
            G(0);
        }
        if (!this.f24521j0.isAttachedToWindow()) {
            Log.d("AlertController", "dialog is not attached to window when dismiss is invoked");
            try {
                this.d.j();
                return;
            } catch (IllegalArgumentException e) {
                Log.wtf("AlertController", "Not catch the dialog will throw the illegalArgumentException (In Case cause the crash , we expect it should be caught)", e);
                return;
            }
        }
        View currentFocus = window.getCurrentFocus();
        if (currentFocus != null) {
            currentFocus.clearFocus();
        }
        if (q()) {
            o();
        } else {
            int i11 = Ih.a.d(this.f24508c, null).f3837g;
            if ((i11 & 8192) != 0 || (i11 & 4096) != 0) {
                o();
            }
        }
        this.f24515g0.a(this.f24521j0, q(), this.f24519i0, hVar);
    }

    public final Insets f(int i10) {
        WindowInsets rootWindowInsets;
        Activity activityF = this.d.f();
        if (activityF == null || Build.VERSION.SDK_INT < 30 || (rootWindowInsets = activityF.getWindow().getDecorView().getRootWindowInsets()) == null) {
            return null;
        }
        return rootWindowInsets.getInsets(i10);
    }

    public final Point h() {
        int rotation;
        Point point = new Point();
        Point point2 = this.f24460B0;
        int i10 = point2.x;
        int i11 = point2.y;
        Rect rect = new Rect();
        if (Build.VERSION.SDK_INT >= 30) {
            rect = new Rect();
            WindowInsets rootWindowInsets = this.f24517h0.getRootWindowInsets();
            if (rootWindowInsets != null) {
                Insets insetsIgnoringVisibility = rootWindowInsets.getInsetsIgnoringVisibility(WindowInsets.Type.navigationBars());
                rect.set(insetsIgnoringVisibility.left, insetsIgnoringVisibility.top, insetsIgnoringVisibility.right, insetsIgnoringVisibility.bottom);
                t(rect);
            } else {
                Insets insetsF = f(WindowInsets.Type.navigationBars());
                if (insetsF != null) {
                    rect.set(insetsF.left, insetsF.top, insetsF.right, insetsF.bottom);
                    t(rect);
                } else {
                    Context context = this.f24508c;
                    if (Ih.a.f3791i == -1) {
                        synchronized (Ih.a.f3788f) {
                            try {
                                if (Ih.a.f3791i == -1) {
                                    Ih.a.f3791i = Ih.k.f(context);
                                    Ih.a.f3792j = (int) (Ih.a.f3791i / (context.getResources().getConfiguration().densityDpi / 160.0f));
                                }
                            } finally {
                            }
                        }
                    }
                    int i12 = Ih.a.f3792j;
                    try {
                        rotation = this.f24508c.getDisplay().getRotation();
                    } catch (Exception e) {
                        Log.e("AlertController", "context is not associated display info, please check the type of context, the exception info = " + Log.getStackTraceString(e));
                        WindowManager windowManager = this.f24543u0;
                        Display defaultDisplay = windowManager != null ? windowManager.getDefaultDisplay() : null;
                        rotation = defaultDisplay != null ? defaultDisplay.getRotation() : 0;
                    }
                    if (rotation == 1) {
                        rect.right = i12;
                    } else if (rotation == 2) {
                        rect.top = i12;
                    } else if (rotation != 3) {
                        rect.bottom = i12;
                    } else {
                        rect.left = i12;
                    }
                }
            }
        }
        if (this.b) {
            Rect rectK = k(null, true);
            i10 -= rectK.left + rectK.right;
            i11 -= rectK.top + rectK.bottom;
        } else if (Build.VERSION.SDK_INT >= 30 && !p()) {
            Insets insetsF2 = f(WindowInsets.Type.displayCutout());
            if (insetsF2 != null) {
                Rect rect2 = new Rect(insetsF2.left, insetsF2.top, insetsF2.right, insetsF2.bottom);
                t(rect2);
                i10 -= rect2.left + rect2.right;
                i11 -= rect2.top + rect2.bottom;
            }
            if (this.f24505a) {
                Log.d("AlertController", "getAvailableWindowSizeDp: cutoutInsets = " + insetsF2);
            }
        }
        int i13 = i10 - (rect.left + rect.right);
        int i14 = i11 - (rect.top + rect.bottom);
        point.x = i13;
        point.y = i14;
        return point;
    }

    public final int i() {
        int[] iArr = new int[2];
        this.f24521j0.getLocationInWindow(iArr);
        if (this.f24542u == -1) {
            this.f24542u = this.f24457A.d;
        }
        Window window = this.e;
        int height = window.getDecorView().getHeight();
        int height2 = this.f24521j0.getHeight();
        int iMax = iArr[1];
        int i10 = Build.VERSION.SDK_INT;
        WindowInsets rootWindowInsets = window.getDecorView().getRootWindowInsets();
        boolean zIsVisible = (rootWindowInsets == null || i10 < 30) ? false : rootWindowInsets.isVisible(WindowInsets.Type.ime());
        if (q() && p() && zIsVisible && (iMax = Math.max(0, (height - height2) / 2)) == 0) {
            iMax = iArr[1];
        }
        return (height - (iMax + height2)) - this.f24542u;
    }

    public final void j() {
        Display defaultDisplay;
        if (this.b) {
            try {
                if (Build.VERSION.SDK_INT >= 30) {
                    defaultDisplay = this.f24508c.getDisplay();
                } else {
                    WindowManager windowManager = this.f24543u0;
                    defaultDisplay = windowManager != null ? windowManager.getDefaultDisplay() : null;
                }
                if (defaultDisplay != null) {
                    this.f24548x = (DisplayCutout) Ci.a.d(defaultDisplay.getClass(), "getFlipFoldedCutout", new Class[0]).invoke(defaultDisplay, null);
                } else {
                    this.f24548x = null;
                }
            } catch (Exception unused) {
                s("getFlipCutout", "can't reflect from display to query cutout");
                this.f24548x = null;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0103  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Rect k(@Nullable WindowInsets windowInsets, boolean z4) {
        DisplayCutout cutout;
        DisplayCutout cutout2;
        Rect rect = new Rect();
        if (Build.VERSION.SDK_INT >= 30) {
            if (windowInsets != null) {
                Insets insets = windowInsets.getInsets(WindowInsets.Type.displayCutout());
                rect.set(insets.left, insets.top, insets.right, insets.bottom);
                if (z4) {
                    t(rect);
                }
            } else {
                rect = new Rect();
                Insets insetsF = f(WindowInsets.Type.displayCutout());
                if (insetsF != null) {
                    rect.set(insetsF.left, insetsF.top, insetsF.right, insetsF.bottom);
                    s("getDisplayCutout", "get cutout from host, cutout = " + rect.flattenToString());
                } else {
                    int i10 = this.e.getAttributes().type;
                    boolean z7 = i10 == 2038 || i10 == 2003;
                    if (!this.b || (!(z7 || this.f24474I0) || this.f24548x == null)) {
                        try {
                            cutout = this.f24508c.getDisplay().getCutout();
                            s("getCutoutSafely", "get displayCutout from context = " + cutout);
                        } catch (Exception e) {
                            Log.e("AlertController", "context is not associated display info, please check the type of context, the exception info = " + Log.getStackTraceString(e));
                            WindowManager windowManager = this.f24543u0;
                            cutout = null;
                            Display defaultDisplay = windowManager != null ? windowManager.getDefaultDisplay() : null;
                            if (defaultDisplay != null) {
                                cutout2 = defaultDisplay.getCutout();
                            }
                            rect.left = cutout2 == null ? cutout2.getSafeInsetLeft() : 0;
                            rect.top = cutout2 == null ? cutout2.getSafeInsetTop() : 0;
                            rect.right = cutout2 == null ? cutout2.getSafeInsetRight() : 0;
                            rect.bottom = cutout2 != null ? cutout2.getSafeInsetBottom() : 0;
                            if (z4) {
                            }
                            return rect;
                        }
                        cutout2 = cutout;
                    } else {
                        s("getCutoutSafely", "show system alert in flip, use displayCutout by reflect, displayCutout = " + this.f24548x);
                        cutout2 = this.f24548x;
                    }
                    rect.left = cutout2 == null ? cutout2.getSafeInsetLeft() : 0;
                    rect.top = cutout2 == null ? cutout2.getSafeInsetTop() : 0;
                    rect.right = cutout2 == null ? cutout2.getSafeInsetRight() : 0;
                    rect.bottom = cutout2 != null ? cutout2.getSafeInsetBottom() : 0;
                }
                if (z4) {
                    t(rect);
                }
            }
        }
        return rect;
    }

    public final int l(@Nullable Rect rect) {
        int i10;
        int i11;
        int i12;
        int i13;
        Context context = this.f24508c;
        int i14 = Ih.a.e(context).y;
        boolean z4 = this.b;
        p pVar = this.f24457A;
        int i15 = z4 ? pVar.f24726f : pVar.d;
        if (rect != null) {
            i10 = rect.top;
            i11 = rect.bottom;
        } else if (Build.VERSION.SDK_INT >= 30) {
            Insets insetsF = f(WindowInsets.Type.systemBars());
            int i16 = insetsF != null ? insetsF.top : 0;
            i11 = insetsF != null ? insetsF.bottom : 0;
            i10 = i16;
        } else {
            i10 = 0;
            i11 = 0;
        }
        int iMax = (i14 - Math.max(i10, i15)) - (i11 + i15);
        if (this.f24505a) {
            StringBuilder sb2 = new StringBuilder("getPanelMaxLimitHeight: boundInset = ");
            sb2.append(rect);
            sb2.append(", topInset = ");
            sb2.append(i10);
            sb2.append(", bottomInset = ");
            androidx.concurrent.futures.a.h(sb2, i11, ", windowHeight = ", i14, ", verticalMargin = ");
            sb2.append(i15);
            sb2.append(", panelMaxLimitHeight = ");
            sb2.append(iMax);
            Log.d("AlertController", sb2.toString());
        }
        if (this.f24544v) {
            if (rect != null) {
                i13 = rect.top;
                i12 = rect.bottom;
            } else {
                i12 = 0;
                i13 = 0;
            }
            boolean z7 = i13 == 0 || i12 == 0;
            if (Build.VERSION.SDK_INT >= 30 && z7) {
                Insets insetsF2 = f(WindowInsets.Type.captionBar());
                i13 = insetsF2 != null ? insetsF2.top : 0;
                i12 = insetsF2 != null ? insetsF2.bottom : 0;
            }
            if (i13 == 0) {
                i13 = q() ? pVar.f24728h : pVar.f24729i + pVar.d;
            }
            if (i12 == 0) {
                i12 = q() ? pVar.f24728h : pVar.f24729i + pVar.d;
            }
            iMax = i14 - (i13 + i12);
        }
        return this.b ? i14 - (Math.max(i10, Ih.a.c(context)) + i15) : iMax;
    }

    public final int m() {
        WindowManager windowManager = this.f24543u0;
        if (windowManager == null) {
            return 0;
        }
        int rotation = windowManager.getDefaultDisplay().getRotation();
        return (rotation == 1 || rotation == 3) ? 2 : 1;
    }

    public final int n() {
        Button button = this.f24463D;
        int i10 = 1;
        if (button == null) {
            i10 = 1 ^ (TextUtils.isEmpty(this.f24465E) ? 1 : 0);
        } else if (button.getVisibility() != 0) {
            i10 = 0;
        }
        Button button2 = this.f24469G;
        if (button2 == null ? !TextUtils.isEmpty(this.f24471H) : button2.getVisibility() == 0) {
            i10++;
        }
        Button button3 = this.f24475J;
        if (button3 == null ? !TextUtils.isEmpty(this.f24477K) : button3.getVisibility() == 0) {
            i10++;
        }
        ArrayList arrayList = this.f24480M;
        if (arrayList != null && !arrayList.isEmpty()) {
            Iterator it = this.f24480M.iterator();
            while (it.hasNext()) {
                GroupButton groupButton = ((ButtonInfo) it.next()).mButton;
                if (groupButton == null || groupButton.getVisibility() == 0) {
                    i10++;
                }
            }
        }
        return i10;
    }

    public final void o() {
        InputMethodManager inputMethodManager = (InputMethodManager) ContextCompat.getSystemService(this.f24508c, InputMethodManager.class);
        if (inputMethodManager != null) {
            inputMethodManager.hideSoftInputFromWindow(this.f24521j0.getWindowToken(), 0);
        }
    }

    public final boolean p() {
        return this.f24481M0 && Build.VERSION.SDK_INT >= 30;
    }

    public final boolean q() {
        return C2780a.b || this.f24514g;
    }

    public final boolean r() {
        float f10;
        int i10;
        int i11 = C3113a.c.dialogListPreferredItemHeight;
        Context context = this.f24508c;
        int iF = Zh.d.f(context, i11);
        int count = this.f24502X.getCount() * iF;
        boolean z4 = Ih.k.e(context) == 2;
        boolean zE = Ih.o.e(context);
        boolean z7 = this.b || this.f24544v;
        Point pointB = Ih.a.b(context);
        int iQ = Ih.k.q(context, pointB.y);
        if (z7) {
            i10 = pointB.y;
        } else if (!zE && iQ < 500) {
            f10 = pointB.y * 0.9f;
            i10 = (int) f10;
        } else {
            int i12 = pointB.y;
            f10 = i12 * 0.7f;
            i10 = (int) f10;
        }
        if (this.f24505a) {
            StringBuilder sbB = C0589l2.b(count, iF, "listViewIsNeedFullScroll: itemsMinHeight = ", ", singleItemMinHeight = ", ", panelMaxHeight = ");
            sbB.append(i10);
            Log.i("AlertController", sbB.toString());
        }
        if (!z4 || i10 <= 0) {
            return count > ((int) (((float) this.f24458A0.y) * 0.35f));
        }
        float f11 = (count * 1.0f) / i10;
        if (this.f24505a) {
            Log.i("AlertController", "listViewIsNeedFullScroll: radioInMaxHeight = " + f11);
        }
        return f11 >= 0.3f;
    }

    public final void s(String str, String str2) {
        if (this.f24505a) {
            Log.d("AlertController", str + ": " + str2);
        }
    }

    public final void t(Rect rect) {
        float f10 = this.f24508c.getResources().getDisplayMetrics().densityDpi / 160.0f;
        rect.left = Ih.k.p(f10, rect.left);
        rect.top = Ih.k.p(f10, rect.top);
        rect.right = Ih.k.p(f10, rect.right);
        rect.bottom = Ih.k.p(f10, rect.bottom);
    }

    public final void u() {
        int iF = Zh.d.f(this.f24508c, C3113a.c.dialogListPreferredItemHeight);
        int i10 = (((int) (this.f24458A0.y * 0.35f)) / iF) * iF;
        this.f24528n.setMinimumHeight(i10);
        ViewGroup.LayoutParams layoutParams = this.f24528n.getLayoutParams();
        layoutParams.height = i10;
        this.f24528n.setLayoutParams(layoutParams);
    }

    public final void x(int i10, CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        Handler handler = this.f24513f0;
        Message messageObtainMessage = onClickListener != null ? handler.obtainMessage(i10, onClickListener) : null;
        if (messageObtainMessage != null && messageObtainMessage.getTarget() == null) {
            messageObtainMessage.setTarget(handler);
        }
        if (i10 == -3) {
            this.f24477K = charSequence;
            this.L = messageObtainMessage;
        } else if (i10 == -2) {
            this.f24471H = charSequence;
            this.f24473I = messageObtainMessage;
        } else {
            if (i10 != -1) {
                throw new IllegalArgumentException("Button does not exist");
            }
            this.f24465E = charSequence;
            this.f24467F = messageObtainMessage;
        }
    }

    public final void y(ViewGroup viewGroup) {
        CharSequence charSequence;
        this.f24494T = (TextView) viewGroup.findViewById(C3113a.h.message);
        this.f24496U = (TextView) viewGroup.findViewById(C3113a.h.comment);
        TextView textView = this.f24494T;
        if (textView == null || (charSequence = this.f24524l) == null) {
            w(viewGroup);
            return;
        }
        textView.setText(charSequence);
        TextView textView2 = this.f24496U;
        if (textView2 != null) {
            CharSequence charSequence2 = this.f24526m;
            if (charSequence2 != null) {
                textView2.setText(charSequence2);
            } else {
                textView2.setVisibility(8);
            }
        }
    }

    public final boolean z(FrameLayout frameLayout) {
        View view = this.f24534q;
        View viewInflate = null;
        if (view != null && view.getParent() != null) {
            w(this.f24534q);
            this.f24534q = null;
        }
        View view2 = this.f24530o;
        if (view2 != null) {
            viewInflate = view2;
        } else if (this.f24532p != 0) {
            viewInflate = LayoutInflater.from(this.f24508c).inflate(this.f24532p, (ViewGroup) frameLayout, false);
            this.f24534q = viewInflate;
        }
        boolean z4 = viewInflate != null;
        Window window = this.e;
        if (z4 && c(viewInflate)) {
            window.clearFlags(131072);
        } else {
            window.setFlags(131072, 131072);
        }
        if (this.f24520j && viewInflate != null && !q() && !p() && c(viewInflate)) {
            window.setWindowAnimations(C3113a.l.Animation_Dialog_ExistIme);
        }
        if (z4) {
            v(viewInflate, frameLayout);
        } else {
            w(frameLayout);
        }
        return z4;
    }

    public static class ButtonInfo {
        private GroupButton mButton;
        private Message mMsg;
        private final DialogInterface.OnClickListener mOnClickListener;
        private final int mStyle;
        private final CharSequence mText;
        private final int mWhich;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public ButtonInfo(CharSequence charSequence, int i10, Message message) {
            this.mText = charSequence;
            this.mStyle = i10;
            this.mMsg = message;
            this.mOnClickListener = null;
            this.mWhich = 0;
        }

        public ButtonInfo(CharSequence charSequence, int i10, DialogInterface.OnClickListener onClickListener, int i11) {
            this.mText = charSequence;
            this.mStyle = i10;
            this.mMsg = null;
            this.mOnClickListener = onClickListener;
            this.mWhich = i11;
        }
    }
}
