import java.util.Random;
    import java.util.Scanner;
    
    public class BattleOfLegendsGame {
        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);
            Random random = new Random();//ramdom for damage,health

        System.out.println("Hey Players! Welcome to the Battle of Legends!");
        System.out.println("In this game, two players will face off  an epic fight.");
        System.out.println("Your goal? Defeat your opponent by bringing their health down to zero!");
        System.out.println("You'll have three options during your turn such as:");
        System.out.println("1. Attack - Deal regular damage to your opponent.");
        System.out.println("2. Heal - Regain some of your health.");
        System.out.println("3. Critical Attack - A powerful attack, but it has an a cooldown.");
        System.out.println("Now, let's get started and see who will win this game!");
        System.out.println("------------------------------------------------------------------------------------------------------------------------------------------------");

            System.out.print("Enter name for Player 1: ");
            String player1Name = scanner.nextLine();
            System.out.print("Enter name for Player 2: ");
            String player2Name = scanner.nextLine();
    System.out.println("------------------------------------------------------------------------------------------------------------------------------------------------");
    
            String[] heroes = {"Darna", "Medusa"};
            int[] health = {100, 100};
            int[] lastCriticalAttackTurn =  { -5, -5};
    
            System.out.println("Welcome to the Battle of Legends!");
            System.out.println("Available Heroes: ");
            System.out.println("1. Darna");
            System.out.println("2. Medusa");
    
            int hero1 = -1; // for player 1
            while (hero1 < 0 || hero1 > 1) {
                System.out.print(player1Name + ", choose your hero (1 or 2): ");
                if (scanner.hasNextInt()) {
                    hero1 = scanner.nextInt() - 1;
                    if (hero1 < 0 || hero1 > 1) {
                        System.out.println("Invalid selection. Please choose 1 for Darna or 2 for Medusa.");
                    }
                } else {
                    System.out.println("Invalid input. Please enter a number (1 or 2).");
                    scanner.next(); 
                }
            }
            System.out.println(player1Name + " selected: " + heroes[hero1]);
    
           int hero2 = -1; // for player 2
            while (hero2 < 0 || hero2 > 1) {
                System.out.print("\n" + player2Name + ", choose your hero (1 or 2): ");
                if (scanner.hasNextInt()) {
                    hero2 = scanner.nextInt() - 1;
                    if (hero2 < 0 || hero2 > 1) {
                        System.out.println("Invalid selection. Please choose 1 for Darna or 2 for Medusa.");
                    }
                }else{
                    System.out.println("Invalid input. Please enter a number between (1 or 2).");
                    scanner.next(); 
            }    
            }
            System.out.println(player2Name + " selected: " + heroes[hero2]);
    
            if (hero1 == hero2) {
                System.out.println("\nBoth players have chosen the same hero: " + heroes[hero1]);
            } else { //Diff hero
                System.out.println("\n" + player1Name + " chose " + heroes[hero1] + " and " + player2Name + " chose " + heroes[hero2]);
            }
            System.out.println("\nLet's' the battle begin!");
           System.out.println("Fight!");
           // loops
            int currentPlayer = 0;
            int currentTurn = 0;
            while (health[0] > 0 && health[1] > 0) {
      System.out.println("------------------------------------------------------------------------------------------------------------------------------------------------");
                System.out.println("\nTurn " + (currentTurn + 1));
                System.out.println((currentPlayer == 0 ? player1Name : player2Name) + "'s turn:");
    
                int choice = 0;
                while (choice < 1 || choice > 3) {
                    System.out.println("Choose an action:");
                    System.out.println("1. Attack ");
                    System.out.println("2. Heal ");
                    System.out.println("3. Critical Attack ");
                    System.out.print("Enter your choice: ");
    
                    if (scanner.hasNextInt()) {
                        choice = scanner.nextInt();
                    } else {
                        System.out.println("------------------------------------------------------------------------------------------------------------------------------");

                        System.out.println("Invalid input! Please enter a number (1-3).");
                        scanner.next(); 
                    }
                }
    
                if (choice == 1) {
                    int damage = random.nextInt(11) + 10; //attack
                    if (currentPlayer == 0) {
                        health[1] -= damage;
                        System.out.println(player1Name + " deals " + damage + " damage to " + player2Name);
                    } else {
                        health[0] -= damage;
                        System.out.println(player2Name + " deals " + damage + " damage to " + player1Name);
                    }
                } else if (choice == 2) {
                    int heal = random.nextInt(11) + 10;//health
                    if (currentPlayer == 0) {
                        health[0] = Math.min(100, health[0] + heal);
                        System.out.println(player1Name + " heals for " + heal + " health.");
                    } else {
                        health[1] = Math.min(100, health[1] + heal);
                        System.out.println(player2Name + " heals for " + heal + " health.");
                    }
                } else if (choice == 3) {//cooldown
                    if (currentTurn - lastCriticalAttackTurn[currentPlayer] < 5) {
                        System.out.println((currentPlayer == 0 ? player1Name : player2Name) +
                                ", Critical Attack is on cooldown! Please wait for " +
                                (5 -(currentTurn - lastCriticalAttackTurn[currentPlayer])) + " more turns.");
                        continue;
                        
                    } else {
                        int damage = random.nextInt(21) + 30; 
              System.out.println("------------------------------------------------------------------------------------------------------------------------------------------------");
                            if (currentPlayer == 0) {
                            health[1] -= damage;
                            System.out.println(player1Name + " performs a Critical Attack, dealing " + damage + " damage to " + player2Name);
                        } else {
                            health[0] -= damage;
                            System.out.println(player2Name + " performs a Critical Attack, dealing " + damage + " damage to " + player1Name);
                        }
                        lastCriticalAttackTurn[currentPlayer] = currentTurn;
                    }
                }
    System.out.println("------------------------------------------------------------------------------------------------------------------------------------------------");
                if (health[1] <= 0) {
                    System.out.println(player2Name + " has been defeated! " + player1Name + " wins!");
                    break;
                }
                if (health[0] <= 0) {
                    System.out.println(player1Name + " has been defeated! " + player2Name + " wins!");
                    break;
                    
                }
    
                System.out.println(player1Name + "'s health: " + health[0]);
                System.out.println(player2Name + "'s health: " + health[1]);
    
                currentPlayer = (currentPlayer == 0) ? 1 : 0;
                currentTurn++;
            }
    
            System.out.println("\nGame over!");
            System.out.println("------------------------------------------------------------------------------------------------------------------------------------------------");
System.out.println("Thank you for playing Battle of Legends!");
System.out.println("We hope you had fun. See you next time for another epic battle!");
System.out.println("------------------------------------------------------------------------------------------------------------------------------------------------");
            scanner.close();
        }
    }