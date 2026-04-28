public abstract class MembershipPlan implements Billable {
    // 1. Поля класу (наші змінні)
    private String planCode;
    private String clientName;
    private int months;
    protected double baseMonthlyFee;
    private boolean autoRenew;

    // 2. Конструктор (щоб створювати об'єкти з даними)
    public MembershipPlan(String planCode, String clientName, int months, double baseMonthlyFee, boolean autoRenew) {
        this.planCode = planCode;
        this.clientName = clientName;
        this.months = months;
        this.baseMonthlyFee = baseMonthlyFee;
        this.autoRenew = autoRenew;
    }

    // 3. Геттери (щоб ми могли прочитати дані з інших класів)
    public String getPlanCode() { return planCode; }
    public String getClientName() { return clientName; }
    public int getMonths() { return months; }
    public double getBaseMonthlyFee() { return baseMonthlyFee; }
    public boolean isAutoRenew() { return autoRenew; }

    // 4. Абстрактний метод (кожен тип плану сам скаже свою назву)
    public abstract String getPlanType();

    // 5. Метод для ціни з податком (23% ПДВ)
    // Реалізація інтерфейсу Billable
    @Override
    public double calculateMonthlyGrossPrice() {
        return calculateMonthlyNetPrice() * 1.23;
    }

    // 6. Загальна сума нетто за весь термін абонемента
    public double calculateTotalNetPrice() {
        return calculateMonthlyNetPrice() * months;
    }

    // 7. Метод для виведення звіту (final - щоб ніхто не міг його змінити)
    public final void printSummary() {
        System.out.println("------------------------------------");
        System.out.println("Plan: " + getPlanType() + " [" + planCode + "]");
        System.out.println("Client: " + clientName);
        System.out.println("Monthly Net: " + String.format("%.2f", calculateMonthlyNetPrice()));
        System.out.println("Monthly Gross: " + String.format("%.2f", calculateMonthlyGrossPrice()));
        System.out.println("Total Net: " + String.format("%.2f", calculateTotalNetPrice()));
        System.out.println("------------------------------------");
    }

    // 8. Перевизначення toString для текстового опису об'єкта
    @Override
    public String toString() {
        return "PlanCode: " + planCode + ", Client: " + clientName + ", Type: " + getPlanType();
    }
}