package model.character

abstract class AbstractCharacter(val charId: String, val name: String, var hp: Int, val defense: Int, val weight: Int) extends ICharacter {

  override def id: String = charId

  override def getName: String = name

  override def getHp: Int = hp

  override def setHp(newHp: Int): Unit = {
    hp=newHp
  }

  override def getDefense: Int = defense

  override def getWeight: Int = weight
  
  
  

}
