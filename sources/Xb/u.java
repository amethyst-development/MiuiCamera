package Xb;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.android.camera.fragment.dialog.RotatableDialogFragment;
import com.android.camera.log.Log;

/* JADX INFO: loaded from: classes5.dex */
public final class u {
    public static void a(FragmentManager fragmentManager, RotatableDialogFragment rotatableDialogFragment, String str) {
        if (fragmentManager == null) {
            return;
        }
        FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
        fragmentTransactionBeginTransaction.add(rotatableDialogFragment, str);
        try {
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        } catch (IllegalStateException e) {
            Log.w("FragmentUtils", e);
        }
    }

    public static void b(FragmentManager fragmentManager, int i10, Fragment fragment, String str) {
        if (fragmentManager == null) {
            return;
        }
        FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
        fragmentTransactionBeginTransaction.replace(i10, fragment, str);
        try {
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        } catch (IllegalStateException e) {
            Log.w("FragmentUtils", e);
        }
    }

    public static boolean c(FragmentManager fragmentManager, String str) {
        Fragment fragmentFindFragmentByTag;
        if (fragmentManager == null || str == null || (fragmentFindFragmentByTag = fragmentManager.findFragmentByTag(str)) == null) {
            return false;
        }
        FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
        fragmentTransactionBeginTransaction.remove(fragmentFindFragmentByTag);
        try {
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            return true;
        } catch (IllegalStateException e) {
            Log.w("FragmentUtils", e);
            return true;
        }
    }
}
