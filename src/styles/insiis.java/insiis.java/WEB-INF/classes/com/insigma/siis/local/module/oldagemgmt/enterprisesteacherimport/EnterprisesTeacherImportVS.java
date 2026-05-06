/*     */ package WEB.com.insigma.siis.local.module.oldagemgmt.enterprisesteacherimport;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.oplog.OpLogManager;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.EnterprisesTeacherImportBS;
/*     */ import com.insigma.siis.local.module.oldagemgmt.enterprisesteacherimport.EnterprisesTeacherImportDTO;
/*     */ import com.insigma.siis.local.module.oldagemgmt.enterprisesteacherimport.GridData;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.SQLException;
/*     */ import java.util.ArrayList;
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
/*     */ public class EnterprisesTeacherImportVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<EnterprisesTeacherImportDTO> verificationInformation(String lists) throws AppException {
/*  31 */     List<EnterprisesTeacherImportDTO> items = new ArrayList<EnterprisesTeacherImportDTO>();
/*  32 */     JSONArray jList = JSONArray.fromObject(lists);
/*  33 */     for (int i = 0; i < jList.size(); i++) {
/*  34 */       JSONObject jObj = jList.getJSONObject(i);
/*  35 */       EnterprisesTeacherImportDTO dto = new EnterprisesTeacherImportDTO();
/*  36 */       if (jObj.containsKey("aac003")) {
/*  37 */         dto.setAac003(jObj.getString("aac003"));
/*     */       }
/*  39 */       if (jObj.containsKey("aae135")) {
/*  40 */         dto.setAae135(jObj.getString("aae135"));
/*     */       }
/*  42 */       if (jObj.containsKey("eic029")) {
/*  43 */         dto.setEic029(Double.valueOf(jObj.getString("eic029")));
/*     */       }
/*  45 */       if (jObj.containsKey("eic032")) {
/*  46 */         dto.setEic032(Double.valueOf(jObj.getString("eic032")));
/*     */       }
/*  48 */       if (jObj.containsKey("aac014")) {
/*  49 */         dto.setAac014(jObj.getString("aac014"));
/*     */       }
/*  51 */       if (jObj.containsKey("eic026")) {
/*  52 */         dto.setEic026(jObj.getString("eic026"));
/*     */       }
/*     */       
/*  55 */       System.out.println(dto.getEic026());
/*  56 */       items.add(dto);
/*     */     } 
/*  58 */     EnterprisesTeacherImportBS bs = new EnterprisesTeacherImportBS();
/*  59 */     return bs.verificationInformation(items);
/*     */   }
/*     */ 
/*     */   
/*     */   public Long save(EnterprisesTeacherImportDTO dto) throws AppException {
/*  64 */     Long aaz002 = null;
/*     */     try {
/*  66 */       aaz002 = BusinessLogBS.initializeBusLog("I10048", "1");
/*  67 */     } catch (Exception e) {
/*  68 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/*  70 */     EnterprisesTeacherImportBS bs = new EnterprisesTeacherImportBS();
/*  71 */     bs.setAaz002(aaz002);
/*     */     
/*  73 */     if ("-1".equals(dto.getFlag2())) {
/*     */       
/*  75 */       bs.save1(dto);
/*  76 */     } else if ("1".equals(dto.getFlag2())) {
/*  77 */       JSONArray jList = JSONArray.fromObject(dto.getGrid1Data());
/*  78 */       List<GridData> list = new ArrayList<GridData>();
/*  79 */       for (int i = 0; i < jList.size(); i++) {
/*  80 */         JSONObject jObj = jList.getJSONObject(i);
/*  81 */         GridData data = new GridData();
/*  82 */         if (jObj.containsKey("flag")) {
/*  83 */           if (jObj.containsKey("aac001")) {
/*  84 */             data.setAac001(Long.valueOf(jObj.getLong("aac001")));
/*     */           }
/*  86 */           if (jObj.containsKey("aac003")) {
/*  87 */             data.setAac003(jObj.getString("aac003"));
/*     */           }
/*  89 */           if (jObj.containsKey("aae135")) {
/*  90 */             data.setAae135(jObj.getString("aae135"));
/*     */           }
/*  92 */           if (jObj.containsKey("eic029")) {
/*  93 */             data.setEic029(Double.valueOf(jObj.getDouble("eic029")));
/*     */           }
/*  95 */           if (jObj.containsKey("eic032")) {
/*  96 */             data.setEic032(Double.valueOf(jObj.getDouble("eic032")));
/*     */           }
/*  98 */           if (jObj.containsKey("aac014")) {
/*  99 */             data.setAac014(jObj.getString("aac014"));
/*     */           }
/* 101 */           if (jObj.containsKey("eic026")) {
/* 102 */             data.setEic026(jObj.getString("eic026"));
/*     */           }
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 108 */           list.add(data);
/*     */         } 
/* 110 */       }  dto.setGridList(list);
/* 111 */       bs.save2(dto);
/*     */     } 
/* 113 */     AuditManager.addAudit(aaz002);
/* 114 */     return aaz002;
/*     */   }
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 119 */     HBSession session = HBUtil.getHBSession();
/*     */     
/* 121 */     CallableStatement proc = null;
/* 122 */     Long opseno = new Long(OpLogManager.getOpseno());
/*     */     try {
/* 124 */       proc = session
/* 125 */         .connection()
/* 126 */         .prepareCall(
/* 127 */           "{ call SBP_BENEFITPAY.P_BENEFITBATADJ_teacher(?) }");
/* 128 */       proc.setLong(1, aaz002.longValue());
/* 129 */       proc.execute();
/* 130 */       session.flush();
/* 131 */     } catch (SQLException e) {
/* 132 */       throw new AppException("瀵煎叆杩囩▼澶勭悊澶辫触", e);
/*     */     } finally {
/*     */       try {
/* 135 */         if (proc != null)
/* 136 */           proc.close(); 
/* 137 */       } catch (SQLException ex) {
/* 138 */         throw new AppException("", ex);
/*     */       } 
/*     */     } 
/*     */     
/* 142 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\enterprisesteacherimport\EnterprisesTeacherImportVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
