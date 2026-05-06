/*    */ package WEB.com.insigma.siis.local.module.cardmgmt.sendcardreg;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.print.PrintManager;
/*    */ import com.insigma.siis.local.business.archivesmgmt.cardmgmt.bs.BatchCardInfoSaveBS;
/*    */ import com.insigma.siis.local.business.archivesmgmt.cardmgmt.bs.CardDTO;
/*    */ import com.insigma.siis.local.business.archivesmgmt.cardmgmt.bs.CardInfoBS;
/*    */ import com.insigma.siis.local.business.archivesmgmt.cardmgmt.bs.CardRegDTO;
/*    */ import java.util.LinkedList;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class SendCardRegVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<CardRegDTO> getCardInfoByaac001(Long aac001) throws AppException {
/* 21 */     CardInfoBS bs = new CardInfoBS();
/* 22 */     return bs.getPersonCardInfoForSend(aac001);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public List<CardRegDTO> getCardInfoByAaz001(String eab001) throws AppException {
/* 30 */     CardInfoBS bs = new CardInfoBS();
/* 31 */     return bs.getOrgPersonCardInfoForSend(eab001);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(CardRegDTO dto) throws AppException {
/* 39 */     CardInfoBS bs = new CardInfoBS();
/* 40 */     List<CardRegDTO> list = new LinkedList<CardRegDTO>();
/* 41 */     if (dto.getAac001() != null && dto.getAaz001() == null) {
/* 42 */       list = bs.getPersonCardInfoForSend(dto.getAac001());
/* 43 */     } else if (dto.getAac001() == null && dto.getAaz001() != null) {
/* 44 */       list = bs.getOrgPersonCardInfoForSend(dto.getEab001());
/*    */     } 
/* 46 */     BatchCardInfoSaveBS savebs = new BatchCardInfoSaveBS();
/* 47 */     for (int i = 0; i < list.size(); i++) {
/* 48 */       CardDTO cardDto = new CardDTO();
/* 49 */       cardDto.setAac001(((CardRegDTO)list.get(i)).getAac001());
/* 50 */       cardDto.setEac051(((CardRegDTO)list.get(i)).getEac051());
/* 51 */       cardDto.setEaz044(dto.getEaz044());
/* 52 */       cardDto.setEaz045(dto.getEaz045());
/* 53 */       savebs.setMadeCardInfoDto(cardDto);
/* 54 */       savebs.saveInfoForSendCard();
/*    */     } 
/* 56 */     if (dto.getAac001() != null && dto.getAaz001() == null) {
/* 57 */       PrintManager.addBillPrint("YW01010039", "", "aac001 " + dto.getAac001(), true, 1);
/* 58 */     } else if (dto.getAac001() == null && dto.getAaz001() != null) {
/* 59 */       PrintManager.addBillPrint("YW01010040", "", "eab001 " + dto.getEab001(), true, 1);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\cardmgmt\sendcardreg\SendCardRegVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
