class Badge {
    public String print(Integer id, String name, String department) {
        String [] name1 = name.trim().split(" ");

        for (int i = 0; i < name1.length; i++) {
            name1[i] = name1[i].substring(0,1).toUpperCase() + name1[i].substring(1);
            if (i == 0) {
                name = name1[i];
            } else {
                name = name + " " + name1[i];
            }
        }
        if (department == null) {
            department = "OWNER";
        } else {
            String [] department1 = department.trim().split(" ");
            for (int i = 0; i < department1.length; i++) {
                department1[i] = department1[i].toUpperCase();
                if (i == 0) {
                    department = department1[i];
                } else {
                    department = department + " " + department1[i];
                }
            }
        }

        if (id == null) {
            return name + " - " + department;
        } else {
            String idStr = String.valueOf(id);
            return "[" + idStr + "]" + " - " + name + " - " + department;
        }
    }
}
