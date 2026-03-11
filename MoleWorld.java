import greenfoot.*;  // imports Actor, World, Greenfoot, GreenfootImage
import java.util.Random;
import java.awt.Color;

public class MoleWorld extends World
{

    public MoleWorld() 
    {
        /**
         * Es wird eine Welt mit den Maßen 18x18 Feldern
         * mit einer Feldgröße von 50 Pixeln gespawnt.
         */
        super(18, 18, 50);
        
        /**
         * Es wird die Welt mit Actors gefüllt.
         */
        populateWorld();

    }
    
    
    
    public void act()
    {   
        /**
         *  Win Bedingung: Wenn auf jedem Mole ein Schwert ist und
         *  keine Felder mehr vorhanden sind, wir das Gewinnmenu gezeigt.
         */
        if (getObjects(sword.class).size() == getObjects(mole.class).size() && getObjects(tile.class).size() == 0)
        {
            Gewinnmenu gewinnmenu = new Gewinnmenu();
            Greenfoot.setWorld(gewinnmenu);
        }
        
        
    }

    /**
     * populateWorld() erzeugt die Objekte für den Start des Spiels.
     */
    public void populateWorld()
    {
        /**
         * Es wird die Border gespawnt(Die Border verhindert einen Bug/Fehler 
         *  von der tile Klasse)
         */
        
        int dx = 0; //Die Variablen werden initiaisiert.
        int dy = 0;
        
        for(int i=0;i<18;i=i+1) //oberer Rand wird gespawnt
        {
            addObject(new border(),dx,dy);
            dx++;

        }
        
        dx = 0; //Die Variablen werden für den linken Rand neu eingestellt.
        dy = 1;
        
        for(int i=0;i<17;i=i+1) //linker Rand wird gespawnt
        {
            addObject(new border(),dx,dy);
            dy++;

        }
        
        dx = 1; //Die Variablen werden für den unteren Rand neu eingestellt.
        dy = 17;
        
        for(int i=0;i<17;i=i+1) //unterer Rand wird gespawnt
        {
            addObject(new border(),dx,dy);
            dx++;

        }
        
        dx = 17; //Die Variablen werden für den rechten Rand neu eingestellt.
        dy = 1;
        
        for(int i=0;i<16;i=i+1) // rechter Rand wird gespawnt
        {
            addObject(new border(),dx,dy);
            dy++;

        }
            
        

        /**
         * Es werden 24 Moles an zufälligen Positionen im Spielfeld(16x16)
         * gespawnt
         */
        
        // "getRandomNumer(16)+1" da die Moles im Spielfeld und nicht im
        // Rand gespawnt werden soll
        
        /**
         * molecounter zählt die moles.
         */
        
         
        
        for(int i=0;i<24;i=i+1)
        {
            addObject(new mole(), Greenfoot.getRandomNumber(16)+1,Greenfoot.getRandomNumber(16)+1);
            
        }
        
        
        /**
         * Es wird ein 16x16 Feld aus Nummern gespawnt.
         */
        
        int xx = 1; //Es werden xx und yy initialisiert.
        int yy = 1;
        
        for(int i=0;i<16*16;i=i+1)
        {
            /**
             * Es wird eine Nummer an der Stelle x,y erschaffen
             * und in die nächste Spalte gegangen
             */
            
            addObject(new number(), xx, yy);
            xx=xx+1;
            
            /**
             * Wenn eine Nummer in der letzten Zeile platziert
             * wurde,springt die Schleife in die nächste Zeile
             * und in die erste Spalte.
             */
            
            if (xx == 17)
            {
                yy=yy+1;
                xx=xx-16;
            }
        }
        
        
        /**
         * Es wird ein 16x16 Feld aus tiles gespawnt.
         */
        
        int x;
        x = 1;
        int y;
        y = 1;
        
        for(int i=0;i<16*16;i=i+1)
        {
            /**
             * Es wird ein tile an der Stelle x,y erschaffen
             * und in die nächste Spalte gegangen.
             */
            
            addObject(new tile(), x, y);
            x=x+1;
            
            /** Wenn ein tile in der letzten Zeile platziert
             *  wurde,springt die Schleife in die nächste Zeile
             *  und in die erste Spalte
             */
            
            if (x == 17)
            {
                y=y+1;
                x=x-16;
            }
        }
    }
}