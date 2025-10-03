package application;

import entities.Colaborador;
import entities.ContratoHora;
import entities.Departamento;
import enums.Nivel;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Scanner;

public class Program {

    public static void main(String[] args) throws ParseException {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

        System.out.println("Entre com o nome do departamento: ");
        String deptoNome = sc.nextLine();
        System.out.println("Entre com os dados do colaborador: ");
        System.out.print("Nome: ");
        String colabNome = sc.nextLine();
        System.out.print("Nível: ");
        String nivelColab = sc.nextLine();
        System.out.print("Salário Base: ");
        double salBase = sc.nextDouble();

        Colaborador colaborador = new Colaborador(colabNome, Nivel.valueOf(nivelColab),salBase, new Departamento(deptoNome));

        System.out.print("Quantos contratos este colaborador tem? ");
        int n = sc.nextInt();

        for (int i=1; i<=n; i++){
            System.out.println("Contrato #" + i + " data:");
            System.out.println("Date (DD/MM/YYYY): ");
            Date contratoData = sdf.parse(sc.next());
            System.out.println("Valor por hora: ");
            double valorPorHora = sc.nextDouble();
            System.out.println("Duração (horas)");
            int horas = sc.nextInt();
            ContratoHora contratoHora = new ContratoHora(contratoData, valorPorHora, horas);
            colaborador.addContrato(contratoHora);
        }

        System.out.println();
        System.out.print("Mês e ano de referência (MM/YYYY)");
        String mesAno = sc.next();
        int mes = Integer.parseInt(mesAno.substring(0, 2));
        int ano = Integer.parseInt(mesAno.substring(3));

        System.out.println("\nNome: " + colaborador.getNome());
        System.out.println("Departamento: " + colaborador.getDepartamento().getNome());
        System.out.println("Ganhos do mês: " + mesAno + ": " + String.format("%.2f", colaborador.ganhosMes(ano, mes)));


        sc.close();
    }
}
