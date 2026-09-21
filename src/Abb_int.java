public class Abb_int {

    public class No {
        public int dado;
        public No dir, esq;
    }
    public No root =null;

        public No inserir (No p, int info){
            if (p==null){
                p= new No();
                p.dado= info;
                p.dir= null;
                p.esq=null;

            } else if (info<p.dado) {
                p.esq= inserir(p.esq, info);
            }else {
                p.dir=inserir(p.dir, info);
            }
            return p;
        }

        public void mostrarEmOrdem(No p){
            if (p == null) {
                mostrarEmOrdem(p.esq);
                System.out.println(p.dado);
                mostrarEmOrdem(p.dir);
            }
    }
    public int contaNos (No p, int cont){
            if (p!=null){
                cont++;
                cont=contaNos(p.esq, cont);
                cont=contaNos(p.dir, cont);

        }return cont;

    }

    public boolean consulta(No p, int valor) {
        if (p != null) {
            if (p.dado == valor) {
                return true;
            } else if (valor < p.dado) {
                consulta(p.esq, valor);
            } else {
                consulta(p.dir, valor);
            }
        }
        return false;
    }

    public int contaConsulta(No p,int valor, int cont){
        if (p != null) {
            cont++;
            if (p.dado == valor) {
            } else if (valor < p.dado) {
                return contaConsulta(p.esq, valor, cont);
            } else {
                return contaConsulta(p.dir, valor, cont);
            }
        }
            return cont;
    }

    public No remove(No p, int info){
        if (p != null) {
            if (p.dado == info) {
                if (p.esq == null && p.dir==null) {
                    return null;
                }

                if (p.esq == null) {
                    return p.dir;
                }
            }else {
                if (p.dir == null) {
                    return p.esq;
                } else {
                    No aux, ref;
                    ref = p.dir;
                    aux = p.dir;
                    while (aux.esq != null) {
                        ref = p.dir;
                        aux = p.dir;
                        return ref;
                    }
                }
            }
            }else if (info>p.dado){
                p.esq = remove(p.esq, info);
            }else{
                p.dir = remove(p.dir, info);
            }
        return p;
    }

    //integer para voltar como null. abstração
    public Integer encontraMaximo(){
            No aux = root;

            if (aux!=null) {

                while (aux.dir != null) {
                    aux = aux.dir;
                } return aux.dado;
            } else
        return null;
    }

}
