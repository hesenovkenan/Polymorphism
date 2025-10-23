package Try.Catch.Tasks;
import java.util.Scanner;
import java.util.InputMismatchException;


public class OperationProcessor {
    public static void main(String[] args) {

        //    Scanner input = new Scanner(System.in);
         // System.out.println("xos gelmisiz");
        //  System.out.println("zehmet olmasa 4 xanali kodu daxil edin");
        // try {
          // int numkod = input.nextInt();
      //   System.out.println("musterinin 4 xanali kodu:" + numkod);
        //  }catch (Exception e){
          //   System.out.println("daxil etdiyiniz kodun reqemlerden olmasina diqqet edin");
       // };



                Scanner sc = new Scanner(System.in);
                OperationProcessor op = new OperationProcessor();

                int attempts = 0; // cəhd sayı

                while (attempts < 3) {
                    System.out.print("Zəhmət olmasa 4 xanalı kod daxil edin: ");
                    String userCode = sc.nextLine();

                    try {
                        // 1️⃣ Kod uzunluğunu yoxlayırıq
                        if (userCode.length() != 4) {
                            throw new IllegalArgumentException("Kod 4 xanalı olmalıdır!");
                        }

                        // 2️⃣ Kodu ədədə çevirməyə çalışırıq
                        int code = Integer.parseInt(userCode);

                        // 3️⃣ Ədədlərlə sadə əməliyyat
                        System.out.println("Kod ədədi: " + code);
                        System.out.println("Kodun kvadratı: " + op.squareNumber(code));

                        // 4️⃣ Sətir üzərində əməliyyat
                        System.out.println("Kodun tərsi: " + op.reverseString(userCode));

                        // 5️⃣ NullPointerException yoxlaması (test məqsədli)
                        String test = null;
                        if (code == 9999) {
                            System.out.println(test.length()); // qəsdən xəta yaradır
                        }

                        System.out.println("Bütün əməliyyatlar uğurla yerinə yetirildi ✅");
                        break; // Uğurlu olarsa, döngüdən çıx

                    } catch (NumberFormatException e) {
                        System.out.println("Xəta: Kod yalnız rəqəmlərdən ibarət olmalıdır!");
                    } catch (IllegalArgumentException e) {
                        System.out.println("Xəta: " + e.getMessage());
                    } catch (ArithmeticException e) {
                        System.out.println("Riyazi əməliyyat zamanı xəta baş verdi!");
                    } catch (NullPointerException e) {
                        System.out.println("Xəta: Null dəyər üzərində əməliyyat aparmaq olmaz!");
                    } catch (InputMismatchException e) {
                        System.out.println("Xəta: Uyğun olmayan giriş tipi!");
                    } catch (Exception e) {
                        System.out.println("Naməlum xəta baş verdi: " + e.getMessage());
                    } finally {
                        attempts++;
                        System.out.println("Cəhd sayı: " + attempts + "/3");
                        System.out.println("---------------------------");
                    }

                    // Əgər 3 cəhd bitibsə
                    if (attempts == 3) {
                        System.out.println("Cəhd limiti bitdi ❌");
                    }
                }

                System.out.println("Proqram icrası başa çatdı.");
            }

            // Ədədi kvadrat edən metod
            public int squareNumber(int num) {
                return num * num;
            }

            // Sətiri tərsinə çevirən metod
            public String reverseString(String text) {
                return new StringBuilder(text).reverse().toString();
            }
        }


















