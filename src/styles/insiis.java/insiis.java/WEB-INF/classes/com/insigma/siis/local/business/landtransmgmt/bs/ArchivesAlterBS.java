/*     */ package WEB.com.insigma.siis.local.business.landtransmgmt.bs;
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
/*     */ import com.insigma.siis.local.business.landtransmgmt.bs.ArchivesAlterEventDTO;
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
/*     */ public class ArchivesAlterBS
/*     */   extends ArchivesAlterEventBS
/*     */ {
/*     */   public CompanyInfoDTO findCompanyCode(CompanyInfoDTO dto) throws AppException {
/*  32 */     HBSession session = HBUtil.getHBSession();
/*  33 */     String hql = "from Ab01 a where a.aaz001=:aaz001";
/*  34 */     Query query = session.createQuery(hql);
/*  35 */     query.setLong("aaz001", dto.getAaz001().longValue());
/*  36 */     Ab01 ab01 = (Ab01)query.uniqueResult();
/*  37 */     if (ab01 == null) {
/*  38 */       throw new AppException("璇ュ崟浣嶄笉瀛樺湪锛佽涓庣鐞嗗憳鑱旂郴锛?);
/*     */     }
/*     */ 
/*     */     
/*  42 */     hql = "from Ae10 a where a.aaz001=:aaz001";
/*  43 */     query = session.createQuery(hql);
/*  44 */     query.setLong("aaz001", dto.getAaz001().longValue());
/*  45 */     Ae10 ae10 = (Ae10)query.uniqueResult();
/*  46 */     if (ae10 == null) {
/*  47 */       throw new AppException("璇ュ崟浣嶄笉瀛樺湪锛佽涓庣鐞嗗憳鑱旂郴锛?);
/*     */     }
/*     */ 
/*     */     
/*  51 */     return dto;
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
/*  66 */     HBSession sess = HBUtil.getHBSession();
/*  67 */     String hql = "from Ac60 ac where ac.id.aac001=:aac001 and ac.id.eae003=:eae003";
/*  68 */     Query query = sess.createQuery(hql);
/*  69 */     query.setLong("aac001", aac001.longValue());
/*  70 */     query.setString("eae003", "15");
/*  71 */     Ac60 ac60 = (Ac60)query.uniqueResult();
/*     */     
/*  73 */     if (ac60 == null) {
/*  74 */       throw new AppException("璇ヤ汉鍛樹笉鏄湡鍦版祦杞畾鏈熷緟閬囦韩鍙椾汉鍛橈紒");
/*     */     }
/*     */ 
/*     */     
/*  78 */     if (!ac60.getAae116().equals("0")) {
/*  79 */       throw new AppException("寰呴亣鍙戞斁鐘舵€佷笉鏄甯稿彂鏀撅紒");
/*     */     }
/*     */     
/*  82 */     hql = "from Ic10 ic where ic.id.aac001=:aac001 and ic.id.aae140='15'";
/*  83 */     query = sess.createQuery(hql);
/*  84 */     query.setLong("aac001", aac001.longValue());
/*  85 */     Ic10 ic10 = (Ic10)query.uniqueResult();
/*     */     
/*  87 */     ArchivesAlterEventDTO archivesAlterEventDTO = new ArchivesAlterEventDTO();
/*  88 */     BeanUtil.propertyCopy(ac60, archivesAlterEventDTO);
/*  89 */     archivesAlterEventDTO.setAic162(DateUtil.formatDate(ic10.getAic162()));
/*  90 */     archivesAlterEventDTO.setAic165(ic10.getAic165());
/*  91 */     archivesAlterEventDTO.setEic009(ic10.getEic009());
/*  92 */     archivesAlterEventDTO.setAae013(ic10.getAae013());
/*     */     
/*  94 */     hql = "from Ac61 ac where ac.aac001=:aac001 and ac.aaa036 in (select a.aaa036 from Aa17 a where a.eae003='15')";
/*     */     
/*  96 */     query = sess.createQuery(hql);
/*  97 */     query.setLong("aac001", aac001.longValue());
/*  98 */     List<Ac61> list_ac61 = query.list();
/*     */     
/* 100 */     for (Ac61 ac61 : list_ac61) {
/* 101 */       if (ac61.getAaa036().equals("150001")) {
/* 102 */         archivesAlterEventDTO.setElc001(ac61.getAae019()); continue;
/* 103 */       }  if (ac61.getAaa036().equals("150002")) {
/* 104 */         archivesAlterEventDTO.setElc002(ac61.getAae019());
/*     */       }
/*     */     } 
/*     */     
/* 108 */     return archivesAlterEventDTO;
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
/* 122 */     HBSession sess = HBUtil.getHBSession();
/* 123 */     String hql = null;
/* 124 */     if (name.equals("Ac60")) {
/* 125 */       hql = "from " + name + " a where a.id.aac001=:aac001 and a.id.eae003='15'";
/*     */     } else {
/* 127 */       hql = "from " + name + " a where a.id.aac001=:aac001 and a.id.aae140='15'";
/*     */     } 
/* 129 */     Query query = sess.createQuery(hql);
/* 130 */     query.setLong("aac001", aac001.longValue());
/* 131 */     return query.uniqueResult();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {
/* 141 */     HBSession sess = HBUtil.getHBSession();
/* 142 */     Ac60 ac60 = (Ac60)loadEntity(getArchivesAlterDTO().getAac001(), "Ac60");
/* 143 */     setNewValue(ac60, "AC60");
/* 144 */     sess.update(ac60);
/*     */     
/* 146 */     Ic10 ic10 = (Ic10)loadEntity(getArchivesAlterDTO().getAac001(), "Ic10");
/* 147 */     setNewValue(ic10, "IC10");
/* 148 */     sess.update(ic10);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\landtransmgmt\bs\ArchivesAlterBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
