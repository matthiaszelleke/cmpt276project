package com.sfu.group4.Entity.stationary;

import com.sfu.group4.Entity.moving.Player;
import com.sfu.group4.main.Sound;

import java.awt.*;

/**
 * An interface for entities that interact with the player.
 */
public interface Interacts {
    void interact(Player player, Sound sound);
}