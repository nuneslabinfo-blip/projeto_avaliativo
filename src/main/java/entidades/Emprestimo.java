package entidades;

import java.time.LocalDate;

/** Empréstimo de um livro a um leitor. */
public class Emprestimo {

    private int codigo;
    private int leitorCodigo;
    private int livroCodigo;
    private String leitorNome;     // preenchidos pelo JOIN na listagem
    private String livroTitulo;
    private LocalDate dataEmprestimo;
    private LocalDate dataDevolucao;
    private String status;

    public Emprestimo(int leitorCodigo, int livroCodigo) {
        this.leitorCodigo = leitorCodigo;
        this.livroCodigo = livroCodigo;
    }

    public int getCodigo() { return codigo; }
    public void setCodigo(int codigo) { this.codigo = codigo; }
    public int getLeitorCodigo() { return leitorCodigo; }
    public int getLivroCodigo() { return livroCodigo; }
    public String getLeitorNome() { return leitorNome; }
    public void setLeitorNome(String leitorNome) { this.leitorNome = leitorNome; }
    public String getLivroTitulo() { return livroTitulo; }
    public void setLivroTitulo(String livroTitulo) { this.livroTitulo = livroTitulo; }
    public LocalDate getDataEmprestimo() { return dataEmprestimo; }
    public void setDataEmprestimo(LocalDate d) { this.dataEmprestimo = d; }
    public LocalDate getDataDevolucao() { return dataDevolucao; }
    public void setDataDevolucao(LocalDate d) { this.dataDevolucao = d; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}