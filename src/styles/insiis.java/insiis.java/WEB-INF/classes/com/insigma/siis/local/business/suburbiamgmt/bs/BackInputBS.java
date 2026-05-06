/*     */ package WEB.com.insigma.siis.local.business.suburbiamgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.SaveOrgInsDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.oldage.bs.OldAgeArchivesAlterEventBS;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.BackInputDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.BackInputSaveDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.entity.Ac67;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.entity.Ac68;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.entity.Icn2;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ public class BackInputBS
/*     */   extends BSSupport
/*     */   implements IEvent
/*     */ {
/*     */   private BackInputSaveDTO savedto;
/*     */   
/*     */   public BackInputSaveDTO getSavedto() {
/*  30 */     return this.savedto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setSavedto(BackInputSaveDTO savedto) {
/*  37 */     this.savedto = savedto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BackInputDTO loadBasicMessage(Long aac001) throws AppException {
/*  44 */     BackInputDTO dto = new BackInputDTO();
/*  45 */     HBSession session = HBUtil.getHBSession();
/*     */     
/*  47 */     String hql1 = "from Ac60 a where a.id.aac001=:aac001 and a.id.eae003 ='12' ";
/*  48 */     Query query1 = session.createQuery(hql1);
/*  49 */     query1.setLong("aac001", aac001.longValue());
/*  50 */     List<Ac60> list1 = query1.list();
/*  51 */     if (list1.size() == 0)
/*  52 */       throw new AppException("璇ヤ汉鍛樻湭浜彈灞呬繚寰呴亣锛?); 
/*  53 */     if (!((Ac60)list1.get(0)).getAae116().equals("0")) {
/*  54 */       throw new AppException("璇ヤ汉鍛樹笉鏄甯稿彂鏀剧姸鎬侊紒");
/*     */     }
/*  56 */     CopyIgnoreProperty.copy(list1.get(0), dto);
/*     */ 
/*     */     
/*  59 */     String hql = "from Icn2 a where a.id.aac001=:aac001 and a.id.aae140='12'";
/*  60 */     Query query = session.createQuery(hql);
/*  61 */     query.setLong("aac001", aac001.longValue());
/*  62 */     List<Icn2> list = query.list();
/*  63 */     CopyIgnoreProperty.copy(list.get(0), dto);
/*     */ 
/*     */     
/*  66 */     String hql2 = "from Ac01 a where a.aac001=:aac001";
/*  67 */     Query query2 = session.createQuery(hql2);
/*  68 */     query2.setLong("aac001", aac001.longValue());
/*  69 */     Ac01 ac01 = (Ac01)query2.uniqueResult();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  75 */     CopyIgnoreProperty.copy(ac01, dto);
/*     */ 
/*     */     
/*  78 */     String hql_1 = "from Ac20 a where a.aac001=:aac001 and a.aae140='12' ";
/*  79 */     Query query_1 = session.createQuery(hql_1);
/*  80 */     query_1.setLong("aac001", aac001.longValue());
/*  81 */     Ac20 ac20 = (Ac20)query_1.uniqueResult();
/*  82 */     if (ac20 != null) {
/*  83 */       CopyIgnoreProperty.copy(ac20, dto);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  89 */     OldAgeArchivesAlterEventBS orgInfoPublicBS = new OldAgeArchivesAlterEventBS();
/*  90 */     SaveOrgInsDTO orgInfoPublicDTO = orgInfoPublicBS.getInfoByAaz001(dto.getAaz001());
/*  91 */     dto.setAab001(orgInfoPublicDTO.getAab001());
/*  92 */     dto.setAab004(orgInfoPublicDTO.getAab004());
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 100 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/* 118 */     HBSession session = HBUtil.getHBSession();
/* 119 */     String hql = "from Ac67 a where a.aac001=:aac001 and a.eae003='12'";
/* 120 */     Query query = session.createQuery(hql);
/* 121 */     query.setLong("aac001", this.savedto.getAac001().longValue());
/* 122 */     List<Ac67> list = query.list();
/*     */     
/* 124 */     if (list.size() > 0) {
/* 125 */       Ac67 ac67 = query.list().get(0);
/* 126 */       ac67.setAae019(Double.valueOf(this.savedto.getAae019().doubleValue() + ac67.getAae019().doubleValue()));
/* 127 */       session.update(ac67);
/*     */       
/* 129 */       Ac68 ac68 = new Ac68();
/* 130 */       ac68.setAae002(this.savedto.getAae002());
/* 131 */       ac68.setAae013("鎵ｅ洖鏂板");
/* 132 */       ac68.setAae019(this.savedto.getAae019());
/* 133 */       ac68.setAaz296(ac67.getAaz296());
/* 134 */       ac68.setAaz297(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ297"))));
/* 135 */       ac68.setAaz308(this.savedto.getAaz308());
/* 136 */       ac68.setAae013(this.savedto.getAae013());
/* 137 */       session.save(ac68);
/*     */     } else {
/*     */       
/* 140 */       Ac67 ac67 = new Ac67();
/* 141 */       ac67.setAaa036("121910");
/* 142 */       ac67.setAac001(this.savedto.getAac001());
/* 143 */       ac67.setAae019(this.savedto.getAae019());
/* 144 */       ac67.setAaz296(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ296"))));
/* 145 */       ac67.setEae003("12");
/* 146 */       session.save(ac67);
/*     */       
/* 148 */       Ac68 ac68 = new Ac68();
/* 149 */       ac68.setAae002(this.savedto.getAae002());
/* 150 */       ac68.setAae013("鎵ｅ洖鏂板");
/* 151 */       ac68.setAae019(this.savedto.getAae019());
/* 152 */       ac68.setAaz296(ac67.getAaz296());
/* 153 */       ac68.setAaz297(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ297"))));
/* 154 */       ac68.setAaz308(this.savedto.getAaz308());
/* 155 */       ac68.setAae013(this.savedto.getAae013());
/* 156 */       session.save(ac68);
/*     */     } 
/*     */     
/* 159 */     session.flush();
/*     */ 
/*     */     
/* 162 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private List<Ac60> list() {
/* 170 */     return null;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\suburbiamgmt\bs\BackInputBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
