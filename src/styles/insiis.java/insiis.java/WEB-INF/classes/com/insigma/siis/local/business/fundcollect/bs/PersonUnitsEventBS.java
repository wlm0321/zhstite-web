/*     */ package WEB.com.insigma.siis.local.business.fundcollect.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac05;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac25;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ac24;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.module.fundcollection.ruralmedback.PersonUnitsDTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac20DTO;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ public class PersonUnitsEventBS
/*     */   extends BSSupport
/*     */ {
/*     */   private List<Ac05> ac05List;
/*     */   private List<Ac24> ac24List;
/*     */   
/*     */   public PersonUnitsEventBS() {
/*  26 */     if (this.ac05List == null)
/*  27 */       this.ac05List = new ArrayList<Ac05>(); 
/*  28 */     if (this.ac24List == null) {
/*  29 */       this.ac24List = new ArrayList<Ac24>();
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {
/*  35 */     HBSession session = HBUtil.getHBSession();
/*  36 */     for (int i = 0; i < this.ac05List.size(); i++) {
/*  37 */       Query query_ac25 = session.createQuery("from Ac25 a where a.aaz157=:aaz157");
/*  38 */       query_ac25.setLong("aaz157", ((Ac05)this.ac05List.get(i)).getAaz157().longValue());
/*  39 */       List<Ac25> ac25Lst = query_ac25.list();
/*  40 */       if (ac25Lst != null && !ac25Lst.isEmpty()) {
/*  41 */         Ac25 ac25 = ac25Lst.get(0);
/*  42 */         ac25.setAaz001(Long.valueOf(((Ac24)this.ac24List.get(0)).getAae124()));
/*  43 */         session.update(ac25);
/*     */       } 
/*     */     } 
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
/*     */   public void load(Long aaz308) throws AppException {
/*  57 */     Query query_ac05 = HBUtil.getHBSession().createQuery(
/*  58 */         "from Ac05 a where a.aaz308=:aaz308");
/*  59 */     query_ac05.setLong("aaz308", aaz308.longValue());
/*  60 */     List<Ac05> list = query_ac05.list();
/*  61 */     if (list != null && !list.isEmpty())
/*  62 */       this.ac05List.addAll(list); 
/*  63 */     Query query_ac24 = HBUtil.getHBSession().createQuery(
/*  64 */         "from Ac24 a where a.aaz308=:aaz308");
/*  65 */     query_ac24.setLong("aaz308", aaz308.longValue());
/*  66 */     List<Ac24> ac24list = query_ac24.list();
/*  67 */     this.ac24List.addAll(ac24list);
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
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save(PersonUnitsDTO dto) throws AppException {
/*  86 */     HBSession sess = HBUtil.getHBSession();
/*  87 */     String name = SysUtil.getCacheCurrentUser().getUser().getUsername();
/*  88 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/*  89 */     for (int i = 0; i < dto.getAc25Data().size(); i++) {
/*  90 */       Long aaz308 = null;
/*  91 */       eventDto.setAaz002(dto.getAaz002());
/*  92 */       eventDto.setAaz309("AC05");
/*     */       try {
/*  94 */         aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/*  95 */       } catch (Exception e) {
/*  96 */         throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */       } 
/*  98 */       Ac05 ac05 = new Ac05();
/*  99 */       ac05.setAaz308(aaz308);
/* 100 */       ac05.setAaz159(((Ac20DTO)dto.getAc25Data().get(i)).getAaz159());
/* 101 */       ac05.setAaz157(((Ac20DTO)dto.getAc25Data().get(i)).getAaz157());
/* 102 */       ac05.setAae036(HBUtil.getSysdate());
/* 103 */       ac05.setAae011(name);
/* 104 */       sess.save(ac05);
/*     */ 
/*     */       
/* 107 */       Ac24 ac24_n = new Ac24();
/* 108 */       ac24_n.setAaz162(Long.valueOf(HBUtil.getSequence("SQ_AAZ162")));
/* 109 */       ac24_n.setAaz308(aaz308);
/* 110 */       ac24_n.setEae001("AC25");
/* 111 */       ac24_n.setAae122("AAZ001");
/* 112 */       ac24_n.setAae123(((Ac20DTO)dto.getAc25Data().get(i)).getAaz001().toString());
/* 113 */       ac24_n.setAae124(dto.getAaz001().toString());
/* 114 */       ac24_n.setAae121("缁勭粐ID");
/* 115 */       sess.save(ac24_n);
/*     */     } 
/* 117 */     return null;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\fundcollect\bs\PersonUnitsEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
