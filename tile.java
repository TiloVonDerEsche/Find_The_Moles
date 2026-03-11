import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)


public class tile extends Actor
{    
    
    public int molecounter = 24; //da 24 moles gespawnt wurden
    
    public void act() 
    {

        getWorld().showText("Moles left: "+molecounter, 15, 0);
        
        /**
         * Wenn das tile mit Linksklick angeklickt wird löscht es sich und wenn
         * sich unter dem tile ein mole versteckt hat  endet das Spiel.
         * Wenn das tile mit Rechtsklickt angeklickt wird, wird ein sword
         * platziert.
         */
        
        MouseInfo m = Greenfoot.getMouseInfo();

        if(Greenfoot.mouseClicked(this))
        {
            
            if(m.getButton()==1) //linke Maustaste
            {
                if(foundMole() == true) // " Bombe ausgelöst"
                {
                    
                    
                    Verliermenu verliermenu = new Verliermenu(); //Es wird der
                    Greenfoot.setWorld(verliermenu); //Verlier-Screen gezeigt
                }
                getWorld().removeObject(this);
            }
            
            if(m.getButton()==3) //rechte Maustaste
            {
                getWorld().addObject(new sword(), getX(),getY());
                getWorld().removeObject(this);
                
                molecounter --;
            }
           
        }
    
        /**
         * Es wird in tileinfo reingeschrieben wie viele tiles, swords und
         * borders in einem 3x3 Feld(außer vom Feld des Ausführers (also 8 
         * Felder)) vom Ausführer sind.
         */
        try //Hier muss try verwendet werden, da die number eventuell schon 
            //deleted wurde.
        {
            if(foundNumber() == false && foundMole()  == false )
            {
                
                int tileinfo=0; //Es wird tileinfo initialisiert.
                
                for(int dx = -1; dx <=1;dx=dx+1)
                {
                    for(int dy = -1;dy <= 1; dy=dy+1)
                    {
                        if(getOneObjectAtOffset(dx, dy, tile.class) != null)
                        {
                            tileinfo=tileinfo+1;
                        }
                        
                        if(getOneObjectAtOffset(dx, dy, border.class) != null)
                        {
                            tileinfo=tileinfo+1;
                        }
                        
                        if(getOneObjectAtOffset(dx, dy, sword.class) != null)
                        {
                            tileinfo=tileinfo+1;
                        }
                    }
                }
                
                /**
                 * Falls tileinfo kleiner als 8 ist, wird der Ausführer 
                 * gelöscht.
                 */
                if(tileinfo < 8)
                {
                    getWorld().removeObject(this);
                }
                }
           }
           
        /**
         * Falls die number schon deleted wurde und nochmal probiert wird zu
         * deleten wird der "Fehler" ignoriert.
         */
        
        catch(IllegalStateException e)
        {
            
        }
    
    }
    public boolean foundMole()
    {
        /**
         * Die Methode guckt ob ein Maulwurf an den Koordinaten des Ausführers
         * ist.
         */
        Actor mole = getOneObjectAtOffset(0, 0, mole.class);
        return mole != null;
    }
    
    public boolean foundNumber()
    {
        /**
         * Die Methode guckt ob ein Maulwurf an den Koordinaten des Ausführers
         * ist.
         */
        Actor number = getOneObjectAtOffset(0, 0, number.class);
        return number != null;
    }
}
