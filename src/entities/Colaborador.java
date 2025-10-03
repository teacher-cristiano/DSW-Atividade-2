package entities;

import enums.Nivel;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

public class Colaborador {

    private String nome;
    private Nivel nivel;
    private Double salarioBase;

    private Departamento departamento;
    private List<ContratoHora> contratos = new ArrayList<>();

    public Colaborador(){
    }

    public Colaborador(String nome, Nivel nivel, Double salarioBase, Departamento departamento) {
        this.nome = nome;
        this.nivel = nivel;
        this.salarioBase = salarioBase;
        this.departamento = departamento;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Nivel getNivel() {
        return nivel;
    }

    public void setNivel(Nivel nivel) {
        this.nivel = nivel;
    }

    public Double getSalarioBase() {
        return salarioBase;
    }

    public void setSalarioBase(Double salarioBase) {
        this.salarioBase = salarioBase;
    }

    public Departamento getDepartamento() {
        return departamento;
    }

    public void setDepartamento(Departamento departamento) {
        this.departamento = departamento;
    }

    public List<ContratoHora> getContratos() {
        return contratos;
    }

//    public void setContratos(List<ContratoHora> contratos) {
//        this.contratos = contratos;
//    }

    public void addContrato(ContratoHora contratoHora){
        contratos.add(contratoHora);
    }

    public void removeContrato(ContratoHora contratoHora){
        contratos.remove(contratoHora);
    }

    public double ganhosMes(int ano, int mes){
        double soma = salarioBase;
        Calendar cal = Calendar.getInstance();

        for (ContratoHora c : contratos){
            cal.setTime(c.getData());
            int c_ano = cal.get(Calendar.YEAR);
            int c_mes = 1 + cal.get(Calendar.MONTH);
            if( ano == c_ano && mes == c_mes){
                soma += c.ValorTotal();
            }

        }
        return soma;
    }

}
