package org.apache.poi.hslf.record;

/* JADX INFO: loaded from: classes7.dex */
public enum TextAutoNumberSchemeEnum {
    ANM_AlphaLcPeriod(0),
    ANM_AlphaUcPeriod(1),
    ANM_ArabicParenRight(2),
    ANM_ArabicPeriod(3),
    ANM_RomanLcParenBoth(4),
    ANM_RomanLcParenRight(5),
    ANM_RomanLcPeriod(6),
    ANM_RomanUcPeriod(7),
    ANM_AlphaLcParenBoth(8),
    ANM_AlphaLcParenRight(9),
    ANM_AlphaUcParenBoth(10),
    ANM_AlphaUcParenRight(11),
    ANM_ArabicParenBoth(12),
    ANM_ArabicPlain(13),
    ANM_RomanUcParenBoth(14),
    ANM_RomanUcParenRight(15),
    ANM_ChsPlain(16),
    ANM_ChsPeriod(17),
    ANM_CircleNumDBPlain(18),
    ANM_CircleNumWDBWhitePlain(19),
    ANM_CircleNumWDBBlackPlain(20),
    ANM_ChtPlain(21),
    ANM_ChtPeriod(22),
    ANM_Arabic1Minus(23),
    ANM_Arabic2Minus(24),
    ANM_Hebrew2Minus(25),
    ANM_JpnKorPlain(26),
    ANM_JpnKorPeriod(27),
    ANM_ArabicDbPlain(28),
    ANM_ArabicDbPeriod(29),
    ANM_ThaiAlphaPeriod(30),
    ANM_ThaiAlphaParenRight(31),
    ANM_ThaiAlphaParenBoth(32),
    ANM_ThaiNumPeriod(33),
    ANM_ThaiNumParenRight(34),
    ANM_ThaiNumParenBoth(35),
    ANM_HindiAlphaPeriod(36),
    ANM_HindiNumPeriod(37),
    ANM_JpnChsDBPeriod(38),
    ANM_HindiNumParenRight(39),
    ANM_HindiAlpha1Period(40);

    private final short value;

