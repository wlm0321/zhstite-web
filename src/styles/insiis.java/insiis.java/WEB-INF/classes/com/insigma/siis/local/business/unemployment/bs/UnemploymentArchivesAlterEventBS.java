/*     */ package WEB.com.insigma.siis.local.business.unemployment.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.SaveOrgInsDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.ArchivesAlterDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.ArchivesAlterDetailDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.ArchivesAlterEventBS;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.oldage.bs.OldAgeArchivesAlterEventBS;
/*     */ import com.insigma.siis.local.business.unemployment.bs.UnemploymentArchivesAlterDTO;
/*     */ import com.insigma.siis.local.business.unemployment.entity.Jc10;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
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
/*     */ public class UnemploymentArchivesAlterEventBS
/*     */   extends ArchivesAlterEventBS
/*     */ {
/*     */   private UnemploymentArchivesAlterDTO unemploymentArchivesAlterDTO;
/*     */   
/*     */   public UnemploymentArchivesAlterDTO retrieveArchive(Long aac001) throws AppException {
/*  33 */     Query jc10Query = HBUtil.getHBSession().createQuery("from Jc10 t where t.aac001=:aac001");
/*  34 */     jc10Query.setLong("aac001", aac001.longValue());
/*  35 */     this.unemploymentArchivesAlterDTO = new UnemploymentArchivesAlterDTO();
/*  36 */     if (jc10Query.list().isEmpty()) {
/*  37 */       throw new AppException("璇ヤ汉鍛樹笉浜彈澶变笟寰呴亣锛?);
/*     */     }
/*  39 */     Jc10 jc10 = jc10Query.list().get(0);
/*  40 */     this.unemploymentArchivesAlterDTO.setAae013(jc10.getAae013());
/*  41 */     this.unemploymentArchivesAlterDTO.setAae005(jc10.getAae005());
/*  42 */     this.unemploymentArchivesAlterDTO.setEac101(jc10.getEac101());
/*  43 */     this.unemploymentArchivesAlterDTO.setAae006(jc10.getAae006());
/*  44 */     this.unemploymentArchivesAlterDTO.setEab036(jc10.getEab036());
/*  45 */     this.unemploymentArchivesAlterDTO.setEab037(jc10.getEab037());
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  51 */     Query ac60Query = HBUtil.getHBSession().createQuery("from Ac60 t where t.id.aac001=:aac001 ");
/*  52 */     ac60Query.setLong("aac001", aac001.longValue());
/*  53 */     if (ac60Query.list().isEmpty()) {
/*  54 */       throw new AppException("璇ヤ汉鍛樹笉浜彈澶变笟寰呴亣");
/*     */     }
/*  56 */     Ac60 ac60 = ac60Query.list().get(0);
/*     */ 
/*     */     
/*  59 */     this.unemploymentArchivesAlterDTO.setAae145(ac60.getAae145());
/*  60 */     this.unemploymentArchivesAlterDTO.setAae008(ac60.getAae008());
/*  61 */     this.unemploymentArchivesAlterDTO.setAae010(ac60.getAae010());
/*     */ 
/*     */ 
/*     */     
/*  65 */     this.unemploymentArchivesAlterDTO.setAaz001(ac60.getAaz001());
/*  66 */     this.unemploymentArchivesAlterDTO.setEae008(ac60.getEae008());
/*  67 */     OldAgeArchivesAlterEventBS orgInfoPublicBS = new OldAgeArchivesAlterEventBS();
/*  68 */     SaveOrgInsDTO orgInfoPublicDTO = orgInfoPublicBS.getInfoByAaz001(ac60.getAaz001());
/*  69 */     this.unemploymentArchivesAlterDTO.setAab001(orgInfoPublicDTO.getAab001());
/*  70 */     this.unemploymentArchivesAlterDTO.setAab004(orgInfoPublicDTO.getAab004());
/*  71 */     this.unemploymentArchivesAlterDTO.setAae005(ac60.getAae005());
/*  72 */     this.unemploymentArchivesAlterDTO.setAae006(ac60.getAae006());
/*  73 */     this.unemploymentArchivesAlterDTO.setAae007(ac60.getAae007());
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  78 */     return this.unemploymentArchivesAlterDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long retriveAaz159() throws AppException {
/*  86 */     Query ac60Query = HBUtil.getHBSession().createQuery("select t.aaz159 from Ac60 t where t.id.aac001=:aac001");
/*  87 */     ac60Query.setLong("aac001", this.unemploymentArchivesAlterDTO.getAac001().longValue());
/*     */     
/*  89 */     Long aaz159 = Long.valueOf(String.valueOf(ac60Query.list().get(0)));
/*  90 */     return aaz159;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<ArchivesAlterDetailDTO> compare() throws AppException {
/*  98 */     Query jc10Query = HBUtil.getHBSession().createQuery(" from Jc10 t where t.aac001=:aac001");
/*  99 */     jc10Query.setLong("aac001", this.unemploymentArchivesAlterDTO.getAac001().longValue());
/*     */     
/* 101 */     Jc10 oldJc10 = jc10Query.list().get(0);
/* 102 */     Query ac60Query = HBUtil.getHBSession().createQuery(" from Ac60 t where t.id.aac001=:aac001");
/* 103 */     ac60Query.setLong("aac001", this.unemploymentArchivesAlterDTO.getAac001().longValue());
/* 104 */     Ac60 oldAc60 = ac60Query.list().get(0);
/* 105 */     Ac60 newAc60 = new Ac60();
/* 106 */     Jc10 newJc10 = new Jc10();
/* 107 */     BeanUtil.propertyCopy(oldJc10, newJc10);
/* 108 */     BeanUtil.propertyCopy(oldAc60, newAc60);
/* 109 */     BeanUtil.propertyCopy(this.unemploymentArchivesAlterDTO, newJc10);
/* 110 */     BeanUtil.propertyCopy(this.unemploymentArchivesAlterDTO, newAc60);
/*     */     
/* 112 */     List<ArchivesAlterDetailDTO> jc10Items = ArchivesAlterEventBS.propertyCompare(oldJc10, newJc10, "Jc10");
/* 113 */     List<ArchivesAlterDetailDTO> ac60Items = ArchivesAlterEventBS.propertyCompare(oldAc60, newAc60, "Ac60");
/* 114 */     ac60Items.addAll(jc10Items);
/* 115 */     for (int i = 0; i < ac60Items.size(); i++) {
/* 116 */       ((ArchivesAlterDetailDTO)ac60Items.get(i)).setAaz308(this.unemploymentArchivesAlterDTO.getAaz308());
/*     */     }
/* 118 */     if (ac60Items.isEmpty()) {
/* 119 */       throw new AppException("璇ヤ汉鐨勬。妗堜俊鎭病鏈夋洿鏀?);
/*     */     }
/* 121 */     return ac60Items;
/*     */   }
/*     */ 
/*     */   
/*     */   public UnemploymentArchivesAlterDTO getUnemploymentArchivesAlterDTO() {
/* 126 */     return this.unemploymentArchivesAlterDTO;
/*     */   }
/*     */   
/*     */   public void setUnemploymentArchivesAlterDTO(UnemploymentArchivesAlterDTO unemploymentArchivesAlterDTO) {
/* 130 */     this.unemploymentArchivesAlterDTO = unemploymentArchivesAlterDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {
/* 137 */     Query jc10Query = HBUtil.getHBSession().createQuery(" from Jc10 t where t.aac001=:aac001");
/* 138 */     ArchivesAlterDTO archivesAlterDTO = getArchivesAlterDTO();
/* 139 */     jc10Query.setLong("aac001", archivesAlterDTO.getAac001().longValue());
/* 140 */     Jc10 oldJc10 = jc10Query.list().get(0);
/* 141 */     HBSession sess = HBUtil.getHBSession();
/* 142 */     setNewValue(oldJc10, "JC10");
/* 143 */     sess.update(oldJc10);
/* 144 */     Query ac60Query = HBUtil.getHBSession().createQuery(" from Ac60 t where t.id.aac001=:aac001");
/* 145 */     ac60Query.setLong("aac001", archivesAlterDTO.getAac001().longValue());
/* 146 */     Ac60 oldAc60 = ac60Query.list().get(0);
/*     */     
/* 148 */     setNewValue(oldAc60, "AC60");
/* 149 */     sess.update(oldAc60);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\busines\\unemployment\bs\UnemploymentArchivesAlterEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
