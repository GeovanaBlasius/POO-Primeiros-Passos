public class pessoa {
        private String nome;
        private String sobrenome;

        public pessoa(String nome, String sobrenome) {
            this.nome = nome;
            this.sobrenome = sobrenome;
        }

        public String getNomeCompleto() {
            return nome + " " + sobrenome;
        }
    }

