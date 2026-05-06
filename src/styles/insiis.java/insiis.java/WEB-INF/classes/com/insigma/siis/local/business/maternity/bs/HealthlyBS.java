/*    */ package WEB.com.insigma.siis.local.business.maternity.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.common.entity.Ab01;
/*    */ import com.insigma.siis.local.business.common.entity.Ae10;
/*    */ import com.insigma.siis.local.business.maternity.bs.CompanyInfoDTO;
/*    */ import com.insigma.siis.local.business.maternity.bs.HealthlyDTO;
/*    */ import com.insigma.siis.local.business.maternity.entity.Mc04;
/*    */ import com.insigma.siis.local.common.IEvent;
/*    */ import org.hibernate.Query;
/*    */ 
/*    */ public class HealthlyBS
/*    */   implements IEvent {
/*    */   private HealthlyDTO hdto;
/*    */   
/*    */   public HealthlyDTO getHdto() {
/* 20 */     return this.hdto;
/*    */   }
/*    */   
/*    */   public void setHdto(HealthlyDTO hdto) {
/* 24 */     this.hdto = hdto;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public CompanyInfoDTO findCompanyCode(CompanyInfoDTO dto) throws AppException {
/* 36 */     HBSession session = HBUtil.getHBSession();
/* 37 */     String hql = "from Ab01 a where a.aaz001=:aaz001";
/* 38 */     Query query = session.createQuery(hql);
/* 39 */     query.setLong("aaz001", dto.getAaz001().longValue());
/* 40 */     Ab01 ab01 = (Ab01)query.uniqueResult();
/* 41 */     if (ab01 == null) {
/* 42 */       throw new AppException("璇ュ崟浣嶄笉瀛樺湪锛佽涓庣鐞嗗憳鑱旂郴锛?);
/*    */     }
/* 44 */     dto.setAab001(ab01.getAab001());
/*    */     
/* 46 */     hql = "from Ae10 a where a.aaz001=:aaz001";
/* 47 */     query = session.createQuery(hql);
/* 48 */     query.setLong("aaz001", dto.getAaz001().longValue());
/* 49 */     Ae10 ae10 = (Ae10)query.uniqueResult();
/* 50 */     if (ae10 == null) {
/* 51 */       throw new AppException("璇ュ崟浣嶄笉瀛樺湪锛佽涓庣鐞嗗憳鑱旂郴锛?);
/*    */     }
/* 53 */     dto.setAab004(ae10.getAab004());
/*    */     
/* 55 */     return dto;
/*    */   }
/*    */ 
/*    */   
/*    */   public void audit() throws AppException {
/* 60 */     HBSession sess = HBUtil.getHBSession();
/*    */     
/* 62 */     Long aaz308 = this.hdto.getAaz308();
/*    */     
/* 64 */     String hql = "from Lc31 lc where lc.aaz308=:aaz308 and lc.aae100=:aae100";
/* 65 */     Query query = sess.createQuery(hql);
/* 66 */     query.setLong("aaz308", aaz308.longValue());
/* 67 */     query.setString("aae100", "0");
/* 68 */     Mc04 mc04 = (Mc04)query.uniqueResult();
/*    */     
/* 70 */     mc04.setAae100("1");
/* 71 */     sess.update(mc04);
/*    */   }
/*    */ 
/*    */   
/*    */   public void load(Long aaz308) throws AppException {
/* 76 */     HBSession sess = HBUtil.getHBSession();
/*    */     
/* 78 */     String hql = "from Mc04 lc where lc.aaz308=:aaz308 and lc.aae100=:aae100";
/* 79 */     Query query = sess.createQuery(hql);
/* 80 */     query.setLong("aaz308", aaz308.longValue());
/* 81 */     query.setString("aae100", "0");
/* 82 */     Mc04 mc04 = (Mc04)query.uniqueResult();
/* 83 */     BeanUtil.propertyCopy(mc04, this.hdto);
/*    */   }
/*    */ 
/*    */   
/*    */   public Object save() throws AppException {
/* 88 */     Mc04 mc04 = new Mc04();
/* 89 */     BeanUtil.propertyCopy(this.hdto, mc04);
/* 90 */     mc04.setAae100("1");
/* 91 */     mc04.setEjc005("1");
/* 92 */     HBSession sess = HBUtil.getHBSession();
/* 93 */     sess.save(mc04);
/* 94 */     sess.flush();
/* 95 */     return null;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\maternity\bs\HealthlyBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
