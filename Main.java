//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        // задание 1

        String firstName = "ivan";
        String middleName = "Ivanovich";
        String lastName = "Ivanov";

        String fullName = lastName + firstName + middleName;
        System.out.printf("ФИО сотрудника - " + fullName);

        //задание 2

        System.out.printf(" данные ФИО сотрудника для зополнения отчета - " + fullName.toUpperCase());

        //задание 3

        String fullname1 = "Иванов Семён Семёнович";
        System.out.printf("Данные ФИО сотрудника - " + fullname1.replace('ё', 'e'));
        System.out.printf("end");
        }
    }
