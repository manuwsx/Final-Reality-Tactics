package model.character.npc

import api.Target
import model.actions.IAction
import model.actions.normal.{Attack, Move}
import model.character.AbstractCharacter
import model.character.npc.INpc
import model.character.playable.magic.{BlackMage, WhiteMage}
import model.exceptions.{AliveException, HealException, HpException, ManaException, TargetException}
import spray.json.JsObject
import util.SprayJson.{JsArr, JsObj, given_Conversion_String_JsVal}

/**
 * Represents an Enemy
 * @param charId the id of the enemy
 * @param name the name of the enemy
 * @param hp the hp of the enemy
 * @param atk the atk of the enemy
 * @param defense the defense of the enemy
 * @param weight the weight of the enemy
 */
class Enemy(charId: String, name: String, hp: Int,private val atk: Int, defense: Int, weight: Int) extends AbstractCharacter(charId, name, hp, defense, weight) with INpc{


  //enemigo solo puede moverse y atacar
  var actions: List[IAction] = List(new Move("moverse"), new Attack("atacar"))

  override def getMaxHp: Int = hp


  override def getAtk: Int= atk

  override def toJson: JsObject = {
    JsObj(
      "id" -> charId,
      "attributes" -> JsArr(
        JsObj("name" -> "name", "value" -> name),
        JsObj("name" -> "hp", "value" -> getHp.toString.concat("/").concat(getMaxHp.toString)),
        JsObj("name" -> "atk", "value" -> this.getAtk.toString),
        JsObj("name" -> "def", "value" -> this.getDefense.toString),
        JsObj("name" -> "weight", "value" -> this.getWeight.toString)
      ),
      "img" -> (name+".gif")
    )
  }

  override def getTotalWeight: Double = weight

  override def doAction(action: IAction, target: Target): Unit = {
    if (this.getHp <=0){ //una unidad debe tener una cantidad positiva de hp para realizar una accion
      throw new HpException(this)
    }
    val charAction: IAction = findActionById(action.id)
    charAction.executeByEnemy(this,target)
  }

  override def thunderExecuteByBlackMage(source: BlackMage): Unit = {
    if (!this.alive) { //si no esta vivo no se puede atacar
      throw new AliveException(this)
    }
    if (source.getMp <20){
      throw new ManaException(source)
    }
    var spellDamage: Int= source.getWeaponSlot.get.getMagicAtk
    if (source.getBoost){
      spellDamage=(spellDamage*1.5).floor.toInt //
    }
    if ((this.getHp - spellDamage) < 0){ //si al hacer trueno matamos al enemigo (lo dejamos con hp negativo)
      this.setHp(0) //le dejamos con hp 0
    }else{ //sino
      this.setHp(this.getHp- spellDamage) //nuevo hp es igual al antiguo menos el daño del hechizo
    }
    source.setMp(source.getMp-20) //se le quita 20 mp al source
    source.setBoost(false) //se le quita el boost si lo tenia
    if (!this.alive) { //si el trueno mata al enemigo que notifique a sus observers
      this.notifyObservers()
    }
  }

  override def purificationExecuteByWhiteMage(source: WhiteMage): Unit = {
    if (!this.alive) { //si el enemigo esta muerto, no se puede realizar accion sobre el
      throw new AliveException(this)
    }
    if (source.getMp < 25) { //si no hay mana suficiente para castear purificacion, que haya una excepcion
      throw new ManaException(source)
    }
    var spellDamage: Int= (this.getHp*0.15).floor.toInt + (source.getWeaponSlot.get.getMagicAtk/2) //el daño es el 15% de la vida actual  mas la mitad de magic atk
    if (source.getBoost) {
      spellDamage = (spellDamage * 1.5).floor.toInt //
    }
    if (this.getHp-spellDamage<0){//si al hacer purificacion matamos al enemigo (lo dejamos con hp negativo)
      this.setHp(0)
    }else{
      this.setHp(this.getHp- spellDamage) //nuevo hp es igual al antiguo menos el daño del hechizo
    }
    source.setMp(source.getMp-25) //el hechizo cuesta 25 de mana
    source.setBoost(false) //se le quita el boost si lo tenia
    if (!this.alive) { //si la purificacion mata al enemigo que notifique a sus observers
      this.notifyObservers()
    }
  }

  //un enemigo no puede ser curado
  override def healExecuteByWhiteMage(source: WhiteMage): Unit = throw new HealException(this)

  //un enemigo no puede atacar a otro enemigo
  override def attackExecuteByEnemy(source: Enemy): Unit = throw new TargetException

  override def getActions: List[IAction] = actions
}
