package DSASheet._pattern;
import java.util.*;
public class pattern {

    public static void square(int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    public static void R_triangle(int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    public static void L_triangle(int n) {
        
        for (int i = 0; i < n; i++) {
                for (int k = 0; k < n-1-i; k++) {
                System.out.print(" ");
                    }
                for (int j = 0; j <= i; j++) {
                    System.out.print("*");
                }
                System.out.println();
        }
    }
    public static void R_num_triangle(int n) {
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }

    public static void R_num_triangle_1(int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < i+1; j++) {
                System.out.print(i+1 + " ");
            }
            System.out.println();
        }
    }
    public static void invert_R_triangle(int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n - i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
    public static void invert_R_num_triangle(int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n - i; j++) {
                System.out.print(j+1 + " ");
            }
            System.out.println();
        }
    }
    public static void pyramid(int n) {
        for (int i = 0; i < n; i++) {
            for (int k = 0; k < n-1-i; k++) {
                System.out.print(" ");
            }
            for (int j = 0; j < 2 * i + 1; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
    public static void invert_pyramid(int n) {
        for (int i = 0; i < n; i++) {
            for (int k = 0; k < n-1-i; k++) {
                System.out.print(" ");
            }
            for (int j = 0; j < (2 * n - (2 * i + 1)); j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
    public static void diamond(int n) {
        pyramid(n);
        invert_pyramid(n);
    }
    public static void half_diamond(int n) {
        for (int i = 1; i <= 2 * n -1; i++) {
            int star = (i > n) ? 2 * n - i : i;
            for (int j = 0; j < star; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
        //     int star =0;
        //     int base = (2*n/2) +1;
        // for (int i = 1; i <= 2 * n -1; i++) {
        //     if (i<base) star =i;
        //     else star-=1;
        //     for (int j = 0; j < star; j++) {
        //         System.out.print("*");
        //     }
        //     System.out.println();
        // }
    }

    public static void num_R_triangle(int n) {
        int star;
        for (int i = 0; i < n; i++) {
            star = (i % 2 == 0) ? 1 : 0;
            for (int j = 0; j <= i; j++) {
                System.out.print(star + " ");
                star = 1 - star;
            }
            System.out.println();
        }
        // int star;
        // for (int i = 0; i < n; i++) {
        //     star = (i % 2 == 0) ? 1 : 0;
        //     System.out.print(star + " ");
        //     for (int j = 0; j < i; j++) {
        //         star = 1 - star;
        //         System.out.print(star + " ");
                
        //     }
        //     System.out.println();
    }

    public static void bar_num(int n) {
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++)
                System.out.print(j);
            for (int j = 0; j < 2 * (n - i); j++)
                System.out.print(" ");
            for (int j = i; j >= 1; j--)
                System.out.print(j);
            System.out.println();
        }
    }

    public static void R_row_triangle(int n) {
        int jk = 1;
        for (int i = 1; i <= n; i++) {
            for (int j = 0; j < i; j++) {
                System.out.print(jk + " ");
                jk++;
            }
            System.out.println();
        }
    }

    public static void R_col_triangle(int n) {
        for (int i = 1; i <= n; i++) {
            int jk = i - n;
            for (int j = 0; j < i; j++) {
                jk += n - j;
                System.out.print(jk + " ");
            }
            System.out.println();
        }
    }

    public static void R_alb_triangle(int n) {
        for (int i = 1; i <= n; i++) {
            for (int j = 0; j < i; j++) {
                System.out.print((char)(65 + j) + " ");
            }
            System.out.println();
        }
    }
    /* public static void R_alb_trianglel(int n) {
        for (int i = 0; i < n; i++) {
            for (char j = 'A'; j <='A'+i; j++) {
                System.out.print(( j) + " ");
            }
            System.out.println();
        }
    } */

    public static void R_invert_alb_triangle(int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n - i; j++) {
                System.out.print((char)(65 + j) + " ");
            }
            System.out.println();
        }
    }

    public static void R_alb_triangle_1(int n) {
        for (int i = 1; i <= n; i++) {
            for (int j = 0; j < i; j++) {
                System.out.print((char)(64 + i) + " ");
            }
            System.out.println();
        }
    }

    public static void diamond_alb(int n) {
        for (int i = 0; i < n; i++) {
            int jk = 0;
            int b = (2 * i + 1) / 2;
            for (int j = 0; j < n - i - 1; j++) System.out.print(" ");
            for (int j = 0; j < 2 * i + 1; j++) {
                char ch = (char)(65 + jk);
                System.out.print(ch);
                if (j < b) jk++;
                else jk--;
            }
            System.out.println();
        }
    }
    public static void R_alb_triangle_2(int n) {
        for (int i = 1; i <= n; i++) {
            for (int j = 0; j < i; j++) {
                System.out.print((char)(65 + (n - i) + j) + " ");
            }
            System.out.println();
        }
    }
    public static void design_1(int n) {
        int space = -2;
        for (int i = 0; i < 2 * n; i++) {
            int star;
            if (i < n) {
                star = n - i;
                space += 2;
            } else {
                star = i - n + 1;
                space -= 2;
            }
            for (int j = 0; j < star; j++) System.out.print("*");
            for (int j = 0; j < space; j++) System.out.print(" ");
            for (int j = 0; j < star; j++) System.out.print("*");
            System.out.println();
        }
    }

    public static void design_2(int n) {
        int star = 0, space = 0;
        for (int i = 1; i <= 2 * n; i++) {
            if (i <= n) {
                star = i;
                space = 2 * n - 2 * i;
            } else if (i == n + 1) {
                star = n;
                space = 0;
            } else {
                star -= 1;
                space += 2;
            }
            for (int j = 0; j < star; j++) System.out.print("*");
            for (int j = 0; j < space; j++) System.out.print(" ");
            for (int j = 0; j < star; j++) System.out.print("*");
            System.out.println();
        }
    }

    public static void num_square(int n) {
        int size = 2 * n - 1;
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                int t = i;
                int l = j;
                int r = size - 1 - j;
                int b = size - 1 - i;
                System.out.print(n - Math.min(Math.min(t, b), Math.min(l, r)));
            }
            System.out.println();
        }
    }
    public static void snack(int n) {
        int size = n;
        int c=0;
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (i%2==0){
                    c=c+1;
                    System.out.print(c+ (c<=9 ?"  ":" "));//just for space 
                }
                else{
                    System.out.print(c--+(c<=9 ?"  ":" "));
                }
            }
            c=c+n;
            System.out.println();
        }
    }
    public static void hollow_square(int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i == 0 || i == n - 1 || j == 0 || j == n - 1)
                    System.out.print("* ");
                else
                    System.out.print("  ");
            }
            System.out.println();
        }
    }
     public static void numPattern(int n) {
        for (int i = 1; i <= n; i++) {
            int num = i - n;
            for (int j = 0; j < i; j++) {
                num += (n - j);
                System.out.print(num + " ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    
    while(true){
        System.out.println("\n=== PATTERN MENU ===");
        System.out.println("1: Square Pattern");
        System.out.println("2: Right Triangle");
        System.out.println("3: Left Triangle");
        System.out.println("4: Right Number Triangle");
        System.out.println("5: Right Same Number Triangle");
        System.out.println("6: Inverted Right Triangle");
        System.out.println("7: Inverted Right Number Triangle");
        System.out.println("8: Pyramid");
        System.out.println("9: Inverted Pyramid");
        System.out.println("10: Diamond");
        System.out.println("11: Half Diamond");
        System.out.println("12: Binary Number Triangle");
        System.out.println("13: Bar Number Pattern");
        System.out.println("14: Right Row Number Triangle");
        System.out.println("15: Right Column Number Triangle");
        System.out.println("16: Right Alphabet Triangle");
        System.out.println("17: Inverted Alphabet Triangle");
        System.out.println("18: Right Same Alphabet Triangle");
        System.out.println("19: Diamond Alphabet");
        System.out.println("20: Right Alphabet Triangle 2");
        System.out.println("21: Design 1");
        System.out.println("22: Design 2");
        System.out.println("23: Number Square");
        System.out.println("24: Snack Pattern");
        System.out.println("25: Hollow Square");
        System.out.println("26: Number Pattern");
        System.out.println("0: Exit");
        System.out.print("\nEnter your choice: ");
        
        int choice = input.nextInt();
        
        if(choice == 0) {
            System.out.println("Thank you for using Pattern Generator!");
            break;
        }
        
        System.out.print("Enter size (n): ");
        int n = input.nextInt();
        System.out.println();
        
        switch(choice){
            case 1:
                square(n);
                break;
            case 2:
                R_triangle(n);
                break;
            case 3:
                L_triangle(n);
                break;
            case 4:
                R_num_triangle(n);
                break;
            case 5:
                R_num_triangle_1(n);
                break;
            case 6:
                invert_R_triangle(n);
                break;
            case 7:
                invert_R_num_triangle(n);
                break;
            case 8:
                pyramid(n);
                break;
            case 9:
                invert_pyramid(n);
                break;
            case 10:
                diamond(n);
                break;
            case 11:
                half_diamond(n);
                break;
            case 12:
                num_R_triangle(n);
                break;
            case 13:
                bar_num(n);
                break;
            case 14:
                R_row_triangle(n);
                break;
            case 15:
                R_col_triangle(n);
                break;
            case 16:
                R_alb_triangle(n);
                break;
            case 17:
                R_invert_alb_triangle(n);
                break;
            case 18:
                R_alb_triangle_1(n);
                break;
            case 19:
                diamond_alb(n);
                break;
            case 20:
                R_alb_triangle_2(n);
                break;
            case 21:
                design_1(n);
                break;
            case 22:
                design_2(n);
                break;
            case 23:
                num_square(n);
                break;
            case 24:
                snack(n);
                break;
            case 25:
                hollow_square(n);
                break;
            case 26:
                numPattern(n);
                break;
            default:
                System.out.println("Invalid choice! Please try again.");
        }
    }
    input.close();
}
}


