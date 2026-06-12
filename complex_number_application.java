package sigmaDSA;

 class complex{
     int real;
     int img;
  public complex add(complex a ,complex b ){

      complex res = new complex();
      res.real = a.real+b.real;
      res.img = a.img+b.img;
      return  res;
  }
     public complex sub(complex a ,complex b ){

         complex res = new complex();
         res.real = a.real-b.real;
         res.img = a.img-b.img;
         return  res;
     }
     public complex mul(complex a ,complex b ){

         complex res = new complex();
         res.real = (a.real*b.real)-(a.img-b.img);
         res.img = (a.img*b.real)+(a.real*b.img);
         return  res;
     }
}

public class complex_number_application {
    public static void main(String[] args) {
  complex c1= new complex();
  complex c2 = new complex();
  c1.img = 3;
  c1.real =4;
  c2.real = 5;
  c2.img = 7;
  complex appli = new complex();
       appli = appli.add(c1,c2);
        System.out.println(appli.real+"+"+appli.img+"i");

    }
}
