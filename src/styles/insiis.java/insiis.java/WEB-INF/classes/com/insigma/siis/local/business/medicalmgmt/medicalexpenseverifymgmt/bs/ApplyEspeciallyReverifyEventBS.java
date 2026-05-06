/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.medicalexpenseverifymgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.entity.Kcz1;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpenseverifymgmt.bs.ApplyEspecialVerifyDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpenseverifymgmt.bs.ApplyResultDTO;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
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
/*     */ public class ApplyEspeciallyReverifyEventBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<ApplyResultDTO> reverifyApply(ApplyEspecialVerifyDTO aevDTO) throws AppException {
/*  32 */     StringBuffer sql = new StringBuffer();
/*  33 */     sql.append("from Kcz1 a,Kc24 b,Kf11 c where a.aaz107=b.aaz107 and a.aaz107=c.aaz107 and a.aaz216=b.aaz216 and b.eke054=c.aae001 and a.eaz002='1' ");
/*  34 */     if (aevDTO.getMedOrg() != null) {
/*  35 */       sql.append("and a.aaz107=:aaz107 ");
/*     */     }
/*  37 */     if (!aevDTO.getStartDate().equals("")) {
/*  38 */       sql.append("and b.ake010>:startDate ");
/*     */     }
/*  40 */     if (!aevDTO.getEndDate().equals("")) {
/*  41 */       sql.append("and b.ake010<=:endDate ");
/*     */     }
/*  43 */     if (!aevDTO.getEac001().equals("")) {
/*  44 */       sql.append("and b.eac001=:eac001 ");
/*     */     }
/*  46 */     if (!aevDTO.getEaz005().equals("")) {
/*  47 */       sql.append("and a.eaz005=:eaz005 ");
/*     */     }
/*  49 */     HBSession sess = HBUtil.getHBSession();
/*  50 */     Query query = sess.createQuery(sql.toString());
/*  51 */     if (aevDTO.getMedOrg() != null) {
/*  52 */       query.setLong("aaz107", aevDTO.getMedOrg().longValue());
/*     */     }
/*  54 */     if (!aevDTO.getStartDate().equals("")) {
/*  55 */       query.setLong("startDate", DateUtil.strDateToNum(aevDTO.getStartDate()).longValue());
/*     */     }
/*  57 */     if (!aevDTO.getEndDate().equals("")) {
/*  58 */       query.setLong("endDate", DateUtil.strDateToNum(aevDTO.getEndDate()).longValue());
/*     */     }
/*  60 */     if (!aevDTO.getEac001().equals("")) {
/*  61 */       query.setString("eac001", aevDTO.getEac001());
/*     */     }
/*  63 */     if (!aevDTO.getEaz005().equals("")) {
/*  64 */       query.setString("eaz005", aevDTO.getEaz005());
/*     */     }
/*  66 */     List<?> queryList = query.list();
/*  67 */     if (queryList.isEmpty()) {
/*  68 */       throw new AppException("鎶辨瓑!鏈壘鍒扮浉搴旂殑淇℃伅!");
/*     */     }
/*  70 */     List<ApplyResultDTO> dtoList = new ArrayList<ApplyResultDTO>();
/*  71 */     for (int i = 0; i < queryList.size(); i++) {
/*  72 */       ApplyResultDTO arDTO = new ApplyResultDTO();
/*  73 */       CopyIgnoreProperty.copy(((Object[])queryList.get(i))[2], arDTO);
/*  74 */       CopyIgnoreProperty.copy(((Object[])queryList.get(i))[0], arDTO);
/*  75 */       CopyIgnoreProperty.copy(((Object[])queryList.get(i))[1], arDTO);
/*  76 */       dtoList.add(arDTO);
/*     */     } 
/*  78 */     return dtoList;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long save(ApplyResultDTO arDTO) throws AppException {
/*  87 */     Long aaz107 = null;
/*  88 */     String jsonstr = arDTO.getGridData();
/*  89 */     JSONArray jsonArray = JSONArray.fromObject(jsonstr);
/*     */     
/*  91 */     HBSession sess = HBUtil.getHBSession();
/*  92 */     for (int i = 0; i < jsonArray.size(); i++) {
/*  93 */       JSONObject jObj = jsonArray.getJSONObject(i);
/*  94 */       boolean checked = jObj.getBoolean("check");
/*  95 */       if (checked) {
/*  96 */         arDTO.setEaz005(jObj.getString("eaz005"));
/*  97 */         Query query = sess.createQuery(" from Kcz1 where ekz003=:ekz003 ");
/*  98 */         List<Kcz1> kcz1List = query.setLong("ekz003", jObj.getLong("ekz003")).list();
/*  99 */         Kcz1 kcz1 = kcz1List.get(0);
/* 100 */         if (jObj.getLong("eaz008") == 0L) {
/* 101 */           if (arDTO.getFlag().equals("1")) {
/* 102 */             kcz1.setEaz005("1");
/*     */           } else {
/* 104 */             kcz1.setEaz005("2");
/*     */           } 
/* 106 */           sess.update(kcz1);
/*     */         } 
/*     */       } 
/*     */     } 
/* 110 */     if (arDTO.getAaz107() != null) {
/* 111 */       aaz107 = arDTO.getAaz107();
/*     */     }
/* 113 */     return aaz107;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\medicalexpenseverifymgmt\bs\ApplyEspeciallyReverifyEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
