/*    */ package WEB.com.insigma.siis.local.business.systembillmgmt.entity;
/*    */ 
/*    */ import java.io.Serializable;
/*    */ import java.util.Date;
/*    */ 
/*    */ 
/*    */ public class Billmaintenance
/*    */   implements Serializable
/*    */ {
/*    */   private static final long serialVersionUID = 1L;
/*    */   private Long moduleid;
/*    */   private String kstjr;
/*    */   private String lxdh;
/*    */   private String billstyle;
/*    */   private String billflag;
/*    */   private Date xtrq;
/*    */   private Long billxh;
/*    */   
/*    */   public Long getBillxh() {
/* 20 */     return this.billxh;
/*    */   }
/*    */   
/*    */   public void setBillxh(Long billxh) {
/* 24 */     this.billxh = billxh;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public Billmaintenance() {}
/*    */ 
/*    */   
/*    */   public Billmaintenance(Long moduleid) {
/* 33 */     this.moduleid = moduleid;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public Billmaintenance(Long moduleid, String kstjr, String lxdh, String billstyle, String billflag, Date xtrq) {
/* 39 */     this.moduleid = moduleid;
/* 40 */     this.kstjr = kstjr;
/* 41 */     this.lxdh = lxdh;
/* 42 */     this.billstyle = billstyle;
/* 43 */     this.billflag = billflag;
/* 44 */     this.xtrq = xtrq;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public Long getModuleid() {
/* 50 */     return this.moduleid;
/*    */   }
/*    */   
/*    */   public void setModuleid(Long moduleid) {
/* 54 */     this.moduleid = moduleid;
/*    */   }
/*    */   
/*    */   public String getKstjr() {
/* 58 */     return this.kstjr;
/*    */   }
/*    */   
/*    */   public void setKstjr(String kstjr) {
/* 62 */     this.kstjr = kstjr;
/*    */   }
/*    */   
/*    */   public String getLxdh() {
/* 66 */     return this.lxdh;
/*    */   }
/*    */   
/*    */   public void setLxdh(String lxdh) {
/* 70 */     this.lxdh = lxdh;
/*    */   }
/*    */   
/*    */   public String getBillstyle() {
/* 74 */     return this.billstyle;
/*    */   }
/*    */   
/*    */   public void setBillstyle(String billstyle) {
/* 78 */     this.billstyle = billstyle;
/*    */   }
/*    */   
/*    */   public String getBillflag() {
/* 82 */     return this.billflag;
/*    */   }
/*    */   
/*    */   public void setBillflag(String billflag) {
/* 86 */     this.billflag = billflag;
/*    */   }
/*    */   
/*    */   public Date getXtrq() {
/* 90 */     return this.xtrq;
/*    */   }
/*    */   
/*    */   public void setXtrq(Date xtrq) {
/* 94 */     this.xtrq = xtrq;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\systembillmgmt\entity\Billmaintenance.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
