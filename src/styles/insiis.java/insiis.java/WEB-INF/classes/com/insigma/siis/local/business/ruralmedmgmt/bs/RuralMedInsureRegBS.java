/*     */ package WEB.com.insigma.siis.local.business.ruralmedmgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.ruralmedmgmt.bs.RuralMedInsureDTO;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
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
/*     */ public class RuralMedInsureRegBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<RuralMedInsureDTO> getBasicInfo(String eaz076, String eaz077, Long aae001) throws AppException {
/*  29 */     HBSession sess = HBUtil.getHBSession();
/*  30 */     CommonQueryBS query = new CommonQueryBS();
/*  31 */     query.setConnection(sess.connection());
/*  32 */     String sql = "select eaz089,aae135,eaz088,aac003,aac004,aac005,aac006,aac017,eaz079,aaa156,eac093,eac094,eac048,eac095,eac096,eac097,eac098 from Ac06 b where b.eaz076='" + 
/*     */       
/*  34 */       eaz076 + "' and b.eaz077='" + eaz077 + "' and b.aae001=" + aae001 + " and eac100='0' and b.eaz088 in (select x.eaz088 from " + 
/*  35 */       "(select a.eaz088 from Ac06 a where a.aae001=" + aae001 + " and a.eaz076='" + eaz076 + "' and a.eaz077='" + eaz077 + 
/*  36 */       "' and eac100='0' group by a.eaz088 order by a.eaz088) x where rownum<=100) order by b.eaz088 asc, b.aaa156 asc, b.eaz089 asc";
/*  37 */     query.setQuerySQL(sql);
/*  38 */     Vector<?> vector = query.query();
/*  39 */     Iterator<?> iterator = vector.iterator();
/*  40 */     List<RuralMedInsureDTO> list = new ArrayList<RuralMedInsureDTO>();
/*  41 */     if (iterator.hasNext()) {
/*  42 */       while (iterator.hasNext()) {
/*  43 */         RuralMedInsureDTO dto = new RuralMedInsureDTO();
/*  44 */         HashMap tmp = (HashMap)iterator.next();
/*  45 */         if (tmp.get("eaz089") != null) {
/*  46 */           dto.setEaz089(Long.valueOf(tmp.get("eaz089").toString()));
/*     */         }
/*  48 */         dto.setAae001(aae001);
/*  49 */         if (tmp.get("aae135") != null) {
/*  50 */           dto.setAae135(tmp.get("aae135").toString());
/*     */         }
/*  52 */         if (tmp.get("eaz088") != null) {
/*  53 */           dto.setEaz088(tmp.get("eaz088").toString());
/*     */         }
/*  55 */         if (tmp.get("aac003") != null) {
/*  56 */           dto.setAac003(tmp.get("aac003").toString());
/*     */         }
/*  58 */         if (tmp.get("aac004") != null) {
/*  59 */           dto.setAac004(tmp.get("aac004").toString());
/*     */         }
/*  61 */         if (tmp.get("aac005") != null) {
/*  62 */           dto.setAac005(tmp.get("aac005").toString());
/*     */         }
/*  64 */         if (tmp.get("aac006") != null) {
/*  65 */           dto.setAac006(Long.valueOf(tmp.get("aac006").toString()));
/*     */         }
/*  67 */         if (tmp.get("aac017") != null) {
/*  68 */           dto.setAac017(tmp.get("aac017").toString());
/*     */         }
/*  70 */         if (tmp.get("eaz079") != null) {
/*  71 */           dto.setEaz079(tmp.get("eaz079").toString());
/*     */         }
/*  73 */         if (tmp.get("aaa156") != null) {
/*  74 */           dto.setAaa156(tmp.get("aaa156").toString());
/*     */         }
/*  76 */         if (tmp.get("eac093") != null) {
/*  77 */           dto.setEac093(tmp.get("eac093").toString());
/*     */         }
/*  79 */         if (tmp.get("eac094") != null) {
/*  80 */           dto.setEac094(tmp.get("eac094").toString());
/*     */         }
/*  82 */         if (tmp.get("eac048") != null) {
/*  83 */           dto.setEac048(tmp.get("eac048").toString());
/*     */         }
/*  85 */         if (tmp.get("eac095") != null) {
/*  86 */           dto.setEac095(tmp.get("eac095").toString());
/*     */         }
/*  88 */         if (tmp.get("eac096") != null) {
/*  89 */           dto.setEac096(tmp.get("eac096").toString());
/*     */         }
/*  91 */         if (tmp.get("eac097") != null) {
/*  92 */           dto.setEac097(tmp.get("eac097").toString());
/*     */         }
/*  94 */         if (tmp.get("eac098") != null) {
/*  95 */           dto.setEac098(tmp.get("eac098").toString());
/*     */         }
/*  97 */         list.add(dto);
/*     */       } 
/*     */     }
/* 100 */     return list;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\ruralmedmgmt\bs\RuralMedInsureRegBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
