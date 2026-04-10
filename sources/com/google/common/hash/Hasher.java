package com.google.common.hash;

import com.google.common.annotations.Beta;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes3.dex */
@CanIgnoreReturnValue
@Beta
@ElementTypesAreNonnullByDefault
public interface Hasher extends PrimitiveSink {
    HashCode hash();

    @Deprecated
    int hashCode();

    /* JADX DEBUG: Method merged with bridge method: putBoolean(Z)Lcom/google/common/hash/PrimitiveSink; */
    @Override // com.google.common.hash.PrimitiveSink
    Hasher putBoolean(boolean z4);

    /* JADX DEBUG: Method merged with bridge method: putByte(B)Lcom/google/common/hash/PrimitiveSink; */
    @Override // com.google.common.hash.PrimitiveSink
    Hasher putByte(byte b);

    /* JADX DEBUG: Method merged with bridge method: putBytes(Ljava/nio/ByteBuffer;)Lcom/google/common/hash/PrimitiveSink; */
    @Override // com.google.common.hash.PrimitiveSink
    Hasher putBytes(ByteBuffer byteBuffer);

    /* JADX DEBUG: Method merged with bridge method: putBytes([B)Lcom/google/common/hash/PrimitiveSink; */
    @Override // com.google.common.hash.PrimitiveSink
    Hasher putBytes(byte[] bArr);

    /* JADX DEBUG: Method merged with bridge method: putBytes([BII)Lcom/google/common/hash/PrimitiveSink; */
    @Override // com.google.common.hash.PrimitiveSink
    Hasher putBytes(byte[] bArr, int i10, int i11);

    /* JADX DEBUG: Method merged with bridge method: putChar(C)Lcom/google/common/hash/PrimitiveSink; */
    @Override // com.google.common.hash.PrimitiveSink
    Hasher putChar(char c6);

    /* JADX DEBUG: Method merged with bridge method: putDouble(D)Lcom/google/common/hash/PrimitiveSink; */
    @Override // com.google.common.hash.PrimitiveSink
    Hasher putDouble(double d);

    /* JADX DEBUG: Method merged with bridge method: putFloat(F)Lcom/google/common/hash/PrimitiveSink; */
    @Override // com.google.common.hash.PrimitiveSink
    Hasher putFloat(float f10);

    /* JADX DEBUG: Method merged with bridge method: putInt(I)Lcom/google/common/hash/PrimitiveSink; */
    @Override // com.google.common.hash.PrimitiveSink
    Hasher putInt(int i10);

    /* JADX DEBUG: Method merged with bridge method: putLong(J)Lcom/google/common/hash/PrimitiveSink; */
    @Override // com.google.common.hash.PrimitiveSink
    Hasher putLong(long j10);

    <T> Hasher putObject(@ParametricNullness T t10, Funnel<? super T> funnel);

    /* JADX DEBUG: Method merged with bridge method: putShort(S)Lcom/google/common/hash/PrimitiveSink; */
    @Override // com.google.common.hash.PrimitiveSink
    Hasher putShort(short s9);

    /* JADX DEBUG: Method merged with bridge method: putString(Ljava/lang/CharSequence;Ljava/nio/charset/Charset;)Lcom/google/common/hash/PrimitiveSink; */
    @Override // com.google.common.hash.PrimitiveSink
    Hasher putString(CharSequence charSequence, Charset charset);

    /* JADX DEBUG: Method merged with bridge method: putUnencodedChars(Ljava/lang/CharSequence;)Lcom/google/common/hash/PrimitiveSink; */
    @Override // com.google.common.hash.PrimitiveSink
    Hasher putUnencodedChars(CharSequence charSequence);
}
