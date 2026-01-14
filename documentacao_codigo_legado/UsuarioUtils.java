package documentacao_codigo_legado;

public class UsuarioUtils {
    /**
     * Verifica se o nome do usuário é válido.
     * Um nome válido não pode ser nulo e deve possuir ao menos 3 caracteres.
     *
     * /nome/ - Nome do usuário.
     * /return/ -  true se o nome for válido; false caso contrário.
     */
    public static boolean validarNome(String nome) {
        if (nome == null) {
            return false;
        }
        return nome.trim().length() >= 3;
    }

    /**
     * Verifica se o e-mail informado é válido.
     * O método realiza uma validação simples, verificando a presença
     * do caractere '@' e de um domínio.
     *
     * /email/ - Endereço de e-mail do usuário.
     * /return/ - true se o e-mail for considerado válido; false caso contrário.
     */
    public static boolean validarEmail(String email) {
        if (email == null) {
            return false;
        }
        return email.contains("@") && email.contains(".");
    }

    /**
     * Verifica se a idade informada é válida para cadastro.
     *
     * /idade/ - Idade do usuário.
     * /returnq - true se a idade for maior ou igual a 18; false caso contrário.
     */
    public static boolean validarIdade(int idade) {
        return idade >= 18;
    }

    /**
     * Realiza a validação completa dos dados do usuário.
     * Esse método centraliza as validações básicas utilizadas
     * por sistemas legados de cadastro.
     *
     *  /nome/ - Nome do usuário.
     * /email/ - email E-mail do usuário.
     * /idade/ - Idade do usuário.
     * @return true se todos os dados forem válidos; false caso contrário.
     */
    public static boolean validarUsuario(String nome, String email, int idade) {
        return validarNome(nome) &&
               validarEmail(email) &&
               validarIdade(idade);
    }
}
