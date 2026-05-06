/*     */ package WEB.com.insigma.siis.local.business.unemployment.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.odin.framework.util.DateUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.common.bs.YearPolicyParaBS;
/*     */ import com.insigma.siis.local.business.unemployment.bs.EmploymentAddDTO;
/*     */ import com.insigma.siis.local.business.unemployment.bs.UnemploymentRegDTO;
/*     */ import com.insigma.siis.local.business.unemployment.entity.Jc20;
/*     */ import com.insigma.siis.local.business.unemployment.entity.Jcb1;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ public class EmploymentAddBS extends BSSupport implements IEvent {
/*     */   public EmploymentAddDTO getDto() {
/*  22 */     return this.dto;
/*     */   }
/*     */   private EmploymentAddDTO dto;
/*     */   public void setDto(EmploymentAddDTO dto) {
/*  26 */     this.dto = dto;
/*     */   }
/*     */   
/*     */   public UnemploymentRegDTO checkCanReg(Long aac001, Long aae002) throws AppException {
/*  30 */     UnemploymentRegDTO dto = new UnemploymentRegDTO();
/*     */     
/*  32 */     HBSession session = HBUtil.getHBSession();
/*  33 */     String hql = "from Jc20 a where a.aac001=:aac001 order by a.ajc090 desc";
/*  34 */     Query query = session.createQuery(hql);
/*  35 */     query.setLong("aac001", aac001.longValue());
/*  36 */     List<Jc20> jc20List = query.list();
/*  37 */     if (jc20List.size() == 0) {
/*  38 */       throw new AppException("璇ヤ汉鍛樻湭鐧昏锛?);
/*     */     }
/*     */ 
/*     */     
/*  42 */     Double ajc151 = Double.valueOf((new YearPolicyParaBS()).getYearPolicyPara("12", new Long(DateUtil.getYM((new SysCal()).getSysdate()).intValue())));
/*  43 */     Double ajc076 = Double.valueOf((new YearPolicyParaBS()).getYearPolicyPara("13", new Long(DateUtil.getYM((new SysCal()).getSysdate()).intValue())));
/*     */     
/*  45 */     String hql2 = "from Ac60 a where a.id.aac001=:aac001  and a.id.eae003=50";
/*  46 */     Query query2 = session.createQuery(hql2);
/*  47 */     query2.setLong("aac001", aac001.longValue());
/*  48 */     List<Ac60> Ac60List = query2.list();
/*     */     
/*  50 */     if (Ac60List.size() == 0) {
/*  51 */       throw new AppException("璇ヤ汉鍛樺湪鍙戞斁妗ｆ涓笉瀛樺湪锛?);
/*     */     }
/*  53 */     Ac60 ac60 = Ac60List.get(0);
/*  54 */     Jc20 jc20 = jc20List.get(0);
/*     */     
/*  56 */     dto.setEjc004(jc20.getEjc004());
/*  57 */     dto.setEjc001(jc20.getEjc001());
/*  58 */     dto.setAjc090(jc20.getAjc090());
/*  59 */     dto.setAjc151(ajc151);
/*  60 */     dto.setAjc076(ajc076);
/*  61 */     dto.setAjc093(jc20.getAjc093());
/*  62 */     dto.setAaz001(jc20.getAaz001());
/*  63 */     dto.setAaz159(jc20.getAaz159());
/*  64 */     dto.setEae007(ac60.getEae007());
/*  65 */     dto.setEae008(ac60.getEae008());
/*  66 */     dto.setEjc001(jc20.getEjc001());
/*  67 */     String hql1 = "from Jcb1 a where a.aac001=:aac001  and  a.aae002=:aae002";
/*  68 */     Query query1 = session.createQuery(hql1);
/*  69 */     query1.setLong("aac001", aac001.longValue());
/*  70 */     query1.setLong("aae002", aae002.longValue());
/*  71 */     List<Jcb1> jcb1List = query1.list();
/*  72 */     if (jcb1List.size() > 0) {
/*  73 */       throw new AppException("鏈湀浜哄憳鍦ㄥ簲鍙戝悕鍐屼腑鏈夎褰曪紒");
/*     */     }
/*  75 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/*  85 */     HBSession sess = HBUtil.getHBSession();
/*     */ 
/*     */     
/*  88 */     Jcb1 jcb1 = new Jcb1();
/*  89 */     List<Jcb1> jcb1list = sess.createQuery("from Jcb1 where aac001= " + this.dto.getAac001() + " and aae002= " + this.dto.getAae002()).list();
/*     */     
/*  91 */     if (!jcb1list.isEmpty()) {
/*  92 */       jcb1 = jcb1list.get(0);
/*  93 */       sess.delete(jcb1);
/*     */     } 
/*  95 */     Jcb1 jcb1_1 = new Jcb1();
/*  96 */     BeanUtil.propertyCopy(this.dto, jcb1_1);
/*  97 */     jcb1_1.setAjc090(DateUtil.parseDate(this.dto.getAjc090()));
/*  98 */     sess.save(jcb1_1);
/*     */ 
/*     */ 
/*     */     
/* 102 */     return null;
/*     */   }
/*     */   
/*     */   public void audit() throws AppException {}
/*     */   
/*     */   public void load(Long aaz308) throws AppException {}
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\busines\\unemployment\bs\EmploymentAddBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
