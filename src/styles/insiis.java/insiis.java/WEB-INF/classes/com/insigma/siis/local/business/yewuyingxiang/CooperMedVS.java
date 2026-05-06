/*    */ package WEB.com.insigma.siis.local.business.yewuyingxiang;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.yewuyingxiang.CooperMedBS;
/*    */ import com.insigma.siis.local.module.medicalmgmt.businesshandling.BusinessHandlingDTO;
/*    */ 
/*    */ public class CooperMedVS
/*    */   extends VSSupport {
/*    */   public Long save(BusinessHandlingDTO dto) throws AppException {
/*    */     Long aaz002;
/*    */     try {
/* 14 */       aaz002 = BusinessLogBS.initializeBusLog("K10077", "2");
/* 15 */     } catch (Exception e) {
/* 16 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*    */     } 
/* 18 */     dto.setAaz002(aaz002);
/* 19 */     dto.setAaz308(BusinessLogBS.initializeBusEvent(aaz002, "KC01"));
/* 20 */     return (new CooperMedBS()).save(dto);
/*    */   }
/*    */   
/*    */   public Long getAaz217(Long ekc001) throws AppException {
/* 24 */     return (new CooperMedBS()).getAaz217(ekc001);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\yewuyingxiang\CooperMedVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
