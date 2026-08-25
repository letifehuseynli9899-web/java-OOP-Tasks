package algorithmtask;

public class FrequentCharacter {
    public static void main(String[] args) {
        //Bir cümlədə ən çox təkrarlanan hərfi tapın və neçə dəfə təkrarlandığını yazın. Böyük və kiçik
        //hərfləri eyni saymağı unutmayın, boşluqları isə saymayın.
        String text="Salam men Letife necesen";
        text.toLowerCase();
        char s=' ';
        int max=0;

        for(int j=0;j<text.length();j++){
            if(text.charAt(j)==' ')continue;
                int count=0;
                for(int k=0;k<text.length();k++){
                    if(text.charAt(k)==text.charAt(j)){
                        count++;
                    }
                }if(count>max){
                    max=count;
                    s=text.charAt(j);

            }

        }
        System.out.println(s + " - " + max);
    }
}
