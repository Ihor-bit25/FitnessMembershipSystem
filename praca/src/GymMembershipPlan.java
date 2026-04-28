public class GymMembershipPlan extends MembershipPlan implements Freezable {
    // 1. Додаткові поля саме для спортзалу
    private int entriesPerMonth;
    private boolean saunaAccess;

    // 2. Конструктор (викликає "батьківський" конструктор через super)
    public GymMembershipPlan(String planCode, String clientName, int months, double baseMonthlyFee,
                             boolean autoRenew, int entriesPerMonth, boolean saunaAccess) {
        super(planCode, clientName, months, baseMonthlyFee, autoRenew);
        this.entriesPerMonth = entriesPerMonth;
        this.saunaAccess = saunaAccess;
    }

    // 3. Реалізація назви типу плану
    @Override
    public String getPlanType() {
        return "Gym Membership";
    }

    // 4. Логіка розрахунку ціни (згідно з твоїм скріншотом №4)
    @Override
    public double calculateMonthlyNetPrice() {
        double price = baseMonthlyFee;
        price += entriesPerMonth * 4; // додаємо за кожне відвідування
        if (saunaAccess) {
            price += 25; // доплата за сауну
        }
        if (isAutoRenew()) {
            price -= 10; // знижка за автопродовження
        }
        return price;
    }

    // 5. Реалізація інтерфейсу Freezable
    @Override
    public boolean canFreeze() {
        // План можна заморозити, якщо він на 3 місяці або більше
        return getMonths() >= 3;
    }
}