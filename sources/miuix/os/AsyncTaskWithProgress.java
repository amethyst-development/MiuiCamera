package miuix.os;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.AsyncTask;
import android.os.Bundle;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import java.text.NumberFormat;
import java.util.HashMap;
import miuix.androidbasewidget.widget.ProgressBar;
import miuix.appcompat.app.ProgressDialog;

/* JADX INFO: loaded from: classes6.dex */
public abstract class AsyncTaskWithProgress<Params, Result> extends AsyncTask<Params, Integer, Result> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final HashMap<String, AsyncTaskWithProgress<?, ?>> f25948c = new HashMap<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f25949a;
    public volatile ProgressDialogFragment b;

    public static class ProgressDialogFragment extends DialogFragment {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public AsyncTaskWithProgress<?, ?> f25950a;

        @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
        public final void onCancel(DialogInterface dialogInterface) {
            AsyncTaskWithProgress<?, ?> asyncTaskWithProgress = this.f25950a;
            if (asyncTaskWithProgress != null) {
                HashMap<String, AsyncTaskWithProgress<?, ?>> map = AsyncTaskWithProgress.f25948c;
                asyncTaskWithProgress.getClass();
            }
            super.onCancel(dialogInterface);
        }

        @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
        public final void onCreate(Bundle bundle) {
            super.onCreate(bundle);
            AsyncTaskWithProgress<?, ?> asyncTaskWithProgress = AsyncTaskWithProgress.f25948c.get(getArguments().getString("task"));
            this.f25950a = asyncTaskWithProgress;
            if (asyncTaskWithProgress == null) {
                FragmentTransaction fragmentTransactionBeginTransaction = getFragmentManager().beginTransaction();
                fragmentTransactionBeginTransaction.remove(this);
                fragmentTransactionBeginTransaction.commit();
            }
        }

        @Override // androidx.fragment.app.DialogFragment
        public final Dialog onCreateDialog(Bundle bundle) {
            if (this.f25950a == null) {
                return super.onCreateDialog(bundle);
            }
            FragmentActivity activity = getActivity();
            AsyncTaskWithProgress<?, ?> asyncTaskWithProgress = this.f25950a;
            HashMap<String, AsyncTaskWithProgress<?, ?>> map = AsyncTaskWithProgress.f25948c;
            asyncTaskWithProgress.getClass();
            ProgressDialog progressDialog = new ProgressDialog(activity, 0);
            progressDialog.f24614h = 0;
            NumberFormat percentInstance = NumberFormat.getPercentInstance();
            progressDialog.f24615i = percentInstance;
            percentInstance.setMaximumFractionDigits(0);
            this.f25950a.getClass();
            this.f25950a.getClass();
            progressDialog.setTitle((CharSequence) null);
            this.f25950a.getClass();
            this.f25950a.getClass();
            progressDialog.setMessage(null);
            this.f25950a.getClass();
            progressDialog.f24614h = 0;
            this.f25950a.getClass();
            ProgressBar progressBar = progressDialog.e;
            if (progressBar != null) {
                progressBar.setIndeterminate(false);
            }
            this.f25950a.getClass();
            this.f25950a.getClass();
            progressDialog.r(0);
            progressDialog.s(this.f25950a.f25949a);
            this.f25950a.getClass();
            progressDialog.f24554a.x(-2, null, null);
            progressDialog.setCancelable(false);
            return progressDialog;
        }

        @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
        public final void onStart() {
            super.onStart();
            AsyncTaskWithProgress<?, ?> asyncTaskWithProgress = this.f25950a;
            if (asyncTaskWithProgress != null) {
                asyncTaskWithProgress.b = this;
            }
        }

        @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
        public final void onStop() {
            AsyncTaskWithProgress<?, ?> asyncTaskWithProgress = this.f25950a;
            if (asyncTaskWithProgress != null) {
                asyncTaskWithProgress.b = null;
            }
            super.onStop();
        }
    }

    @Override // android.os.AsyncTask
    public final void onCancelled() {
        f25948c.remove("AsyncTaskWithProgress@" + hashCode());
        throw null;
    }

    @Override // android.os.AsyncTask
    public final void onPostExecute(Result result) {
        f25948c.remove("AsyncTaskWithProgress@" + hashCode());
        throw null;
    }

    @Override // android.os.AsyncTask
    public final void onPreExecute() {
        f25948c.put("AsyncTaskWithProgress@" + hashCode(), this);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object[]] */
    @Override // android.os.AsyncTask
    public final void onProgressUpdate(Integer[] numArr) {
        Integer[] numArr2 = numArr;
        super.onProgressUpdate(numArr2);
        this.f25949a = numArr2[0].intValue();
        if (this.b != null) {
            ProgressDialogFragment progressDialogFragment = this.b;
            int i10 = this.f25949a;
            Dialog dialog = progressDialogFragment.getDialog();
            if (dialog instanceof ProgressDialog) {
                ((ProgressDialog) dialog).s(i10);
            }
        }
    }
}
