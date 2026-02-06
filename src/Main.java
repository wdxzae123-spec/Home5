void main() {
    {
        System.out.println("Задача 1");
        int clientOs = 1;
        switch (clientOs) {
            case 1:
                System.out.println("Установите версию приложения для Android по ссылке");
                break;
            case 0:
                System.out.println("Установите версию приложения для iOS по ссылке");
                break;
            default:
                System.out.println("Устройство не определенно");
        }
    }
    {
        System.out.println("Задача 2");
        int clientOs = 1;
        int clientDeviceYear = 2014;
        if (clientOs == 0 && clientDeviceYear < 2015) {
            System.out.println("Установите облегченную версию приложения для iOS по ссылке");
        } else if (clientOs == 1 && clientDeviceYear < 2015) {
            System.out.println("Установите облегченную версию приложения для Android по ссылке");
        } else if (clientOs == 0 && clientDeviceYear >= 2015) {
            System.out.println("Установите версию приложения для iOS по ссылке");
        } else if (clientOs == 1 && clientDeviceYear >= 2015) {
            System.out.println("Установите версию приложения для Android по ссылке");
        }

    }
    {
        System.out.println("Задача 3");
        int year = 1534;
        if (year <= 1584) {
            System.out.println("Високосные года введены в 1584 году, напишите другое значение");
        }
        boolean checkYear = (year % 400 == 0) || (year % 4 == 0 && year % 100 != 0);
        if (checkYear) {
            System.out.println(year + " является високосным");
        } else {
            System.out.println(year + " не является високосным");
        }

    }
    {
        System.out.println("Задача 4");
        int deliveryDistance = 19;
        int day = 0;
        if (deliveryDistance < 20) {
            System.out.println("Карта прибудет в течении " + (day + 1) + " дня");
        } else if (deliveryDistance >= 20 && deliveryDistance < 60) {
            System.out.println("Карта прибудет в течении " + (day + 2) + " дней");
        } else if (deliveryDistance >= 60 && deliveryDistance <= 100) {
            System.out.println("Карта прибудет в течении " + (day + 3) + " дней");
        } else if (deliveryDistance > 100) {
            System.out.println("Доставки нет");
        }
    }
    {
        System.out.println("Задача 5");
        int monthNumber = 15;
        switch (monthNumber) {
            case 12:
            case 1:
            case 2:
                System.out.println(monthNumber + " месяц Зимы");
                break;
            case 3:
            case 4:
            case 5:
                System.out.println(monthNumber + " месяц Весны");
                break;
            case 6:
            case 7:
            case 8:
                System.out.println(monthNumber + " месяц Лета");
                break;
            case 9:
            case 10:
            case 11:
                System.out.println(monthNumber + " месяц Осени");
                break;
            default:
                System.out.println("Такого месяца не существует");
        }
    }
}
