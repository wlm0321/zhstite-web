/*     */ package WEB.com.insigma.siis.local.business.injury.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.odin.framework.util.DateUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.ArchivesAlterEventBS;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.common.entity.Ae10;
/*     */ import com.insigma.siis.local.business.injury.bs.ArchivesAlterEventDTO;
/*     */ import com.insigma.siis.local.business.injury.bs.CompanyInfoDTO;
/*     */ import com.insigma.siis.local.business.injury.entity.Lc01;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ArchivesAlterBS
/*     */   extends ArchivesAlterEventBS
/*     */ {
/*     */   public CompanyInfoDTO findCompanyCode(CompanyInfoDTO dto) throws AppException {
/*  29 */     HBSession session = HBUtil.getHBSession();
/*  30 */     String hql = "from Ab01 a where a.aaz001=:aaz001";
/*  31 */     Query query = session.createQuery(hql);
/*  32 */     query.setLong("aaz001", dto.getAaz001().longValue());
/*  33 */     Ab01 ab01 = (Ab01)query.uniqueResult();
/*  34 */     if (ab01 == null) {
/*  35 */       throw new AppException("璇ュ崟浣嶄笉瀛樺湪锛佽涓庣鐞嗗憳鑱旂郴锛?);
/*     */     }
/*  37 */     dto.setAab001(ab01.getAab001());
/*     */     
/*  39 */     hql = "from Ae10 a where a.aaz001=:aaz001";
/*  40 */     query = session.createQuery(hql);
/*  41 */     query.setLong("aaz001", dto.getAaz001().longValue());
/*  42 */     Ae10 ae10 = (Ae10)query.uniqueResult();
/*  43 */     if (ae10 == null) {
/*  44 */       throw new AppException("璇ュ崟浣嶄笉瀛樺湪锛佽涓庣鐞嗗憳鑱旂郴锛?);
/*     */     }
/*  46 */     dto.setAab004(ae10.getAab004());
/*     */     
/*  48 */     return dto;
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
/*     */   public ArchivesAlterEventDTO loadBasicMessage(Long aac001) throws AppException {
/*  62 */     HBSession sess = HBUtil.getHBSession();
/*  63 */     String hql = "from Ac60 ac where ac.id.aac001=:aac001 and ac.id.eae003=:eae003";
/*  64 */     Query query = sess.createQuery(hql);
/*  65 */     query.setLong("aac001", aac001.longValue());
/*  66 */     query.setString("eae003", "30");
/*  67 */     Ac60 ac60 = (Ac60)query.uniqueResult();
/*     */     
/*  69 */     if (ac60 == null) {
/*  70 */       throw new AppException("璇ヤ汉鍛樹笉鏄伐浼ゅ畾鏈熶韩鍙椾汉鍛橈紒");
/*     */     }
/*     */     
/*  73 */     hql = "from Lc01 lc where lc.aac001=:aac001";
/*  74 */     query = sess.createQuery(hql);
/*  75 */     query.setLong("aac001", aac001.longValue());
/*  76 */     Lc01 lc01 = (Lc01)query.uniqueResult();
/*     */     
/*  78 */     ArchivesAlterEventDTO archivesAlterEventDTO = new ArchivesAlterEventDTO();
/*  79 */     BeanUtil.propertyCopy(ac60, archivesAlterEventDTO);
/*  80 */     archivesAlterEventDTO.setAla040(lc01.getAla040());
/*  81 */     archivesAlterEventDTO.setAlc060(lc01.getAlc060());
/*  82 */     archivesAlterEventDTO.setAlc020(DateUtil.formatDate(lc01.getAlc020()));
/*  83 */     archivesAlterEventDTO.setAae013(lc01.getAae013());
/*     */     
/*  85 */     hql = "from Ac01 a where a.aac001=:aac001";
/*  86 */     query = sess.createQuery(hql);
/*  87 */     query.setLong("aac001", aac001.longValue());
/*  88 */     Ac01 ac01 = (Ac01)query.uniqueResult();
/*  89 */     archivesAlterEventDTO.setEac101(ac01.getEac101());
/*  90 */     archivesAlterEventDTO.setAac010(ac01.getAac010());
/*  91 */     archivesAlterEventDTO.setEab009(ac01.getEab009());
/*  92 */     archivesAlterEventDTO.setEab030(ac01.getEab030());
/*  93 */     archivesAlterEventDTO.setAae159(ac01.getAae159());
/*  94 */     archivesAlterEventDTO.setAae007(ac01.getAae007());
/*  95 */     archivesAlterEventDTO.setAae006(ac01.getAae006());
/*  96 */     archivesAlterEventDTO.setAae005_1(ac01.getAae005());
/*  97 */     archivesAlterEventDTO.setAab301(ac01.getAab301());
/*  98 */     return archivesAlterEventDTO;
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
/*     */   public Object loadEntity(Long aac001, String name) {
/* 112 */     HBSession sess = HBUtil.getHBSession();
/* 113 */     String hql = null;
/* 114 */     if (name.equals("Ac60")) {
/* 115 */       hql = "from " + name + " a where a.id.aac001=:aac001 and a.id.eae003='30'";
/*     */     } else {
/* 117 */       hql = "from " + name + " a where a.aac001=:aac001";
/*     */     } 
/* 119 */     Query query = sess.createQuery(hql);
/* 120 */     query.setLong("aac001", aac001.longValue());
/* 121 */     return query.uniqueResult();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {
/* 131 */     HBSession sess = HBUtil.getHBSession();
/* 132 */     Ac60 ac60 = (Ac60)loadEntity(getArchivesAlterDTO().getAac001(), "Ac60");
/* 133 */     setNewValue(ac60, "AC60");
/* 134 */     sess.update(ac60);
/*     */     
/* 136 */     Lc01 lc01 = (Lc01)loadEntity(getArchivesAlterDTO().getAac001(), "Lc01");
/* 137 */     setNewValue(lc01, "LC01");
/* 138 */     sess.update(lc01);
/*     */     
/* 140 */     Ac01 ac01 = (Ac01)loadEntity(getArchivesAlterDTO().getAac001(), "Ac01");
/* 141 */     setNewValue(ac01, "AC01");
/* 142 */     sess.update(ac01);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\injury\bs\ArchivesAlterBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
