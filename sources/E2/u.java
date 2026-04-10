package E2;

import A.b4;
import android.text.InputFilter;
import android.text.Spanned;
import com.android.camera.R;
import com.android.camera.fragment.videoprompter.FragmentVideoPrompterEdit;
import com.google.android.exoplayer2.PlaybackException;

/* JADX INFO: loaded from: classes2.dex */
public final class u extends InputFilter.LengthFilter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FragmentVideoPrompterEdit f2125a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(FragmentVideoPrompterEdit fragmentVideoPrompterEdit) {
        super(PlaybackException.ERROR_CODE_DRM_UNSPECIFIED);
        this.f2125a = fragmentVideoPrompterEdit;
    }

    @Override // android.text.InputFilter.LengthFilter, android.text.InputFilter
    public final CharSequence filter(CharSequence charSequence, int i10, int i11, Spanned spanned, int i12, int i13) {
        if (spanned != null && spanned.length() == 6000 && i11 > 0) {
            b4.c(this.f2125a.getActivity(), R.string.gvy, false);
        }
        return super.filter(charSequence, i10, i11, spanned, i12, i13);
    }
}
