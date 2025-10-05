import java.io.*;
import java.time.Duration;
import java.util.*;

public class Rental {
    private final Customer customer;
    private final Equipment equipment;
    private final Calendar startDate;
    private final Calendar endDate;

    public Rental(Customer customer, Equipment equipment, Calendar startDate, Calendar endDate) {
        this.customer = customer;
        this.equipment = equipment;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    public static void writeRentalInFile(Rental rental) throws IOException {
        OutputStream os = new FileOutputStream("rentals.txt", true);
        Writer wr = new OutputStreamWriter(os);
        BufferedWriter br = new BufferedWriter(wr);

        br.write(rental.toString());
        br.close();
    }

    public static Rental readRentalAndSaveInFile(Scanner scanner, ArrayList<Customer> customers, ArrayList<Equipment> equipments) throws IOException {
        System.out.println("Digite o ID do cliente: ");
        scanner.nextLine();
        String customerId = scanner.nextLine();
        System.out.println("Digite o ID do equipamento: ");
        String equipmentId = scanner.nextLine();
        System.out.println("Digite a data de início do aluguel: ");
        String startDate = scanner.nextLine();
        System.out.println("Digite a data de término do aluguel: ");
        String endDate = scanner.nextLine();

        String[] startDateSplit = startDate.split("/");
        Calendar startDateCalendar = Calendar.getInstance();
        startDateCalendar.set(Integer.parseInt(startDateSplit[2]), Integer.parseInt(startDateSplit[1]), Integer.parseInt(startDateSplit[0]));

        String[] endDateSplit = endDate.split("/");
        Calendar endDateCalendar = Calendar.getInstance();
        endDateCalendar.set(Integer.parseInt(endDateSplit[2]), Integer.parseInt(endDateSplit[1]), Integer.parseInt(endDateSplit[0]));

        Customer customer = customers.stream().filter(c -> c.getCpf().equals(customerId)).findFirst().orElse(null);
        Equipment equipment = equipments.stream().filter(e -> e.getCode().equals(equipmentId)).findFirst().orElse(null);


        if (customer == null) {
            System.out.println("Cliente não encontrado");
            return null;
        }

        if (equipment == null) {
            System.out.println("Equipamento não encontrado");
            return null;
        }

        Rental rental = new Rental(customer, equipment, startDateCalendar, endDateCalendar);

        writeRentalInFile(rental);

        return rental;
    }

    public boolean getRentalByMonth(int month, int year){
        boolean startDate = this.startDate.get(Calendar.MONTH) == month && this.startDate.get(Calendar.YEAR) == year;
        boolean endDate = this.endDate.get(Calendar.MONTH) == month && this.endDate.get(Calendar.YEAR) == year;

        return startDate || endDate;
    }

    public double getTotalValue() {
        int days = (int) Duration.between(startDate.toInstant(), endDate.toInstant()).toDays() + 2;

        return days * this.equipment.getRentUnitValue();
    }

    public Customer getCustomer() {
        return this.customer;
    }

    public Equipment getEquipment() {
        return this.equipment;
    }

    public Calendar getStartDate() {
        return this.startDate;
    }

    public Calendar getEndDate() {
        return this.endDate;
    }

    @Override
    public String toString() {
        return customer.getCpf() + ";" + equipment.getCode() + ";" + startDate.get(Calendar.DAY_OF_MONTH) + "/" + startDate.get(Calendar.MONTH) + "/" + startDate.get(Calendar.YEAR) + ";" + endDate.get(Calendar.DAY_OF_MONTH) + "/" + endDate.get(Calendar.MONTH) + "/" + endDate.get(Calendar.YEAR) + "\n";
    }
}
