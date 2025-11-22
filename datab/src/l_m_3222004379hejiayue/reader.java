package l_m_3222004379hejiayue;

public class reader {//reader类3222004379何佳樾
    private String Rno;
    private String Rname;
    private String phonenum;

    //含参构造方法
    public reader(String rno, String rname, String phonenum) {
        Rno = rno;
        Rname = rname;
        this.phonenum = phonenum;
    }
    public reader(){//无参构造方法
    }

    public String getRno() {return Rno;}

    public void setRno(String rno) {Rno = rno;}

    public String getRname() {return Rname;}

    public void setRname(String rname) {Rname = rname;}

    public String getPhonenum() {return phonenum;}

    public void setPhonenum(String phonenum) {this.phonenum = phonenum;}

}
