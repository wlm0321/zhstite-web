/*    */ package WEB.com.insigma.siis.local.module.cooperativemedicalcare.treatmenttimechange;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*    */ import com.insigma.siis.local.business.cooperativemedicalcare.bs.TreatmentTimeChangeBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.blacklistmgmt.entity.Kc51;
/*    */ import com.insigma.siis.local.business.transfer.entity.IC01B;
/*    */ import com.insigma.siis.local.module.cooperativemedicalcare.treatmenttimechange.TreatmentTimeChangeVS;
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
/*    */ 
/*    */ final class null
/*    */   implements IEventAudit
/*    */ {
/*    */   public void eventAudit(Long aaz308, String aaz309) throws AppException {
/* 56 */     HBSession sess = HBUtil.getHBSession();
/* 57 */     List<IC01B> li = sess.createQuery(" from IC01B where aaz308=" + aaz308).list();
/* 58 */     if (li.size() > 0) {
/* 59 */       List<Kc51> li_kc51 = sess.createQuery(" from Kc51 where ekz004=" + ((IC01B)li.get(0)).getAaz341()).list();
/* 60 */       if (li_kc51.size() > 0) {
/* 61 */         ((Kc51)li_kc51.get(0)).setAae100("1");
/* 62 */         sess.update(li_kc51.get(0));
/*    */       } 
/*    */     } 
/*    */     
/* 66 */     if (aaz309.equalsIgnoreCase("AC21")) {
/* 67 */       TreatmentTimeChangeBS bs = new TreatmentTimeChangeBS();
/* 68 */       bs.setAaz308_2(aaz308);
/* 69 */       bs.audit();
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\cooperativemedicalcare\treatmenttimechange\TreatmentTimeChangeVS$1.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
