package F4;

import Ib.f;
import Ib.g;
import We.h;
import android.text.TextUtils;
import com.xiaomi.fenshen.FenShenCam;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements f<F4.a> {

    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f2741a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[FenShenCam.Message.values().length];
            try {
                iArr[FenShenCam.Message.NO_PERSON.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FenShenCam.Message.PREVIEW_NO_PERSON.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FenShenCam.Message.ALIGN_WARNING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[FenShenCam.Message.ALIGN_TOO_LARGE_OR_FAILED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f2741a = iArr;
            int[] iArr2 = new int[FenShenCam.Mode.values().length];
            try {
                iArr2[FenShenCam.Mode.PHOTO.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[FenShenCam.Mode.VIDEO.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[FenShenCam.Mode.MCOPY.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[FenShenCam.Mode.TIMEFREEZE.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            b = iArr2;
        }
    }

    @Override // Ib.f
    public final String a() {
        return "key_clone";
    }

    @Override // Ib.f
    public final void b(Object obj, g params) {
        F4.a aVar = (F4.a) obj;
        l.f(params, "params");
        int i10 = a.f2741a[aVar.b.ordinal()];
        String str = (i10 == 1 || i10 == 2) ? "NO_SUBJECT" : i10 != 3 ? i10 != 4 ? null : "TOO_MUCH_MOVEMENT" : "RETURN_ORIGINAL_POSITION";
        if (TextUtils.isEmpty(str)) {
            return;
        }
        int i11 = a.b[aVar.f2740a.ordinal()];
        if (i11 == 1) {
            params.a(str, "attr_clone_photo_capture_hint");
            return;
        }
        if (i11 == 2) {
            params.a(str, "attr_clone_video_capture_hint");
        } else if (i11 == 3) {
            params.a(str, "attr_freeze_frame_capture_hint");
        } else {
            if (i11 != 4) {
                throw new h();
            }
            params.a(str, "attr_time_freeze_capture_hint");
        }
    }

    @Override // Ib.f
    public final Class<F4.a> c() {
        return F4.a.class;
    }
}
