/*    */ package WEB.com.epsoft.jxwsmis.entity;
/*    */ import com.epsoft.jxwsmis.entity.BodyInfoDTO;
/*    */ import com.epsoft.jxwsmis.entity.HeadInfoDTO;
/*    */ 
/*    */ public class TradeInfoRootDTO {
/*    */   private HeadInfoDTO HEADINFO;
/*    */   
/*    */   public TradeInfoRootDTO() {
/*  9 */     HeadInfoDTO head = new HeadInfoDTO();
/* 10 */     BodyInfoDTO body = new BodyInfoDTO();
/* 11 */     this.HEADINFO = head;
/* 12 */     this.BODYINFO = body;
/*    */   }
/*    */   private BodyInfoDTO BODYINFO;
/*    */   public HeadInfoDTO getHEADINFO() {
/* 16 */     return this.HEADINFO;
/*    */   }
/*    */   
/*    */   public void setHEADINFO(HeadInfoDTO hEADINFO) {
/* 20 */     this.HEADINFO = hEADINFO;
/*    */   }
/*    */   
/*    */   public BodyInfoDTO getBODYINFO() {
/* 24 */     return this.BODYINFO;
/*    */   }
/*    */   
/*    */   public void setBODYINFO(BodyInfoDTO bODYINFO) {
/* 28 */     this.BODYINFO = bODYINFO;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\epsoft\jxwsmis\entity\TradeInfoRootDTO.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
