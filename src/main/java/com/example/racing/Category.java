package com.example.racing;

/** レースのカテゴリー */
public enum Category {
    F1("F1"),
    WEC("WEC"),
    MOTOGP("MotoGP"),
    FORMULA_E("Formula E"),
    SUPER_GT("SUPER GT"),
    SUPER_FORMULA("SUPER FORMULA"),
    WRC("WRC");

    private final String label;

    Category(String label) {
        this.label = label;
    }

    /** 画面に表示する名前 */
    public String getLabel() {
        return label;
    }
}
