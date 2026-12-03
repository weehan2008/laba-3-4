package laba3; public final class Princess extends Person {
 private Mood mood;public Princess(String n,Mood m){super(n);mood=m;}public String role(){return "Принцесса";}public Mood getMood(){return mood;}
 public void comfort(){if(mood==Mood.ANGRY||mood==Mood.SAD)mood=Mood.CALM;}public String toString(){return super.toString()+", настроение: "+mood;}
}