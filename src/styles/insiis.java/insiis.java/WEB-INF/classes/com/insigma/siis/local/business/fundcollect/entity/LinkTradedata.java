/*    */ package WEB.com.insigma.siis.local.business.fundcollect.entity;
/*    */ 
/*    */ import java.io.Serializable;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class LinkTradedata
/*    */   implements Serializable
/*    */ {
/*    */   private Long id;
/*    */   private Long linkid;
/*    */   private String tradetype;
/*    */   private Long rowsno;
/*    */   private String textmsg;
/*    */   private String doflag;
/*    */   
/*    */   public LinkTradedata() {}
/*    */   
/*    */   public LinkTradedata(Long id, Long linkid) {
/* 26 */     this.id = id;
/* 27 */     this.linkid = linkid;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public LinkTradedata(Long id, Long linkid, String tradetype, Long rowsno, String textmsg, String doflag) {
/* 33 */     this.id = id;
/* 34 */     this.linkid = linkid;
/* 35 */     this.tradetype = tradetype;
/* 36 */     this.rowsno = rowsno;
/* 37 */     this.textmsg = textmsg;
/* 38 */     this.doflag = doflag;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public Long getId() {
/* 44 */     return this.id;
/*    */   }
/*    */   
/*    */   public void setId(Long id) {
/* 48 */     this.id = id;
/*    */   }
/*    */   
/*    */   public Long getLinkid() {
/* 52 */     return this.linkid;
/*    */   }
/*    */   
/*    */   public void setLinkid(Long linkid) {
/* 56 */     this.linkid = linkid;
/*    */   }
/*    */   
/*    */   public String getTradetype() {
/* 60 */     return this.tradetype;
/*    */   }
/*    */   
/*    */   public void setTradetype(String tradetype) {
/* 64 */     this.tradetype = tradetype;
/*    */   }
/*    */   
/*    */   public Long getRowsno() {
/* 68 */     return this.rowsno;
/*    */   }
/*    */   
/*    */   public void setRowsno(Long rowsno) {
/* 72 */     this.rowsno = rowsno;
/*    */   }
/*    */   
/*    */   public String getTextmsg() {
/* 76 */     return this.textmsg;
/*    */   }
/*    */   
/*    */   public void setTextmsg(String textmsg) {
/* 80 */     this.textmsg = textmsg;
/*    */   }
/*    */   
/*    */   public String getDoflag() {
/* 84 */     return this.doflag;
/*    */   }
/*    */   
/*    */   public void setDoflag(String doflag) {
/* 88 */     this.doflag = doflag;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\fundcollect\entity\LinkTradedata.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
