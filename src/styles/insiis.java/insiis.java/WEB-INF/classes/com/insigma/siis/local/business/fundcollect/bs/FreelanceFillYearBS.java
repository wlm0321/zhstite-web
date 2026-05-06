/*     */ package WEB.com.insigma.siis.local.business.fundcollect.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac10;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.entity.Aa50;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.Ac45DTO;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.StaffFillMed;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.SubsequentCollectionCalculateIntFace;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac45;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import java.sql.CallableStatement;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ public class FreelanceFillYearBS
/*     */   extends BSSupport
/*     */ {
/*     */   private Long sno;
/*     */   
/*     */   public FreelanceFillYearBS() {}
/*     */   
/*     */   public FreelanceFillYearBS(Long aaz002) {
/*  30 */     this.sno = aaz002;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Ac10> getMedicareMonth(Long aac001) {
/*  41 */     HBSession session = HBUtil.getHBSession();
/*     */ 
/*     */     
/*  44 */     Query query = session.createQuery("from Ac10 a where (a.aac001, a.aac155, a.aaz305) in (select b.aac001, b.aac155, MAX(aaz305) from Ac10 b group by b.aac001, b.aac155) and a.aac001 = :aac001");
/*  45 */     query.setLong("aac001", aac001.longValue());
/*  46 */     List<Ac10> list = query.list();
/*  47 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Ac20 getInsur(Long aac001, String aae140) {
/*  58 */     HBSession session = HBUtil.getHBSession();
/*  59 */     Query query = session
/*  60 */       .createQuery("from Ac20 a where a.aac001=:aac001 and a.aae140=:aae140");
/*  61 */     query.setLong("aac001", aac001.longValue());
/*  62 */     query.setString("aae140", aae140);
/*  63 */     List<Ac20> list = query.list();
/*  64 */     if (list.size() > 0) {
/*  65 */       return list.get(0);
/*     */     }
/*  67 */     return null;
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
/*     */   public Ac20 injoy(Long aac001) throws AppException {
/*  79 */     HBSession sess = HBUtil.getHBSession();
/*     */     try {
/*  81 */       CallableStatement proc = null;
/*  82 */       proc = sess.connection().prepareCall(
/*  83 */           "{ call SBP_INSURE.p_insuremed(?,?,?) }");
/*  84 */       proc.setLong(1, aac001.longValue());
/*  85 */       proc.registerOutParameter(2, 4);
/*  86 */       proc.registerOutParameter(3, 12);
/*  87 */       proc.execute();
/*  88 */       Integer ret = Integer.valueOf(proc.getInt(2));
/*  89 */       String msg = proc.getString(3);
/*  90 */       if (ret.intValue() == -1) {
/*  91 */         throw new AppException(msg);
/*     */       }
/*  93 */     } catch (Exception e) {
/*  94 */       throw new AppException("鐢熸垚鍖荤枟闄╃鍑洪敊锛乗n" + e);
/*     */     } 
/*  96 */     Query query = sess
/*  97 */       .createQuery("from Ac20 a where a.aac001=:aac001 and a.aae140=:aae140");
/*  98 */     query.setLong("aac001", aac001.longValue());
/*  99 */     query.setString("aae140", "20");
/* 100 */     List<Ac20> list = query.list();
/* 101 */     if (list.size() > 0) {
/* 102 */       return list.get(0);
/*     */     }
/* 104 */     return null;
/*     */   }
/*     */   
/*     */   public void save(List<Ac45DTO> list) throws AppException {
/* 108 */     HBSession session = HBUtil.getHBSession();
/* 109 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 110 */     Long aaz308 = null;
/* 111 */     if (list == null || list.isEmpty())
/*     */       return; 
/* 113 */     for (int i = 0; i < list.size(); i++) {
/* 114 */       eventDto.setAaz002(this.sno);
/* 115 */       eventDto.setAaz309("AC45");
/* 116 */       Ac45 ac45 = new Ac45();
/*     */       
/* 118 */       if (((Ac45DTO)list.get(i)).getAab033().equalsIgnoreCase("2") && (
/* 119 */         (Ac45DTO)list.get(i)).getEzd001().equalsIgnoreCase("29") && (
/* 120 */         (Ac45DTO)list.get(i)).getAaa121().equalsIgnoreCase("A20033")) {
/* 121 */         ((Ac45DTO)list.get(i)).setEzd001("20");
/*     */       }
/*     */       
/*     */       try {
/* 125 */         aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 126 */       } catch (Exception e) {
/* 127 */         throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!!");
/*     */       } 
/* 129 */       ((Ac45DTO)list.get(i)).setAaz308(aaz308);
/* 130 */       CopyEventBeanExtends.copy(list.get(i), ac45);
/* 131 */       session.save(ac45);
/*     */     } 
/* 133 */     session.flush();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(SubsequentCollectionCalculateIntFace ifs) throws AppException {
/* 139 */     Query query = HBUtil.getHBSession().createQuery(
/* 140 */         " from Aa50 a where a.aaz002 =:aaz002 order by a.aaz308 asc");
/* 141 */     query.setLong("aaz002", this.sno.longValue());
/* 142 */     List<Aa50> listAa50 = query.list();
/* 143 */     if (listAa50.size() <= 0) {
/*     */       return;
/*     */     }
/* 146 */     List<Ac45> list = new ArrayList<Ac45>();
/* 147 */     for (int i = 0; i < listAa50.size(); i++) {
/* 148 */       Aa50 aa50 = listAa50.get(i);
/* 149 */       if (aa50.getAaz309().equalsIgnoreCase("AC45"))
/* 150 */         list.addAll(getAc45(aa50.getAaz308())); 
/*     */     } 
/* 152 */     (new StaffFillMed()).audit(list, ifs);
/*     */   }
/*     */ 
/*     */   
/*     */   public List<Ac45> getAc45(Long aaz308) throws AppException {
/* 157 */     HBSession session = HBUtil.getHBSession();
/* 158 */     Query query = session.createQuery("from Ac45 where aaz308=:aaz308");
/* 159 */     query.setLong("aaz308", aaz308.longValue());
/* 160 */     List<Ac45> list = new ArrayList<Ac45>();
/* 161 */     list = query.list();
/* 162 */     return list;
/*     */   }
/*     */   
/*     */   public Long getSno() {
/* 166 */     return this.sno;
/*     */   }
/*     */   
/*     */   public void setSno(Long sno) {
/* 170 */     this.sno = sno;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\fundcollect\bs\FreelanceFillYearBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
