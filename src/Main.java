import java.io.File;
import java.io.IOException;
import java.util.*;

public class Main {
    public static ArrayList<Rental> readRentalsInFile(ArrayList<Equipment> equipments, ArrayList<Customer> customers) throws IOException {
        File file = new File("rentals.txt");
        Scanner scanner = new Scanner(file);
        ArrayList<Rental> rentals = new ArrayList<Rental>();

        while (scanner.hasNextLine()) {
            String data = scanner.nextLine();
            String[] parts = data.split(";");
            String customerId = parts[0];
            String equipmentId = parts[1];
            String startDate = parts[2];
            String endDate = parts[3];

            String[] startDateSplit = startDate.split("/");
            Calendar startDateCalendar = Calendar.getInstance();
            startDateCalendar.set(Integer.parseInt(startDateSplit[2]), Integer.parseInt(startDateSplit[1]), Integer.parseInt(startDateSplit[0]));

            String[] endDateSplit = endDate.split("/");
            Calendar endDateCalendar = Calendar.getInstance();
            endDateCalendar.set(Integer.parseInt(endDateSplit[2]), Integer.parseInt(endDateSplit[1]), Integer.parseInt(endDateSplit[0]));

            Customer customer = customers.stream().filter(c -> c.getCpf().equals(customerId)).findFirst().orElse(null);
            Equipment equipment = equipments.stream().filter(e -> e.getCode().equals(equipmentId)).findFirst().orElse(null);

            rentals.add(new Rental(customer, equipment, startDateCalendar, endDateCalendar));
        }

        scanner.close();

        return rentals;
    }
    public static ArrayList<Equipment> readEquipmentsInFile() throws IOException {
        File file = new File("equipments.txt");
        Scanner scanner = new Scanner(file);
        ArrayList<Equipment> equipments = new ArrayList<Equipment>();

        while (scanner.hasNextLine()) {
            String data = scanner.nextLine();
            String[] parts = data.split(";");
            String code = parts[0];
            String description = parts[1];
            String type = parts[2];
            String rentUnitValue = parts[3];

            equipments.add(new Equipment(code, description, type, Double.parseDouble(rentUnitValue)));
        }

        scanner.close();

        return equipments;
    }

    public static ArrayList<Customer> readCustomersInFile() throws IOException {
        File file = new File("customers.txt");
        Scanner scanner = new Scanner(file);
        ArrayList<Customer> customers = new ArrayList<Customer>();

        while (scanner.hasNextLine()) {
            String data = scanner.nextLine();
            String[] parts = data.split(";");
            String name = parts[0];
            String cpf = parts[1];
            String address = parts[2];
            String phone = parts[3];
            String email = parts[4];

            customers.add(new Customer(name, cpf, address, phone, email));
        }

        scanner.close();

        return customers;
    }

    public static void showMenu () {
        System.out.println("1 - Cadastrar cliente");
        System.out.println("2 - Cadastrar equipamento");
        System.out.println("3 - Cadastrar aluguel");
        System.out.println("4 - Histórico de aluguéis por cliente");
        System.out.println("5 - Consultar aluguel por mês");
        System.out.println("0 - Sair");
    }
    public static int getMenuOption(Scanner scanner) {
        showMenu();
        return scanner.nextInt();
    }

    public static void main (String[] args) throws IOException {
        ArrayList<Equipment> equipments;
        ArrayList<Customer> customers;
        ArrayList<Rental> rentals;

        Scanner scanner = new Scanner(System.in);

        equipments = readEquipmentsInFile();

        customers = readCustomersInFile();

        rentals = readRentalsInFile(equipments, customers);

        int option;

        do{
            option = getMenuOption(scanner);
            switch (option) {
                case 1 -> customers.add(Customer.readCustomerAndSaveInFile(scanner));
                case 2 -> equipments.add(Equipment.readEquipmentAndSaveInFile(scanner));
                case 3 -> {
                    Rental rental = Rental.readRentalAndSaveInFile(scanner, customers, equipments);
                    rentals.add(rental);
                    if (rental != null) {
                        addNewRental(equipments, rental, customers);
                    }
                }
                case 4 -> showHistoryCustomerRentals(scanner, rentals);
                case 5 -> showRentalsByMonth(scanner, rentals);
                default -> {
                }
            }
        }while(option != 0);
    }

    private static void showRentalsByMonth(Scanner scanner, ArrayList<Rental> rentals) {
        System.out.println("Digite o mês: ");
        int month = scanner.nextInt();

        System.out.println("Digite o ano: ");
        int year = scanner.nextInt();

        double totalValue = 0.0;

        ArrayList<Rental> rentalsByMonth = new ArrayList<>();

        for (Rental r : rentals) {
            if(r.getRentalByMonth(month, year)) {
                totalValue = totalValue + r.getTotalValue();
                rentalsByMonth.add(r);
            }
        }

        for (Rental r : rentalsByMonth) {
            System.out.println("Equipamento: " + r.getEquipment().getType());
            System.out.println("Data de início: " + r.getStartDate().get(Calendar.DAY_OF_MONTH) + "/" + r.getStartDate().get(Calendar.MONTH) + "/" + r.getStartDate().get(Calendar.YEAR));
            System.out.println("Data de término: " + r.getEndDate().get(Calendar.DAY_OF_MONTH) + "/" + r.getEndDate().get(Calendar.MONTH) + "/" + r.getEndDate().get(Calendar.YEAR));
            System.out.println("Valor total: " + r.getTotalValue());
            System.out.println();
        }

        System.out.println("Valor total: " + totalValue);
    }

    private static void showHistoryCustomerRentals(Scanner scanner, ArrayList<Rental> rentals) {
        System.out.println("Digite o CPF do cliente: ");
        scanner.nextLine();
        String cpf = scanner.nextLine();

        ArrayList<Rental> rentalsByCustumer = new ArrayList<>();

        for (Rental r : rentals) {
            if(Objects.equals(r.getCustomer().getCpf(), cpf)) {
                rentalsByCustumer.add(r);
            }
        }

        for (Rental r : rentalsByCustumer) {
            System.out.println("Equipamento: " + r.getEquipment().getType());
            System.out.println("Data de início: " + r.getStartDate().get(Calendar.DAY_OF_MONTH) + "/" + r.getStartDate().get(Calendar.MONTH) + "/" + r.getStartDate().get(Calendar.YEAR));
            System.out.println("Data de término: " + r.getEndDate().get(Calendar.DAY_OF_MONTH) + "/" + r.getEndDate().get(Calendar.MONTH) + "/" + r.getEndDate().get(Calendar.YEAR));
            System.out.println("Valor total: " + r.getTotalValue());
            System.out.println();
        }


    }

    private static void addNewRental(ArrayList<Equipment> equipments, Rental rental, ArrayList<Customer> customers) {
//        Equipment equipment = null;
//
//        for (Equipment e : equipments) {
//            if (e.getCode().equals(rental.getEquipmentId())) {
//                equipment = e;
//            }
//        }
//
//        Customer customer = null;
//
//        for (Customer c : customers) {
//            if (c.getCpf().equals(rental.getCustomerId())) {
//                customer = c;
//            }
//        }
//
//        if (equipment == null) {
//            System.out.println("Equipamento não encontrado");
//        } else if(customer == null) {
//            System.out.println("Cliente não encontrado");
//        } else {
//            System.out.println("Valor total do aluguel: " + rental.getTotalValue(equipment.getRentUnitValue()));
//        }
    }
}
