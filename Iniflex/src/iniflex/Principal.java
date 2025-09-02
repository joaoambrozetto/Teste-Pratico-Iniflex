package iniflex;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

// Classe Pessoa com os atributos: nome (String) e data nascimento (LocalDate). [OK]
// Classe Funcionario que estenda a classe Pessoa, com os atributos: salario (Big Decimal) e funcao (String). [OK]
// Deve conter uma classe Principal [OK] para executar as seguintes ações:
// Inserir todos os funcionários, na mesma ordem e informações da tabela; [OK]
// Remover o funcionário "João" da lista; [OK]
// Imprimir todos os funcionarios com todas as suas informações [OK], sendo que:
// informação de data deve ser exibido no formato dd/mm/aaaa; [OK]
// informação de valor numérico deve ser exibida formatado com separador de milhar como ponto e decimal como vírgula; [OK]
// Os funcionários receberam 10% de aumento de salário, atualizar a lista de funcionários com o novo valor; [OK]
// Agrupar funcionários por função em um MAP, sendo a chave a função e o valor a lista de funcionários; [OK]
// Imprimir os funcionários, agrupados por função; [OK]
// Imprimir os funcionários que fazem aniversário no mês 10 e 12; [OK]
// Imprimir o funcionário com a maior idade, exibir os atributos: nome e idade; [OK]
// Imprimir a lista de funcionários por ordem alfabética; [OK]
// Imprimir o total dos salários dos funcionários; [OK]
// Imprimir quantos salários mínimos ganha cada funcionário, considerando que o salário mínimo é R$ 1212,00. [OK]

// [FIX]: ao criar a lista em ordem alfabética, fazer uma cópia. Assim, teremos uma que inicia a ordem de inserção dos dados e outra classificada;


public class Principal {
	
	public static void main(String[] args) {
		
		// Inserir todos os funcionários, na mesma ordem e informações da tabela:
		
		ArrayList<Funcionario> funcionarios = criarLista();
		
		// Remover o funcionário João da lista:
		
		removerFuncionario(funcionarios, "João");
		
		// Imprimir todos os funcionários com suas informações:
		
		imprimirTodos(funcionarios);
		
		// Os funcionários receberam 10% de aumento:
		
		aumentarSalario("10", funcionarios);
		
		// Agrupar funcionários por função em MAPA: chave: função valor: lista de funcionários:
		
		HashMap<String, ArrayList<String>> mapa_funcionarios = mapearFuncionarios(funcionarios);
		
		// Imprimir os funcionários, agrupados por função:
				
		imprimirAgrupado(mapa_funcionarios);
		
		// Imprimir os funcionários que fazem aniversário no mês 10 e 12;
		
		imprimirAniversariantes(funcionarios);
		
		// Imprimir o funcionário com a maior idade, exibindo os atributos: nome, idade

		imprimirMaisVelho(funcionarios);
		
		// Imprimir a lista de funcionários em ordem alfabética;
		
		imprimirOrdemAlfabetica(funcionarios);
		
		// Imprimir o total dos salários dos funcionários
		
		imprimirSalarioTotal(funcionarios);
		
		// Imprimir quantos salários mínimos ganha cada funcionário. SM = 1212,00
		
		imprimirQtdSalariosMinimos(funcionarios);
		
		}
	
	static ArrayList<Funcionario> criarLista() {
		
ArrayList<Funcionario> funcionarios = new ArrayList<Funcionario>();
		
		Funcionario func1 = new Funcionario("Maria", LocalDate.of(2000, 10, 18), new BigDecimal("2009.44"), "Operador");
		funcionarios.add(func1);
		Funcionario func2 = new Funcionario("João", LocalDate.of(1990, 5, 12), new BigDecimal("2284.38"), "Operador");
		funcionarios.add(func2);
		Funcionario func3 = new Funcionario("Caio", LocalDate.of(1961, 5, 2), new BigDecimal("9836.14"), "Coordenador");
		funcionarios.add(func3);
		Funcionario func4 = new Funcionario("Miguel", LocalDate.of(1988, 10, 14), new BigDecimal("19119.88"), "Diretor");
		funcionarios.add(func4);
		Funcionario func5 = new Funcionario("Alice", LocalDate.of(1995, 1, 5), new BigDecimal("2234.68"), "Recepcionista");
		funcionarios.add(func5);
		Funcionario func6 = new Funcionario("Heitor", LocalDate.of(1999, 11, 19), new BigDecimal("1582.72"), "Operador");
		funcionarios.add(func6);
		Funcionario func7 = new Funcionario("Arthur", LocalDate.of(1993, 3, 31), new BigDecimal("4071.84"), "Contador");
		funcionarios.add(func7);
		Funcionario func8 = new Funcionario("Laura", LocalDate.of(1994, 7, 8), new BigDecimal("3017.45"), "Gerente");
		funcionarios.add(func8);
		Funcionario func9 = new Funcionario("Heloísa", LocalDate.of(2003, 5, 24), new BigDecimal("1606.85"), "Eletricista");
		funcionarios.add(func9);
		Funcionario func10 = new Funcionario("Helena", LocalDate.of(1996, 9, 2), new BigDecimal("2799.93"), "Gerente");
		funcionarios.add(func10);
		
		return funcionarios;
	}
	
