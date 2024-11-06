package model.items.potion


import model.actions.item.ConsumePotion
import model.character.playable.magic.{BlackMage, IMagicChar, WhiteMage}
import model.exceptions.PotionInventoryException


/**
 * Represents a Magic Force Potion
 *
 * @param name the name of the potion
 * @param potId the id of the potion
 */
class MagicForcePotion(name: String, potId: String) extends AbstractPotion(name, potId){

  /**
   * Applies the effects of a magical character drinking a magic force potion
   * @param source the mage that drinks the potion
   * @param action the action executed
   */
  private def consumeMagicForcePotionByMage(source: IMagicChar, action: ConsumePotion): Unit = {
    if (!(source.getPotionInventory contains (this))) { //si la pocion que se quiere tomar no esta en el inventario, error
      throw new PotionInventoryException
    }
    source.setBoost(true)
    source.getPotionInventory -= this //se consume la pocion y se saca del inventario del personaje
    action.getPotions -= this //se consume la pocion y se saca de la lista de pociones de la accion
  }


  override def consumePotionExecuteByBlackMage(source: BlackMage, action: ConsumePotion): Unit = {
    consumeMagicForcePotionByMage(source, action)
  }


  override def consumePotionExecuteByWhiteMage(source: WhiteMage, action: ConsumePotion): Unit = {
    consumeMagicForcePotionByMage(source, action)
  }

}
