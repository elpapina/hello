public class Main {
    public static void main(String[] args) {
        try (Car car = new Car()) {
            car.drive();
        } catch (RuntimeException e) {
        }
    }

    static class Car implements AutoCloseable {

        public void close() {
            System.out.println("Машина закрывается...");
        }

        public void drive() {
            System.out.println("Машина поехала.");
        }
    }

    static boolean getCreditForClient(BankWorker worker, BankClient client) {
        try {
            return worker.checkClientForCredit(client);
        } catch (ProblemWithLawException e) {
            return false;
        } catch (BadCreditHistoryException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }
}


class BankClient {
    String client;

    public BankClient(String client) {
        this.client = client;
    }

    public String getClient() {
        return client;
    }
}

interface BankWorker {
    boolean checkClientForCredit(BankClient client) throws BadCreditHistoryException, ProblemWithLawException;
}

class BankDecisionMaker implements BankWorker {
    @Override
    public boolean checkClientForCredit(BankClient client) throws BadCreditHistoryException,
            ProblemWithLawException {
        if (client.getClient().equals("Tax evader")) {
            throw new ProblemWithLawException();
        }
        if (client.getClient().equals("Have bad credit history")) {
            throw new BadCreditHistoryException();
        }
        return true;
    }

}

class BadCreditHistoryException extends Exception {
    public BadCreditHistoryException() {
        super("Проблемы с банковской историей");
    }
}

class ProblemWithLawException extends Exception {
    public ProblemWithLawException() {
        super("");
    }
}



