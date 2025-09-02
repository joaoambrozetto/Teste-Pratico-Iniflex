package iniflex;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;

public class Funcionario extends Pessoa {
	
	private BigDecimal salario;
	private String funcao;
	
	public Funcionario(String nome, LocalDate nascimento, BigDecimal salario, String funcao) {
		super(nome, nascimento);
		this.salario = salario.setScale(2, RoundingMode.HALF_EVEN);
		this.funcao = funcao;		
	}
	
	public BigDecimal getSalario() {
		return this.salario;
		//return NumberFormat.getInstance().format(this.salario);
	}
	
	public String getFuncao() {
		return this.funcao;
	}
	
	public void setSalario(BigDecimal novo_salario) {
		this.salario = novo_salario.setScale(2, RoundingMode.HALF_EVEN);
	}
}
