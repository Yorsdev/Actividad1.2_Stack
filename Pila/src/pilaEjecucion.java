public class pilaEjecucion {

    private final ArrayList<String> stackList;
    public Pila() {
        this.stackList = new ArrayList<>();
    }

    public void push(String value) {

        stackList.add(value);
    }

    public String pop() {
        if (isEmpty()) {
            System.out.println("Stack is empty. Cannot pop.");
            return null;

        } else {
            String value = stackList.remove(stackList.size() - 1);
            //stackList.removeLast();
            return value;
        }
    }

    public String peek() {
        if (!isEmpty()) {
            //return stackList.getLast();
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
        if (isEmpty()) {return "[]";}
        StringBuilder sb = new StringBuilder("[");
        for (int i = stackList.size() - 1; i >= 0; i--) {
            sb.append("\"").append(stackList.get(i)).append("\"");
            if (i > 0) sb.append(", ");
        }
        return sb.append("] <- cima").toString();
    }


}
