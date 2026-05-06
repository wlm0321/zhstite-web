/*    */ package WEB.com.insigma.siis.local.module.suburbiamgmt.jubaosendfinance;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.comm.query.PageQueryData;
/*    */ import com.insigma.siis.local.business.finance.bs.FinanceSendDTO;
/*    */ import com.insigma.siis.local.business.suburbiamgmt.bs.JuBaoSendFinaceBS;
/*    */ import com.insigma.siis.local.module.suburbiamgmt.financesendforresidentinsur.FinanceSendForResidentInsurBS;
/*    */ import com.insigma.siis.local.module.suburbiamgmt.jubaosendfinance.JubaoSendFinanceDTO;
/*    */ import java.util.List;
/*    */ import net.sf.json.JSONArray;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class JubaoSendFinanceVS
/*    */   extends VSSupport
/*    */ {
/*    */   public PageQueryData querySendInfo(Long begin, Long end, String EAB009, int flag, int start, int limit) throws AppException {
/* 21 */     FinanceSendForResidentInsurBS bs = new FinanceSendForResidentInsurBS();
/*    */     
/* 23 */     return bs.querySendResideInfo(begin, end, EAB009, flag, start, limit);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public List<FinanceSendDTO> getSendInfo(Long begin, Long end, String EAB009, int flag) throws AppException {
/* 29 */     FinanceSendForResidentInsurBS bs = new FinanceSendForResidentInsurBS();
/* 30 */     return bs.getSendResideInfo(begin, end, EAB009, flag);
/*    */   }
/*    */   
/*    */   public void save(JubaoSendFinanceDTO dto) throws AppException {
/* 34 */     JuBaoSendFinaceBS bs = new JuBaoSendFinaceBS();
/*    */     
/* 36 */     JSONArray jList = JSONArray.fromObject(dto);
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 41 */     String ezd005 = dto.getEzd005();
/* 42 */     String aaz001 = dto.getAaz001();
/* 43 */     String aac001 = dto.getAac001();
/* 44 */     String end = dto.getEnd();
/* 45 */     String begin = dto.getBegin();
/*    */     
/* 47 */     String selectvalue = null;
/* 48 */     int flag = 0;
/* 49 */     if (ezd005 == null && aaz001 == null && aac001 == null)
/*    */     {
/* 51 */       throw new AppException("璇烽€夋嫨涓€绉嶆煡璇㈡柟寮忥細1.鎸変埂闀?2.鎸夊崟浣?3.鎸変釜浜?);
/*    */     }
/*    */ 
/*    */ 
/*    */     
/* 56 */     if (aac001 != null && !aac001.equals("")) {
/*    */       
/* 58 */       flag = 3;
/* 59 */       selectvalue = aac001;
/*    */     
/*    */     }
/* 62 */     else if (ezd005 != null && !ezd005.equals("")) {
/* 63 */       flag = 1;
/* 64 */       selectvalue = ezd005;
/*    */     } else {
/* 66 */       flag = 2;
/* 67 */       selectvalue = aaz001;
/* 68 */       if (aaz001 == null || aaz001.equals("")) {
/* 69 */         throw new AppException("鍗曚綅id鏈┖锛?);
/*    */       }
/*    */     } 
/*    */ 
/*    */ 
/*    */     
/* 75 */     System.out.println("------" + selectvalue + "--" + flag + "--" + begin + "--" + end + "------");
/*    */     
/* 77 */     bs.save(selectvalue, begin, end, flag);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\suburbiamgmt\jubaosendfinance\JubaoSendFinanceVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
