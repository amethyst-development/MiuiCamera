package K2;

import A.C0644w3;
import Cg.p;
import K2.m;
import V3.B;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.net.Uri;
import android.view.View;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import b3.C1349i;
import com.android.camera.fragment.watermark.wmSettingV2.imageCrop.WmFragmentSignaturePreview;
import com.android.camera.log.Log;
import com.google.android.material.search.SearchView;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import n9.C3012E;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class i implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4223a;
    public final /* synthetic */ Object b;

    public /* synthetic */ i(Object obj, int i10) {
        this.f4223a = i10;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f4223a) {
            case 0:
                WmFragmentSignaturePreview wmFragmentSignaturePreview = (WmFragmentSignaturePreview) this.b;
                Log.d("WmFragmentSignaturePreview", C0644w3.i("onClick ", wmFragmentSignaturePreview.f15196f), new Object[0]);
                int i10 = wmFragmentSignaturePreview.f15196f;
                if (i10 == 0) {
                    wmFragmentSignaturePreview.f15196f = 1;
                    Bitmap bitmap = wmFragmentSignaturePreview.f15199i;
                    if (bitmap == null) {
                        Log.d("WmFragmentSignaturePreview", "mPreviewBitmap is null", new Object[0]);
                        wmFragmentSignaturePreview.f15196f = 0;
                    } else {
                        C3012E c3012e = C3012E.f26691a;
                        com.xiaomi.cam.watermark.b bVarA = c3012e.a();
                        String strSubstring = null;
                        File file = new File(String.valueOf(bVarA != null ? bVarA.f18246a : null), "userData/resource/signature");
                        if (!file.exists()) {
                            file.mkdirs();
                        }
                        String absolutePath = file.getAbsolutePath();
                        Bitmap bitmapA = C1349i.a(bitmap, -1, false);
                        if (bitmapA == null) {
                            bitmapA = bitmap;
                        }
                        Bitmap bitmapA2 = C1349i.a(bitmap, ViewCompat.MEASURED_STATE_MASK, false);
                        if (bitmapA2 != null) {
                            bitmap = bitmapA2;
                        }
                        String str = new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.ENGLISH).format(new Date());
                        kotlin.jvm.internal.l.c(absolutePath);
                        Uri uriB = C1349i.b(bitmapA, absolutePath, str, "white", false);
                        Uri uriB2 = C1349i.b(bitmap, absolutePath, str, "black", false);
                        Log.d("WmFileUtil", "saveCropSignature->uriWhite:" + uriB + ", uriBlack " + uriB2, new Object[0]);
                        com.xiaomi.cam.watermark.b bVarA2 = c3012e.a();
                        Integer numValueOf = bVarA2 != null ? Integer.valueOf(Color.parseColor(bVarA2.q())) : null;
                        if (numValueOf != null && -16777216 == numValueOf.intValue()) {
                            uriB = uriB2;
                        }
                        if (uriB != null) {
                            String path = uriB.getPath();
                            if (path != null) {
                                strSubstring = path.substring(p.a0(path, '/', 0, 6) + 1);
                                kotlin.jvm.internal.l.e(strSubstring, "substring(...)");
                            }
                            com.xiaomi.cam.watermark.b bVarA3 = c3012e.a();
                            if (bVarA3 != null) {
                                bVarA3.e(true);
                            }
                            com.xiaomi.cam.watermark.b bVarA4 = c3012e.a();
                            if (bVarA4 != null) {
                                bVarA4.L("userData/current/signature/" + strSubstring, false);
                            }
                            com.xiaomi.cam.watermark.b bVarA5 = c3012e.a();
                            if (bVarA5 != null) {
                                bVarA5.H();
                            }
                            m.a aVar = m.b.f4229a.f4228a;
                            if (aVar != null) {
                                aVar.a(uriB);
                            }
                        }
                        FragmentActivity activity = wmFragmentSignaturePreview.getActivity();
                        if (activity != null) {
                            activity.finish();
                        }
                    }
                } else {
                    Log.d("WmFragmentSignaturePreview", C0644w3.i("Image handler processing ", i10), new Object[0]);
                }
                break;
            case 1:
                ((com.android.camera.features.mode.aiwatermark.a) this.b).getClass();
                B bA = B.a();
                if (bA != null) {
                    bA.Cg();
                }
                break;
            default:
                ((SearchView) this.b).lambda$setUpClearButton$2(view);
                break;
        }
    }
}
