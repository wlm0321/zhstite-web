/*    */ package WEB.com.insigma.siis.local.business.ruralmgmt.entity;
/*    */ 
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ 
/*    */ 
/*    */ public class Icnd
/*    */ {
/*    */   private Long aac001;
/*    */   private Long aaz002;
/*    */   
/*    */   public Long getAac001() {
/* 13 */     return this.aac001;
/*    */   }
/*    */   private Long aaz308; private String aaa121; private String enc110;
/*    */   public Icnd() {}
/*    */   
/*    */   public Icnd(Long aac001, Long aaz002, Long aaz308, String aaa121, String enc110) {
/* 19 */     this.aaa121 = aaa121;
/* 20 */     this.aac001 = aac001;
/* 21 */     this.aaz002 = aaz002;
/* 22 */     this.aaz308 = aaz308;
/* 23 */     this.enc110 = enc110;
/*    */   }
/*    */   public void save() {
/* 26 */     HBSession sess = HBUtil.getHBSession();
/* 27 */     sess.saveOrUpdate(this);
/*    */   }
/*    */   public void setAac001(Long aac001) {
/* 30 */     this.aac001 = aac001;
/*    */   }
/*    */   public Long getAaz002() {
/* 33 */     return this.aaz002;
/*    */   }
/*    */   public void setAaz002(Long aaz002) {
/* 36 */     this.aaz002 = aaz002;
/*    */   }
/*    */   public Long getAaz308() {
/* 39 */     return this.aaz308;
/*    */   }
/*    */   public void setAaz308(Long aaz308) {
/* 42 */     this.aaz308 = aaz308;
/*    */   }
/*    */   public String getAaa121() {
/* 45 */     return this.aaa121;
/*    */   }
/*    */   public void setAaa121(String aaa121) {
/* 48 */     this.aaa121 = aaa121;
/*    */   }
/*    */   public String getEnc110() {
/* 51 */     return this.enc110;
/*    */   }
/*    */   public void setEnc110(String enc110) {
/* 54 */     this.enc110 = enc110;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\ruralmgmt\entity\Icnd.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
