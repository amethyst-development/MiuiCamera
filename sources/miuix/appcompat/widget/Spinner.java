package miuix.appcompat.widget;

import A.RunnableC0532a0;
import A.S3;
import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.SpinnerAdapter;
import android.widget.ThemedSpinnerAdapter;
import androidx.annotation.DrawableRes;
import androidx.annotation.Nullable;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.view.ContextThemeWrapper;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import miuix.appcompat.app.AlertDialog;
import miuix.appcompat.app.u;
import miuix.preference.DropDownPreference;
import miuix.view.HapticCompat;
import oh.C3113a;
import ph.C3166a;
import ri.C3283b;
import uh.C3431a;
import uh.C3432b;
import ui.C3440h;

/* JADX INFO: loaded from: classes6.dex */
public class Spinner extends android.widget.Spinner {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Field f25567k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f25568a;
    public SpinnerAdapter b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f25569c;
    public final j d;
    public float e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f25570f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f25571g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f25572h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Rect f25573i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public h f25574j;

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f25575a;

        public class a implements Parcelable.Creator<SavedState> {
            /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
            @Override // android.os.Parcelable.Creator
            public final SavedState createFromParcel(Parcel parcel) {
                SavedState savedState = new SavedState(parcel);
                savedState.f25575a = parcel.readByte() != 0;
                return savedState;
            }

