import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)


public class sword extends Actor
{
    /**
     * Wenn das sword angeklickt wird, wird es durch ein tile ersetzt.
     */ 
    public void act() 
    {
        if(Greenfoot.mouseClicked(this))
        {
            getWorld().addObject(new tile(), getX(),getY());
            getWorld().removeObject(this);
        }
    }    
}
