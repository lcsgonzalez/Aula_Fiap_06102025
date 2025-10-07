public class NomeDuplicadoException extends Exception{
    NomeDuplicadoException(String nome){
        System.out.println("O Nome " + nome + " é duplicado");
    }
}
