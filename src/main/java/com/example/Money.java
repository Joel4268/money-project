public class Money implements IMoney {
    private int amount;
    private String currency;

    public Money(int amount, String currency) {
        this.amount = amount;
        this.currency = currency;
    }

    public int getAmount() {
        return amount;
    }

    public String getCurrency() {
        return currency;
    }

    @Override
    public IMoney add(IMoney money) {
        return money.addMoney(this);
    }

    @Override
    public IMoney addMoney(Money money) {
        if (!currency.equals(money.currency)) {
            return new MoneyBag(this, money);
        }
        return new Money(amount + money.amount, currency);
    }

    @Override
    public IMoney addMoneyBag(MoneyBag moneyBag) {
        return moneyBag.addMoney(this);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Money money = (Money) obj;
        return amount == money.amount && currency.equals(money.currency);
    }

    @Override
    public String toString() {
        return amount + " " + currency;
    }
}