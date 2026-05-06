/*     */ package WEB.com.insigma.siis.local.business.unemployment.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.Arith;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.odin.framework.util.DateUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitConfirmItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac61;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac73;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac73Id;
/*     */ import com.insigma.siis.local.business.common.bs.YearPolicyParaBS;
/*     */ import com.insigma.siis.local.business.unemployment.bs.BenefitOutputDTO;
/*     */ import com.insigma.siis.local.business.unemployment.bs.CalcBenefitOutputDTO;
/*     */ import com.insigma.siis.local.business.unemployment.bs.UnemploymentBenefitConfirmEventBS;
/*     */ import com.insigma.siis.local.business.unemployment.bs.UnemploymentPayFeeDTO;
/*     */ import com.insigma.siis.local.business.unemployment.entity.Jc21;
/*     */ import com.insigma.siis.local.business.unemployment.entity.Jc21Id;
/*     */ import com.insigma.siis.local.business.unemployment.entity.Jca2;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.List;
/*     */ import org.hibernate.Hibernate;
/*     */ import org.hibernate.Query;
/*     */ import org.hibernate.SQLQuery;
/*     */ import org.hibernate.type.Type;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class BenefitOutputEventBs
/*     */   implements IEvent
/*     */ {
/*     */   private BenefitOutputDTO benefitOutputDTO;
/*     */   private List<BenefitConfirmItemDTO> ac73ItemLst;
/*     */   private List<UnemploymentPayFeeDTO> list;
/*     */   
/*     */   public List<UnemploymentPayFeeDTO> getList() {
/*  45 */     return this.list;
/*     */   }
/*     */   
/*     */   public void setList(List<UnemploymentPayFeeDTO> list) {
/*  49 */     this.list = list;
/*     */   }
/*     */   
/*     */   public BenefitOutputDTO getBenefitOutputDTO() {
/*  53 */     return this.benefitOutputDTO;
/*     */   }
/*     */   
/*     */   public void setBenefitOutputDTO(BenefitOutputDTO benefitOutputDTO) {
/*  57 */     this.benefitOutputDTO = benefitOutputDTO;
/*     */   }
/*     */   
/*     */   public List<BenefitConfirmItemDTO> getAc73ItemLst() {
/*  61 */     return this.ac73ItemLst;
/*     */   }
/*     */   
/*     */   public void setAc73ItemLst(List<BenefitConfirmItemDTO> ac73ItemLst) {
/*  65 */     this.ac73ItemLst = ac73ItemLst;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BenefitOutputDTO checkUnemploymentReg(Long aac001) throws AppException {
/*  76 */     HBSession sess = HBUtil.getHBSession();
/*  77 */     BenefitOutputDTO dto = new BenefitOutputDTO();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  86 */     String queryS = "from Jca2 t where t.aac001=:aac001 and t.eac071 in ('2','3')";
/*  87 */     Query query = sess.createQuery(queryS);
/*  88 */     query.setLong("aac001", aac001.longValue());
/*  89 */     List<Jca2> list2 = query.list();
/*  90 */     if (list2.size() != 0) {
/*  91 */       throw new AppException("姝や汉宸茬粡杩涜杩囧け涓氳浆绉伙紒");
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  97 */     dto.setEad184(getEad184());
/*     */ 
/*     */     
/* 100 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Double queryEjc001(Long aac001) throws AppException {
/* 113 */     HBSession sess = HBUtil.getHBSession();
/* 114 */     String query = "from Ac61 a where  a.aaa036 = '500001' and a.aac001 = :aac001";
/* 115 */     Double ajc151 = new Double(0.0D);
/* 116 */     List<Ac61> ac61List = sess.createQuery(query).setLong("aac001", aac001.longValue()).list();
/* 117 */     if (ac61List.size() > 0) {
/* 118 */       ajc151 = ((Ac61)ac61List.get(0)).getAae019();
/*     */     } else {
/* 120 */       throw new AppException("璇ヤ汉鍛樹笉浜彈澶变笟寰呴亣");
/*     */     } 
/* 122 */     return ajc151;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public CalcBenefitOutputDTO calcUnemploymentCheck(Long aac001, String eje001) throws AppException {
/* 130 */     CalcBenefitOutputDTO calcBenefitDTO = new CalcBenefitOutputDTO();
/* 131 */     UnemploymentBenefitConfirmEventBS benefitConfirmEventBS = new UnemploymentBenefitConfirmEventBS();
/* 132 */     int ejc002 = benefitConfirmEventBS.calcLastBenefit(aac001);
/* 133 */     Double ajc151 = Double.valueOf((new YearPolicyParaBS()).getYearPolicyPara("12", new Long(DateUtil.getYM((new SysCal()).getSysdate()).intValue())));
/* 134 */     Double ajc076 = Double.valueOf((new YearPolicyParaBS()).getYearPolicyPara("13", new Long(DateUtil.getYM((new SysCal()).getSysdate()).intValue())));
/* 135 */     calcBenefitDTO.setAjc076(ajc076);
/* 136 */     calcBenefitDTO.setAjc151(ajc151);
/* 137 */     calcBenefitDTO.setEjc002(ejc002);
/* 138 */     if (eje001.equals("1")) {
/* 139 */       calcBenefitDTO.setEjc003(Double.valueOf(Arith.mul(ejc002, calcBenefitDTO.getAjc151().doubleValue())));
/* 140 */     } else if (eje001.equals("1.5")) {
/* 141 */       calcBenefitDTO.setEjc003(Double.valueOf(Arith.mul(Arith.mul(ejc002, calcBenefitDTO.getAjc151().doubleValue()), 1.5D)));
/* 142 */     }  return calcBenefitDTO;
/*     */   }
/*     */   
/*     */   public Object save() throws AppException {
/* 146 */     Jca2 jca2 = new Jca2();
/* 147 */     BeanUtil.propertyCopy(this.benefitOutputDTO, jca2);
/* 148 */     jca2.setEad184(getEad184());
/* 149 */     jca2.setEac170("1");
/* 150 */     HBSession sess = HBUtil.getHBSession();
/* 151 */     sess.save(jca2);
/*     */     
/*     */     int i;
/* 154 */     for (i = 0; i < this.list.size(); i++) {
/* 155 */       Jc21 jc21 = new Jc21();
/* 156 */       Jc21Id id = new Jc21Id();
/* 157 */       BeanUtil.propertyCopy(this.list.get(i), jc21);
/* 158 */       BeanUtil.propertyCopy(this.list.get(i), id);
/* 159 */       id.setAaz308(this.benefitOutputDTO.getAaz308());
/* 160 */       jc21.setId(id);
/* 161 */       sess.save(jc21);
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 166 */     for (i = 0; i < this.ac73ItemLst.size(); i++) {
/* 167 */       Ac73 ac73 = new Ac73();
/* 168 */       Ac73Id ac73Id = new Ac73Id();
/* 169 */       ac73Id.setAaa036(((BenefitConfirmItemDTO)this.ac73ItemLst.get(i)).getAaa036());
/* 170 */       ac73Id.setAaz308(this.benefitOutputDTO.getAaz308());
/* 171 */       ac73.setAae019(((BenefitConfirmItemDTO)this.ac73ItemLst.get(i)).getAae019());
/* 172 */       ac73.setId(ac73Id);
/* 173 */       sess.save(ac73);
/*     */     } 
/* 175 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getEad184() throws AppException {
/* 198 */     String ead184 = new String();
/* 199 */     SysCal syscal = new SysCal();
/* 200 */     String query = new String();
/*     */     
/* 202 */     HBSession sess = HBUtil.getHBSession();
/* 203 */     query = "select nvl(max(ead184),1) ead184 from Jca2 where eac071 in ('2','3') and ead184 like 'Z" + (new Long(DateUtil.getYM((new SysCal()).getSysdate()).intValue())).toString().substring(0, 4) + "%'";
/*     */     
/* 205 */     SQLQuery queryLastEjc001 = sess.createSQLQuery(query);
/* 206 */     queryLastEjc001.addScalar("ead184", (Type)Hibernate.STRING);
/* 207 */     System.out.println(query);
/* 208 */     ead184 = (String)queryLastEjc001.uniqueResult();
/* 209 */     if (ead184.equals("1")) {
/* 210 */       return "Z" + (new Long(DateUtil.getYM((new SysCal()).getSysdate()).intValue())).toString().substring(0, 4) + "0001";
/*     */     }
/* 212 */     long next = Long.parseLong(ead184.substring(1, 9));
/* 213 */     next++;
/* 214 */     return "Z" + next;
/*     */   }
/*     */ 
/*     */   
/*     */   public BenefitOutputDTO getbenefitOutputDTO() {
/* 219 */     return this.benefitOutputDTO;
/*     */   }
/*     */   
/*     */   public void setbenefitOutputDTO(BenefitOutputDTO benefitOutputDTO) {
/* 223 */     this.benefitOutputDTO = benefitOutputDTO;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\busines\\unemployment\bs\BenefitOutputEventBs.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
