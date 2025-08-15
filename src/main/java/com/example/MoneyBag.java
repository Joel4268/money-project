import java.util.ArrayList;
import java.util.List;

public class MoneyBag implements IMoney {
    private List<Money> monies = new ArrayList<>();

    public MoneyBag(Money m1, Money m2) {
        appendMoney(m1);
        appendMoney(m2);
    }

    public MoneyBag(Money[] bag) {
        for (Money m : bag) {
            appendMoney(m);
        }
    }

    private void appendMoney(Money m) {
        for (Money existing : monies) {
            if (existing.getCurrency().equals(m.getCurrency())) {
                monies.remove(existing);
                monies.add(new Money(existing.getAmount() + m.getAmount(), existing.getCurrency()));
                return;
            }
        }
        monies.add(m);
    }

    @Override
    public IMoney add(IMoney money) {
        return money.addMoneyBag(this);
    }

    @Override
    public IMoney addMoney(Money money) {
        MoneyBag result = new MoneyBag(this.monies.toArray(new Money[0]));
        result.appendMoney(money);
        return result.simplify();
    }

    @Override
    public IMoney addMoneyBag(MoneyBag moneyBag) {
        MoneyBag result = new MoneyBag(this.monies.toArray(new Money[0]));
        for (Money m : moneyBag.monies) {
            result.appendMoney(m);
        }
        return result.simplify();
    }

    public IMoney simplify() {
        if (monies.size() == 1) {
            return monies.get(0);
        }
        return this;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        MoneyBag other = (MoneyBag) obj;
        return monies.containsAll(other.monies) && other.monies.containsAll(monies);
    }

    @Override
    public String toString() {
        return "MoneyBag" + monies;
    }
}