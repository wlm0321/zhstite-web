/*     */ package WEB.com.insigma.siis.local.module.oldagemgmt.archivesalter2;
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
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.common.entity.Ae10;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ic10;
/*     */ import com.insigma.siis.local.module.oldagemgmt.archivesalter2.OldAgeArchivesAlter2DTO;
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
/*     */ 
/*     */ public class OldAgeArchivesAlter2EventBS
/*     */   extends ArchivesAlterEventBS
/*     */ {
/*     */   private OldAgeArchivesAlter2DTO oldAgeArchivesAlterDTO;
/*     */   
/*     */   public OldAgeArchivesAlter2DTO retrieveOldAgeArchive(Long aac001) throws AppException {
/*  50 */     HBSession sess = HBUtil.getHBSession();
/*  51 */     this.oldAgeArchivesAlterDTO = new OldAgeArchivesAlter2DTO();
/*  52 */     String hql = null;
/*     */ 
/*     */     
/*  55 */     hql = "from Ic10 t where t.id.aac001=:aac001 and t.id.aae140 in ('10','13','16')";
/*     */     
/*  57 */     Query query = sess.createQuery(hql);
/*  58 */     query.setLong("aac001", aac001.longValue());
/*  59 */     List<Ic10> Ic10List = query.list();
/*     */     
/*  61 */     if (Ic10List.isEmpty()) {
/*  62 */       throw new AppException("璇ヤ汉鍛樹笉浜彈璇ュ吇鑰侀€€浼戝緟閬囷紒");
/*     */     }
/*  64 */     Ic10 ic10 = Ic10List.get(0);
/*  65 */     this.oldAgeArchivesAlterDTO.setAic334s(DateUtil.numDateToStr(ic10.getAic334()));
/*  66 */     this.oldAgeArchivesAlterDTO.setAic161(ic10.getAic161());
/*  67 */     this.oldAgeArchivesAlterDTO.setAic162(ic10.getAic162());
/*  68 */     this.oldAgeArchivesAlterDTO.setAae200(ic10.getAae200());
/*  69 */     this.oldAgeArchivesAlterDTO.setAae201(ic10.getAae201());
/*  70 */     this.oldAgeArchivesAlterDTO.setEic022(ic10.getEic022());
/*  71 */     this.oldAgeArchivesAlterDTO.setAaa154(ic10.getAaa154());
/*  72 */     if (ic10.getAac054() != null) {
/*  73 */       this.oldAgeArchivesAlterDTO.setAac054s(DateUtil.formatDate(ic10.getAac054()));
/*     */     }
/*  75 */     this.oldAgeArchivesAlterDTO.setAac020(ic10.getAac020());
/*  76 */     this.oldAgeArchivesAlterDTO.setAaa152(ic10.getAaa152());
/*  77 */     this.oldAgeArchivesAlterDTO.setAac022(ic10.getAac022());
/*  78 */     this.oldAgeArchivesAlterDTO.setAae203(ic10.getAae203());
/*  79 */     this.oldAgeArchivesAlterDTO.setEic024(ic10.getEic024());
/*  80 */     this.oldAgeArchivesAlterDTO.setEic025(ic10.getEic025());
/*  81 */     this.oldAgeArchivesAlterDTO.setEic026(ic10.getEic026());
/*  82 */     this.oldAgeArchivesAlterDTO.setAac014(ic10.getAac014());
/*     */     
/*  84 */     this.oldAgeArchivesAlterDTO.setEic035(ic10.getEic035());
/*  85 */     this.oldAgeArchivesAlterDTO.setEic036(ic10.getEic036());
/*  86 */     this.oldAgeArchivesAlterDTO.setAae013(ic10.getAae013());
/*  87 */     this.oldAgeArchivesAlterDTO.setEic095(ic10.getEic095());
/*  88 */     this.oldAgeArchivesAlterDTO.setAac019(ic10.getAac019());
/*     */     
/*  90 */     if (ic10.getEic097() == null) {
/*  91 */       this.oldAgeArchivesAlterDTO.setEic097(Long.valueOf(0L));
/*     */     } else {
/*  93 */       this.oldAgeArchivesAlterDTO.setEic097(ic10.getEic097());
/*     */     } 
/*     */ 
/*     */     
/*  97 */     if (ic10.getEic028() != null || !"".equals(ic10.getEic028())) {
/*  98 */       this.oldAgeArchivesAlterDTO.setEic028(ic10.getEic028());
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 107 */     hql = "from Ac60 t where t.id.aac001=:aac001 and t.id.eae003 in ('10','13','16') and t.aae116 = '0' ";
/*     */     
/* 109 */     query = sess.createQuery(hql);
/* 110 */     query.setLong("aac001", aac001.longValue());
/* 111 */     List<Ac60> Ac60List = query.list();
/*     */     
/* 113 */     if (Ac60List.isEmpty()) {
/* 114 */       throw new AppException("璇ヤ汉鍛樹笉浜彈璇ュ吇鑰侀€€浼戝緟閬囷紒");
/*     */     }
/* 116 */     Ac60 ac60 = Ac60List.get(0);
/*     */ 
/*     */ 
/*     */     
/* 120 */     if (!BenefitPublicBS.isUserArea(ac60.getAaz001())) {
/* 121 */       throw new AppException("鎮ㄦ病鏈夎鍗曚綅鐨勬搷浣滄潈闄愶紒");
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 126 */     this.oldAgeArchivesAlterDTO.setAaz001(ac60.getAaz001());
/* 127 */     this.oldAgeArchivesAlterDTO.setEae007(ac60.getEae007());
/* 128 */     this.oldAgeArchivesAlterDTO.setAae008(ac60.getAae008());
/* 129 */     this.oldAgeArchivesAlterDTO.setAae010(ac60.getAae010());
/* 130 */     this.oldAgeArchivesAlterDTO.setEaz049(ac60.getEaz049());
/* 131 */     this.oldAgeArchivesAlterDTO.setAae005(ac60.getAae005());
/* 132 */     this.oldAgeArchivesAlterDTO.setAae006(ac60.getAae006());
/* 133 */     this.oldAgeArchivesAlterDTO.setAae007(ac60.getAae007());
/* 134 */     this.oldAgeArchivesAlterDTO.setEab009(ac60.getEab009());
/* 135 */     this.oldAgeArchivesAlterDTO.setEab030(ac60.getEab030());
/*     */     
/* 137 */     SaveOrgInsDTO orgInfoPublicDTO = getInfoByAaz001(ac60.getAaz001());
/* 138 */     this.oldAgeArchivesAlterDTO.setAab001(orgInfoPublicDTO.getAab001());
/* 139 */     this.oldAgeArchivesAlterDTO.setAab004(orgInfoPublicDTO.getAab004());
/*     */ 
/*     */     
/* 142 */     if (SysOpRightCommonBS.checkIsHoldTheRight("100003")) {
/* 143 */       this.oldAgeArchivesAlterDTO.setAaa005("1");
/*     */     } else {
/* 145 */       this.oldAgeArchivesAlterDTO.setAaa005("0");
/*     */     } 
/*     */     
/* 148 */     Ac01 ac01 = (Ac01)sess.createQuery("from Ac01 a where aac001=" + aac001).uniqueResult();
/* 149 */     if (ac01 != null) {
/* 150 */       this.oldAgeArchivesAlterDTO.setAac003(ac01.getAac003());
/* 151 */       this.oldAgeArchivesAlterDTO.setAae135(ac01.getAae135());
/*     */     } 
/*     */     
/* 154 */     return this.oldAgeArchivesAlterDTO;
/*     */   }
/*     */ 
/*     */   
/*     */   public SaveOrgInsDTO getInfoByAaz001(Long aaz001) throws AppException {
/* 159 */     HBSession session = HBUtil.getHBSession();
/* 160 */     Ab01 ab01 = (Ab01)session.get(Ab01.class, aaz001);
/* 161 */     Ae10 ae10 = (Ae10)session.get(Ae10.class, aaz001);
/* 162 */     SaveOrgInsDTO dto = new SaveOrgInsDTO();
/* 163 */     if (ab01 != null)
/* 164 */       CopyEventBeanExtends.copy(ab01, dto); 
/* 165 */     if (ae10 != null)
/* 166 */       CopyEventBeanExtends.copy(ae10, dto); 
/* 167 */     if (dto == null)
/* 168 */       throw new AppException("鍗曚綅缂栫爜涓嶅瓨鍦紝璇风‘璁ゅ悗鍐嶈緭鍏?); 
/* 169 */     return dto;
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
/* 185 */     Query ac60Query = HBUtil.getHBSession().createQuery("select t.aaz159 from Ac60 t where t.id.aac001=:aac001 and t.id.eae003<>'11' and t.id.eae003 in('10','11','13','16')");
/* 186 */     ac60Query.setLong("aac001", this.oldAgeArchivesAlterDTO.getAac001().longValue());
/*     */     
/* 188 */     Long aaz159 = Long.valueOf(String.valueOf(ac60Query.list().get(0)));
/* 189 */     return aaz159;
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
/*     */   public List<ArchivesAlterDetailDTO> compare() throws AppException {
/* 201 */     Query ac60Query = HBUtil.getHBSession().createQuery(" from Ac60 t where t.id.aac001=:aac001 and t.id.eae003 in('10','11','13','16')");
/* 202 */     ac60Query.setLong("aac001", this.oldAgeArchivesAlterDTO.getAac001().longValue());
/* 203 */     Ac60 oldAc60 = ac60Query.list().get(0);
/* 204 */     Ac60 newAc60 = new Ac60();
/*     */ 
/*     */     
/* 207 */     BeanUtil.propertyCopy(oldAc60, newAc60);
/*     */     
/* 209 */     BeanUtil.propertyCopy(this.oldAgeArchivesAlterDTO, newAc60);
/*     */ 
/*     */     
/* 212 */     List<ArchivesAlterDetailDTO> ac60Items = ArchivesAlterEventBS.propertyCompare(oldAc60, newAc60, "Ac60");
/*     */     
/* 214 */     for (int i = 0; i < ac60Items.size(); i++) {
/* 215 */       ((ArchivesAlterDetailDTO)ac60Items.get(i)).setAaz308(this.oldAgeArchivesAlterDTO.getAaz308());
/*     */     }
/* 217 */     if (ac60Items.isEmpty()) {
/* 218 */       throw new AppException("璇ヤ汉鐨勬。妗堜俊鎭病鏈夋洿鏀?);
/*     */     }
/* 220 */     return ac60Items;
/*     */   }
/*     */   public OldAgeArchivesAlter2DTO getOldAgeArchivesAlterDTO() {
/* 223 */     return this.oldAgeArchivesAlterDTO;
/*     */   }
/*     */   
/*     */   public void setOldAgeArchivesAlterDTO(OldAgeArchivesAlter2DTO oldAgeArchivesAlterDTO) {
/* 227 */     this.oldAgeArchivesAlterDTO = oldAgeArchivesAlterDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {
/* 235 */     ArchivesAlterDTO archivesAlterDTO = getArchivesAlterDTO();
/*     */ 
/*     */     
/* 238 */     HBSession sess = HBUtil.getHBSession();
/*     */ 
/*     */     
/* 241 */     Query ac60Query = HBUtil.getHBSession().createQuery(" from Ac60 t where t.id.aac001=:aac001 and t.id.eae003 in('10','11','13','16')");
/* 242 */     ac60Query.setLong("aac001", archivesAlterDTO.getAac001().longValue());
/* 243 */     Ac60 oldAc60 = ac60Query.list().get(0);
/*     */     
/* 245 */     setNewValue(oldAc60, "AC60");
/* 246 */     sess.update(oldAc60);
/*     */     
/* 248 */     for (ArchivesAlterDetailDTO dto : getItems()) {
/* 249 */       if (dto.getEae001().equals("AC60") && dto.getEae015().equals("AAZ001")) {
/* 250 */         ArchivesCommonBS.setRetirePersonOrgId(getArchivesAlterDTO().getAac001(), new Long(dto.getEae018()));
/*     */         break;
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void searchaae010(String aae010, Long aac001) throws AppException {
/* 260 */     HBSession sess = HBUtil.getHBSession();
/* 261 */     Query ac60Query = HBUtil.getHBSession().createQuery(" from Ac60 t where t.aae010=:aae010 and t.id.eae003 in('10','11','13','16') ");
/* 262 */     ac60Query.setString("aae010", aae010);
/*     */     
/* 264 */     if (!ac60Query.list().isEmpty()) {
/* 265 */       Ac60 oldAc60 = ac60Query.list().get(0);
/* 266 */       if (!oldAc60.getId().getAac001().equals(aac001)) {
/* 267 */         throw new AppException("璇ヤ汉鐨勩€愰摱琛岃处鍙枫€戜笌绯荤粺涓噸澶嶏紒");
/*     */       }
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 275 */     String hql = "from Ac72 t where t.aae010='" + aae010 + "' and t.aaz308 not in (select a.aaz308 from Ic09 a where a.aac001=" + aac001 + " )";
/* 276 */     Query query = sess.createQuery(hql);
/* 277 */     List<Ac72> list_ac72 = query.list();
/* 278 */     if (!list_ac72.isEmpty()) {
/* 279 */       String hql1 = "from Aa50 t where t.aaz308=" + ((Ac72)list_ac72.get(0)).getAaz308() + " and t.aae016='0' ";
/* 280 */       Query query1 = sess.createQuery(hql1);
/* 281 */       List<Aa50> list_aa50 = query1.list();
/* 282 */       if (!list_aa50.isEmpty())
/* 283 */         throw new AppException("璇ヤ汉鐨勩€愰摱琛岃处鍙枫€戜笌绯荤粺涓噸澶嶏紒"); 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\archivesalter2\OldAgeArchivesAlter2EventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
