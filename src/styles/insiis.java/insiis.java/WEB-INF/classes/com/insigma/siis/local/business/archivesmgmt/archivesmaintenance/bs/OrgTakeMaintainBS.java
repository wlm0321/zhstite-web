/*     */ package WEB.com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ab03;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.OrgTakeMaintainDTO;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class OrgTakeMaintainBS
/*     */   implements IEvent
/*     */ {
/*     */   private OrgTakeMaintainDTO dto;
/*     */   
/*     */   public OrgTakeMaintainDTO getDto() {
/*  23 */     return this.dto;
/*     */   }
/*     */   public void setDto(OrgTakeMaintainDTO dto) {
/*  26 */     this.dto = dto;
/*     */   }
/*     */   
/*     */   public Object save() throws AppException {
/*  30 */     HBSession sess = HBUtil.getHBSession();
/*  31 */     Ab01 ab01 = (Ab01)sess.get(Ab01.class, this.dto.getAaz001());
/*  32 */     ab01.setAae013(this.dto.getAae013());
/*  33 */     sess.update(ab01);
/*     */     
/*  35 */     Query query = sess.createQuery("from Ab03 a where a.aaz001=:aaz001 and a.aaz312='EAB028'")
/*  36 */       .setLong("aaz001", this.dto.getAaz001().longValue());
/*  37 */     List<Ab03> list = query.list();
/*  38 */     if (list.isEmpty()) {
/*  39 */       Ab03 ab03 = new Ab03();
/*  40 */       ab03.setEab017(Long.valueOf(HBUtil.getSequence("SQ_EAB017")));
/*  41 */       ab03.setAaz001(this.dto.getAaz001());
/*  42 */       ab03.setAaz312("EAB028");
/*  43 */       ab03.setAaz313(this.dto.getEab028());
/*  44 */       sess.save(ab03);
/*     */     } else {
/*     */       
/*  47 */       Ab03 ab03 = list.get(0);
/*  48 */       ab03.setAaz313(this.dto.getEab028());
/*  49 */       sess.update(ab03);
/*     */     } 
/*     */     
/*  52 */     query = sess.createQuery("from Ab03 a where a.aaz001=:aaz001 and a.aaz312='AAE041'")
/*  53 */       .setLong("aaz001", this.dto.getAaz001().longValue());
/*  54 */     list = query.list();
/*  55 */     if (list.isEmpty()) {
/*  56 */       Ab03 ab03 = new Ab03();
/*  57 */       ab03.setEab017(Long.valueOf(HBUtil.getSequence("SQ_EAB017")));
/*  58 */       ab03.setAaz001(this.dto.getAaz001());
/*  59 */       ab03.setAaz312("AAE041");
/*  60 */       ab03.setAaz313(this.dto.getAae041().toString());
/*  61 */       sess.save(ab03);
/*     */     } else {
/*  63 */       Ab03 ab03 = list.get(0);
/*  64 */       ab03.setAaz313(this.dto.getAae041().toString());
/*  65 */       sess.update(ab03);
/*     */     } 
/*     */     
/*  68 */     query = sess.createQuery("from Ab03 a where a.aaz001=:aaz001 and a.aaz312='EAB023'")
/*  69 */       .setLong("aaz001", this.dto.getAaz001().longValue());
/*  70 */     list = query.list();
/*  71 */     if (list.isEmpty()) {
/*  72 */       Ab03 ab03 = new Ab03();
/*  73 */       ab03.setEab017(Long.valueOf(HBUtil.getSequence("SQ_EAB017")));
/*  74 */       ab03.setAaz001(this.dto.getAaz001());
/*  75 */       ab03.setAaz312("EAB023");
/*  76 */       ab03.setAaz313(this.dto.getEab023().toString());
/*  77 */       sess.save(ab03);
/*     */     } else {
/*  79 */       Ab03 ab03 = list.get(0);
/*  80 */       ab03.setAaz313(this.dto.getEab023().toString());
/*  81 */       sess.update(ab03);
/*     */     } 
/*  83 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {}
/*     */ 
/*     */ 
/*     */   
/*     */   public OrgTakeMaintainDTO getTakeInfo(Long aaz001) throws AppException {
/*  99 */     HBSession sess = HBUtil.getHBSession();
/* 100 */     Ab01 ab01 = (Ab01)sess.get(Ab01.class, aaz001);
/* 101 */     OrgTakeMaintainDTO dto = new OrgTakeMaintainDTO();
/* 102 */     dto.setAae013(ab01.getAae013());
/* 103 */     Query query = sess.createQuery("from Ab03 a where a.aaz001=:aaz001 and a.aaz312 in ('EAB028','AAE041','EAB023')")
/* 104 */       .setLong("aaz001", aaz001.longValue());
/* 105 */     List<Ab03> list = query.list();
/* 106 */     if (list.isEmpty()) {
/* 107 */       return dto;
/*     */     }
/* 109 */     for (Ab03 i : list) {
/* 110 */       if (i.getAaz312().equalsIgnoreCase("EAB028")) {
/* 111 */         dto.setEab028(i.getAaz313()); continue;
/*     */       } 
/* 113 */       if (i.getAaz312().equalsIgnoreCase("AAE041")) {
/* 114 */         dto.setAae041(Long.valueOf(i.getAaz313())); continue;
/*     */       } 
/* 116 */       if (i.getAaz312().equalsIgnoreCase("EAB023")) {
/* 117 */         dto.setEab023(Long.valueOf(i.getAaz313()));
/*     */       }
/*     */     } 
/* 120 */     return dto;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\archivesmaintenance\bs\OrgTakeMaintainBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
