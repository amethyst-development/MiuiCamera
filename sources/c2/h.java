package c2;

import android.view.MotionEvent;
import android.view.View;
import androidx.viewpager.widget.ViewPager;
import com.android.camera.fragment.film.FragmentFilmPreview;
import com.android.camera.jacoco.JacocoForceIgnore;

/* JADX INFO: loaded from: classes2.dex */
public final class h implements View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f11641a = -1;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f11642c;
    public final /* synthetic */ FragmentFilmPreview d;

    /* JADX DEBUG: Incorrect args count in method signature: ()V */
    public h(FragmentFilmPreview fragmentFilmPreview, int i10, int i11) {
        this.d = fragmentFilmPreview;
        this.b = i10;
        this.f11642c = i11;
    }

    @Override // android.view.View.OnTouchListener
    @JacocoForceIgnore
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        ViewPager viewPager;
        int action = motionEvent.getAction();
        FragmentFilmPreview fragmentFilmPreview = this.d;
        if (action != 0) {
            if (action != 1 || (viewPager = fragmentFilmPreview.b) == null || fragmentFilmPreview.f14225c == null) {
                return false;
            }
            int i10 = this.f11641a;
            if (i10 >= 0) {
                viewPager.setCurrentItem(i10);
                this.f11641a = -1;
            }
            return true;
        }
        if (fragmentFilmPreview.b == null || fragmentFilmPreview.f14225c == null) {
            return false;
        }
        float x2 = motionEvent.getX();
        if (x2 < this.b) {
            int currentItem = fragmentFilmPreview.b.getCurrentItem();
            if (currentItem > 0) {
                this.f11641a = currentItem - 1;
            }
        } else {
            if (x2 < this.f11642c - r7) {
                return false;
            }
            int currentItem2 = fragmentFilmPreview.b.getCurrentItem();
            if (currentItem2 < fragmentFilmPreview.f14225c.getCount() - 1) {
                this.f11641a = currentItem2 + 1;
            }
        }
        return true;
    }
}
