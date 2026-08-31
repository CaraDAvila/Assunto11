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
}
