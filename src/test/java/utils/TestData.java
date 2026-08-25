package utils;

public final class TestData {
    private TestData() {}
    public static String username() { return Config.get("username"); }
    public static String password() { return Config.get("password"); }
    public static String upi() { return Config.get("upiId"); }
    public static String card() { return Config.get("cardNumber"); }
    public static String expiry() { return Config.get("cardExpiry"); }
    public static String cvv() { return Config.get("cardCvv"); }
    public static String bank() { return Config.get("netBankingBank"); }
}
