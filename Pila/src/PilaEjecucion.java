import java.util.ArrayList;

public class PilaEjecucion {

    private final ArrayList<String> stackList;

    public PilaEjecucion() {
        this.stackList = new ArrayList<>();
    }

    public void push(String value) {
        stackList.add(value);
    }

    public String pop() {
        if (isEmpty()) {
            System.out.println("Pila vacía. No se puede hacer pop.");
            return null;
        } else {
            return stackList.remove(stackList.size() - 1);
        }
    }

    public String peek() {
        if (!isEmpty()) {
            return stackList.get(stackList.size() - 1);
        } else {
            System.out.println("Pila vacía. No se puede hacer peek.");
            return null;
        }
    }

    public boolean isEmpty() {
        return stackList.isEmpty();
    }

    public int size() {
        return stackList.size();
    }

    public void clear() {
        stackList.clear();
    }

    @Override
    public String toString() {
        if (isEmpty()) {
            return "[]";
        }
        StringBuilder sb = new StringBuilder("[");
        for (int i = stackList.size() - 1; i >= 0; i--) {
            sb.append("\"").append(stackList.get(i)).append("\"");
            if (i > 0) sb.append(", ");
        }
        return sb.append("] <- cima").toString();
    }
}
