/*    */ package WEB.com.insigma.siis.local.business.injury.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.injury.bs.InjuryEgressHospitalizeDTO;
/*    */ import com.insigma.siis.local.business.injury.entity.Lc16;
/*    */ import com.insigma.siis.local.common.IEvent;
/*    */ import com.lbs.leaf.cp.util.SysUtil;
/*    */ import java.util.List;
/*    */ import org.hibernate.Query;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class InjuryEgressHospitalizeBS
/*    */   extends BSSupport
/*    */   implements IEvent
/*    */ {
/*    */   private InjuryEgressHospitalizeDTO dto;
/*    */   private Lc16 lc16;
/*    */   
/*    */   public Object save() throws AppException {
/* 28 */     HBSession sess = HBUtil.getHBSession();
/* 29 */     Lc16 lc16 = new Lc16();
/* 30 */     BeanUtil.propertyCopy(this.dto, lc16);
/* 31 */     lc16.setAae016("0");
/* 32 */     lc16.setAae011(SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/* 33 */     lc16.setAae036(HBUtil.getSysdate());
/* 34 */     sess.save(lc16);
/* 35 */     return lc16.getAaz002();
/*    */   }
/*    */   
/*    */   public void load(Long aaz308) throws AppException {
/* 39 */     this.lc16 = (Lc16)HBUtil.getHBSession().load(Lc16.class, aaz308);
/*    */   }
/*    */   
/*    */   public void audit() throws AppException {
/* 43 */     this.lc16.setAae016("1");
/* 44 */     this.lc16.setAae014(SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/* 45 */     this.lc16.setAae015(HBUtil.getSysdate());
/* 46 */     HBUtil.getHBSession().update(this.lc16);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void goBack(InjuryEgressHospitalizeDTO eBS) throws AppException {
/* 55 */     HBSession sess = HBUtil.getHBSession();
/* 56 */     Query query = sess.createQuery("from Lc16 a where a.aaz308=:aaz308");
/* 57 */     query.setLong("aaz308", eBS.getAaz308().longValue());
/* 58 */     List<Lc16> Lc16Lst = query.list();
/* 59 */     Lc16 lc16 = Lc16Lst.get(0);
/* 60 */     lc16.setAae016("2");
/* 61 */     lc16.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 62 */     lc16.setAae036(HBUtil.getSysdate());
/* 63 */     sess.update(lc16);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public List<Lc16> queryInfo(Long aac001, Long aaz127) throws AppException {
/* 74 */     HBSession sess = HBUtil.getHBSession();
/* 75 */     Query query = sess.createQuery("from Lc16 a where a.aac001=:aac001 and a.aaz127=:aaz127");
/* 76 */     query.setLong("aac001", aac001.longValue());
/* 77 */     query.setLong("aaz127", aaz127.longValue());
/* 78 */     List<Lc16> list = query.list();
/* 79 */     return list;
/*    */   }
/*    */   
/*    */   public InjuryEgressHospitalizeDTO getDto() {
/* 83 */     return this.dto;
/*    */   }
/*    */   public void setDto(InjuryEgressHospitalizeDTO dto) {
/* 86 */     this.dto = dto;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\injury\bs\InjuryEgressHospitalizeBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