            /* JADX DEBUG: Return type fixed from 'java.lang.Object[]' to match base method */
            @Override // android.os.Parcelable.Creator
            public final SavedState[] newArray(int i10) {
                return new SavedState[i10];
            }
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeByte(this.f25575a ? (byte) 1 : (byte) 0);
        }
    }

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AdapterView.OnItemSelectedListener f25576a;

        /* JADX DEBUG: Incorrect args count in method signature: ()V */
        public a(AdapterView.OnItemSelectedListener onItemSelectedListener) {
            this.f25576a = onItemSelectedListener;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Spinner spinner = Spinner.this;
            if (spinner.f25570f >= 0 && spinner.getAdapter() != null && spinner.f25570f < spinner.getAdapter().getCount()) {
                spinner.setSelection(spinner.f25570f);
            }
            if (spinner.getOnItemSelectedListener() == null) {
                spinner.setOnItemSelectedListener(this.f25576a);
            }
        }
    }

    public class b implements ViewTreeObserver.OnGlobalLayoutListener {
        public b() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            Spinner spinner = Spinner.this;
            if (!spinner.d.isShowing()) {
                spinner.d.show(spinner.getTextDirection(), spinner.getTextAlignment());
            }
            ViewTreeObserver viewTreeObserver = spinner.getViewTreeObserver();
            if (viewTreeObserver != null) {
                viewTreeObserver.removeOnGlobalLayoutListener(this);
            }
        }
    }

    public class c implements j, DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public AlertDialog f25578a;
        public e b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public CharSequence f25579c;
        public DialogInterface.OnClickListener d;

        public class a implements DialogInterface.OnDismissListener {
            public a() {
            }

            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                Spinner spinner = Spinner.this;
                Field field = Spinner.f25567k;
                spinner.setActivated(false);
                h hVar = spinner.f25574j;
                if (hVar != null) {
                    ((DropDownPreference.d) hVar).f26249a.itemView.setActivated(false);
                }
            }
        }

        public c() {
        }

        @Override // miuix.appcompat.widget.Spinner.j
        public final void a() {
            Log.e("Spinner", "Cannot set horizontal (original) offset for MODE_DIALOG, ignoring");
        }

        @Override // miuix.appcompat.widget.Spinner.j
        @Deprecated
        public final void b(int i10, int i11) {
            show(i10, i11);
        }

        @Override // miuix.appcompat.widget.Spinner.j
        public final void c(int i10) {
        }

        @Override // miuix.appcompat.widget.Spinner.j
        public final void dismiss() {
            AlertDialog alertDialog = this.f25578a;
            if (alertDialog != null) {
                alertDialog.dismiss();
                this.f25578a = null;
            }
        }

        @Override // miuix.appcompat.widget.Spinner.j
        public final Drawable getBackground() {
            return null;
        }

        @Override // miuix.appcompat.widget.Spinner.j
        public final CharSequence getHintText() {
            return this.f25579c;
        }

        @Override // miuix.appcompat.widget.Spinner.j
        public final int getHorizontalOffset() {
            return 0;
        }

        @Override // miuix.appcompat.widget.Spinner.j
        public final int getVerticalOffset() {
            return 0;
        }

        @Override // miuix.appcompat.widget.Spinner.j
        public final boolean isShowing() {
            AlertDialog alertDialog = this.f25578a;
            return alertDialog != null && alertDialog.isShowing();
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i10) {
            Spinner spinner = Spinner.this;
            spinner.setSelection(i10);
            HapticCompat.performHapticFeedback(spinner, miuix.view.g.f26614o);
            if (spinner.getOnItemClickListener() != null) {
                spinner.performItemClick(null, i10, this.b.getItemId(i10));
            }
            DialogInterface.OnClickListener onClickListener = this.d;
            if (onClickListener != null) {
                onClickListener.onClick(dialogInterface, i10);
            }
            AlertDialog alertDialog = this.f25578a;
            if (alertDialog != null) {
                alertDialog.dismiss();
                this.f25578a = null;
            }
        }

        @Override // miuix.appcompat.widget.Spinner.j
        public final void setBackgroundDrawable(Drawable drawable) {
            Log.e("Spinner", "Cannot set popup background for MODE_DIALOG, ignoring");
        }

        @Override // miuix.appcompat.widget.Spinner.j
        public final void setHorizontalOffset(int i10) {
            Log.e("Spinner", "Cannot set horizontal offset for MODE_DIALOG, ignoring");
        }

        @Override // miuix.appcompat.widget.Spinner.j
        public final void setPromptText(CharSequence charSequence) {
            this.f25579c = charSequence;
        }

        @Override // miuix.appcompat.widget.Spinner.j
        public final void setVerticalOffset(int i10) {
            Log.e("Spinner", "Cannot set vertical offset for MODE_DIALOG, ignoring");
        }

        @Override // miuix.appcompat.widget.Spinner.j
        public final void show(int i10, int i11) {
            if (this.b == null) {
                return;
            }
            Spinner spinner = Spinner.this;
            AlertDialog.a aVar = new AlertDialog.a(spinner.getPopupContext());
            CharSequence charSequence = this.f25579c;
            if (charSequence != null) {
                aVar.I(charSequence);
            }
            aVar.F(this.b, spinner.getSelectedItemPosition(), this);
            aVar.x(new a());
            AlertDialog alertDialogA = aVar.a();
            this.f25578a = alertDialogA;
            ListView listView = alertDialogA.getListView();
            listView.setTextDirection(i10);
            listView.setTextAlignment(i11);
            this.f25578a.show();
        }
    }

    public static class d extends e {
    }

    public static class e implements ListAdapter, SpinnerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final SpinnerAdapter f25581a;
        public final ListAdapter b;

        public e(@Nullable SpinnerAdapter spinnerAdapter, @Nullable Resources.Theme theme) {
            this.f25581a = spinnerAdapter;
            if (spinnerAdapter instanceof ListAdapter) {
                this.b = (ListAdapter) spinnerAdapter;
            }
            if (theme != null) {
                if (spinnerAdapter instanceof ThemedSpinnerAdapter) {
                    ThemedSpinnerAdapter themedSpinnerAdapter = (ThemedSpinnerAdapter) spinnerAdapter;
                    if (themedSpinnerAdapter.getDropDownViewTheme() != theme) {
                        themedSpinnerAdapter.setDropDownViewTheme(theme);
                        return;
                    }
                    return;
                }
                if (spinnerAdapter instanceof androidx.appcompat.widget.ThemedSpinnerAdapter) {
                    androidx.appcompat.widget.ThemedSpinnerAdapter themedSpinnerAdapter2 = (androidx.appcompat.widget.ThemedSpinnerAdapter) spinnerAdapter;
                    if (themedSpinnerAdapter2.getDropDownViewTheme() == null) {
                        themedSpinnerAdapter2.setDropDownViewTheme(theme);
                    }
                }
            }
        }

        @Override // android.widget.ListAdapter
        public final boolean areAllItemsEnabled() {
            ListAdapter listAdapter = this.b;
            if (listAdapter != null) {
                return listAdapter.areAllItemsEnabled();
            }
            return true;
        }

        @Override // android.widget.Adapter
        public final int getCount() {
            SpinnerAdapter spinnerAdapter = this.f25581a;
            if (spinnerAdapter == null) {
                return 0;
            }
            return spinnerAdapter.getCount();
        }

        @Override // android.widget.SpinnerAdapter
        public final View getDropDownView(int i10, View view, ViewGroup viewGroup) {
            SpinnerAdapter spinnerAdapter = this.f25581a;
            if (spinnerAdapter == null) {
                return null;
            }
            return spinnerAdapter.getDropDownView(i10, view, viewGroup);
        }

        @Override // android.widget.Adapter
        public final Object getItem(int i10) {
            SpinnerAdapter spinnerAdapter = this.f25581a;
            if (spinnerAdapter == null) {
                return null;
            }
            return spinnerAdapter.getItem(i10);
        }

        @Override // android.widget.Adapter
        public final long getItemId(int i10) {
            SpinnerAdapter spinnerAdapter = this.f25581a;
            if (spinnerAdapter == null) {
                return -1L;
            }
            return spinnerAdapter.getItemId(i10);
        }

        @Override // android.widget.Adapter
        public final int getItemViewType(int i10) {
            return 0;
        }

        @Override // android.widget.Adapter
        public View getView(int i10, View view, ViewGroup viewGroup) {
            View dropDownView = getDropDownView(i10, view, viewGroup);
            if (view == null) {
                Zh.b.a(dropDownView);
            }
            SpinnerAdapter spinnerAdapter = this.f25581a;
            if (spinnerAdapter instanceof C3432b) {
                C3432b c3432b = (C3432b) spinnerAdapter;
                c3432b.getClass();
                dropDownView.setAccessibilityDelegate(new C3431a(c3432b, i10));
            } else if (spinnerAdapter instanceof ArrayAdapter) {
                dropDownView.setAccessibilityDelegate(new miuix.appcompat.widget.a());
            }
            return dropDownView;
        }

        @Override // android.widget.Adapter
        public final int getViewTypeCount() {
            return 1;
        }

        @Override // android.widget.Adapter
        public final boolean hasStableIds() {
            SpinnerAdapter spinnerAdapter = this.f25581a;
            return spinnerAdapter != null && spinnerAdapter.hasStableIds();
        }

        @Override // android.widget.Adapter
        public final boolean isEmpty() {
            return getCount() == 0;
        }

        @Override // android.widget.ListAdapter
        public final boolean isEnabled(int i10) {
            ListAdapter listAdapter = this.b;
            if (listAdapter != null) {
                return listAdapter.isEnabled(i10);
            }
            return true;
        }

        @Override // android.widget.Adapter
        public final void registerDataSetObserver(DataSetObserver dataSetObserver) {
            SpinnerAdapter spinnerAdapter = this.f25581a;
            if (spinnerAdapter != null) {
                spinnerAdapter.registerDataSetObserver(dataSetObserver);
            }
        }

        @Override // android.widget.Adapter
        public final void unregisterDataSetObserver(DataSetObserver dataSetObserver) {
            SpinnerAdapter spinnerAdapter = this.f25581a;
            if (spinnerAdapter != null) {
                spinnerAdapter.unregisterDataSetObserver(dataSetObserver);
            }
        }
    }

    public static class f extends e {
        @Override // miuix.appcompat.widget.Spinner.e, android.widget.Adapter
        public final View getView(int i10, View view, ViewGroup viewGroup) {
            View view2 = super.getView(i10, view, viewGroup);
            Zh.e.a(i10, view2, getCount());
            return view2;
        }
    }

    public class g extends C3440h implements j {

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        public CharSequence f25582i0;

        /* JADX INFO: renamed from: j0, reason: collision with root package name */
        public Object f25583j0;

        /* JADX INFO: renamed from: k0, reason: collision with root package name */
        public View f25584k0;

        /* JADX INFO: renamed from: l0, reason: collision with root package name */
        public AdapterView.OnItemClickListener f25585l0;

        public class a implements AdapterView.OnItemClickListener {
            public a() {
            }

            /* JADX WARN: Type inference failed for: r4v4, types: [android.widget.Adapter, java.lang.Object] */
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
                g gVar = g.this;
                Spinner.this.setSelection(i10);
                Spinner spinner = Spinner.this;
                spinner.getClass();
                HapticCompat.d(miuix.view.g.f26597A, spinner, miuix.view.g.f26610k);
                if (spinner.getOnItemClickListener() != null) {
                    spinner.performItemClick(view, i10, gVar.f25583j0.getItemId(i10));
                }
                gVar.h();
                spinner.postDelayed(new S3(this, 3), 60L);
                AdapterView.OnItemClickListener onItemClickListener = gVar.f25585l0;
                if (onItemClickListener != null) {
                    onItemClickListener.onItemClick(adapterView, view, i10, j10);
                }
            }
        }

        public class b implements PopupWindow.OnDismissListener {
            public b() {
            }

            @Override // android.widget.PopupWindow.OnDismissListener
            public final void onDismiss() {
                Spinner spinner = Spinner.this;
                Field field = Spinner.f25567k;
                spinner.setActivated(false);
                h hVar = spinner.f25574j;
                if (hVar != null) {
                    ((DropDownPreference.d) hVar).f26249a.itemView.setActivated(false);
                }
            }
        }

        public g(Context context) {
            super(context, null);
            new Rect();
            Resources resources = context.getResources();
            this.d.d = (resources.getDimensionPixelSize(C3113a.f.miuix_appcompat_drop_down_item_min_height) + (resources.getDimensionPixelSize(C3113a.f.miuix_appcompat_drop_down_menu_padding_single_item) * 2)) * 2;
            super.c(8388691);
            this.f28913x = new a();
            this.f28888b0 = true;
        }

        @Override // miuix.appcompat.widget.Spinner.j
        public final void a() {
        }

        @Override // miuix.appcompat.widget.Spinner.j
        @Deprecated
        public final void b(int i10, int i11) {
            show(i10, i11);
        }

        @Override // miuix.appcompat.widget.Spinner.j
        public final CharSequence getHintText() {
            return this.f25582i0;
        }

        @Override // ui.C3440h
        public final int[][] k(ListAdapter listAdapter, Context context) {
            C3283b c3283b = this.d;
            if (listAdapter == null) {
                this.b.measure(View.MeasureSpec.makeMeasureSpec(c3283b.f28064a, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(0, 0));
                int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, 1, 2);
                iArr[0][0] = this.b.getMeasuredWidth();
                iArr[0][1] = this.b.getMeasuredHeight();
                return iArr;
            }
            ListView listView = this.f28893f;
            int iMin = Math.min(listAdapter.getCount(), 8);
            int[][] iArr2 = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, iMin, 2);
            for (int i10 = 0; i10 < iMin; i10++) {
                View view = listAdapter.getView(i10, null, listView);
                view.measure(View.MeasureSpec.makeMeasureSpec(c3283b.f28064a, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(0, 0));
                iArr2[i10][0] = view.getMeasuredWidth();
                iArr2[i10][1] = view.getMeasuredHeight();
            }
            return iArr2;
        }

        @Override // ui.C3440h
        public final boolean m(View view) {
            if (!super.m(view)) {
                return false;
            }
            setInputMethodMode(2);
            return true;
        }

        @Override // ui.C3440h
        public final void o(ListAdapter listAdapter) {
            super.o(listAdapter);
            this.f25583j0 = listAdapter;
        }

        @Override // miuix.appcompat.widget.Spinner.j
        public final void setPromptText(CharSequence charSequence) {
            this.f25582i0 = charSequence;
        }

        /* JADX DEBUG: Multi-variable search result rejected for r1v12, resolved type: android.view.ViewParent */
        /* JADX DEBUG: Multi-variable search result rejected for r1v20, resolved type: android.view.ViewParent */
        /* JADX DEBUG: Multi-variable search result rejected for r1v21, resolved type: android.view.ViewParent */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // miuix.appcompat.widget.Spinner.j
        public final void show(int i10, int i11) {
            boolean zIsShowing = isShowing();
            View view = this.f25584k0;
            Spinner spinner = Spinner.this;
            if (view == null) {
                if (!(spinner.getContext() instanceof u) || !((u) spinner.getContext()).P4()) {
                    ViewParent parent = spinner.getParent();
                    while (true) {
                        if (parent != 0) {
                            if ((parent instanceof miuix.view.f) && ((miuix.view.f) parent).a() && (parent instanceof View)) {
                                View view2 = (View) parent;
                                this.f25584k0 = view2;
                                q(view2);
                                break;
                            }
                            parent = parent.getParent();
                        } else {
                            break;
                        }
                    }
                } else {
                    View viewFindViewById = spinner.getRootView().findViewById(C3113a.h.action_bar_overlay_layout);
                    this.f25584k0 = viewFindViewById;
                    q(viewFindViewById);
                }
            }
            setInputMethodMode(2);
            if (m(spinner)) {
                C3283b c3283b = this.d;
                Log.d("Spinner", c3283b.toString());
                if (i() != spinner) {
                    p(spinner);
                }
                if (c3283b.f28077q.centerX() <= c3283b.f28076p.centerX()) {
                    super.c(83);
                } else {
                    super.c(85);
                }
                int iC = this.e.c(c3283b);
                int iG = this.e.g(c3283b);
                setWidth(c3283b.f28067g);
                setHeight(c3283b.f28068h);
                if (isShowing()) {
                    update(iC, iG, getWidth(), getHeight());
                } else {
                    showAtLocation(spinner, 0, iC, iG);
                }
                ListView listView = this.f28893f;
                listView.setChoiceMode(1);
                listView.setTextDirection(i10);
                listView.setTextAlignment(i11);
                int selectedItemPosition = spinner.getSelectedItemPosition();
                listView.setSelection(selectedItemPosition);
                listView.setItemChecked(selectedItemPosition, true);
            }
            if (zIsShowing) {
                return;
            }
            this.f28911u = new b();
        }
    }

    public interface h {
    }

    public static class i implements C3432b.InterfaceC0411b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Spinner f25589a;

        @Override // uh.C3432b.InterfaceC0411b
        public final boolean a(int i10) {
            return this.f25589a.getSelectedItemPosition() == i10;
        }
    }

    public interface j {
        void a();

        @Deprecated
        void b(int i10, int i11);

        void c(int i10);

        void dismiss();

        Drawable getBackground();

        CharSequence getHintText();

        int getHorizontalOffset();

        int getVerticalOffset();

        boolean isShowing();

        void setBackgroundDrawable(Drawable drawable);

        void setHorizontalOffset(int i10);

        void setPromptText(CharSequence charSequence);

        void setVerticalOffset(int i10);

        void show(int i10, int i11);
    }

    static {
        try {
            Field declaredField = android.widget.Spinner.class.getDeclaredField("mForwardingListener");
            f25567k = declaredField;
            declaredField.setAccessible(true);
        } catch (NoSuchFieldException e2) {
            Log.e("Spinner", "static initializer: ", e2);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Spinner(Context context, AttributeSet attributeSet) {
        int i10 = C3113a.c.miuiSpinnerStyle;
        super(context, attributeSet, i10);
        this.f25573i = new Rect();
        this.e = context.getResources().getDisplayMetrics().density;
        int[] iArr = C3113a.m.Spinner;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i10, 0);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(C3113a.m.Spinner_popupTheme, 0);
        if (resourceId != 0) {
            this.f25568a = new ContextThemeWrapper(context, resourceId);
        } else {
            this.f25568a = context;
        }
        int i11 = typedArrayObtainStyledAttributes.getInt(C3113a.m.Spinner_spinnerModeCompat, 0);
        if (i11 == 0) {
            c cVar = new c();
            this.d = cVar;
            cVar.f25579c = typedArrayObtainStyledAttributes.getString(C3113a.m.Spinner_android_prompt);
        } else if (i11 == 1) {
            g gVar = new g(this.f25568a);
            TypedArray typedArrayObtainStyledAttributes2 = this.f25568a.obtainStyledAttributes(attributeSet, iArr, i10, 0);
            this.f25572h = typedArrayObtainStyledAttributes2.getLayoutDimension(C3113a.m.Spinner_android_dropDownWidth, -2);
            typedArrayObtainStyledAttributes2.getLayoutDimension(C3113a.m.Spinner_dropDownMinWidth, -2);
            typedArrayObtainStyledAttributes2.getLayoutDimension(C3113a.m.Spinner_dropDownMaxWidth, -2);
            int i12 = C3113a.m.Spinner_android_popupBackground;
            int resourceId2 = typedArrayObtainStyledAttributes2.getResourceId(i12, 0);
            if (resourceId2 != 0) {
                setPopupBackgroundResource(resourceId2);
            } else {
                gVar.setBackgroundDrawable(typedArrayObtainStyledAttributes2.getDrawable(i12));
            }
            gVar.f25582i0 = typedArrayObtainStyledAttributes.getString(C3113a.m.Spinner_android_prompt);
            typedArrayObtainStyledAttributes2.recycle();
            this.d = gVar;
        }
        Field field = f25567k;
        if (field != null) {
            try {
                field.set(this, null);
            } catch (IllegalAccessException e2) {
                Log.e("Spinner", "makeSupperForwardingListenerInvalid: ", e2);
            }
            setLongClickable(false);
        }
        CharSequence[] textArray = typedArrayObtainStyledAttributes.getTextArray(C3113a.m.Spinner_android_entries);
        if (textArray != null) {
            ArrayAdapter arrayAdapter = new ArrayAdapter(context, C3113a.j.miuix_appcompat_simple_spinner_layout, R.id.text1, textArray);
            if (i11 == 0) {
                arrayAdapter.setDropDownViewResource(C3113a.j.miuix_appcompat_simple_spinner_dialog_item);
            } else {
                arrayAdapter.setDropDownViewResource(C3113a.j.miuix_appcompat_simple_spinner_dropdown_item);
            }
            setAdapter((SpinnerAdapter) arrayAdapter);
        }
        this.f25571g = typedArrayObtainStyledAttributes.getBoolean(C3113a.m.Spinner_disableChildrenWhenDisabled, false);
        typedArrayObtainStyledAttributes.recycle();
        this.f25569c = true;
        SpinnerAdapter spinnerAdapter = this.b;
        if (spinnerAdapter != null) {
            setAdapter(spinnerAdapter);
            this.b = null;
        }
        setForceDarkAllowed(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setChildEnabled(boolean z4) {
        View viewFindViewById = findViewById(R.id.text1);
        View viewFindViewById2 = findViewById(R.id.icon1);
        if (viewFindViewById != null) {
            viewFindViewById.setEnabled(z4);
        }
        if (viewFindViewById2 != null) {
            viewFindViewById2.setEnabled(z4);
        }
    }

    @Override // android.widget.Spinner
    public int getDropDownHorizontalOffset() {
        j jVar = this.d;
        return jVar != null ? jVar.getHorizontalOffset() : super.getDropDownHorizontalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownVerticalOffset() {
        j jVar = this.d;
        return jVar != null ? jVar.getVerticalOffset() : super.getDropDownVerticalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownWidth() {
        return this.d != null ? this.f25572h : super.getDropDownWidth();
    }

    @Override // android.widget.Spinner
    public Drawable getPopupBackground() {
        j jVar = this.d;
        return jVar != null ? jVar.getBackground() : super.getPopupBackground();
    }

    @Override // android.widget.Spinner
    public Context getPopupContext() {
        return this.f25568a;
    }

    @Override // android.widget.Spinner
    public CharSequence getPrompt() {
        j jVar = this.d;
        return jVar != null ? jVar.getHintText() : super.getPrompt();
    }

    public int getWindowManagerFlag() {
        j jVar = this.d;
        if (jVar instanceof g) {
            return ((g) jVar).f28885Z;
        }
        return -1;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        float f10 = getContext().getResources().getDisplayMetrics().density;
        if (this.e != f10) {
            this.e = f10;
            AdapterView.OnItemSelectedListener onItemSelectedListener = getOnItemSelectedListener();
            setOnItemSelectedListener(null);
            setAdapter(getAdapter());
            post(new a(onItemSelectedListener));
        }
    }

    @Override // android.widget.Spinner, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        j jVar = this.d;
        if (jVar == null || !jVar.isShowing()) {
            return;
        }
        jVar.dismiss();
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (this.d == null || View.MeasureSpec.getMode(i10) != Integer.MIN_VALUE) {
            return;
        }
        int measuredWidth = getMeasuredWidth();
        SpinnerAdapter adapter = getAdapter();
        Drawable background = getBackground();
        int i12 = 0;
        if (adapter != null && adapter.getCount() != 0) {
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
            int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
            View view = adapter.getView(Math.max(0, Math.min(adapter.getCount() - 1, getSelectedItemPosition())), null, this);
            if (view.getLayoutParams() == null) {
                view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            }
            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            int iMax = Math.max(0, view.getMeasuredWidth());
            if (background != null) {
                Rect rect = this.f25573i;
                background.getPadding(rect);
                i12 = rect.left + rect.right + iMax;
            } else {
                i12 = iMax;
            }
        }
        setMeasuredDimension(Math.min(Math.min(measuredWidth, i12), View.MeasureSpec.getSize(i10)), getMeasuredHeight());
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        ViewTreeObserver viewTreeObserver;
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        if (!savedState.f25575a || (viewTreeObserver = getViewTreeObserver()) == null) {
            return;
        }
        viewTreeObserver.addOnGlobalLayoutListener(new b());
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        j jVar = this.d;
        savedState.f25575a = jVar != null && jVar.isShowing();
        return savedState;
    }

    @Override // android.widget.Spinner, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
        if (motionEvent.getAction() == 0) {
            if (isClickable()) {
                setActivated(true);
            } else {
                setActivated(false);
            }
        }
        if (isActivated() && !this.d.isShowing() && ((motionEvent.getAction() == 1 && !isPressed()) || motionEvent.getAction() == 3)) {
            setActivated(false);
        }
        return zOnTouchEvent;
    }

    @Override // android.widget.Spinner, android.view.View
    public final boolean performClick() {
        if (isClickable()) {
            sendAccessibilityEvent(1);
        }
        j jVar = this.d;
        if (jVar == null) {
            return super.performClick();
        }
        if (jVar.isShowing()) {
            return true;
        }
        if (!isActivated()) {
            if (isClickable()) {
                setActivated(true);
            } else {
                setActivated(false);
            }
        }
        jVar.b(getTextDirection(), getTextAlignment());
        HapticCompat.d(miuix.view.g.f26597A, this, miuix.view.g.f26614o);
        return true;
    }

    @Override // android.view.View
    public void setActivated(boolean z4) {
        if (isClickable()) {
            super.setActivated(z4);
        }
    }

    public void setDimAmount(float f10) {
        j jVar = this.d;
        if (jVar instanceof g) {
            ((g) jVar).f28884Y = f10;
        }
    }

    public void setDoubleLineContentAdapter(C3166a c3166a) {
        Context context = getContext();
        int i10 = C3113a.j.miuix_appcompat_simple_spinner_layout;
        i iVar = new i();
        iVar.f25589a = this;
        setAdapter((SpinnerAdapter) new C3432b(context, i10, c3166a, iVar));
    }

    public void setDropDownGravity(int i10) {
        j jVar = this.d;
        if (jVar != null) {
            jVar.c(i10);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownHorizontalOffset(int i10) {
        j jVar = this.d;
        if (jVar == null) {
            super.setDropDownHorizontalOffset(i10);
        } else {
            jVar.a();
            jVar.setHorizontalOffset(i10);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownVerticalOffset(int i10) {
        j jVar = this.d;
        if (jVar != null) {
            jVar.setVerticalOffset(i10);
        } else {
            super.setDropDownVerticalOffset(i10);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownWidth(int i10) {
        if (this.d != null) {
            this.f25572h = i10;
        } else {
            super.setDropDownWidth(i10);
        }
    }

    @Override // android.widget.Spinner, android.view.View
    public void setEnabled(boolean z4) {
        super.setEnabled(z4);
        if (this.f25571g) {
            setChildEnabled(z4);
        }
    }

    public void setFenceView(View view) {
        j jVar = this.d;
        if (jVar instanceof g) {
            g gVar = (g) jVar;
            gVar.f25584k0 = view;
            gVar.q(view);
        }
    }

    public void setOnDialogPopupItemClickListener(DialogInterface.OnClickListener onClickListener) {
        j jVar = this.d;
        if (jVar instanceof c) {
            ((c) jVar).d = onClickListener;
        }
    }

    @Override // android.widget.Spinner, android.widget.AdapterView
    public void setOnItemClickListener(AdapterView.OnItemClickListener onItemClickListener) {
        j jVar = this.d;
        if (jVar instanceof g) {
            ((g) jVar).f25585l0 = onItemClickListener;
        }
    }

    public void setOnSpinnerDismissListener(h hVar) {
        this.f25574j = hVar;
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundDrawable(Drawable drawable) {
        j jVar = this.d;
        if (jVar != null) {
            jVar.setBackgroundDrawable(drawable);
        } else {
            super.setPopupBackgroundDrawable(drawable);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundResource(@DrawableRes int i10) {
        setPopupBackgroundDrawable(AppCompatResources.getDrawable(getPopupContext(), i10));
    }

    @Override // android.widget.Spinner
    public void setPrompt(CharSequence charSequence) {
        j jVar = this.d;
        if (jVar != null) {
            jVar.setPromptText(charSequence);
        } else {
            super.setPrompt(charSequence);
        }
    }

    @Override // android.widget.AbsSpinner, android.widget.AdapterView
    public void setSelection(int i10) {
        this.f25570f = i10;
        super.setSelection(i10);
        setActivated(false);
    }

    public void setWindowManagerFlags(int i10) {
        j jVar = this.d;
        if (jVar instanceof g) {
            ((g) jVar).f28885Z = i10;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: setAdapter(Landroid/widget/Adapter;)V */
    @Override // android.widget.AdapterView
    public void setAdapter(SpinnerAdapter spinnerAdapter) {
        if (!this.f25569c) {
            this.b = spinnerAdapter;
            return;
        }
        super.setAdapter(spinnerAdapter);
        j jVar = this.d;
        if (jVar instanceof c) {
            ((c) jVar).b = new d(spinnerAdapter, getPopupContext().getTheme());
        } else if (jVar instanceof g) {
            ((g) jVar).o(new f(spinnerAdapter, getPopupContext().getTheme()));
        }
        post(new RunnableC0532a0(this, 4));
    }
}
