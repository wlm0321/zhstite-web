/*     */ package WEB.com.insigma.siis.local.module.medicalmgmt.medsettlemented;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.OrgInfoPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.FinanacePayAssistantJSDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.FinancePayDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.FinancePayItemDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ae02;
/*     */ import com.insigma.siis.local.business.finance.bs.FinanceInterface;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.bs.AllocateMonthlyDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.bs.ReimburseEspeciallyDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.entity.Kf20;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.entity.Kf21;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.entity.Kf30;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.entity.Kf31;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.entity.Kf34;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.entity.Kb01;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.Connection;
/*     */ import java.sql.SQLException;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class MedSettlementedVS
/*     */   extends VSSupport
/*     */ {
/*     */   public void save(AllocateMonthlyDTO amdto) throws AppException, SQLException {
/*  53 */     AllocateMonthlyDTO amdto1 = new AllocateMonthlyDTO();
/*     */ 
/*     */     
/*  56 */     JSONArray jList = JSONArray.fromObject(amdto.getGrid1Data());
/*  57 */     for (int i = 0; i < jList.size(); i++) {
/*  58 */       JSONObject jObj = jList.getJSONObject(i);
/*     */       
/*  60 */       if (!jObj.get("check").equals("") && jObj.getBoolean("check")) {
/*     */         Long aaz002;
/*     */         Long aaz308;
/*     */         try {
/*  64 */           if (amdto.getFlag().equals("2")) {
/*  65 */             aaz002 = BusinessLogBS.initializeBusLog("K10063", "2");
/*     */           } else {
/*  67 */             aaz002 = BusinessLogBS.initializeBusLog("K10062", "2");
/*     */           } 
/*  69 */           aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "KF29");
/*  70 */         } catch (Exception e) {
/*  71 */           throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*     */         } 
/*  73 */         if (amdto.getFlag().equals("0")) {
/*  74 */           amdto1.setAaz002(aaz002);
/*  75 */           amdto1.setAaz308(aaz308);
/*  76 */           amdto1.setAae030(jObj.getString("aae030"));
/*  77 */           amdto1.setAae031(jObj.getString("aae031"));
/*  78 */           saveQSSC(amdto1);
/*  79 */         } else if (amdto.getFlag().equals("2")) {
/*  80 */           amdto1.setAaz002(aaz002);
/*  81 */           amdto1.setAaz308(aaz308);
/*  82 */           amdto1.setAae030(jObj.getString("aae030"));
/*     */           
/*  84 */           amdto1.setAaz107(Long.valueOf(jObj.getLong("aaz107")));
/*  85 */           amdto1.setAfc004(jObj.getString("afc004"));
/*     */           
/*  87 */           amdto1.setAkb101(Double.valueOf(jObj.getDouble("akb101")));
/*  88 */           amdto1.setAae031(jObj.getString("aae031"));
/*  89 */           saveQSDFSJ(amdto1);
/*     */         } else {
/*     */           
/*  92 */           StringBuffer sql = new StringBuffer();
/*  93 */           sql.append("from Kf20 a where a.aaz272 = " + jObj.getLong("aaz272"));
/*  94 */           HBSession sess = HBUtil.getHBSession();
/*  95 */           Query query = sess.createQuery(sql.toString());
/*  96 */           List<Kf20> queryList = query.list();
/*  97 */           Kf20 kf20 = new Kf20();
/*  98 */           kf20 = queryList.get(0);
/*     */ 
/*     */ 
/*     */           
/* 102 */           kf20.setAka018("3");
/* 103 */           kf20.setAae016("1");
/* 104 */           kf20.setEaz002("1");
/* 105 */           kf20.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 106 */           kf20.setAae015(HBUtil.getSysdate());
/*     */           
/* 108 */           sess.update(kf20);
/* 109 */           sess.flush();
/*     */           
/* 111 */           Long ead001 = null;
/* 112 */           Connection conn = HBUtil.getHBSession().connection();
/*     */ 
/*     */           
/*     */           try {
/* 116 */             CallableStatement proc = conn
/* 117 */               .prepareCall("{ call SIM_MEDICARE.P_MonthVerify(?,?,?,?) }");
/* 118 */             proc.setLong(1, kf20.getAaz272().longValue());
/* 119 */             proc.registerOutParameter(2, 12);
/* 120 */             proc.registerOutParameter(3, 4);
/* 121 */             proc.registerOutParameter(4, 12);
/* 122 */             proc.execute();
/* 123 */             Integer retcode = Integer.valueOf(proc.getInt(3));
/* 124 */             ead001 = Long.valueOf(proc.getLong(2));
/* 125 */             if (retcode.intValue() < 0) {
/* 126 */               throw new AppException(proc.getString(4));
/*     */             }
/* 128 */           } catch (SQLException e) {
/*     */             
/* 130 */             e.printStackTrace();
/*     */           } 
/*     */           
/* 133 */           Kf30 kf30 = new Kf30();
/* 134 */           CopyIgnoreProperty.copy(kf20, kf30);
/* 135 */           kf30.setEad001(ead001);
/* 136 */           sess.save(kf30);
/* 137 */           StringBuffer sql1 = new StringBuffer();
/* 138 */           sql1.append("from Kf22 a where a.aaz272 = " + jObj.getLong("aaz272"));
/* 139 */           HBSession sess1 = HBUtil.getHBSession();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 149 */           StringBuffer sql2 = new StringBuffer();
/* 150 */           sql2.append("from Kf21 a where a.aaz272 = " + jObj.getLong("aaz272"));
/* 151 */           HBSession sess2 = HBUtil.getHBSession();
/* 152 */           Query query2 = sess2.createQuery(sql2.toString());
/* 153 */           List<Kf21> queryList2 = query2.list();
/* 154 */           int size2 = queryList2.size();
/* 155 */           for (int ii = 0; ii < size2; ii++) {
/* 156 */             FinancePayItemDTO fpidto = new FinancePayItemDTO();
/* 157 */             Kf21 kf21 = queryList2.get(ii);
/*     */             
/* 159 */             Kf31 kf31 = new Kf31();
/* 160 */             CopyIgnoreProperty.copy(kf21, kf31);
/* 161 */             sess.save(kf31);
/*     */           } 
/*     */ 
/*     */           
/* 165 */           StringBuffer sql3 = new StringBuffer();
/* 166 */           sql3.append("  update kf29 a set AFC001='1' ,ead101='" + SysUtil.getCacheCurrentUser().getUser().getUsername() + "', " + 
/* 167 */               " ead100=sysdate " + 
/* 168 */               " ");
/* 169 */           sql3.append("  where   a.ead028=" + jObj.getLong("aaz272"));
/* 170 */           HBUtil.executeUpdate(sql3.toString());
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private void saveQSDFSJ(AllocateMonthlyDTO amdto) throws AppException, SQLException {
/* 178 */     HBSession sess = HBUtil.getHBSession();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 188 */     Ae02 ae02 = (Ae02)sess.load(Ae02.class, amdto.getAaz002());
/* 189 */     OrgInfoPublicBS oipbs = new OrgInfoPublicBS();
/* 190 */     FinanacePayAssistantJSDTO fpa = new FinanacePayAssistantJSDTO();
/*     */     
/* 192 */     FinancePayDTO fp = new FinancePayDTO();
/* 193 */     fp.setAaa121(ae02.getAaa121());
/* 194 */     fp.setAaz002(ae02.getAaz002());
/* 195 */     fp.setAae002(ae02.getAae002());
/* 196 */     fp.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 197 */     fp.setAae145("11");
/* 198 */     StringBuffer sql = new StringBuffer();
/* 199 */     sql.append(" from Kb01 where aaz107=" + amdto.getAaz107() + "   ");
/*     */     try {
/* 201 */       Query query = sess.createQuery(sql.toString());
/* 202 */       Kb01 k = query.list().get(0);
/*     */       
/* 204 */       fp.setAae008(k.getAae008());
/* 205 */       fp.setAae009(k.getAae009());
/* 206 */       fp.setAae010(k.getAae010());
/*     */       
/* 208 */       fpa.setAae044(k.getAae044());
/* 209 */       fpa.setAaz107(k.getAaz107().toString());
/* 210 */       fpa.setAkb020(k.getAkb020());
/* 211 */     } catch (Exception e) {
/*     */       
/* 213 */       throw new AppException("鎵句笉鍒拌涓ゅ畾鏈烘瀯鐨勯摱琛岃处鎴蜂俊鎭紒 ");
/*     */     } 
/*     */     
/* 216 */     fp.setEad031(amdto.getAkb101());
/*     */     
/* 218 */     PersonPublicBS ppbs = new PersonPublicBS();
/*     */ 
/*     */     
/* 221 */     fpa.setAkb094(amdto.getAkb101());
/*     */     
/* 223 */     FinancePayItemDTO fpidto = new FinancePayItemDTO();
/*     */ 
/*     */     
/* 226 */     fpidto.setAaa157("200054");
/*     */     
/* 228 */     fpidto.setEad018(amdto.getAkb101());
/*     */ 
/*     */ 
/*     */     
/* 232 */     StringBuffer sb = new StringBuffer();
/* 233 */     JSONObject jsonin = JSONObject.fromObject(fp);
/* 234 */     sb.append(jsonin.toString());
/* 235 */     sb.append(";");
/* 236 */     JSONArray jsonarr = JSONArray.fromObject(fpidto);
/* 237 */     sb.append(jsonarr.toString());
/* 238 */     sb.append(";");
/* 239 */     jsonin = JSONObject.fromObject(fpa);
/* 240 */     sb.append(jsonin.toString());
/* 241 */     String jsonout = (new FinanceInterface()).financeinterface(sb.toString());
/* 242 */     JSONObject jsonobj = JSONObject.fromObject(jsonout);
/* 243 */     if (jsonobj.getInt("ri_ret") != 0) {
/* 244 */       throw new AppException("璋冪敤璐㈠姟鎺ュ彛澶辫触锛? + jsonobj.getString("rv_msg"));
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 250 */     StringBuffer sql3 = new StringBuffer();
/* 251 */     sql3.append("  update kf29 a set AFC002='1' ,ead101b='" + 
/* 252 */         SysUtil.getCacheCurrentUser().getUser().getUsername() + "' " + 
/* 253 */         " ,ead100a=sysdate ," + 
/* 254 */         " ead028c=" + jsonobj.getLong("ead001") + 
/* 255 */         " ");
/* 256 */     sql3.append("  where   a.afc004=" + amdto.getAfc004());
/* 257 */     HBUtil.executeUpdate(sql3.toString());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void saveQSSC(AllocateMonthlyDTO amdto) throws AppException, SQLException {
/* 265 */     HBSession session = HBUtil.getHBSession();
/* 266 */     CallableStatement proc = session.connection().prepareCall("{ call Sim_Medicare.p_HipyacctTS(?,?,?,?,?,?,?,?) }");
/* 267 */     proc.setLong(1, amdto.getAaz002().longValue());
/* 268 */     proc.setLong(2, amdto.getAaz308().longValue());
/* 269 */     proc.setLong(3, (new Long(amdto.getAae030())).longValue());
/* 270 */     proc.setLong(4, (new Long(amdto.getAae031())).longValue());
/* 271 */     proc.setString(5, SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 272 */     proc.setString(6, "25");
/*     */     
/* 274 */     proc.registerOutParameter(7, 4);
/* 275 */     proc.registerOutParameter(8, 12);
/* 276 */     proc.execute();
/* 277 */     if (proc.getInt(7) < 0) {
/* 278 */       throw new AppException(proc.getString(8));
/*     */     }
/*     */     
/* 281 */     if (proc != null) {
/* 282 */       proc.close();
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void settlementFK(ReimburseEspeciallyDTO redto) throws AppException, SQLException {
/* 288 */     HBSession session = HBUtil.getHBSession();
/*     */     
/* 290 */     Connection conn = HBUtil.getHBSession().connection();
/*     */     
/*     */     try {
/* 293 */       CallableStatement proc = conn.prepareCall("{call SIM_USERPACK.OraTransmit(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?) }");
/* 294 */       proc.setInt(1, 255);
/* 295 */       proc.setString(2, "");
/* 296 */       proc.setString(3, "");
/*     */       
/* 298 */       List<Kf34> kf34List = session.createQuery("from Kf34 where aaz272=" + redto.getAaz272()).list();
/* 299 */       Kf34 kf34 = kf34List.get(0);
/* 300 */       proc.setString(4, "330400~鍢夊叴甯傛湰绾20~" + kf34.getAaz272() + "~" + kf34.getEad100());
/*     */       
/* 302 */       proc.setString(5, "");
/* 303 */       proc.setString(6, "");
/* 304 */       proc.setString(7, "");
/* 305 */       proc.setString(8, "");
/* 306 */       proc.setString(9, "");
/* 307 */       proc.setString(10, "");
/* 308 */       proc.setString(11, "");
/* 309 */       proc.setString(12, "");
/* 310 */       proc.registerOutParameter(13, 12);
/* 311 */       proc.registerOutParameter(14, 12);
/* 312 */       proc.registerOutParameter(15, 12);
/* 313 */       proc.registerOutParameter(16, 12);
/* 314 */       proc.registerOutParameter(17, 12);
/* 315 */       proc.registerOutParameter(18, 12);
/* 316 */       proc.registerOutParameter(19, 12);
/* 317 */       proc.registerOutParameter(20, 12);
/*     */       
/* 319 */       proc.registerOutParameter(21, 12);
/* 320 */       proc.registerOutParameter(22, 12);
/* 321 */       proc.execute();
/* 322 */       Integer retcode = Integer.valueOf(proc.getInt(22));
/* 323 */       if (retcode.intValue() < 0) {
/* 324 */         throw new AppException(proc.getString(13));
/*     */       }
/* 326 */       if (proc != null) {
/* 327 */         proc.close();
/*     */       }
/*     */       
/* 330 */       kf34.setAaf009("1");
/* 331 */     } catch (SQLException e) {
/* 332 */       throw new AppException(e.toString());
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\medsettlemented\MedSettlementedVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
