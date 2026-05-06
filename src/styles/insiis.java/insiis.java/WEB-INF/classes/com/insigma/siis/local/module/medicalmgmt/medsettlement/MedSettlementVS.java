/*     */ package WEB.com.insigma.siis.local.module.medicalmgmt.medsettlement;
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
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.bs.ReimburseEspeciallyDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.entity.Kf34;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.entity.Kb01;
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
/*     */ public class MedSettlementVS
/*     */   extends VSSupport
/*     */ {
/*     */   public void save(ReimburseEspeciallyDTO redto) throws AppException, SQLException {
/*  41 */     HBSession sess = HBUtil.getHBSession();
/*  42 */     StringBuffer hql = new StringBuffer();
/*  43 */     JSONArray jList = JSONArray.fromObject(redto.getGrid1Data());
/*  44 */     Long aaz002 = null;
/*     */ 
/*     */ 
/*     */     
/*  48 */     for (int i = 0; i < jList.size(); i++) {
/*     */       
/*  50 */       JSONObject jObj = jList.getJSONObject(i);
/*  51 */       if (!jObj.get("check").equals("") && jObj.getBoolean("check")) {
/*     */         
/*     */         try {
/*  54 */           aaz002 = BusinessLogBS.initializeBusLog("K10061", "2");
/*     */         }
/*  56 */         catch (Exception e) {
/*  57 */           throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*     */         } 
/*     */         
/*  60 */         StringBuffer sql = new StringBuffer();
/*  61 */         Ae02 ae02 = (Ae02)sess.load(Ae02.class, aaz002);
/*  62 */         if (jObj.getString("ead102").equals("1")) {
/*  63 */           throw new AppException("鏀规暟鎹凡缁忔嫧浠?);
/*     */         }
/*  65 */         List<Kf34> Kf34List = sess.createQuery("from Kf34 where aaf001=:aaf001").setLong("aaf001", jObj.getLong("aaf001")).list();
/*  66 */         Kf34 kf34 = Kf34List.get(0);
/*  67 */         kf34.setEad100(HBUtil.getSysdate());
/*  68 */         kf34.setEad101(
/*  69 */             SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  70 */         kf34.setEad102("1");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*  79 */         OrgInfoPublicBS oipbs = new OrgInfoPublicBS();
/*  80 */         FinanacePayAssistantJSDTO fpa = new FinanacePayAssistantJSDTO();
/*     */         
/*  82 */         FinancePayDTO fp = new FinancePayDTO();
/*  83 */         fp.setAaa121(ae02.getAaa121());
/*  84 */         fp.setAaz002(ae02.getAaz002());
/*  85 */         fp.setAae002(ae02.getAae002());
/*  86 */         fp.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  87 */         fp.setAae145("11");
/*     */         
/*  89 */         sql.append(" from Kb01 where aaz107=" + jObj.getLong("aaz107") + "   ");
/*     */         try {
/*  91 */           Query query = sess.createQuery(sql.toString());
/*  92 */           Kb01 k = query.list().get(0);
/*     */           
/*  94 */           fp.setAae008(k.getAae008());
/*  95 */           fp.setAae009(k.getAae009());
/*  96 */           fp.setAae010(k.getAae010());
/*     */           
/*  98 */           fpa.setAae044(k.getAae044());
/*  99 */           fpa.setAaz107(k.getAaz107().toString());
/* 100 */           fpa.setAkb020(k.getAkb020());
/* 101 */         } catch (Exception e) {
/*     */           
/* 103 */           throw new AppException("鎵句笉鍒拌涓ゅ畾鏈烘瀯鐨勯摱琛岃处鎴蜂俊鎭紒 ");
/*     */         } 
/*     */         
/* 106 */         fp.setEad031(kf34.getAaf008());
/*     */         
/* 108 */         PersonPublicBS ppbs = new PersonPublicBS();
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
/* 122 */         fpa.setAkb094(kf34.getAaf008());
/*     */         
/* 124 */         FinancePayItemDTO fpidto = new FinancePayItemDTO();
/*     */ 
/*     */         
/* 127 */         fpidto.setAaa157("200054");
/*     */         
/* 129 */         fpidto.setEad018(kf34.getAaf008());
/*     */ 
/*     */ 
/*     */         
/* 133 */         StringBuffer sb = new StringBuffer();
/* 134 */         JSONObject jsonin = JSONObject.fromObject(fp);
/* 135 */         sb.append(jsonin.toString());
/* 136 */         sb.append(";");
/* 137 */         JSONArray jsonarr = JSONArray.fromObject(fpidto);
/* 138 */         sb.append(jsonarr.toString());
/* 139 */         sb.append(";");
/* 140 */         jsonin = JSONObject.fromObject(fpa);
/* 141 */         sb.append(jsonin.toString());
/* 142 */         String jsonout = (new FinanceInterface()).financeinterface(sb.toString());
/* 143 */         JSONObject jsonobj = JSONObject.fromObject(jsonout);
/* 144 */         if (jsonobj.getInt("ri_ret") != 0) {
/* 145 */           throw new AppException("璋冪敤璐㈠姟鎺ュ彛澶辫触锛? + jsonobj.getString("rv_msg"));
/*     */         }
/* 147 */         kf34.setEad001(Long.valueOf(jsonobj.getLong("ead001")));
/* 148 */         kf34.setAaz002(aaz002);
/* 149 */         sess.update(kf34);
/* 150 */         sess.flush();
/*     */       } 
/*     */     } 
/*     */   }
/*     */   public void settlementFK(ReimburseEspeciallyDTO redto) throws AppException, SQLException {
/* 155 */     HBSession session = HBUtil.getHBSession();
/*     */     
/* 157 */     Connection conn = HBUtil.getHBSession().connection();
/*     */     
/*     */     try {
/* 160 */       CallableStatement proc = conn.prepareCall("{call SIM_USERPACK.OraTransmit(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?) }");
/* 161 */       proc.setInt(1, 255);
/* 162 */       proc.setString(2, "");
/* 163 */       proc.setString(3, "");
/*     */       
/* 165 */       List<Kf34> kf34List = session.createQuery("from Kf34 where aaz272=" + redto.getAaz272()).list();
/* 166 */       Kf34 kf34 = kf34List.get(0);
/* 167 */       proc.setString(4, "330400~鍢夊叴甯傛湰绾20~" + kf34.getAaz272() + "~" + kf34.getEad100());
/*     */       
/* 169 */       proc.setString(5, "");
/* 170 */       proc.setString(6, "");
/* 171 */       proc.setString(7, "");
/* 172 */       proc.setString(8, "");
/* 173 */       proc.setString(9, "");
/* 174 */       proc.setString(10, "");
/* 175 */       proc.setString(11, "");
/* 176 */       proc.setString(12, "");
/* 177 */       proc.registerOutParameter(13, 12);
/* 178 */       proc.registerOutParameter(14, 12);
/* 179 */       proc.registerOutParameter(15, 12);
/* 180 */       proc.registerOutParameter(16, 12);
/* 181 */       proc.registerOutParameter(17, 12);
/* 182 */       proc.registerOutParameter(18, 12);
/* 183 */       proc.registerOutParameter(19, 12);
/* 184 */       proc.registerOutParameter(20, 12);
/*     */       
/* 186 */       proc.registerOutParameter(21, 12);
/* 187 */       proc.registerOutParameter(22, 12);
/* 188 */       proc.execute();
/* 189 */       Integer retcode = Integer.valueOf(proc.getInt(22));
/* 190 */       if (retcode.intValue() < 0) {
/* 191 */         throw new AppException(proc.getString(13));
/*     */       }
/* 193 */       if (proc != null) {
/* 194 */         proc.close();
/*     */       }
/*     */       
/* 197 */       kf34.setAaf009("1");
/* 198 */     } catch (SQLException e) {
/* 199 */       throw new AppException(e.toString());
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\medsettlement\MedSettlementVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
