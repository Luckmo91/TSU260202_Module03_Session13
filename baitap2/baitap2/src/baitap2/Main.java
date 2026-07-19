package baitap2;

import java.util.Scanner;

public class Main {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        MoviesManagement moviesManagement = new MoviesManagement ();
        while (true) {
            System.out.print("1. Add Movie.\n" +
                    "2.List Movie.\n" +
                    "3.Edit Movie.\n" +
                    "4.Delete Movie.\n");
            int choice = Validator.getInt(sc , "Mời nhập lựa chọn :  ");
            switch (choice) {
                case 1:
                    moviesManagement.addMovie(sc);
                    break;
                    case 2:
                        moviesManagement.listMovie();
                        break;
                        case 3:
                            moviesManagement.editMovie(sc);
                            break;
                            case 4:
                                moviesManagement.deleteMovie(sc);
                                break;
                                case 5:
                                    System.out.println("Exit");
                                    System.exit(0);
            }
        }

    }
}
