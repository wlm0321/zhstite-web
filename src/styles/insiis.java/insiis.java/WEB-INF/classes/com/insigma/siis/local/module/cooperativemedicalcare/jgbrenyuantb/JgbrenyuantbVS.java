/*     */ package WEB.com.insigma.siis.local.module.cooperativemedicalcare.jgbrenyuantb;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.module.cooperativemedicalcare.jgbrenyuantb.JgbrenyuantbDTO;
/*     */ import com.insigma.siis.local.module.cooperativemedicalcare.jgbrenyuantb.JgbrenyuantbForm;
/*     */ import com.insigma.siis.local.module.cooperativemedicalcare.shuihaochaxun.shuihaochaxunVS;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.Connection;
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
/*     */ public class JgbrenyuantbVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<Object> getList(String aab030, String aab069, String aac147, String aab998) throws AppException {
/*  34 */     shuihaochaxunVS tb = new shuihaochaxunVS();
/*  35 */     tb.tb(aab030, aab998, aac147);
/*  36 */     String sql = "select c.aac003, c.aac147, b.aab069, (select AAE180    from JGB_SV_AC04   WHERE AAZ189 = (select MAX(AAZ189)                     from JGB_SV_AC04                    WHERE AAC001 = c.aac001                      AND AAE140 = '120')) aae180,  c.aac001, a.aab001, a.aab030  from JGB_SV_AB01 a, JGB_SV_AE10 b, JGB_SV_AC01 c, JGB_SV_AC20 d  where a.aab001 = b.aaz001  and c.aac001 = d.aac001  and d.aae140 = '120'  and a.aab001 = d.aab001  and d.aac031 = '1' ";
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
/*  54 */     if (!"".equals(aab030) && aab030 != null) {
/*  55 */       sql = String.valueOf(sql) + "and a.aab030 ='" + aab030 + "' ";
/*     */     }
/*  57 */     if (!"".equals(aac147) && aac147 != null) {
/*  58 */       sql = String.valueOf(sql) + "and c.aac147 ='" + aac147 + "' ";
/*     */     }
/*  60 */     if (!"".equals(aab069) && aab069 != null) {
/*  61 */       sql = String.valueOf(sql) + "and b.aab069 ='" + aab069 + "' ";
/*     */     }
/*  63 */     if (!"".equals(aab998) && aab998 != null) {
/*  64 */       sql = String.valueOf(sql) + "and a.aab999 ='" + aab998 + "' ";
/*     */     }
/*     */     
/*  67 */     HBSession sess = HBUtil.getHBSession();
/*     */ 
/*     */     
/*  70 */     List<Object> quert = sess.createSQLQuery(sql).list();
/*     */ 
/*     */     
/*  73 */     return quert;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public List<JgbrenyuantbDTO> checkpiliang(String gridData) throws AppException {
/*  79 */     List<JgbrenyuantbDTO> batchList = new ArrayList<JgbrenyuantbDTO>();
/*  80 */     JSONArray ac01List = JSONArray.fromObject(gridData);
/*  81 */     System.out.print(ac01List.size());
/*  82 */     for (int i = 0; i < ac01List.size(); i++) {
/*  83 */       JSONObject jObj = ac01List.getJSONObject(i);
/*  84 */       if (jObj.getBoolean("check")) {
/*     */         
/*  86 */         JgbrenyuantbDTO dto = new JgbrenyuantbDTO();
/*  87 */         dto.setCheck(Boolean.valueOf(true));
/*  88 */         dto.setAac003(jObj.getString("aac003"));
/*  89 */         dto.setAac147(jObj.getString("aac147"));
/*  90 */         dto.setAab069(jObj.getString("aab069"));
/*  91 */         dto.setAae180(jObj.getString("aae180"));
/*  92 */         dto.setAac001(jObj.getString("aac001"));
/*  93 */         dto.setAab001(jObj.getString("aab001"));
/*  94 */         dto.setAab030(jObj.getString("aab030_"));
/*  95 */         batchList.add(dto);
/*     */       } 
/*     */     } 
/*  98 */     PersonPublicBS personPublicBS = new PersonPublicBS();
/*  99 */     for (int j = 0; j < batchList.size(); j++) {
/*     */ 
/*     */       
/* 102 */       Query query = HBUtil.getHBSession().createQuery("from Ac01 a where a.aae135=:aae135");
/* 103 */       query.setString("aae135", ((JgbrenyuantbDTO)batchList.get(j)).getAac147().trim());
/* 104 */       List<Ac01> ac01Lst = query.list();
/* 105 */       if (ac01Lst.size() > 1) {
/* 106 */         ((JgbrenyuantbDTO)batchList.get(j)).setCheck(Boolean.valueOf(false));
/* 107 */         ((JgbrenyuantbDTO)batchList.get(j)).setBeizhu("璇ヨ韩浠借瘉涓嬪湪浜旈櫓绯荤粺瀛樺湪澶氭潯淇℃伅");
/*     */       
/*     */       }
/* 110 */       else if (ac01Lst.size() == 1) {
/* 111 */         if (!((JgbrenyuantbDTO)batchList.get(j)).getAac003().equals(((Ac01)ac01Lst.get(0)).getAac003())) {
/* 112 */           ((JgbrenyuantbDTO)batchList.get(j)).setBeizhu("璇ヨ韩浠借瘉涓嬬殑濮撳悕涓庝簲闄╃郴缁熶笉涓€鑷?);
/*     */         }
/* 114 */       } else if (ac01Lst.size() == 0) {
/* 115 */         ((JgbrenyuantbDTO)batchList.get(j)).setBeizhu("浜旈櫓绯荤粺鏃犺浜哄憳淇℃伅");
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 123 */     return batchList;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String save(JgbrenyuantbForm form) throws AppException {
/* 129 */     int zs = 0;
/* 130 */     int success = 0;
/* 131 */     int failure = 0;
/* 132 */     String msg = "";
/* 133 */     HBSession session = HBUtil.getHBSession();
/* 134 */     Connection connection = session.connection();
/* 135 */     JSONArray jList = JSONArray.fromObject(form.getSaveData());
/* 136 */     CallableStatement proc = null;
/* 137 */     for (int i = 0; i < jList.size(); i++) {
/* 138 */       JSONObject jObj = jList.getJSONObject(i);
/*     */       
/*     */       try {
/* 141 */         proc = connection.prepareCall("{ call Sbp_Jgb_Interface_jx.p_SaveMain(?,?,?,?,?,?) }");
/* 142 */         proc.setString(1, jObj.getString("aab030_"));
/* 143 */         proc.setString(2, jObj.getString("aac147"));
/* 144 */         proc.setString(3, jObj.getString("aac003"));
/* 145 */         proc.setString(4, "2");
/* 146 */         proc.registerOutParameter(5, 4);
/* 147 */         proc.registerOutParameter(6, 12);
/* 148 */         proc.execute();
/* 149 */         Integer ret = Integer.valueOf(proc.getInt(5));
/* 150 */         msg = proc.getString(6);
/* 151 */         if (ret.intValue() < 0) {
/* 152 */           failure++;
/*     */         } else {
/* 154 */           success++;
/*     */         } 
/* 156 */         zs++;
/* 157 */       } catch (Exception e) {
/* 158 */         throw new AppException(msg, e);
/*     */       } finally {
/*     */         
/*     */         try {
/* 162 */           if (proc != null) {
/* 163 */             proc.close();
/* 164 */             proc = null;
/*     */           }
/*     */         
/* 167 */         } catch (Exception e) {
/* 168 */           System.out.println(e);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 173 */     String result = "鏈鎵归噺鎿嶄綔鍏? + zs + "绗旓紝鍏朵腑鎴愬姛" + success + "绗旓紝澶辫触" + failure + "绗?;
/* 174 */     return result;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\cooperativemedicalcare\jgbrenyuantb\JgbrenyuantbVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
