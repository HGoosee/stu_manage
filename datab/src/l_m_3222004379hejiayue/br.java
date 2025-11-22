package l_m_3222004379hejiayue;

import java.util.Date;

public class br {//br类3222004379何佳樾
    private Integer BRno;
    private String Rno;
    private Integer Bno;
    private Date borrow_date;
    private Date return_date;
    public br(Integer BRno, String rno, Integer bno, Date borrow_date, Date return_date) {
        this.BRno = BRno;
        Rno = rno;
        Bno = bno;
        this.borrow_date = borrow_date;
        this.return_date = return_date;
    }

    public Integer getBRno() {return BRno;}
    public void setBRno(Integer BRno) {this.BRno = BRno;}
    public String getRno() {return Rno;}
    public void setRno(String rno) {Rno = rno;}
    public Integer getBno() {return Bno;}
    public void setBno(Integer bno) {Bno = bno;}
    public Date getBorrow_date() {return borrow_date;}
    public void setBorrow_date(Date borrow_date) {this.borrow_date = borrow_date;}
    public Date getReturn_date() {return return_date;}
    public void setReturn_date(Date return_date) {this.return_date = return_date;}

}
