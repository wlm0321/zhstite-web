/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.medicalexpenseverifymgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.entity.Kcz1;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpenseverifymgmt.bs.ApplyEspecialDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpenseverifymgmt.bs.ApplyEspecialItemDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpenseverifymgmt.bs.ApplyQueryDTO;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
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
/*     */ public class ApplyEspeciallyVerifyEventBS
/*     */   extends BSSupport
/*     */ {
/*     */   private ApplyEspecialDTO aeDTO;
/*     */   private List<ApplyEspecialDTO> saveList;
/*     */   
/*     */   public ApplyEspecialItemDTO queryInfo(ApplyQueryDTO aqDTO) throws AppException {
/*  32 */     StringBuffer sql = new StringBuffer();
/*  33 */     sql.append("from Kcz1 a,Kc24 b,Kf11 c where a.aaz107=b.aaz107 and a.aaz107=c.aaz107 and a.aaz216=b.aaz216 and b.eke054=c.aae001 and a.eaz008='0' ");
/*  34 */     sql.append(" and a.eaz006= " + aqDTO.getEaz006());
/*  35 */     if (aqDTO.getMedOrg() != null) {
/*  36 */       sql.append("and a.aaz107=:aaz107 ");
/*     */     }
/*  38 */     if (!aqDTO.getStartDate().equals("")) {
/*  39 */       sql.append("and b.ake010>=:startDate ");
/*     */     }
/*  41 */     if (!aqDTO.getEndDate().equals("")) {
/*  42 */       sql.append("and b.ake010<=:endDate ");
/*     */     }
/*  44 */     if (!aqDTO.getEac001().equals("")) {
/*  45 */       sql.append("and b.eac001=:eac001 ");
/*     */     }
/*  47 */     if (!aqDTO.getEaz002().equals("")) {
/*  48 */       sql.append("and a.eaz002=:eaz002 ");
/*     */     }
/*  50 */     HBSession sess = HBUtil.getHBSession();
/*  51 */     Query query = sess.createQuery(sql.toString());
/*  52 */     if (aqDTO.getMedOrg() != null) {
/*  53 */       query.setLong("aaz107", aqDTO.getMedOrg().longValue());
/*     */     }
/*  55 */     if (!aqDTO.getStartDate().equals("")) {
/*  56 */       query.setLong("startDate", DateUtil.strDateToNum1(aqDTO.getStartDate()).longValue());
/*     */     }
/*  58 */     if (!aqDTO.getEndDate().equals("")) {
/*  59 */       query.setLong("endDate", DateUtil.strDateToNum1(aqDTO.getEndDate()).longValue());
/*     */     }
/*  61 */     if (!aqDTO.getEac001().equals("")) {
/*  62 */       query.setString("eac001", aqDTO.getEac001());
/*     */     }
/*  64 */     if (!aqDTO.getEaz002().equals("")) {
/*  65 */       query.setString("eaz002", aqDTO.getEaz002());
/*     */     }
/*     */     
/*  68 */     List<?> queryList = query.list();
/*  69 */     if (queryList.isEmpty()) {
/*  70 */       throw new AppException("鎶辨瓑!鏈壘鍒扮浉搴旂殑淇℃伅!");
/*     */     }
/*  72 */     ApplyEspecialItemDTO aeiDTO = new ApplyEspecialItemDTO();
/*  73 */     aeiDTO.setQueryList(queryList);
/*  74 */     return aeiDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ApplyEspecialItemDTO queryItem(Long aaz216) throws AppException {
/*  82 */     StringBuffer sql_yp = new StringBuffer();
/*  83 */     StringBuffer sql_zl = new StringBuffer();
/*  84 */     sql_yp.append("select a.eke057,b.ake001,b.ake002,a.aka067,a.aka068,a.akc226,a.aae019,a.aka069,a.akc228,a.aac001,a.aaz107,a.aaz216,a.aaz217,a.aaz213,a.aaz210,b.aka061,a.ake005,a.ake006,a.ake007 from Kc22 a,Ka02 b where a.aaz231 = b.aaz231 and a.ake003 = '1'");
/*  85 */     sql_yp.append(" and a.aaz216 = " + aaz216);
/*  86 */     sql_zl.append("select a.eke057,b.ake001,b.ake002,a.aka067,a.aka068,a.akc226,a.aae019,a.aka069,a.akc228,a.aac001,a.aaz107,a.aaz216,a.aaz217,a.aaz213,a.aaz210,b.aka061,a.ake005,a.ake006,a.ake007 from Kc22 a,Ka03 b where a.aaz231 = b.aaz231 and (a.ake003 = '2' or a.ake003 = '3')");
/*  87 */     sql_zl.append(" and a.aaz216 = " + aaz216);
/*  88 */     HBSession sess = HBUtil.getHBSession();
/*  89 */     Query query_yp = sess.createQuery(sql_yp.toString());
/*  90 */     Query query_zl = sess.createQuery(sql_zl.toString());
/*  91 */     List<?> queryList_yp = query_yp.list();
/*  92 */     List<?> queryList_zl = query_zl.list();
/*  93 */     ApplyEspecialItemDTO mdldto = new ApplyEspecialItemDTO();
/*  94 */     mdldto.setQueryList_yp(queryList_yp);
/*  95 */     mdldto.setQueryList_zl(queryList_zl);
/*  96 */     return mdldto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<ApplyEspecialDTO> getSaveList() {
/* 107 */     return this.saveList;
/*     */   }
/*     */   public void setSaveList(List<ApplyEspecialDTO> saveList) {
/* 110 */     this.saveList = saveList;
/*     */   }
/*     */   
/*     */   public Long save(ApplyEspecialDTO aeDTO) throws AppException {
/* 114 */     Long aaz107 = new Long(-1L);
/* 115 */     String jsonstr = aeDTO.getGrid5Data();
/* 116 */     JSONArray jsonArray = JSONArray.fromObject(jsonstr);
/*     */     
/* 118 */     HBSession sess = HBUtil.getHBSession();
/* 119 */     for (int i = 0; i < jsonArray.size(); i++) {
/* 120 */       JSONObject jObj = jsonArray.getJSONObject(i);
/* 121 */       boolean checked = jObj.getBoolean("check");
/* 122 */       if (checked) {
/* 123 */         aeDTO.setEaz002(jObj.getString("eaz002"));
/* 124 */         Query query = sess.createQuery(" from Kcz1 where ekz003=:ekz003 ");
/* 125 */         List<Kcz1> kcz1List = query.setLong("ekz003", jObj.getLong("ekz003")).list();
/* 126 */         Kcz1 kcz1 = kcz1List.get(0);
/*     */ 
/*     */ 
/*     */         
/* 130 */         if (aeDTO.getFlag().equals("1")) {
/* 131 */           kcz1.setEaz002("1");
/*     */         } else {
/* 133 */           kcz1.setEaz002("2");
/*     */         } 
/* 135 */         kcz1.setEaz003(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 136 */         kcz1.setEaz004(HBUtil.getSysdate());
/* 137 */         kcz1.setEaz012(jObj.getString("eaz012"));
/* 138 */         kcz1.setEaz006(jObj.getString("eaz006"));
/*     */         
/* 140 */         sess.update(kcz1);
/*     */       } 
/*     */     } 
/*     */     
/* 144 */     if (aeDTO.getFlag().equals("1")) {
/* 145 */       if (aeDTO.getAaz107() != null) {
/* 146 */         aaz107 = aeDTO.getAaz107();
/*     */       } else {
/* 148 */         aaz107 = null;
/*     */       } 
/*     */     }
/* 151 */     return aaz107;
/*     */   }
/*     */   public ApplyEspecialDTO getAeDTO() {
/* 154 */     return this.aeDTO;
/*     */   }
/*     */   public void setAeDTO(ApplyEspecialDTO aeDTO) {
/* 157 */     this.aeDTO = aeDTO;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\medicalexpenseverifymgmt\bs\ApplyEspeciallyVerifyEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
