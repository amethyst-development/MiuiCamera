package vi;

import A3.H2;
import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.ViewUtils;
import androidx.core.view.ViewCompat;
import androidx.preference.CheckBoxPreference;
import androidx.preference.DialogPreference;
import androidx.preference.Preference;
import androidx.preference.PreferenceCategory;
import androidx.preference.PreferenceGroup;
import androidx.preference.PreferenceGroupAdapter;
import androidx.preference.PreferenceScreen;
import androidx.preference.PreferenceViewHolder;
import androidx.preference.SwitchPreference;
import androidx.preference.TwoStatePreference;
import androidx.recyclerview.widget.RecyclerView;
import com.miui.support.drawable.CardStateDrawable;
import java.util.ArrayList;
import java.util.Arrays;
import miuix.animation.Folme;
import miuix.animation.base.AnimConfig;
import miuix.animation.controller.FolmeBlink;
import miuix.animation.internal.BlinkStateObserver;
import miuix.flexible.view.HyperCellLayout;
import miuix.preference.DropDownPreference;
import miuix.preference.MultiChoicePreference;
import miuix.preference.MultiChoicePreferenceCategory;
import miuix.preference.RadioButtonPreference;
import miuix.preference.RadioButtonPreferenceCategory;
import miuix.preference.RadioSetPreferenceCategory;
import miuix.preference.SingleChoicePreference;
import miuix.preference.SingleChoicePreferenceCategory;
import miuix.preference.flexible.AbstractBaseTemplate;
import zi.C3800b;
import zi.RunnableC3799a;

/* JADX INFO: loaded from: classes6.dex */
@SuppressLint({"RestrictedApi"})
public final class k extends PreferenceGroupAdapter implements BlinkStateObserver, Gh.a {

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public static final int[] f29632V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public static final int[] f29633W;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public static final int[] f29634Y;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final int[] f29635w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int[] f29636x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int[] f29637y;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c[] f29638a;
    public final a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f29639c;
    public int d;
    public RecyclerView e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public RecyclerView.ItemAnimator f29640f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public FolmeBlink f29641g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f29642h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f29643i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public View f29644j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f29645k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public n f29646l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public o f29647m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final b f29648n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f29649o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Rect f29650p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f29651q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f29652r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final boolean f29653s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final ArrayList f29654t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f29655u;

    public class a extends RecyclerView.AdapterDataObserver {
        public a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onChanged() {
            super.onChanged();
            k kVar = k.this;
            kVar.f29638a = new c[kVar.getItemCount()];
        }
    }

