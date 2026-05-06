/*     */ package WEB.com.insigma.siis.local.business.ruralmedmgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.ruralmedmgmt.bs.BasicInfoDTO;
/*     */ import com.insigma.siis.local.business.ruralmedmgmt.bs.RuralMedInsureDTO;
/*     */ import com.insigma.siis.local.business.ruralmedmgmt.entity.Ac06;
/*     */ import com.insigma.siis.local.business.ruralmedmgmt.entity.Ac47;
/*     */ import java.util.ArrayList;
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
/*     */ public class RuralMedQueryBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<BasicInfoDTO> queryBasicInfo(String aac003, String aae135) throws AppException {
/*  31 */     HBSession sess = HBUtil.getHBSession();
/*  32 */     StringBuffer buf = new StringBuffer();
/*  33 */     buf.append("from Ac01 a where ");
/*  34 */     if (aae135 != null && !aae135.equals("")) {
/*  35 */       buf.append("a.aae135=:aae135");
/*     */     }
/*  37 */     else if (aac003 != null && !aac003.equals("")) {
/*  38 */       buf.append("a.aac003=:aac003");
/*     */     } 
/*     */     
/*  41 */     Query query = sess.createQuery(buf.toString());
/*     */     
/*  43 */     if (aae135 != null && !aae135.equals("")) {
/*  44 */       query.setString("aae135", aae135);
/*     */     }
/*  46 */     else if (aac003 != null && !aac003.equals("")) {
/*  47 */       query.setString("aac003", aac003);
/*     */     } 
/*  49 */     List<Ac01> listAc01 = query.list();
/*  50 */     if (listAc01.size() <= 0) {
/*  51 */       throw new AppException("鏈壘鍒拌浜哄憳淇℃伅");
/*     */     }
/*  53 */     List<BasicInfoDTO> list = new ArrayList<BasicInfoDTO>();
/*  54 */     for (Ac01 i : listAc01) {
/*  55 */       BasicInfoDTO dto = new BasicInfoDTO();
/*  56 */       BeanUtil.propertyCopy(i, dto);
/*  57 */       list.add(dto);
/*     */     } 
/*  59 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<RuralMedInsureDTO> getPoliceData(String aae135) throws AppException {
/*  70 */     HBSession sess = HBUtil.getHBSession();
/*  71 */     Query query = sess.createQuery("from Ac06 a where a.aae135=:aae135 order by aae001 desc");
/*  72 */     query.setString("aae135", aae135);
/*  73 */     List<Ac06> listAc06 = query.list();
/*  74 */     if (listAc06.size() <= 0) {
/*  75 */       return null;
/*     */     }
/*     */     
/*  78 */     List<RuralMedInsureDTO> list = new ArrayList<RuralMedInsureDTO>();
/*  79 */     for (Ac06 i : listAc06) {
/*  80 */       RuralMedInsureDTO dto = new RuralMedInsureDTO();
/*  81 */       BeanUtil.propertyCopy(i, dto);
/*  82 */       Query queryTown = sess.createQuery("select a.aaa105 from Aa10 a where a.aaa100='EAZ076' and a.aaa102=:aaa102");
/*  83 */       queryTown.setString("aaa102", i.getEaz076());
/*  84 */       List<String> listTown = queryTown.list();
/*  85 */       if (listTown.size() > 0) {
/*  86 */         dto.setEab009(listTown.get(0));
/*     */       }
/*  88 */       list.add(dto);
/*     */     } 
/*  90 */     return list;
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
/*     */   public List<RuralMedInsureDTO> getRuralMedInsInfo(Long aac001) throws AppException {
/* 102 */     HBSession sess = HBUtil.getHBSession();
/* 103 */     Query query = sess.createQuery("from Ac47 a where a.aac001=:aac001 order by aae001 desc");
/* 104 */     query.setLong("aac001", aac001.longValue());
/* 105 */     List<Ac47> listAc47 = query.list();
/* 106 */     if (listAc47.size() <= 0) {
/* 107 */       return null;
/*     */     }
/*     */     
/* 110 */     List<RuralMedInsureDTO> list = new ArrayList<RuralMedInsureDTO>();
/* 111 */     for (Ac47 i : listAc47) {
/* 112 */       RuralMedInsureDTO dto = new RuralMedInsureDTO();
/* 113 */       BeanUtil.propertyCopy(i, dto);
/* 114 */       list.add(dto);
/*     */     } 
/* 116 */     return list;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\ruralmedmgmt\bs\RuralMedQueryBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
