package model.items.potion

import model.actions.item.ConsumePotion
import model.character.ICharacter
import model.character.npc.Enemy
import model.character.playable.IPlayableCharacter
import model.character.playable.magic.{BlackMage, IMagicChar, WhiteMage}
import model.character.playable.physical.{Archer, Knight, Thief}
import model.exceptions.{PotionException, PotionInventoryException, TargetException}
import model.items.AbstractItem
import model.items.potion.IPotion
import spray.json.JsObject
import util.SprayJson.{JsObj, given_Conversion_String_JsVal}

/**
 * Represents an Abstract potion
 * @param name the name of the potion
 * @param potId the id of the potion
 */
abstract class AbstractPotion(private val name: String, private val potId: String) extends AbstractItem with IPotion {

  override def getName: String = name

  override def id: String = potId

  override def toJson: JsObject =  {
    JsObj(
      "id" -> potId,
      "name" -> name
    )
  }

  /**
   * Applies the effects of a playable character drinking a healing potion
   * @param source the playable character that drinks the potion
   * @param action the action that is executed
   */
  protected def consumeHealingPotion(source: IPlayableCharacter, action: ConsumePotion): Unit={
    if (!(source.getPotionInventory contains (this))){ //si la pocion que se quiere tomar no esta en el inventario, error
      throw new PotionInventoryException
    }
    val healing: Int = (source.getMaxHp * 0.2).floor.toInt //lo que se cura es el 20% de la vida maxima del personaje
    if (source.getHp + healing > source.getMaxHp) { //si al curar me paso de la vida maxima que me deje en maxHP
      source.setHp(source.getMaxHp)
    } else {
      source.setHp(source.getHp + healing) //nuevo hp = actual + 20% maxHp (piso)
    }
    source.getPotionInventory -= this //se consume la pocion y se saca del inventario del personaje
    action.getPotions -= this //se consume la pocion y se saca de la lista de pociones de la accion del personaje
  }

  /**
   * Applies the effects of a playable character drinking a strength potion
   * @param source the playable character that drinks the potion
   * @param action the action that is executed
   */
  protected def consumeStrengthPotion(source: IPlayableCharacter, action: ConsumePotion): Unit={
    if (!(source.getPotionInventory contains (this))) { //si la pocion que se quiere tomar no esta en el inventario, error
      throw new PotionInventoryException
    }
    val addedDef: Int = (source.getDefense*0.15).floor.toInt //aumento de defensa es 15% de la defensa del source
    source.setDefense(source.getDefense + addedDef) //new Def es la defensa del source mas el aumento
    source.getPotionInventory -= this //se consume la pocion y se saca del inventario del personaje
    action.getPotions -= this //se consume la pocion y se saca de la lista de pociones de la accion del personaje
  }

  /**
   * Applies the effects of a magical character drinking a mana potion
   * @param source the playable character that drinks the potion
   * @param action the action that is executed
   */
  protected def consumeManaPotion(source: IMagicChar, action: ConsumePotion): Unit={
    if (!(source.getPotionInventory contains (this))) { //si la pocion que se quiere tomar no esta en el inventario, error
      throw new PotionInventoryException
    }
    val addedMp: Int= (source.getMaxMp*0.3).floor.toInt //el mp restaurado es el 30% del max MP
    if (source.getMp + addedMp > source.getMaxMp){ //si me paso del max MP que lo deje ahi
      source.setMp(source.getMaxMp)
    }else{
      source.setMp(source.getMp + addedMp) //sino new Mp es el antiguo mas lo que se restaura
    }
    source.getPotionInventory -= this //se consume la pocion y se saca del inventario del personaje
    action.getPotions -= this //se consume la pocion y se saca de la lista de pociones de la accion del personaje
  }

  //excepciones al tratar de equipar una pocion como arma
  override def equipExecuteByArcher(source: Archer): Unit = throw new TargetException
  override def equipExecuteByKnight(source: Knight): Unit =  throw new TargetException
  override def equipExecuteByThief(source: Thief): Unit =  throw new TargetException
  override def equipExecuteByBlackMage(source: BlackMage): Unit =  throw new TargetException
  override def equipExecuteByWhiteMage(source: WhiteMage): Unit =  throw new TargetException

  //excepciones de cuando un personaje trata de tomarse una pocion que no puede (tipo caballero toma mana potion)
  override def consumePotionExecuteByArcher(source: Archer, action: ConsumePotion): Unit = throw new PotionException
  override def consumePotionExecuteByThief(source: Thief, action: ConsumePotion): Unit = throw new PotionException
  override def consumePotionExecuteByKnight(source: Knight, action: ConsumePotion): Unit = throw new PotionException
}
