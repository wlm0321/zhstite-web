/*    */ package WEB.com.insigma.siis.local.business.unemployment.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*    */ import com.insigma.siis.local.business.unemployment.bs.BenefitPayBackDTO;
/*    */ import com.insigma.siis.local.business.unemployment.entity.Jc10;
/*    */ import com.insigma.siis.local.business.unemployment.entity.Jc12;
/*    */ import com.insigma.siis.local.common.IEvent;
/*    */ import java.util.List;
/*    */ import org.hibernate.Hibernate;
/*    */ import org.hibernate.Query;
/*    */ import org.hibernate.SQLQuery;
/*    */ import org.hibernate.type.Type;
/*    */ 
/*    */ public class BenefitPayBackBS
/*    */   extends BSSupport
/*    */   implements IEvent
/*    */ {
/*    */   private BenefitPayBackDTO dto;
/*    */   
/*    */   public BenefitPayBackDTO getDto() {
/* 26 */     return this.dto;
/*    */   }
/*    */   
/*    */   public void setDto(BenefitPayBackDTO dto) {
/* 30 */     this.dto = dto;
/*    */   }
/*    */   
/*    */   public BenefitPayBackDTO findperson(Long aac001) throws AppException {
/* 34 */     BenefitPayBackDTO dto = new BenefitPayBackDTO();
/* 35 */     HBSession sess = HBUtil.getHBSession();
/* 36 */     Query queryAc60 = 
/* 37 */       HBUtil.getHBSession()
/* 38 */       .createQuery(
/* 39 */         "from Ac60 t where t.id.aac001=:aac001 and t.id.eae003 in ('50') order by t.eae007 desc");
/* 40 */     queryAc60.setLong("aac001", aac001.longValue());
/* 41 */     List<Ac60> Ac60Lst = queryAc60.list();
/*    */     
/* 43 */     if (Ac60Lst.isEmpty()) {
/* 44 */       throw new AppException("璇ヤ汉鍛樹笉浜彈澶变笟寰呴亣锛?);
/*    */     }
/*    */     
/* 47 */     dto.setEae007(((Ac60)Ac60Lst.get(0)).getEae007());
/* 48 */     dto.setEae008(((Ac60)Ac60Lst.get(0)).getEae008());
/*    */ 
/*    */     
/* 51 */     Query queryJc10 = HBUtil.getHBSession().createQuery(
/* 52 */         "from Jc10 where aac001=:aac001");
/* 53 */     queryJc10.setLong("aac001", aac001.longValue());
/* 54 */     List<Jc10> Jc10Lst = queryJc10.list();
/*    */     
/* 56 */     if (Jc10Lst.isEmpty()) {
/* 57 */       throw new AppException("鏃犺浜哄憳鐨勫け涓氭。妗堬紒");
/*    */     }
/* 59 */     dto.setEab036(((Jc10)Jc10Lst.get(0)).getEab036());
/* 60 */     dto.setAjc097(((Jc10)Jc10Lst.get(0)).getAjc097());
/* 61 */     dto.setEjc001(((Jc10)Jc10Lst.get(0)).getEjc001());
/*    */ 
/*    */     
/* 64 */     Long start = ((Ac60)Ac60Lst.get(0)).getEae007();
/* 65 */     String qs3 = "select count(*) as cnt from (select b.eac064 from Ac82 a,Ac83 b where a.eaz047 = b.eaz047 and aaa036 = :aaa036 and a.aac001 = :aac001 and b.eac064 >= :start group by eac064 having sum(aae019) > 0)";
/*    */ 
/*    */     
/* 68 */     SQLQuery query1 = sess.createSQLQuery(qs3);
/* 69 */     query1.setString("aaa036", "500001");
/* 70 */     query1.setLong("aac001", aac001.longValue());
/* 71 */     query1.setLong("start", start.longValue());
/* 72 */     query1.addScalar("cnt", (Type)Hibernate.LONG);
/* 73 */     Long aaa222 = (Long)query1.uniqueResult();
/* 74 */     dto.setAaa222(aaa222);
/* 75 */     dto.setAjc059(Long.valueOf(dto.getAjc097().longValue() - aaa222.longValue()));
/* 76 */     return dto;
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
/* 91 */     HBSession sess = HBUtil.getHBSession();
/* 92 */     Jc12 jc12 = new Jc12();
/* 93 */     BeanUtil.propertyCopy(this.dto, jc12);
/* 94 */     sess.save(jc12);
/* 95 */     return null;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\busines\\unemployment\bs\BenefitPayBackBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
