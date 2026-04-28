public class OnlineCoachingPlan extends MembershipPlan implements RemoteAccess {
    // 1. Поля для онлайн-плану
    private int videoConsultations;
    private boolean mealPlanIncluded;
    private boolean recordedLibraryAccess;

    // 2. Конструктор
    public OnlineCoachingPlan(String planCode, String clientName, int months, double baseMonthlyFee,
                              boolean autoRenew, int videoConsultations, boolean mealPlanIncluded, boolean recordedLibraryAccess) {
        super(planCode, clientName, months, baseMonthlyFee, autoRenew);
        this.videoConsultations = videoConsultations;
        this.mealPlanIncluded = mealPlanIncluded;
        this.recordedLibraryAccess = recordedLibraryAccess;
    }

    // 3. Назва типу
    @Override
    public String getPlanType() {
        return "Online Coaching";
    }

    // 4. Логіка розрахунку ціни (згідно зі скріншотом №5, пункт 3)
    @Override
    public double calculateMonthlyNetPrice() {
        double price = baseMonthlyFee;

        // Доплата за відеозустрічі (45 zł за одну)
        price += videoConsultations * 45;

        // Доплата за план харчування
        if (mealPlanIncluded) {
            price += 60;
        }

        // Доплата за доступ до бібліотеки
        if (recordedLibraryAccess) {
            price += 20;
        }

        // Знижка за автопродовження
        if (isAutoRenew()) {
            price -= 12;
        }

        return price;
    }

    // 5. Реалізація інтерфейсу RemoteAccess
    @Override
    public boolean hasOnlineAccess() {
        // Онлайн-план завжди має онлайн-доступ
        return true;
    }
}
