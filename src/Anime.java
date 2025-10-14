
public class Anime {
    //fields
    private String name;
    private String genre;
    private Double rating;
    private String status;
    private String notes;
    //constructor
    public Anime(String name, String genre, Double rating, String status, String notes) {
        this.name = name;
        this.genre = genre;
        this.rating = rating;
        this.status = status;
        this.notes = notes;
    }
    //getters
    public String getName() {
        return name;
    }
    public String getGenre() {
        return genre;
    }
    public Double getRating() {
        return rating;
    }
    public String getStatus() {
        return status;
    }
    public String getNotes() {
        return notes;
    }

    private String ratingInput(){
        if (rating == null) {
            return "";
        } else {
            return "Rating: " + rating +"⭐️";
        }
    }
    private String notesFormat(){
        if (notes == null) {
            return "";
        } else {
            return "Notes: " + notes;
        }
    }

    @Override
    public String toString() {
        return name + "\n" + genre + "\n" + status + "\n" + ratingInput() + "\n" + notesFormat();
    }
}
