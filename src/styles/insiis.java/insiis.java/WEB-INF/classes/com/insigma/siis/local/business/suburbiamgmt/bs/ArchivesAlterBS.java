/*     */ package WEB.com.insigma.siis.local.business.suburbiamgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.odin.framework.util.DateUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.ArchivesAlterEventBS;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac61;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.business.common.entity.Ae10;
/*     */ import com.insigma.siis.local.business.injury.bs.CompanyInfoDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.ArchivesAlterEventDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.entity.Icn2;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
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
/*     */ public class ArchivesAlterBS
/*     */   extends ArchivesAlterEventBS
/*     */ {
/*     */   public CompanyInfoDTO findCompanyCode(CompanyInfoDTO dto) throws AppException {
/*  35 */     HBSession session = HBUtil.getHBSession();
/*  36 */     String hql = "from Ab01 a where a.aaz001=:aaz001";
/*  37 */     Query query = session.createQuery(hql);
/*  38 */     query.setLong("aaz001", dto.getAaz001().longValue());
/*  39 */     Ab01 ab01 = (Ab01)query.uniqueResult();
/*  40 */     if (ab01 == null) {
/*  41 */       throw new AppException("璇ュ崟浣嶄笉瀛樺湪锛佽涓庣鐞嗗憳鑱旂郴锛?);
/*     */     }
/*  43 */     dto.setAab001(ab01.getAab001());
/*     */     
/*  45 */     hql = "from Ae10 a where a.aaz001=:aaz001";
/*  46 */     query = session.createQuery(hql);
/*  47 */     query.setLong("aaz001", dto.getAaz001().longValue());
/*  48 */     Ae10 ae10 = (Ae10)query.uniqueResult();
/*  49 */     if (ae10 == null) {
/*  50 */       throw new AppException("璇ュ崟浣嶄笉瀛樺湪锛佽涓庣鐞嗗憳鑱旂郴锛?);
/*     */     }
/*  52 */     dto.setAab004(ae10.getAab004());
/*     */     
/*  54 */     return dto;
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
/*     */   public ArchivesAlterEventDTO loadBasicMessage(Long aac001) throws AppException {
/*  69 */     HBSession sess = HBUtil.getHBSession();
/*  70 */     String hql = "from Ac60 ac where ac.id.aac001=:aac001 and ac.id.eae003=:eae003";
/*  71 */     Query query = sess.createQuery(hql);
/*  72 */     query.setLong("aac001", aac001.longValue());
/*  73 */     query.setString("eae003", "12");
/*  74 */     Ac60 ac60 = (Ac60)query.uniqueResult();
/*     */     
/*  76 */     if (ac60 == null) {
/*  77 */       throw new AppException("璇ヤ汉鍛樹笉鏄煄涔″眳姘戝吇鑰佸畾鏈熷緟閬囦韩鍙椾汉鍛橈紒");
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  85 */     hql = "from Icn2 ic where ic.id.aac001=:aac001 and ic.id.aae140='12'";
/*  86 */     query = sess.createQuery(hql);
/*  87 */     query.setLong("aac001", aac001.longValue());
/*  88 */     Icn2 icn2 = (Icn2)query.uniqueResult();
/*     */     
/*  90 */     ArchivesAlterEventDTO archivesAlterEventDTO = new ArchivesAlterEventDTO();
/*  91 */     BeanUtil.propertyCopy(ac60, archivesAlterEventDTO);
/*     */     
/*  93 */     archivesAlterEventDTO.setAic165(icn2.getAic165());
/*  94 */     archivesAlterEventDTO.setEic009(icn2.getEic009());
/*  95 */     archivesAlterEventDTO.setAae013(icn2.getAae013());
/*  96 */     archivesAlterEventDTO.setEnc001(icn2.getEnc001());
/*  97 */     archivesAlterEventDTO.setEnc010(icn2.getEnc010());
/*  98 */     CopyIgnoreProperty.copy(icn2, archivesAlterEventDTO);
/*  99 */     archivesAlterEventDTO.setAic162(DateUtil.formatDate(icn2.getAic162()));
/*     */ 
/*     */     
/* 102 */     hql = "from Ac61 ac where ac.aac001=:aac001 and ac.aaa036 in (select a.aaa036 from Aa17 a where a.eae003='12')";
/*     */     
/* 104 */     query = sess.createQuery(hql);
/* 105 */     query.setLong("aac001", aac001.longValue());
/* 106 */     List<Ac61> list_ac61 = query.list();
/*     */     
/* 108 */     for (Ac61 ac61 : list_ac61) {
/* 109 */       if (ac61.getAaa036().equals("120001")) {
/* 110 */         archivesAlterEventDTO.setElc001(ac61.getAae019()); continue;
/* 111 */       }  if (ac61.getAaa036().equals("120002")) {
/* 112 */         archivesAlterEventDTO.setElc002(ac61.getAae019());
/*     */       }
/*     */     } 
/*     */     
/* 116 */     return archivesAlterEventDTO;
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
/*     */   public Object loadEntity(Long aac001, String name) {
/* 131 */     HBSession sess = HBUtil.getHBSession();
/* 132 */     String hql = null;
/* 133 */     if (name.equals("Ac60")) {
/* 134 */       hql = "from " + name + " a where a.id.aac001=:aac001 and a.id.eae003='12'";
/*     */     } else {
/* 136 */       hql = "from " + name + " a where a.id.aac001=:aac001 and a.id.aae140='12'";
/*     */     } 
/* 138 */     Query query = sess.createQuery(hql);
/* 139 */     query.setLong("aac001", aac001.longValue());
/* 140 */     return query.uniqueResult();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {
/* 150 */     HBSession sess = HBUtil.getHBSession();
/* 151 */     Ac60 ac60 = (Ac60)loadEntity(getArchivesAlterDTO().getAac001(), "Ac60");
/* 152 */     setNewValue(ac60, "AC60");
/* 153 */     sess.update(ac60);
/*     */     
/* 155 */     Icn2 icn2 = (Icn2)loadEntity(getArchivesAlterDTO().getAac001(), "Icn2");
/* 156 */     setNewValue(icn2, "Icn2");
/* 157 */     sess.update(icn2);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\suburbiamgmt\bs\ArchivesAlterBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
