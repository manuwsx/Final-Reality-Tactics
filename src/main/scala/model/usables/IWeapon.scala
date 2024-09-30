package model.usables

import model.character.IPlayableCharacter

trait IWeapon extends IUsables {

  def getName: String

  def getAtk: Int

  def getWeight: Int

  def getOwner: IPlayableCharacter

  def setOwner(character: IPlayableCharacter): Unit
}
