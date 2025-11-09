public class CountCat  implements Meowable{
  private Cat cat;
  private int meowCount;

  public Cat getCat(){
    return cat;
  }

  public int getMeowCount(){
    return meowCount;
  }
  public CountCat(Cat cat){
    this.cat = cat;
    this.meowCount = 0;
  }
  @Override
  public void meow(){
    cat.meow();
    meowCount++;
  }
}
