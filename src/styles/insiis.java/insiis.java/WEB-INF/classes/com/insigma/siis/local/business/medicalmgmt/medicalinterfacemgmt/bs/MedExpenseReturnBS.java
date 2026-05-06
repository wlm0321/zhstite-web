/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.medicalinterfacemgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.cardmgmt.entity.Ac90;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalinterfacemgmt.bs.MedExpenseReturnDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.entity.Kc25;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.entity.Kci2;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.Connection;
/*     */ import java.sql.Date;
/*     */ import java.sql.SQLException;
/*     */ import java.util.Date;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class MedExpenseReturnBS
/*     */   extends BSSupport
/*     */ {
/*     */   public void expReturn(MedExpenseReturnDTO merDTO) throws AppException {
/*  37 */     JSONArray jList = JSONArray.fromObject(merDTO.getGrid1Data());
/*  38 */     HBSession session = HBUtil.getHBSession();
/*  39 */     for (int i = 0; i < jList.size(); i++) {
/*  40 */       JSONObject jObj = jList.getJSONObject(i);
/*  41 */       boolean checked = jObj.getBoolean("check");
/*  42 */       List<Kc25> list = session.createQuery("from Kc25 where aaz216=" + jObj.getLong("aaz216")).list();
/*  43 */       if (checked) {
/*  44 */         if (list.size() > 0) {
/*  45 */           Kc25 kc25 = list.get(0);
/*  46 */           if (kc25.getEke138() != null && kc25.getEke138().equals("1")) {
/*  47 */             throw new AppException("绉诲姩鏀粯鐨勯€€璐瑰繀椤婚€氳繃鐪佺Щ鍔ㄦ敮浠樺钩鍙颁氦鏄擄紝涓嶅厑璁镐腑蹇冮€€璐?");
/*     */           }
/*     */         } 
/*  50 */         if (jObj.getString("aka078").equals("1") || jObj.getString("aka078").equals("3")) {
/*     */           
/*  52 */           Connection conn = HBUtil.getHBSession().connection();
/*     */           
/*     */           try {
/*  55 */             CallableStatement proc = conn.prepareCall("{call Sim_Medpublic.P_SettlementCancel(?,?,?,?,?,?,?) }");
/*     */             
/*  57 */             Long aaz216_tf = Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ216")));
/*  58 */             proc.setLong(1, jObj.getLong("aaz216"));
/*  59 */             proc.setString(2, jObj.getString("aae283"));
/*  60 */             proc.setString(3, 
/*  61 */                 SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  62 */             proc.setLong(4, aaz216_tf.longValue());
/*  63 */             proc.setDate(5, new Date((new Date()).getTime()));
/*  64 */             proc.registerOutParameter(6, 4);
/*  65 */             proc.registerOutParameter(7, 12);
/*  66 */             proc.execute();
/*  67 */             Integer retcode = Integer.valueOf(proc.getInt(6));
/*  68 */             if (retcode.intValue() < 0) {
/*  69 */               throw new AppException(proc.getString(7));
/*     */             }
/*  71 */           } catch (SQLException e) {
/*  72 */             throw new AppException(e.toString());
/*     */           } 
/*     */         } else {
/*     */           
/*  76 */           Connection conn = HBUtil.getHBSession().connection();
/*     */           
/*     */           try {
/*  79 */             CallableStatement proc = conn.prepareCall("{call SIM_USERPACK.OraTransmit(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?) }");
/*  80 */             proc.setInt(1, 37);
/*  81 */             proc.setString(2, jObj.getString("akf003"));
/*  82 */             proc.setString(3, jObj.getString("aaz107"));
/*  83 */             proc.setString(4, (String)null);
/*     */             
/*  85 */             List<Ac90> ac90List = session.createQuery("from Ac90 where eac054='2' and aac001=" + jObj.getLong("aac001")).list();
/*  86 */             Ac90 ac90 = ac90List.get(0);
/*  87 */             proc.setString(5, "1~" + ac90.getId().getEac051() + "~~~" + jObj.getLong("aaz216") + "~" + jObj.getString("akc190") + "~" + 
/*  88 */                 SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  89 */             proc.setString(6, "");
/*  90 */             proc.setString(7, "");
/*  91 */             proc.setString(8, "");
/*  92 */             proc.setString(9, "");
/*  93 */             proc.setString(10, "");
/*  94 */             proc.setString(11, "");
/*  95 */             proc.setString(12, "");
/*  96 */             proc.setString(13, "");
/*  97 */             proc.registerOutParameter(14, 12);
/*  98 */             proc.registerOutParameter(15, 12);
/*  99 */             proc.registerOutParameter(16, 12);
/* 100 */             proc.registerOutParameter(17, 12);
/* 101 */             proc.registerOutParameter(18, 12);
/* 102 */             proc.registerOutParameter(19, 12);
/* 103 */             proc.registerOutParameter(20, 12);
/* 104 */             proc.registerOutParameter(21, 12);
/* 105 */             proc.registerOutParameter(21, 12);
/* 106 */             proc.registerOutParameter(22, 12);
/* 107 */             proc.registerOutParameter(23, 12);
/* 108 */             proc.registerOutParameter(24, 12);
/* 109 */             proc.execute();
/* 110 */             Integer retcode = Integer.valueOf(proc.getInt(24));
/* 111 */             if (retcode.intValue() < 0) {
/* 112 */               throw new AppException(proc.getString(14));
/*     */             }
/* 114 */           } catch (SQLException e) {
/* 115 */             throw new AppException(e.toString());
/*     */           } 
/*     */         } 
/*     */         
/* 119 */         HBSession sess = HBUtil.getHBSession();
/*     */         
/* 121 */         String s = "   from Kc25 a where aka077='1' and aaz285 =" + jObj.getLong("aaz216");
/*     */         
/* 123 */         List<Kc25> kc25List = sess.createQuery(s).list();
/* 124 */         if (kc25List.isEmpty()) {
/* 125 */           throw new AppException("閫€璐瑰紓甯?);
/*     */         }
/* 127 */         List<Kc25> kc25old = sess.createQuery("from Kc25 where aaz216=" + jObj.getLong("aaz216")).list();
/* 128 */         if (kc25old.isEmpty()) {
/* 129 */           throw new AppException("閫€璐瑰紓甯竜ld");
/*     */         }
/* 131 */         for (int j = 0; j < kc25List.size(); j++) {
/* 132 */           BusinessEventDTO eventDto = new BusinessEventDTO();
/* 133 */           Long aaz308 = null;
/* 134 */           eventDto.setAaz002(merDTO.getAaz002());
/* 135 */           eventDto.setAaz309("KC25");
/*     */           try {
/* 137 */             aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 138 */           } catch (Exception e) {
/* 139 */             throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */           } 
/* 141 */           Kc25 kc25 = kc25List.get(j);
/* 142 */           Kc25 kc25new = new Kc25();
/* 143 */           sess.delete(kc25);
/* 144 */           CopyEventBeanExtends.copy(kc25, kc25new);
/* 145 */           sess.flush();
/* 146 */           kc25new.setAaz308(aaz308);
/* 147 */           kc25new.setAke010(((Kc25)kc25old.get(0)).getAke010());
/* 148 */           kc25new.setAkc194(((Kc25)kc25old.get(0)).getAkc194());
/* 149 */           kc25new.setAae013(String.valueOf(kc25new.getAae013()) + "涓績浜ゆ槗浣滃簾");
/* 150 */           sess.save(kc25new);
/*     */         } 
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
/*     */   public MedExpenseReturnDTO getExpInfo(MedExpenseReturnDTO merDTO) throws AppException {
/* 163 */     HBSession session = HBUtil.getHBSession();
/* 164 */     String sql = "from Kc25 a,Kc29 b ,Kb01 c ,Ac01 d where a.aaz217=b.aaz217 and d.aac001=a.aac001 and a.aka030='2' and c.aaz107=b.aaz107 ";
/* 165 */     if (merDTO.getAaz216() != null) {
/* 166 */       sql = String.valueOf(sql) + " and a.aaz216=" + merDTO.getAaz216();
/*     */     }
/* 168 */     if (merDTO.getAac001() != null) {
/* 169 */       sql = String.valueOf(sql) + " and a.aac001=" + merDTO.getAac001();
/*     */     }
/* 171 */     if (!merDTO.getAke010_str().equals("")) {
/* 172 */       sql = String.valueOf(sql) + " and a.ake010>=" + DateUtil.strDateToNum(merDTO.getAke010_str());
/*     */     }
/* 174 */     if (!merDTO.getAke010_str().equals("")) {
/* 175 */       sql = String.valueOf(sql) + " and a.ake010<=" + DateUtil.strDateToNum(merDTO.getAke010_end());
/*     */     }
/*     */     
/* 178 */     if (merDTO.getAaz107() != null && !merDTO.getAaz107().equals("")) {
/* 179 */       sql = String.valueOf(sql) + " and a.aaz107=" + merDTO.getAaz107();
/*     */     }
/* 181 */     if (!merDTO.getAke010_end().equals("")) {
/* 182 */       sql = String.valueOf(sql) + " and a.ake010<=" + DateUtil.strDateToNum(merDTO.getAke010_end());
/*     */     }
/* 184 */     if (merDTO.getAaz216() != null) {
/* 185 */       sql = String.valueOf(sql) + " and a.aaz216=" + merDTO.getAaz216();
/*     */     }
/* 187 */     if (merDTO.getAka078() != null && !merDTO.getAka078().equals("")) {
/* 188 */       sql = String.valueOf(sql) + " and b.aka078=" + merDTO.getAka078();
/*     */     }
/* 190 */     List<?> list = session.createQuery(sql).list();
/* 191 */     if (list.isEmpty()) {
/* 192 */       throw new AppException("鎵句笉鍒扮浉搴斾俊鎭?");
/*     */     }
/* 194 */     merDTO.setList(list);
/* 195 */     return merDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public MedExpenseReturnDTO getMedOrgInfo(Long aac001) throws AppException {
/* 205 */     HBSession session = HBUtil.getHBSession();
/* 206 */     MedExpenseReturnDTO merDTO = new MedExpenseReturnDTO();
/* 207 */     String sql = "select a.aaz217,a.ekz017,a.akc190,b.akf003,a.aac001,b.aae044,d.eae020,a.aka078,to_char(a.eke130,'yyyy-mm-dd'),to_char(a.eke131,'yyyy-mm-dd') ,b.aaz107 from Kci2 a,Kb01 b,Kci1 c ,Kci5 d where a.aaz107=b.aaz107 and a.aac001=c.aac001 and a.aaz218=c.aaz218 and a.aaz218=d.aaz218  and d.aka030='2' and a.aka078  In ('2','4') and a.aac001=" + aac001;
/* 208 */     List<Kci2> kci2List = session.createQuery(sql).list();
/* 209 */     if (kci2List.isEmpty()) {
/* 210 */       throw new AppException("鎵句笉鍒扮浉搴斾俊鎭?");
/*     */     }
/* 212 */     merDTO.setKci2List(kci2List);
/* 213 */     return merDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void applyCan(MedExpenseReturnDTO merDTO) throws AppException {
/* 222 */     JSONArray jList = JSONArray.fromObject(merDTO.getGrid2Data());
/* 223 */     for (int i = 0; i < jList.size(); i++) {
/* 224 */       JSONObject jObj = jList.getJSONObject(i);
/* 225 */       boolean checked = jObj.getBoolean("check");
/* 226 */       if (checked) {
/* 227 */         HBSession session = HBUtil.getHBSession();
/*     */         
/* 229 */         Connection conn = HBUtil.getHBSession().connection();
/*     */         
/*     */         try {
/* 232 */           CallableStatement proc = conn.prepareCall("{call SIM_USERPACK.OraTransmit(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?) }");
/* 233 */           if (jObj.getString("aaz107").equals("31010020014") || 
/* 234 */             jObj.getString("aaz107").equals("31010020007") || 
/* 235 */             jObj.getString("aaz107").equals("31010020002")) {
/* 236 */             proc.setInt(1, 202);
/*     */           } else {
/* 238 */             proc.setInt(1, 40);
/*     */           } 
/* 240 */           proc.setString(2, jObj.getString("akf003"));
/* 241 */           proc.setString(3, jObj.getString("aaz107"));
/* 242 */           proc.setString(4, "");
/*     */           
/* 244 */           List<Ac90> ac90List = session.createQuery("from Ac90 where eac054='2' and aac001=" + jObj.getLong("aac001")).list();
/* 245 */           Ac90 ac90 = ac90List.get(0);
/* 246 */           if (jObj.getString("aaz107").equals("31010020014") || 
/* 247 */             jObj.getString("aaz107").equals("31010020007") || 
/* 248 */             jObj.getString("aaz107").equals("31010020002")) {
/* 249 */             proc.setString(5, "1~" + ac90.getId().getEac051() + "~~~" + ac90.getId().getEac051() + "~" + jObj.getString("akc190"));
/*     */           } else {
/* 251 */             proc.setString(5, "1~" + ac90.getId().getEac051() + "~~~" + jObj.getString("akc190") + "~" + jObj.getLong("aaz217"));
/*     */           } 
/*     */           
/* 254 */           proc.setString(6, "");
/* 255 */           proc.setString(7, "");
/* 256 */           proc.setString(8, "");
/* 257 */           proc.setString(9, "");
/* 258 */           proc.setString(10, "");
/* 259 */           proc.setString(11, "");
/* 260 */           proc.setString(12, "");
/* 261 */           proc.setString(13, "");
/* 262 */           proc.registerOutParameter(14, 12);
/* 263 */           proc.registerOutParameter(15, 12);
/* 264 */           proc.registerOutParameter(16, 12);
/* 265 */           proc.registerOutParameter(17, 12);
/* 266 */           proc.registerOutParameter(18, 12);
/* 267 */           proc.registerOutParameter(19, 12);
/* 268 */           proc.registerOutParameter(20, 12);
/*     */           
/* 270 */           proc.registerOutParameter(21, 12);
/* 271 */           proc.registerOutParameter(22, 12);
/* 272 */           proc.registerOutParameter(23, 12);
/* 273 */           proc.registerOutParameter(24, 12);
/* 274 */           proc.execute();
/* 275 */           Integer retcode = Integer.valueOf(proc.getInt(24));
/* 276 */           if (retcode.intValue() < 0) {
/* 277 */             throw new AppException(proc.getString(14));
/*     */           }
/* 279 */           if (proc != null) {
/* 280 */             proc.close();
/*     */           }
/* 282 */         } catch (SQLException e) {
/* 283 */           throw new AppException(e.toString());
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\medicalinterfacemgmt\bs\MedExpenseReturnBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
