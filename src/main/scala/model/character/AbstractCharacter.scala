package model.character

import api.Target
import model.actions.IAction
import model.actions.item.ConsumePotion
import model.character.npc.Enemy
import model.character.playable.magic.{BlackMage, WhiteMage}
import model.character.playable.physical.{Archer, Knight, Thief}
import model.exceptions.{ActionException, AliveException, TargetException}
import model.player.IPlayer

import scala.collection.mutable.ListBuffer

/**
 * Represents an Abstract Character
 *
 * @param charId the id of the character
 * @param name the name of the character
 * @param hp the hp of the character
 * @param defense the defense of the character
 * @param weight the weight of the character
 */
abstract class AbstractCharacter(protected val charId: String, protected val name: String, protected var hp: Int, protected var defense: Int, protected val weight: Int) extends  ICharacter {
  
  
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
      hp=0
    }
  }

  override def alive: Boolean = {
    if (this.getHp>0){
      true
    }else{
      false
    }
  }

  override def getDefense: Int = defense

  override def getWeight: Int = weight

  override def findActionById(id: String): IAction = {
    for (a <- getActions) {
      if (a.id == id) {
        return a
      }
    }
      throw new ActionException
  }

  /**
   * Applies the effects of a character attacking another character
   * @param source the source of the action
   */
  private def attackExecuteByChar(source: ICharacter): Unit={
    if (!this.alive) { //si no esta vivo no se puede atacar
      throw new AliveException(this)
    }
    this.setHp(this.getHp - (source.getAtk - this.getDefense)) //nuevo hp es el antiguo - el daño (atk source - def target)
    if (!this.alive) { //si se muere luego de ser atacado, que le notifique a sus observers
      this.notifyObservers()
    }
  }

  //double dispatch de ataques
  override def attackExecuteByEnemy(source: Enemy): Unit = {
    attackExecuteByChar(source)
  }
  override def attackExecuteByArcher(source: Archer): Unit = {
    attackExecuteByChar(source)
  }
  override def attackExecuteByKnight(source: Knight): Unit = {
    attackExecuteByChar(source)
  }
  override def attackExecuteByThief(source: Thief): Unit = {
    attackExecuteByChar(source)
  }
  override def attackExecuteByBlackMage(source: BlackMage): Unit = {
    attackExecuteByChar(source)
  }
  override def attackExecuteByWhiteMage(source: WhiteMage): Unit = {
    attackExecuteByChar(source)
  }

  //excepciones al intentar consumir caracteres como si fueran pociones
  override def consumePotionExecuteByKnight(source: Knight, action: ConsumePotion): Unit = throw new TargetException
  override def consumePotionExecuteByArcher(source: Archer, action: ConsumePotion): Unit =throw new TargetException
  override def consumePotionExecuteByThief(source: Thief, action: ConsumePotion): Unit =throw new TargetException
  override def consumePotionExecuteByBlackMage(source: BlackMage, action: ConsumePotion): Unit =throw new TargetException
  override def consumePotionExecuteByWhiteMage(source: WhiteMage, action: ConsumePotion): Unit =throw new TargetException

  //excepciones al intentar equipar caracteres como si fueran armas
  override def equipExecuteByKnight(source: Knight): Unit = throw new TargetException
  override def equipExecuteByArcher(source: Archer): Unit = throw new TargetException
  override def equipExecuteByThief(source: Thief): Unit = throw new TargetException
  override def equipExecuteByBlackMage(source: BlackMage): Unit =throw new TargetException
  override def equipExecuteByWhiteMage(source: WhiteMage): Unit = throw new TargetException

  //excepciones al intentar moverse hacia un personaje como si fuera un panel
  override def moveExecuteByEnemy(source: Enemy): Unit =throw new TargetException
  override def moveExecuteByKnight(source: Knight): Unit =throw new TargetException
  override def moveExecuteByThief(source: Thief): Unit = throw new TargetException
  override def moveExecuteByArcher(source: Archer): Unit = throw new TargetException
  override def moveExecuteByBlackMage(source: BlackMage): Unit =throw new TargetException
  override def moveExecuteByWhiteMage(source: WhiteMage): Unit = throw new TargetException

  //excepcion al intentar a usar a un personaje como target de comet
  override def cometExecuteByBlackMage(source: BlackMage): Unit = throw new TargetException

  /**
   * List with the observers that look at this object
   */
  private val observers: ListBuffer[IPlayer]= ListBuffer()

  override def attach(observer: IPlayer): Unit = observers += observer

  override def notifyObservers(): Unit = {
    observers.foreach(o => o.update(this))
  }
}
