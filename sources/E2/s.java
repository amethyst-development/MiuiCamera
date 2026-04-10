package E2;

import android.content.DialogInterface;
import android.widget.TextView;
import com.android.camera.fragment.videoprompter.FragmentVideoPrompterEdit;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class s implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2123a;
    public final /* synthetic */ Object b;

    public /* synthetic */ s(Object obj, int i10) {
        this.f2123a = i10;
        this.b = obj;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera.fragment.videoprompter.FragmentVideoPrompterEdit.Zc(com.android.camera.fragment.videoprompter.FragmentVideoPrompterEdit):void */
    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i10) {
        switch (this.f2123a) {
            case 0:
                FragmentVideoPrompterEdit.Zc((FragmentVideoPrompterEdit) this.b);
                break;
            default:
                ((TextView) this.b).setTag(Integer.valueOf(i10));
                break;
        }
    }
}
