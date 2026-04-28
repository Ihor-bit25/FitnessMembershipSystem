public class CorporateWellnessPlan extends MembershipPlan implements RemoteAccess, Freezable {
    // 1. Поля для корпоративного плану
    private int employeeCount;
    private int workshopsPerMonth;
    private boolean onlineDashboard;

    // 2. Конструктор
    public CorporateWellnessPlan(String planCode, String clientName, int months, double baseMonthlyFee,
                                 boolean autoRenew, int employeeCount, int workshopsPerMonth, boolean onlineDashboard) {
        super(planCode, clientName, months, baseMonthlyFee, autoRenew);
        this.employeeCount = employeeCount;
        this.workshopsPerMonth = workshopsPerMonth;
        this.onlineDashboard = onlineDashboard;
    }

    // 3. Назва типу
    @Override
    public String getPlanType() {
        return "Corporate Wellness";
    }

    // 4. Логіка розрахунку ціни (згідно зі скріншотом №5, пункт 4)
    @Override
    public double calculateMonthlyNetPrice() {
        double price = baseMonthlyFee;

        // Доплата за кожного працівника та майстер-класи
        price += employeeCount * 18;
        price += workshopsPerMonth * 220;

        // Знижка 12%, якщо працівників 20 або більше
        if (employeeCount >= 20) {
            price *= 0.88;
        }

        // Доплата за онлайн-панель
        if (onlineDashboard) {
            price += 80;
        }

        return price;
    }

    // 5. Реалізація RemoteAccess
    @Override
    public boolean hasOnlineAccess() {
        return onlineDashboard; // доступ є тільки якщо активована панель
    }

    // 6. Реалізація Freezable
    @Override
    public boolean canFreeze() {
        // Можна заморозити, якщо план >= 6 місяців ТА немає майстер-класів
        return getMonths() >= 6 && workshopsPerMonth == 0;
    }
}
