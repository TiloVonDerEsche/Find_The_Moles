import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)


public class Verliermenu extends World
{

    /**
     * Es wird das Verliermenu gespawnt.
     */
    public Verliermenu()
    {    
        super(16, 16, 50); 
    }
  
    /**
     * Falls das Verliermenu geklickt wird startet das Spiel neu.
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
