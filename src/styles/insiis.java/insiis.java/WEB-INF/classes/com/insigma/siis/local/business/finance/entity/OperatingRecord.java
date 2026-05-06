/*    */ package WEB.com.insigma.siis.local.business.finance.entity;
/*    */ 
/*    */ import java.io.Serializable;
/*    */ import java.util.Date;
/*    */ 
/*    */ public class OperatingRecord
/*    */   implements Serializable
/*    */ {
/*    */   private Long id;
/*    */   private String serialNo;
/*    */   private Date operatingTime;
/*    */   private String operationType;
/*    */   
/*    */   public OperatingRecord() {}
/*    */   
/*    */   public OperatingRecord(Long id, String serialNo, String carryData, Date operatingTime, String operationType) {
/* 17 */     this.id = id;
/* 18 */     this.serialNo = serialNo;
/* 19 */     this.operatingTime = operatingTime;
/* 20 */     this.operationType = operationType;
/*    */   }
/*    */   
/*    */   public String getSerialNo() {
/* 24 */     return this.serialNo;
/*    */   }
/*    */   public void setSerialNo(String serialNo) {
/* 27 */     this.serialNo = serialNo;
/*    */   }
/*    */   public Date getOperatingTime() {
/* 30 */     return this.operatingTime;
/*    */   }
/*    */   public void setOperatingTime(Date operatingTime) {
/* 33 */     this.operatingTime = operatingTime;
/*    */   }
/*    */   public String getOperationType() {
/* 36 */     return this.operationType;
/*    */   }
/*    */   public void setOperationType(String operationType) {
/* 39 */     this.operationType = operationType;
/*    */   }
/*    */   public Long getId() {
/* 42 */     return this.id;
/*    */   }
/*    */   public void setId(Long id) {
/* 45 */     this.id = id;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\finance\entity\OperatingRecord.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
