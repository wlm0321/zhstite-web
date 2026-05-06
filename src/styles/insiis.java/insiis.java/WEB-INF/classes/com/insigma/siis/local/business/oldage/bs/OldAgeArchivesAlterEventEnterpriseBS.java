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
/*     */ import com.insigma.siis.local.business.oldage.bs.OldAgeArchivesAlterDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.OldAgeArchivesAlterEventBS;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ic10;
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
/*     */ public class OldAgeArchivesAlterEventEnterpriseBS
/*     */   extends ArchivesAlterEventBS
/*     */ {
/*     */   private OldAgeArchivesAlterDTO oldAgeArchivesAlterDTO;
/*     */   
/*     */   public OldAgeArchivesAlterDTO retrieveOldAgeArchive(Long aac001) throws AppException {
/*  39 */     HBSession sess = HBUtil.getHBSession();
/*  40 */     this.oldAgeArchivesAlterDTO = new OldAgeArchivesAlterDTO();
/*  41 */     String hql = null;
/*     */     
/*  43 */     hql = "from Ic10 t where t.id.aac001=:aac001 and t.id.aae140='11'";
/*     */ 
/*     */     
/*  46 */     Query query = sess.createQuery(hql);
/*  47 */     query.setLong("aac001", aac001.longValue());
/*  48 */     List<Ic10> Ic10List = query.list();
/*     */     
/*  50 */     if (Ic10List.isEmpty()) {
/*  51 */       throw new AppException("璇ヤ汉鍛樹笉浜彈璇ュ吇鑰侀€€浼戝緟閬囷紒");
/*     */     }
/*  53 */     Ic10 ic10 = Ic10List.get(0);
/*  54 */     if (ic10.getAic334() != null && ic10.getAic334().longValue() != 0L) {
/*  55 */       this.oldAgeArchivesAlterDTO.setAic334s(DateUtil.numDateToStr(ic10.getAic334()));
/*     */     }
/*  57 */     this.oldAgeArchivesAlterDTO.setAic161(ic10.getAic161());
/*  58 */     this.oldAgeArchivesAlterDTO.setAic162(ic10.getAic162());
/*  59 */     this.oldAgeArchivesAlterDTO.setAae200(ic10.getAae200());
/*  60 */     this.oldAgeArchivesAlterDTO.setAae201(ic10.getAae201());
/*  61 */     this.oldAgeArchivesAlterDTO.setEic022(ic10.getEic022());
/*  62 */     this.oldAgeArchivesAlterDTO.setAaa154(ic10.getAaa154());
/*  63 */     if (ic10.getAac054() != null) {
/*  64 */       this.oldAgeArchivesAlterDTO.setAac054s(DateUtil.formatDate(ic10.getAac054()));
/*     */     }
/*  66 */     this.oldAgeArchivesAlterDTO.setAaa152(ic10.getAaa152());
/*  67 */     this.oldAgeArchivesAlterDTO.setAac022(ic10.getAac022());
/*  68 */     this.oldAgeArchivesAlterDTO.setAae203(ic10.getAae203());
/*  69 */     this.oldAgeArchivesAlterDTO.setEic024(ic10.getEic024());
/*  70 */     this.oldAgeArchivesAlterDTO.setEic025(ic10.getEic025());
/*  71 */     this.oldAgeArchivesAlterDTO.setEic026(ic10.getEic026());
/*  72 */     this.oldAgeArchivesAlterDTO.setAac014(ic10.getAac014());
/*     */     
/*  74 */     this.oldAgeArchivesAlterDTO.setEic035(ic10.getEic035());
/*  75 */     this.oldAgeArchivesAlterDTO.setEic036(ic10.getEic036());
/*  76 */     this.oldAgeArchivesAlterDTO.setAae013(ic10.getAae013());
/*  77 */     this.oldAgeArchivesAlterDTO.setEic027(ic10.getEic027());
/*  78 */     this.oldAgeArchivesAlterDTO.setAac020(ic10.getAac020());
/*  79 */     this.oldAgeArchivesAlterDTO.setAac015(ic10.getAac015());
/*     */     
/*  81 */     this.oldAgeArchivesAlterDTO.setEic090(ic10.getEic090());
/*  82 */     this.oldAgeArchivesAlterDTO.setEic091(ic10.getEic091());
/*  83 */     this.oldAgeArchivesAlterDTO.setEic092(ic10.getEic092());
/*     */     
/*  85 */     this.oldAgeArchivesAlterDTO.setEic073(ic10.getEic073());
/*  86 */     this.oldAgeArchivesAlterDTO.setEic033(ic10.getEic033());
/*  87 */     this.oldAgeArchivesAlterDTO.setEic037(ic10.getEic037());
/*  88 */     this.oldAgeArchivesAlterDTO.setTda002(ic10.getTda002());
/*     */ 
/*     */ 
/*     */     
/*  92 */     hql = "from Ac60 t where t.id.aac001=:aac001 and t.id.eae003='11'";
/*     */     
/*  94 */     query = sess.createQuery(hql);
/*  95 */     query.setLong("aac001", aac001.longValue());
/*  96 */     List<Ac60> Ac60List = query.list();
/*     */     
/*  98 */     if (Ac60List.isEmpty()) {
/*  99 */       throw new AppException("璇ヤ汉鍛樹笉浜彈璇ュ吇鑰侀€€浼戝緟閬囷紒");
/*     */     }
/* 101 */     Ac60 ac60 = Ac60List.get(0);
/* 102 */     if (!BenefitPublicBS.isUserAreaSYYL(ac60.getAaz001())) {
/* 103 */       throw new AppException("鎮ㄦ病鏈夎鍗曚綅鐨勬搷浣滄潈闄愶紒");
/*     */     }
/* 105 */     this.oldAgeArchivesAlterDTO.setAaz001(ac60.getAaz001());
/* 106 */     this.oldAgeArchivesAlterDTO.setEae007(ac60.getEae007());
/* 107 */     this.oldAgeArchivesAlterDTO.setAae008(ac60.getAae008());
/* 108 */     this.oldAgeArchivesAlterDTO.setAae010(ac60.getAae010());
/* 109 */     this.oldAgeArchivesAlterDTO.setEaz049(ac60.getEaz049());
/* 110 */     this.oldAgeArchivesAlterDTO.setAae005(ac60.getAae005());
/* 111 */     this.oldAgeArchivesAlterDTO.setAae006(ac60.getAae006());
/* 112 */     this.oldAgeArchivesAlterDTO.setAae007(ac60.getAae007());
/* 113 */     this.oldAgeArchivesAlterDTO.setEab009(ac60.getEab009());
/* 114 */     this.oldAgeArchivesAlterDTO.setEab030(ac60.getEab030());
/* 115 */     OldAgeArchivesAlterEventBS orgInfoPublicBS = new OldAgeArchivesAlterEventBS();
/* 116 */     SaveOrgInsDTO orgInfoPublicDTO = orgInfoPublicBS.getInfoByAaz001(ac60.getAaz001());
/* 117 */     this.oldAgeArchivesAlterDTO.setAab001(orgInfoPublicDTO.getAab001());
/* 118 */     this.oldAgeArchivesAlterDTO.setAab004(orgInfoPublicDTO.getAab004());
/*     */ 
/*     */     
/* 121 */     if (SysOpRightCommonBS.checkIsHoldTheRight("100003")) {
/* 122 */       this.oldAgeArchivesAlterDTO.setAaa005("1");
/*     */     } else {
/* 124 */       this.oldAgeArchivesAlterDTO.setAaa005("0");
/*     */     } 
/*     */     
/* 127 */     return this.oldAgeArchivesAlterDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long retriveAaz159() throws AppException {
/* 135 */     Query ac60Query = HBUtil.getHBSession().createQuery("select t.aaz159 from Ac60 t where t.id.aac001=:aac001 and t.id.eae003=:eae003 and t.id.eae003 in('10','11','13','16')");
/* 136 */     ac60Query.setLong("aac001", this.oldAgeArchivesAlterDTO.getAac001().longValue());
/* 137 */     ac60Query.setString("eae003", "11");
/*     */     
/* 139 */     Long aaz159 = Long.valueOf(String.valueOf(ac60Query.list().get(0)));
/* 140 */     return aaz159;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<ArchivesAlterDetailDTO> compare() throws AppException {
/* 149 */     Query ac60Query = HBUtil.getHBSession().createQuery(" from Ac60 t where t.id.aac001=:aac001 and t.id.eae003=:eae003 and t.id.eae003 in('10','11','13','16')");
/* 150 */     ac60Query.setLong("aac001", this.oldAgeArchivesAlterDTO.getAac001().longValue());
/* 151 */     ac60Query.setString("eae003", "11");
/* 152 */     Ac60 oldAc60 = ac60Query.list().get(0);
/*     */ 
/*     */     
/* 155 */     Query ic10Query = HBUtil.getHBSession().createQuery(" from Ic10 t where t.id.aac001=:aac001 and t.id.aae140=:aae140 and t.id.aae140 in('10','11','13','16')");
/* 156 */     ic10Query.setLong("aac001", this.oldAgeArchivesAlterDTO.getAac001().longValue());
/*     */     
/* 158 */     ic10Query.setString("aae140", oldAc60.getId().getEae003());
/* 159 */     Ic10 oldIc10 = ic10Query.list().get(0);
/*     */     
/* 161 */     Ac60 newAc60 = new Ac60();
/* 162 */     Ic10 newIc10 = new Ic10();
/* 163 */     BeanUtil.propertyCopy(oldIc10, newIc10);
/* 164 */     BeanUtil.propertyCopy(oldAc60, newAc60);
/* 165 */     BeanUtil.propertyCopy(this.oldAgeArchivesAlterDTO, newIc10);
/* 166 */     BeanUtil.propertyCopy(this.oldAgeArchivesAlterDTO, newAc60);
/*     */     
/* 168 */     List<ArchivesAlterDetailDTO> ic10Items = ArchivesAlterEventBS.propertyCompare(oldIc10, newIc10, "Ic10");
/* 169 */     List<ArchivesAlterDetailDTO> ac60Items = ArchivesAlterEventBS.propertyCompare(oldAc60, newAc60, "Ac60");
/* 170 */     ac60Items.addAll(ic10Items);
/* 171 */     for (int i = 0; i < ac60Items.size(); i++) {
/* 172 */       ((ArchivesAlterDetailDTO)ac60Items.get(i)).setAaz308(this.oldAgeArchivesAlterDTO.getAaz308());
/*     */     }
/* 174 */     if (ac60Items.isEmpty()) {
/* 175 */       throw new AppException("璇ヤ汉鐨勬。妗堜俊鎭病鏈夋洿鏀?);
/*     */     }
/* 177 */     return ac60Items;
/*     */   }
/*     */   public OldAgeArchivesAlterDTO getOldAgeArchivesAlterDTO() {
/* 180 */     return this.oldAgeArchivesAlterDTO;
/*     */   }
/*     */   
/*     */   public void setOldAgeArchivesAlterDTO(OldAgeArchivesAlterDTO oldAgeArchivesAlterDTO) {
/* 184 */     this.oldAgeArchivesAlterDTO = oldAgeArchivesAlterDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {
/* 191 */     HBSession sess = HBUtil.getHBSession();
/* 192 */     ArchivesAlterDTO archivesAlterDTO = getArchivesAlterDTO();
/*     */     
/* 194 */     Query ac60Query = HBUtil.getHBSession().createQuery(" from Ac60 t where t.id.aac001=:aac001 and t.id.eae003=:eae003 and t.id.eae003 in ('10','11','13','16')");
/* 195 */     ac60Query.setLong("aac001", archivesAlterDTO.getAac001().longValue());
/* 196 */     ac60Query.setString("eae003", "11");
/* 197 */     Ac60 oldAc60 = ac60Query.list().get(0);
/*     */     
/* 199 */     setNewValue(oldAc60, "AC60");
/* 200 */     sess.update(oldAc60);
/*     */     
/* 202 */     Query ic10Query = HBUtil.getHBSession().createQuery(" from Ic10 t where t.id.aac001=:aac001 and t.id.aae140=:aae140 and t.id.aae140 in ('10','11','13','16')");
/* 203 */     ic10Query.setLong("aac001", archivesAlterDTO.getAac001().longValue());
/* 204 */     ic10Query.setString("aae140", oldAc60.getId().getEae003());
/* 205 */     Ic10 oldIc10 = ic10Query.list().get(0);
/*     */     
/* 207 */     setNewValue(oldIc10, "IC10");
/*     */     
/* 209 */     String aaa152 = oldIc10.getAaa152();
/* 210 */     if (aaa152 == null) {
/* 211 */       oldIc10.setAaa152("00");
/*     */     }
/*     */     
/* 214 */     sess.update(oldIc10);
/*     */ 
/*     */     
/* 217 */     for (ArchivesAlterDetailDTO dto : getItems()) {
/* 218 */       if (dto.getEae001().equals("AC60") && dto.getEae015().equals("AAZ001")) {
/* 219 */         ArchivesCommonBS.setRetirePersonOrgId(getArchivesAlterDTO().getAac001(), new Long(dto.getEae018()));
/*     */         break;
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\oldage\bs\OldAgeArchivesAlterEventEnterpriseBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
