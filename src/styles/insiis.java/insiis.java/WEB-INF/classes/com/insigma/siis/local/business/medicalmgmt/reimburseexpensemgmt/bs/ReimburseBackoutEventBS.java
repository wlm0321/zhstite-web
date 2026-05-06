/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.ExpenseMasterDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.QueryExpMasterDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.entity.Kc25;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.Connection;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ReimburseBackoutEventBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<ExpenseMasterDTO> findExpMaster(QueryExpMasterDTO qemDTO) throws AppException {
/*  37 */     String sql = new String();
/*  38 */     HBSession sess = HBUtil.getHBSession();
/*  39 */     if (!qemDTO.getEac001().equals("")) {
/*  40 */       sql = String.valueOf(sql) + " and c.eac001='" + qemDTO.getEac001().toString() + "'";
/*     */     }
/*  42 */     if (!qemDTO.getAka130().equals("")) {
/*  43 */       sql = String.valueOf(sql) + " and a.aka130='" + qemDTO.getAka130().toString() + "'";
/*     */     }
/*  45 */     if (!qemDTO.getAkc190().equals("")) {
/*  46 */       sql = String.valueOf(sql) + " and a.akc190='" + qemDTO.getAkc190().toString() + "'";
/*     */     }
/*  48 */     if (qemDTO.getAaz107() != null) {
/*  49 */       sql = " and b.aaz107=" + qemDTO.getAaz107().toString();
/*     */     }
/*  51 */     if (!qemDTO.getAke010_str().equals("")) {
/*  52 */       sql = String.valueOf(sql) + " and b.ake010>=" + DateUtil.strDateToNum(qemDTO.getAke010_str()).toString();
/*     */     }
/*  54 */     if (!qemDTO.getAke010_end().equals("")) {
/*  55 */       sql = String.valueOf(sql) + " and b.ake010<=" + DateUtil.strDateToNum(qemDTO.getAke010_end()).toString();
/*     */     }
/*     */     
/*  58 */     List<?> queryList = sess.createQuery("from Kc25 b,Kc29 a, Ac01 c,Operationaudit o,SbdsUserlog s,Ae02 d where b.aae016='0' and b.aac001=c.aac001 and o.opseno=s.opseno and o.seno=d.aaz002 and o.seno=b.aaz002 and a.aaz217=b.aaz217" + sql).list();
/*  59 */     if (queryList.isEmpty()) {
/*  60 */       throw new AppException("鎵句笉鍒扮浉鍏宠褰?);
/*     */     }
/*  62 */     List<ExpenseMasterDTO> dtolst = new ArrayList<ExpenseMasterDTO>();
/*     */     
/*  64 */     for (int i = 0; i < queryList.size(); i++) {
/*  65 */       ExpenseMasterDTO emDTO = new ExpenseMasterDTO();
/*  66 */       CopyIgnoreProperty.copy(((Object[])queryList.get(i))[0], emDTO);
/*  67 */       CopyIgnoreProperty.copy(((Object[])queryList.get(i))[1], emDTO);
/*  68 */       CopyIgnoreProperty.copy(((Object[])queryList.get(i))[2], emDTO);
/*  69 */       CopyIgnoreProperty.copy(((Object[])queryList.get(i))[3], emDTO);
/*  70 */       CopyIgnoreProperty.copy(((Object[])queryList.get(i))[4], emDTO);
/*  71 */       CopyIgnoreProperty.copy(((Object[])queryList.get(i))[5], emDTO);
/*  72 */       dtolst.add(emDTO);
/*     */     } 
/*  74 */     return dtolst;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save(QueryExpMasterDTO qemDTO) throws AppException {
/*  84 */     JSONArray jList = JSONArray.fromObject(qemDTO.getGrid1Data());
/*  85 */     for (int i = 0; i < jList.size(); i++) {
/*  86 */       JSONObject jObj = jList.getJSONObject(i);
/*  87 */       boolean checked = jObj.getBoolean("check");
/*  88 */       if (checked) {
/*  89 */         HBSession sess = HBUtil.getHBSession();
/*  90 */         List<Kc25> kc25List = sess.createQuery("from Kc25 where aaz216=:aaz216").setLong("aaz216", jObj.getLong("aaz216")).list();
/*  91 */         Kc25 kc25 = kc25List.get(0);
/*     */         
/*  93 */         Connection conn = HBUtil.getHBSession().connection();
/*     */         
/*     */         try {
/*  96 */           CallableStatement proc = conn.prepareCall("{ call SIM_MEDICARE.P_ReimburseReturn(?,?,?,?) }");
/*     */           
/*  98 */           proc.setLong(1, kc25.getAaz216().longValue());
/*  99 */           proc.setLong(2, kc25.getAae283().longValue());
/* 100 */           proc.registerOutParameter(3, 4);
/* 101 */           proc.registerOutParameter(4, 12);
/* 102 */           proc.execute();
/* 103 */           Integer retcode = Integer.valueOf(proc.getInt(3));
/* 104 */           if (retcode.intValue() < 0) {
/* 105 */             throw new AppException(proc.getString(4));
/*     */           }
/* 107 */         } catch (SQLException e) {
/* 108 */           throw new AppException(e.toString());
/*     */         } 
/*     */       } 
/*     */     } 
/* 112 */     return null;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\reimburseexpensemgmt\bs\ReimburseBackoutEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
