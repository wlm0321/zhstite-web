/*     */ package WEB.com.insigma.siis.local.business.fundcollect.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.comm.CodeManager;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ArchiveQueryDTO;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.Ac43DTO;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac13;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac14;
/*     */ import com.insigma.siis.local.module.fundcollection.fundback.FundBackDTO;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.KeyAndValueDTO;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.LinkedList;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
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
/*     */ public class FundBackBS
/*     */   extends BSSupport
/*     */ {
/*     */   public String getInsState(Long aac001) throws AppException {
/*  40 */     HBSession sess = HBUtil.getHBSession();
/*  41 */     Query queryInsState = sess.createQuery("select a.aac008 from Ac02 a where a.aac001=:aac001");
/*  42 */     queryInsState.setLong("aac001", aac001.longValue());
/*  43 */     List<String> list = queryInsState.list();
/*  44 */     if (list.size() <= 0) {
/*  45 */       throw new AppException("鏈壘鍒拌浜哄憳鐨勫弬淇濅俊鎭?);
/*     */     }
/*  47 */     for (String i : list) {
/*  48 */       if (i.equals("1")) {
/*  49 */         return "1";
/*     */       }
/*     */     } 
/*  52 */     return "0";
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<KeyAndValueDTO<Long, String>> getPersonnelInsuranceCompany(long aac001) throws AppException {
/*  63 */     HBSession session = HBUtil.getHBSession();
/*  64 */     CommonQueryBS query = new CommonQueryBS();
/*  65 */     query.setConnection(session.connection());
/*  66 */     String sql = "select distinct a.aaz001,a.aab001 from Ab01 a,Ac20 b where a.aaz001 = b.aaz001 and b.aac001=" + 
/*  67 */       aac001 + " and b.aac031='1'";
/*  68 */     query.setQuerySQL(sql);
/*  69 */     Vector<?> vector = query.query();
/*  70 */     Iterator<?> iterator = vector.iterator();
/*  71 */     List<KeyAndValueDTO<Long, String>> companylst = new LinkedList<KeyAndValueDTO<Long, String>>();
/*  72 */     if (iterator.hasNext()) {
/*  73 */       while (iterator.hasNext()) {
/*  74 */         KeyAndValueDTO<Long, String> companydto = new KeyAndValueDTO();
/*  75 */         HashMap tmp = (HashMap)iterator.next();
/*  76 */         companydto.setKey(Long.valueOf(tmp.get("aaz001").toString()));
/*  77 */         companydto.setValue(tmp.get("aab001").toString());
/*  78 */         companylst.add(companydto);
/*     */       } 
/*     */     } else {
/*  81 */       throw new AppException("鏃犳甯哥即璐瑰鎵樺崟浣嶇殑淇℃伅锛?);
/*     */     } 
/*  83 */     return companylst;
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
/*     */   public List<KeyAndValueDTO> getAae140KeyAndValue(Long aaz001, Long aac001) throws AppException {
/*  98 */     HBSession sess = HBUtil.getHBSession();
/*  99 */     CommonQueryBS query = new CommonQueryBS();
/* 100 */     query.setConnection(sess.connection());
/* 101 */     String sql = "select distinct(a.aae140) from Ac20 a where a.aaz001=" + aaz001 + " and a.aac001=" + aac001 + " order by a.aae140 asc";
/* 102 */     query.setQuerySQL(sql);
/* 103 */     Vector<?> vector = query.query();
/* 104 */     Iterator<?> iterator = vector.iterator();
/* 105 */     List<KeyAndValueDTO> keyLst = new ArrayList<KeyAndValueDTO>();
/* 106 */     if (iterator != null)
/*     */     {
/* 108 */       while (iterator.hasNext()) {
/*     */         
/* 110 */         HashMap tmp = (HashMap)iterator.next();
/* 111 */         String aae140 = tmp.get("aae140").toString();
/* 112 */         KeyAndValueDTO dto = new KeyAndValueDTO();
/* 113 */         dto.setKey(aae140);
/* 114 */         dto.setValue(CodeManager.getValueByCode("AAE140", aae140));
/* 115 */         keyLst.add(dto);
/*     */       } 
/*     */     }
/* 118 */     return keyLst;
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
/*     */   public ArchiveQueryDTO getAc43Info(Long aac001, Long aae041, Long aae042, String ezd001, Long aaz001, String aae140) throws AppException {
/* 132 */     HBSession sess = HBUtil.getHBSession();
/* 133 */     ArchiveQueryDTO archiveQueryDTO = new ArchiveQueryDTO();
/* 134 */     String sql = "select a.aaz223,a.eaz058,a.eaz035,a.aaa027,a.aae002, a.aae003, a.aaa115, a.aab033, a.aac001, a.aaz001, a.aae140, a.eac002, a.eac003, a.aic020, a.aae020, a.aae021, a.aae022, a.aae023, a.aae024, a.aae025, a.aae026, a.aae027, a.aae028, a.aae029,  a.aae058,a.eac066, a.aac013, a.aaz157, a.aaz159, a.aaz289, a.aae017, a.ezd001, a.aae300, a.aaz308, a.aae078, a.aae079 from Ac43 a where a.eac002='0' and a.aae017='0' and a.aae003 between " + 
/*     */ 
/*     */       
/* 137 */       aae041 + " and " + aae042;
/* 138 */     if (aac001.longValue() != 0L && aac001 != null)
/*     */     {
/* 140 */       sql = String.valueOf(sql) + " and a.aac001=" + aac001;
/*     */     }
/* 142 */     if (!"".equalsIgnoreCase(ezd001) && ezd001 != null)
/*     */     {
/* 144 */       sql = String.valueOf(sql) + " and a.ezd001='" + ezd001 + "'";
/*     */     }
/* 146 */     if (aaz001.longValue() != 0L && aaz001 != null)
/*     */     {
/* 148 */       sql = String.valueOf(sql) + " and a.aaz001=" + aaz001;
/*     */     }
/* 150 */     if (!"".equalsIgnoreCase(aae140) && aae140 != null) {
/*     */       
/* 152 */       sql = String.valueOf(sql) + " and a.aae140='" + aae140 + "'";
/*     */     } else {
/*     */       
/* 155 */       sql = String.valueOf(sql) + " and a.aae140 in('10','11','20','21')";
/* 156 */     }  sql = String.valueOf(sql) + " order by a.aae002 desc,a.aae003 desc";
/* 157 */     CommonQueryBS query = new CommonQueryBS();
/* 158 */     query.setConnection(sess.connection());
/* 159 */     query.setQuerySQL(sql);
/* 160 */     Vector<?> vector = query.query();
/* 161 */     Iterator<?> iterator = vector.iterator();
/* 162 */     List<Ac43DTO> ac43Lst = new ArrayList<Ac43DTO>();
/* 163 */     while (iterator.hasNext()) {
/*     */       
/* 165 */       HashMap tmp = (HashMap)iterator.next();
/* 166 */       Ac43DTO ac43dto = new Ac43DTO();
/* 167 */       CopyIgnoreProperty.copyHashMap(tmp, ac43dto);
/* 168 */       if (tmp.get("aae003") != null && !tmp.get("aae003").equals("0") && !tmp.get("aae003").equals("")) {
/* 169 */         ac43dto.setYear(ac43dto.getAae003().toString().substring(0, 4));
/*     */       }
/* 171 */       ac43Lst.add(ac43dto);
/*     */     } 
/* 173 */     archiveQueryDTO.setAc43Lst(ac43Lst);
/* 174 */     return archiveQueryDTO;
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
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(FundBackDTO dto) throws AppException {
/* 228 */     HBSession sess = HBUtil.getHBSession();
/* 229 */     if (dto.getAc43Data() != null && dto.getAc43Data() != "") {
/* 230 */       Ac13 ac13 = new Ac13();
/* 231 */       CopyEventBeanExtends.copy(dto, ac13);
/* 232 */       sess.save(ac13);
/* 233 */       JSONArray jList = JSONArray.fromObject(dto.getAc43Data());
/* 234 */       for (int i = 0; i < jList.size(); i++) {
/*     */         
/* 236 */         JSONObject jObj = jList.getJSONObject(i);
/* 237 */         boolean checked = jObj.getBoolean("check");
/* 238 */         if (checked) {
/*     */           
/* 240 */           Ac14 ac14 = new Ac14();
/* 241 */           ac14.setAaz223(Long.valueOf(jObj.getLong("aaz223")));
/* 242 */           ac14.setAaz308(ac13.getAaz308());
/* 243 */           ac14.setEaz039(Long.valueOf(HBUtil.getSequence("SQ_EAZ039")));
/* 244 */           sess.save(ac14);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\fundcollect\bs\FundBackBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
