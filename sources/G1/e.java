package G1;

import A.C0644w3;
import android.text.TextUtils;
import androidx.exifinterface.media.ExifInterface;
import androidx.viewpager2.widget.ViewPager2;
import com.android.camera.data.data.o;
import com.android.camera.features.mode.polaroid.ui.FragmentPolaroidEdit;
import com.android.camera.log.Log;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.xiaomi.camera.base.ui.fragments.BaseFragmentV2;

/* JADX INFO: loaded from: classes2.dex */
public final class e extends ViewPager2.OnPageChangeCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FragmentPolaroidEdit f2980a;

    public e(FragmentPolaroidEdit fragmentPolaroidEdit) {
        this.f2980a = fragmentPolaroidEdit;
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public final void onPageSelected(int i10) {
        FragmentPolaroidEdit fragmentPolaroidEdit = this.f2980a;
        Log.d(((BaseFragmentV2) fragmentPolaroidEdit).TAG, C0644w3.i("onPageSelected, position : ", i10), new Object[0]);
        String str = fragmentPolaroidEdit.f13177j.f2546n.f2631a;
        if (TextUtils.equals(str, IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE)) {
            fragmentPolaroidEdit.e.setTextColor(o.x());
            fragmentPolaroidEdit.f13173f.setTextColor(-1);
        } else if (TextUtils.equals(str, ExifInterface.GPS_MEASUREMENT_2D)) {
            fragmentPolaroidEdit.f13173f.setTextColor(o.x());
            fragmentPolaroidEdit.e.setTextColor(-1);
        }
    }
}
