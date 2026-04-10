package miuix.recyclerview.card;

import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.miui.support.drawable.CardDrawable;
import com.miui.support.drawable.CardStateDrawable;
import miuix.animation.Folme;
import miuix.animation.styles.DrawableStateEffect;
import yi.d;
import yi.e;
import yi.f;
import yi.g;
import yi.h;
import zi.C3800b;

/* JADX INFO: loaded from: classes6.dex */
public class CardTouchHelperCallback extends ItemTouchHelper.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f26408a = new Paint(1);
    public RecyclerView.ViewHolder b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Drawable f26409c;
    public ViewOutlineProvider d;
    public boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f26410f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Drawable f26411g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public CardDrawable f26412h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f26413i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public BlurMaskFilter f26414j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f26415k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f26416l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f26417m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public ValueAnimator f26418n;

    public CardTouchHelperCallback() {
        new RectF();
        this.f26410f = -1;
        this.f26413i = -1;
        this.f26415k = false;
        this.f26416l = false;
        this.f26417m = 0;
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public final void clearView(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.ViewHolder viewHolder) {
        int i10;
        super.clearView(recyclerView, viewHolder);
        RecyclerView.ViewHolder viewHolder2 = this.b;
        if (viewHolder2 != null) {
            Folme.setDraggingState(viewHolder2.itemView, false);
            this.b.itemView.setBackground(this.f26409c);
            if (Build.VERSION.SDK_INT > 31) {
                this.b.itemView.setOutlineProvider(this.d);
                this.b.itemView.setClipToOutline(this.e);
            }
            this.b = null;
            this.f26409c = null;
            this.d = null;
        }
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        if (this.f26410f < 0 || adapter == null) {
            Log.e("CardTouchHelperCallback", "clearView start < 0 | adapter is null.");
            return;
        }
        int bindingAdapterPosition = viewHolder.getBindingAdapterPosition();
        int i11 = this.f26410f;
        if (i11 < bindingAdapterPosition) {
            if (i11 > 0) {
                i11--;
            }
            int i12 = bindingAdapterPosition - i11;
            i10 = ((i12 + 1) + i11) + 1 < adapter.getItemCount() ? i12 + 2 : bindingAdapterPosition - this.f26410f;
        } else {
            if (bindingAdapterPosition > 0) {
                bindingAdapterPosition--;
            }
            int i13 = i11 - bindingAdapterPosition;
            i10 = i13 + 1;
            if (bindingAdapterPosition + i10 + 1 < adapter.getItemCount()) {
                i10 = i13 + 2;
            }
            i11 = bindingAdapterPosition;
        }
        if (recyclerView.getScrollState() == 0 && !recyclerView.isComputingLayout()) {
            adapter.notifyItemRangeChanged(i11, i10);
        }
        this.f26410f = -1;
        this.f26416l = false;
        this.f26415k = false;
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public final int getMovementFlags(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.ViewHolder viewHolder) {
        return ItemTouchHelper.Callback.makeMovementFlags(recyclerView.getLayoutManager() instanceof GridLayoutManager ? 15 : 3, 0);
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public final void onChildDrawOver(@NonNull Canvas canvas, @NonNull RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, float f10, float f11, int i10, boolean z4) {
        int i11;
        super.onChildDrawOver(canvas, recyclerView, viewHolder, f10, f11, i10, z4);
        View view = viewHolder.itemView;
        BlurMaskFilter blurMaskFilter = this.f26414j;
        Paint paint = this.f26408a;
        if (blurMaskFilter == null) {
            if (this.f26413i == -1) {
                Resources.Theme theme = view.getContext().getTheme();
                Resources resources = view.getResources();
                int i12 = g.cardGroupRadius;
                TypedValue typedValue = new TypedValue();
                this.f26413i = (!theme.resolveAttribute(i12, typedValue, true) || (i11 = typedValue.resourceId) <= 0) ? 0 : resources.getDimensionPixelSize(i11);
            }
            BlurMaskFilter blurMaskFilter2 = new BlurMaskFilter(this.f26413i, BlurMaskFilter.Blur.OUTER);
            this.f26414j = blurMaskFilter2;
            paint.setMaskFilter(blurMaskFilter2);
        }
        paint.setColor(this.f26417m);
        float left = viewHolder.itemView.getLeft();
        float y10 = viewHolder.itemView.getY();
        float right = viewHolder.itemView.getRight();
        float y11 = viewHolder.itemView.getY() + viewHolder.itemView.getHeight();
        float f12 = this.f26413i;
        canvas.drawRoundRect(left, y10, right, y11, f12, f12, paint);
        if (this.f26416l) {
            this.f26416l = false;
            ValueAnimator valueAnimator = this.f26418n;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.f26418n.cancel();
            }
            ValueAnimator valueAnimatorOfArgb = ValueAnimator.ofArgb(this.f26415k ? f.a(view.getContext(), g.cardGroupItemDragShadowBackground) : view.getContext().getResources().getColor(h.miuix_color_transparent), this.f26415k ? view.getContext().getResources().getColor(h.miuix_color_transparent) : f.a(view.getContext(), g.cardGroupItemDragShadowBackground));
            this.f26418n = valueAnimatorOfArgb;
            valueAnimatorOfArgb.setDuration(300L);
            this.f26418n.setInterpolator(new AccelerateDecelerateInterpolator());
            this.f26418n.start();
            this.f26418n.addListener(new d(this, view, recyclerView));
            this.f26418n.addUpdateListener(new e(this, recyclerView));
        }
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public final boolean onMove(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.ViewHolder viewHolder, @NonNull RecyclerView.ViewHolder viewHolder2) {
        return true;
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public final void onSelectedChanged(RecyclerView.ViewHolder viewHolder, int i10) {
        int i11;
        super.onSelectedChanged(viewHolder, i10);
        this.f26416l = true;
        int dimensionPixelSize = 0;
        this.f26415k = viewHolder == null;
        StringBuilder sb2 = new StringBuilder("onSelectedChanged ");
        sb2.append(viewHolder == null ? "null" : Integer.valueOf(viewHolder.getBindingAdapterPosition()));
        sb2.append(" actionState=");
        sb2.append(i10);
        Log.i("CardTouchHelperCallback", sb2.toString());
        if (i10 == 0 || viewHolder == null) {
            return;
        }
        Folme.setDraggingState(viewHolder.itemView, true);
        this.b = viewHolder;
        View view = viewHolder.itemView;
        this.f26409c = view.getBackground();
        this.d = view.getOutlineProvider();
        this.e = view.getClipToOutline();
        this.f26410f = viewHolder.getBindingAdapterPosition();
        CardGroupAdapter cardGroupAdapter = viewHolder.getBindingAdapter() instanceof CardGroupAdapter ? (CardGroupAdapter) viewHolder.getBindingAdapter() : null;
        if (cardGroupAdapter == null || cardGroupAdapter.e() == Integer.MIN_VALUE) {
            return;
        }
        if (this.f26411g == null) {
            TypedArray typedArrayObtainStyledAttributes = view.getContext().obtainStyledAttributes(new int[]{g.cardGroupItemDragBackground});
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(0);
            typedArrayObtainStyledAttributes.recycle();
            this.f26411g = drawable;
        }
        if (this.f26413i == -1) {
            Resources.Theme theme = view.getContext().getTheme();
            Resources resources = view.getResources();
            int i12 = g.cardGroupRadius;
            TypedValue typedValue = new TypedValue();
            if (theme.resolveAttribute(i12, typedValue, true) && (i11 = typedValue.resourceId) > 0) {
                dimensionPixelSize = resources.getDimensionPixelSize(i11);
            }
            this.f26413i = dimensionPixelSize;
        }
        int i13 = Build.VERSION.SDK_INT;
        Drawable foreground = view.getForeground();
        if (foreground instanceof CardStateDrawable) {
            ((CardStateDrawable) foreground).setState(DrawableStateEffect.STATE_ENABLED);
        }
        if (i13 > 31) {
            view.setBackground(this.f26411g);
            float f10 = this.f26413i;
            C3800b.a aVar = new C3800b.a();
            aVar.b = 1;
            aVar.f30807a = f10;
            view.setOutlineProvider(aVar);
            view.setClipToOutline(true);
            return;
        }
        if (this.f26412h == null) {
            this.f26412h = new CardDrawable(new CardDrawable.a(), view.getResources());
            Drawable drawable2 = this.f26411g;
            int color = drawable2 instanceof ColorDrawable ? ((ColorDrawable) drawable2).getColor() : f.a(view.getContext(), g.cardGroupItemDragBackground);
            CardDrawable cardDrawable = this.f26412h;
            cardDrawable.f18101W = color;
            cardDrawable.f18109y.setColor(color);
            cardDrawable.invalidateSelf();
        }
        CardDrawable cardDrawable2 = this.f26412h;
        int i14 = this.f26413i;
        cardDrawable2.f18106c0 = i14;
        cardDrawable2.d = 1;
        cardDrawable2.d(i14, 1);
        cardDrawable2.invalidateSelf();
        view.setBackground(this.f26412h);
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public final void onSwiped(@NonNull RecyclerView.ViewHolder viewHolder, int i10) {
    }
}
