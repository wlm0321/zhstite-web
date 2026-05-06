/*    */ package WEB.com.insigma.siis.local.business.finance.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.finance.bs.FinancePayDTO;
/*    */ import com.insigma.siis.local.business.finance.entity.Adf7;
/*    */ import com.insigma.siis.local.business.zerobalance.RequestMessage;
/*    */ import com.insigma.siis.local.business.zerobalance.ResponseMessage;
/*    */ import com.insigma.siis.local.util.DateUtil;
/*    */ import java.sql.CallableStatement;
/*    */ import java.sql.SQLException;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import org.hibernate.Query;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class CentralizedPaymentBS2
/*    */   extends BSSupport
/*    */ {
/*    */   public List<FinancePayDTO> queryPayInfo(String balanceproject, Long begin, Long end) throws AppException {
/* 29 */     HBSession sess = HBUtil.getHBSession();
/* 30 */     StringBuffer hql = new StringBuffer("select a from Adf7 a where  a.resultcode='0' ");
/*    */     
/* 32 */     if (balanceproject != null && !balanceproject.equals("")) {
/* 33 */       hql.append(" and a.balanceproject='" + balanceproject + "'");
/*    */     }
/* 35 */     hql.append(" and to_char(a.transdate, 'yyyymmdd') between " + begin + " and " + end);
/* 36 */     hql.append(" order by a.ezd001");
/*    */     
/* 38 */     Query query = sess.createQuery(hql.toString());
/*    */     
/* 40 */     List<Adf7> listAdf7 = query.list();
/* 41 */     List<FinancePayDTO> list = new ArrayList<FinancePayDTO>();
/*    */     
/* 43 */     for (Adf7 i : listAdf7) {
/* 44 */       FinancePayDTO dto = new FinancePayDTO();
/* 45 */       BeanUtil.propertyCopy(i, dto);
/* 46 */       list.add(dto);
/*    */     } 
/* 48 */     return list;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(String ezd001s) throws AppException {
/* 54 */     HBSession sess = HBUtil.getHBSession();
/* 55 */     Query query = sess.createQuery("select a from Adf7 a where  a.resultcode='0'  and a.ezd001 in (" + 
/* 56 */         ezd001s + ") order by a.ezd001");
/*    */     
/* 58 */     List<Adf7> listAdf7 = query.list();
/* 59 */     for (Adf7 adf7 : listAdf7) {
/* 60 */       adf7.setProcdate(HBUtil.getSysdate());
/* 61 */       adf7.setTransdate(HBUtil.getSysdate());
/* 62 */       adf7.setTransno("TNO" + DateUtil.dateToCompactString(HBUtil.getSysdate()) + Long.parseLong(HBUtil.getSequence("CZ_ID_SEQ")));
/* 63 */       sess.update(adf7);
/* 64 */       RequestMessage rm = new RequestMessage();
/* 65 */       String xml = rm.CZ614(adf7.getEzd001());
/* 66 */       ResponseMessage rms = new ResponseMessage();
/* 67 */       rms.setXml(xml);
/* 68 */       String eaz052s = rms.fromXmlByPay();
/* 69 */       if (eaz052s == null || eaz052s == "") {
/* 70 */         throw new AppException("鏁版嵁浼犺緭閿欒");
/*    */       }
/*    */       
/* 73 */       adf7.setVouno(eaz052s);
/* 74 */       adf7.setResultcode("1");
/* 75 */       sess.update(adf7);
/*    */     } 
/*    */   }
/*    */   
/*    */   public void monthsendfinanace(Long begin, Long end) throws AppException {
/* 80 */     HBSession session = HBUtil.getHBSession();
/* 81 */     CallableStatement proc = null;
/* 82 */     String msg = "";
/*    */     try {
/* 84 */       proc = session.connection().prepareCall(
/* 85 */           "{ call sbm_medcare.P_YEARSENDFINANCE(?,?) }");
/*    */       
/* 87 */       proc.setLong(1, begin.longValue());
/* 88 */       proc.setLong(2, end.longValue());
/* 89 */       proc.execute();
/* 90 */     } catch (Exception e) {
/* 91 */       throw new AppException("鐢熸垚骞寸粨绠楃洿鎺ユ敮浠樺紓甯? + msg, e);
/*    */     } finally {
/*    */       try {
/* 94 */         if (proc != null)
/* 95 */           proc.close(); 
/* 96 */       } catch (SQLException ex) {
/* 97 */         throw new AppException("", ex);
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\finance\bs\CentralizedPaymentBS2.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
