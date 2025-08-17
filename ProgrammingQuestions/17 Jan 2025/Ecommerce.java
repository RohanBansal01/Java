import java.util.Scanner;
    public class Ecommerce {
            /**
             * @param args
             */
            public static void main(String[] args) {
                Scanner s = new Scanner(System.in);
                System.out.println("Enter your Age");
                int a = s.nextInt();
                System.out.println("Enter Your BUCKET PRICE");
                double b = s.nextDouble();
                double c = 0;

                if (a>= 13 && a<=19){
                    if ( b <= 5000){
                        System.out.println("You are Eligible for flat 5% Discount on your bucket");
                        c = b -  (0.05*b);
                        System.out.println(c);
                        System.out.println("You are Eligible for more 5% Discount on if your bucket is more than 5000");
                    }
                        else {
                            double d = 0;
                            c = b -  (0.05*b);
                            d = c - (0.05*c);
                            System.out.println(d);
                            System.out.println("Congratulation you saved 10 percent on your bucket ");
                        }
                    }
                else if (a>= 20 && a<=29){
                            if ( b <= 4000){
                                System.out.println("You are Eligible for flat 6% Discount on your bucket");
                                c = b -  (0.06*b);
                                System.out.println(c);    
                                System.out.println("You are Eligible for more 6% Discount on if your bucket is more than 4000");
                            }
                                else {
                                    
                                    double d = 0;
                                    c = b -  (0.06*b);
                                    d = c - (0.06*c);
                                    System.out.println(d);
                                    System.out.println("Congratulation you saved 12 percent on your bucket ");
                                }
                            }
                                
                else{
                    System.out.println("You are Eligible for flat 15% Discount on your bucket");
                    c = b -  (0.15*b);
                    System.out.println("Congratulations you saved 15%on your Bucket");
                    System.out.println(c);
                }
                s.close();
            }
        }

                

            
