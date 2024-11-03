package model.items.potion

import model.actions.item.ConsumePotion
import model.character.playable.magic.{BlackMage, WhiteMage}
import model.character.playable.physical.{Archer, Knight, Thief}
import model.items.potion.AbstractPotion

/**
 * Represents a Healing Potion
 *
 * @param name the name of the potion
 * @param potId the id of the potion
 */
class HealingPotion(name: String, potId: String) extends AbstractPotion(name, potId){

  override def consumePotionExecuteByArcher(source: Archer, action: ConsumePotion): Unit = {
    val healing: Int= (source.getMaxHp*0.2).floor.toInt //lo que se cura es el 20% de la vida maxima del personaje
    if (source.getHp + healing > source.getMaxHp) { //si al curar me paso de la vida maxima que me deje en maxHP
      source.setHp(source.getMaxHp)
    } else {
      source.setHp(source.getHp + healing) //nuevo hp = actual + 20% maxHp (piso)
    }
    source.getPotionInventory -= this //se consume la pocion y se saca del inventario del personaje
    action.getPotions -= this //se consume la pocion y se saca de la lista de pociones de la accion del personaje
  }

  override def consumePotionExecuteByKnight(source: Knight, action: ConsumePotion): Unit = {
    consumeHealingPotion(source, action)
  }

  override def consumePotionExecuteByThief(source: Thief, action: ConsumePotion): Unit = {
    consumeHealingPotion(source, action)
  }

  override def consumePotionExecuteByBlackMage(source: BlackMage, action: ConsumePotion): Unit = {
    consumeHealingPotion(source, action)
  }

  override def consumePotionExecuteByWhiteMage(source: WhiteMage, action: ConsumePotion): Unit = {
    consumeHealingPotion(source, action)
  }
}
