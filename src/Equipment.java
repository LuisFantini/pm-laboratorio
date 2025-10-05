import java.io.*;
import java.util.Scanner;

public class Equipment {
    private final String code;
    private final String description;
    private final String type;
    private final double rentUnitValue;

    public Equipment(String code, String description, String type, double rentUnitValue) {
        this.code = code;
        this.description = description;
        this.type = type;
        this.rentUnitValue = rentUnitValue;
    }

    public static void writeEquipmentInFile(Equipment equipment) throws IOException {
        OutputStream os = new FileOutputStream("equipments.txt", true);
        Writer wr = new OutputStreamWriter(os);
        BufferedWriter br = new BufferedWriter(wr);

        br.write(equipment.toString());
        br.close();
    }

    public static Equipment readEquipmentAndSaveInFile (Scanner scanner) throws IOException {
        System.out.println("Digite o código do equipamento: ");
        scanner.nextLine();
        String code = scanner.nextLine();
        System.out.println("Digite a descrição do equipamento: ");
        String description = scanner.nextLine();
        System.out.println("Digite o tipo do equipamento: ");
        String type = scanner.nextLine();
        System.out.println("Digite o valor da diária do equipamento: ");
        double rentUnitValue = scanner.nextDouble();

        Equipment equipment = new Equipment(code, description, type, rentUnitValue);

        writeEquipmentInFile(equipment);

        return equipment;
    }

    public String getCode() {
        return this.code;
    }

    public String getType() {
        return this.type;
    }

    public double getRentUnitValue() {
        return this.rentUnitValue;
    }

    public String toString() {
        return this.code + ";" + this.description + ";" + this.type + ";" + this.rentUnitValue + "\n";
    }
}
