/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.medicalexpenseverifymgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.entity.Kcz1;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.entity.Kcz2;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpenseverifymgmt.bs.ApplyExpertQueryDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpenseverifymgmt.bs.ApplyExpertVerifyDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpenseverifymgmt.entity.Kc36;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.entity.Kc24;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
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
/*     */ public class ExpertVerifyBS
/*     */   extends BSSupport
/*     */ {
/*     */   private Long ake010;
/*     */   private Long aaz002;
/*     */   private List<ApplyExpertVerifyDTO> list1;
/*     */   private List<ApplyExpertVerifyDTO> list2;
/*     */   
/*     */   public Long getAaz002() {
/*  35 */     return this.aaz002;
/*     */   }
/*     */   public void setAaz002(Long aaz002) {
/*  38 */     this.aaz002 = aaz002;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<ApplyExpertVerifyDTO> expertApply(ApplyExpertQueryDTO aeqDTO) throws AppException {
/*  47 */     StringBuffer sql = new StringBuffer();
/*  48 */     sql.append("from Kcz1 a,Kc24 b,Kf11 c where a.aaz107=b.aaz107 and a.aaz107=c.aaz107 and a.aaz216=b.aaz216 and b.eke054=c.aae001 and a.eaz002='1' and a.eaz006='1' ");
/*  49 */     if (aeqDTO.getMedOrg() != null) {
/*  50 */       sql.append("and a.aaz107=:aaz107 ");
/*     */     }
/*  52 */     if (!aeqDTO.getStartDate().equals("") && !aeqDTO.getEndDate().equals("")) {
/*  53 */       sql.append("and b.ake010>=:startDate ");
/*     */     }
/*  55 */     if (!aeqDTO.getEndDate().equals("")) {
/*  56 */       sql.append("and b.ake010<=:endDate ");
/*     */     }
/*  58 */     if (!aeqDTO.getEaz0081().equals("")) {
/*  59 */       sql.append("and a.eaz008=:eaz008 ");
/*     */     }
/*  61 */     HBSession sess = HBUtil.getHBSession();
/*  62 */     Query query = sess.createQuery(sql.toString());
/*  63 */     if (aeqDTO.getMedOrg() != null) {
/*  64 */       query.setLong("aaz107", aeqDTO.getMedOrg().longValue());
/*     */     }
/*  66 */     if (!aeqDTO.getStartDate().equals("") && !aeqDTO.getEndDate().equals("")) {
/*  67 */       query.setLong("startDate", DateUtil.strDateToNum1(aeqDTO.getStartDate()).longValue());
/*     */     }
/*  69 */     if (!aeqDTO.getEndDate().equals("")) {
/*  70 */       query.setLong("endDate", DateUtil.strDateToNum1(aeqDTO.getEndDate()).longValue());
/*     */     }
/*  72 */     if (!aeqDTO.getEaz0081().equals("")) {
/*  73 */       query.setString("eaz008", aeqDTO.getEaz0081());
/*     */     }
/*  75 */     List<?> queryList = query.list();
/*  76 */     if (queryList.isEmpty()) {
/*  77 */       throw new AppException("鎶辨瓑!鏈壘鍒扮浉搴旂殑淇℃伅!");
/*     */     }
/*  79 */     List<ApplyExpertVerifyDTO> dtoList = new ArrayList<ApplyExpertVerifyDTO>();
/*  80 */     for (int i = 0; i < queryList.size(); i++) {
/*  81 */       ApplyExpertVerifyDTO aevDTO = new ApplyExpertVerifyDTO();
/*  82 */       CopyIgnoreProperty.copy(((Object[])queryList.get(i))[2], aevDTO);
/*  83 */       CopyIgnoreProperty.copy(((Object[])queryList.get(i))[0], aevDTO);
/*  84 */       CopyIgnoreProperty.copy(((Object[])queryList.get(i))[1], aevDTO);
/*  85 */       dtoList.add(aevDTO);
/*     */     } 
/*  87 */     return dtoList;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(ApplyExpertVerifyDTO aevDTO) throws AppException {
/*  96 */     String jsonstr = aevDTO.getGridData();
/*  97 */     JSONArray jsonArray = JSONArray.fromObject(jsonstr);
/*  98 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 100 */     for (int i = 0; i < jsonArray.size(); i++) {
/* 101 */       JSONObject jObj = jsonArray.getJSONObject(i);
/* 102 */       boolean checked = jObj.getBoolean("check");
/* 103 */       if (checked) {
/* 104 */         Query query = sess.createQuery(" from Kcz1 where ekz003=:ekz003 ");
/* 105 */         List<Kcz1> kcz1List = query.setLong("ekz003", jObj.getLong("ekz003")).list();
/* 106 */         Kcz1 kcz1 = kcz1List.get(0);
/* 107 */         Query query1 = sess.createQuery(" from Kc24 where aaz216=:aaz216 ");
/* 108 */         List<Kc24> kc24List = query1.setLong("aaz216", kcz1.getAaz216().longValue()).list();
/* 109 */         Kc24 kc24 = kc24List.get(0);
/* 110 */         if (aevDTO.getFlag().equals("1")) {
/* 111 */           kcz1.setEaz008("1");
/*     */         } else {
/* 113 */           kcz1.setEaz008("2");
/*     */         } 
/* 115 */         kcz1.setEaz012(jObj.getString("eaz012"));
/* 116 */         kcz1.setEaz009(jObj.getString("eaz009"));
/* 117 */         kcz1.setEaz011(jObj.getString("eaz011"));
/* 118 */         kc24.setAke024(jObj.getString("ake024"));
/* 119 */         if (aevDTO.getFlag().equals("1")) {
/* 120 */           Kcz2 kcz2 = new Kcz2();
/* 121 */           CopyIgnoreProperty.copy(kcz1, kcz2);
/* 122 */           kcz2.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 123 */           kcz2.setAae036(HBUtil.getSysdate());
/* 124 */           sess.save(kcz2);
/*     */         } 
/* 126 */         sess.update(kcz1);
/* 127 */         sess.update(kc24);
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public void saveExpense(ApplyExpertVerifyDTO aevDTO) throws AppException {
/* 133 */     HBSession session = HBUtil.getHBSession(); int i;
/* 134 */     for (i = 0; i < this.list1.size(); i++) {
/*     */       
/* 136 */       Kc36 kc36 = new Kc36();
/* 137 */       ApplyExpertVerifyDTO dto = this.list1.get(i);
/* 138 */       if (dto.getAaz212().longValue() != 0L) {
/* 139 */         Long aaz212 = dto.getAaz212();
/* 140 */         StringBuffer sql = new StringBuffer();
/* 141 */         sql.append("from Kc36 a where a.aaz212 = " + aaz212);
/* 142 */         Query query1 = session.createQuery(sql.toString());
/* 143 */         List<Kc36> query_list = query1.list();
/* 144 */         session.delete(query_list.get(0));
/*     */       } 
/* 146 */       CopyIgnoreProperty.copy(dto, kc36);
/* 147 */       kc36.setAaz212(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ212"))));
/* 148 */       kc36.setAae227(Long.valueOf(DateUtil.sysDateToNum().toString().substring(0, 6)));
/* 149 */       kc36.setAae011(SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/* 150 */       kc36.setAae036(HBUtil.getSysdate());
/* 151 */       kc36.setAke010(this.ake010);
/* 152 */       kc36.setAaz002(this.aaz002);
/* 153 */       session.save(kc36);
/*     */     } 
/* 155 */     for (i = 0; i < this.list2.size(); i++) {
/*     */       
/* 157 */       Kc36 kc36 = new Kc36();
/* 158 */       ApplyExpertVerifyDTO dto = this.list2.get(i);
/* 159 */       if (dto.getAaz212().longValue() != 0L) {
/* 160 */         Long aaz212 = dto.getAaz212();
/* 161 */         StringBuffer sql = new StringBuffer();
/* 162 */         sql.append("from Kc36 a where a.aaz212 = " + aaz212);
/* 163 */         Query query1 = session.createQuery(sql.toString());
/* 164 */         List<Kc36> query_list = query1.list();
/* 165 */         session.delete(query_list.get(0));
/*     */       } 
/* 167 */       CopyIgnoreProperty.copy(dto, kc36);
/* 168 */       kc36.setAaz212(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ212"))));
/* 169 */       kc36.setAae227(Long.valueOf(DateUtil.sysDateToNum().toString().substring(0, 6)));
/* 170 */       kc36.setAae011(SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/* 171 */       kc36.setAae036(HBUtil.getSysdate());
/* 172 */       kc36.setAke010(this.ake010);
/* 173 */       kc36.setAaz002(this.aaz002);
/* 174 */       session.save(kc36);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void saveInfo() {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ApplyExpertVerifyDTO queryItem(Long aaz216) throws AppException {
/* 187 */     StringBuffer sql_yp = new StringBuffer();
/* 188 */     StringBuffer sql_zl = new StringBuffer();
/* 189 */     sql_yp.append("select a.eke057,b.ake001,b.ake002,a.aka067,a.aka068,a.akc226,a.aae019,a.aka069,a.akc228,a.aac001,a.aaz107,a.aaz216,a.aaz217,a.aaz213,a.aaz210,c.akc265,c.akc269,c.aka075,c.aaz212,a.akb020 from Kc22 a,Ka02 b,Kc36 c where a.aaz231 = b.aaz231 and a.ake003 = '1' and a.aaz213 = c.aaz213(+)");
/* 190 */     sql_yp.append(" and a.aaz216 = " + aaz216);
/* 191 */     sql_zl.append("select a.eke057,b.ake001,b.ake002,a.aka067,a.aka068,a.akc226,a.aae019,a.aka069,a.akc228,a.aac001,a.aaz107,a.aaz216,a.aaz217,a.aaz213,a.aaz210,c.akc265,c.akc269,c.aka075,c.aaz212,a.akb020 from Kc22 a,Ka03 b,Kc36 c where a.aaz231 = b.aaz231 and (a.ake003 = '2' or a.ake003 = '3') and a.aaz213 = c.aaz213(+)");
/* 192 */     sql_zl.append(" and a.aaz216 = " + aaz216);
/* 193 */     HBSession sess = HBUtil.getHBSession();
/* 194 */     Query query_yp = sess.createQuery(sql_yp.toString());
/* 195 */     Query query_zl = sess.createQuery(sql_zl.toString());
/* 196 */     List<?> queryList_yp = query_yp.list();
/* 197 */     List<?> queryList_zl = query_zl.list();
/* 198 */     ApplyExpertVerifyDTO mdldto = new ApplyExpertVerifyDTO();
/* 199 */     mdldto.setQueryList_yp(queryList_yp);
/* 200 */     mdldto.setQueryList_zl(queryList_zl);
/* 201 */     if (queryList_yp.isEmpty() && queryList_zl.isEmpty()) {
/* 202 */       throw new AppException("娌℃湁鑽搧璇婄枟璁板綍!");
/*     */     }
/* 204 */     return mdldto;
/*     */   }
/*     */   public Long getAke010() {
/* 207 */     return this.ake010;
/*     */   }
/*     */   public void setAke010(Long ake010) {
/* 210 */     this.ake010 = ake010;
/*     */   }
/*     */   public List<ApplyExpertVerifyDTO> getList1() {
/* 213 */     return this.list1;
/*     */   }
/*     */   public void setList1(List<ApplyExpertVerifyDTO> list1) {
/* 216 */     this.list1 = list1;
/*     */   }
/*     */   public List<ApplyExpertVerifyDTO> getList2() {
/* 219 */     return this.list2;
/*     */   }
/*     */   public void setList2(List<ApplyExpertVerifyDTO> list2) {
/* 222 */     this.list2 = list2;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\medicalexpenseverifymgmt\bs\ExpertVerifyBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
