/*     */ package WEB.com.insigma.siis.local.business.unemployment.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.odin.framework.util.DateUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.ArchivesAlterDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.ArchivesAlterDetailDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.ArchivesAlterEventBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitChangeDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Acd7;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.business.unemployment.bs.UnemploymentRegAlterDTO;
/*     */ import com.insigma.siis.local.business.unemployment.bs.UnemploymentRegDTO;
/*     */ import com.insigma.siis.local.business.unemployment.entity.Jc10;
/*     */ import com.insigma.siis.local.business.unemployment.entity.Jc20;
/*     */ import com.insigma.siis.local.business.unemployment.entity.Jc22;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class UnemploymentRegAlterEventBS
/*     */   extends ArchivesAlterEventBS
/*     */ {
/*     */   private UnemploymentRegAlterDTO unemploymentRegAlterDTO;
/*     */   private BenefitChangeDTO benefitChangeDTO;
/*     */   
/*     */   public UnemploymentRegDTO retrieveArchive(Long aac001) throws AppException {
/*  37 */     Query jc20Query = HBUtil.getHBSession().createQuery("from Jc20 t where t.aac001=:aac001 order by t.aae002 desc");
/*  38 */     jc20Query.setLong("aac001", aac001.longValue());
/*  39 */     UnemploymentRegDTO unemploymentRegDTO = new UnemploymentRegDTO();
/*  40 */     if (jc20Query.list().isEmpty()) {
/*  41 */       throw new AppException("璇ヤ汉鍛樿繕鏈櫥璁拌繃锛?);
/*     */     }
/*  43 */     Jc20 jc20 = jc20Query.list().get(0);
/*  44 */     BeanUtil.propertyCopy(jc20, unemploymentRegDTO);
/*  45 */     Ab01 ab01 = (Ab01)HBUtil.getHBSession().load(Ab01.class, unemploymentRegDTO.getAaz001());
/*  46 */     unemploymentRegDTO.setAab001(ab01.getAab001());
/*     */ 
/*     */     
/*  49 */     Query jc22Query = HBUtil.getHBSession().createQuery("from Jc22 t where t.aac001=:aac001 order by t.aae002 desc");
/*  50 */     jc22Query.setLong("aac001", aac001.longValue());
/*  51 */     if (jc22Query.list().isEmpty()) {
/*  52 */       throw new AppException("璇ヤ汉鍛樿繕鏈櫥璁拌繃锛?);
/*     */     }
/*  54 */     Jc22 jc22 = jc22Query.list().get(0);
/*  55 */     BeanUtil.propertyCopy(jc22, unemploymentRegDTO);
/*     */ 
/*     */ 
/*     */     
/*  59 */     Query query1 = HBUtil.getHBSession().createQuery("from Ac60 t where t.id.aac001=:aac001 and t.id.eae003='50'").setLong("aac001", aac001.longValue());
/*  60 */     if (query1.list().size() > 0) {
/*  61 */       Ac60 ac60 = query1.list().get(0);
/*  62 */       BeanUtil.propertyCopy(ac60, unemploymentRegDTO);
/*     */     } 
/*     */ 
/*     */     
/*  66 */     return unemploymentRegDTO;
/*     */   }
/*     */   
/*     */   public Boolean checkEnjoy(Long aac001) throws AppException {
/*  70 */     Query query = HBUtil.getHBSession().createQuery("from Ac60 t where t.id.aac001=:aac001 and t.id.eae003='50'").setLong("aac001", aac001.longValue());
/*  71 */     if (query.list().size() > 0) {
/*  72 */       Ac60 ac60 = query.list().get(0);
/*  73 */       Long eae007 = ac60.getEae007();
/*  74 */       Long eae008 = ac60.getEae008();
/*  75 */       if (DateUtil.addMonths(DateUtil.getYM((new SysCal()).getSysdate()).intValue(), 1) >= eae007.longValue() && DateUtil.addMonths(DateUtil.getYM((new SysCal()).getSysdate()).intValue(), 1) <= eae008.longValue())
/*  76 */         return Boolean.valueOf(true); 
/*  77 */       return Boolean.valueOf(false);
/*     */     } 
/*  79 */     return Boolean.valueOf(false);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean checkEjc001(String ejc001) {
/*  88 */     Query query = HBUtil.getHBSession().createQuery("from Jc20 t where t.ejc001=:ejc001").setString("ejc001", ejc001);
/*  89 */     if (query.list().size() > 0) {
/*  90 */       return Boolean.valueOf(true);
/*     */     }
/*  92 */     return Boolean.valueOf(false);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<ArchivesAlterDetailDTO> compare() throws AppException {
/* 101 */     Query jc20Query = HBUtil.getHBSession().createQuery("from Jc20 t where t.aac001=:aac001 order by t.aae002 desc");
/* 102 */     jc20Query.setLong("aac001", this.unemploymentRegAlterDTO.getAac001().longValue());
/*     */     
/* 104 */     Jc20 oldJc20 = jc20Query.list().get(0);
/* 105 */     Jc20 newJc20 = new Jc20();
/* 106 */     BeanUtil.propertyCopy(oldJc20, newJc20);
/* 107 */     BeanUtil.propertyCopy(this.unemploymentRegAlterDTO, newJc20);
/* 108 */     newJc20.setAaz308(oldJc20.getAaz308());
/*     */     
/* 110 */     Query jc22Query = HBUtil.getHBSession().createQuery("from Jc22 t where t.aac001=:aac001 order by t.aae002 desc");
/* 111 */     jc22Query.setLong("aac001", this.unemploymentRegAlterDTO.getAac001().longValue());
/*     */     
/* 113 */     Jc22 oldJc22 = jc22Query.list().get(0);
/* 114 */     Jc22 newJc22 = new Jc22();
/* 115 */     BeanUtil.propertyCopy(oldJc22, newJc22);
/* 116 */     BeanUtil.propertyCopy(this.unemploymentRegAlterDTO, newJc22);
/* 117 */     newJc22.setAaz308(oldJc22.getAaz308());
/*     */ 
/*     */     
/* 120 */     Query jc10Query = HBUtil.getHBSession().createQuery("from Jc10 t where t.aac001=:aac001 ");
/* 121 */     jc10Query.setLong("aac001", this.unemploymentRegAlterDTO.getAac001().longValue());
/*     */     
/* 123 */     Jc10 oldJc10 = jc10Query.list().get(0);
/* 124 */     Jc10 newJc10 = new Jc10();
/* 125 */     BeanUtil.propertyCopy(oldJc10, newJc10);
/* 126 */     BeanUtil.propertyCopy(this.unemploymentRegAlterDTO, newJc10);
/*     */ 
/*     */     
/* 129 */     Query Ac60Query = HBUtil.getHBSession().createQuery("from Ac60 t where t.id.aac001=:aac001 and t.id.eae003='50' ");
/* 130 */     Ac60Query.setLong("aac001", this.unemploymentRegAlterDTO.getAac001().longValue());
/*     */     
/* 132 */     Ac60 oldAc60 = Ac60Query.list().get(0);
/* 133 */     Ac60 newAc60 = new Ac60();
/* 134 */     BeanUtil.propertyCopy(oldAc60, newAc60);
/* 135 */     BeanUtil.propertyCopy(this.unemploymentRegAlterDTO, newAc60);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 144 */     List<ArchivesAlterDetailDTO> jc20Items = ArchivesAlterEventBS.propertyCompare(oldJc20, newJc20, "Jc20");
/* 145 */     List<ArchivesAlterDetailDTO> jc22Items = ArchivesAlterEventBS.propertyCompare(oldJc22, newJc22, "Jc22");
/* 146 */     List<ArchivesAlterDetailDTO> jc10Items = ArchivesAlterEventBS.propertyCompare(oldJc10, newJc10, "Jc10");
/* 147 */     List<ArchivesAlterDetailDTO> Ac60Items = ArchivesAlterEventBS.propertyCompare(oldAc60, newAc60, "Ac60");
/* 148 */     jc20Items.addAll(jc22Items);
/* 149 */     jc20Items.addAll(jc10Items);
/* 150 */     jc20Items.addAll(Ac60Items);
/*     */ 
/*     */ 
/*     */     
/* 154 */     for (int i = 0; i < jc20Items.size(); i++) {
/* 155 */       ((ArchivesAlterDetailDTO)jc20Items.get(i)).setAaz308(this.unemploymentRegAlterDTO.getAaz308());
/*     */     }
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
/* 167 */     if (jc20Items.isEmpty()) {
/* 168 */       throw new AppException("璇ヤ汉鐨勭櫥璁颁俊鎭病鏈夋洿鏀?);
/*     */     }
/* 170 */     return jc20Items;
/*     */   }
/*     */   
/*     */   public Object save() throws AppException {
/* 174 */     super.save();
/* 175 */     if (this.benefitChangeDTO != null && !this.benefitChangeDTO.equals("")) {
/* 176 */       Acd7 acd7 = new Acd7();
/* 177 */       BeanUtil.propertyCopy(this.benefitChangeDTO, acd7);
/* 178 */       HBUtil.getHBSession().save(acd7);
/*     */     } 
/* 180 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {
/* 188 */     Query jc20Query = HBUtil.getHBSession().createQuery("from Jc20 t where t.aac001=:aac001 order by t.aae002 desc");
/* 189 */     ArchivesAlterDTO archivesAlterDTO = getArchivesAlterDTO();
/* 190 */     jc20Query.setLong("aac001", archivesAlterDTO.getAac001().longValue());
/* 191 */     Jc20 oldJc20 = jc20Query.list().get(0);
/* 192 */     String ejc001 = oldJc20.getEjc001();
/* 193 */     HBSession sess = HBUtil.getHBSession();
/* 194 */     setNewValue(oldJc20, "JC20");
/* 195 */     String newEjc001 = oldJc20.getEjc001();
/* 196 */     sess.update(oldJc20);
/*     */ 
/*     */     
/* 199 */     Query jc22Query = HBUtil.getHBSession().createQuery("from Jc22 t where t.aac001=:aac001 order by t.aae002 desc");
/* 200 */     ArchivesAlterDTO archivesAlterDTO2 = getArchivesAlterDTO();
/* 201 */     jc22Query.setLong("aac001", archivesAlterDTO2.getAac001().longValue());
/* 202 */     Jc22 oldJc22 = jc22Query.list().get(0);
/* 203 */     String ejc001_1 = oldJc22.getEjc001();
/* 204 */     HBSession sess_1 = HBUtil.getHBSession();
/* 205 */     setNewValue(oldJc22, "JC22");
/* 206 */     String newEjc001_1 = oldJc22.getEjc001();
/* 207 */     sess_1.update(oldJc22);
/*     */ 
/*     */     
/* 210 */     Query jc10Query = HBUtil.getHBSession().createQuery("from Jc10 t where t.aac001=:aac001 ");
/* 211 */     ArchivesAlterDTO archivesAlterDTO3 = getArchivesAlterDTO();
/* 212 */     jc10Query.setLong("aac001", archivesAlterDTO3.getAac001().longValue());
/* 213 */     Jc10 oldJc10 = jc10Query.list().get(0);
/* 214 */     String ejc001_2 = oldJc10.getEjc001();
/* 215 */     HBSession sess_2 = HBUtil.getHBSession();
/* 216 */     setNewValue(oldJc10, "JC10");
/* 217 */     String newEjc001_2 = oldJc10.getEjc001();
/* 218 */     sess_2.update(oldJc10);
/*     */ 
/*     */ 
/*     */     
/* 222 */     Query Ac60Query = HBUtil.getHBSession().createQuery("from Ac60 t where t.id.aac001=:aac001 and t.id.eae003='50' ");
/* 223 */     ArchivesAlterDTO archivesAlterDTO4 = getArchivesAlterDTO();
/* 224 */     Ac60Query.setLong("aac001", archivesAlterDTO4.getAac001().longValue());
/* 225 */     Ac60 oldAc60 = Ac60Query.list().get(0);
/* 226 */     setNewValue(oldAc60, "AC60");
/* 227 */     sess.update(oldAc60);
/*     */   }
/*     */ 
/*     */   
/*     */   public UnemploymentRegAlterDTO getUnemploymentRegAlterDTO() {
/* 232 */     return this.unemploymentRegAlterDTO;
/*     */   }
/*     */   
/*     */   public void setUnemploymentRegAlterDTO(UnemploymentRegAlterDTO unemploymentRegAlterDTO) {
/* 236 */     this.unemploymentRegAlterDTO = unemploymentRegAlterDTO;
/*     */   }
/*     */   public BenefitChangeDTO getBenefitChangeDTO() {
/* 239 */     return this.benefitChangeDTO;
/*     */   }
/*     */   public void setBenefitChangeDTO(BenefitChangeDTO benefitChangeDTO) {
/* 242 */     this.benefitChangeDTO = benefitChangeDTO;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\busines\\unemployment\bs\UnemploymentRegAlterEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
