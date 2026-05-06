/*     */ package WEB.com.insigma.siis.local.module.civilcheckmgmt.queryfinishinfo;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.comm.CommQueryBS;
/*     */ import com.insigma.odin.framework.comm.query.PageQueryData;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.civilcheckmgmt.queryfinishinfo.QueryFinishInfoBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.BatchAdjustBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.BatchAdjustDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.BatchAdjustDataTypeDTO;
/*     */ import com.insigma.siis.local.module.civilmgmt.inforegmodify.AlterInfoDTO;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class QueryFinishInfoVS
/*     */   extends VSSupport
/*     */ {
/*     */   public PageQueryData querybusiness(int start, int limit, String sqlstr) throws AppException {
/*  28 */     HBSession session = HBUtil.getHBSession();
/*  29 */     if (sqlstr == null || sqlstr == "") {
/*  30 */       sqlstr = " 1=1 ";
/*     */     }
/*     */     
/*  33 */     String userid = SysUtil.getCacheCurrentUser().getUser().getUserid();
/*     */ 
/*     */     
/*  36 */     List<String> list_aaa100 = session.createSQLQuery("select aaa100 from sysuserarearef where userid='" + userid + "'").list();
/*  37 */     if (list_aaa100 != null && list_aaa100.size() > 0) {
/*  38 */       CommQueryBS bs = new CommQueryBS();
/*  39 */       String sql = "";
/*  40 */       String startSql = "";
/*  41 */       if (list_aaa100.contains("AAB301")) {
/*     */         
/*  43 */         startSql = "'鏌ョ湅:queryinfo|娴佺▼:loginfo'";
/*  44 */       } else if (list_aaa100.contains("EAB009")) {
/*  45 */         startSql = "'鏌ョ湅:queryinfo|娴佺▼:loginfo'";
/*     */       } else {
/*  47 */         startSql = "'鏌ョ湅:queryinfo'|娴佺▼:loginfo";
/*     */       } 
/*  49 */       sql = "select decode(hk25.hkc312,'1',hk25.hkc315," + startSql + ") aaa,hk25.hkc311,hk25.aac001,hk25.hkc001,hk25.functionid,hk25.opseno,ac01.aac003,ac01.aae135," + 
/*  50 */         "hk20.hkc142,hk25.hkc037,decode(hk25.hkc313,'1','宸插畬缁?,'瀹℃壒涓?) hkc184,hk25.hkc052,hk25.aae011,to_char(hk25.aae217,'yyyy-mm-dd') aae217 " + 
/*  51 */         "from hk25,ac01,sysuser,hk20,hk01 where hk25.aac001=ac01.aac001 and hk25.hkc001=hk01.hkc001 and hk25.hkc312='1' and hk25.hkc314='1' and hk25.aae011=sysuser.username" + 
/*  52 */         " and hk25.hkc001=hk20.hkc001 and (" + 
/*  53 */         sqlstr + 
/*  54 */         ") and sysuser.userid in(Select distinct a.userid From Sysuserarearef a," + 
/*  55 */         "(select t.aaa100,t.aaa102 from (select * from aa10 where aaa100 In ('AAB301','EAB009','EAB030') " + 
/*  56 */         " and aae100 = '1' ) t start with  t.aaa102 In " + 
/*  57 */         "(Select areaid From Sysuserarearef Where " + 
/*  58 */         " userid ='" + userid + "')" + 
/*  59 */         " connect by prior t.aaa102 = t.aaa105) b " + 
/*  60 */         " where a.aaa100=b.aaa100 and a.areaid=b.aaa102)";
/*  61 */       return bs.query(sql, "SQL", start, limit);
/*     */     } 
/*  63 */     return null;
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
/*     */   public String patchUpSQL(BatchAdjustDTO batchAdjustDTO) throws AppException {
/*  75 */     BatchAdjustBS batchAdjustBS = new BatchAdjustBS();
/*     */     
/*  77 */     BatchAdjustDataTypeDTO dataTypeDTO = new BatchAdjustDataTypeDTO();
/*  78 */     dataTypeDTO.setEae003(batchAdjustDTO.getEae003());
/*     */     
/*  80 */     JSONArray jList = JSONArray.fromObject(batchAdjustDTO.getListData());
/*     */     
/*  82 */     if (jList.size() == 0) {
/*  83 */       return "";
/*     */     }
/*     */     
/*  86 */     StringBuffer sb = new StringBuffer();
/*     */     
/*  88 */     sb.append("(");
/*     */     
/*  90 */     for (int i = 0; i < jList.size(); i++) {
/*  91 */       JSONObject jObj = jList.getJSONObject(i);
/*     */       
/*  93 */       sb.append(" ");
/*  94 */       sb.append(jObj.getString("lbrackrt"));
/*     */       
/*  96 */       sb.append(" ");
/*  97 */       sb.append(jObj.getString("field"));
/*     */       
/*  99 */       sb.append(" ");
/* 100 */       sb.append(jObj.getString("operator"));
/*     */       
/* 102 */       String field = jObj.getString("field");
/* 103 */       if (field != null && !field.trim().equals("")) {
/* 104 */         dataTypeDTO.setEae015(jObj.getString("field"));
/* 105 */         dataTypeDTO = batchAdjustBS.loadDataType(dataTypeDTO);
/*     */         
/* 107 */         if (dataTypeDTO.getEae032().equals("1")) {
/* 108 */           sb.append(" '");
/* 109 */           sb.append(jObj.getString("value"));
/* 110 */           sb.append("'");
/* 111 */         } else if (dataTypeDTO.getEae032().equals("3")) {
/* 112 */           sb.append(" to_date('");
/* 113 */           sb.append(jObj.getString("value"));
/* 114 */           sb.append("','yyyymmdd')");
/*     */         } else {
/* 116 */           sb.append(" ");
/* 117 */           sb.append(jObj.getString("value"));
/*     */         } 
/*     */       } 
/*     */       
/* 121 */       sb.append(" ");
/* 122 */       sb.append(jObj.getString("rbracket"));
/*     */ 
/*     */       
/* 125 */       if (i < jList.size() - 1) {
/* 126 */         sb.append(" ");
/* 127 */         sb.append(jObj.getString("logic"));
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 132 */     sb.append(")");
/*     */     
/* 134 */     return sb.toString();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BatchAdjustDataTypeDTO queryCodeType(String eae003, String field) throws AppException {
/* 144 */     BatchAdjustDataTypeDTO dataTypeDTO = new BatchAdjustDataTypeDTO();
/* 145 */     dataTypeDTO.setEae003(eae003);
/* 146 */     dataTypeDTO.setEae015(field);
/*     */     
/* 148 */     BatchAdjustBS batchAdjustBS = new BatchAdjustBS();
/* 149 */     return batchAdjustBS.loadDataType(dataTypeDTO);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public AlterInfoDTO checkPerson(Long aac001, Long hkc001) throws AppException {
/* 160 */     return (new QueryFinishInfoBS()).checkPerson(aac001, hkc001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public AlterInfoDTO checkPersonHD(Long aac001, Long hkc001) throws AppException {
/* 170 */     return (new QueryFinishInfoBS()).checkPersonHD(hkc001);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\civilcheckmgmt\queryfinishinfo\QueryFinishInfoVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
