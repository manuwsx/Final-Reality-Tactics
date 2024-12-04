package model.patterns

import model.character.npc.Enemy
import model.character.playable.magic.{BlackMage, WhiteMage}
import model.character.playable.physical.{Archer, Knight, Thief}
import model.items.potion.StrengthPotion
import model.patterns.characters.{ArcherFactory, BlackMageFactory, EnemyFactory, KnightFactory, ThiefFactory, WhiteMageFactory}
import model.patterns.potions.StrengthPotionFactory
import munit.FunSuite

class FactoryTest extends FunSuite{

  var knightFact= new KnightFactory
  var archerFactory= new ArcherFactory
  var thiefFactory= new ThiefFactory
  var whiteMageFact= new WhiteMageFactory
  var blackMageFact=new BlackMageFactory

  test("knight factory test"){
    val a= knightFact.createObject("steiner")
    assertEquals(a.getName, "steiner")
    assertEquals(a.getHp, 400)
    assert(a.isInstanceOf[Knight])
  }

  test("archer factory test") {
    val b = archerFactory.createObject("serah")
    assertEquals(b.getName, "serah")
    assertEquals(b.getHp, 300)
    assert(b.isInstanceOf[Archer])
  }

  test("thief factory test"){
    val c = thiefFactory.createObject("zidane")
    assertEquals(c.getName, "zidane")
    assertEquals(c.getHp, 200)
    assert(c.isInstanceOf[Thief])
  }

  test("blackmage factory test") {
    val d = blackMageFact.createObject("vivi")
    assertEquals(d.getName, "vivi")
    assertEquals(d.getHp, 250)
    assert(d.isInstanceOf[BlackMage])
  }

  test("whiteMage factory test") {
    val e = whiteMageFact.createObject("garnet")
    assertEquals(e.getName, "garnet")
    assertEquals(e.getHp, 350)
    assert(e.isInstanceOf[WhiteMage])
  }

  test("strength potion factory test "){
    val sf= new StrengthPotionFactory
    val io= sf.createObject("endurecer")
    assert(io.isInstanceOf[StrengthPotion])
  }

  test("enemy factory test ") {
    val ef = new EnemyFactory
    val hola = ef.createObject("xemnas")
    assert(hola.isInstanceOf[Enemy])
  }

}
