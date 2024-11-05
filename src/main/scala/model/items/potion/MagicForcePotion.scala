package model.items.potion

import model.actions.item.ConsumePotion
import model.character.playable.magic.{BlackMage, WhiteMage}
import model.items.potion.AbstractPotion

/**
 * Represents a Magic Force Potion
 *
 * @param name the name of the potion
 * @param potId the id of the potion
 */
class MagicForcePotion(name: String, potId: String) extends AbstractPotion(name, potId){

  override def consumePotionExecuteByBlackMage(source: BlackMage, action: ConsumePotion): Unit = {
    source.setBoost(true)
    source.getPotionInventory -= this //se consume la pocion y se saca del inventario del personaje
    action.getPotions -= this //se consume la pocion y se saca de la lista de pociones de la accion
  }

  override def consumePotionExecuteByWhiteMage(source: WhiteMage, action: ConsumePotion): Unit = {
    source.setBoost(true)
    source.getPotionInventory -= this //se consume la pocion y se saca del inventario del personaje
    action.getPotions -= this //se consume la pocion y se saca de la lista de pociones de la accion
  }

}
