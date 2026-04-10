package miuix.appcompat.internal.app.widget;

import Zh.h;
import android.R;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import miuix.animation.Folme;
import miuix.animation.ITouchStyle;
import miuix.animation.base.AnimConfig;
import miuix.animation.utils.EaseManager;
import miuix.appcompat.app.ActionBar;
import miuix.appcompat.internal.app.widget.ActionBarOverlayLayout;
import miuix.view.j;
import miuix.viewpager.widget.ViewPager;
import oh.C3113a;
import yh.C3727b;

/* JADX INFO: loaded from: classes6.dex */
public class SearchActionModeView extends FrameLayout implements Animator.AnimatorListener, k, TextWatcher, View.OnClickListener {

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public int f25135V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public boolean f25136W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public EditText f25137a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public ObjectAnimator f25138a0;
    public TextView b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public ActionBarContainer f25139b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ViewGroup f25140c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public ActionBarContainer f25141c0;
    public boolean d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public ActionBarView f25142d0;
    public h.b e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public View f25143e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public h.b f25144f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public View f25145f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f25146g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public FrameLayout f25147g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f25148h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public ArrayList f25149h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public Gh.b f25150i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public j.a f25151i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f25152j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public View.OnClickListener f25153j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public WeakReference<View> f25154k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public float f25155k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public WeakReference<View> f25156l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public boolean f25157l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public WeakReference<View> f25158m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public boolean f25159m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public WeakReference<View> f25160n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public int f25161n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public WeakReference<View> f25162o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public int f25163o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public WeakReference<View> f25164p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public final int f25165p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int[] f25166q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public final int f25167q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f25168r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public final int f25169r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f25170s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public final int f25171s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f25172t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public boolean f25173t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f25174u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public boolean f25175u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public final Rect f25176v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f25177w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public boolean f25178w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f25179x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public final a f25180x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f25181y;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            SearchActionModeView searchActionModeView = SearchActionModeView.this;
            EditText editText = searchActionModeView.f25137a;
            if (editText == null || !editText.isAttachedToWindow()) {
                return;
            }
            Vi.a aVar = (Vi.a) Vi.a.b.b(searchActionModeView.getContext());
            EditText editText2 = searchActionModeView.f25137a;
            editText2.requestFocus();
            InputMethodManager inputMethodManager = aVar.f9466a;
            inputMethodManager.viewClicked(editText2);
            inputMethodManager.showSoftInput(editText2, 0);
        }
    }

    public class b implements miuix.view.a {
        public b() {
        }

        @Override // miuix.view.a
        public final void a(boolean z4) {
            View tabContainer;
            if (!z4 || (tabContainer = SearchActionModeView.this.f25139b0.getTabContainer()) == null) {
                return;
            }
            tabContainer.setVisibility(8);
        }

        @Override // miuix.view.a
        public final void d(float f10, boolean z4) {
        }

        @Override // miuix.view.a
        public final void g(boolean z4) {
            SearchActionModeView searchActionModeView = SearchActionModeView.this;
            if (z4) {
                searchActionModeView.f25139b0.setVisibility(searchActionModeView.f25179x ? 4 : 8);
                return;
            }
            View tabContainer = searchActionModeView.f25139b0.getTabContainer();
            if (tabContainer != null) {
                tabContainer.setVisibility(0);
            }
            searchActionModeView.f25139b0.setVisibility(0);
        }
    }

    public class c implements miuix.view.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f25184a = 0;
        public int b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f25185c = 0;
        public int d;
        public int e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f25186f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public ActionBarView f25187g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public View f25188h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public Kh.b f25189i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public boolean f25190j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f25191k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public View f25192l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public View f25193m;

        public c() {
        }

        @Override // miuix.view.a
        public final void a(boolean z4) {
            SearchActionModeView searchActionModeView = SearchActionModeView.this;
            if (z4) {
                j.a aVar = searchActionModeView.f25151i0;
                if (aVar != null) {
                    ((ActionBarOverlayLayout.e.a) aVar).a(this.f25191k);
                    ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
                    if (!actionBarOverlayLayout.f24962l) {
                        actionBarOverlayLayout.f24962l = true;
                        ActionBar actionBar = actionBarOverlayLayout.e;
                        if (actionBar != null) {
                            ((ActionBarImpl) actionBar).F();
                        }
                    }
                }
                if (!searchActionModeView.f25179x) {
                    searchActionModeView.setContentViewTranslation(0.0f);
                    Kh.b bVar = this.f25189i;
                    if (bVar != null) {
                        bVar.a(this.f25191k, 0);
                        searchActionModeView.g(searchActionModeView.getViewHeight() + searchActionModeView.f25170s, 0);
                    } else {
                        searchActionModeView.g(searchActionModeView.f25170s, 0);
                    }
                }
                View view = this.f25193m;
                if (view != null && searchActionModeView.f25179x) {
                    view.setPadding(view.getPaddingLeft(), Math.max(searchActionModeView.getViewHeight() + searchActionModeView.f25170s, searchActionModeView.f25174u), this.f25193m.getPaddingRight(), searchActionModeView.f25177w);
                }
            } else {
                j.a aVar2 = searchActionModeView.f25151i0;
                if (aVar2 != null) {
                    ((ActionBarOverlayLayout.e.a) aVar2).a(0);
                }
                if (!searchActionModeView.f25179x) {
                    Kh.b bVar2 = this.f25189i;
                    if (bVar2 != null) {
                        bVar2.a(0, 0);
                    }
                    searchActionModeView.setContentViewTranslation(0.0f);
                    searchActionModeView.g(searchActionModeView.f25181y, searchActionModeView.f25135V);
                }
                View view2 = this.f25193m;
                if (view2 != null && searchActionModeView.f25179x) {
                    view2.setPadding(view2.getPaddingLeft(), searchActionModeView.f25174u, this.f25193m.getPaddingRight(), searchActionModeView.f25177w);
                }
            }
            searchActionModeView.setTranslationY(this.d + this.e);
            searchActionModeView.f25143e0.setTranslationY(searchActionModeView.getTranslationY() + searchActionModeView.getHeight());
        }

        @Override // miuix.view.a
        public final void d(float f10, boolean z4) {
            if (!z4) {
                f10 = 1.0f - f10;
            }
            SearchActionModeView searchActionModeView = SearchActionModeView.this;
            searchActionModeView.setTranslationY(this.d + (this.e * f10));
            searchActionModeView.f25143e0.setTranslationY(searchActionModeView.getTranslationY() + searchActionModeView.getHeight());
            int i10 = this.f25191k;
            int iMax = Math.max(i10, Math.round(i10 * f10));
            if (!searchActionModeView.f25179x) {
                if (z4) {
                    if (this.f25189i != null) {
                        searchActionModeView.setContentViewTranslation((f10 * searchActionModeView.getViewHeight()) + ((1.0f - f10) * this.f25186f));
                        this.f25189i.a(iMax, 0);
                    } else {
                        searchActionModeView.setContentViewTranslation(searchActionModeView.getTranslationY() - ((1.0f - f10) * searchActionModeView.f25170s));
                    }
                } else if (this.f25189i != null) {
                    searchActionModeView.setContentViewTranslation((int) (((1.0f - f10) * ((this.d - searchActionModeView.getViewHeight()) - searchActionModeView.f25170s)) + searchActionModeView.getViewHeight() + searchActionModeView.f25170s));
                    this.f25189i.a(iMax, 0);
                } else {
                    searchActionModeView.setContentViewTranslation(searchActionModeView.getTranslationY() - ((1.0f - f10) * searchActionModeView.f25170s));
                }
            }
            j.a aVar = searchActionModeView.f25151i0;
            if (aVar != null) {
                ((ActionBarOverlayLayout.e.a) aVar).a(iMax);
            }
        }

        @Override // miuix.view.a
        public final void g(boolean z4) {
            ActionBarView actionBarView;
            SearchActionModeView searchActionModeView = SearchActionModeView.this;
            this.f25187g = searchActionModeView.getActionBarView();
            WeakReference<View> weakReference = searchActionModeView.f25158m;
            this.f25188h = weakReference != null ? weakReference.get() : null;
            WeakReference<View> weakReference2 = searchActionModeView.f25162o;
            this.f25192l = weakReference2 != null ? weakReference2.get() : null;
            WeakReference<View> weakReference3 = searchActionModeView.f25164p;
            this.f25193m = weakReference3 != null ? weakReference3.get() : null;
            WeakReference<View> weakReference4 = searchActionModeView.f25160n;
            KeyEvent.Callback callback = weakReference4 != null ? (View) weakReference4.get() : null;
            if (callback instanceof Kh.b) {
                this.f25189i = (Kh.b) callback;
            }
            if (searchActionModeView.f25161n0 == Integer.MAX_VALUE) {
                ((View) searchActionModeView.getParent()).getLocationInWindow(searchActionModeView.f25166q);
                searchActionModeView.f25161n0 = searchActionModeView.f25166q[1];
            }
            View view = this.f25188h;
            if (view != null) {
                view.setAlpha(0.0f);
            }
            if (z4 && (actionBarView = this.f25187g) != null) {
                this.f25190j = actionBarView.getExpandState() == 0;
            }
            if (this.f25188h != null) {
                Kh.b bVar = this.f25189i;
                if (bVar != null) {
                    this.f25191k = bVar.getNestedScrollableValue();
                }
                ActionBarView actionBarView2 = this.f25187g;
                if (actionBarView2 != null) {
                    int top = actionBarView2.getTop();
                    int collapsedHeight = this.f25187g.getCollapsedHeight();
                    int expandedHeight = this.f25187g.getExpandedHeight();
                    if (this.f25187g.getExpandState() == 0) {
                        top += collapsedHeight;
                    } else if (this.f25187g.getExpandState() == 1) {
                        top += expandedHeight;
                    }
                    this.d = top;
                    this.e = -top;
                    this.f25187g.getTop();
                    if (this.f25189i != null && !this.f25190j && searchActionModeView.f25179x) {
                        this.f25191k += -(expandedHeight - collapsedHeight);
                    }
                } else {
                    this.f25188h.getLocationInWindow(searchActionModeView.f25166q);
                    int i10 = searchActionModeView.f25166q[1] - searchActionModeView.f25161n0;
                    this.d = i10;
                    this.e = -i10;
                }
            }
            if (z4) {
                View view2 = this.f25188h;
                if (view2 != null) {
                    this.f25184a = view2.getImportantForAccessibility();
                    this.f25188h.setImportantForAccessibility(4);
                }
                View view3 = this.f25192l;
                if (view3 != null) {
                    this.b = view3.getImportantForAccessibility();
                    this.f25192l.setImportantForAccessibility(4);
                }
                View view4 = this.f25193m;
                if (view4 != null) {
                    this.f25185c = view4.getImportantForAccessibility();
                    this.f25193m.setImportantForAccessibility(1);
                }
                searchActionModeView.setTranslationY(this.d);
                if (searchActionModeView.f25179x) {
                    return;
                }
                int i11 = this.d - searchActionModeView.f25170s;
                this.f25186f = i11;
                searchActionModeView.setContentViewTranslation(i11);
                searchActionModeView.g(searchActionModeView.f25170s, 0);
                return;
            }
            j.a aVar = searchActionModeView.f25151i0;
            if (aVar != null) {
                ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
                if (actionBarOverlayLayout.f24962l) {
                    actionBarOverlayLayout.f24962l = false;
                    ActionBar actionBar = actionBarOverlayLayout.e;
                    if (actionBar != null) {
                        ((ActionBarImpl) actionBar).F();
                    }
                }
            }
            View view5 = this.f25188h;
            if (view5 != null) {
                view5.setImportantForAccessibility(this.f25184a);
            }
            View view6 = this.f25192l;
            if (view6 != null) {
                view6.setImportantForAccessibility(this.b);
            }
            View view7 = this.f25193m;
            if (view7 != null) {
                view7.setImportantForAccessibility(this.f25185c);
            }
            if (searchActionModeView.f25179x || this.f25189i == null) {
                return;
            }
            searchActionModeView.setContentViewTranslation(searchActionModeView.getViewHeight() + searchActionModeView.f25170s);
            this.f25189i.a(0, 0);
            searchActionModeView.g(0, 0);
        }
    }

    public class d implements miuix.view.a {
        public d() {
        }

        @Override // miuix.view.a
        public final void a(boolean z4) {
            SearchActionModeView searchActionModeView = SearchActionModeView.this;
            if (z4) {
                if (searchActionModeView.f25137a.getText().length() > 0) {
                    searchActionModeView.f25143e0.setVisibility(8);
                }
            } else {
                searchActionModeView.f25143e0.setVisibility(8);
                searchActionModeView.f25143e0.setAlpha(1.0f);
                searchActionModeView.f25143e0.setTranslationY(0.0f);
            }
        }

        @Override // miuix.view.a
        public final void d(float f10, boolean z4) {
            if (!z4) {
                f10 = 1.0f - f10;
            }
            SearchActionModeView.this.f25143e0.setAlpha(f10);
        }

        @Override // miuix.view.a
        public final void g(boolean z4) {
            if (z4) {
                SearchActionModeView searchActionModeView = SearchActionModeView.this;
                searchActionModeView.f25143e0.setOnClickListener(searchActionModeView);
                searchActionModeView.f25143e0.setVisibility(0);
                searchActionModeView.f25143e0.setAlpha(0.0f);
            }
        }
    }

    public class e implements miuix.view.a {
        public e() {
        }

        @Override // miuix.view.a
        public final void a(boolean z4) {
            SearchActionModeView searchActionModeView = SearchActionModeView.this;
            if (!z4) {
                searchActionModeView.f25137a.removeTextChangedListener(searchActionModeView);
                return;
            }
            int i10 = searchActionModeView.f25170s;
            searchActionModeView.setPaddingRelative(searchActionModeView.getPaddingStart(), searchActionModeView.f25168r + i10, searchActionModeView.getPaddingEnd(), searchActionModeView.getPaddingBottom());
            ViewGroup.LayoutParams layoutParams = searchActionModeView.getLayoutParams();
            layoutParams.height = searchActionModeView.f25165p0 + i10;
            b(1.0f, searchActionModeView.f25169r0);
            searchActionModeView.setLayoutParams(layoutParams);
        }

        public final void b(float f10, int i10) {
            float f11 = 1.0f - f10;
            SearchActionModeView searchActionModeView = SearchActionModeView.this;
            if (Zh.h.c(searchActionModeView)) {
                f11 = f10 - 1.0f;
            }
            int measuredWidth = searchActionModeView.b.getMeasuredWidth();
            if (searchActionModeView.b.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) searchActionModeView.b.getLayoutParams();
                measuredWidth += marginLayoutParams.getMarginEnd() + marginLayoutParams.getMarginStart();
            }
            searchActionModeView.b.setTranslationX(measuredWidth * f11);
            int paddingStart = searchActionModeView.getPaddingStart();
            if (searchActionModeView.f25173t0 && searchActionModeView.f25175u0) {
                paddingStart -= searchActionModeView.f25176v0.left;
            }
            int iMax = Math.max(paddingStart, (int) (((measuredWidth - i10) * f10) + i10));
            if (searchActionModeView.f25140c.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) searchActionModeView.f25140c.getLayoutParams();
                marginLayoutParams2.setMarginEnd(iMax);
                searchActionModeView.f25140c.setLayoutParams(marginLayoutParams2);
            }
        }

        @Override // miuix.view.a
        public final void d(float f10, boolean z4) {
            if (!z4) {
                f10 = 1.0f - f10;
            }
            SearchActionModeView searchActionModeView = SearchActionModeView.this;
            int iRound = Math.round(searchActionModeView.f25170s * f10);
            searchActionModeView.setPaddingRelative(searchActionModeView.getPaddingStart(), searchActionModeView.f25168r + iRound, searchActionModeView.getPaddingEnd(), searchActionModeView.getPaddingBottom());
            ViewGroup.LayoutParams layoutParams = searchActionModeView.getLayoutParams();
            layoutParams.height = searchActionModeView.f25165p0 + iRound;
            b(f10, searchActionModeView.f25169r0);
            searchActionModeView.setLayoutParams(layoutParams);
        }

        @Override // miuix.view.a
        public final void g(boolean z4) {
            float f10 = z4 ? 0.0f : 1.0f;
            SearchActionModeView searchActionModeView = SearchActionModeView.this;
            b(f10, searchActionModeView.f25169r0);
            if (z4) {
                searchActionModeView.f25137a.getText().clear();
                searchActionModeView.f25137a.addTextChangedListener(searchActionModeView);
            } else {
                searchActionModeView.f25137a.removeTextChangedListener(searchActionModeView);
                searchActionModeView.f25137a.getText().clear();
            }
        }
    }

    public class f implements miuix.view.a {
        public f() {
        }

        @Override // miuix.view.a
        public final void a(boolean z4) {
        }

        @Override // miuix.view.a
        public final void d(float f10, boolean z4) {
            if (!z4) {
                f10 = 1.0f - f10;
            }
            ActionBarContainer splitActionBarContainer = SearchActionModeView.this.getSplitActionBarContainer();
            if (splitActionBarContainer != null) {
                splitActionBarContainer.setTranslationY(f10 * splitActionBarContainer.getHeight());
            }
        }

        @Override // miuix.view.a
        public final void g(boolean z4) {
        }
    }

    public SearchActionModeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.d = false;
        this.e = null;
        this.f25144f = null;
        this.f25166q = new int[2];
        this.f25170s = -1;
        this.f25161n0 = Integer.MAX_VALUE;
        this.f25173t0 = true;
        this.f25175u0 = false;
        this.f25176v0 = new Rect();
        this.f25178w0 = false;
        this.f25180x0 = new a();
        setAlpha(0.0f);
        this.f25165p0 = context.getResources().getDimensionPixelSize(C3113a.f.miuix_appcompat_search_view_default_height);
        this.f25167q0 = context.getResources().getDimensionPixelOffset(C3113a.f.miuix_appcompat_search_mode_bg_padding_top);
        Resources resources = context.getResources();
        int i10 = C3113a.f.miuix_appcompat_search_mode_bg_padding;
        this.f25169r0 = resources.getDimensionPixelOffset(i10);
        int i11 = Ih.k.f3826a;
        TypedValue typedValue = new TypedValue();
        context.getResources().getValue(i10, typedValue, true);
        this.f25146g = (int) TypedValue.complexToFloat(typedValue.data);
        this.f25171s0 = Ih.k.n(getContext()) ? 16 : 27;
        this.f25152j = 0;
        this.f25148h = false;
    }

    private View getContentView() {
        WeakReference<View> weakReference = this.f25156l;
        if (weakReference != null && weakReference.get() != null) {
            return this.f25156l.get();
        }
        WeakReference<View> weakReference2 = this.f25154k;
        ViewGroup viewGroup = weakReference2 != null ? (ViewGroup) weakReference2.get() : null;
        if (viewGroup == null) {
            return null;
        }
        View viewFindViewById = viewGroup.findViewById(R.id.content);
        this.f25156l = new WeakReference<>(viewFindViewById);
        return viewFindViewById;
    }

    private Rect getWindowInsetsPaddingRect() {
        Rect rect = new Rect(0, 0, 0, 0);
        WindowInsetsCompat rootWindowInsets = ViewCompat.getRootWindowInsets(this);
        Insets insets = rootWindowInsets != null ? rootWindowInsets.getInsets(WindowInsetsCompat.Type.systemBars()) : null;
        if (insets == null) {
            return rect;
        }
        rect.top = insets.top;
        rect.bottom = insets.bottom;
        if (getLayoutDirection() == 1) {
            rect.left = insets.right;
            rect.right = insets.left;
        } else {
            rect.left = insets.left;
            rect.right = insets.right;
        }
        return rect;
    }

    public final void a() {
        ObjectAnimator objectAnimator = this.f25138a0;
        if (objectAnimator != null) {
            objectAnimator.removeAllListeners();
            this.f25138a0.cancel();
            this.f25138a0.setTarget(null);
            this.f25138a0 = null;
        }
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        View view;
        if ((editable == null ? 0 : editable.length()) != 0) {
            if (this.f25172t != 0 || (view = this.f25143e0) == null) {
                return;
            }
            view.setVisibility(8);
            return;
        }
        View view2 = this.f25143e0;
        if (view2 != null) {
            view2.setVisibility(0);
        }
        Vi.a aVar = (Vi.a) Vi.a.b.b(getContext());
        EditText editText = this.f25137a;
        editText.requestFocus();
        InputMethodManager inputMethodManager = aVar.f9466a;
        inputMethodManager.viewClicked(editText);
        inputMethodManager.showSoftInput(editText, 0);
    }

    @Override // miuix.appcompat.internal.app.widget.k
    public final void b() {
        a();
        this.d = false;
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup != null) {
            viewGroup.removeView(this);
        }
        this.f25139b0 = null;
        this.f25142d0 = null;
        ArrayList arrayList = this.f25149h0;
        if (arrayList != null) {
            arrayList.clear();
            this.f25149h0 = null;
        }
        if (this.f25151i0 != null) {
            this.f25151i0 = null;
        }
        this.f25141c0 = null;
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        this.f25172t = charSequence == null ? 0 : charSequence.length();
    }

    @Override // miuix.appcompat.internal.app.widget.k
    public final void c(miuix.view.a aVar) {
        if (aVar == null) {
            return;
        }
        if (this.f25149h0 == null) {
            this.f25149h0 = new ArrayList();
        }
        if (this.f25149h0.contains(aVar)) {
            return;
        }
        this.f25149h0.add(aVar);
    }

    public final void d(TextView textView, TextView textView2) {
        if (textView == null || textView2 == null) {
            return;
        }
        Context context = textView.getContext();
        float dimensionPixelSize = context.getResources().getDimensionPixelSize(C3113a.f.miuix_appcompat_search_edit_text_size);
        float f10 = context.getResources().getDisplayMetrics().density;
        float f11 = dimensionPixelSize / f10;
        int i10 = this.f25171s0;
        if (f11 > i10) {
            textView.setTextSize(1, i10);
        }
        if (context.getResources().getDimensionPixelSize(C3113a.f.miuix_appcompat_search_action_mode_cancel_text_size) / f10 > i10) {
            textView2.setTextSize(1, i10);
        }
    }

    @Override // miuix.appcompat.internal.app.widget.k
    public final void e(boolean z4) {
        getActionBarView();
        getActionBarContainer();
        getSplitActionBarContainer();
        float f10 = getResources().getDisplayMetrics().density;
        i(f10);
        k(f10, this.f25152j);
        this.f25136W = z4;
        ObjectAnimator objectAnimator = this.f25138a0;
        if (objectAnimator != null) {
            objectAnimator.removeAllListeners();
            this.f25138a0.cancel();
            this.f25138a0.setTarget(null);
            this.f25138a0 = null;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "AnimationProgress", 0.0f, 1.0f);
        objectAnimatorOfFloat.addListener(this);
        objectAnimatorOfFloat.setDuration(400L);
        objectAnimatorOfFloat.setInterpolator(EaseManager.getInterpolator(0, 0.98f, 0.75f));
        this.f25138a0 = objectAnimatorOfFloat;
        if (z4) {
            if (this.f25149h0 == null) {
                this.f25149h0 = new ArrayList();
            }
            this.f25149h0.add(new e());
            if (this.f25158m != null) {
                this.f25149h0.add(new c());
                this.f25149h0.add(new b());
                this.f25149h0.add(new f());
            }
            if (getDimView() != null) {
                this.f25149h0.add(new d());
            }
            WeakReference<View> weakReference = this.f25154k;
            ActionBarOverlayLayout actionBarOverlayLayout = weakReference != null ? (ActionBarOverlayLayout) weakReference.get() : null;
            if (actionBarOverlayLayout != null) {
                actionBarOverlayLayout.setOverlayMode(true);
            }
        }
        Context baseContext = getContext() instanceof ContextThemeWrapper ? ((ContextThemeWrapper) getContext()).getBaseContext() : null;
        if ((baseContext instanceof Activity) && ((Activity) baseContext).isDestroyed()) {
            a();
            ActionBarView actionBarView = this.f25142d0;
            if (actionBarView != null) {
                actionBarView.setLifecycleOwner(null);
                this.f25142d0 = null;
            }
            this.f25139b0 = null;
            this.f25141c0 = null;
        } else {
            ArrayList arrayList = this.f25149h0;
            if (arrayList != null) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((miuix.view.a) it.next()).g(z4);
                }
            }
            this.f25138a0.start();
        }
        if (!this.f25136W) {
            this.f25178w0 = false;
            this.f25137a.clearFocus();
            ((InputMethodManager) getContext().getSystemService("input_method")).hideSoftInputFromWindow(this.f25137a.getWindowToken(), 0);
        } else {
            this.f25137a.setFocusable(true);
            this.f25137a.setFocusableInTouchMode(true);
            if (hasWindowFocus()) {
                this.f25180x0.run();
            } else {
                this.f25178w0 = true;
            }
        }
    }

    @Override // miuix.appcompat.internal.app.widget.k
    public final void f(C3727b c3727b) {
        this.d = true;
        j(true);
    }

    public final void g(int i10, int i11) {
        View contentView = getContentView();
        if (contentView != null) {
            contentView.setPaddingRelative(contentView.getPaddingStart(), i10 + this.f25181y, contentView.getPaddingEnd(), i11 + this.f25135V);
        }
    }

    public ActionBarContainer getActionBarContainer() {
        if (this.f25139b0 == null) {
            WeakReference<View> weakReference = this.f25154k;
            ViewGroup viewGroup = weakReference != null ? (ViewGroup) weakReference.get() : null;
            if (viewGroup != null) {
                int i10 = 0;
                while (true) {
                    if (i10 >= viewGroup.getChildCount()) {
                        break;
                    }
                    View childAt = viewGroup.getChildAt(i10);
                    if (childAt.getId() == C3113a.h.action_bar_container && (childAt instanceof ActionBarContainer)) {
                        this.f25139b0 = (ActionBarContainer) childAt;
                        break;
                    }
                    i10++;
                }
            }
            ActionBarContainer actionBarContainer = this.f25139b0;
            if (actionBarContainer != null) {
                int i11 = ((ViewGroup.MarginLayoutParams) actionBarContainer.getLayoutParams()).topMargin;
                this.f25163o0 = i11;
                if (i11 > 0) {
                    setPaddingRelative(getPaddingStart(), this.f25168r + this.f25170s + this.f25163o0, getPaddingEnd(), getPaddingBottom());
                }
            }
        }
        return this.f25139b0;
    }

    public ActionBarView getActionBarView() {
        if (this.f25142d0 == null) {
            WeakReference<View> weakReference = this.f25154k;
            ViewGroup viewGroup = weakReference != null ? (ViewGroup) weakReference.get() : null;
            if (viewGroup != null) {
                this.f25142d0 = (ActionBarView) viewGroup.findViewById(C3113a.h.action_bar);
            }
        }
        return this.f25142d0;
    }

    public float getAnimationProgress() {
        return this.f25155k0;
    }

    public View getCustomView() {
        return this.f25145f0;
    }

    public View getDimView() {
        if (this.f25143e0 == null) {
            WeakReference<View> weakReference = this.f25154k;
            ViewStub viewStub = null;
            ViewGroup viewGroup = weakReference != null ? (ViewGroup) weakReference.get() : null;
            if (viewGroup != null) {
                int childCount = viewGroup.getChildCount() - 1;
                while (true) {
                    if (childCount < 0) {
                        break;
                    }
                    if (viewGroup.getChildAt(childCount).getId() == C3113a.h.search_mask_vs) {
                        viewStub = (ViewStub) viewGroup.getChildAt(childCount);
                        break;
                    }
                    childCount--;
                }
                if (viewStub != null) {
                    this.f25143e0 = viewStub.inflate();
                } else {
                    this.f25143e0 = viewGroup.findViewById(C3113a.h.search_mask);
                }
            }
        }
        FrameLayout frameLayout = this.f25147g0;
        if (frameLayout != null) {
            frameLayout.setVisibility(0);
        }
        return this.f25143e0;
    }

    public EditText getSearchInput() {
        return this.f25137a;
    }

    public ActionBarContainer getSplitActionBarContainer() {
        if (this.f25141c0 == null) {
            WeakReference<View> weakReference = this.f25154k;
            ViewGroup viewGroup = weakReference != null ? (ViewGroup) weakReference.get() : null;
            if (viewGroup != null) {
                int i10 = 0;
                while (true) {
                    if (i10 >= viewGroup.getChildCount()) {
                        break;
                    }
                    View childAt = viewGroup.getChildAt(i10);
                    if (childAt.getId() == C3113a.h.split_action_bar && (childAt instanceof ActionBarContainer)) {
                        this.f25141c0 = (ActionBarContainer) childAt;
                        break;
                    }
                    i10++;
                }
            }
        }
        return this.f25141c0;
    }

    @Override // miuix.appcompat.internal.app.widget.k
    public int getViewHeight() {
        return this.f25165p0;
    }

    public ViewPager getViewPager() {
        WeakReference<View> weakReference = this.f25154k;
        ActionBarOverlayLayout actionBarOverlayLayout = weakReference != null ? (ActionBarOverlayLayout) weakReference.get() : null;
        if (actionBarOverlayLayout == null || !((ActionBarImpl) actionBarOverlayLayout.getActionBar()).B()) {
            return null;
        }
        return (ViewPager) actionBarOverlayLayout.findViewById(C3113a.h.view_pager);
    }

    @Override // miuix.appcompat.internal.app.widget.k
    public final void h() {
        this.f25137a.setFocusable(false);
        this.f25137a.setFocusableInTouchMode(false);
        ObjectAnimator objectAnimator = this.f25138a0;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        FrameLayout frameLayout = this.f25147g0;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
    }

    public final void i(float f10) {
        WeakReference<View> weakReference = this.f25154k;
        ActionBarOverlayLayout actionBarOverlayLayout = weakReference != null ? (ActionBarOverlayLayout) weakReference.get() : null;
        boolean z4 = actionBarOverlayLayout != null ? actionBarOverlayLayout.f24982v0 : false;
        Gh.b bVar = this.f25150i;
        if (bVar != null && bVar.f3199a && (z4 || this.f25148h)) {
            this.f25152j = (int) (bVar.a() * f10);
        } else {
            this.f25152j = 0;
        }
    }

    public final void j(boolean z4) {
        if (z4) {
            WeakReference<View> weakReference = this.f25164p;
            View view = weakReference != null ? weakReference.get() : null;
            WeakReference<View> weakReference2 = this.f25158m;
            View view2 = weakReference2 != null ? weakReference2.get() : null;
            if ((view2 == null || view == null || view2.getParent() == view.getParent()) && view != null && (view.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) && !this.f25179x) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                marginLayoutParams.topMargin = getViewHeight();
                marginLayoutParams.bottomMargin = 0;
                view.setLayoutParams(marginLayoutParams);
                view.requestLayout();
            }
        }
    }

    public final void k(float f10, int i10) {
        int paddingEnd;
        Rect rect = new Rect(0, 0, 0, 0);
        if (this.f25173t0) {
            rect = getWindowInsetsPaddingRect();
            this.f25176v0.set(rect);
        }
        int i11 = ((int) (this.f25146g * f10)) + i10 + rect.left;
        boolean z4 = this.f25175u0;
        if (z4) {
            paddingEnd = getPaddingEnd();
        } else {
            paddingEnd = this.f25173t0 ? rect.right : getPaddingEnd();
            this.f25175u0 = true;
        }
        setPaddingRelative(i11, getPaddingTop(), paddingEnd, getPaddingBottom());
        TextView textView = this.b;
        h.b bVar = this.f25144f;
        textView.setPaddingRelative(bVar.f10638a, bVar.b, bVar.f10639c, bVar.d);
        int measuredWidth = this.b.getMeasuredWidth();
        if (this.b.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.b.getLayoutParams();
            int dimensionPixelSize = getResources().getDimensionPixelSize(C3113a.f.miuix_appcompat_search_action_mode_cancel_text_margin_end) + i10;
            if (marginLayoutParams.getMarginEnd() != dimensionPixelSize) {
                marginLayoutParams.setMarginEnd(dimensionPixelSize);
                this.b.setLayoutParams(marginLayoutParams);
            }
            measuredWidth += marginLayoutParams.getMarginEnd() + marginLayoutParams.getMarginStart();
        }
        if (this.f25140c.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.f25140c.getLayoutParams();
            int iMax = Math.max(getPaddingStart(), measuredWidth);
            if (marginLayoutParams2.getMarginEnd() == iMax && z4) {
                return;
            }
            marginLayoutParams2.setMarginEnd(iMax);
            this.f25140c.setLayoutParams(marginLayoutParams2);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.f25159m0 = true;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        if (this.f25159m0) {
            return;
        }
        this.f25138a0 = null;
        boolean z4 = this.f25136W;
        ArrayList arrayList = this.f25149h0;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((miuix.view.a) it.next()).a(z4);
            }
        }
        if (this.f25136W) {
            return;
        }
        WeakReference<View> weakReference = this.f25154k;
        ActionBarOverlayLayout actionBarOverlayLayout = weakReference != null ? (ActionBarOverlayLayout) weakReference.get() : null;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setOverlayMode(this.f25179x);
            actionBarOverlayLayout.i(false);
        }
        WeakReference<View> weakReference2 = this.f25158m;
        View view = weakReference2 != null ? weakReference2.get() : null;
        if (view != null) {
            view.setAlpha(1.0f);
        }
        setAlpha(0.0f);
        b();
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.f25159m0 = false;
        if (this.f25136W) {
            setAlpha(1.0f);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (this.f25153j0 != null) {
            if (view.getId() == C3113a.h.search_text_cancel || view.getId() == C3113a.h.search_mask) {
                this.f25153j0.onClick(view);
            }
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f25161n0 = Integer.MAX_VALUE;
        d(this.f25137a, this.b);
        this.f25175u0 = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        a();
        ActionBarView actionBarView = this.f25142d0;
        if (actionBarView != null) {
            actionBarView.setLifecycleOwner(null);
            this.f25142d0 = null;
        }
        this.f25139b0 = null;
        this.f25141c0 = null;
        this.f25178w0 = false;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.e = new h.b(this);
        Drawable background = getBackground();
        if (background != null) {
            Rect rect = new Rect();
            background.getPadding(rect);
            h.b bVar = this.e;
            bVar.b = rect.top;
            bVar.d = rect.bottom;
        }
        h.b bVar2 = this.e;
        if (bVar2.b == 0) {
            bVar2.b = this.f25167q0;
        }
        TextView textView = (TextView) findViewById(C3113a.h.search_text_cancel);
        this.b = textView;
        textView.setOnClickListener(this);
        this.f25144f = new h.b(this.b);
        ViewGroup viewGroup = (ViewGroup) findViewById(C3113a.h.search_container);
        this.f25140c = viewGroup;
        viewGroup.setForceDarkAllowed(false);
        EditText editText = (EditText) findViewById(R.id.input);
        this.f25137a = editText;
        d(editText, this.b);
        Folme.useAt(this.f25140c).touch().setScale(1.0f, new ITouchStyle.TouchType[0]).handleTouchOf(this.f25137a, new AnimConfig[0]);
        this.f25168r = this.e.b;
        View contentView = getContentView();
        if (contentView != null) {
            this.f25181y = contentView.getPaddingTop();
            this.f25135V = contentView.getPaddingBottom();
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z4, int i10, int i11, int i12, int i13) {
        super.onLayout(z4, i10, i11, i12, i13);
        View view = this.f25143e0;
        if (view != null) {
            view.setTranslationY((getTranslationY() + i13) - i11);
        }
        ObjectAnimator objectAnimator = this.f25138a0;
        if (objectAnimator == null || !objectAnimator.isRunning()) {
            float f10 = getResources().getDisplayMetrics().density;
            i(f10);
            k(f10, this.f25152j);
        }
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z4) {
        super.onWindowFocusChanged(z4);
        if (z4 && this.f25178w0) {
            this.f25178w0 = false;
            this.f25180x0.run();
        }
    }

    public void setAnchorApplyExtraPaddingByUser(boolean z4) {
        if (this.f25148h != z4) {
            this.f25148h = z4;
            float f10 = getResources().getDisplayMetrics().density;
            i(f10);
            k(f10, this.f25152j);
        }
    }

    public void setAnchorView(View view) {
        if (view == null || view.findViewById(C3113a.h.search_mode_stub) == null) {
            return;
        }
        this.f25158m = new WeakReference<>(view);
        if (view.getParent() != null) {
            this.f25160n = new WeakReference<>((View) view.getParent());
        }
    }

    public void setAnimateView(View view) {
        if (view != null) {
            this.f25162o = new WeakReference<>(view);
        }
    }

    public void setAnimatedViewListener(j.a aVar) {
        this.f25151i0 = aVar;
    }

    public void setAnimationProgress(float f10) {
        this.f25155k0 = f10;
        boolean z4 = this.f25136W;
        ArrayList arrayList = this.f25149h0;
        if (arrayList == null) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((miuix.view.a) it.next()).d(f10, z4);
        }
    }

    public void setContentViewTranslation(float f10) {
        View contentView = getContentView();
        if (contentView != null) {
            contentView.setTranslationY(f10);
        }
    }

    public void setCustomView(View view) {
        if (view == null || this.f25157l0) {
            return;
        }
        this.f25145f0 = view;
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.f25147g0 = frameLayout;
        frameLayout.setLayoutParams(layoutParams);
        this.f25147g0.setId(C3113a.h.searchActionMode_customFrameLayout);
        this.f25147g0.addView(this.f25145f0, layoutParams);
        this.f25147g0.setPadding(0, 0, 0, 0);
        getDimView();
        ((ViewGroup) this.f25143e0).addView(this.f25147g0, layoutParams);
        this.f25157l0 = true;
    }

    public void setExtraPaddingPolicy(Gh.b bVar) {
        if (this.f25150i != bVar) {
            this.f25150i = bVar;
            float f10 = getResources().getDisplayMetrics().density;
            i(f10);
            k(f10, this.f25152j);
        }
    }

    public void setFitWindowInsetsEnabled(boolean z4) {
        this.f25173t0 = z4;
    }

    public void setOnBackClickListener(View.OnClickListener onClickListener) {
        this.f25153j0 = onClickListener;
    }

    public void setOverlayModeView(ActionBarOverlayLayout actionBarOverlayLayout) {
        this.f25154k = new WeakReference<>(actionBarOverlayLayout);
        this.f25179x = actionBarOverlayLayout.f24964m;
    }

    public void setResultView(View view) {
        if (view == null || (((View) view.getParent()) instanceof Kh.a)) {
            return;
        }
        this.f25164p = new WeakReference<>(view);
        this.f25174u = view.getPaddingTop();
        this.f25177w = view.getPaddingBottom();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            int i10 = marginLayoutParams.topMargin;
            int i11 = marginLayoutParams.bottomMargin;
        }
    }
}
