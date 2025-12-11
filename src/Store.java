import java.util.ArrayList;

public class Store {
    private ArrayList<CISItem> cisItems = new ArrayList<>();

    public void addBook(Book book) {
        cisItems.add(book);
    }

    public void addPhone(Phone phone) {
        cisItems.add(phone);
    }

    public void addMagazine(Magazine magazine) {
        cisItems.add(magazine);
    }

    public void addArduino(Arduino arduino) {
        cisItems.add(arduino);
    }

    public void addItems(CISItem cisItem) {
        cisItems.add(cisItem);
    }

    public ArrayList<Phone> getAllPhones() {
        ArrayList<Phone> phones = new ArrayList<>();
        for (CISItem c: cisItems) {
            if (c instanceof Phone) {
                phones.add((Phone) c);
            }
        }

        return phones;
    }

    public void updatePhonesLocation(String location) {
        for (CISItem c: cisItems) {
            if (c instanceof Phone) {
                c.setLocation(location);
            }
        }
    }

    public ArrayList<CISItem> getItems(String itemType) {
        ArrayList<CISItem> items = new ArrayList<>();
        switch (itemType) {
            case "phone" -> {
                for (CISItem c : cisItems) {
                    if (c instanceof Phone) {
                        items.add(c);
                    }
                }
            }
            case "magazine" -> {
                for (CISItem c : cisItems) {
                    if (c instanceof Magazine) {
                        items.add(c);
                    }
                }
            }
            case "book" -> {
                for (CISItem c : cisItems) {
                    if (c instanceof Book) {
                        items.add(c);
                    }
                }
            }
            case "arduino" -> {
                for (CISItem c : cisItems) {
                    if (c instanceof Arduino) {
                        items.add(c);
                    }
                }
            }
        }

        return items;
    }

    public void updateItems(String itemType, String property, String value) {
        ArrayList<CISItem> items = getItems(itemType);
        for (CISItem c: items) {
            // Only done for CISItem properties because I'm lazy
            switch (property) {
                case "name" -> c.setName(value);
                case "location" -> c.setLocation(value);
                case "price" -> c.setPrice(Integer.parseInt(value));
                case "description" -> c.setDescription(value);
            }
        }
    }

    public void showAllInfo() {
        for (CISItem c: cisItems) {
            c.getInfo();
            System.out.println("-------------------");
        }
    }
}
