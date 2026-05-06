/*     */ package WEB.com.insigma.siis.local.business.oldage.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitPayBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.FixBenefitItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Aa17;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac61;
/*     */ import com.insigma.siis.local.business.oldage.bs.BenefitItemDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.PrintRetireespayrollDTO;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ic10;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class PrintRetireespayrollBS
/*     */   extends BSSupport
/*     */ {
/*     */   PrintRetireespayrollDTO dto;
/*     */   
/*     */   public PrintRetireespayrollDTO canEnjoyFixBenefit(Long aac001, String start, String end, String yn) throws AppException {
/*  29 */     HBSession sess = HBUtil.getHBSession();
/*  30 */     this.dto = new PrintRetireespayrollDTO();
/*  31 */     List<BenefitItemDTO> items = new ArrayList<BenefitItemDTO>();
/*  32 */     Query ac60Query = sess
/*  33 */       .createQuery("from Ac60 t where t.id.aac001=:aac001 and t.id.eae003 in('10','11','13','16')");
/*  34 */     ac60Query.setLong("aac001", aac001.longValue());
/*  35 */     Ac60 ac60 = new Ac60();
/*     */     
/*  37 */     if (ac60Query.list().isEmpty()) {
/*  38 */       throw new AppException("璇ヤ汉鍛樹笉浜彈鍏昏€佸緟閬?);
/*     */     }
/*     */     
/*  41 */     Query ic10Query = sess
/*  42 */       .createQuery("from Ic10 t where t.id.aac001=:aac001");
/*  43 */     ic10Query.setLong("aac001", aac001.longValue());
/*  44 */     Ic10 ic10 = new Ic10();
/*  45 */     ic10 = ic10Query.list().get(0);
/*  46 */     ac60 = ac60Query.list().get(0);
/*  47 */     this.dto.setEae003(ac60.getId().getEae003());
/*  48 */     this.dto.setAic161(ic10.getAic161());
/*     */     
/*  50 */     List<FixBenefitItemDTO> oldLst = BenefitPayBS.retrieveFixBenefitItems(aac001, ac60.getId().getEae003());
/*     */     
/*  52 */     for (FixBenefitItemDTO dto : oldLst) {
/*     */       
/*  54 */       BenefitItemDTO benefitItemDTO = new BenefitItemDTO();
/*  55 */       benefitItemDTO.setAaa036(dto.getAaa036());
/*  56 */       benefitItemDTO.setAae019(dto.getAae019());
/*     */       
/*  58 */       String sql_aa17 = "from Aa17 t where t.aaa036=:aaa036";
/*  59 */       Query Query_aa17 = sess.createQuery(sql_aa17);
/*  60 */       Query_aa17.setString("aaa036", dto.getAaa036());
/*  61 */       Aa17 aa17 = (Aa17)Query_aa17.uniqueResult();
/*  62 */       benefitItemDTO.setAaa037(aa17.getAaa037());
/*  63 */       benefitItemDTO.setEae005(aa17.getEae005());
/*     */       
/*  65 */       Ac61 ac61 = HBUtil.getHBSession().createQuery(
/*  66 */           "from Ac61 where aac001=:aac001 and aaa036=:aaa036")
/*  67 */         .setLong("aac001", aac001.longValue()).setString("aaa036", 
/*  68 */           dto.getAaa036()).list().get(0);
/*  69 */       benefitItemDTO.setAae041(ac61.getAae041());
/*  70 */       benefitItemDTO.setAae042(ac61.getAae042());
/*     */       
/*  72 */       items.add(benefitItemDTO);
/*     */     } 
/*  74 */     this.dto.setOldLst(items);
/*     */ 
/*     */     
/*  77 */     String hql = "select d.txgz  from ac01 a,ac60 b,ae10 c, (select a.aac001,a.eae003,sum(b.aae019) txgz from ac82 a,ac83 b where a.eaz047=b.eaz047  and a.eae003 in ('" + 
/*     */ 
/*     */       
/*  80 */       this.dto.getEae003() + "')";
/*     */     
/*  82 */     if (start != null && (end == null || end.equals(""))) {
/*  83 */       hql = String.valueOf(hql) + " and b.eac064=" + start;
/*  84 */     } else if (start != null && end != null) {
/*  85 */       hql = String.valueOf(hql) + " and b.eac064>= " + start + " and b.eac064<=" + end;
/*     */     } 
/*  87 */     if (yn.equals("1")) {
/*  88 */       hql = String.valueOf(hql) + " and a.aac001=" + aac001 + " group by a.aac001,a.eae003) d " + 
/*  89 */         "where a.aac001=b.aac001 and a.aac001=d.aac001 " + 
/*  90 */         "and b.eae003=d.eae003 and b.aaz001=c.aaz001 and a.aac001=" + aac001;
/*     */     } else {
/*  92 */       hql = String.valueOf(hql) + " and a.aac001=" + aac001 + " and a.eae014='0' group by a.aac001,a.eae003) d " + 
/*  93 */         "where a.aac001=b.aac001 and a.aac001=d.aac001 " + 
/*  94 */         "and b.eae003=d.eae003 and b.aaz001=c.aaz001 and a.aac001=" + aac001;
/*     */     } 
/*  96 */     System.out.println(hql);
/*  97 */     List<E> query = sess.createSQLQuery(hql).list();
/*  98 */     Double money = null;
/*  99 */     if (!query.isEmpty()) {
/* 100 */       money = new Double(query.get(0).toString());
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 107 */     this.dto.setMoney(money);
/*     */     
/* 109 */     return this.dto;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\oldage\bs\PrintRetireespayrollBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
