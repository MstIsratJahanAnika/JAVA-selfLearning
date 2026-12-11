class Teacher
{
    String name;
    Classroom classroom; // a variable in datatype 'Classroom'
    Teacher(String name){
        this.name = name;
    }
}

class Classroom{
    int roomNum;
    Teacher teacher; //a variable in datatype 'Teacher'
    Classroom(int room)
    {
        this.roomNum = room;
    }
}


public class bidirectionalAssociation {
    public static void main(String[] args){
        Teacher t = new Teacher("Safwan");

        Classroom cr = new Classroom(320);
        t.classroom = cr; //classroom variable in Teacher class
        cr.teacher = t; // teacher variable in Classroom class
        System.out.println(t.name+ " teaches in room "+ cr.roomNum);
    }
}

