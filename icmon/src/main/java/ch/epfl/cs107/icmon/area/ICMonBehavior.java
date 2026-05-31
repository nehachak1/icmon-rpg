package ch.epfl.cs107.icmon.area;

import ch.epfl.cs107.icmon.handler.ICMonInteractionVisitor;
import ch.epfl.cs107.play.areagame.actor.Interactable;
import ch.epfl.cs107.play.areagame.area.AreaBehavior;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.window.Window;


/**
 * Responsible for defining and managing the behavior of cells within an area.
 */
public final class ICMonBehavior extends AreaBehavior {

    /**
     * Default ICMonBehavior Constructor
     *
     * @param window (Window), not null
     * @param name   (String): Name of the Behavior, not null
     */
    public ICMonBehavior(Window window, String name) {
        super(window, name);
        int height = getHeight();
        int width = getWidth();
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                ICMonCellType color = ICMonCellType.toType(getRGB(height - 1 - y, x));
                setCell(x, y, new ICMonCell(x, y, color));
            }
        }
    }

    /**
     * Selection of motions the character can follow based on the cell type provided
     */
    public enum AllowedWalkingType {
        NONE,
        SURF,
        FEET,
        ALL
    }

    /**
     * Selection of all the cell types provided in the game
     */
    public enum ICMonCellType {
        NULL(0, AllowedWalkingType.NONE),
        WALL ( -16777216 , AllowedWalkingType.NONE),
        BUILDING ( -8750470 , AllowedWalkingType.NONE),
        INTERACT (-256, AllowedWalkingType.NONE),
        DOOR ( -195580 , AllowedWalkingType.ALL),
        INDOOR_WALKABLE (-1, AllowedWalkingType.FEET),
        OUTDOOR_WALKABLE ( -14112955 , AllowedWalkingType.FEET),
        WATER ( -16776961 , AllowedWalkingType.SURF),
        GRASS ( -16743680 , AllowedWalkingType.FEET);

        final int type;
        public final AllowedWalkingType isWalkable;

        ICMonCellType(int type, AllowedWalkingType isWalkable) {
            this.type = type;
            this.isWalkable = isWalkable;
        }

        /**
         * Converts an integer value representing a color type into the corresponding ICMonCellType enum above.
         * @param type = integer number of cell type
         * @return ICMonCellType
         */
        public static ICMonCellType toType(int type) {
            for (ICMonCellType ict : ICMonCellType.values()) {
                if (ict.type == type)
                    return ict;
            }
            // When you add a new color, you can print the int value here before assign it to a type
            System.out.println(type);
            return NULL;
        }
    }

    /**
     * Cell adapted to the ICMon game
     */
    public class ICMonCell extends AreaBehavior.Cell {
        /// Type of the cell following the enum
        public final ICMonCellType type;

        /**
         * Default ICMonCell Constructor
         *
         * @param x    (int): x coordinate of the cell
         * @param y    (int): y coordinate of the cell
         * @param type type of Cell - walkable, surfable etc...
         */
        public ICMonCell(int x, int y, ICMonCellType type) {
            super(x, y);
            this.type = type;
        }

        /**
         * If possible to leave the area or not
         * @param entity (Interactable), not null - referencing to door
         */
        @Override
        protected boolean canLeave(Interactable entity) {
            return true;
        }

        @Override
        protected boolean canEnter(Interactable entity) {
            if (type.isWalkable == AllowedWalkingType.NONE) {
                return false;
            }

            for (Interactable possibleEntity : entities) {
                 if (possibleEntity.takeCellSpace()) {
                     return false;
                 }
            }
            return true;
        }
        @Override
        public boolean isCellInteractable() {
            return true;
        }

        @Override
        public boolean isViewInteractable() {
            return false;
        }
        @Override
        public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction) {
            ((ICMonInteractionVisitor) v).interactWith(this, isCellInteraction);
        }


    }
}
