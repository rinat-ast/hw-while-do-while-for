//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("Задача № 1");
        int firstFriday = 4;
        for (int day = 1; day <= 31; day++) {
            if (firstFriday - day == 0) {
                System.out.println("Сегодня пятница, " + day + "-е число. Необходимо подготовить отчет»");
                firstFriday = firstFriday + 7;
            } else {
                //этот вывод для проверки итераций!!!
                System.out.println("День " + day);
            }
        }
        System.out.println("Задача № 2");
        int distance = 42_195;
        int message = 1;
        for (int i = 0; i < distance; i++) {
            if (i % 500 == 0) {
                System.out.println("Сообщение № " + message);
                System.out.println("Держитесь! Осталось " + (distance - i) + " метров");
                message++;
            }
        }
        System.out.println("Задача № 2 do_while");
        int start = 0;
        int count_mess = 1;
        do {
            start++;
            if (start % 500 == 0) {
                System.out.println("Сообщение № " + count_mess);
                System.out.println("Держитесь! Осталось " + (distance - start) + " метров");
                count_mess++;
            }

        }
        while (start < distance);
        System.out.println("Задача № 3");
        int pay = 1100;
        int payDay = 0;
        while (pay > 0) {
            payDay++;
            if (payDay % 5 == 0) {
                //System.out.println("Бесплатный день парковки");
                continue;
            } else {
                pay = pay - 100;
            }
        }
        System.out.println("Вы можете оставить свой автомобиль на " + payDay + " дней.");
        System.out.println("Задача № 3 версия for");
        int money = 1100;
        int dayPay = 0;
        for (; money > 0; ) {
            dayPay++;
            if (dayPay % 5 == 0) {
                //System.out.println("Бесплатный день");
                continue;
            } else {
                //System.out.println("day " + dayPay + ". money = " + money);
                money = money - 100;
            }
        }
        System.out.println("Вы можете оставить свой автомобиль на " + dayPay + " дней.");
        System.out.println("Задача № 4");
        int month = 0;
        int total = 0;
        while (true){
            month ++;
            total = total + 15000;
            if (month % 6 == 0){
                total = total + (total/100*7);
            }
            if (total >= 12_000_000){
                System.out.println("Месяц " + month + ". На вашем счету: " + total + "р");
                break;
            }
        }
        System.out.println("-----------------------------------------");
        System.out.println("Задача № 5");
        int it = 1;
        int charge = 20;
        int minutes = 0;
        int overheat = 0;
        while (charge < 100 && overheat <= 3){
            if (overheat == 3) {
                System.out.println("Зарядка прекращена. Текущий заряд: " + charge + "%");
                break;
            }
            System.out.println("Итерация " + it);
            minutes = minutes + 1;
            charge = charge + 2;
            System.out.println("Время - " + minutes + "м");
            System.out.println("Заряд - " + charge + "%");
            it++;
            if (minutes % 10 == 0){
                overheat++;
                minutes = minutes + 2;
                System.out.println("=============перегрев===========> " + overheat);
                continue;
            }

        }System.out.println("Время зарядки составило " + minutes + " минут.");
        System.out.println("-------------------------------------------------");
        System.out.println("Задача №5 второй вариант");
        int iter = 0;
        int chargeBat = 20;
        int min = 0;
        int workTime = 0;
        int overHeat = 0;
        while (chargeBat < 100 && overHeat <= 3){
            if (overHeat == 3){
                System.out.println("Зарядка прекращена. Текущий заряд: " + chargeBat + "%");
                break;
            }
            iter++;
            System.out.println("Итерация № " + iter);
            min++;
            System.out.println("Минута - " + min);
            workTime++;
            System.out.println("Заряжается уже - " + workTime);
            chargeBat = chargeBat + 2;
            System.out.println("Зарядилось на = " + chargeBat + "%");
            if(workTime == 10){
                overHeat ++;
                System.out.println("------------Перегрев------------ " + overHeat);
                workTime = 0;
                min = min + 2;
                continue;
            }
        }System.out.println("Время зарядки составило " + min + " минут.");
    }
}