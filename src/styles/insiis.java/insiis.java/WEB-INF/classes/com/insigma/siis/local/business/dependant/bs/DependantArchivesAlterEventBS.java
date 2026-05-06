/*     */ package WEB.com.insigma.siis.local.business.dependant.bs;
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
/*     */ import com.insigma.siis.local.business.dependant.bs.DependantArchivesAlterDTO;
/*     */ import com.insigma.siis.local.business.dependant.entity.Ac62;
/*     */ import com.insigma.siis.local.business.oldage.bs.OldAgeArchivesAlterEventBS;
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
/*     */ public class DependantArchivesAlterEventBS
/*     */   extends ArchivesAlterEventBS
/*     */ {
/*     */   private DependantArchivesAlterDTO dependantArchivesAlterDTO;
/*     */   
/*     */   public DependantArchivesAlterDTO retrieveDependantArchive(Long aac001) throws AppException {
/*  33 */     Query aC62Query = HBUtil.getHBSession().createQuery("from Ac62 t where t.aac001=:aac001");
/*  34 */     aC62Query.setLong("aac001", aac001.longValue());
/*  35 */     this.dependantArchivesAlterDTO = new DependantArchivesAlterDTO();
/*  36 */     if (aC62Query.list().isEmpty()) {
/*  37 */       throw new AppException("璇ヤ汉鍛樹笉浜彈渚涘吇寰呴亣!");
/*     */     }
/*  39 */     Ac62 ac62 = aC62Query.list().get(0);
/*  40 */     this.dependantArchivesAlterDTO.setEac049(ac62.getEac049());
/*  41 */     this.dependantArchivesAlterDTO.setAae144(ac62.getAae144());
/*  42 */     this.dependantArchivesAlterDTO.setAic333(ac62.getAic333());
/*  43 */     this.dependantArchivesAlterDTO.setAae013(ac62.getAae013());
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  48 */     Query ac60Query = HBUtil.getHBSession().createQuery("from Ac60 t where t.id.aac001=:aac001 and t.id.eae003 in ('90','91','92','93')");
/*  49 */     ac60Query.setLong("aac001", aac001.longValue());
/*  50 */     if (ac60Query.list().isEmpty()) {
/*  51 */       throw new AppException("璇ヤ汉鍛樹笉浜彈渚涘吇寰呴亣!");
/*     */     }
/*  53 */     Ac60 ac60 = ac60Query.list().get(0);
/*  54 */     this.dependantArchivesAlterDTO.setEae003(ac60.getId().getEae003());
/*  55 */     this.dependantArchivesAlterDTO.setEae007(ac60.getEae007());
/*  56 */     this.dependantArchivesAlterDTO.setEae008(ac60.getEae008());
/*  57 */     this.dependantArchivesAlterDTO.setAae145(ac60.getAae145());
/*  58 */     this.dependantArchivesAlterDTO.setAae008(ac60.getAae008());
/*  59 */     this.dependantArchivesAlterDTO.setAae010(ac60.getAae010());
/*  60 */     this.dependantArchivesAlterDTO.setEac014(ac60.getEac014());
/*  61 */     this.dependantArchivesAlterDTO.setEac015(ac60.getEac015());
/*  62 */     this.dependantArchivesAlterDTO.setEac016(ac60.getEac016());
/*  63 */     this.dependantArchivesAlterDTO.setAaz001(ac60.getAaz001());
/*     */     
/*  65 */     this.dependantArchivesAlterDTO.setAae005(ac60.getAae005());
/*  66 */     this.dependantArchivesAlterDTO.setAae006(ac60.getAae006());
/*  67 */     this.dependantArchivesAlterDTO.setAae007(ac60.getAae007());
/*     */     
/*  69 */     if (ac60.getAaz001().longValue() != 0L) {
/*  70 */       OldAgeArchivesAlterEventBS orgInfoPublicBS = new OldAgeArchivesAlterEventBS();
/*  71 */       SaveOrgInsDTO saveOrgInsDTO = orgInfoPublicBS.getInfoByAaz001(ac60.getAaz001());
/*  72 */       this.dependantArchivesAlterDTO.setAab001(saveOrgInsDTO.getAab001());
/*  73 */       this.dependantArchivesAlterDTO.setAab004(saveOrgInsDTO.getAab004());
/*     */     } else {
/*  75 */       this.dependantArchivesAlterDTO.setAab001("0");
/*  76 */       this.dependantArchivesAlterDTO.setAab004("0");
/*     */     } 
/*  78 */     this.dependantArchivesAlterDTO.setEaz049(ac60.getEaz049());
/*  79 */     this.dependantArchivesAlterDTO.setAae009(ac60.getAae009());
/*     */     
/*  81 */     return this.dependantArchivesAlterDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long retriveAaz159() throws AppException {
/*  89 */     Query ac60Query = HBUtil.getHBSession().createQuery("select t.aaz159 from Ac60 t where t.id.aac001=:aac001 and t.id.eae003 in ('90','91','92','93')");
/*  90 */     ac60Query.setLong("aac001", this.dependantArchivesAlterDTO.getAac001().longValue());
/*     */     
/*  92 */     Long aaz159 = Long.valueOf(String.valueOf(ac60Query.list().get(0)));
/*  93 */     return aaz159;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<ArchivesAlterDetailDTO> compare() throws AppException {
/* 101 */     Query ac62Query = HBUtil.getHBSession().createQuery(" from Ac62 t where t.aac001=:aac001");
/* 102 */     ac62Query.setLong("aac001", this.dependantArchivesAlterDTO.getAac001().longValue());
/*     */     
/* 104 */     Ac62 oldAc62 = ac62Query.list().get(0);
/* 105 */     Query ac60Query = HBUtil.getHBSession().createQuery(" from Ac60 t where t.id.aac001=:aac001 and t.id.eae003 in ('90','91','92','93')");
/* 106 */     ac60Query.setLong("aac001", this.dependantArchivesAlterDTO.getAac001().longValue());
/* 107 */     Ac60 oldAc60 = ac60Query.list().get(0);
/* 108 */     Ac60 newAc60 = new Ac60();
/* 109 */     Ac62 newAc62 = new Ac62();
/* 110 */     BeanUtil.propertyCopy(oldAc62, newAc62);
/* 111 */     BeanUtil.propertyCopy(oldAc60, newAc60);
/* 112 */     BeanUtil.propertyCopy(this.dependantArchivesAlterDTO, newAc62);
/* 113 */     BeanUtil.propertyCopy(this.dependantArchivesAlterDTO, newAc60);
/*     */     
/* 115 */     List<ArchivesAlterDetailDTO> ic10Items = ArchivesAlterEventBS.propertyCompare(oldAc62, newAc62, "AC62");
/* 116 */     List<ArchivesAlterDetailDTO> ac60Items = ArchivesAlterEventBS.propertyCompare(oldAc60, newAc60, "Ac60");
/* 117 */     ac60Items.addAll(ic10Items);
/* 118 */     for (int i = 0; i < ac60Items.size(); i++) {
/* 119 */       ((ArchivesAlterDetailDTO)ac60Items.get(i)).setAaz308(this.dependantArchivesAlterDTO.getAaz308());
/*     */     }
/* 121 */     if (ac60Items.isEmpty()) {
/* 122 */       throw new AppException("璇ヤ汉鐨勬。妗堜俊鎭病鏈夋洿鏀?);
/*     */     }
/* 124 */     return ac60Items;
/*     */   }
/*     */   public DependantArchivesAlterDTO getOldAgeArchivesAlterDTO() {
/* 127 */     return this.dependantArchivesAlterDTO;
/*     */   }
/*     */   
/*     */   public void setOldAgeArchivesAlterDTO(DependantArchivesAlterDTO oldAgeArchivesAlterDTO) {
/* 131 */     this.dependantArchivesAlterDTO = oldAgeArchivesAlterDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {
/* 138 */     Query ac62Query = HBUtil.getHBSession().createQuery(" from Ac62 t where t.aac001=:aac001");
/* 139 */     ArchivesAlterDTO archivesAlterDTO = getArchivesAlterDTO();
/* 140 */     ac62Query.setLong("aac001", archivesAlterDTO.getAac001().longValue());
/* 141 */     Ac62 oldAc62 = ac62Query.list().get(0);
/* 142 */     HBSession sess = HBUtil.getHBSession();
/* 143 */     setNewValue(oldAc62, "AC62");
/* 144 */     sess.update(oldAc62);
/* 145 */     Query ac60Query = HBUtil.getHBSession().createQuery(" from Ac60 t where t.id.aac001=:aac001 and t.id.eae003 in ('90','91','92','93') ");
/* 146 */     ac60Query.setLong("aac001", archivesAlterDTO.getAac001().longValue());
/* 147 */     Ac60 oldAc60 = ac60Query.list().get(0);
/*     */     
/* 149 */     setNewValue(oldAc60, "AC60");
/* 150 */     sess.update(oldAc60);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\dependant\bs\DependantArchivesAlterEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
