public class Main4{
    public static void main(String[]args) {
        int year=2024,month=2,days;
        if (year>0 && month>=1 && month<=12){
            if (month==2)
                days=(year%400==0 || (year%4==0 && year%100!=0))?29:28;
            else if (month==4 || month== 6 || month==9 || month==11)
                days=30;
            else
                days=31;

            System.out.println(days);
        } else {
            System.out.println("Invalid");
        }
    }
}