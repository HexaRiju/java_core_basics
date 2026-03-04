import java.util.Scanner;
class Hexadacimal2{
  static int number(String s){
    int i = s.length();
    int j = i;
    int p = 0;
    int val = 0;
    while(p < i){
        char b = s.charAt(p);
        if(b >= '0' && b <= 'F'){
            val = 16*val + ans(b);
        }
        else{
            System.out.print("ERROR");
            break;
        }
        p++;
    }
    return val;
  }
  static int ans(char b){
    // you can use aslo switch case.
    if(b == '0'){
        return 0;
    }
    else if(b == '1'){
        return 1;
    }
    else if(b == '2'){
        return 2;
    }
    else if(b == '3'){
        return 3;
    }
    else if(b == '4'){
        return 4;
    }
    else if(b == '5'){
        return 5;
    }
    else if(b == '6'){
        return 6;
    }
    else if(b == '7'){
        return 7;
    }
    else if(b == '8'){
        return 8;
    }
    else if(b == '9'){
        return 9;
    }
    else if(b == 'A'){
        return 10;
    }
    else if(b == 'B'){
        return 11;
    }
    else if(b == 'C'){
        return 12;
    }
    else if(b == 'D'){
        return 13;
    }
    else if(b == 'E'){
        return 14;
    }
    else{
        return 15;
    }
  }
  public static void main(String[] arr){ 
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        System.out.print(number(s));
    }
}
 