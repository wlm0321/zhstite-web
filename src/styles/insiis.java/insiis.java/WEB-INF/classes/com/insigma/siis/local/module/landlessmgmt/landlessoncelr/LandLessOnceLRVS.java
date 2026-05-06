/*    */ package WEB.com.insigma.siis.local.module.landlessmgmt.landlessoncelr;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*    */ import com.insigma.siis.local.business.landlessmgmt.bs.LandLessOnceLRDTO;
/*    */ import com.insigma.siis.local.business.landlessmgmt.bs.LandLessOnceLREventBS;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class LandLessOnceLRVS
/*    */   extends VSSupport
/*    */ {
/*    */   private Long aaz002;
/*    */   
/*    */   public LandLessOnceLRDTO getPersonJbInfo(Long aac001) throws AppException {
/* 46 */     LandLessOnceLREventBS bs = new LandLessOnceLREventBS();
/* 47 */     LandLessOnceLRDTO dto = new LandLessOnceLRDTO();
/* 48 */     dto = bs.getPersonInfo(aac001);
/* 49 */     return dto;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(LandLessOnceLRDTO dto) throws Exception {
/* 56 */     BusinessLogDTO logDto = new BusinessLogDTO();
/*    */     
/* 58 */     logDto.setAaa121("A20999");
/*    */     try {
/* 60 */       this.aaz002 = BusinessLogBS.initializeBusLog("A20999", "1");
/* 61 */     } catch (Exception e) {
/* 62 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*    */     } 
/* 64 */     dto.setAaz002(this.aaz002);
/* 65 */     LandLessOnceLREventBS bs = new LandLessOnceLREventBS();
/* 66 */     dto.setAaz002(this.aaz002);
/* 67 */     bs.save(dto);
/* 68 */     AuditManager.addAudit(this.aaz002);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {
/*    */     try {
/* 78 */       BusinessLogBS.auditBusLog(aaz002, "1", "1");
/* 79 */     } catch (Exception e) {
/* 80 */       throw new AppException("瀹℃牳浜嬩欢鍑洪敊", e);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\landlessmgmt\landlessoncelr\LandLessOnceLRVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
