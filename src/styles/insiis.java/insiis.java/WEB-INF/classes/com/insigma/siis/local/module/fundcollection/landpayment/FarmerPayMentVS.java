/*    */ package WEB.com.insigma.siis.local.module.fundcollection.landpayment;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*    */ import com.insigma.siis.local.module.fundcollection.landpayment.LandPayMentBS;
/*    */ import com.insigma.siis.local.module.fundcollection.landpayment.LandPayMentDTO;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class FarmerPayMentVS
/*    */   extends VSSupport
/*    */ {
/*    */   private Long sno;
/*    */   
/*    */   public Object farmersave(LandPayMentDTO dto) throws AppException {
/* 19 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 20 */     logDto.setAaa121(dto.getAaa121());
/*    */     
/*    */     try {
/* 23 */       this.sno = BusinessLogBS.initializeBusLog(dto.getAaa121(), "1");
/* 24 */       dto.setAaz002(this.sno);
/* 25 */     } catch (Exception e) {
/* 26 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*    */     } 
/* 28 */     (new LandPayMentBS()).farmersave(dto);
/* 29 */     AuditManager.addAudit(this.sno);
/* 30 */     return this.sno;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\fundcollection\landpayment\FarmerPayMentVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
