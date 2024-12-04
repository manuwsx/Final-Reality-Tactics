package model.patterns.characters

import model.character.ICharacter
import model.character.playable.physical.Archer
import model.patterns.characters.ICharacterFactory
import model.patterns.potions.HealingPotionFactory
import model.patterns.weapons.{BowFactory, IWeaponFactory, SwordFactory, WandFactory}

import scala.collection.mutable

/**
 * Represents a factory for archers
 */
class ArcherFactory extends ICharacterFactory {

  /**
   * Indicates the number of the next archer created
   */
  private var number: Int= 1

  /**
   * Factory for bows
   */
  private val bowFact= new BowFactory

  /**
   * Factory for wands
   */
  private val wandFact= new WandFactory

  /**
   * Factory for swords
   */
  private val swordFact= new SwordFactory

  /**
   * Factory for healing Potions
   */
  private val healPotFact= new HealingPotionFactory
  

  override def createObject(name: String): ICharacter = {
    val a=new Archer("archer".concat(number.toString), name, 300, 30, 30, None, mutable.Set(bowFact.createObject("bow"),swordFact.createObject("sword"),
      wandFact.createObject("wand")), mutable.Set(healPotFact.createObject("elixir")))
      
    number=number+1
    a
  }

}
