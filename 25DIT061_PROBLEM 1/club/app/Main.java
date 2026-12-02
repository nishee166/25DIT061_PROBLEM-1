package club.app;
import club.model.*;
public class Main {
 public static void main(String[] args) {
 Membership[] list = new Membership[4];
 list[0] = new BasicMembership("Asha", 3);
 System.out.println("Created: " + list[0].receipt());
 list[1] = new BasicMembership("Ravi");
 System.out.println("Created: " + list[1].receipt());
 list[2] = new PremiumMembership("Meera", 6);
 System.out.println("Created: " + list[2].receipt());
 list[3] = new PremiumMembership("Karan", 12);
 System.out.println("Created: " + list[3].receipt());
 try {
 new BasicMembership("Tina", 0);
 } catch (InvalidDurationException e) {
 System.out.println("Rejected: " + e.getMessage());
 }
 int[] days = {20, 15, 30, 10};
 for (int i = 0; i < list.length; i++) {
 if (list[i] instanceof Freezable) {
 Freezable f = (Freezable) list[i];
 try {
 f.freeze(days[i]);
 System.out.println(list[i].getName() + ": frozen " + days[i] + " day(s)");
 } catch (FreezeLimitException e) {
 System.out.println(list[i].getName() + ": " + e.getMessage());
 }
 } else {
 System.out.println(list[i].getName() + ": freezing not available for " + list[i].type());
 }
 }
 double total = 0;
 for (Membership m : list) {
 total += m.totalFee();
 }
 System.out.println("Memberships created: " + Membership.getCreated());
 System.out.printf("Total fees: Rs. %.2f%n", total);
 }
}