import spark.Spark;
import java.util.*;

public class Main {
    static Map<Integer, String> produtos = new HashMap<>();
    static Map<Integer, String> clientes = new HashMap<>();
    static List<String> vendas = new ArrayList<>();

    public static void main(String[] args) {
        produtos.put(1, "Mouse");
        produtos.put(2, "Teclado");
        clientes.put(1, "Gabriel");
        clientes.put(2, "Ana");

        Spark.get("/produtos", (req, res) -> produtos.toString());
        Spark.get("/clientes", (req, res) -> clientes.toString());

        Spark.post("/vendas", (req, res) -> {
            String cliente = req.queryParams("cliente");
            String produto = req.queryParams("produto");
            vendas.add(cliente + " comprou " + produto);
            return "Venda registrada!";
        });
    }
}