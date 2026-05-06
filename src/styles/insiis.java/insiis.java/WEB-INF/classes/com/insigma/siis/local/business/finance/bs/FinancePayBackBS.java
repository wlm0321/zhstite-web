/*    */ package WEB.com.insigma.siis.local.business.finance.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.sys.oplog.OpLogManager;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.finance.bs.FinancePayDTO;
/*    */ import com.insigma.siis.local.business.finance.entity.Adf7;
/*    */ import com.insigma.siis.local.business.zerobalance.RequestMessage;
/*    */ import com.insigma.siis.local.business.zerobalance.ResponseMessage;
/*    */ import com.insigma.siis.local.util.DateUtil;
/*    */ import java.text.SimpleDateFormat;
/*    */ import java.util.ArrayList;
/*    */ import java.util.Date;
/*    */ import java.util.List;
/*    */ import org.hibernate.Query;
/*    */ 
/*    */ public class FinancePayBackBS
/*    */   extends BSSupport {
/*    */   public List<FinancePayDTO> queryPayInfo(String vouno, Long begin, Long end) throws AppException {
/* 23 */     HBSession sess = HBUtil.getHBSession();
/* 24 */     Query query = sess.createQuery("select a from Adf7 a where  a.vouno=:vouno  and to_char(a.transdate, 'yyyymmdd') between :begin and :end");
/*    */     
/* 26 */     query.setString("vouno", vouno);
/* 27 */     query.setLong("begin", begin.longValue());
/* 28 */     query.setLong("end", end.longValue());
/*    */ 
/*    */     
/* 31 */     List<Adf7> listAdf7 = query.list();
/* 32 */     List<FinancePayDTO> list = new ArrayList<FinancePayDTO>();
/*    */     
/* 34 */     for (Adf7 i : listAdf7) {
/* 35 */       FinancePayDTO dto = new FinancePayDTO();
/* 36 */       BeanUtil.propertyCopy(i, dto);
/* 37 */       list.add(dto);
/*    */     } 
/* 39 */     return list;
/*    */   }
/*    */   
/*    */   public void save(Long ezd001) throws AppException {
/* 43 */     HBSession sess = HBUtil.getHBSession();
/* 44 */     Adf7 adf7 = (Adf7)sess.load(Adf7.class, ezd001);
/* 45 */     adf7.setEae024("1");
/* 46 */     Long opseno = new Long(OpLogManager.getOpseno());
/* 47 */     adf7.setOpseno(opseno);
/* 48 */     String Recebanknodecode = adf7.getRecebanknodecode();
/* 49 */     adf7.setRecebanknodecode("0");
/* 50 */     sess.update(adf7);
/*    */     
/* 52 */     if (adf7.getMoney().doubleValue() > 0.0D) {
/* 53 */       RequestMessage rm = new RequestMessage();
/* 54 */       Adf7 adf7_back = new Adf7();
/* 55 */       BeanUtil.propertyCopy(adf7, adf7_back);
/* 56 */       Long ezd001_new = Long.valueOf(HBUtil.getSequence("SQ_EZD001"));
/* 57 */       Date transdate = HBUtil.getSysdate();
/* 58 */       SimpleDateFormat df = new SimpleDateFormat("hh:mm:ss");
/* 59 */       String transno = "TNO" + DateUtil.dateToCompactString(transdate) + Long.parseLong(HBUtil.getSequence("CZ_ID_SEQ"));
/* 60 */       adf7_back.setEzd001(ezd001_new);
/* 61 */       adf7_back.setTransno(transno);
/* 62 */       adf7_back.setRemark(adf7.getVouno());
/* 63 */       sess.save(adf7_back);
/*    */       
/* 65 */       String xml = rm.CZ614(ezd001_new);
/* 66 */       ResponseMessage rms = new ResponseMessage();
/* 67 */       rms.setXml(xml);
/* 68 */       String eaz052s = rms.fromXmlByPay();
/* 69 */       if (eaz052s == null || eaz052s == "") {
/* 70 */         throw new AppException("鏁版嵁浼犺緭閿欒");
/*    */       }
/*    */       
/* 73 */       adf7_back.setVouno(eaz052s);
/* 74 */       sess.update(adf7_back);
/*    */     } 
/* 76 */     adf7.setRecebanknodecode(Recebanknodecode);
/* 77 */     sess.update(adf7);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\finance\bs\FinancePayBackBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
