package com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.filter;


public enum FilterTypes {
    NONE(0),
    JITTER(1),
    JITTER_2(2),
    LINES(3),
    LINE_WAVES(4),
    VHS(5),
    VHS_2(6),
    SOUL(7),
    HBEAT(8),
    HBEAT_2(9),
    CURVES(10),
    CURVES_2(11),
    WHITES(12),
    WHITES_2(13),
    SHAKE(14),
    SHAKE_2(15),
    OLD_CINEMA(16),
    OLD_CINEMA_2(17),
    LEAK(18),
    LEAK_2(19),
    NEWONE(20),
    NEWTWO(21),
    NEWTHREE(22),
    NEWFOUR(23),
    NEWFIVE(24),
    NEWSIX(25),
    NEWSEVEN(26);
    
    private final int type;

    FilterTypes(int i) {
        this.type = i;
    }

    public int getType() {
        return this.type;
    }
}
