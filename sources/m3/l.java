package m3;

import A.M;
import android.os.Handler;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.litegallery.GalleryOnItemTouchListener;
import com.android.camera.log.Log;

/* JADX INFO: loaded from: classes2.dex */
public final class l extends GestureDetector.SimpleOnGestureListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f24037a;
    public final /* synthetic */ GalleryOnItemTouchListener b;

    public l(GalleryOnItemTouchListener galleryOnItemTouchListener, RecyclerView recyclerView) {
        this.b = galleryOnItemTouchListener;
        this.f24037a = recyclerView;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final void onLongPress(@NonNull MotionEvent motionEvent) {
        float x2 = motionEvent.getX();
        float y10 = motionEvent.getY();
        RecyclerView recyclerView = this.f24037a;
        View viewFindChildViewUnder = recyclerView.findChildViewUnder(x2, y10);
        if (viewFindChildViewUnder != null) {
            int childAdapterPosition = recyclerView.getChildAdapterPosition(viewFindChildViewUnder);
            String str = GalleryOnItemTouchListener.e;
            GalleryOnItemTouchListener galleryOnItemTouchListener = this.b;
            if (g.c(recyclerView, childAdapterPosition)) {
                galleryOnItemTouchListener.b = true;
                int i10 = galleryOnItemTouchListener.f15509c;
                if (childAdapterPosition != i10) {
                    if (i10 != -1) {
                        Log.d(GalleryOnItemTouchListener.e, "onLongPress: pre mSelectedPosition: " + galleryOnItemTouchListener.f15509c, new Object[0]);
                        galleryOnItemTouchListener.b(recyclerView, false);
                    }
                    galleryOnItemTouchListener.f15509c = childAdapterPosition;
                    galleryOnItemTouchListener.b(recyclerView, true);
                    int i11 = galleryOnItemTouchListener.f15509c;
                    Handler handler = galleryOnItemTouchListener.d;
                    if (handler == null) {
                        Log.w(GalleryOnItemTouchListener.e, "autoQuitSelectedState mHandler == null", new Object[0]);
                    } else {
                        handler.removeCallbacksAndMessages(null);
                        handler.postDelayed(new androidx.profileinstaller.c(galleryOnItemTouchListener, i11, 2, recyclerView), 5000L);
                    }
                }
                Log.d(GalleryOnItemTouchListener.e, "onLongPress: mSelectedPosition: " + galleryOnItemTouchListener.f15509c, new Object[0]);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0059, code lost:
    
        if (r8 == false) goto L20;
     */
    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onSingleTapUp(@NonNull MotionEvent motionEvent) {
        GalleryOnItemTouchListener galleryOnItemTouchListener = this.b;
        if (galleryOnItemTouchListener.b) {
            int i10 = galleryOnItemTouchListener.f15509c;
            RecyclerView recyclerView = this.f24037a;
            RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i10);
            View view = viewHolderFindViewHolderForAdapterPosition != null ? viewHolderFindViewHolderForAdapterPosition.itemView : null;
            String str = GalleryOnItemTouchListener.e;
            if (view == null) {
                Log.w(str, "notInShareAndDeleteRegion select == null", new Object[0]);
            } else {
                View viewFindViewById = view.findViewById(v.share);
                View viewFindViewById2 = view.findViewById(v.delete);
                if (viewFindViewById == null || viewFindViewById2 == null) {
                    Log.w(str, "notInShareAndDeleteRegion share == null || delete == null", new Object[0]);
                } else {
                    boolean zA = GalleryOnItemTouchListener.a(viewFindViewById, motionEvent.getRawX(), motionEvent.getRawY());
                    boolean zA2 = GalleryOnItemTouchListener.a(viewFindViewById2, motionEvent.getRawX(), motionEvent.getRawY());
                    Log.d(str, M.f("notInShareAndDeleteRegion inShareRegion = ", ", inDeleteRegion = ", zA, zA2), new Object[0]);
                    if (!zA) {
                    }
                }
            }
            if (!galleryOnItemTouchListener.b) {
                return true;
            }
            galleryOnItemTouchListener.b = false;
            galleryOnItemTouchListener.b(recyclerView, false);
            galleryOnItemTouchListener.f15509c = -1;
            return true;
        }
        return false;
    }
}