    public class b implements View.OnTouchListener {
        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            if (motionEvent.getAction() != 0) {
                return false;
            }
            view.setPressed(true);
            return false;
        }
    }

    public class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int[] f29657a;
        public int b;
    }

    static {
        int i10 = s.state_no_title;
        int i11 = s.state_no_line;
        Arrays.sort(new int[]{R.attr.state_single, R.attr.state_first, R.attr.state_middle, R.attr.state_last, i10, i11});
        f29635w = new int[]{R.attr.state_single};
        f29636x = new int[]{R.attr.state_first};
        f29637y = new int[]{R.attr.state_middle};
        f29632V = new int[]{R.attr.state_last};
        f29633W = new int[]{i10};
        f29634Y = new int[]{i11};
    }

    public k(PreferenceScreen preferenceScreen, boolean z4, int i10) {
        super(preferenceScreen);
        this.b = new a();
        this.f29642h = 0;
        this.f29643i = -1;
        this.f29644j = null;
        this.f29645k = false;
        this.f29646l = null;
        this.f29647m = null;
        this.f29648n = new b();
        this.f29650p = new Rect();
        this.f29651q = 0;
        this.f29652r = 0;
        this.f29654t = new ArrayList();
        this.f29653s = z4;
        this.f29649o = -1 == i10;
        this.f29638a = new c[getItemCount()];
        e(preferenceScreen.getContext());
    }

    @Override // Gh.a
    public final boolean F1(int i10) {
        if (this.f29642h == i10) {
            return false;
        }
        this.f29642h = i10;
        return true;
    }

    @Override // Gh.a
    public final void P5(int i10) {
        this.f29642h = i10;
        notifyDataSetChanged();
    }

    public final void e(Context context) {
        this.f29639c = Zh.d.f(context, s.preferenceRadioSetChildExtraPaddingStart);
        Zh.d.e(context, s.checkablePreferenceItemColorFilterChecked);
        Zh.d.e(context, s.checkablePreferenceItemColorFilterNormal);
        this.d = context.getResources().getDimensionPixelSize(u.miuix_preference_high_light_radius);
        this.f29651q = Zh.d.f(context, s.preferenceCardGroupMarginStart);
        this.f29652r = Zh.d.f(context, s.preferenceCardGroupMarginEnd);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: androidx.preference.Preference */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean f(int i10, Preference preference) {
        boolean zF;
        if (i10 != -1 && (zF = this.f29653s) && !(preference instanceof PreferenceScreen)) {
            if (preference instanceof q) {
                zF = ((q) preference).f();
            }
            if (!zF) {
            }
        } else if (!(preference instanceof RadioButtonPreference) && (preference == 0 || !(preference.getParent() instanceof RadioSetPreferenceCategory))) {
            return false;
        }
        return true;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r9v0, resolved type: androidx.preference.Preference */
    /* JADX WARN: Multi-variable type inference failed */
    public final boolean g(View view, CardStateDrawable cardStateDrawable, Preference preference) {
        View childAt;
        if (!(view instanceof ViewGroup) || (childAt = ((ViewGroup) view).getChildAt(0)) == null || !childAt.getClass().getSimpleName().contains("CardView")) {
            return false;
        }
        int paddingLeft = view.getPaddingLeft();
        int paddingTop = view.getPaddingTop();
        int paddingRight = view.getPaddingRight();
        int paddingBottom = view.getPaddingBottom();
        if (childAt.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) childAt.getLayoutParams();
            paddingLeft += marginLayoutParams.leftMargin;
            paddingTop += marginLayoutParams.topMargin;
            paddingRight += marginLayoutParams.rightMargin;
            paddingBottom += marginLayoutParams.bottomMargin;
        }
        if ((preference instanceof q) && ((q) preference).f()) {
            cardStateDrawable.c(0);
        } else {
            cardStateDrawable.c(this.d);
        }
        cardStateDrawable.f18125j = paddingLeft;
        cardStateDrawable.f18126k = paddingTop;
        cardStateDrawable.f18127l = paddingRight;
        cardStateDrawable.f18128m = paddingBottom;
        return true;
    }

    public final void h() {
        View view = this.f29644j;
        if (view != null) {
            i(view);
            FolmeBlink folmeBlink = this.f29641g;
            if (folmeBlink != null) {
                folmeBlink.detach(this);
            }
            this.f29641g = null;
            this.f29645k = false;
        }
    }

    public final void i(View view) {
        if (this.f29643i == -1 || view == null) {
            return;
        }
        Boolean bool = Boolean.TRUE;
        int i10 = w.preference_highlighted;
        if (bool.equals(view.getTag(i10))) {
            Folme.useAt(view).blink().stopBlink();
            view.setTag(i10, Boolean.FALSE);
            if (this.f29644j == view) {
                this.f29644j = null;
            }
            this.f29643i = -1;
            RecyclerView recyclerView = this.e;
            if (recyclerView != null) {
                recyclerView.removeOnItemTouchListener(this.f29647m);
                this.e.setOnTouchListener(null);
                this.f29647m = null;
                this.f29646l = null;
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(@NonNull RecyclerView recyclerView) {
        super.onAttachedToRecyclerView(recyclerView);
        registerAdapterDataObserver(this.b);
        this.e = recyclerView;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onDetachedFromRecyclerView(@NonNull RecyclerView recyclerView) {
        super.onDetachedFromRecyclerView(recyclerView);
        unregisterAdapterDataObserver(this.b);
        this.e = null;
    }

    @Override // androidx.preference.PreferenceGroupAdapter, androidx.preference.Preference.OnPreferenceChangeInternalListener
    public final void onPreferenceChange(Preference preference) {
        Preference preferenceFindPreference;
        super.onPreferenceChange(preference);
        String dependency = preference.getDependency();
        if (TextUtils.isEmpty(dependency) || (preferenceFindPreference = preference.getPreferenceManager().findPreference(dependency)) == null) {
            return;
        }
        if (!(preference instanceof PreferenceCategory)) {
            preference.setVisible(preference.isEnabled());
        } else if (preferenceFindPreference instanceof TwoStatePreference) {
            preference.setVisible(((TwoStatePreference) preferenceFindPreference).isChecked());
        } else {
            preference.setVisible(preferenceFindPreference.isEnabled());
        }
    }

    @Override // androidx.preference.PreferenceGroupAdapter, androidx.preference.Preference.OnPreferenceChangeInternalListener
    public final void onPreferenceVisibilityChange(Preference preference) {
        PreferenceGroup parent;
        super.onPreferenceVisibilityChange(preference);
        if ((preference instanceof PreferenceGroup) || (preference.getParent() instanceof PreferenceScreen) || (parent = preference.getParent()) == null) {
            return;
        }
        ArrayList arrayList = this.f29654t;
        if (arrayList.contains(parent)) {
            return;
        }
        arrayList.add(parent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(@NonNull RecyclerView.ViewHolder viewHolder) {
        PreferenceViewHolder preferenceViewHolder = (PreferenceViewHolder) viewHolder;
        super.onViewDetachedFromWindow(preferenceViewHolder);
        i(preferenceViewHolder.itemView);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(@NonNull RecyclerView.ViewHolder viewHolder) {
        PreferenceViewHolder preferenceViewHolder = (PreferenceViewHolder) viewHolder;
        super.onViewRecycled(preferenceViewHolder);
        i(preferenceViewHolder.itemView);
    }

    @Override // miuix.animation.internal.BlinkStateObserver
    public final void updateBlinkState(boolean z4) {
        RecyclerView recyclerView;
        if (!z4 || (recyclerView = this.e) == null) {
            return;
        }
        recyclerView.removeOnItemTouchListener(this.f29647m);
        this.e.setOnTouchListener(null);
        this.f29647m = null;
        this.f29646l = null;
        FolmeBlink folmeBlink = this.f29641g;
        if (folmeBlink != null) {
            folmeBlink.detach(this);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: onBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V */
    /* JADX DEBUG: Multi-variable search result rejected for r3v2, resolved type: androidx.preference.Preference */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x0198, code lost:
    
        if (r8 == false) goto L115;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.preference.PreferenceGroupAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onBindViewHolder(@NonNull PreferenceViewHolder preferenceViewHolder, int i10) {
        int i11;
        float f10;
        float f11;
        float f12;
        int i12;
        Drawable background;
        PreferenceGroup parent;
        int i13;
        boolean zIsEmpty;
        boolean z4;
        int i14;
        int[] iArr;
        int[] iArr2;
        boolean z7;
        View view = preferenceViewHolder.itemView;
        boolean z10 = view instanceof HyperCellLayout;
        if (z10) {
            miuix.flexible.template.b template = ((HyperCellLayout) view).getTemplate();
            if (template instanceof AbstractBaseTemplate) {
                ((AbstractBaseTemplate) template).storeVisibilityBeforeUpdate(preferenceViewHolder);
            }
        }
        super.onBindViewHolder(preferenceViewHolder, i10);
        preferenceViewHolder.itemView.setForceDarkAllowed(false);
        Preference item = getItem(i10);
        if (!(item instanceof g) || ((g) item).c()) {
            if (item instanceof PreferenceCategory) {
                TextView textView = (TextView) preferenceViewHolder.findViewById(R.id.title);
                if (textView != null && !TextUtils.isEmpty(item.getTitle())) {
                    textView.setAccessibilityHeading(true);
                }
            } else if (item instanceof CheckBoxPreference) {
                View viewFindViewById = preferenceViewHolder.findViewById(R.id.checkbox);
                if (viewFindViewById != null) {
                    viewFindViewById.setImportantForAccessibility(2);
                }
                TwoStatePreference twoStatePreference = (TwoStatePreference) item;
                if (!(twoStatePreference instanceof RadioButtonPreference) && !(twoStatePreference instanceof SingleChoicePreference) && !(twoStatePreference instanceof MultiChoicePreference)) {
                    ViewCompat.setAccessibilityDelegate(preferenceViewHolder.itemView, new l((CheckBoxPreference) item));
                }
            } else if (item instanceof SwitchPreference) {
                View viewFindViewById2 = preferenceViewHolder.findViewById(R.id.switch_widget);
                if (viewFindViewById2 != null) {
                    viewFindViewById2.setImportantForAccessibility(2);
                }
                TwoStatePreference twoStatePreference2 = (TwoStatePreference) item;
                if (!(twoStatePreference2 instanceof RadioButtonPreference) && !(twoStatePreference2 instanceof SingleChoicePreference) && !(twoStatePreference2 instanceof MultiChoicePreference)) {
                    ViewCompat.setAccessibilityDelegate(preferenceViewHolder.itemView, new m((SwitchPreference) item));
                }
            }
        }
        boolean z11 = item instanceof DropDownPreference;
        int[] iArr3 = null;
        if (!z11) {
            preferenceViewHolder.itemView.setOnTouchListener(null);
        }
        preferenceViewHolder.itemView.setActivated(false);
        c[] cVarArr = this.f29638a;
        c cVar = cVarArr[i10];
        int i15 = cVar != null ? cVar.b : -1;
        if (i10 >= 0 && i10 < cVarArr.length) {
            if (cVar == null) {
                cVarArr[i10] = new c();
            }
            iArr3 = cVarArr[i10].f29657a;
        }
        if (iArr3 != null || (parent = item.getParent()) == null) {
            i11 = this.f29638a[i10].b;
        } else {
            ArrayList arrayList = new ArrayList();
            for (int i16 = 0; i16 < parent.getPreferenceCount(); i16++) {
                Preference preference = parent.getPreference(i16);
                if (preference.isVisible()) {
                    arrayList.add(preference);
                }
            }
            if (arrayList.isEmpty()) {
                i11 = -1;
            } else {
                boolean z12 = parent instanceof PreferenceScreen;
                int[] iArr4 = f29636x;
                int[] iArr5 = f29637y;
                int[] iArr6 = f29632V;
                int[] iArr7 = f29635w;
                if (z12 && Ch.j.e(item)) {
                    int iB = ((r) item).b();
                    if (iB == 1) {
                        c cVar2 = this.f29638a[i10];
                        cVar2.f29657a = iArr7;
                        cVar2.b = 1;
                    } else if (iB == 2) {
                        c cVar3 = this.f29638a[i10];
                        cVar3.f29657a = iArr4;
                        cVar3.b = 2;
                    } else if (iB == 3) {
                        c cVar4 = this.f29638a[i10];
                        cVar4.f29657a = iArr5;
                        cVar4.b = 3;
                    } else if (iB == 4) {
                        c cVar5 = this.f29638a[i10];
                        cVar5.f29657a = iArr6;
                        cVar5.b = 4;
                    }
                } else {
                    if (!(item instanceof PreferenceGroup)) {
                        if (!z12) {
                            if ((parent instanceof RadioButtonPreferenceCategory) || (parent instanceof SingleChoicePreferenceCategory) || (parent instanceof MultiChoicePreferenceCategory)) {
                                if (this.f29653s) {
                                    PreferenceGroup parent2 = item.getParent();
                                    z7 = ((parent2 instanceof RadioButtonPreferenceCategory) && (item instanceof RadioButtonPreference)) ? ((RadioButtonPreferenceCategory) parent2).b : ((parent2 instanceof SingleChoicePreferenceCategory) && (item instanceof SingleChoicePreference)) ? ((SingleChoicePreferenceCategory) parent2).f26358h : ((parent2 instanceof MultiChoicePreferenceCategory) && (item instanceof MultiChoicePreference)) ? ((MultiChoicePreferenceCategory) parent2).f26286f : true;
                                } else {
                                    z7 = false;
                                }
                            }
                        }
                        c cVar6 = this.f29638a[i10];
                        cVar6.f29657a = iArr7;
                        cVar6.b = 1;
                        i11 = 1;
                    }
                    if (arrayList.size() == 1) {
                        i13 = 1;
                        iArr4 = iArr7;
                    } else if (item.compareTo((Preference) arrayList.get(0)) == 0) {
                        i13 = 2;
                    } else if (item.compareTo((Preference) H2.f(1, arrayList)) == 0) {
                        iArr4 = iArr6;
                        i13 = 4;
                    } else {
                        iArr4 = iArr5;
                        i13 = 3;
                    }
                    if (item instanceof PreferenceCategory) {
                        PreferenceCategory preferenceCategory = (PreferenceCategory) item;
                        if (preferenceCategory instanceof miuix.preference.PreferenceCategory) {
                            miuix.preference.PreferenceCategory preferenceCategory2 = (miuix.preference.PreferenceCategory) preferenceCategory;
                            z4 = !preferenceCategory2.f26293a;
                            zIsEmpty = TextUtils.isEmpty(preferenceCategory2.getTitle());
                        } else {
                            zIsEmpty = TextUtils.isEmpty(preferenceCategory.getTitle());
                            z4 = false;
                        }
                        if (z4 || zIsEmpty) {
                            if (z4) {
                                int[] iArr8 = f29634Y;
                                iArr = new int[iArr8.length];
                                i14 = 0;
                                System.arraycopy(iArr8, 0, iArr, 0, iArr8.length);
                            } else {
                                i14 = 0;
                                iArr = new int[0];
                            }
                            if (zIsEmpty) {
                                int[] iArr9 = f29633W;
                                iArr2 = new int[iArr9.length];
                                System.arraycopy(iArr9, i14, iArr2, i14, iArr9.length);
                            } else {
                                iArr2 = new int[i14];
                            }
                            int[] iArr10 = new int[iArr.length + iArr2.length + iArr4.length];
                            System.arraycopy(iArr, i14, iArr10, i14, iArr.length);
                            System.arraycopy(iArr2, i14, iArr10, iArr.length, iArr2.length);
                            System.arraycopy(iArr4, i14, iArr10, iArr.length + iArr2.length, iArr4.length);
                            iArr4 = iArr10;
                        }
                    }
                    c cVar7 = this.f29638a[i10];
                    cVar7.f29657a = iArr4;
                    cVar7.b = i13;
                }
                i11 = this.f29638a[i10].b;
            }
        }
        if (!this.f29649o && f(i11, item) && Build.VERSION.SDK_INT > 31) {
            float f13 = this.f29655u;
            boolean z13 = i15 != i11;
            long addDuration = this.e.getItemAnimator() != null ? this.e.getItemAnimator().getAddDuration() : 0L;
            View view2 = preferenceViewHolder.itemView;
            if (z13) {
                RunnableC3799a runnableC3799a = new RunnableC3799a(i11, f13, view2);
                if (addDuration <= 0) {
                    addDuration = 100;
                }
                view2.postDelayed(runnableC3799a, addDuration);
            } else {
                C3800b.a(i11, f13, view2);
            }
        }
        if (item == 0) {
            return;
        }
        int i17 = this.f29642h;
        boolean z14 = this.f29653s;
        Rect rect = this.f29650p;
        if (!z14) {
            Drawable background2 = preferenceViewHolder.itemView.getBackground();
            if (((item instanceof PreferenceGroup) || (item.getParent() instanceof RadioSetPreferenceCategory) || (item.getParent() instanceof RadioButtonPreferenceCategory) || (item instanceof RadioButtonPreference)) && !(item instanceof PreferenceScreen)) {
                if (item instanceof PreferenceCategory) {
                    if (background2 != null) {
                        if (background2 instanceof LayerDrawable) {
                            ((LayerDrawable) background2).setLayerInset(0, i17, 0, i17, 0);
                            Sh.b bVar = new Sh.b(background2);
                            preferenceViewHolder.itemView.setBackground(bVar);
                            int[] iArr11 = this.f29638a[i10].f29657a;
                            if (iArr11 != null) {
                                bVar.a(iArr11);
                            }
                        }
                        background2.getPadding(rect);
                        preferenceViewHolder.itemView.setPadding(rect.left + i17, rect.top, rect.right + i17, rect.bottom);
                    }
                } else if (background2 != null) {
                    background2.getPadding(rect);
                    preferenceViewHolder.itemView.setPadding(rect.left, rect.top, rect.right, rect.bottom);
                }
            } else if (background2 != null) {
                background2.getPadding(rect);
                boolean zIsLayoutRtl = ViewUtils.isLayoutRtl(this.e);
                preferenceViewHolder.itemView.setPadding(rect.left + (zIsLayoutRtl ? this.f29652r : this.f29651q) + i17, rect.top, rect.right + (zIsLayoutRtl ? this.f29651q : this.f29652r) + i17, rect.bottom);
            }
        } else if (item instanceof PreferenceScreen) {
            Drawable background3 = preferenceViewHolder.itemView.getBackground();
            if (background3 != null) {
                background3.getPadding(rect);
                boolean zIsLayoutRtl2 = ViewUtils.isLayoutRtl(this.e);
                preferenceViewHolder.itemView.setPadding(rect.left + (zIsLayoutRtl2 ? this.f29652r : this.f29651q) + i17, rect.top, rect.right + (zIsLayoutRtl2 ? this.f29651q : this.f29652r) + i17, rect.bottom);
            }
        } else if (item instanceof PreferenceCategory) {
            Drawable background4 = preferenceViewHolder.itemView.getBackground();
            if (background4 != null) {
                background4.getPadding(rect);
                preferenceViewHolder.itemView.setPadding(rect.left + i17, rect.top, rect.right + i17, rect.bottom);
            }
        } else if (!(item instanceof q) || ((q) item).f()) {
            Drawable background5 = preferenceViewHolder.itemView.getBackground();
            if (background5 != null) {
                background5.getPadding(rect);
                int i18 = rect.left;
                if (i18 != 0 || rect.right != 0) {
                    preferenceViewHolder.itemView.setPadding(i18, rect.top, rect.right, rect.bottom);
                }
            }
        } else {
            Drawable background6 = preferenceViewHolder.itemView.getBackground();
            if (background6 != null) {
                background6.getPadding(rect);
                boolean zIsLayoutRtl3 = ViewUtils.isLayoutRtl(this.e);
                preferenceViewHolder.itemView.setPadding(rect.left + (zIsLayoutRtl3 ? this.f29652r : this.f29651q) + i17, rect.top, rect.right + (zIsLayoutRtl3 ? this.f29651q : this.f29652r) + i17, rect.bottom);
            }
        }
        if ((item.getParent() instanceof RadioSetPreferenceCategory) && !(item instanceof RadioButtonPreference) && (background = preferenceViewHolder.itemView.getBackground()) != null) {
            background.getPadding(rect);
            if (ViewUtils.isLayoutRtl(this.e)) {
                rect.right += this.f29639c;
            } else {
                rect.left += this.f29639c;
            }
            preferenceViewHolder.itemView.setPadding(rect.left, rect.top, rect.right, rect.bottom);
        }
        View viewFindViewById3 = preferenceViewHolder.itemView.findViewById(w.arrow_right);
        if (viewFindViewById3 != null) {
            viewFindViewById3.setVisibility(item.getIntent() != null || item.getFragment() != null || ((item.getOnPreferenceClickListener() != null && !(item instanceof TwoStatePreference)) || (item instanceof DialogPreference)) ? 0 : 8);
        }
        if (item instanceof PreferenceCategory ? false : item instanceof InterfaceC3562b ? ((InterfaceC3562b) item).a() : true) {
            int i19 = Build.VERSION.SDK_INT;
            View viewFindViewById4 = preferenceViewHolder.itemView.findViewById(w.miuix_preference_navigation);
            b bVar2 = this.f29648n;
            if (viewFindViewById4 != null) {
                Drawable foreground = preferenceViewHolder.itemView.getForeground();
                if (foreground == null) {
                    Drawable drawableG = Zh.d.g(item.getContext(), s.navigationPreferenceItemForeground);
                    if (drawableG instanceof LayerDrawable) {
                        int i20 = this.f29653s ? 0 : i17;
                        ((LayerDrawable) drawableG).setLayerInset(0, i20, 0, i20, 0);
                    }
                    preferenceViewHolder.itemView.setForeground(drawableG);
                    if (!z11) {
                        preferenceViewHolder.itemView.setOnTouchListener(bVar2);
                    }
                } else if (foreground instanceof LayerDrawable) {
                    LayerDrawable layerDrawable = (LayerDrawable) foreground;
                    int i21 = this.f29653s ? 0 : i17;
                    layerDrawable.setLayerInset(0, i21, 0, i21, 0);
                    layerDrawable.invalidateSelf();
                }
            } else if (preferenceViewHolder.itemView.getForeground() == null) {
                Drawable drawableG2 = Zh.d.g(item.getContext(), s.preferenceItemForeground);
                if (drawableG2 instanceof CardStateDrawable) {
                    if (!f(i11, item) || i19 > 31) {
                        i12 = 0;
                        ((CardStateDrawable) drawableG2).c(0);
                    } else {
                        drawableG2 = drawableG2.mutate();
                        ((CardStateDrawable) drawableG2).d(this.f29655u, i11);
                        i12 = 0;
                    }
                    CardStateDrawable cardStateDrawable = (CardStateDrawable) drawableG2;
                    cardStateDrawable.f18125j = i12;
                    cardStateDrawable.f18126k = i12;
                    cardStateDrawable.f18127l = i12;
                    cardStateDrawable.f18128m = i12;
                    g(preferenceViewHolder.itemView, cardStateDrawable, item);
                }
                preferenceViewHolder.itemView.setForeground(drawableG2);
                if (!z11) {
                    preferenceViewHolder.itemView.setOnTouchListener(bVar2);
                }
            } else {
                Drawable foreground2 = preferenceViewHolder.itemView.getForeground();
                if (foreground2 instanceof CardStateDrawable) {
                    CardStateDrawable cardStateDrawable2 = (CardStateDrawable) foreground2;
                    cardStateDrawable2.f18125j = 0;
                    cardStateDrawable2.f18126k = 0;
                    cardStateDrawable2.f18127l = 0;
                    cardStateDrawable2.f18128m = 0;
                    if (g(preferenceViewHolder.itemView, cardStateDrawable2, item)) {
                        preferenceViewHolder.itemView.setForeground(foreground2);
                    }
                }
                if (i19 <= 31) {
                    Drawable foreground3 = preferenceViewHolder.itemView.getForeground();
                    if ((foreground3 instanceof CardStateDrawable) && f(i11, item)) {
                        if (i15 != i11) {
                            preferenceViewHolder.itemView.postDelayed(new Oc.e(this, preferenceViewHolder, i11), this.e.getItemAnimator() != null ? this.e.getItemAnimator().getAddDuration() : 100L);
                        } else {
                            ((CardStateDrawable) foreground3.mutate()).d(this.f29655u, i11);
                            preferenceViewHolder.itemView.setForeground(foreground3);
                            if (!z11) {
                                preferenceViewHolder.itemView.setOnTouchListener(bVar2);
                            }
                        }
                    }
                }
            }
        }
        View view3 = preferenceViewHolder.itemView;
        if (i10 == this.f29643i) {
            if (this.f29645k) {
                this.f29645k = false;
            } else {
                Boolean bool = Boolean.TRUE;
                int i22 = w.preference_highlighted;
                if (!bool.equals(view3.getTag(i22))) {
                    view3.setTag(i22, bool);
                    if (this.f29641g == null) {
                        FolmeBlink folmeBlink = (FolmeBlink) Folme.useAt(view3).blink();
                        this.f29641g = folmeBlink;
                        folmeBlink.setTintMode(3);
                        float f14 = 0.0f;
                        if (Build.VERSION.SDK_INT <= 31 && f(i11, item)) {
                            if (i11 == 1) {
                                f14 = this.f29655u;
                            } else {
                                if (i11 == 2) {
                                    f12 = this.f29655u;
                                    f10 = 0.0f;
                                    f11 = 0.0f;
                                    f14 = f12;
                                } else if (i11 == 4) {
                                    f10 = this.f29655u;
                                    f11 = f10;
                                    f12 = 0.0f;
                                }
                                this.f29641g.setBlinkRadius(f14, f12, f10, f11);
                            }
                            f12 = f14;
                            f10 = f12;
                            f11 = f10;
                            this.f29641g.setBlinkRadius(f14, f12, f10, f11);
                        } else {
                            this.f29641g.setBlinkRadius(0.0f);
                        }
                        this.f29641g.attach(this);
                        this.f29641g.startBlink(3, new AnimConfig[0]);
                        this.f29644j = view3;
                    }
                    RecyclerView recyclerView = this.e;
                    if (recyclerView != null) {
                        recyclerView.setItemAnimator(this.f29640f);
                    }
                }
            }
        } else if (Boolean.TRUE.equals(view3.getTag(w.preference_highlighted))) {
            i(view3);
        }
        if (item instanceof i) {
            ((i) item).e(i17);
        }
        if (z10) {
            miuix.flexible.template.b template2 = ((HyperCellLayout) preferenceViewHolder.itemView).getTemplate();
            if (template2 instanceof AbstractBaseTemplate) {
                ((AbstractBaseTemplate) template2).refreshLayoutIfVisibleChanged(preferenceViewHolder);
            }
        }
    }
}
