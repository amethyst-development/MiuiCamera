package E2;

import android.text.Editable;
import android.text.TextWatcher;
import com.android.camera.R;
import com.android.camera.fragment.videoprompter.FragmentVideoPrompterEdit;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes2.dex */
public final class v implements TextWatcher {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FragmentVideoPrompterEdit f2126a;

    public v(FragmentVideoPrompterEdit fragmentVideoPrompterEdit) {
        this.f2126a = fragmentVideoPrompterEdit;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        FragmentVideoPrompterEdit fragmentVideoPrompterEdit = this.f2126a;
        if (editable == null) {
            fragmentVideoPrompterEdit.f15042i.setHint(fragmentVideoPrompterEdit.getString(R.string.gvk).replaceFirst("\n", ""));
        } else if (fragmentVideoPrompterEdit.f15042i.getHint() != null) {
            fragmentVideoPrompterEdit.f15042i.setHint((CharSequence) null);
        }
        fragmentVideoPrompterEdit.f15047n = false;
        fragmentVideoPrompterEdit.We();
        fragmentVideoPrompterEdit.sf();
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        if (i12 == 0) {
            FragmentVideoPrompterEdit fragmentVideoPrompterEdit = this.f2126a;
            if (fragmentVideoPrompterEdit.f15047n) {
                return;
            }
            w wVar = fragmentVideoPrompterEdit.f15045l;
            int i13 = i11 + i10;
            String strSubstring = charSequence.toString().substring(i10, i13);
            LinkedList linkedList = (LinkedList) wVar.f2127a;
            a aVar = new a();
            aVar.f2105a = strSubstring;
            aVar.b = i10;
            aVar.f2106c = i13;
            aVar.d = false;
            linkedList.push(aVar);
            ((LinkedList) wVar.b).clear();
        }
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        if (i11 == 0) {
            FragmentVideoPrompterEdit fragmentVideoPrompterEdit = this.f2126a;
            if (fragmentVideoPrompterEdit.f15047n) {
                return;
            }
            w wVar = fragmentVideoPrompterEdit.f15045l;
            int i13 = i12 + i10;
            CharSequence charSequenceSubSequence = charSequence.subSequence(i10, i13);
            LinkedList linkedList = (LinkedList) wVar.f2127a;
            a aVar = new a();
            aVar.f2105a = charSequenceSubSequence;
            aVar.b = i10;
            aVar.f2106c = i13;
            aVar.d = true;
            linkedList.push(aVar);
            ((LinkedList) wVar.b).clear();
        }
    }
}
