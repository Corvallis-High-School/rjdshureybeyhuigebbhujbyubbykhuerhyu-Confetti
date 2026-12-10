package edu.corvallis.processing;

public class Confetti {
    // Instance variable: every Confetti object gets its own size
    private int size;
    private int coloR;
    private int coloG;
    private int coloB;
    private int x;
    private int y;

    // TODO: What else does a piece of confetti need to know about itself?
    // Ideas: x, y, speed, color (r, g, b), rotation, drift



    // Constructor: runs once when a new Confetti object is created
    // No parameters: the piece picks its own random size (3 to 15)
    public Confetti() {
        size = (int)(Math.random()*13+3);
        x = (int)(Math.random()*800);
        coloR=(int)(Math.random()*226+30);
        coloG=(int)(Math.random()*226+30);
        coloB=(int)(Math.random()*226+30);
    }

    // Overloaded constructor: the caller chooses the size
    public Confetti(int s) {
        size = s;
    }

    // Getter: lets other classes READ the size
    public int getSize() {
        return size;
    }

    // Setter: lets other classes CHANGE the size
    public void setSize(int s) {
        size = s;
    }

    public float getX() {
        return x;
    }
    public float getY(){
        return y;
    }

    public void fall(){
        if (Math.random()>0.5) {
            y++;
            
        } else {
            if (Math.random()>0.5) {
                x--;
            } else {
                x++;
            }

        }
    }

    public int getcoloR() {
        return coloR;
    }
    public int getcoloG() {
        return coloG;
    }
    public int getcoloB() {
        return coloB;
    }
} // end Confetti class