package controller;

public class Controller {
    public double total = 0.0;
    public double fractionSum(double num) {

                                            /*
                                                    CONDIÇÃO DE PARADA:
                                                        caso o valor do usuário chegue a 1, o método retorna 1 + o total de todas as divisões.

                                                    RELAÇÃO DE CHAMADA DOS PASSOS:
                                                        variável "total" é acrescido em 1 dividido pelo valor do usuário. Em seguida, o método é
                                                            invocado novamente com o valor do usuário decrementado em 1. 
                                            */

        if (num == 1) {
            return 1 + total;
        }
        total += 1/num;
        return fractionSum(--num);
    }
}
