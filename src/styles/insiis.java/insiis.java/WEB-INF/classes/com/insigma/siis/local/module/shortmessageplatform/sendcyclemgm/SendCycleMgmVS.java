/*     */ package WEB.com.insigma.siis.local.module.shortmessageplatform.sendcyclemgm;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.ArchivesCommonBS;
/*     */ import com.insigma.siis.local.business.shortmessageplatform.bs.SendCycleDTO;
/*     */ import com.insigma.siis.local.business.shortmessageplatform.bs.ShortMessageBS;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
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
/*     */ public class SendCycleMgmVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List getSendCycle(SendCycleDTO dto) throws AppException {
/*  39 */     String sql = "select * from smcyc where flag='0' order by flag ";
/*  40 */     List<HashMap> hpLst = ArchivesCommonBS.getQueryInfoByManulSQL(sql);
/*  41 */     List<SendCycleDTO> list = new ArrayList();
/*  42 */     for (int i = 0; i < hpLst.size(); i++) {
/*  43 */       HashMap hp = hpLst.get(i);
/*  44 */       SendCycleDTO sm_dto = new SendCycleDTO();
/*  45 */       CopyIgnoreProperty.copyHashMap(hp, sm_dto);
/*  46 */       list.add(sm_dto);
/*     */     } 
/*     */ 
/*     */     
/*  50 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void updateCycle(SendCycleDTO dto) throws AppException {
/*  58 */     String smcycdata = dto.getSmcycData();
/*     */     
/*  60 */     if (smcycdata != null && !smcycdata.equals("")) {
/*  61 */       JSONArray jsonArray = JSONArray.fromObject(smcycdata);
/*  62 */       for (int j = 0; j < jsonArray.size(); j++) {
/*  63 */         JSONObject jObj = jsonArray.getJSONObject(j);
/*     */         
/*  65 */         String exectime = jObj.getString("exectime");
/*  66 */         exectime = exectime.substring(0, 10);
/*  67 */         Long sbcyc = Long.valueOf(jObj.getString("sbcyc"));
/*  68 */         Long sbid = Long.valueOf(jObj.getString("sbid"));
/*     */         
/*  70 */         String sql = "update smcyc a set a.exectime = to_date('" + exectime + "','yyyy-mm-dd'),a.sbcyc = " + sbcyc + ",a.nextexectime = add_months(to_date('" + exectime + "','yyyy-mm-dd')," + sbcyc + ") where a.sbid=" + sbid + " ";
/*  71 */         HBUtil.executeUpdate(sql);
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
/*     */   public void save(SendCycleDTO dto) throws AppException {
/* 101 */     String smcycdata = dto.getSmcycData();
/* 102 */     List<String> list = new ArrayList<String>();
/* 103 */     if (smcycdata != null && !smcycdata.equals("")) {
/* 104 */       JSONArray jsonArray = JSONArray.fromObject(smcycdata);
/* 105 */       for (int j = 0; j < jsonArray.size(); j++) {
/* 106 */         JSONObject jObj = jsonArray.getJSONObject(j);
/*     */         
/* 108 */         String sbtype = jObj.getString("sbtype");
/* 109 */         String sbname = jObj.getString("sbname");
/* 110 */         Long sbid = Long.valueOf(jObj.getString("sbid"));
/* 111 */         Long sbcyc = Long.valueOf(jObj.getString("sbcyc"));
/* 112 */         ShortMessageBS bs = new ShortMessageBS();
/* 113 */         bs.saveSmcyc(sbtype, sbname, sbid, sbcyc);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\shortmessageplatform\sendcyclemgm\SendCycleMgmVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
