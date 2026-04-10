package Z2;

import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.android.camera.R;
import com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.recyclerview.SingleChoiceRecyclerView;
import com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.typeface.DownloadView;
import com.android.camera.log.Log;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.RequestOptions;
import com.bumptech.glide.request.target.Target;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends SingleChoiceRecyclerView.SingleChoiceRecyclerViewAdapter.SingleChoiceViewHolder {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final RequestOptions f10414i = RequestOptions.formatOf(DecodeFormat.PREFER_ARGB_8888).skipMemoryCache(false).diskCacheStrategy(DiskCacheStrategy.AUTOMATIC).autoClone();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f10415c;
    public final ViewGroup d;
    public final ImageView e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a f10416f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final DownloadView f10417g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final TextView f10418h;

    public class a implements RequestListener<Bitmap> {
        public a() {
        }

        @Override // com.bumptech.glide.request.RequestListener
        public final boolean onLoadFailed(@Nullable GlideException glideException, Object obj, Target<Bitmap> target, boolean z4) {
            return false;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, com.bumptech.glide.request.target.Target, com.bumptech.glide.load.DataSource, boolean] */
        @Override // com.bumptech.glide.request.RequestListener
        public final boolean onResourceReady(Bitmap bitmap, Object obj, Target<Bitmap> target, DataSource dataSource, boolean z4) {
            Bitmap bitmap2 = bitmap;
            c cVar = c.this;
            if (cVar.b == ((Integer) cVar.f15339a.getTag(R.id.editor_itemIndex)).intValue()) {
                StringBuilder sb2 = new StringBuilder("onResourceReady: resource > ");
                sb2.append(bitmap2 != null);
                Log.d("TypeFaceHolder", sb2.toString(), new Object[0]);
                cVar.e.setImageBitmap(bitmap2);
            }
            return false;
        }
    }

    public c(View view, int i10) {
        super(view);
        this.f10416f = new a();
        this.f10415c = i10;
        this.d = (ViewGroup) view.findViewById(R.id.text_edit_dialog_options_font_panel_item);
        this.e = (ImageView) view.findViewById(R.id.iv_item_background);
        if (i10 == 0) {
            this.f10418h = (TextView) view.findViewById(R.id.tv_font_name);
        } else {
            if (i10 != 1) {
                return;
            }
            this.f10417g = (DownloadView) view.findViewById(R.id.item_download);
        }
    }
}
