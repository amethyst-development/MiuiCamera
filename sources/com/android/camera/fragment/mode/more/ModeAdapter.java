package com.android.camera.fragment.mode.more;

import A.C0589l2;
import A.C0644w3;
import A.O;
import A.W;
import K2.j;
import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.ModeEditorActivity;
import com.android.camera.R;
import com.android.camera.data.data.d;
import com.android.camera.data.observeable.VMFeature;
import com.android.camera.fragment.mode.FragmentMoreModeBase;
import com.android.camera.log.Log;
import com.android.camera.ui.k0;
import com.android.camera2.compat.theme.MiThemeCompat;
import e0.p;
import f0.u0;
import j2.InterfaceC2787a;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import k2.C2834g;
import miuix.animation.Folme;
import miuix.animation.ITouchStyle;
import miuix.animation.base.AnimConfig;
import miuix.animation.controller.AnimState;
import miuix.animation.property.ViewProperty;
import s0.C3290b;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class ModeAdapter extends RecyclerView.Adapter<ModeViewHolder> implements InterfaceC2787a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f14418a;
    public Context b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p f14419c;
    public Object d;
    public FragmentMoreModeBase e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f14420f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f14421g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f14422h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public FragmentMoreModeBase f14423i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public VMFeature f14424j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public FragmentMoreModeBase f14425k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f14426l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f14427m;

    public class a extends GridLayoutManager.SpanSizeLookup {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ GridLayoutManager f14428a;

        public a(GridLayoutManager gridLayoutManager) {
            this.f14428a = gridLayoutManager;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
        public final int getSpanSize(int i10) {
            ModeAdapter modeAdapter = ModeAdapter.this;
            if (modeAdapter.getItemViewType(i10) == 1 && modeAdapter.f14420f == 0) {
                return this.f14428a.getSpanCount();
            }
            return 1;
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f14429a;
        public int b;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.Object, java.util.List] */
    @Override // j2.InterfaceC2787a
    public final void a(int i10, @NonNull d dVar) {
        if (i10 == -1) {
            this.d.add(dVar);
            notifyItemInserted(this.d.size());
        } else {
            this.d.add(i10 - this.f14427m, dVar);
            notifyItemInserted(i10);
        }
        if (this.f14427m != 0) {
            notifyItemChanged(0);
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Object, java.util.List] */
    @Override // j2.InterfaceC2787a
    public final boolean b(int i10, int i11) {
        int i12;
        int size = this.d.size();
        int i13 = this.f14427m;
        int i14 = i11 - i13;
        if (size <= i14 || this.d.size() <= (i12 = i10 - i13) || i14 < 0 || i12 < 0) {
            return false;
        }
        ?? r02 = this.d;
        r02.add(i14, (d) r02.remove(i12));
        notifyItemMoved(i10, i11);
        if (this.f14427m == 0) {
            return true;
        }
        notifyItemChanged(0);
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.List] */
    @Override // j2.InterfaceC2787a
    public final void c(int i10) {
        this.d.remove(i10 - this.f14427m);
        notifyItemRemoved(i10);
        if (this.f14427m != 0) {
            notifyItemChanged(0);
        }
    }

    @Override // j2.InterfaceC2787a
    public final void d(String str) {
        this.f14426l = str;
    }

    public final List<d> e() {
        CopyOnWriteArrayList copyOnWriteArrayListN = this.f14419c.n();
        return copyOnWriteArrayListN.isEmpty() ? new ArrayList() : copyOnWriteArrayListN.subList(0, copyOnWriteArrayListN.size() - 1);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.Object, java.util.List] */
    public final boolean f() {
        if (!this.f14423i.ma()) {
            return false;
        }
        List<d> listE = e();
        if (this.d.size() != listE.size()) {
            return true;
        }
        for (int i10 = 0; i10 < this.d.size(); i10++) {
            if (!((d) this.d.get(i10)).f12804p.equals(listE.get(i10).f12804p)) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Method merged with bridge method: onBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b1  */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onBindViewHolder(@NonNull ModeViewHolder modeViewHolder, int i10) {
        int i11;
        int i12;
        float f10;
        boolean z4 = true;
        if (modeViewHolder.getItemViewType() != 2 && modeViewHolder.getItemViewType() != 1 && modeViewHolder.getItemViewType() != 6 && modeViewHolder.getItemViewType() != -1) {
            d item = getItem(i10);
            modeViewHolder.itemView.setTag(item);
            if (item.f12799k != -1) {
                modeViewHolder.b.setTag(0);
                int i13 = item.f12799k;
                TextView textView = modeViewHolder.b;
                textView.setText(i13);
                textView.setContentDescription(null);
            } else if (item.f12802n != null) {
                modeViewHolder.b.setTag(0);
                String str = item.f12802n;
                TextView textView2 = modeViewHolder.b;
                textView2.setText(str);
                textView2.setContentDescription(null);
            }
            if (item.f12793c != -1) {
                modeViewHolder.f14430a.setImageResource(MiThemeCompat.getImpl().getOperationTab().getResId(this.f14421g == 1 ? item.d : item.f12793c));
                Y.d.f10231c.f(modeViewHolder.f14430a, R.color.more_menu_pop_up_icon_bg, Y.a.f10219f.h() && !(this.b instanceof ModeEditorActivity));
                if (C3290b.b()) {
                    boolean z7 = C3593b.f29847h;
                    C3593b.C0436b.f29857a.getClass();
                    if (C3593b.T()) {
                        f10 = 0.882f;
                    } else {
                        if (C3290b.f()) {
                            boolean z10 = C3593b.f29847h;
                            C3593b.C0436b.f29857a.k0();
                        }
                        f10 = 1.0f;
                    }
                    modeViewHolder.f14430a.setScaleX(f10);
                    modeViewHolder.f14430a.setScaleY(f10);
                    modeViewHolder.itemView.setRotation(this.f14422h);
                    if (getItemViewType(i10) == 5 || getItemViewType(i10) == 8) {
                        modeViewHolder.c(false);
                    } else if (getItemViewType(i10) == 7 || getItemViewType(i10) == 9) {
                        if (this.f14424j == null) {
                            this.f14424j = (VMFeature) Z.a.d().a(VMFeature.class);
                        }
                        modeViewHolder.c(!this.f14423i.ma());
                        String featureNameByLocalMode = VMFeature.getFeatureNameByLocalMode(Integer.parseInt(item.f12804p));
                        Integer num = this.f14424j.getState().get(featureNameByLocalMode);
                        if (!TextUtils.isEmpty(featureNameByLocalMode) && num != null) {
                            int downloadingProgress = VMFeature.getDownloadingProgress(num.intValue());
                            int scope = VMFeature.getScope(num.intValue());
                            StringBuilder sbB = C0589l2.b(scope, downloadingProgress, "onBindViewHolder scope = ", ", progress = ", ", state = ");
                            sbB.append(num);
                            Log.d("BaseModeAdapter", sbB.toString(), new Object[0]);
                            if ((scope == 16 && num.intValue() == 17) || scope == 4096) {
                                modeViewHolder.d();
                            } else if (scope == 16 && num.intValue() == 18) {
                                modeViewHolder.f();
                            }
                            if (scope == 4096 && downloadingProgress < 100 && downloadingProgress > 0) {
                                modeViewHolder.e(downloadingProgress);
                            }
                        }
                    } else {
                        modeViewHolder.c(false);
                    }
                }
            }
            Log.d("BaseModeAdapter", "onBindViewHolder " + ((Object) modeViewHolder.b.getText()) + ", viewType = " + modeViewHolder.getItemViewType(), new Object[0]);
            boolean z11 = Y.a.f10219f.h() && !(this.b instanceof ModeEditorActivity);
            if (modeViewHolder.getItemViewType() == 3 || modeViewHolder.getItemViewType() == 10) {
                modeViewHolder.f14430a.setAlpha(0.3f);
                modeViewHolder.b.setTextColor(Y.d.f10231c.a(R.color.mode_edit_icon_disable_name_color, z11));
            } else {
                modeViewHolder.f14430a.setAlpha(1.0f);
                modeViewHolder.b.setTextColor(Y.d.f10231c.a(R.color.more_mode_edit_common_list_text_color, z11));
            }
        }
        if (modeViewHolder.getItemViewType() != 1) {
            d item2 = getItem(i10);
            if (item2.f12804p.equals(this.f14426l)) {
                modeViewHolder.itemView.setVisibility(4);
                Log.d("BaseModeAdapter", W.h(new StringBuilder("onBindViewHolder , mSelectValue "), item2.f12804p, " setInvisible"), new Object[0]);
            } else {
                modeViewHolder.itemView.setVisibility(0);
                Log.d("BaseModeAdapter", W.h(new StringBuilder("onBindViewHolder , mSelectValue "), item2.f12804p, " setVisible"), new Object[0]);
            }
        } else {
            i(modeViewHolder.itemView);
            modeViewHolder.itemView.setImportantForAccessibility(2);
        }
        if (modeViewHolder.getItemViewType() == 5) {
            Y.d.f10231c.c(modeViewHolder.f14430a, R.drawable.shape_more_mode_item_edit_bg, R.color.more_mode_item_edit_bg_color, true);
        }
        View view = modeViewHolder.itemView;
        Folme.useAt(view).touch().setScale(1.0f, ITouchStyle.TouchType.DOWN).setTint(this.f14423i.ma() ? 0.0f : 0.3f, 0.0f, 0.0f, 0.0f).handleTouchOf(view, new AnimConfig[0]);
        if ((this.f14418a & 4) != 0) {
            if (getItemViewType(i10) == 0 || getItemViewType(i10) == 7) {
                i11 = 5;
            } else {
                i11 = 5;
                if (getItemViewType(i10) != 5 && getItemViewType(i10) != 11) {
                    return;
                }
            }
            AnimConfig ease = new AnimConfig().setEase(-2, 0.9f, 0.3f);
            ease.addListeners(new C2834g(this));
            AnimConfig ease2 = new AnimConfig().setEase(6, 200.0f);
            ease2.addListeners(new k0(this, 1));
            if (this.f14421g == 1) {
                i12 = 11;
            } else {
                i12 = i11;
                z4 = false;
            }
            int iM9 = this.f14423i.m9() * C3290b.n().b.n(((u0) Z.a.i().v(u0.class)).b());
            if (getItemViewType(i10) == i12 || i10 - this.f14427m >= iM9) {
                this.f14418a &= -5;
            }
            if (z4) {
                View view2 = modeViewHolder.itemView;
                AnimState animState = new AnimState(TypedValues.TransitionType.S_FROM);
                ViewProperty viewProperty = ViewProperty.ALPHA;
                Folme.useAt(view2).state().fromTo(animState.add(viewProperty, 0.0d), j.k(TypedValues.TransitionType.S_TO, viewProperty, 1.0d), ease2);
                AnimState animState2 = new AnimState("transFrom");
                ViewProperty viewProperty2 = ViewProperty.TRANSLATION_Y;
                Folme.useAt(view2).state().fromTo(animState2.add(viewProperty2, 0.0d), j.k("transTo", viewProperty2, 0.0d), ease);
                return;
            }
            View view3 = modeViewHolder.itemView;
            AnimState animState3 = new AnimState(TypedValues.TransitionType.S_FROM);
            ViewProperty viewProperty3 = ViewProperty.ALPHA;
            Folme.useAt(view3).state().fromTo(animState3.add(viewProperty3, 0.0d), j.k(TypedValues.TransitionType.S_TO, viewProperty3, 1.0d), ease2);
            AnimState animState4 = new AnimState("transFrom");
            ViewProperty viewProperty4 = ViewProperty.TRANSLATION_Y;
            Folme.useAt(view3).state().fromTo(animState4.add(viewProperty4, 0.0d), j.k("transTo", viewProperty4, 0.0d), ease);
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.List] */
    @Override // j2.InterfaceC2787a
    public final d getItem(int i10) {
        return (d) this.d.get(Math.max(i10 - this.f14427m, 0));
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.List] */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.d.size() + this.f14427m;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i10) {
        if (i10 == 0 && this.f14420f != 1) {
            return 1;
        }
        FragmentMoreModeBase fragmentMoreModeBase = this.f14423i;
        if (fragmentMoreModeBase.ma()) {
            int i11 = Integer.parseInt(getItem(i10).f12804p);
            if (i11 == 163) {
                return 10;
            }
            fragmentMoreModeBase.getClass();
            if (i11 == 224 || i11 == 164) {
                return 10;
            }
        }
        int i12 = this.f14421g;
        if (i12 != 0) {
            if (i12 == 1) {
                if (Integer.parseInt(getItem(i10).f12804p) == 255) {
                    return 11;
                }
                if (fragmentMoreModeBase.We(Integer.parseInt(getItem(i10).f12804p))) {
                    return 7;
                }
            }
        } else {
            if (Integer.parseInt(getItem(i10).f12804p) == 255) {
                return 5;
            }
            if (fragmentMoreModeBase.We(Integer.parseInt(getItem(i10).f12804p))) {
                return 7;
            }
        }
        return super.getItemViewType(i10);
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Object, java.util.List] */
    public final void h() {
        if (Integer.parseInt(getItem(getItemCount() - 1).f12804p) == 255) {
            this.d.remove((getItemCount() - 1) - this.f14427m);
        }
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object, java.util.List] */
    public final void i(View view) {
        boolean zP = C3290b.P();
        Context context = this.b;
        if (zP) {
            view.setLayoutParams(new ViewGroup.LayoutParams(context.getResources().getDimensionPixelSize(R.dimen.c27), context.getResources().getDimensionPixelSize(R.dimen.c26)));
            return;
        }
        int iM9 = this.f14423i.m9();
        int size = this.d.size();
        int i10 = this.f14420f;
        int iMax = 0;
        if (i10 == 0) {
            int iB = ((u0) Z.a.i().v(u0.class)).b();
            if (iB == 4) {
                iB = 0;
            }
            int iHeight = C3290b.x().height() - context.getResources().getDimensionPixelOffset(R.dimen.cut);
            int i11 = (size / iM9) + (size % iM9 == 0 ? 0 : 1);
            int iN = C3290b.n().b.n(iB);
            if (i11 >= iN) {
                i11 = iN;
            }
            int dimensionPixelOffset = context.getResources().getDimensionPixelOffset(R.dimen.cuc);
            StringBuilder sb2 = new StringBuilder("getHeaderHeightForNormal ");
            int i12 = iHeight - (i11 * dimensionPixelOffset);
            sb2.append(i12);
            sb2.append(", showHeight = ");
            androidx.concurrent.futures.a.h(sb2, iHeight, ", itemHeight = ", dimensionPixelOffset, ", row = ");
            androidx.concurrent.futures.a.h(sb2, i11, ", type = ", i10, ", preLine = ");
            Log.d("MoreModeHelper", O.c(sb2, iM9, size, ", size = "), new Object[0]);
            iMax = Math.max(i12, 0);
        }
        view.setLayoutParams(new ViewGroup.LayoutParams(1, iMax));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(@NonNull RecyclerView recyclerView) {
        super.onAttachedToRecyclerView(recyclerView);
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
            gridLayoutManager.setSpanSizeLookup(new a(gridLayoutManager));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public final RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        Context context = this.b;
        if (i10 == 1) {
            View view = new View(context);
            i(view);
            return new ModeViewHolder(view, i10);
        }
        ViewGroup viewGroup2 = (ViewGroup) LayoutInflater.from(context).inflate(R.layout.ejt, viewGroup, false);
        this.f14423i.getClass();
        ModeViewHolder modeViewHolder = new ModeViewHolder(viewGroup2, i10);
        viewGroup2.setOnClickListener(this.e);
        viewGroup2.setOnLongClickListener(this.f14425k);
        return modeViewHolder;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(@NonNull RecyclerView.ViewHolder viewHolder) {
        ModeViewHolder modeViewHolder = (ModeViewHolder) viewHolder;
        super.onViewAttachedToWindow(modeViewHolder);
        modeViewHolder.itemView.setRotation(this.f14422h);
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void setItems(List<d> list) {
        if (this.f14423i.ma() || !list.equals(this.f14419c.n())) {
            this.d = list;
        } else if (C3290b.P() || C3290b.L()) {
            this.d = new ArrayList(e());
        } else {
            this.d = new ArrayList(list);
        }
        notifyDataSetChanged();
    }

    public final void setRotate(int i10) {
        if (!C3290b.b()) {
            this.f14422h = i10;
        } else if (this.f14422h != i10) {
            notifyDataSetChanged();
        }
        Log.d("BaseModeAdapter", C0644w3.i("setRotate ", i10), new Object[0]);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i10, @NonNull List list) {
        ModeViewHolder modeViewHolder = (ModeViewHolder) viewHolder;
        if (list.isEmpty()) {
            onBindViewHolder(modeViewHolder, i10);
            return;
        }
        if (list.get(0) instanceof b) {
            b bVar = (b) list.get(0);
            bVar.getClass();
            Log.d("BaseModeAdapter", "onBindViewHolderPayloads ,position = " + i10 + ", viewType = " + modeViewHolder.getItemViewType() + ", payloads = " + bVar.f14429a, new Object[0]);
            int i11 = bVar.b;
            if (i11 == 17) {
                modeViewHolder.d();
                return;
            }
            if (i11 == 18) {
                modeViewHolder.f();
                return;
            }
            int i12 = bVar.f14429a;
            if (i12 >= 100 || i12 <= 0) {
                return;
            }
            modeViewHolder.e(i12);
        }
    }
}
