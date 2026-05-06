/*    */ package WEB.com.insigma.siis.local.module.unemploymentmgmt.payinfoalter;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.benefitpay.entity.Acd3;
/*    */ import com.insigma.siis.local.business.benefitpay.entity.Acd4;
/*    */ import com.insigma.siis.local.business.benefitpay.entity.Acd4Id;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.unemployment.bs.UnemploymentRegDTO;
/*    */ import com.insigma.siis.local.business.unemployment.entity.Jca6;
/*    */ import com.insigma.siis.local.util.DateUtil;
/*    */ import com.insigma.siis.local.util.SysCal;
/*    */ import java.util.List;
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
/*    */ public class PayInfoAlterVS
/*    */   extends VSSupport
/*    */ {
/*    */   public String checkPerson(String aac001) throws AppException {
/* 34 */     HBSession sess = HBUtil.getHBSession();
/* 35 */     Long aae002 = new Long(DateUtil.getYM((new SysCal()).getSysdate()).intValue());
/* 36 */     Long aae002_d = new Long(DateUtil.addMonths(aae002.intValue(), -6));
/* 37 */     List<Jca6> list_jca6 = sess.createQuery("from Jca6 where aae002<=" + aae002 + " and aae002>=" + aae002_d + " and aac001=" + aac001).list();
/* 38 */     if (list_jca6 == null || list_jca6.size() <= 0)
/* 39 */       throw new AppException("璇ヤ汉鍛樻病鍔炵悊杩団€滃啘宸ュ彂鏀惧姙鐞嗏€濅笟鍔★紒"); 
/* 40 */     if (list_jca6.size() > 1) {
/* 41 */       throw new AppException("璇ヤ汉鍛樺湪" + aae002 + "鍔炵悊杩囧娆♀€滃啘宸ュ彂鏀惧姙鐞嗏€濅笟鍔★紒");
/*    */     }
/* 43 */     return (((Jca6)list_jca6.get(0)).getAae010() == null) ? "" : ((Jca6)list_jca6.get(0)).getAae010();
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(UnemploymentRegDTO unemploymentregDTO) throws AppException {
/* 53 */     Long aaz002 = BusinessLogBS.initializeBusLog("J10010", "2");
/* 54 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD3");
/* 55 */     Long aae002 = new Long(DateUtil.getYM((new SysCal()).getSysdate()).intValue());
/* 56 */     Long aae002_d = new Long(DateUtil.addMonths(aae002.intValue(), -6));
/* 57 */     HBSession sess = HBUtil.getHBSession();
/* 58 */     Jca6 jca6 = (Jca6)sess.createQuery("from Jca6 where aac001=" + unemploymentregDTO.getAac001() + " and aae002>=" + aae002_d + " and aae002<=" + aae002).uniqueResult();
/* 59 */     if (jca6 == null) {
/* 60 */       throw new AppException("淇敼鐨勪汉鍛樹俊鎭笉瀛樺湪锛?);
/*    */     }
/*    */     
/* 63 */     Acd3 acd3 = new Acd3();
/* 64 */     acd3.setAac001(unemploymentregDTO.getAac001());
/* 65 */     acd3.setAae002(aae002);
/* 66 */     acd3.setAaz002(aaz002);
/* 67 */     acd3.setAaz159(jca6.getAaz159());
/* 68 */     acd3.setAaz308(aaz308);
/* 69 */     sess.save(acd3);
/* 70 */     Acd4 acd4 = new Acd4();
/* 71 */     Acd4Id id = new Acd4Id();
/* 72 */     id.setAaz308(aaz308);
/* 73 */     id.setEae001("JCA6");
/* 74 */     id.setEae015("AAE010");
/* 75 */     acd4.setId(id);
/* 76 */     acd4.setEae016((jca6.getAae010() == null) ? " " : jca6.getAae010());
/* 77 */     acd4.setEae017(unemploymentregDTO.getAae010());
/* 78 */     sess.save(acd4);
/* 79 */     jca6.setAae010(unemploymentregDTO.getAae010());
/* 80 */     sess.update(jca6);
/*    */ 
/*    */     
/* 83 */     AuditManager.addAudit(aaz002);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\modul\\unemploymentmgmt\payinfoalter\PayInfoAlterVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
