/*    */ package WEB.com.insigma.siis.local.module.fundcollection.financedealwith;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.odin.framework.sys.print.PrintManager;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ShuXingAlterBS;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*    */ import com.insigma.siis.local.module.fundcollection.financedealwith.Ac38DTO;
/*    */ import com.insigma.siis.local.module.fundcollection.financedealwith.FinanceDealWithBS;
/*    */ import java.util.List;
/*    */ 
/*    */ public class FinancedDealWithVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<Ac38DTO> findAc38Data(Long aac001) throws AppException {
/* 18 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/* 19 */     List<Ac38DTO> ac38Lst = bs.findAc38Data(aac001);
/* 20 */     if (ac38Lst != null && !ac38Lst.isEmpty()) {
/* 21 */       return ac38Lst;
/*    */     }
/* 23 */     throw new AppException("璇ヤ汉娌℃湁鍋氳繃鏈夊叧221琛ョ即鐨勬暟鎹?);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Object save(Ac38DTO dto) throws AppException {
/* 32 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 33 */     logDto.setAaa121(dto.getAaa121());
/* 34 */     Long aaz002 = Long.valueOf(0L);
/*    */     
/*    */     try {
/* 37 */       aaz002 = BusinessLogBS.initializeBusLog(dto.getAaa121(), "1");
/* 38 */       dto.setAaz002(aaz002);
/* 39 */     } catch (Exception e) {
/* 40 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*    */     } 
/* 42 */     (new FinanceDealWithBS()).save(dto);
/* 43 */     AuditManager.addAudit(aaz002);
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 51 */     PrintManager.addBillPrint("JX01010024", "", "aac001 " + dto.getAac001_1(), true, 1);
/* 52 */     PrintManager.addBillPrint("0101900004", "", "aac001 " + dto.getAac001_1(), true, 2);
/* 53 */     PrintManager.addBillPrint("JX01010026", "", "aac001 " + dto.getAac001_1(), true, 4);
/* 54 */     PrintManager.addBillPrint("JX01010025", "", "aac001 " + dto.getAac001_1(), true, 3);
/*    */ 
/*    */ 
/*    */     
/* 58 */     return aaz002;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\fundcollection\financedealwith\FinancedDealWithVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
