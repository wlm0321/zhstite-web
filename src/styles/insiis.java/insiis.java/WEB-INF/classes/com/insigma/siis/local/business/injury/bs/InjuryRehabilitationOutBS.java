/*    */ package WEB.com.insigma.siis.local.business.injury.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.common.entity.Ab01;
/*    */ import com.insigma.siis.local.business.common.entity.Ae10;
/*    */ import com.insigma.siis.local.business.injury.bs.CompanyInfoDTO;
/*    */ import com.insigma.siis.local.business.injury.bs.InjuryRehabilitionOutDTO;
/*    */ import com.insigma.siis.local.business.injury.entity.Lc15;
/*    */ import com.insigma.siis.local.common.IEvent;
/*    */ import org.hibernate.Query;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class InjuryRehabilitationOutBS
/*    */   extends BSSupport
/*    */   implements IEvent
/*    */ {
/*    */   InjuryRehabilitionOutDTO injuryDTO;
/*    */   
/*    */   public CompanyInfoDTO findCompanyCode(CompanyInfoDTO dto) throws AppException {
/* 26 */     HBSession session = HBUtil.getHBSession();
/*    */     
/* 28 */     String hql = "from Ab01 a where a.aaz001=:aaz001";
/* 29 */     Query query = session.createQuery(hql);
/* 30 */     query.setLong("aaz001", dto.getAaz001().longValue());
/* 31 */     Ab01 ab01 = (Ab01)query.uniqueResult();
/* 32 */     if (ab01 == null) {
/* 33 */       throw new AppException("璇ュ崟浣嶄笉瀛樺湪锛佽涓庣鐞嗗憳鑱旂郴锛?);
/*    */     }
/* 35 */     dto.setAab001(ab01.getAab001());
/*    */     
/* 37 */     hql = "from Ae10 a where a.aaz001=:aaz001";
/* 38 */     query = session.createQuery(hql);
/* 39 */     query.setLong("aaz001", dto.getAaz001().longValue());
/* 40 */     Ae10 ae10 = (Ae10)query.uniqueResult();
/* 41 */     if (ae10 == null) {
/* 42 */       throw new AppException("璇ュ崟浣嶄笉瀛樺湪锛佽涓庣鐞嗗憳鑱旂郴锛?);
/*    */     }
/* 44 */     dto.setAab004(ae10.getAab004());
/*    */     
/* 46 */     return dto;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public InjuryRehabilitionOutDTO getInjuryDTO() {
/* 52 */     return this.injuryDTO;
/*    */   }
/*    */   
/*    */   public void setInjuryDTO(InjuryRehabilitionOutDTO injuryDTO) {
/* 56 */     this.injuryDTO = injuryDTO;
/*    */   }
/*    */   
/*    */   public Object save() throws AppException {
/* 60 */     HBSession sess = HBUtil.getHBSession();
/* 61 */     Lc15 lc15 = new Lc15();
/* 62 */     BeanUtil.propertyCopy(this.injuryDTO, lc15);
/*    */     
/* 64 */     sess.save(lc15);
/* 65 */     return null;
/*    */   }
/*    */   
/*    */   public void audit() throws AppException {}
/*    */   
/*    */   public void load(Long aaz308) throws AppException {}
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\injury\bs\InjuryRehabilitationOutBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
