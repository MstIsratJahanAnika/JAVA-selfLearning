/*
* unidirectional association - one class is aware of another
* */

//class is a datatype- can be used as a datatype
class LibraryCard{
    int cardNum;
    LibraryCard(int num) //single param constructor
    {
        cardNum = num;
    }
}

class Student
{
    String name;
    LibraryCard card; //Student knows the Library class(aware of)
    Student(String name, LibraryCard card){ //2 param - constructor
        this.name = name;
        this.card = card;
    }

    void showCard()
    {
        System.out.println(name+" has card number "+ card.cardNum); //access cardNum in LibraryCard through card
    }
}
public class unidirectionalAssociation {
    public static void main(String[] args)
    {
        LibraryCard card = new LibraryCard(101);
        Student s = new Student("anika", card);
        s.showCard();
    }
}
