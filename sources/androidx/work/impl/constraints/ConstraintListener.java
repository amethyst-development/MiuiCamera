package androidx.work.impl.constraints;

import androidx.annotation.MainThread;
import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00028\u0000H'¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/work/impl/constraints/ConstraintListener;", ExifInterface.GPS_DIRECTION_TRUE, "", "newValue", "LWe/s;", "onConstraintChanged", "(Ljava/lang/Object;)V", "work-runtime_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface ConstraintListener<T> {
    @MainThread
    void onConstraintChanged(T newValue);
}
