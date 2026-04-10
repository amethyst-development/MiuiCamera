package androidx.transition;

import A3.H2;
import android.annotation.SuppressLint;
import android.view.View;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class TransitionValues {

    @SuppressLint({"UnknownNullness"})
    public View view;
    public final Map<String, Object> values = new HashMap();
    final ArrayList<Transition> mTargetedTransitions = new ArrayList<>();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Deprecated
    public TransitionValues() {
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof TransitionValues)) {
            return false;
        }
        TransitionValues transitionValues = (TransitionValues) obj;
        return this.view == transitionValues.view && this.values.equals(transitionValues.values);
    }

    public int hashCode() {
        return this.values.hashCode() + (this.view.hashCode() * 31);
    }

    @NonNull
    public String toString() {
        StringBuilder sbI = H2.i("TransitionValues@" + Integer.toHexString(hashCode()) + ":\n", "    view = ");
        sbI.append(this.view);
        sbI.append("\n");
        String strG = androidx.concurrent.futures.a.g(sbI.toString(), "    values:");
        for (String str : this.values.keySet()) {
            strG = strG + "    " + str + ": " + this.values.get(str) + "\n";
        }
        return strG;
    }

    public TransitionValues(@NonNull View view) {
        this.view = view;
    }
}
