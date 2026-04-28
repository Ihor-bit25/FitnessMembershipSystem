public class PersonalTrainingPlan extends MembershipPlan {
    // 1. Специфічні поля для тренувань з тренером
    private int sessionsPerMonth;
    private int trainerLevel; // від 1 до 3
    private boolean dietConsultationIncluded;

    // 2. Конструктор
    public PersonalTrainingPlan(String planCode, String clientName, int months, double baseMonthlyFee,
                                boolean autoRenew, int sessionsPerMonth, int trainerLevel, boolean dietConsultationIncluded) {
        super(planCode, clientName, months, baseMonthlyFee, autoRenew);
        this.sessionsPerMonth = sessionsPerMonth;
        this.trainerLevel = trainerLevel;
        this.dietConsultationIncluded = dietConsultationIncluded;
    }

    // 3. Назва типу
    @Override
    public String getPlanType() {
        return "Personal Training";
    }

    // 4. Логіка розрахунку ціни (згідно з твоїм скріншотом №4, пункт 2)
    @Override
    public double calculateMonthlyNetPrice() {
        double price = baseMonthlyFee;

        // Додаємо за кожне тренування (70 zł за одне)
        price += sessionsPerMonth * 70;

        // Доплата за рівень тренера
        if (trainerLevel == 2) {
            price += 90;
        } else if (trainerLevel == 3) {
            price += 180;
        }

        // Доплата за дієтолога
        if (dietConsultationIncluded) {
            price += 50;
        }

        // Знижка за автопродовження
        if (isAutoRenew()) {
            price -= 15;
        }

        return price;
    }
}
