package E2;

import A.X;
import A.b4;
import L0.Z;
import android.widget.EditText;
import androidx.fragment.app.FragmentActivity;
import com.android.camera.R;
import com.android.camera.fragment.film.FragmentFilmGallery;
import com.android.camera.fragment.settings.CameraCamcorderPreferenceFragment;
import com.android.camera.fragment.videoprompter.FragmentVideoPrompterEdit;
import com.android.camera.log.Log;
import com.xiaomi.mimoji.gif.FragmentGifEdit;
import com.xiaomi.renderengine.log.LogRE;
import ge.C2648c;
import io.reactivex.functions.Consumer;
import j6.C2802g;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class q implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2121a;
    public final /* synthetic */ Object b;

    public /* synthetic */ q(Object obj, int i10) {
        this.f2121a = i10;
        this.b = obj;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera.fragment.film.FragmentFilmGallery.Cf(com.android.camera.fragment.film.FragmentFilmGallery, java.lang.Throwable):void */
    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        N3.a aVarRf;
        switch (this.f2121a) {
            case 0:
                FragmentVideoPrompterEdit.b bVar = (FragmentVideoPrompterEdit.b) obj;
                FragmentVideoPrompterEdit fragmentVideoPrompterEdit = (FragmentVideoPrompterEdit) this.b;
                FragmentActivity activity = fragmentVideoPrompterEdit.getActivity();
                if (activity == null || activity.isFinishing()) {
                    return;
                }
                if (bVar.b) {
                    b4.e(activity, fragmentVideoPrompterEdit.getString(R.string.gvq, 10), false);
                    G4.a.g("import_text_fail");
                    return;
                }
                if (bVar.d) {
                    b4.c(activity, R.string.gvp, false);
                    return;
                }
                if (bVar.f15050c) {
                    b4.c(activity, R.string.gvo, false);
                    G4.a.g("import_text_fail");
                    return;
                }
                String str = bVar.f15049a;
                if (str == null || str.isEmpty()) {
                    b4.c(activity, R.string.gvp, false);
                    G4.a.g("import_text_fail");
                    return;
                }
                if (str.length() + (fragmentVideoPrompterEdit.f15042i.getText() != null ? fragmentVideoPrompterEdit.f15042i.getText().length() : 0) > 6000) {
                    b4.c(activity, R.string.gvs, false);
                } else {
                    b4.c(activity, R.string.gvr, false);
                    G4.a.g("import_text_success");
                }
                EditText editText = fragmentVideoPrompterEdit.f15042i;
                if (editText == null || editText.getText() == null) {
                    return;
                }
                fragmentVideoPrompterEdit.f15042i.getText().insert(fragmentVideoPrompterEdit.f15042i.getSelectionStart(), str);
                return;
            case 1:
                ((K2.d) this.b).invoke(obj);
                return;
            case 2:
                Z z4 = (Z) this.b;
                Integer num = (Integer) obj;
                synchronized (z4) {
                    try {
                        int iIntValue = num.intValue();
                        if (iIntValue != 1) {
                            if (iIntValue != 2) {
                                if (iIntValue == 3 || iIntValue == 4) {
                                    z4.b();
                                }
                            } else if (z4.f4555g) {
                                z4.f4556h = true;
                                z4.b();
                            } else {
                                z4.f4556h = true;
                            }
                        } else if (z4.f4555g || z4.f4556h) {
                            z4.f4555g = true;
                            z4.b();
                        } else {
                            z4.f4555g = true;
                            z4.a(z4.b);
                        }
                    } finally {
                    }
                }
                return;
            case 3:
                ((V2.c) this.b).invoke(obj);
                return;
            case 4:
                Log.e(((FragmentFilmGallery) this.b).TAG, X.j((Throwable) obj, new StringBuilder("loadItemList: ")), new Object[0]);
                return;
            case 5:
                FragmentGifEdit.Zc((FragmentGifEdit) this.b, (Boolean) obj);
                return;
            case 6:
                LogRE.w(((C2648c) this.b).f22282a, "could not be delivered to the consumer when addPreviewRate");
                return;
            case 7:
                ((m3.n) this.b).f24041f.remove((com.android.camera.litegallery.a) obj);
                return;
            case 8:
                int i10 = CameraCamcorderPreferenceFragment.f14560e0;
                CameraCamcorderPreferenceFragment cameraCamcorderPreferenceFragment = (CameraCamcorderPreferenceFragment) this.b;
                cameraCamcorderPreferenceFragment.getClass();
                if ((((Boolean) obj).booleanValue() || !C2802g.d()) && (aVarRf = cameraCamcorderPreferenceFragment.rf()) != null) {
                    N3.d.l(aVarRf.G6(cameraCamcorderPreferenceFragment), cameraCamcorderPreferenceFragment);
                    return;
                }
                return;
            default:
                ((O1.u) this.b).invoke(obj);
                return;
        }
    }
}
