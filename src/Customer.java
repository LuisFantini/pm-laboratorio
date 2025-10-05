import java.io.*;
import java.util.Scanner;

public class Customer {
    private final String name;
    private final String cpf;
    private final String address;
    private final String phone;
    private final String email;

    public Customer(String name, String cpf, String address, String phone, String email) {
        this.name = name;
        this.cpf = cpf;
        this.address = address;
        this.phone = phone;
        this.email = email;
    }

    public static void writeCustomerInFile(Customer customer) throws IOException {
        OutputStream os = new FileOutputStream("customers.txt", true);
        Writer wr = new OutputStreamWriter(os);
        BufferedWriter br = new BufferedWriter(wr);

        br.write(customer.toString());
        br.close();
    }
    public static Customer readCustomerAndSaveInFile(Scanner scanner) throws IOException {
        System.out.println("Digite o nome do cliente: ");
        scanner.nextLine();
        String name = scanner.nextLine();
        System.out.println("Digite o CPF do cliente: ");
        String cpf = scanner.nextLine();
        System.out.println("Digite o endereço do cliente: ");
        String address = scanner.nextLine();
        System.out.println("Digite o telefone do cliente: ");
        String phone = scanner.nextLine();
        System.out.println("Digite o email do cliente: ");
        String email = scanner.nextLine();

        Customer customer = new Customer(name, cpf, address, phone, email);

        writeCustomerInFile(customer);
        return customer;
    }

    public String getCpf() {
        return cpf;
    }

    @Override
    public String toString() {
        return name + ";" + cpf + ";" + address + ";" + phone + ";" + email + "\n";
    }
}
