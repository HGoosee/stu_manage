package l_m_3222004379hejiayue;

public class Book {//book类3222004379何佳樾
    private Integer Bno;
    private String Bname;
    private String author;
    private String publisher;
    private String location;
    private Integer stock;
//    public Book(Integer bno, String bname, String author, String publisher, String location, Integer stock) {
//        Bno = bno;
//        Bname = bname;
//        this.author = author;
//        this.publisher = publisher;
//        this.location = location;
//        this.stock = stock;
//    }
    public Integer getBno() {return Bno;}
    public void setBno(Integer bno) {Bno = bno;}
    public String getBname() {return Bname;}
    public void setBname(String bname) {Bname = bname;}
    public String getAuthor() {return author;}
    public void setAuthor(String author) {this.author = author;}
    public String getPublisher() {return publisher;}
    public void setPublisher(String publisher) {this.publisher = publisher;}
    public String getLocation() {return location;}
    public void setLocation(String location) {this.location = location;}
    public Integer getStock() {return stock;}
    public void setStock(Integer stock) {this.stock = stock;}

}
