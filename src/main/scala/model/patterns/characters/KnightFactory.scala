package model.patterns.characters

import model.character.ICharacter
import model.character.playable.physical.Knight
import model.patterns.potions.HealingPotionFactory
import model.patterns.weapons.{BowFactory, DaggerFactory, SwordFactory}

import scala.collection.mutable


/**
 * Represents a factory for knights
 */
class KnightFactory extends ICharacterFactory {

  /**
   * Indicates the number of the next knight created
   */
  private var number: Int = 1

  /**
   * Factory for bows
   */
  private val bowFact = new BowFactory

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
    val a=new Knight("archer".concat(number.toString), name, 400, 50, 50, None, mutable.Set(bowFact.createObject("bow"), swordFact.createObject("sword"),
      daggerFact.createObject("dagger")), mutable.Set(healPotFact.createObject("elixir")))

    number = number + 1
    a
  }

}
