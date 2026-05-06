/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.common.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.entity.Kai8;
/*     */ import com.insigma.siis.local.business.medicalmgmt.diseasecatalogmgmt.entity.Ka08;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalmaintainmgmt.bs.EspecialDiseaseMaintainDTO;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class EspecialDiseaseMaintainEventBS
/*     */   implements IEvent
/*     */ {
/*     */   private EspecialDiseaseMaintainDTO maindto;
/*     */   private List<Kai8> kai8list;
/*     */   private Long aaz308;
/*     */   
/*     */   public Object save() throws AppException {
/*     */     Long aaz308;
/*  30 */     HBSession session = HBUtil.getHBSession();
/*  31 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/*  32 */     eventDto.setAaz002(this.maindto.getAaz002());
/*  33 */     eventDto.setAaz309("KAI8");
/*     */     
/*     */     try {
/*  36 */       aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/*  37 */     } catch (Exception e) {
/*  38 */       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!");
/*     */     } 
/*  40 */     Kai8 kai8 = new Kai8();
/*  41 */     kai8.setAaz308(aaz308);
/*  42 */     kai8.setAaz002(this.maindto.getAaz002());
/*  43 */     if (this.maindto.getAaz149() == null) {
/*  44 */       kai8.setAaz149(Long.valueOf(HBUtil.getSequence("SQ_AAZ149")));
/*     */     } else {
/*  46 */       kai8.setAaz149(this.maindto.getAaz149());
/*     */     } 
/*  48 */     kai8.setAka035(this.maindto.getAka035());
/*  49 */     kai8.setEke070(this.maindto.getEke070());
/*  50 */     kai8.setEke071(this.maindto.getEke071());
/*  51 */     kai8.setAka020(this.maindto.getAka020());
/*  52 */     kai8.setAka021(this.maindto.getAka021());
/*  53 */     kai8.setAae100("1");
/*  54 */     kai8.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  55 */     kai8.setAae036(HBUtil.getSysdate());
/*  56 */     kai8.setAae013(this.maindto.getAae013());
/*  57 */     kai8.setGah001(this.maindto.getGah001());
/*  58 */     session.save(kai8);
/*  59 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/*  67 */     Query query = HBUtil.getHBSession().createQuery(
/*  68 */         "from Kai8 a where a.aaz308=:aaz308");
/*  69 */     query.setLong("aaz308", aaz308.longValue());
/*  70 */     this.kai8list = query.list();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {
/*  78 */     HBSession session = HBUtil.getHBSession();
/*  79 */     Kai8 kai8 = new Kai8();
/*  80 */     kai8 = this.kai8list.get(0);
/*  81 */     Query ka08Query = session.createQuery("from Ka08 a where a.aaz149=:aaz149 and aae100='1'");
/*  82 */     ka08Query.setLong("aaz149", kai8.getAaz149().longValue());
/*  83 */     List<Ka08> ka08List = ka08Query.list();
/*  84 */     if (ka08List.size() > 0) {
/*  85 */       Ka08 ka08 = new Ka08();
/*  86 */       ka08 = ka08List.get(0);
/*  87 */       BeanUtil.propertyCopy(kai8, ka08);
/*  88 */       session.update(ka08);
/*  89 */       session.delete(kai8);
/*     */     } else {
/*  91 */       List<Ka08> queryList = session.createQuery("from Ka08 a").list();
/*  92 */       for (int i = 0; i < queryList.size(); i++) {
/*  93 */         if (kai8.getAka035().equals(((Ka08)queryList.get(i)).getAka035())) {
/*  94 */           throw new AppException("鐗规畩鐥呯缂栫爜閲嶅");
/*     */         }
/*  96 */         if (kai8.getEke070().equals(((Ka08)queryList.get(i)).getEke070())) {
/*  97 */           throw new AppException("鐗规畩鐥呯鍚嶇О閲嶅");
/*     */         }
/*     */       } 
/* 100 */       Ka08 ka08 = new Ka08();
/* 101 */       ka08.setAaz149(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ149"))));
/* 102 */       BeanUtil.propertyCopy(kai8, ka08);
/* 103 */       session.save(ka08);
/* 104 */       session.delete(kai8);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public EspecialDiseaseMaintainDTO getMaindto() {
/* 110 */     return this.maindto;
/*     */   }
/*     */   
/*     */   public void setMaindto(EspecialDiseaseMaintainDTO maindto) {
/* 114 */     this.maindto = maindto;
/*     */   }
/*     */   
/*     */   public List<Kai8> getKai8list() {
/* 118 */     return this.kai8list;
/*     */   }
/*     */   
/*     */   public void setKai8list(List<Kai8> kai8list) {
/* 122 */     this.kai8list = kai8list;
/*     */   }
/*     */   
/*     */   public Long getAaz308() {
/* 126 */     return this.aaz308;
/*     */   }
/*     */   
/*     */   public void setAaz308(Long aaz308) {
/* 130 */     this.aaz308 = aaz308;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\common\bs\EspecialDiseaseMaintainEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