	static void removerFuncionario(ArrayList<Funcionario> func, String nome) {
		
		for (Iterator<Funcionario> iterator = func.iterator(); iterator.hasNext();) {
			Funcionario value = iterator.next();
			if (value.getNome().equals(nome)) {
				iterator.remove();
				System.out.println("Funcionário " + value.getNome() + " removido da lista." + "\n");
			}
		}
	}
	
	static void imprimirTodos(ArrayList<Funcionario> func) {
		
		System.out.println("Lista de Todos os funcionários:\n");
		
		for (Funcionario f: func) {
			
			System.out.println("Nome: " + f.getNome() + " Nasc: " + f.getNascimentoFormatado() +
					" Salário: " + NumberFormat.getCurrencyInstance().format(f.getSalario()) + " Função: " + f.getFuncao());
			
		}		
		System.out.println("\n");
	}
	
	static void aumentarSalario(String porc_aumento, ArrayList<Funcionario> func) {
		
		BigDecimal aumento = new BigDecimal("1." + porc_aumento);
		
		for (Funcionario f: func) {
			f.setSalario(f.getSalario().multiply(aumento));			
		}
		imprimirTodos(func);
		
	}
	
	static HashMap<String, ArrayList<String>> mapearFuncionarios(ArrayList<Funcionario> func) {
		
		HashMap<String, ArrayList<String>> mapa_funcionarios = new HashMap<>();
		
		for (Funcionario f: func) {
			if (mapa_funcionarios.containsKey(f.getFuncao())) {
				mapa_funcionarios.get(f.getFuncao()).add(f.getNome());
			}
			else {
				ArrayList<String> nomes = new ArrayList<String>();
				nomes.add(f.getNome());
				mapa_funcionarios.put(f.getFuncao(), nomes);
			}
		}		
		
		return mapa_funcionarios;
		
	}
	
	static void imprimirAgrupado(HashMap<String, ArrayList<String>> mapa) {
		
		System.out.println("Funcionários agrupados por função:\n");
		
		for (Map.Entry<String, ArrayList<String>> entry: mapa.entrySet()) {
			System.out.println(entry.getKey() + ":");
			ArrayList<String> value = new ArrayList<String>();
			value = entry.getValue();
			for (int i=0; i < value.size(); i++) {
				System.out.println("    - " + value.get(i));
			}
		}
		System.out.println("\n");
	}
	
	static void imprimirAniversariantes(ArrayList<Funcionario> func) {
		
		System.out.println("Aniversariantes de Outubro e/ou Dezembro:\n");
		
		for (Funcionario f: func) {
			if (f.getNascimento().getMonthValue() == 10 || f.getNascimento().getMonthValue() == 12) {
				System.out.println(f.getNome());
		}
		}
		System.out.println("\n");
	}
	
	static void imprimirMaisVelho(ArrayList<Funcionario> func) {
		
		System.out.println("Funcionário com a maior idade:\n");
		
		Funcionario maisVelho = null;
		
		for (Funcionario f: func) {
			if (maisVelho == null || f.getIdade() > maisVelho.getIdade()) {
				maisVelho = f;
			}
		}
				
		System.out.println("Nome: " + maisVelho.getNome() + " | Idade: " + maisVelho.getIdade() + "\n");
	}
	
	static void imprimirOrdemAlfabetica(ArrayList<Funcionario> func) {
		
		ArrayList<Funcionario> copiaFuncionarios = new ArrayList<Funcionario>(func); // Para não alterar a lista original com a ordem de entrada
		
		System.out.println("Lista de Todos os funcionários, em ordem alfabética:\n");
		
		copiaFuncionarios.sort((a,b) -> a.getNome().compareTo(b.getNome()));
		
		for (Funcionario f: copiaFuncionarios) {
			System.out.println("Nome: " + f.getNome() + " Nasc: " + f.getNascimentoFormatado() +
					" Salário: " + NumberFormat.getCurrencyInstance().format(f.getSalario()) + " Função: " + f.getFuncao());
		}

		System.out.println("\n");
	}
	
	static void imprimirSalarioTotal(ArrayList<Funcionario> func) {
		
		System.out.println("Total de salário pago a todos os colaboradores:\n");
		
		BigDecimal total_salario = new BigDecimal("0.00");
		
		for (Funcionario f: func) {
			total_salario = total_salario.add(f.getSalario());
		}
		
		System.out.println("Total de salário: " + NumberFormat.getCurrencyInstance().format(total_salario) + "\n");
	}
	
	static void imprimirQtdSalariosMinimos(ArrayList<Funcionario> func) {
		
		System.out.println("Salário dos colaboradores, em quantidade de salários mínimos:\n");
		
		BigDecimal salario_minimo = new BigDecimal("1212.00");
		
		for (Funcionario f: func) {
			BigDecimal n_sal = f.getSalario().divide(salario_minimo, 2, RoundingMode.HALF_EVEN);
			System.out.println("Nome: " + f.getNome() + ", Salário: " + n_sal + " salários mínimos.");
		}
		
		
	}
	

}
