package model.character

import api.GameObject

trait ICharacter extends GameObject{
  
  def getName: String
  
  def getHp: Int
  def setHp(newHp: Int): Unit
  
  def getDefense: Int
  
  def getWeight: Int
  
  def getTotalWeight: Int

}
