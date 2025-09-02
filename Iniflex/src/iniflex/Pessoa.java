package iniflex;

import java.time.LocalDate;

public class Pessoa {
	
	private final String nome;
	private final LocalDate nascimento;
	
	public Pessoa(String nome, LocalDate nascimento) {
		this.nome = nome;
		this.nascimento = nascimento;
	}
	
	public String getNome() {
		return this.nome;
	}
	
	public LocalDate getNascimento() {
		return this.nascimento;
	}
	
	public String getNascimentoFormatado() {
		return String.format("%02d/%02d/%d", this.nascimento.getDayOfMonth(), this.nascimento.getMonthValue(), this.nascimento.getYear());
	}
	
	public int getIdade() {
		int idade;
		if (this.nascimento.getMonthValue() > LocalDate.now().getMonthValue()) {
			idade = (LocalDate.now().compareTo(this.nascimento)) - 1;
		}
		else if (this.nascimento.getMonthValue() == LocalDate.now().getMonthValue() &&
				this.nascimento.getDayOfMonth() > LocalDate.now().getDayOfMonth()) {
			idade = (LocalDate.now().compareTo(this.nascimento)) - 1;
		}
		else {
			idade = (LocalDate.now().compareTo(this.nascimento));
		}
		return idade;
	}
}
