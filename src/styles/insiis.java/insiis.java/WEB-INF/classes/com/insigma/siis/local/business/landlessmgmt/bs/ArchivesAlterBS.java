/*     */ package WEB.com.insigma.siis.local.business.landlessmgmt.bs;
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
/*     */ import com.insigma.siis.local.business.landlessmgmt.bs.ArchivesAlterEventDTO;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ic10;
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
/*     */ public class ArchivesAlterBS
/*     */   extends ArchivesAlterEventBS
/*     */ {
/*     */   public CompanyInfoDTO findCompanyCode(CompanyInfoDTO dto) throws AppException {
/*  33 */     HBSession session = HBUtil.getHBSession();
/*  34 */     String hql = "from Ab01 a where a.aaz001=:aaz001";
/*  35 */     Query query = session.createQuery(hql);
/*  36 */     query.setLong("aaz001", dto.getAaz001().longValue());
/*  37 */     Ab01 ab01 = (Ab01)query.uniqueResult();
/*  38 */     if (ab01 == null) {
/*  39 */       throw new AppException("璇ュ崟浣嶄笉瀛樺湪锛佽涓庣鐞嗗憳鑱旂郴锛?);
/*     */     }
/*     */ 
/*     */     
/*  43 */     hql = "from Ae10 a where a.aaz001=:aaz001";
/*  44 */     query = session.createQuery(hql);
/*  45 */     query.setLong("aaz001", dto.getAaz001().longValue());
/*  46 */     Ae10 ae10 = (Ae10)query.uniqueResult();
/*  47 */     if (ae10 == null) {
/*  48 */       throw new AppException("璇ュ崟浣嶄笉瀛樺湪锛佽涓庣鐞嗗憳鑱旂郴锛?);
/*     */     }
/*     */ 
/*     */     
/*  52 */     return dto;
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
/*  67 */     HBSession sess = HBUtil.getHBSession();
/*  68 */     String hql = "from Ac60 ac where ac.id.aac001=:aac001 and ac.id.eae003=:eae003";
/*  69 */     Query query = sess.createQuery(hql);
/*  70 */     query.setLong("aac001", aac001.longValue());
/*  71 */     query.setString("eae003", "13");
/*  72 */     Ac60 ac60 = (Ac60)query.uniqueResult();
/*     */     
/*  74 */     if (ac60 == null) {
/*  75 */       throw new AppException("璇ヤ汉鍛樹笉鏄湡淇濆畾鏈熷緟閬囦韩鍙椾汉鍛橈紒");
/*     */     }
/*     */ 
/*     */     
/*  79 */     if (!ac60.getAae116().equals("0")) {
/*  80 */       throw new AppException("寰呴亣鍙戞斁鐘舵€佷笉鏄甯稿彂鏀撅紒");
/*     */     }
/*     */     
/*  83 */     hql = "from Ic10 ic where ic.id.aac001=:aac001 and ic.id.aae140='13'";
/*  84 */     query = sess.createQuery(hql);
/*  85 */     query.setLong("aac001", aac001.longValue());
/*  86 */     Ic10 ic10 = (Ic10)query.uniqueResult();
/*     */     
/*  88 */     ArchivesAlterEventDTO archivesAlterEventDTO = new ArchivesAlterEventDTO();
/*  89 */     BeanUtil.propertyCopy(ac60, archivesAlterEventDTO);
/*  90 */     archivesAlterEventDTO.setAic162(DateUtil.formatDate(ic10.getAic162()));
/*  91 */     archivesAlterEventDTO.setAic165(ic10.getAic165());
/*  92 */     archivesAlterEventDTO.setEic009(ic10.getEic009());
/*  93 */     archivesAlterEventDTO.setAae013(ic10.getAae013());
/*     */     
/*  95 */     hql = "from Ac61 ac where ac.aac001=:aac001 and ac.aaa036 in (select a.aaa036 from Aa17 a where a.eae003='13')";
/*     */     
/*  97 */     query = sess.createQuery(hql);
/*  98 */     query.setLong("aac001", aac001.longValue());
/*  99 */     List<Ac61> list_ac61 = query.list();
/*     */     
/* 101 */     for (Ac61 ac61 : list_ac61) {
/* 102 */       if (ac61.getAaa036().equals("130001")) {
/* 103 */         archivesAlterEventDTO.setElc001(ac61.getAae019()); continue;
/* 104 */       }  if (ac61.getAaa036().equals("130002")) {
/* 105 */         archivesAlterEventDTO.setElc002(ac61.getAae019());
/*     */       }
/*     */     } 
/*     */     
/* 109 */     return archivesAlterEventDTO;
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
/* 123 */     HBSession sess = HBUtil.getHBSession();
/* 124 */     String hql = null;
/* 125 */     if (name.equals("Ac60")) {
/* 126 */       hql = "from " + name + " a where a.id.aac001=:aac001 and a.id.eae003='13'";
/*     */     } else {
/* 128 */       hql = "from " + name + " a where a.id.aac001=:aac001 and a.id.aae140='13'";
/*     */     } 
/* 130 */     Query query = sess.createQuery(hql);
/* 131 */     query.setLong("aac001", aac001.longValue());
/* 132 */     return query.uniqueResult();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {
/* 142 */     HBSession sess = HBUtil.getHBSession();
/* 143 */     Ac60 ac60 = (Ac60)loadEntity(getArchivesAlterDTO().getAac001(), "Ac60");
/* 144 */     setNewValue(ac60, "AC60");
/* 145 */     sess.update(ac60);
/*     */     
/* 147 */     Ic10 ic10 = (Ic10)loadEntity(getArchivesAlterDTO().getAac001(), "Ic10");
/* 148 */     setNewValue(ic10, "IC10");
/* 149 */     sess.update(ic10);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\landlessmgmt\bs\ArchivesAlterBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
