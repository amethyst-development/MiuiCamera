package com.android.camera.imagecrop;

import A.S;
import A.X;
import S3.f;
import V3.Y;
import android.content.ContentResolver;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.Animation;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.android.camera.log.Log;
import com.faceunity.core.camera.FUCameraConstants;
import com.xiaomi.camera.base.ui.fragments.BaseFragmentV2;
import f3.C2329b;
import f3.C2331d;
import f3.C2332e;
import f8.C2347b;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentCropCircle extends BaseFragmentV2 implements Y, View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public CropView f15437a;
    public Uri b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f15438c = 0;

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public final int getB() {
        return 0;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return C2332e.fragment_crop_image;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "FragmentCropCircle";
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[IF]}, finally: {[IF, INVOKE, GOTO, MOVE_EXCEPTION, INVOKE, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Another duplicated slice has different insns count: {[IF]}, finally: {[IF, INVOKE, INVOKE, MOVE_EXCEPTION, INVOKE, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Incorrect finally slice size: {[IF, INVOKE, INVOKE, GOTO, MOVE_EXCEPTION, INVOKE, MOVE_EXCEPTION] complete}, expected: {[IF, INVOKE, INVOKE, MOVE_EXCEPTION, INVOKE, MOVE_EXCEPTION] complete} */
    /* JADX WARN: Finally extract failed */
    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public final void initView(@NonNull View view) {
        int i10;
        InputStream inputStreamOpenInputStream;
        super.initView(view);
        this.f15437a = (CropView) view.findViewById(C2331d.imageCropView);
        view.findViewById(C2331d.image_crop_back).setOnClickListener(this);
        view.findViewById(C2331d.image_crop_save).setOnClickListener(this);
        Uri uri = this.b;
        if (uri != null) {
            CropView cropView = this.f15437a;
            ContentResolver contentResolver = cropView.getContext().getContentResolver();
            try {
                InputStream inputStreamOpenInputStream2 = cropView.getContext().getContentResolver().openInputStream(uri);
                try {
                    int iG = new C2347b(inputStreamOpenInputStream2).g("Orientation", 0);
                    i10 = iG != 3 ? iG != 6 ? iG != 8 ? 0 : FUCameraConstants.FRONT_CAMERA_ORIENTATION : 90 : 180;
                    try {
                        inputStreamOpenInputStream2.close();
                    } catch (Exception e) {
                        e = e;
                        Log.e("ImageCrop", S.h(e, new StringBuilder("getBitmapDegree E: ")), new Object[0]);
                    }
                } finally {
                }
            } catch (Exception e2) {
                e = e2;
                i10 = 0;
            }
            Bitmap bitmapDecodeStream = null;
            try {
                inputStreamOpenInputStream = contentResolver.openInputStream(uri);
            } catch (IOException e4) {
                Log.e("CropView", X.h(e4, new StringBuilder("get null bitmap due to ")), new Object[0]);
            }
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inSampleSize = cropView.b(uri);
                options.inJustDecodeBounds = false;
                bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpenInputStream, null, options);
                if (i10 != 0) {
                    Matrix matrix = new Matrix();
                    matrix.postRotate(i10);
                    bitmapDecodeStream = Bitmap.createBitmap(bitmapDecodeStream, 0, 0, bitmapDecodeStream.getWidth(), bitmapDecodeStream.getHeight(), matrix, true);
                }
                if (inputStreamOpenInputStream != null) {
                    inputStreamOpenInputStream.close();
                }
                if (bitmapDecodeStream != null) {
                    cropView.setImageBitmap(bitmapDecodeStream);
                }
            } catch (Throwable th2) {
                if (inputStreamOpenInputStream != null) {
                    try {
                        inputStreamOpenInputStream.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                }
                throw th2;
            }
        }
    }

    @Override // V3.Y
    public final boolean onBackEvent(int i10) {
        return false;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        C2329b.a aVar;
        if (view.getId() == C2331d.image_crop_back) {
            if (getActivity() != null) {
                getActivity().finish();
                return;
            }
            return;
        }
        if (view.getId() == C2331d.image_crop_save) {
            Log.d(this.TAG, "onClick " + this.f15438c, new Object[0]);
            if (this.f15438c != 0) {
                Log.d(this.TAG, "Image crop processing " + this.f15438c, new Object[0]);
                return;
            }
            this.f15438c = 1;
            Uri cropImageUri = this.f15437a.getCropImageUri();
            if (cropImageUri != null && (aVar = C2329b.C0298b.f21989a.f21988a) != null) {
                aVar.a(cropImageUri);
            }
            if (getActivity() != null) {
                getActivity().finish();
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        String stringExtra = getActivity().getIntent().getStringExtra("key_select_img_uri");
        this.b = TextUtils.isEmpty(stringExtra) ? null : Uri.parse(stringExtra);
    }

    @Override // androidx.fragment.app.Fragment
    public final Animation onCreateAnimation(int i10, boolean z4, int i11) {
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        this.f15438c = 0;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void register(f fVar) {
        super.register(fVar);
        registerBackStack(this);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void unRegister(f fVar) {
        super.unRegister(fVar);
        unRegisterBackStack(this);
        if (getActivity() != null) {
            getActivity().finish();
        }
    }
}
