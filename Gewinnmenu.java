import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

public class Gewinnmenu extends World
{

    /**
     * Es wird das Gewinnmenu gespawnt.
     */
    public Gewinnmenu()
    {    
        super(800, 800, 1); 
    }
    
    /**
     * Falls das Gewinnmenu angeklickt wird, startet das Spiel neu.
     */
    MouseInfo mouseInfo = Greenfoot.getMouseInfo();
    
    public void act()
    {
        mouseInfo = Greenfoot.getMouseInfo();
        if(Greenfoot.getMouseInfo() != null) {
            if(Greenfoot.mouseClicked(null)) 
            {
                MoleWorld moleWorld = new MoleWorld();
                Greenfoot.setWorld(moleWorld);
            }
        }
    }
    
    
}
