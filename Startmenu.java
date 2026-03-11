import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Das Startmenu wird als erstes angezeigt. Es erz‰hlt die Story und erkl‰rt
 * Steuerung.
 * 
 * @author(0le und Til0) 
 * @version(08.03.2020)
 */
public class Startmenu extends World
{


    public Startmenu()
    {    
        /**
         * Das Startmenu wird mit den Maﬂen von dem Bild des Startmenus
         * gespawnt.
         */
        super(960, 456, 1); 

    }
    
    /**
     * Es wird die MouseInfo angefragt und in eine Variable geschrieben.
    */
    MouseInfo mouseInfo = Greenfoot.getMouseInfo();
    
    /**
     * Wenn das Startmenu geklickt wird, wird die MoleWorld gespawnt.
     */
    public void act()
    {
        mouseInfo = Greenfoot.getMouseInfo();
        if(Greenfoot.getMouseInfo() != null)
        {
            if(Greenfoot.mouseClicked(null)) 
            {
                MoleWorld moleWorld = new MoleWorld();
                Greenfoot.setWorld(moleWorld);
            }
        }
    }
    
}
