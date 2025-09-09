package CollectionChallenges;

 class VarARG {
     public static void main(String[] args) {
         System.out.println(conatenates("onkar"));
         System.out.println(conatenates("onkar","Dale"));
         System.out.println(conatenates("and","Krushna","Ghugarkar"));
     }
    public static String conatenates (String ...strings) {

//khup jast string la add kaaych ast theva StringBuilder vapraych ast
        StringBuilder stringBuilder = new StringBuilder();
        for (String str : strings) {
            stringBuilder.append(str).append(" ");
        }
return stringBuilder.toString();
    }
    }