    /* JADX INFO: renamed from: org.apache.poi.hslf.record.TextAutoNumberSchemeEnum$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$org$apache$poi$hslf$record$TextAutoNumberSchemeEnum;

        static {
            int[] iArr = new int[TextAutoNumberSchemeEnum.values().length];
            $SwitchMap$org$apache$poi$hslf$record$TextAutoNumberSchemeEnum = iArr;
            try {
                iArr[TextAutoNumberSchemeEnum.ANM_AlphaLcPeriod.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$org$apache$poi$hslf$record$TextAutoNumberSchemeEnum[TextAutoNumberSchemeEnum.ANM_AlphaUcPeriod.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$org$apache$poi$hslf$record$TextAutoNumberSchemeEnum[TextAutoNumberSchemeEnum.ANM_ArabicParenRight.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$org$apache$poi$hslf$record$TextAutoNumberSchemeEnum[TextAutoNumberSchemeEnum.ANM_ArabicPeriod.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$org$apache$poi$hslf$record$TextAutoNumberSchemeEnum[TextAutoNumberSchemeEnum.ANM_RomanLcParenBoth.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$org$apache$poi$hslf$record$TextAutoNumberSchemeEnum[TextAutoNumberSchemeEnum.ANM_RomanLcParenRight.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$org$apache$poi$hslf$record$TextAutoNumberSchemeEnum[TextAutoNumberSchemeEnum.ANM_RomanLcPeriod.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$org$apache$poi$hslf$record$TextAutoNumberSchemeEnum[TextAutoNumberSchemeEnum.ANM_RomanUcPeriod.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$org$apache$poi$hslf$record$TextAutoNumberSchemeEnum[TextAutoNumberSchemeEnum.ANM_AlphaLcParenBoth.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$org$apache$poi$hslf$record$TextAutoNumberSchemeEnum[TextAutoNumberSchemeEnum.ANM_AlphaLcParenRight.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$org$apache$poi$hslf$record$TextAutoNumberSchemeEnum[TextAutoNumberSchemeEnum.ANM_AlphaUcParenBoth.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$org$apache$poi$hslf$record$TextAutoNumberSchemeEnum[TextAutoNumberSchemeEnum.ANM_AlphaUcParenRight.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                $SwitchMap$org$apache$poi$hslf$record$TextAutoNumberSchemeEnum[TextAutoNumberSchemeEnum.ANM_ArabicParenBoth.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                $SwitchMap$org$apache$poi$hslf$record$TextAutoNumberSchemeEnum[TextAutoNumberSchemeEnum.ANM_ArabicPlain.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                $SwitchMap$org$apache$poi$hslf$record$TextAutoNumberSchemeEnum[TextAutoNumberSchemeEnum.ANM_RomanUcParenBoth.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                $SwitchMap$org$apache$poi$hslf$record$TextAutoNumberSchemeEnum[TextAutoNumberSchemeEnum.ANM_RomanUcParenRight.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                $SwitchMap$org$apache$poi$hslf$record$TextAutoNumberSchemeEnum[TextAutoNumberSchemeEnum.ANM_ChsPlain.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                $SwitchMap$org$apache$poi$hslf$record$TextAutoNumberSchemeEnum[TextAutoNumberSchemeEnum.ANM_ChsPeriod.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                $SwitchMap$org$apache$poi$hslf$record$TextAutoNumberSchemeEnum[TextAutoNumberSchemeEnum.ANM_CircleNumDBPlain.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                $SwitchMap$org$apache$poi$hslf$record$TextAutoNumberSchemeEnum[TextAutoNumberSchemeEnum.ANM_CircleNumWDBWhitePlain.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                $SwitchMap$org$apache$poi$hslf$record$TextAutoNumberSchemeEnum[TextAutoNumberSchemeEnum.ANM_CircleNumWDBBlackPlain.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                $SwitchMap$org$apache$poi$hslf$record$TextAutoNumberSchemeEnum[TextAutoNumberSchemeEnum.ANM_ChtPlain.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                $SwitchMap$org$apache$poi$hslf$record$TextAutoNumberSchemeEnum[TextAutoNumberSchemeEnum.ANM_ChtPeriod.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                $SwitchMap$org$apache$poi$hslf$record$TextAutoNumberSchemeEnum[TextAutoNumberSchemeEnum.ANM_Arabic1Minus.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                $SwitchMap$org$apache$poi$hslf$record$TextAutoNumberSchemeEnum[TextAutoNumberSchemeEnum.ANM_Arabic2Minus.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                $SwitchMap$org$apache$poi$hslf$record$TextAutoNumberSchemeEnum[TextAutoNumberSchemeEnum.ANM_Hebrew2Minus.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                $SwitchMap$org$apache$poi$hslf$record$TextAutoNumberSchemeEnum[TextAutoNumberSchemeEnum.ANM_JpnKorPlain.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                $SwitchMap$org$apache$poi$hslf$record$TextAutoNumberSchemeEnum[TextAutoNumberSchemeEnum.ANM_JpnKorPeriod.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                $SwitchMap$org$apache$poi$hslf$record$TextAutoNumberSchemeEnum[TextAutoNumberSchemeEnum.ANM_ArabicDbPlain.ordinal()] = 29;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                $SwitchMap$org$apache$poi$hslf$record$TextAutoNumberSchemeEnum[TextAutoNumberSchemeEnum.ANM_ArabicDbPeriod.ordinal()] = 30;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                $SwitchMap$org$apache$poi$hslf$record$TextAutoNumberSchemeEnum[TextAutoNumberSchemeEnum.ANM_ThaiAlphaPeriod.ordinal()] = 31;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                $SwitchMap$org$apache$poi$hslf$record$TextAutoNumberSchemeEnum[TextAutoNumberSchemeEnum.ANM_ThaiAlphaParenRight.ordinal()] = 32;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                $SwitchMap$org$apache$poi$hslf$record$TextAutoNumberSchemeEnum[TextAutoNumberSchemeEnum.ANM_ThaiAlphaParenBoth.ordinal()] = 33;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                $SwitchMap$org$apache$poi$hslf$record$TextAutoNumberSchemeEnum[TextAutoNumberSchemeEnum.ANM_ThaiNumPeriod.ordinal()] = 34;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                $SwitchMap$org$apache$poi$hslf$record$TextAutoNumberSchemeEnum[TextAutoNumberSchemeEnum.ANM_ThaiNumParenRight.ordinal()] = 35;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                $SwitchMap$org$apache$poi$hslf$record$TextAutoNumberSchemeEnum[TextAutoNumberSchemeEnum.ANM_ThaiNumParenBoth.ordinal()] = 36;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                $SwitchMap$org$apache$poi$hslf$record$TextAutoNumberSchemeEnum[TextAutoNumberSchemeEnum.ANM_HindiAlphaPeriod.ordinal()] = 37;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                $SwitchMap$org$apache$poi$hslf$record$TextAutoNumberSchemeEnum[TextAutoNumberSchemeEnum.ANM_HindiNumPeriod.ordinal()] = 38;
            } catch (NoSuchFieldError unused38) {
            }
            try {
                $SwitchMap$org$apache$poi$hslf$record$TextAutoNumberSchemeEnum[TextAutoNumberSchemeEnum.ANM_JpnChsDBPeriod.ordinal()] = 39;
            } catch (NoSuchFieldError unused39) {
            }
            try {
                $SwitchMap$org$apache$poi$hslf$record$TextAutoNumberSchemeEnum[TextAutoNumberSchemeEnum.ANM_HindiNumParenRight.ordinal()] = 40;
            } catch (NoSuchFieldError unused40) {
            }
            try {
                $SwitchMap$org$apache$poi$hslf$record$TextAutoNumberSchemeEnum[TextAutoNumberSchemeEnum.ANM_HindiAlpha1Period.ordinal()] = 41;
            } catch (NoSuchFieldError unused41) {
            }
        }
    }

    TextAutoNumberSchemeEnum(short s9) {
        this.value = s9;
    }

    private short getValue() {
        return this.value;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public String getDescription() {
        return getDescription(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static String getDescription(TextAutoNumberSchemeEnum textAutoNumberSchemeEnum) {
        switch (AnonymousClass1.$SwitchMap$org$apache$poi$hslf$record$TextAutoNumberSchemeEnum[textAutoNumberSchemeEnum.ordinal()]) {
        }
        return "Hindi alphabetic character followed by a period.";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static TextAutoNumberSchemeEnum valueOf(short s9) {
        for (TextAutoNumberSchemeEnum textAutoNumberSchemeEnum : values()) {
            if (s9 == textAutoNumberSchemeEnum.getValue()) {
                return textAutoNumberSchemeEnum;
            }
        }
        return null;
    }
}
