/*    */ package WEB.com.insigma.siis.local.business.unemployment.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.fundcollect.entity.Ac43;
/*    */ import com.insigma.siis.local.business.unemployment.bs.EnterpriseAlertSaveDTO;
/*    */ import com.insigma.siis.local.common.IEvent;
/*    */ import java.util.List;
/*    */ import org.hibernate.Query;
/*    */ 
/*    */ 
/*    */ public class EnterpriseAlertBS
/*    */   extends BSSupport
/*    */   implements IEvent
/*    */ {
/*    */   private EnterpriseAlertSaveDTO savedto;
/*    */   
/*    */   public EnterpriseAlertSaveDTO getSavedto() {
/* 21 */     return this.savedto;
/*    */   }
/*    */   
/*    */   public void setSavedto(EnterpriseAlertSaveDTO savedto) {
/* 25 */     this.savedto = savedto;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit() throws AppException {}
/*    */ 
/*    */ 
/*    */   
/*    */   public void load(Long aaz308) throws AppException {}
/*    */ 
/*    */ 
/*    */   
/*    */   public Object save() throws AppException {
/* 40 */     HBSession sess = HBUtil.getHBSession();
/* 41 */     Query Ac43Query = sess.createQuery("from Ac43  t where t.aac001=:aac001  and t.aae140='50'  and t.aae003 >=:aae002  and  t.aae003 <=:aae002_1  order by t.aae002 desc");
/* 42 */     Ac43Query.setLong("aac001", this.savedto.getAac001().longValue());
/* 43 */     Ac43Query.setLong("aae002_1", this.savedto.getAae002_1().longValue());
/* 44 */     Ac43Query.setLong("aae002", this.savedto.getAae002().longValue());
/* 45 */     List<Ac43> Ac43Lst = Ac43Query.list();
/* 46 */     if (!Ac43Lst.isEmpty()) {
/* 47 */       for (int i = 0; i < Ac43Lst.size(); i++) {
/*    */ 
/*    */ 
/*    */         
/* 51 */         Ac43 oldac43 = Ac43Lst.get(i);
/* 52 */         oldac43.setAaz001(this.savedto.getAaz001());
/* 53 */         oldac43.setAae017(this.savedto.getAae017());
/* 54 */         sess.update(oldac43);
/*    */       } 
/*    */     }
/* 57 */     return null;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\busines\\unemployment\bs\EnterpriseAlertBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
