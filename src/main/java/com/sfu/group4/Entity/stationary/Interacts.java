package com.sfu.group4.Entity.stationary;

import com.sfu.group4.Entity.moving.Player;
import com.sfu.group4.main.Sound;

/**
 * An interface for entities that interact with the player.
 */
public interface Interacts {
    /**
     * This method is called when the player interacts with the entity.
     * @param player The player instance.
     * @param sound The sound instance.
     */
    void interact(Player player, Sound sound);
}