import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Task1{

    public List<LoanAccount> getOverdueLoans(List<LoanAccount> accounts) {
        // FIX: Initialize the list so result.add() does not throw NullPointerException.
        List<LoanAccount> result = new ArrayList<>();

        for (LoanAccount account : accounts) {
            // FIX: dueDate may be null, so check it before calling before().
            // FIX: Only accounts with an outstanding balance greater than zero are added.
            if (account.getDueDate() != null
                    && account.getDueDate().before(new Date())
                    && account.getOutstandingBalance() > 0) {
                result.add(account);
            }
        }

        return result;
    }
}
