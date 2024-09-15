package model.actions

import model.utilizables.IUtilizables

import scala.collection.mutable

class equipWeapon(name: String, actionId: String, usables: mutable.Set[IUtilizables]) extends itemAction(name, actionId, usables){

}
