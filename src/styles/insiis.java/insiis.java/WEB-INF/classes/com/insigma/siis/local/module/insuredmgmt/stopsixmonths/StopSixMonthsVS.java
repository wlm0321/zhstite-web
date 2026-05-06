/*    */ package WEB.com.insigma.siis.local.module.insuredmgmt.stopsixmonths;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.UnitsPublicBS;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.StopSixMonthsEventBS;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*    */ import com.insigma.siis.local.module.insuredmgmt.stopsixmonths.Ac23DTO;
/*    */ import com.insigma.siis.local.module.insuredmgmt.stopsixmonths.StopInfoDTO;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class StopSixMonthsVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<Ac23DTO> findStopInfo(String aac001) throws AppException {
/* 21 */     UnitsPublicBS bs = new UnitsPublicBS();
/* 22 */     return bs.findStopInfo(aac001);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Long findOPSENO(Long aaz002) throws AppException {
/* 33 */     UnitsPublicBS bs = new UnitsPublicBS();
/* 34 */     return bs.findOPSENO(aaz002);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Long stopsave(StopInfoDTO svdto) throws AppException {
/* 43 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 44 */     logDto.setAaa121("A30080");
/* 45 */     Long aaz002 = null;
/*    */     try {
/* 47 */       aaz002 = BusinessLogBS.initializeBusLog("A30080", "1");
/* 48 */     } catch (Exception e) {
/* 49 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*    */     } 
/* 51 */     svdto.setAaz002(aaz002);
/* 52 */     StopSixMonthsEventBS bs = new StopSixMonthsEventBS();
/* 53 */     bs.save(svdto);
/* 54 */     return aaz002;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\stopsixmonths\StopSixMonthsVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
