package model.actions

import api.GameObject

trait IAction extends GameObject{
  
  def getName: String
}
