import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Der mole ist der Gegner des Spiels. Die moles ärgern deinen Opa.
 * Daher musst du ihn "vertreiben".
 * 
 * @author (0le & Til0) 
 * @version (v.1 08.03.2020)
 */
public class mole extends Actor
{
    /**
    *Falls ein mole mit einem Anderen überlappt wird einer gelöscht.
    */
    public void act() 
    {
        removeTouching(number.class);
        removeTouching(mole.class);
    }    
}
