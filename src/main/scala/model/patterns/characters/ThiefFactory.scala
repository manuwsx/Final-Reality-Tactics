package model.patterns.characters

import model.character.ICharacter
import model.character.playable.physical.Thief
import model.patterns.potions.HealingPotionFactory
import model.patterns.weapons.{DaggerFactory, SwordFactory}

import scala.collection.mutable

/**
 * Represents a factory for thieves
 */
class ThiefFactory extends ICharacterFactory {

  /**
   * Indicates the number of the next knight created
   */
  private var number: Int = 1
  
  /**
   * Factory for dagger
   */
  private val daggerFact = new DaggerFactory

  /**
   * Factory for swords
   */
  private val swordFact = new SwordFactory

  /**
   * Factory for healing Potions
   */
  private val healPotFact = new HealingPotionFactory


  override def createObject(name: String): ICharacter = {
    val a= new Thief("archer".concat(number.toString), name, 200, 40, 20, None, mutable.Set(swordFact.createObject("sword"),
      daggerFact.createObject("dagger")), mutable.Set(healPotFact.createObject("elixir")))

    number = number + 1
    a
  }
}
