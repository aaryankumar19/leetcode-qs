import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

class Solution {
    public int countDaysTogether(String arriveAlice, String leaveAlice, String arriveBob, String leaveBob) {

        LocalDate alice1 = LocalDate.of(2026,
            Integer.parseInt(arriveAlice.substring(0, 2)),
            Integer.parseInt(arriveAlice.substring(3, 5)));

        LocalDate alice2 = LocalDate.of(2026,
            Integer.parseInt(leaveAlice.substring(0, 2)),
            Integer.parseInt(leaveAlice.substring(3, 5)));

        LocalDate bob1 = LocalDate.of(2026,
            Integer.parseInt(arriveBob.substring(0, 2)),
            Integer.parseInt(arriveBob.substring(3, 5)));

        LocalDate bob2 = LocalDate.of(2026,
            Integer.parseInt(leaveBob.substring(0, 2)),
            Integer.parseInt(leaveBob.substring(3, 5)));

        LocalDate start = alice1.isAfter(bob1) ? alice1 : bob1;
        LocalDate end = alice2.isBefore(bob2) ? alice2 : bob2;

        if (start.isAfter(end)) {
            return 0;
        }

        return (int) ChronoUnit.DAYS.between(start, end) + 1;
    }
}