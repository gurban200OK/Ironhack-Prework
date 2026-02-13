class Main{
    public static void main(String[] args){
    int[] arr={3,123,41,435,124124,2};
    int result=maximum(arr);
    System.out.println(result);

    int num=2;
    int otherResult=printNumberInWord(num);
    System.out.println(otherResult);

   int evenoddnum=checkOddEven(6);
   System.out.println("Result: "+evenoddnum);

   Integer[] numbers={14,26,33,27};
   double avgResult=average(numbers);
   System.out.println("Average of the numbers in array: "+avgResult);
    }
//    1.Write a method maximum that returns the largest integer in the list. You can assume that the list has at least one element.
    public static int maximum(int[] numList){
        int max=numList[0];
        for(int i=0;i<numList.length;i++){
            if(numList[i]>max){
                max=numList[i];
            }
        }
        return max;
    }
//    2.Write a program called printNumberInWord that prints "ONE", "TWO", ..., "NINE", or "OTHER" if the int variable number is 1, 2, ..., 9, or another value, respectively.
    public static int printNumberInWord(int num) {
        if(num==1){
            System.out.println("One");
        } else if (num==2) {
            System.out.println("Two");
        }
        else if (num==3) {
            System.out.println("Three");
        }
        else if (num==4) {
            System.out.println("Four");
        }
        else if (num==5) {
            System.out.println("Five");
        }
        else if (num==6) {
            System.out.println("Six");
        }
        else if (num==7) {
            System.out.println("Seven");
        }
        else if (num==8) {
            System.out.println("Eight");
        }
        else if (num==9) {
            System.out.println("Nine");
        }
        else {
            System.out.println("Other");
        }
        return num;
    }
//    3.Write a method called checkOddEven that prints "Odd Number" if the int variable number is odd, or "Even Number" otherwise.
    public static int checkOddEven (int num) {
        if (num % 2 == 0) {
            System.out.println("Even");
            return 0;
        } else {
            System.out.println("Odd");
            return 1;
        }
    }
//    4.Write a method average that returns the average of the integers in the list. You can assume that the list has at least one element.
    public static double average(Integer[] numList) {
        double sum=0;
        for(int i=0;i<numList.length;i++){
            sum+=numList[i];
        }
        return sum/numList.length;
    }
}
