
public void displaySeats(char[][] seats) {
    for (int i = 0; i < seats.length; i++) {
        for (int j = 0; j < seats[i].length; j++) {
            System.out.print(seats[i][j] + " ");
        }
        System.out.println();
    }
}

public void bookSeat(char[][] seats, String seatNum) {
    int row = seatNum.charAt(0) - '0';
    int col = seatNum.charAt(1) - '0';
    row--;
    col--;
    if (row >= seats.length || row < 0 || col >= seats[0].length || col < 0) {
        System.out.println("Invalid Input");
    } else if (seats[row][col] == 'O') {
        seats[row][col] = 'X';
        System.out.println("Booking Done Successfully");
    } else {
        System.out.println("This seat is not available");
    }
}

public void cancelBooking(char[][] seats, String seatNum) {
    int row = seatNum.charAt(0) - '0';
    int col = seatNum.charAt(1) - '0';
    row--;
    col--;
    if (row >= seats.length || row < 0 || col >= seats[0].length || col < 0) {
        System.out.println("Invalid Input");
    } else if (seats[row][col] == 'X') {
        seats[row][col] = 'O';
        System.out.println("Canceling Done Successfully");
    } else {
        System.out.println("This seat is not booked");
    }
}

public void showAllMovies(String[] movies) {
    System.out.println("All Movies:");
    for (int i = 0; i < movies.length; i++) {
        System.out.println(movies[i]);
    }
}

public void showNumOfAvailableAndBookedSeats(char[][] seats) {
    int availale = 0;
    int booked = 0;
    for (int i = 0; i < seats.length; i++) {
        for (int j = 0; j < seats[0].length; j++) {
            if (seats[i][j] == 'X') {
                booked++;
            } else {
                availale++;
            }
        }
    }
    System.out.println("Availale Seats: " + availale);
    System.out.println("Booked Seats: " + booked);
    double occupancyPercentage = ((double) booked / (seats.length * seats[0].length)) * 100;
    if (occupancyPercentage > 80) {
        System.out.println("Almost Full");
    }
}

void main() {
    Scanner scan = new Scanner(System.in);
    System.out.print("Enter the number of rows:");
    int rows = scan.nextInt();
    System.out.print("Enter the number of columns:");
    int cols = scan.nextInt();
    char[][] seats = new char[rows][cols];
    for (int i = 0; i < rows; i++) {
        for (int j = 0; j < cols; j++) {
            seats[i][j] = 'O';
        }
    }

    System.out.print("Enter the number of movies:");
    int numOfMovies = scan.nextInt();
    scan.nextLine();
    String[] movieNames = new String[numOfMovies];
    for (int i = 0; i < numOfMovies; i++) {
        System.out.print("Enter movie" + (i + 1) + "'s name:");
        movieNames[i] = scan.nextLine();
    }
    System.out.println("==============MENU==============");
    boolean exit = false;
    do {
        System.out.println("1. Display Seats\n" +
                "2. Book Seat\n" +
                "3. Cancel Booking\n" +
                "4. Show all movies.\n" +
                "5. Show number of available and booked seats\n" +
                "0. Exit");
        System.out.print("Enter your choice:");
        int choice = scan.nextInt();
        switch (choice) {
            case 1:
                displaySeats(seats);
                break;
            case 2:
                System.out.print("Enter the seat number: ");
                String seatNumToBook = scan.next();
                while (seatNumToBook.length() != 2) {
                    System.out.println("Invalid Input.Try again");
                    System.out.print("Enter the seat number: ");
                    seatNumToBook = scan.next();
                }
                bookSeat(seats, seatNumToBook);
                break;
            case 3:
                System.out.print("Enter the seat number to cancel: ");
                String seatNumToCancel = scan.next();
                while (seatNumToCancel.length() != 2) {
                    System.out.println("Invalid Input.Try again");
                    System.out.print("Enter the seat number to cancel: ");
                    seatNumToCancel = scan.next();
                }
                cancelBooking(seats, seatNumToCancel);
                break;
            case 4:
                showAllMovies(movieNames);
                break;
            case 5:
                showNumOfAvailableAndBookedSeats(seats);
                break;
            case 0:
                exit = true;
                System.out.println("Goodbye! Thank you for using our application.");
                break;
            default:
                System.out.println("Invalid choice");
        }
    } while (!exit);
}
