package com.android.camera2.compat.theme.custom.mm.top.editor;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.android.camera.R;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/android/camera2/compat/theme/custom/mm/top/editor/TopEditorViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", "icon", "Lcom/airbnb/lottie/LottieAnimationView;", "getIcon", "()Lcom/airbnb/lottie/LottieAnimationView;", "setIcon", "(Lcom/airbnb/lottie/LottieAnimationView;)V", "text", "Landroid/widget/TextView;", "getText", "()Landroid/widget/TextView;", "setText", "(Landroid/widget/TextView;)V", "app_globalRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TopEditorViewHolder extends RecyclerView.ViewHolder {
    private LottieAnimationView icon;
    private TextView text;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TopEditorViewHolder(View itemView) {
        super(itemView);
        l.f(itemView, "itemView");
        View viewFindViewById = itemView.findViewById(R.id.top_editor_item_icon);
        l.e(viewFindViewById, "findViewById(...)");
        this.icon = (LottieAnimationView) viewFindViewById;
        View viewFindViewById2 = itemView.findViewById(R.id.top_editor_item_text);
        l.e(viewFindViewById2, "findViewById(...)");
        this.text = (TextView) viewFindViewById2;
    }

    public final LottieAnimationView getIcon() {
        return this.icon;
    }

    public final TextView getText() {
        return this.text;
    }

    public final void setIcon(LottieAnimationView lottieAnimationView) {
        l.f(lottieAnimationView, "<set-?>");
        this.icon = lottieAnimationView;
    }

    public final void setText(TextView textView) {
        l.f(textView, "<set-?>");
        this.text = textView;
    }
}
