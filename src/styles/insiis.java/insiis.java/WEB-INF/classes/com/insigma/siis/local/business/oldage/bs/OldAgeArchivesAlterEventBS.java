/*     */ package WEB.com.insigma.siis.local.business.oldage.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sysmanager.business.sysoprightacl.SysOpRightCommonBS;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.SaveOrgInsDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.ArchivesCommonBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.ArchivesAlterDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.ArchivesAlterDetailDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.ArchivesAlterEventBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitPublicBS;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac72;
/*     */ import com.insigma.siis.local.business.common.entity.Aa50;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.business.common.entity.Ae10;
/*     */ import com.insigma.siis.local.business.oldage.bs.OldAgeArchivesAlterDTO;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ic10;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import com.insigma.siis.local.util.DateUtil;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class OldAgeArchivesAlterEventBS
/*     */   extends ArchivesAlterEventBS
/*     */ {
/*     */   private OldAgeArchivesAlterDTO oldAgeArchivesAlterDTO;
/*     */   
/*     */   public OldAgeArchivesAlterDTO retrieveOldAgeArchive(Long aac001) throws AppException {
/*  48 */     HBSession sess = HBUtil.getHBSession();
/*  49 */     this.oldAgeArchivesAlterDTO = new OldAgeArchivesAlterDTO();
/*  50 */     String hql = null;
/*     */ 
/*     */     
/*  53 */     hql = "from Ic10 t where t.id.aac001=:aac001 and t.id.aae140 in ('10','13','16')";
/*     */     
/*  55 */     Query query = sess.createQuery(hql);
/*  56 */     query.setLong("aac001", aac001.longValue());
/*  57 */     List<Ic10> Ic10List = query.list();
/*     */     
/*  59 */     if (Ic10List.isEmpty()) {
/*  60 */       throw new AppException("璇ヤ汉鍛樹笉浜彈璇ュ吇鑰侀€€浼戝緟閬囷紒");
/*     */     }
/*  62 */     Ic10 ic10 = Ic10List.get(0);
/*  63 */     this.oldAgeArchivesAlterDTO.setAic334s(DateUtil.numDateToStr(ic10.getAic334()));
/*  64 */     this.oldAgeArchivesAlterDTO.setAic161(ic10.getAic161());
/*  65 */     this.oldAgeArchivesAlterDTO.setAic162(ic10.getAic162());
/*  66 */     this.oldAgeArchivesAlterDTO.setAae200(ic10.getAae200());
/*  67 */     this.oldAgeArchivesAlterDTO.setAae201(ic10.getAae201());
/*  68 */     this.oldAgeArchivesAlterDTO.setEic022(ic10.getEic022());
/*  69 */     this.oldAgeArchivesAlterDTO.setAaa154(ic10.getAaa154());
/*  70 */     if (ic10.getAac054() != null) {
/*  71 */       this.oldAgeArchivesAlterDTO.setAac054s(DateUtil.formatDate(ic10.getAac054()));
/*     */     }
/*  73 */     this.oldAgeArchivesAlterDTO.setAac020(ic10.getAac020());
/*  74 */     this.oldAgeArchivesAlterDTO.setAaa152(ic10.getAaa152());
/*  75 */     this.oldAgeArchivesAlterDTO.setAac022(ic10.getAac022());
/*  76 */     this.oldAgeArchivesAlterDTO.setAae203(ic10.getAae203());
/*  77 */     this.oldAgeArchivesAlterDTO.setEic024(ic10.getEic024());
/*  78 */     this.oldAgeArchivesAlterDTO.setEic025(ic10.getEic025());
/*  79 */     this.oldAgeArchivesAlterDTO.setEic026(ic10.getEic026());
/*  80 */     this.oldAgeArchivesAlterDTO.setAac014(ic10.getAac014());
/*     */     
/*  82 */     this.oldAgeArchivesAlterDTO.setEic035(ic10.getEic035());
/*  83 */     this.oldAgeArchivesAlterDTO.setEic036(ic10.getEic036());
/*  84 */     this.oldAgeArchivesAlterDTO.setAae013(ic10.getAae013());
/*  85 */     this.oldAgeArchivesAlterDTO.setEic095(ic10.getEic095());
/*  86 */     this.oldAgeArchivesAlterDTO.setAac019(ic10.getAac019());
/*  87 */     this.oldAgeArchivesAlterDTO.setTda001(ic10.getTda001());
/*  88 */     this.oldAgeArchivesAlterDTO.setTda002(ic10.getTda002());
/*  89 */     if (ic10.getEic097() == null) {
/*  90 */       this.oldAgeArchivesAlterDTO.setEic097(Long.valueOf(0L));
/*     */     } else {
/*  92 */       this.oldAgeArchivesAlterDTO.setEic097(ic10.getEic097());
/*     */     } 
/*     */ 
/*     */     
/*  96 */     if (ic10.getEic028() != null || !"".equals(ic10.getEic028())) {
/*  97 */       this.oldAgeArchivesAlterDTO.setEic028(ic10.getEic028());
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 106 */     hql = "from Ac60 t where t.id.aac001=:aac001 and t.id.eae003 in ('10','13','16')";
/*     */     
/* 108 */     query = sess.createQuery(hql);
/* 109 */     query.setLong("aac001", aac001.longValue());
/* 110 */     List<Ac60> Ac60List = query.list();
/*     */     
/* 112 */     if (Ac60List.isEmpty()) {
/* 113 */       throw new AppException("璇ヤ汉鍛樹笉浜彈璇ュ吇鑰侀€€浼戝緟閬囷紒");
/*     */     }
/* 115 */     Ac60 ac60 = Ac60List.get(0);
/*     */ 
/*     */ 
/*     */     
/* 119 */     if (!BenefitPublicBS.isUserArea(ac60.getAaz001())) {
/* 120 */       throw new AppException("鎮ㄦ病鏈夎鍗曚綅鐨勬搷浣滄潈闄愶紒");
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 125 */     this.oldAgeArchivesAlterDTO.setAaz001(ac60.getAaz001());
/* 126 */     this.oldAgeArchivesAlterDTO.setEae007(ac60.getEae007());
/* 127 */     this.oldAgeArchivesAlterDTO.setAae008(ac60.getAae008());
/* 128 */     this.oldAgeArchivesAlterDTO.setAae010(ac60.getAae010());
/* 129 */     this.oldAgeArchivesAlterDTO.setEaz049(ac60.getEaz049());
/* 130 */     this.oldAgeArchivesAlterDTO.setAae005(ac60.getAae005());
/* 131 */     this.oldAgeArchivesAlterDTO.setAae006(ac60.getAae006());
/* 132 */     this.oldAgeArchivesAlterDTO.setAae007(ac60.getAae007());
/* 133 */     this.oldAgeArchivesAlterDTO.setEab009(ac60.getEab009());
/* 134 */     this.oldAgeArchivesAlterDTO.setEab030(ac60.getEab030());
/*     */     
/* 136 */     SaveOrgInsDTO orgInfoPublicDTO = getInfoByAaz001(ac60.getAaz001());
/* 137 */     this.oldAgeArchivesAlterDTO.setAab001(orgInfoPublicDTO.getAab001());
/* 138 */     this.oldAgeArchivesAlterDTO.setAab004(orgInfoPublicDTO.getAab004());
/*     */ 
/*     */     
/* 141 */     if (SysOpRightCommonBS.checkIsHoldTheRight("100003")) {
/* 142 */       this.oldAgeArchivesAlterDTO.setAaa005("1");
/*     */     } else {
/* 144 */       this.oldAgeArchivesAlterDTO.setAaa005("0");
/*     */     } 
/*     */     
/* 147 */     return this.oldAgeArchivesAlterDTO;
/*     */   }
/*     */ 
/*     */   
/*     */   public SaveOrgInsDTO getInfoByAaz001(Long aaz001) throws AppException {
/* 152 */     HBSession session = HBUtil.getHBSession();
/* 153 */     Ab01 ab01 = (Ab01)session.get(Ab01.class, aaz001);
/* 154 */     Ae10 ae10 = (Ae10)session.get(Ae10.class, aaz001);
/* 155 */     SaveOrgInsDTO dto = new SaveOrgInsDTO();
/* 156 */     if (ab01 != null)
/* 157 */       CopyEventBeanExtends.copy(ab01, dto); 
/* 158 */     if (ae10 != null)
/* 159 */       CopyEventBeanExtends.copy(ae10, dto); 
/* 160 */     if (dto == null)
/* 161 */       throw new AppException("鍗曚綅缂栫爜涓嶅瓨鍦紝璇风‘璁ゅ悗鍐嶈緭鍏?); 
/* 162 */     return dto;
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
/*     */ 
/*     */ 
/*     */   
/*     */   public Long retriveAaz159() throws AppException {
/* 178 */     Query ac60Query = HBUtil.getHBSession().createQuery("select t.aaz159 from Ac60 t where t.id.aac001=:aac001 and t.id.eae003<>'11' and t.id.eae003 in('10','11','13','16')");
/* 179 */     ac60Query.setLong("aac001", this.oldAgeArchivesAlterDTO.getAac001().longValue());
/*     */     
/* 181 */     Long aaz159 = Long.valueOf(String.valueOf(ac60Query.list().get(0)));
/* 182 */     return aaz159;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<ArchivesAlterDetailDTO> compare() throws AppException {
/* 190 */     Query ic10Query = HBUtil.getHBSession().createQuery(" from Ic10 t where t.id.aac001=:aac001 and t.id.aae140 in('10','11','13','16')");
/* 191 */     ic10Query.setLong("aac001", this.oldAgeArchivesAlterDTO.getAac001().longValue());
/*     */     
/* 193 */     Ic10 oldIc10 = ic10Query.list().get(0);
/* 194 */     Query ac60Query = HBUtil.getHBSession().createQuery(" from Ac60 t where t.id.aac001=:aac001 and t.id.eae003 in('10','11','13','16')");
/* 195 */     ac60Query.setLong("aac001", this.oldAgeArchivesAlterDTO.getAac001().longValue());
/* 196 */     Ac60 oldAc60 = ac60Query.list().get(0);
/* 197 */     Ac60 newAc60 = new Ac60();
/* 198 */     Ic10 newIc10 = new Ic10();
/* 199 */     BeanUtil.propertyCopy(oldIc10, newIc10);
/* 200 */     BeanUtil.propertyCopy(oldAc60, newAc60);
/* 201 */     BeanUtil.propertyCopy(this.oldAgeArchivesAlterDTO, newIc10);
/* 202 */     BeanUtil.propertyCopy(this.oldAgeArchivesAlterDTO, newAc60);
/*     */     
/* 204 */     List<ArchivesAlterDetailDTO> ic10Items = ArchivesAlterEventBS.propertyCompare(oldIc10, newIc10, "Ic10");
/* 205 */     List<ArchivesAlterDetailDTO> ac60Items = ArchivesAlterEventBS.propertyCompare(oldAc60, newAc60, "Ac60");
/* 206 */     ac60Items.addAll(ic10Items);
/* 207 */     for (int i = 0; i < ac60Items.size(); i++) {
/* 208 */       ((ArchivesAlterDetailDTO)ac60Items.get(i)).setAaz308(this.oldAgeArchivesAlterDTO.getAaz308());
/*     */     }
/* 210 */     if (ac60Items.isEmpty()) {
/* 211 */       throw new AppException("璇ヤ汉鐨勬。妗堜俊鎭病鏈夋洿鏀?);
/*     */     }
/* 213 */     return ac60Items;
/*     */   }
/*     */   public OldAgeArchivesAlterDTO getOldAgeArchivesAlterDTO() {
/* 216 */     return this.oldAgeArchivesAlterDTO;
/*     */   }
/*     */   
/*     */   public void setOldAgeArchivesAlterDTO(OldAgeArchivesAlterDTO oldAgeArchivesAlterDTO) {
/* 220 */     this.oldAgeArchivesAlterDTO = oldAgeArchivesAlterDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {
/* 227 */     Query ic10Query = HBUtil.getHBSession().createQuery(" from Ic10 t where t.id.aac001=:aac001 and t.id.aae140 in('10','11','13','16')");
/* 228 */     ArchivesAlterDTO archivesAlterDTO = getArchivesAlterDTO();
/* 229 */     ic10Query.setLong("aac001", archivesAlterDTO.getAac001().longValue());
/* 230 */     Ic10 oldIc10 = ic10Query.list().get(0);
/* 231 */     HBSession sess = HBUtil.getHBSession();
/* 232 */     setNewValue(oldIc10, "IC10");
/* 233 */     sess.update(oldIc10);
/* 234 */     Query ac60Query = HBUtil.getHBSession().createQuery(" from Ac60 t where t.id.aac001=:aac001 and t.id.eae003 in('10','11','13','16')");
/* 235 */     ac60Query.setLong("aac001", archivesAlterDTO.getAac001().longValue());
/* 236 */     Ac60 oldAc60 = ac60Query.list().get(0);
/*     */     
/* 238 */     setNewValue(oldAc60, "AC60");
/* 239 */     sess.update(oldAc60);
/*     */     
/* 241 */     for (ArchivesAlterDetailDTO dto : getItems()) {
/* 242 */       if (dto.getEae001().equals("AC60") && dto.getEae015().equals("AAZ001")) {
/* 243 */         ArchivesCommonBS.setRetirePersonOrgId(getArchivesAlterDTO().getAac001(), new Long(dto.getEae018()));
/*     */         break;
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void searchaae010(String aae010, Long aac001) throws AppException {
/* 253 */     HBSession sess = HBUtil.getHBSession();
/* 254 */     Query ac60Query = HBUtil.getHBSession().createQuery(" from Ac60 t where t.aae010=:aae010 and t.id.eae003 in('10','11','13','16') ");
/* 255 */     ac60Query.setString("aae010", aae010);
/*     */     
/* 257 */     if (!ac60Query.list().isEmpty()) {
/* 258 */       Ac60 oldAc60 = ac60Query.list().get(0);
/* 259 */       if (!oldAc60.getId().getAac001().equals(aac001)) {
/* 260 */         throw new AppException("璇ヤ汉鐨勩€愰摱琛岃处鍙枫€戜笌绯荤粺涓噸澶嶏紒");
/*     */       }
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 268 */     String hql = "from Ac72 t where t.aae010='" + aae010 + "' and t.aaz308 not in (select a.aaz308 from Ic09 a where a.aac001=" + aac001 + " )";
/* 269 */     Query query = sess.createQuery(hql);
/* 270 */     List<Ac72> list_ac72 = query.list();
/* 271 */     if (!list_ac72.isEmpty()) {
/* 272 */       String hql1 = "from Aa50 t where t.aaz308=" + ((Ac72)list_ac72.get(0)).getAaz308() + " and t.aae016='0' ";
/* 273 */       Query query1 = sess.createQuery(hql1);
/* 274 */       List<Aa50> list_aa50 = query1.list();
/* 275 */       if (!list_aa50.isEmpty())
/* 276 */         throw new AppException("璇ヤ汉鐨勩€愰摱琛岃处鍙枫€戜笌绯荤粺涓噸澶嶏紒"); 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\oldage\bs\OldAgeArchivesAlterEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
