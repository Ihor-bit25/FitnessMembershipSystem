import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        // Создаем список всех абонементов (полиморфизм в действии!)
        ArrayList<MembershipPlan> plans = new ArrayList<>();

        // 1. Добавляем абонемент в спортзал
        plans.add(new GymMembershipPlan("G001", "Ivan Ivanov", 12, 100.0, true, 20, true));

        // 2. Добавляем персональные тренировки
        plans.add(new PersonalTrainingPlan("P001", "Maria Smith", 3, 200.0, false, 10, 2, true));

        // 3. Добавляем онлайн-коучинг
        plans.add(new OnlineCoachingPlan("O001", "Alex Peterson", 6, 150.0, true, 4, true, true));

        // 4. Добавляем корпоративный план
        plans.add(new CorporateWellnessPlan("C001", "TechCorp", 24, 500.0, true, 25, 2, true));

        // Проходим циклом по всем планам и выводим информацию
        System.out.println("=== FITNESS CLUB MEMBERSHIP SYSTEM ===");
        for (MembershipPlan plan : plans) {
            plan.printSummary();

            // Проверяем дополнительные возможности через интерфейсы
            if (plan instanceof Freezable) {
                System.out.println("Can freeze: " + ((Freezable) plan).canFreeze());
            }
            if (plan instanceof RemoteAccess) {
                System.out.println("Has Online Access: " + ((RemoteAccess) plan).hasOnlineAccess());
            }
            System.out.println();
        }
    }
}