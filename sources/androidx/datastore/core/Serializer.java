package androidx.datastore.core;

import We.s;
import af.InterfaceC1188e;
import androidx.exifinterface.media.ExifInterface;
import java.io.InputStream;
import java.io.OutputStream;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u0018\u0010\u0005\u001a\u00028\u00002\u0006\u0010\u0004\u001a\u00020\u0003H¦@¢\u0006\u0004\b\u0005\u0010\u0006J \u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00028\u00002\u0006\u0010\t\u001a\u00020\bH¦@¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000f\u001a\u00028\u00008&X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0010À\u0006\u0001"}, d2 = {"Landroidx/datastore/core/Serializer;", ExifInterface.GPS_DIRECTION_TRUE, "", "Ljava/io/InputStream;", "input", "readFrom", "(Ljava/io/InputStream;Laf/e;)Ljava/lang/Object;", "t", "Ljava/io/OutputStream;", "output", "LWe/s;", "writeTo", "(Ljava/lang/Object;Ljava/io/OutputStream;Laf/e;)Ljava/lang/Object;", "getDefaultValue", "()Ljava/lang/Object;", "defaultValue", "datastore-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface Serializer<T> {
    T getDefaultValue();

    Object readFrom(InputStream inputStream, InterfaceC1188e<? super T> interfaceC1188e);

    Object writeTo(T t10, OutputStream outputStream, InterfaceC1188e<? super s> interfaceC1188e);
}
