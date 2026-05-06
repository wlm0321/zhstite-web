/*    */ package WEB.com.insigma.siis.local.module.insuredmgmt.retirement;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*    */ import com.insigma.siis.local.common.BatchOplog;
/*    */ import com.insigma.siis.local.module.insuredmgmt.retirement.RetirementBS;
/*    */ import com.insigma.siis.local.module.insuredmgmt.retirement.RetirementDTO;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ public class RetirementVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<RetirementDTO> query() throws AppException {
/* 19 */     RetirementBS bs = new RetirementBS();
/* 20 */     return bs.query();
/*    */   }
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
/*    */   public void save(RetirementDTO dto) throws AppException {
/* 37 */     RetirementBS bs = new RetirementBS();
/* 38 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 39 */     String error_aac003 = "";
/* 40 */     String error_aae135 = "";
/* 41 */     HBSession session = HBUtil.getHBSession();
/* 42 */     BatchOplog blog = new BatchOplog();
/* 43 */     List<RetirementDTO> list = dto.getSavedate();
/* 44 */     for (int i = 0; i < list.size(); i++) {
/* 45 */       RetirementDTO ac01dto = list.get(i);
/*    */       try {
/* 47 */         blog.begin();
/* 48 */         error_aac003 = ac01dto.getAac003();
/* 49 */         error_aae135 = ac01dto.getAae135();
/* 50 */         Long aaz002 = null;
/*    */         try {
/* 52 */           aaz002 = BusinessLogBS.initializeBusLog("A20125", "1");
/* 53 */         } catch (Exception e) {
/* 54 */           throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*    */         } 
/* 56 */         dto.setAaz002(aaz002);
/* 57 */         bs.save(ac01dto, blog);
/*    */         
/* 59 */         blog.end();
/* 60 */         session.flush();
/* 61 */       } catch (Exception e) {
/* 62 */         throw new AppException("韬唤璇侊細" + error_aae135 + ",濮撳悕锛? + 
/* 63 */             error_aac003 + ",閿欒淇℃伅锛? + e.toString());
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\retirement\RetirementVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
