/*    */ package WEB.com.insigma.siis.local.business.injury.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*    */ import com.insigma.siis.local.business.common.entity.Ac01;
/*    */ import com.insigma.siis.local.business.common.entity.Ae10;
/*    */ import com.insigma.siis.local.business.injury.bs.InjuryInfoRegDTO;
/*    */ import com.insigma.siis.local.business.injury.entity.Lc21;
/*    */ import com.insigma.siis.local.business.injury.entity.Lc22;
/*    */ import com.insigma.siis.local.common.IEvent;
/*    */ import java.util.Calendar;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class InjuryInfoRegBS
/*    */   implements IEvent
/*    */ {
/* 22 */   InjuryInfoRegDTO dto = null;
/* 23 */   Lc21 lc21 = null;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public InjuryInfoRegDTO getInfo(String aae135) throws AppException {
/* 32 */     HBSession sess = HBUtil.getHBSession();
/* 33 */     InjuryInfoRegDTO dto = new InjuryInfoRegDTO();
/* 34 */     String hql = "from Ac01 where aae135='" + aae135 + "'";
/* 35 */     List<Ac01> lst = sess.createQuery(hql).list();
/* 36 */     if (lst.size() == 0) {
/* 37 */       return null;
/*    */     }
/* 39 */     BeanUtil.propertyCopy(lst.get(0), dto);
/* 40 */     String hql2 = "from Ac20 where aac001=" + ((Ac01)lst.get(0)).getAac001() + " order by aaz157";
/* 41 */     List<Ac20> ac20Lst = sess.createQuery(hql2).list();
/* 42 */     if (ac20Lst.size() > 0) {
/* 43 */       List<Ae10> ae10Lst = sess.createQuery("from Ae10 where aaz001=" + ((Ac20)ac20Lst.get(ac20Lst.size() - 1)).getAaz001()).list();
/* 44 */       if (ae10Lst.size() > 0) {
/* 45 */         dto.setAae044(((Ae10)ae10Lst.get(0)).getAab004());
/*    */       }
/*    */     } 
/* 48 */     return dto;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Object save() throws AppException {
/* 55 */     HBSession sess = HBUtil.getHBSession();
/* 56 */     Calendar c = Calendar.getInstance();
/* 57 */     String year = (new StringBuilder(String.valueOf(c.get(1)))).toString();
/* 58 */     String month = (new StringBuilder(String.valueOf(c.get(2)))).toString();
/* 59 */     this.dto.setAae002(Long.valueOf(Long.parseLong(String.valueOf(year) + month)));
/* 60 */     Lc21 lc21 = new Lc21();
/* 61 */     BeanUtil.propertyCopy(this.dto, lc21);
/* 62 */     sess.save(lc21);
/* 63 */     return null;
/*    */   }
/*    */   
/*    */   public void load(Long aaz308) throws AppException {
/* 67 */     HBSession sess = HBUtil.getHBSession();
/* 68 */     this.lc21 = (Lc21)sess.get(Lc21.class, aaz308);
/*    */   }
/*    */   public void audit() throws AppException {
/* 71 */     Lc22 lc22 = new Lc22();
/* 72 */     BeanUtil.propertyCopy(this.lc21, lc22);
/* 73 */     lc22.setElc025(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_ELC025"))));
/* 74 */     HBSession sess = HBUtil.getHBSession();
/* 75 */     sess.save(lc22);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public InjuryInfoRegDTO getDto() {
/* 82 */     return this.dto;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void setDto(InjuryInfoRegDTO dto) {
/* 89 */     this.dto = dto;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\injury\bs\InjuryInfoRegBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
