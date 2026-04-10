package androidx.datastore.core;

import Hg.InterfaceC0882e;
import We.s;
import af.InterfaceC1188e;
import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import lf.l;
import lf.p;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J4\u0010\u0006\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00022\u001c\u0010\u0005\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0003H¦@¢\u0006\u0004\b\u0006\u0010\u0007J:\u0010\n\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00022\"\u0010\u0005\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\bH¦@¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fH¦@¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\fH¦@¢\u0006\u0004\b\u000f\u0010\u000eR\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0015À\u0006\u0001"}, d2 = {"Landroidx/datastore/core/InterProcessCoordinator;", "", ExifInterface.GPS_DIRECTION_TRUE, "Lkotlin/Function1;", "Laf/e;", "block", "lock", "(Llf/l;Laf/e;)Ljava/lang/Object;", "Lkotlin/Function2;", "", "tryLock", "(Llf/p;Laf/e;)Ljava/lang/Object;", "", "getVersion", "(Laf/e;)Ljava/lang/Object;", "incrementAndGetVersion", "LHg/e;", "LWe/s;", "getUpdateNotifications", "()LHg/e;", "updateNotifications", "datastore-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface InterProcessCoordinator {
    InterfaceC0882e<s> getUpdateNotifications();

    Object getVersion(InterfaceC1188e<? super Integer> interfaceC1188e);

    Object incrementAndGetVersion(InterfaceC1188e<? super Integer> interfaceC1188e);

    <T> Object lock(l<? super InterfaceC1188e<? super T>, ? extends Object> lVar, InterfaceC1188e<? super T> interfaceC1188e);

    <T> Object tryLock(p<? super Boolean, ? super InterfaceC1188e<? super T>, ? extends Object> pVar, InterfaceC1188e<? super T> interfaceC1188e);
}
