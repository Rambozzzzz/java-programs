class substring {
    public static void main(String[] args) {
        String[] players = {
            "jay", "vijay", "ajay", "sanjay", "raj", 
            "vijay1", "ajay1", "jay1", "raj1", "ajay2", "anu"
        };

        String sub = "amit";
        display(players);
        check("sam", players);
        replace("raj", sub, players);
    }

    public static void display(String[] ar) {
        System.out.println("Team Players:");
        for (String o : ar) {
            System.out.println(o);
        }
    }

    public static void check(String s1, String[] ar) {
        boolean found = false;
        for (String o : ar) {
            if (o.equalsIgnoreCase(s1)) {
                found = true;
                break;
            }
        }
        if (found) {
            System.out.println(s1 + " exists in the team");
        } else {
            System.out.println(s1 + " does not exist in the team");
        }
    }

    public static void replace(String injured, String substitute, String[] ar) {
        boolean replaced = false;
        for (int i = 0; i < ar.length; i++) {
            if (ar[i].equalsIgnoreCase(injured)) {
                ar[i] = substitute;
                replaced = true;
            }
        }
        if (replaced) {
            System.out.println("\nUpdated Team Players:");
            for (String o : ar) {
                System.out.println(o);
            }
        } else {
            System.out.println(injured + " not found in the team");
        }
    }
}
