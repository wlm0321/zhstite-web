/*    */ package WEB.com.insigma.siis.local.module.fundcollection.cainfuinfuset;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.print.PrintManager;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*    */ import com.insigma.siis.local.business.fundcollect.bs.CainfuinfusetBS;
/*    */ import com.insigma.siis.local.business.fundcollect.bs.CainfuinfusetDTO;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class CainfuinfusetVS
/*    */   extends VSSupport
/*    */ {
/*    */   public CainfuinfusetDTO getInfo(Long aae001) throws AppException {
/* 19 */     CainfuinfusetBS bs = new CainfuinfusetBS();
/* 20 */     return bs.getInfo(aae001);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public Long save(CainfuinfusetDTO cainfuinfusetDto) throws AppException {
/* 26 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 27 */     logDto.setAaa121("A20007");
/* 28 */     Long aaz002 = null;
/*    */     try {
/* 30 */       aaz002 = BusinessLogBS.initializeBusLog("A20007", "1");
/* 31 */     } catch (Exception e) {
/* 32 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*    */     } 
/*    */     
/* 35 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ABE8");
/* 36 */     cainfuinfusetDto.setAaz002(aaz002);
/* 37 */     cainfuinfusetDto.setAaz308(aaz308);
/*    */     
/* 39 */     CainfuinfusetBS bs = new CainfuinfusetBS();
/* 40 */     bs.save(cainfuinfusetDto);
/*    */ 
/*    */     
/* 43 */     PrintManager.addBillPrint("JX01020042", "", " aaz308 " + aaz308, true, 1);
/* 44 */     PrintManager.addBillPrint("JX01020045", "", " aaz308 " + aaz308, true, 2);
/* 45 */     return aaz308;
/*    */   }
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {}
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\fundcollection\cainfuinfuset\CainfuinfusetVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
