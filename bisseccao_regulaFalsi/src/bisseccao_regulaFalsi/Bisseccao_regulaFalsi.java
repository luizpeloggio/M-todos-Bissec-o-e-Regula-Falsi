package bisseccao_regulaFalsi;

import java.util.Scanner;

public class Bisseccao_regulaFalsi{

public static double funcao(double x) {
	return  Math.exp(x) - 3 * Math.pow(x, 2);
}





	public static void main(String[] args) {
		double e = 0.001;
		int op;
		double resultadoPM, pontoMedio, x1, x2, resultadoX1, resultadoX2, a, b, resA, resB, xk, aux, fxk;
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Selecione 1-Bissecção e 2-Regula Falsi");
		op = sc.nextInt();
		switch(op){
			case 1:
				System.out.println("Digite o primeiro valor do intervalo");
				x1 =sc.nextDouble();
				System.out.println("Digite o segundo valor do intervalo");
				x2 = sc.nextDouble();
				
				resultadoX1 = funcao(x1);
				System.out.printf("Função do primeiro intervalo: %.2f \n", resultadoX1);
				resultadoX2 = funcao(x2);
				System.out.printf("Função do segundo intervalo: %.2f \n", resultadoX2);
				
				if((resultadoX1 * resultadoX2)<0) {

					if((x1-x2)<e) {
						System.out.println("Escolha qualquer intervalo");
					}
					
						
						
						while(Math.abs(x2-x1)>e) {
							pontoMedio = (x1 + x2)/2;
							System.out.printf("ponto medio: %.2f \n",pontoMedio);
							
							resultadoPM = funcao(pontoMedio);
							System.out.printf("Resultado da função do ponto medio: %.2f \n",resultadoPM);
							
							

							if(resultadoX1 * resultadoPM < 0) {
								
								x2 = pontoMedio;
								resultadoX2 = resultadoPM;
								 
							}else{
								resultadoX1 = resultadoPM;
								x1 = pontoMedio;
								
							}
							
							System.out.printf("Raiz aproximada: %.2f \n",pontoMedio);

						}
							
					
				}else {
					System.out.println("Não tem raiz ou não há garantia \n");
				}
				break;
			
			case 2:
				System.out.println("Digite o valor de a:\n");
				a = sc.nextDouble();
				System.out.println("Digite o valor de b:\n");
				b = sc.nextDouble();
				
				resA = funcao(a);
				System.out.printf("Função de a: %.2f\n", resA);

				resB = funcao(b);
				System.out.printf("Função de b: %.2f\n", resB);

				if((resA * resB)<0) {
					if((Math.abs(b-a))<e) {
						System.out.println("Escolha qualquer valor para raiz no intervalo de A e B");
						
					}
					
					while((Math.abs(b-a))>e) {
						
						aux = resA;
						System.out.printf("aux: %.2f\n", aux);
						xk = ((a*resB)-(b*resA))/(resB-resA);
						System.out.printf("Xk+1: %.2f \n",xk);
						fxk = funcao(xk);
						System.out.printf("Função de Xk+1: %.2f\n",fxk);
						
						if(Math.abs(fxk)<e) {
							System.out.printf("A raiz é o próprio Xk+1: %.2f\n",xk);
							break;
						}
						
						if(resA * fxk < 0) {
                            b = xk;
                            resB = fxk;
                        } else {
                            a = xk;
                            resA = fxk;
                        }
						
						
						
					}
					
				}else {
					System.out.println("Digite o valor de a:\n");
					a = sc.nextDouble();
					System.out.println("Digite o valor de b:\n");
					b = sc.nextDouble();
				}
				break;
			
			default:
				
				break;
			
		}
		
		
		
		
		
		sc.close();
		
	}
}


