/*     */ package WEB.com.insigma.siis.local.business.dependant.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.SaveOrgInsDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.dependant.bs.BackInputDTO;
/*     */ import com.insigma.siis.local.business.dependant.bs.BackInputSaveDTO;
/*     */ import com.insigma.siis.local.business.dependant.entity.Ac62;
/*     */ import com.insigma.siis.local.business.oldage.bs.OldAgeArchivesAlterEventBS;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.entity.Ac67;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.entity.Ac68;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class BackInputBS
/*     */   extends BSSupport
/*     */   implements IEvent
/*     */ {
/*     */   private BackInputSaveDTO savedto;
/*     */   
/*     */   public BackInputSaveDTO getSavedto() {
/*  29 */     return this.savedto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setSavedto(BackInputSaveDTO savedto) {
/*  36 */     this.savedto = savedto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BackInputDTO loadBasicMessage(Long aac001) throws AppException {
/*  43 */     BackInputDTO dto = new BackInputDTO();
/*  44 */     HBSession session = HBUtil.getHBSession();
/*     */     
/*  46 */     String hql1 = "from Ac60 a where a.id.aac001=:aac001 and a.id.eae003  like '9%' ";
/*  47 */     Query query1 = session.createQuery(hql1);
/*  48 */     query1.setLong("aac001", aac001.longValue());
/*  49 */     List<Ac60> list1 = query1.list();
/*  50 */     if (list1.size() == 0)
/*  51 */       throw new AppException("璇ヤ汉鍛樻湭浜彈绀句細鏁戝姪寰呴亣锛?); 
/*  52 */     if (!((Ac60)list1.get(0)).getAae116().equals("0")) {
/*  53 */       throw new AppException("璇ヤ汉鍛樹笉鏄甯稿彂鏀剧姸鎬侊紒");
/*     */     }
/*  55 */     CopyIgnoreProperty.copy(list1.get(0), dto);
/*  56 */     dto.setEae003(((Ac60)list1.get(0)).getId().getEae003());
/*     */ 
/*     */     
/*  59 */     String hql = "from Ac62 a where a.aac001=:aac001";
/*  60 */     Query query = session.createQuery(hql);
/*  61 */     query.setLong("aac001", aac001.longValue());
/*  62 */     List<Ac62> list = query.list();
/*  63 */     dto.setEac049(((Ac62)list.get(0)).getEac049());
/*     */     
/*  65 */     OldAgeArchivesAlterEventBS orgInfoPublicBS = new OldAgeArchivesAlterEventBS();
/*  66 */     SaveOrgInsDTO orgInfoPublicDTO = orgInfoPublicBS.getInfoByAaz001(dto.getAaz001());
/*  67 */     dto.setAab001(orgInfoPublicDTO.getAab001());
/*  68 */     dto.setAab004(orgInfoPublicDTO.getAab004());
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  76 */     return dto;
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
/*  94 */     HBSession session = HBUtil.getHBSession();
/*  95 */     String hql = "from Ac67 a where a.aac001=:aac001 and a.eae003='14'";
/*  96 */     Query query = session.createQuery(hql);
/*  97 */     query.setLong("aac001", this.savedto.getAac001().longValue());
/*  98 */     List<Ac67> list = query.list();
/*     */     
/* 100 */     if (list.size() > 0) {
/* 101 */       Ac67 ac67 = query.list().get(0);
/* 102 */       ac67.setAae019(Double.valueOf(this.savedto.getAae019().doubleValue() + ac67.getAae019().doubleValue()));
/* 103 */       session.update(ac67);
/*     */       
/* 105 */       Ac68 ac68 = new Ac68();
/* 106 */       ac68.setAae002(this.savedto.getAae002());
/* 107 */       ac68.setAae013("鎵ｅ洖鏂板");
/* 108 */       ac68.setAae019(this.savedto.getAae019());
/* 109 */       ac68.setAaz296(ac67.getAaz296());
/* 110 */       ac68.setAaz297(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ297"))));
/* 111 */       ac68.setAaz308(this.savedto.getAaz308());
/* 112 */       ac68.setAae013(this.savedto.getAae013());
/* 113 */       session.save(ac68);
/*     */     } else {
/*     */       
/* 116 */       Ac67 ac67 = new Ac67();
/*     */       
/* 118 */       ac67.setAac001(this.savedto.getAac001());
/* 119 */       ac67.setAae019(this.savedto.getAae019());
/* 120 */       ac67.setAaz296(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ296"))));
/* 121 */       ac67.setEae003(this.savedto.getEae003());
/* 122 */       String aaa036 = "";
/* 123 */       if (ac67.getEae003().equals("90")) {
/* 124 */         aaa036 = "101809";
/* 125 */       } else if (ac67.getEae003().equals("91")) {
/* 126 */         aaa036 = "901019";
/*     */       } else {
/* 128 */         aaa036 = "901819";
/*     */       } 
/* 130 */       ac67.setAaa036(aaa036);
/* 131 */       session.save(ac67);
/*     */       
/* 133 */       Ac68 ac68 = new Ac68();
/* 134 */       ac68.setAae002(this.savedto.getAae002());
/* 135 */       ac68.setAae013("鎵ｅ洖鏂板");
/* 136 */       ac68.setAae019(this.savedto.getAae019());
/* 137 */       ac68.setAaz296(ac67.getAaz296());
/* 138 */       ac68.setAaz297(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ297"))));
/* 139 */       ac68.setAaz308(this.savedto.getAaz308());
/* 140 */       ac68.setAae013(this.savedto.getAae013());
/* 141 */       session.save(ac68);
/*     */     } 
/*     */     
/* 144 */     session.flush();
/*     */ 
/*     */     
/* 147 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private List<Ac60> list() {
/* 155 */     return null;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\dependant\bs\BackInputBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
