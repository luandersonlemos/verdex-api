package com.luandersonlemos.verdex.domain.enums;

public enum TransactionCategory {
    RENDA("renda", "Renda"),
    ALIMENTACAO("alimentacao", "Alimentação"),
    TRANSPORTE("transporte", "Transporte"),
    TRANSFERENCIA("transferencia", "Transferência"),
    LAZER("lazer", "Lazer"),
    SAUDE("saude", "Saúde"),
    INVESTIMENTO("investimento", "Investimento");

    private final String slug;
    private final String label;

    TransactionCategory(String slug, String label) {
        this.slug = slug;
        this.label = label;
    }

    public String getSlug() {
        return slug;
    }

    public String getLabel() {
        return label;
    }

    public static TransactionCategory fromSlug(String slug) {
        for (TransactionCategory category : values()) {
            if (category.slug.equalsIgnoreCase(slug)) {
                return category;
            }
        }
        throw new IllegalArgumentException("Categoria inválida: " + slug);
    }
}
