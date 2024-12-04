package model.patterns.characters

import model.character.ICharacter
import model.character.playable.magic.BlackMage
import model.character.playable.physical.Thief
import model.items.potion.MagicForcePotion
import model.patterns.potions.{HealingPotionFactory, MagicForcePotionFactory, ManaPotionFactory}
import model.patterns.weapons.{DaggerFactory, StaffFactory, WandFactory}

import scala.collection.mutable

/**
 * Represents a factory for black mages
 */
class BlackMageFactory extends ICharacterFactory {

  /**
   * Indicates the number of the next knight created
   */
  private var number: Int = 1

  /**
   * Factory for dagger
   */
  private val daggerFact = new DaggerFactory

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
    val a=new BlackMage("blackMage".concat(number.toString), name, 250, 40, 50,150, None, mutable.Set(wandFact.createObject("wand"),
      daggerFact.createObject("dagger"),staffFact.createObject("staff")), mutable.Set(healPotFact.createObject("elixir"), manaPotFact.createObject("ether"), magicForcePotFact.createObject("focusPot")))
      
    number=number+1
    a
  }
  
}
