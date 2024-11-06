package api

import model.actions.item.ConsumePotion
import model.character.npc.Enemy
import model.character.playable.magic.{BlackMage, WhiteMage}
import model.character.playable.physical.{Archer, Knight, Thief}

trait Target extends GameObject {

  /**
   * Applies the effect of an attack executed by an enemy
   * @param source The source of the action
   */
  def attackExecuteByEnemy(source: Enemy): Unit

  /**
   * Applies the effect of an attack executed by an Archer
   * @param source The source of the action
   */
  def attackExecuteByArcher(source: Archer): Unit

  /**
   * Applies the effect of an attack executed by a Knight
   * @param source The source of the actio
   */
  def attackExecuteByKnight(source: Knight): Unit

  /**
   * Applies the effect of an attack executed by a Thief
   * @param source The source of the action
   */
  def attackExecuteByThief(source: Thief): Unit

  /**
   * Applies the effect of an attack executed by a Black Mage
   * @param source The source of the action
   */
  def attackExecuteByBlackMage(source: BlackMage): Unit

  /**
   * Applies the effect of an attack executed by a White Mage
   * @param source The source of the action
   */
  def attackExecuteByWhiteMage(source: WhiteMage): Unit


  /**
   * Applies the effects of an Enemy moving to a panel
   * @param source the source of the action
   */
  def moveExecuteByEnemy(source: Enemy): Unit

  /**
   * Applies the effects of a Knight moving to a panel
   * @param source the source of the action
   */
  def moveExecuteByKnight(source: Knight): Unit

  /**
   * Applies the effects of a Thief moving to a panel
   * @param source the source of the action
   */
  def moveExecuteByThief(source: Thief): Unit

  /**
   * Applies the effects of an Archer moving to a panel
   * @param source the source of the action
   */
  def moveExecuteByArcher(source: Archer): Unit

  /**
   * Applies the effects of a Black Mage moving to a panel
   * @param source the source of the action
   */
  def moveExecuteByBlackMage(source: BlackMage): Unit

  /**
   * Applies the effects of a White Mage moving to a panel
   * @param source the source of the action
   */
  def moveExecuteByWhiteMage(source: WhiteMage): Unit

  /**
   * Applies the effects of a Knight equipping a weapon
   * @param source the source of the action
   */
  def equipExecuteByKnight(source: Knight): Unit

  /**
   * Applies the effects of an Archer equipping a weapon
   * @param source the source of the action
   */
  def equipExecuteByArcher(source: Archer): Unit

  /**
   * Applies the effects of a Thief equipping a weapon
   * @param source the source of the action
   */
  def equipExecuteByThief(source: Thief): Unit

  /**
   * Applies the effects of a Black Mage equipping a weapon
   * @param source the source of the action
   */
  def equipExecuteByBlackMage(source: BlackMage): Unit

  /**
   * Applies the effects of a White Mage equipping a weapon
   * @param source the source of the action
   */
  def equipExecuteByWhiteMage(source: WhiteMage): Unit

  /**
   * Applies the effects of a White Mage healing an ally
   * @param source the source of the action
   */
  def healExecuteByWhiteMage(source: WhiteMage): Unit

  /**
   * Applies the effect of a Black Mage casting thunder on an enemy
   * @param source the source of the action
   */
  def thunderExecuteByBlackMage(source: BlackMage): Unit

  /**
   * Applies the effect of a Black Mage casting comet on a panel
   * @param source the source of the action
   */
  def cometExecuteByBlackMage(source: BlackMage): Unit

  /**
   * Applies the effects of a White Mage using
   * @param source the source of the action
   */
  def purificationExecuteByWhiteMage(source: WhiteMage): Unit

  /**
   * Applies the effects of a Knight drinking a potion
   * @param source the source of the action
   * @param action the action that is executed
   */
  def consumePotionExecuteByKnight(source: Knight, action: ConsumePotion): Unit

  /**
   * Applies the effects of an Archer drinking a potion
   * @param source the source of the action
   * @param action the action that is executed
   */
  def consumePotionExecuteByArcher(source: Archer, action: ConsumePotion): Unit

  /**
   * Applies the effects of a Thief drinking a potion
   * @param source the source of the action
   * @param action the action that is executed
   */
  def consumePotionExecuteByThief(source: Thief, action: ConsumePotion): Unit

  /**
   * Applies the effects of a Black Mage drinking a potion
   * @param source the source of the action
   * @param action the action that is executed
   */
  def consumePotionExecuteByBlackMage(source: BlackMage, action: ConsumePotion): Unit

  /**
   * Applies the effects of a White Mage drinking a potion
   * @param source the source of the action
   * @param action the action that is executed
   */
  def consumePotionExecuteByWhiteMage(source: WhiteMage, action: ConsumePotion): Unit 
}
