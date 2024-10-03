package model.character

/**
 * Represents an Abstract Character
 * @param charId the id of the character
 * @param name the name of the character
 * @param hp the hp of the character
 * @param defense the defense of the character
 * @param weight the weight of the character
 */
abstract class AbstractCharacter(private val charId: String, private val name: String, private var hp: Int, private val defense: Int, private val weight: Int) extends ICharacter {

  override def id: String = charId

  override def getName: String = name

  override def getHp: Int = hp

  override def setHp(newHp: Int): Unit = {
    if (newHp>=0){
      hp=newHp
    }else{
      hp=0
    }
    
  }

  override def getDefense: Int = defense

  override def getWeight: Int = weight
  
  
  

}
