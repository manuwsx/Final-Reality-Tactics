package model.patterns.characters

import model.character.ICharacter
import model.character.playable.magic.{BlackMage, WhiteMage}
import model.patterns.potions.{HealingPotionFactory, MagicForcePotionFactory, ManaPotionFactory}
import model.patterns.weapons.{BowFactory, StaffFactory, WandFactory}

import scala.collection.mutable


/**
 * Represents a factory for white mages
 */
class WhiteMageFactory extends ICharacterFactory {
  /**
   * Indicates the number of the next knight created
   */
  private var number: Int = 1

  /**
   * Factory for bow
   */
  private val bowFact = new BowFactory

  /**
   * Factory for wands
   */
  private val wandFact = new WandFactory

  /**
   * Factory for staves
   */
  private val staffFact = new StaffFactory

  /**
   * Factory for healing Potions
   */
  private val healPotFact = new HealingPotionFactory

  /**
   * Factory for mana Potions
   */
  private val manaPotFact = new ManaPotionFactory

  /**
   * Factory for magic force Potions
   */
  private val magicForcePotFact = new MagicForcePotionFactory


  override def createObject(name: String): ICharacter = {
    val a= new WhiteMage("blackMage".concat(number.toString), name, 350, 40, 30,150, None, mutable.Set(wandFact.createObject("wand"),
      bowFact.createObject("bow"),staffFact.createObject("staff")), mutable.Set(healPotFact.createObject("elixir"), manaPotFact.createObject("ether"), magicForcePotFact.createObject("focusPot")))

    number = number + 1
    a
  }
  
}
