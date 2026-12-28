public class PatternP {
    public static void main(String[] args) {
       System.out.println("*Star Pattern Program Start:");
       int a = 5;
       // Square star:
       System.out.println();
        for (int R = 1; R <= a; R++) {
            for(int C = 1; C <= a; C++) {
                System.out.print("* ");
            }
            System.out.println();
        }

        // Rectangular Star:
        System.out.println();
        for (int R = 1; R <= a; R++) {
            for(int C = 1; C <= 7; C++) {
                System.out.print("* ");
            }
            System.out.println();
        }

        // Right triangle Star:
        System.out.println();
        for (int R = 1; R <= a; R++) {
            for(int C = 1; C <= R; C++) {
                System.out.print("* ");
            }
            System.out.println();
        }

        // Inverted right triangle star:
        System.out.println();
        for (int R = 1; R <= a; R++) {
            for(int C = 1; C <= a - R + 1; C++) {
                System.out.print("* ");
            }
            System.out.println();
        }

        // Mirrored Right triangle Star:
        System.out.println();
        for (int R = 1; R <= a; R++) {
            for (int S = 1; S <= a - R; S++) {
                System.out.print("  ");
            }
            for (int C = 1; C <= R; C++) {
                System.out.print("* ");
            }
            System.out.println();
        }

        // Inverted mirrored right triangle Star:
        System.out.println();
         for (int R = 1; R <= a; R++) {
            for (int S = 1; S <= 2 * (R - 1); S++) {
               System.out.print(" ");
            }
            for (int C = 1; C <= a - R + 1; C++) {
                System.out.print("* ");
            }
            System.out.println();
        }

        // Solid Rohmbus:
        System.out.println();
        for (int R = 1; R <= a; R++) {
            for (int S = 1; S <= a - R; S++) {
                System.out.print("  ");
            }
            for (int C = 1; C <= a; C++) {
                System.out.print("* ");
            }
            System.out.println();
        }

        // Pyramid Star:
        System.out.println();
        for (int R = 1; R <= a; R++) {
            for (int S = 1; S <= a - R; S++) {
                System.out.print("  ");
            }
            for (int C = 1; C <= (2 * R) - 1; C++) {
                System.out.print("* ");
            }
            System.out.println();
        }

        // Inverted Pyramid star:
        System.out.println();
        for (int R = 1; R <= a; R++) {
            for(int S = 1; S <= R - 1; S++) {
                System.out.print("  ");
            }
            for (int C = 1; C <= (2 * a) - (2 * R) + 1; C++) {
                System.out.print("* ");
            }
            System.out.println();
        }

        // Hollow square star:
        System.out.println();
        for (int R = 1; R <= a; R++) {
            for (int C = 1; C <= a; C++) {
                if (R == 1 || R == a) {
                    System.out.print("* ");
                }
                else {
                    if (C == 1 || C == a) {
                        System.out.print("* ");
                    } else {
                        System.out.print("  ");
                    }
                }
            }
            System.out.println();
        }

        // Hollow rectangle star:
        System.out.println();
        int b = 6;
        for (int R = 1; R <= a; R++) {
            for (int C = 1; C <= b; C++) {
                if (R == 1 || R == a) {
                    System.out.print("* ");
                }
                else {
                    if (C == 1 || C == b) {
                        System.out.print("* ");
                    } else {
                        System.out.print("  ");
                    }
                }
            }
            System.out.println();
        }

        // Hollow right triangle star:
        System.out.println();
        for(int R = 1; R <= a; R++) {
                if (R == 1 || R == 2 || R == a) {
                    for(int C = 1; C <= R; C++) {
                        System.out.print("* ");
                    }
                } else {
                    System.out.print("* ");
                    for(int C = 1; C <= R - 2; C++) {
                            System.out.print("  ");
                        }
                    System.out.print("* ");
                }
            System.out.println();
        }

        // Hollow pyramid star:
        System.out.println();
        for (int R = 1; R <= a; R++) {
            for(int C = 1; C <= a - R; C++) {
                System.out.print("  ");
            }
            if (R == 1 || R == a) {
                for (int C = 1; C <= (2 * R)- 1; C++) {
                        System.out.print("* ");
                }
            } else {
                System.out.print("* ");
                for (int S = 1; S <= (2 * R) - 3; S++) {
                    System.out.print("  ");
                }
                System.out.print("* ");
            }
            System.out.println();
        }

        // Diamond star:
        System.out.println();
        for (int R = 1; R <= a; R++) {
            for (int S = 1; S <= a - R; S++) {
                System.out.print("  ");    
            }
            for (int C = 1; C <= (2 * R) - 1; C++) {
                System.out.print("* ");
            }
            System.out.println();
        }
        for (int R = 1; R <= a; R++) {
            if (R == 1) {
                continue;
            }
            for (int S = 1; S <= R - 1; S++) {
                System.out.print("  ");
            }
            for (int C = 1; C <= (2 * a) - (2 * R) + 1; C++) {
                System.out.print("* ");
            }
            System.out.println();
        }

        // Hollow diamond star:
        System.out.println();
        for (int R = 1; R <= a; R++) {
            for(int C = 1; C <= a - R; C++) {
                System.out.print("  ");
            }
            if (R == 1) {
                for (int C = 1; C <= (2 * R)- 1; C++) {
                        System.out.print("* ");
                }
            } else {
                System.out.print("* ");
                for (int S = 1; S <= (2 * R) - 3; S++) {
                    System.out.print("  ");
                }
                System.out.print("* ");
            }
            System.out.println();
        }
        for (int R = 1; R <= a - 1; R++) {
            for (int C = 1; C <= R; C++) {
                System.out.print("  ");
            }
            if (R == a - 1) {
                System.out.print("* ");
            } else {
                System.out.print("* ");
                for (int C = 1; C <= 2 * (a - R) - 3; C++) {
                    System.out.print("  ");
                }
                System.out.print("* ");
            }
            System.out.println();
        }

        // Butterfly star:
        System.out.println();
        for (int R = 1; R <= a; R++) {
            for (int C = 1; C <= R; C++) {
                System.out.print("* ");
            }
            for (int S = 1; S <= 2 * (a - R); S++) {
                System.out.print("  ");
            }
            for (int C = 1; C <= R; C++) {
                System.out.print("* ");
            }
            System.out.println();
        }
        for (int R = 1; R <= a; R++) {
            for(int C = 1; C <= a - R + 1; C++) {
                System.out.print("* ");
            }
            for (int S = 1; S <= 2 * (R - 1); S++) {
               System.out.print("  ");
            }
            for (int C = 1; C <= a - R + 1; C++) {
                System.out.print("* ");
            }
            System.out.println();
        }

        // X star:
        System.out.println();
        for (int R = 1; R <= a; R++) {
            for (int C = 1; C <= a; C++) {
                if (R == C || R + C == a + 1) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
        
        // Hourglass star:
        System.out.println();
        for (int R = 1; R <= a; R++) {
            for(int S = 1; S <= R - 1; S++) {
                System.out.print("  ");
            }
            for (int C = 1; C <= (2 * a) - (2 * R) + 1; C++) {
                System.out.print("* ");
            }
            System.out.println();
        }
        for (int R = 2; R <= a; R++) {
            for (int S = 1; S <= a - R; S++) {
                System.out.print("  ");
            }
            for (int C = 1; C <= (2 * R) - 1; C++) {
                System.out.print("* ");
            }
            System.out.println();
        }

        System.out.println("\n*Star Pattern Program Finished.");
        System.out.println("\n\n*Alphabate Pattern Program Start: ");

        // A to E alphabate right angle triangle:
        System.out.println();
        for (int R = 1; R <= a; R++) {
            for (int C = 1; C <= R; C++) {
                int x = C;
                int y = ('A' - 1);
                int Sum = x + y;
                char FinalSum = (char)Sum;
                System.out.print(FinalSum + " "); 
            }
            System.out.println();
        }

        // E to A alphabate right angle triangle:
        System.out.println();
        for (int R = 1; R <= a; R++) {
            for (int C = 1; C <= R; C++) {
                int p = (a - C);
                int q = 'A';
                int S = p + q;
                char finalS = (char)S; 
                System.out.print(finalS + " ");
            }
            System.out.println();
        }

        // Palindrom alphabate pyramid:
        System.out.println();
        for (int R = 1; R <= a; R++) {
            for (int S = 1; S <= a - R; S++) {
                System.out.print("  ");
            }
            for (int C = 1; C <= R; C++) {
                int t = C;
                int u = ('A' - 1);
                int Sum = t + u;
                char FinalSum = (char)Sum;
                System.out.print(FinalSum + " ");
            } 
            char E = (char)(R + 'A' - 2);
            for (int C = 1; C <= R - 1; C++) {
                System.out.print(E + " ");
                E--;
            }
            System.out.println();
        }
        
        System.out.println("\n*Alphabate Pattern Program Finished.");
        System.out.println("\n\n*Number Pattern Program Start:");

        // Palindrom number pyramid:
        System.out.println(); 
        for (int R = 1; R <= a; R++) {
            for (int S = 1; S <= a - R; S++) {
                System.out.print("  ");
            }
            for (int C = 1; C <= R; C++) {
                System.out.print(C + " ");
            }    
            int Ra = R;
            int D = Ra - 1;
            for (int C = 1; C <= R - 1; C++) {
                System.out.print(D + " ");
                D--;
            }
            System.out.println();
        }

        // Palindrom number right angle triangle:
        System.out.println(); 
        for (int R = 1; R <= a; R++) {
            for (int C = 1; C <= R; C++) {
                System.out.print(C + " ");
            } 
            int Ra = R;
            int D = Ra - 1;
            for (int C = 1; C <= R - 1; C++) {
                System.out.print(D + " ");
                D--;
            }
            System.out.println();
        }

        // Number right angle triangle:
        System.out.println();
        for (int R = 1; R <= a; R++) {
            for (int C = 1; C <= R; C++) {
                System.out.print(C + " ");
            }
            System.out.println();
        }

        // Number floyd's right angle triangle:
        System.out.println();
        int c = 1;
        for (int R = 1; R <= a; R++) {
            for (int C = 1; C <= R; C++) {
                System.out.print(c + " ");
                c++;
            }
            System.out.println();
        }

        // Row number Pyramid:
        System.out.println();
        for (int R = 1; R <= a; R++) {
            for (int S = 1; S <= a - R; S++) {
                System.out.print("  ");
            }
            for (int C = 1; C <= (2 * R) - 1; C++) {
                System.out.print(R + " ");
            }
            System.out.println();
        }

        // Same number right angle triangle:
        System.out.println();
        for (int R = 1; R <= a; R++) {
            for (int C = 1; C <= R; C++) {
                System.out.print(R + " ");
            }
            System.out.println();
        }

        // Number pascal's triangle:
        System.out.println();
        for (int R = 1; R <= a; R++) {
            for (int S = 1; S <= a - R; S++) {
                System.out.print(" ");
            }
            int V = 1;
            for (int C = 1; C <= R; C++) {
                System.out.print(V + " ");
                V = V * (R - C) / C;
            }
            System.out.println();
        }

        // 0-1 binary right angle triangle:
        System.out.println();
        for (int R =1; R <= a; R++) {
            for (int C = 1; C <= R; C++) {
                if ((R + C) % 2 == 0) {
                    System.out.print("1 ");
                } else {
                    System.out.print("0 ");
                }
            }
            System.out.println();
        }
        
        // 
        System.out.println("\n*Number Pattern Program Finished.");
    }
}