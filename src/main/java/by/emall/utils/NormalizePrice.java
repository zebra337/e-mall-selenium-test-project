package by.emall.utils;

public class NormalizePrice {

    public Double parsePrice(String priceText) {
        return Double.parseDouble(
                priceText.replace("ƃ", "")
                        .replace("\u00A0", "")
                        .replace(" ", "")
                        .replace(',', '.')
                        .trim()
        );
    }
}
