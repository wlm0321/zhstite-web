/*    */ package WEB.com.insigma.siis.local.business.finance.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.sys.oplog.OpLogManager;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.finance.bs.FinanceSendDTO;
/*    */ import com.insigma.siis.local.business.finance.entity.Adf2;
/*    */ import com.insigma.siis.local.business.zerobalance.RequestMessage;
/*    */ import com.insigma.siis.local.business.zerobalance.ResponseMessage;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import org.hibernate.Query;
/*    */ 
/*    */ public class FinanceZeroSendBS extends BSSupport {
/*    */   public List<FinanceSendDTO> querySendInfo(Long aac001, Long begin, Long end) throws AppException {
/* 19 */     HBSession sess = HBUtil.getHBSession();
/* 20 */     Query query = sess.createQuery("from Adf2 a where a.ezd404 is null and a.ezd003<=0 and (a.aac001=:aac001 or :aac001=0) and a.ezd404 is null and to_char(a.aae036,'yyyymmdd') between :begin and :end");
/* 21 */     query.setLong("aac001", aac001.longValue());
/* 22 */     query.setLong("begin", begin.longValue());
/* 23 */     query.setLong("end", end.longValue());
/*    */ 
/*    */ 
/*    */     
/* 27 */     List<Adf2> listAdf2 = query.list();
/* 28 */     List<FinanceSendDTO> list = new ArrayList<FinanceSendDTO>();
/*    */     
/* 30 */     for (Adf2 i : listAdf2) {
/* 31 */       FinanceSendDTO dto = new FinanceSendDTO();
/* 32 */       BeanUtil.propertyCopy(i, dto);
/* 33 */       list.add(dto);
/*    */     } 
/* 35 */     return list;
/*    */   }
/*    */   
/*    */   public void save(Long ezd001) throws AppException {
/* 39 */     String CZ615CTRL = HBUtil.getValueFromTab("aaa005", "aa01", "aaa001='CZ615CTRL'");
/*    */     
/* 41 */     HBSession sess = HBUtil.getHBSession();
/* 42 */     Adf2 adf2 = (Adf2)sess.load(Adf2.class, ezd001);
/* 43 */     if (CZ615CTRL.equals("1")) {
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
/* 57 */       String xml = (new RequestMessage()).CZ615(ezd001);
/* 58 */       ResponseMessage rms = new ResponseMessage();
/* 59 */       rms.setXml(xml);
/* 60 */       String ezd404 = rms.fromXmlByPayr();
/* 61 */       if (ezd404 == null || ezd404 == "") {
/* 62 */         throw new AppException("鏁版嵁浼犺緭閿欒");
/*    */       }
/* 64 */       Adf2 adf2_update = (Adf2)sess.load(Adf2.class, ezd001);
/* 65 */       adf2_update.setEzd404(ezd404);
/* 66 */       adf2_update.setOpseno(new Long(OpLogManager.getOpseno()));
/* 67 */       sess.update(adf2_update);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\finance\bs\FinanceZeroSendBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
