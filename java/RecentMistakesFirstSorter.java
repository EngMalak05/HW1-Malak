import java.util.List;
import java.util.Comparator;

public class RecentMistakesFirstSorter implements CardOrganizer{

    @Override
    public void organize(List<Card> cards){
        
cards.sort(new Comparator<Card>(){

@Override
public int compare(Card a, Card b){
    boolean aWrong = a.wasLastAnswerIncorrect();
    boolean bWrong = b.wasLastAnswerIncorrect();

    if (aWrong && !bWrong) {
                    return -1; 
                }

     else if (!aWrong && bWrong) {
         return 1;
     }
     else {
        return 0;
             }
        }


      });


    }
}