import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)
import java.util.List;
import java.util.ArrayList;
/**
 * Die number zeigt ob sich in ihrem Umkreis(3x3) ein mole versteckt.
 * 
 * @author (0le & Til0) 
 * @version (v.1 07.03.2020)
 */
public class number extends Actor
{

    /**
     * Es wird countandsetPicture() in einer Schleife ausgeführt wenn auf Run
     * gedrückt wird.
     */
    public void act() 
    {
        countandsetPicture();
    }
    
    /**
     * countandsetPicture() zählt die moles in einen 3x3 Feld(ohne das Feld auf
     * dem die Number liegt) und zeigt demnach eine andere Nummer.
     */
    public void countandsetPicture()
    {
        
        int num=0; //num wird initialisiert. num speichert die mole Anzahl.
        
        for(int dx = -1; dx <=1;dx=dx+1)
        {
            for(int dy = -1;dy <= 1; dy=dy+1)
            {
                if(getOneObjectAtOffset(dx, dy, mole.class) != null)
                {
                    num=num+1;
                }
            }
        }
        
        
        /**
         * Wenn kein mole gezählt wurde löscht sich die number.
         */
        
        if(num==0)
        {
            getWorld().removeObject(this);
        }
        
        
        /**
         * Wenn moles gezählt wurden, ändert sich das Bild zu der Anzahl 
         * der moles die gezählt wurden. Wenn z.B. 2 moles gezählt 
         * wurden ändert sich das Bild zu einer 2.
         */
        else
        {
            setImage(new greenfoot.GreenfootImage(num + ".png"));
        }
    }

    
    

    
   

}
