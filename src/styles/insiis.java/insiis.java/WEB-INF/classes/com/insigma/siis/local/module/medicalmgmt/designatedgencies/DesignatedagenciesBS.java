/*     */ package WEB.com.insigma.siis.local.module.medicalmgmt.designatedgencies;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.entity.Kb01;
/*     */ import com.insigma.siis.local.module.medicalmgmt.designatedgencies.DesignatedagenciesDTO;
/*     */ import com.insigma.siis.local.module.medicalmgmt.designatedgencies.DesignatedagenciesinfoDTO;
/*     */ import java.util.List;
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
/*     */ public class DesignatedagenciesBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<DesignatedagenciesinfoDTO> checkmedcainfo(List<DesignatedagenciesinfoDTO> items) throws AppException {
/*  27 */     HBSession sess = HBUtil.getHBSession();
/*  28 */     for (DesignatedagenciesinfoDTO dto : items) {
/*  29 */       StringBuffer error = new StringBuffer();
/*     */       
/*  31 */       if (dto.getAaz107() == null || dto.getAaz107().equals("")) {
/*  32 */         error.append("鍖荤枟鏈烘瀯缂栫爜涓嶈兘涓虹┖");
/*  33 */         dto.setError(error.toString());
/*  34 */         dto.setFlag("0"); continue;
/*  35 */       }  if ((dto.getAkb029() == null || dto.getAkb029().equals("")) && (dto.getAkb030() == null || 
/*  36 */         dto.getAkb030().equals("")) && (dto.getAkb031() == null || dto.getAkb031().equals("")) && (
/*  37 */         dto.getEkf004() == null || dto.getEkf004().equals(""))) {
/*  38 */         error.append("鎺掑垪搴忓彿銆佺被鍙枫€佺鐞嗗憳銆佸熬鍙蜂笉鑳藉叏涓虹┖");
/*  39 */         dto.setError(error.toString());
/*  40 */         dto.setFlag("0"); continue;
/*  41 */       }  if (dto.getAkb029() != null && !dto.getAkb029().equals("")) {
/*  42 */         if (dto.getAkb029().length() > 6) {
/*  43 */           error.append("鎺掑垪搴忓彿闀垮害涓嶈兘瓒呰繃6");
/*  44 */           dto.setError(error.toString());
/*  45 */           dto.setFlag("0");
/*     */         }  continue;
/*  47 */       }  if (dto.getAkb030() != null && !dto.getAkb030().equals("")) {
/*  48 */         if (dto.getAkb030().length() > 10) {
/*  49 */           error.append("绫诲彿闀垮害涓嶈兘瓒呰繃10");
/*  50 */           dto.setError(error.toString());
/*  51 */           dto.setFlag("0");
/*     */         }  continue;
/*  53 */       }  if (dto.getAkb031() != null && !dto.getAkb031().equals("")) {
/*  54 */         if (dto.getAkb031().length() > 10) {
/*  55 */           error.append("灏惧彿闀垮害涓嶈兘瓒呰繃10");
/*  56 */           dto.setError(error.toString());
/*  57 */           dto.setFlag("0");
/*     */         }  continue;
/*  59 */       }  if (dto.getEkf004() != null && !dto.getEkf004().equals("")) {
/*  60 */         if (dto.getEkf004().length() > 3) {
/*  61 */           error.append("绠＄悊鍛橀暱搴︿笉鑳借秴杩?");
/*  62 */           dto.setError(error.toString());
/*  63 */           dto.setFlag("0");
/*     */         }  continue;
/*     */       } 
/*  66 */       Kb01 kb01 = (Kb01)sess.createQuery("from Kb01 a where aaz107=" + dto.getAaz107()).uniqueResult();
/*     */       
/*  68 */       if (kb01 == null) {
/*  69 */         error.append("鍖荤枟鏈烘瀯缂栫爜涓嶅瓨鍦?);
/*  70 */         dto.setError(error.toString());
/*  71 */         dto.setFlag("0");
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/*  77 */     return items;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save(DesignatedagenciesDTO info) throws AppException {
/*  83 */     HBSession sess = HBUtil.getHBSession();
/*  84 */     for (DesignatedagenciesinfoDTO dto : info.getItems()) {
/*     */       
/*  86 */       Kb01 kb01 = (Kb01)sess.createQuery("from Kb01 a where aaz107=" + dto.getAaz107()).uniqueResult();
/*     */       
/*  88 */       if (kb01 != null) {
/*  89 */         if (!dto.getAkb029().equals("")) {
/*  90 */           kb01.setAkb029(Long.valueOf(Long.parseLong(dto.getAkb029())));
/*     */         }
/*  92 */         kb01.setAkb030(dto.getAkb030());
/*  93 */         kb01.setAkb031(dto.getAkb031());
/*  94 */         kb01.setEkf004(dto.getEkf004());
/*  95 */         sess.update(kb01);
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 102 */     return null;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\designatedgencies\DesignatedagenciesBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
