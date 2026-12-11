void main() {



  //  for(int row = 1; row <=5; row++ ){
    //    for( var col =1; col <= 5; col++){
//
  //          var product = row * col;
    //        IO.print(product + "\t");

      //  }
      //  IO.println("");
  //  }

 //   int n=4;
   //     for (int row = 1; row <=n; row++ ) {
     //       for (var col = 1; col <= row; col++) {
       //         IO.print("*");
         //   }

           // IO.println();
        //}


    int n= Integer.parseInt(IO.readln("Sa rreshta?"));

    for (int row = 1; row <=n ; row++ ) {

             for (int space = 1; space <=n - row; space++ ) {
             IO.print(" ");
             }
             for( int col = 1; col <= row; col ++){
         IO.print("*");
             }

     IO.println();
    }



}