/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.commercialinsurance.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.medicalmgmt.commercialinsurance.entity.Kd24;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.entity.Kc54;
/*     */ import com.insigma.siis.local.module.medicalmgmt.commercialinsuranceverify.ComInsVerifyDTO;
/*     */ import com.insigma.siis.local.module.medicalmgmt.commercialinsuranceverify.ExpenseMasterDTO;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.Connection;
/*     */ import java.sql.SQLException;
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
/*     */ public class ComInsVerifyBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<ExpenseMasterDTO> queryExpMaster(ComInsVerifyDTO qemDTO) throws AppException {
/*  47 */     String sql = new String();
/*  48 */     HBSession sess = HBUtil.getHBSession();
/*  49 */     List<ExpenseMasterDTO> dtolst = new ArrayList<ExpenseMasterDTO>();
/*  50 */     if (!qemDTO.getEac001().equals("")) {
/*  51 */       sql = String.valueOf(sql) + " and c.eac001='" + qemDTO.getEac001().toString() + "'";
/*     */     }
/*  53 */     if (!qemDTO.getAac003().equals("")) {
/*  54 */       sql = String.valueOf(sql) + " and c.aac003='" + qemDTO.getAac003().toString() + "'";
/*     */     }
/*  56 */     if (!qemDTO.getAae135().equals("")) {
/*  57 */       sql = String.valueOf(sql) + " and c.aae135='" + qemDTO.getAae135().toString() + "'";
/*     */     }
/*  59 */     if (!qemDTO.getAke010_str().equals("")) {
/*  60 */       sql = String.valueOf(sql) + " and a.ake010>=" + DateUtil.strDateToNum(qemDTO.getAke010_str()).toString();
/*     */     }
/*  62 */     if (!qemDTO.getAke010_end().equals("")) {
/*  63 */       sql = String.valueOf(sql) + " and a.ake010<=" + DateUtil.strDateToNum(qemDTO.getAke010_end()).toString();
/*     */     }
/*  65 */     if (!qemDTO.getAae015_str().equals("")) {
/*  66 */       sql = String.valueOf(sql) + " and to_number(to_char(b.eaz004,'yyyymmdd'))>=" + DateUtil.strDateToNum(qemDTO.getAae015_str()).toString();
/*     */     }
/*  68 */     if (!qemDTO.getAae015_end().equals("")) {
/*  69 */       sql = String.valueOf(sql) + " and to_number(to_char(b.eaz004,'yyyymmdd'))<=" + DateUtil.strDateToNum(qemDTO.getAae015_end()).toString();
/*     */     }
/*  71 */     if (qemDTO.getAac001() != null) {
/*  72 */       sql = String.valueOf(sql) + " and a.aac001=" + qemDTO.getAac001().toString();
/*     */     }
/*  74 */     else if (qemDTO.getAae016().equals("2")) {
/*  75 */       sql = String.valueOf(sql) + " and a.aka077='2' ";
/*     */     } else {
/*  77 */       sql = String.valueOf(sql) + " and a.aka077='0' ";
/*     */     } 
/*  79 */     sql = " from Kd25 a, Kd24 b, Ac01 c, Operationaudit o, SbdsUserlog s, Kd13 f, Kc54 i  where a.aaz227=b.aaz227 and a.aac001=c.aac001 and o.opseno=s.opseno and o.seno=a.aaz002  and b.ekc001=f.ekc001 and b.eke100=i.eke100(+) and i.aae100(+)='1' and i.aae145(+)!='12' " + 
/*     */ 
/*     */       
/*  82 */       sql + " and b.aae016='" + qemDTO.getAae016() + "'";
/*     */     
/*  84 */     List<?> queryList = sess.createQuery(sql).list();
/*  85 */     if (queryList.isEmpty())
/*  86 */       throw new AppException("鎵句笉鍒扮浉鍏宠褰?); 
/*     */     int i;
/*  88 */     for (i = 0; i < queryList.size(); i++) {
/*  89 */       ExpenseMasterDTO emDTO = new ExpenseMasterDTO();
/*  90 */       if (((Object[])queryList.get(i))[6] != null) {
/*  91 */         CopyIgnoreProperty.copy(((Object[])queryList.get(i))[6], emDTO);
/*     */       }
/*  93 */       CopyIgnoreProperty.copy(((Object[])queryList.get(i))[0], emDTO);
/*  94 */       CopyIgnoreProperty.copy(((Object[])queryList.get(i))[1], emDTO);
/*  95 */       CopyIgnoreProperty.copy(((Object[])queryList.get(i))[2], emDTO);
/*     */       
/*  97 */       CopyIgnoreProperty.copy(((Object[])queryList.get(i))[4], emDTO);
/*  98 */       dtolst.add(emDTO);
/*     */     } 
/* 100 */     for (i = 0; i < dtolst.size(); i++) {
/* 101 */       Query queryAc01 = sess.createQuery("from Ac01 where aac001=:aac001");
/* 102 */       queryAc01.setLong("aac001", ((ExpenseMasterDTO)dtolst.get(i)).getAac001().longValue());
/* 103 */       List<Ac01> ac01List = queryAc01.list();
/* 104 */       ((ExpenseMasterDTO)dtolst.get(i)).setAac003(((Ac01)ac01List.get(0)).getAac003());
/*     */       
/* 106 */       Query queryKd24 = sess.createQuery("from Kd24 where aaz227=:aaz227");
/* 107 */       queryKd24.setLong("aaz227", ((ExpenseMasterDTO)dtolst.get(i)).getAaz227().longValue());
/* 108 */       List<Kd24> kd24List = queryKd24.list();
/* 109 */       ((ExpenseMasterDTO)dtolst.get(i)).setAac003s(((Kd24)kd24List.get(0)).getAac003());
/* 110 */       ((ExpenseMasterDTO)dtolst.get(i)).setAae135s(((Kd24)kd24List.get(0)).getAae135());
/*     */     } 
/*     */     
/* 113 */     for (i = 0; i < dtolst.size(); i++) {
/*     */       
/* 115 */       if (((ExpenseMasterDTO)dtolst.get(i)).getAae145() != null && !((ExpenseMasterDTO)dtolst.get(i)).getAae145().equals("") && (((ExpenseMasterDTO)dtolst.get(i)).getAae145().equals("11") || ((ExpenseMasterDTO)dtolst.get(i)).getAae145().equals("51"))) {
/* 116 */         Query queryKc54 = sess.createQuery("from Kc54 where aae145 in ('11','51') and aac001=:aac001 and aae100='1' order by eaz050");
/* 117 */         queryKc54.setLong("aac001", ((ExpenseMasterDTO)dtolst.get(i)).getAac001().longValue());
/* 118 */         List<Kc54> kc54List = queryKc54.list();
/* 119 */         if (kc54List.size() > 0) {
/* 120 */           ((ExpenseMasterDTO)dtolst.get(i)).setAae008(((Kc54)kc54List.get(0)).getAae008());
/* 121 */           ((ExpenseMasterDTO)dtolst.get(i)).setAae009(((Kc54)kc54List.get(0)).getAae009());
/* 122 */           ((ExpenseMasterDTO)dtolst.get(i)).setAae010(((Kc54)kc54List.get(0)).getAae010());
/* 123 */           if (((Kc54)kc54List.get(0)).getEaz050() == null || ((Kc54)kc54List.get(0)).getEaz050().equals("")) {
/* 124 */             ((ExpenseMasterDTO)dtolst.get(i)).setEaz050("2");
/*     */           } else {
/* 126 */             ((ExpenseMasterDTO)dtolst.get(i)).setEaz050(((Kc54)kc54List.get(0)).getEaz050());
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/* 131 */     return dtolst;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save(ComInsVerifyDTO qemDTO) throws AppException {
/* 140 */     JSONArray jList = JSONArray.fromObject(qemDTO.getGrid1Data());
/* 141 */     for (int i = 0; i < jList.size(); i++) {
/* 142 */       JSONObject jObj = jList.getJSONObject(i);
/* 143 */       boolean checked = jObj.getBoolean("check");
/* 144 */       HBSession sess = HBUtil.getHBSession();
/* 145 */       List<Kd24> kd24List = sess.createQuery(
/* 146 */           "from Kd24 where aaz227=:aaz227 ").setLong("aaz227", 
/* 147 */           jObj.getLong("aaz227")).list();
/* 148 */       if (checked) {
/* 149 */         if (qemDTO.getBiaoji().toString().equals("1")) {
/*     */           
/* 151 */           Integer cwid = null;
/* 152 */           Connection conn = HBUtil.getHBSession().connection();
/*     */           
/*     */           try {
/* 155 */             CallableStatement proc = conn.prepareCall("{ call SIM_MEDICARE.p_Cominsconfirm(?,?,?,?) }");
/*     */             
/* 157 */             proc.setLong(1, jObj.getLong("aaz226"));
/* 158 */             proc.registerOutParameter(2, 4);
/* 159 */             proc.registerOutParameter(3, 4);
/* 160 */             proc.registerOutParameter(4, 12);
/* 161 */             proc.execute();
/* 162 */             cwid = Integer.valueOf(proc.getInt(2));
/* 163 */             Integer retcode = Integer.valueOf(proc.getInt(3));
/* 164 */             if (retcode.intValue() < 0) {
/* 165 */               throw new AppException(proc.getString(4));
/*     */             }
/* 167 */           } catch (SQLException e) {
/* 168 */             throw new AppException(e.toString());
/*     */           } 
/* 170 */           for (int j = 0; j < kd24List.size(); j++) {
/* 171 */             Kd24 kd24 = kd24List.get(j);
/* 172 */             kd24.setEad001(new Long(cwid.intValue()));
/* 173 */             kd24.setAae014(
/* 174 */                 SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 175 */             kd24.setAae015(HBUtil.getSysdate());
/* 176 */             kd24.setAae016("1");
/* 177 */             sess.update(kd24);
/*     */           }
/*     */         
/*     */         } else {
/*     */           
/* 182 */           Connection conn = HBUtil.getHBSession().connection();
/*     */           
/*     */           try {
/* 185 */             CallableStatement proc = conn
/* 186 */               .prepareCall("{ call SIM_MEDICARE.p_Cominsreturn(?,?,?,?) }");
/*     */             
/* 188 */             proc.setDouble(1, jObj.getDouble("aaz226"));
/* 189 */             proc.setString(2, 
/* 190 */                 SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 191 */             proc.registerOutParameter(3, 4);
/* 192 */             proc.registerOutParameter(4, 12);
/* 193 */             proc.execute();
/* 194 */             Integer retcode = Integer.valueOf(proc.getInt(3));
/* 195 */             if (retcode.intValue() < 0) {
/* 196 */               throw new AppException(proc.getString(4));
/*     */             }
/*     */           }
/* 199 */           catch (SQLException e) {
/* 200 */             CallableStatement proc; throw new AppException(proc.toString());
/*     */           } 
/*     */           
/* 203 */           for (int j = 0; j < kd24List.size(); j++) {
/* 204 */             Kd24 kd24 = kd24List.get(j);
/* 205 */             kd24.setAae014(
/* 206 */                 SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 207 */             kd24.setAae015(HBUtil.getSysdate());
/* 208 */             kd24.setAae016("2");
/* 209 */             sess.update(kd24);
/*     */           } 
/*     */         } 
/*     */       }
/*     */     } 
/* 214 */     return null;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\commercialinsurance\bs\ComInsVerifyBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
