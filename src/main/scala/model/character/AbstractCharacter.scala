package model.character

import api.Target
import model.actions.IAction
import model.character.npc.Enemy
import model.character.playable.magic.{BlackMage,WhiteMage}
import model.character.playable.physical.{Archer,Thief,Knight}

/**
 * Represents an Abstract Character
 *
 * @param charId the id of the character
 * @param name the name of the character
 * @param hp the hp of the character
 * @param defense the defense of the character
 * @param weight the weight of the character
 */
abstract class AbstractCharacter(protected val charId: String, protected val name: String, protected var hp: Int, protected var defense: Int, protected val weight: Int) extends ICharacter {
  
  
  override def id: String = charId

  override def getName: String = name

  override def getHp: Int = hp

  override def setDefense(newDef: Int): Unit = {
    defense = newDef
  }

  override def setHp(newHp: Int): Unit = {
    if (newHp>=0){
      hp=newHp
    }else{
      hp=hp
    }
    
  }

  override def getDefense: Int = defense

  override def getWeight: Int = weight

  override def findActionById(id: String): IAction = {
    for (a <- actions) {
      if (a.id == id) {
        return a
      }
    }
    null //si no se encuentra la accion por id tirar exception
  }

  override def attackExecuteByEnemy(source: Enemy): Unit = {
    this.setHp(this.getHp-(source.getAtk-this.getDefense)) //nuevo hp es el antiguo - el daño (atk source - def target)
  }

  override def attackExecuteByArcher(source: Archer): Unit = {
    this.setHp(this.getHp - (source.getAtk - this.getDefense)) //nuevo hp es el antiguo - el daño (atk source - def target)
  }

  override def attackExecuteByKnight(source: Knight): Unit = {
    this.setHp(this.getHp - (source.getAtk - this.getDefense)) //nuevo hp es el antiguo - el daño (atk source - def target)
  }

  override def attackExecuteByThief(source: Thief): Unit = {
    this.setHp(this.getHp - (source.getAtk - this.getDefense)) //nuevo hp es el antiguo - el daño (atk source - def target)
  }

  override def attackExecuteByBlackMage(source: BlackMage): Unit = {
    this.setHp(this.getHp - (source.getAtk - this.getDefense)) //nuevo hp es el antiguo - el daño (atk source - def target)
  }

  override def attackExecuteByWhiteMage(source: WhiteMage): Unit = {
    this.setHp(this.getHp - (source.getAtk - this.getDefense)) //nuevo hp es el antiguo - el daño (atk source - def target)
  }
  
  
}
