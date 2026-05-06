/*    */ package WEB.com.insigma.siis.local.business.finance.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.sys.print.PrintManager;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.finance.bs.Adc1DTO;
/*    */ import com.insigma.siis.local.business.finance.bs.CCBSrevice;
/*    */ import com.insigma.siis.local.business.finance.entity.Adc1;
/*    */ import com.insigma.siis.local.util.KeyAndValueDTO;
/*    */ import java.util.ArrayList;
/*    */ import java.util.Date;
/*    */ import java.util.List;
/*    */ import org.hibernate.Query;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class FinancePayByCCBConfirmBS
/*    */   extends BSSupport
/*    */ {
/*    */   public List<Adc1DTO> getConfirmInfo(String date) throws AppException {
/* 30 */     HBSession sess = HBUtil.getHBSession();
/* 31 */     Query query = sess.createQuery("from Adc1 a where a.ead202='2' and a.aae117 in ('0','3') and a.ead204='1' and to_char(aae036,'yyyy-mm-dd')=:date");
/* 32 */     query.setString("date", date);
/* 33 */     List<Adc1> list = query.list();
/* 34 */     List<Adc1DTO> list_dto = new ArrayList<Adc1DTO>();
/* 35 */     for (Adc1 i : list) {
/* 36 */       Adc1DTO dto = new Adc1DTO();
/* 37 */       BeanUtil.propertyCopy(i, dto);
/* 38 */       list_dto.add(dto);
/*    */     } 
/* 40 */     return list_dto;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public KeyAndValueDTO<String, String> save(String ead184) throws AppException {
/* 50 */     HBSession sess = HBUtil.getHBSession();
/* 51 */     KeyAndValueDTO<String, String> dto = new KeyAndValueDTO();
/* 52 */     Adc1 adc1 = (Adc1)sess.load(Adc1.class, ead184);
/* 53 */     if (!adc1.getAae117().equals("0") && !adc1.getAae117().equals("3")) {
/* 54 */       throw new AppException("璇ヨ褰曚笉鏄湭鏀粯鐘舵€佹垨澶辫触鐘舵€侊紒");
/*    */     }
/* 56 */     if (!adc1.getEad204().equals("1")) {
/* 57 */       throw new AppException("璇ヨ褰曚笉鏄緟杞处鎺堟潈纭鐘舵€侊紒");
/*    */     }
/*    */     
/*    */     try {
/* 61 */       CCBSrevice.sCCB04(ead184);
/* 62 */     } catch (Exception e) {
/* 63 */       adc1.setAae117("3");
/* 64 */       Date date = HBUtil.getSysdate();
/* 65 */       adc1.setEad185(date);
/* 66 */       sess.update(adc1);
/*    */     } 
/* 68 */     sess.flush();
/* 69 */     adc1 = (Adc1)sess.load(Adc1.class, ead184);
/* 70 */     if (adc1.getAae117().equals("1")) {
/* 71 */       dto.setKey("21");
/* 72 */       dto.setValue(String.valueOf(ead184) + ":杞处鎴愬姛");
/* 73 */       PrintManager.addBillPrint("YW01010046", "", "ead184 " + ead184, true, 1);
/*    */     } else {
/*    */       
/* 76 */       dto.setKey("20");
/* 77 */       dto.setValue(String.valueOf(ead184) + ":杞处澶辫触锛? + adc1.getEaz110());
/*    */     } 
/*    */     
/* 80 */     return dto;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\finance\bs\FinancePayByCCBConfirmBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
