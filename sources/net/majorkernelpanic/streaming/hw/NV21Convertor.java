package net.majorkernelpanic.streaming.hw;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes7.dex */
public class NV21Convertor {
    private byte[] mBuffer;
    private int mHeight;
    private boolean mPanesReversed = false;
    private boolean mPlanar;
    private int mSize;
    private int mSliceHeight;
    private int mStride;
    private int mWidth;
    private int mYPadding;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void convert(byte[] bArr, ByteBuffer byteBuffer) {
        byteBuffer.put(convert(bArr), 0, byteBuffer.capacity() < bArr.length ? byteBuffer.capacity() : bArr.length);
    }

    public int getBufferSize() {
        return (this.mSize * 3) / 2;
    }

    public boolean getPlanar() {
        return this.mPlanar;
    }

    public int getSliceHeight() {
        return this.mSliceHeight;
    }

    public int getStride() {
        return this.mStride;
    }

    public boolean getUVPanesReversed() {
        return this.mPanesReversed;
    }

    public int getYPadding() {
        return this.mYPadding;
    }

    public void setColorPanesReversed(boolean z4) {
        this.mPanesReversed = z4;
    }

    public void setEncoderColorFormat(int i10) {
        if (i10 != 39 && i10 != 2130706688) {
            switch (i10) {
                case 19:
                case 20:
                    setPlanar(true);
                    break;
            }
        }
        setPlanar(false);
    }

    public void setPlanar(boolean z4) {
        this.mPlanar = z4;
    }

    public void setSize(int i10, int i11) {
        this.mHeight = i11;
        this.mWidth = i10;
        this.mSliceHeight = i11;
        this.mStride = i10;
        this.mSize = i10 * i11;
    }

    public void setSliceHeight(int i10) {
        this.mSliceHeight = i10;
    }

    public void setStride(int i10) {
        this.mStride = i10;
    }

    public void setYPadding(int i10) {
        this.mYPadding = i10;
    }

    public byte[] convert(byte[] bArr) {
        byte[] bArr2 = this.mBuffer;
        if (bArr2 == null || bArr2.length != (((this.mSliceHeight * 3) * this.mStride) / 2) + this.mYPadding) {
            this.mBuffer = new byte[(((this.mSliceHeight * 3) * this.mStride) / 2) + this.mYPadding];
        }
        if (!this.mPlanar) {
            if (this.mSliceHeight == this.mHeight && this.mStride == this.mWidth) {
                if (!this.mPanesReversed) {
                    int i10 = this.mSize;
                    while (true) {
                        int i11 = this.mSize;
                        if (i10 >= (i11 / 2) + i11) {
                            break;
                        }
                        byte[] bArr3 = this.mBuffer;
                        int i12 = i10 + 1;
                        bArr3[0] = bArr[i12];
                        bArr[i12] = bArr[i10];
                        bArr[i10] = bArr3[0];
                        i10 += 2;
                    }
                }
                if (this.mYPadding <= 0) {
                    return bArr;
                }
                System.arraycopy(bArr, 0, this.mBuffer, 0, this.mSize);
                int i13 = this.mSize;
                System.arraycopy(bArr, i13, this.mBuffer, this.mYPadding + i13, i13 / 2);
                return this.mBuffer;
            }
        } else if (this.mSliceHeight == this.mHeight && this.mStride == this.mWidth) {
            if (!this.mPanesReversed) {
                int i14 = 0;
                while (true) {
                    int i15 = this.mSize;
                    if (i14 >= i15 / 4) {
                        break;
                    }
                    byte[] bArr4 = this.mBuffer;
                    int i16 = i14 * 2;
                    bArr4[i14] = bArr[i15 + i16 + 1];
                    bArr4[(i15 / 4) + i14] = bArr[i15 + i16];
                    i14++;
                }
            } else {
                int i17 = 0;
                while (true) {
                    int i18 = this.mSize;
                    if (i17 >= i18 / 4) {
                        break;
                    }
                    byte[] bArr5 = this.mBuffer;
                    int i19 = i17 * 2;
                    bArr5[i17] = bArr[i18 + i19];
                    bArr5[(i18 / 4) + i17] = bArr[i18 + i19 + 1];
                    i17++;
                }
            }
            if (this.mYPadding == 0) {
                byte[] bArr6 = this.mBuffer;
                int i20 = this.mSize;
                System.arraycopy(bArr6, 0, bArr, i20, i20 / 2);
                return bArr;
            }
            System.arraycopy(bArr, 0, this.mBuffer, 0, this.mSize);
            byte[] bArr7 = this.mBuffer;
            int i21 = this.mSize;
            System.arraycopy(bArr7, 0, bArr7, this.mYPadding + i21, i21 / 2);
            return this.mBuffer;
        }
        return bArr;
    }
}
