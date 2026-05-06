/*     */ package WEB.com.insigma.siis.local.business.civilcheckmgmt.applyinfoaudit;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.cap.businesssys.util.HttpConnection;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.civilmgmt.bs.CivilUtil;
/*     */ import com.insigma.siis.local.business.civilmgmt.bs.HK25DTO;
/*     */ import com.insigma.siis.local.business.civilmgmt.bs.HKC4DTO;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hk20;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.entity.Ywyxdz;
/*     */ import com.insigma.siis.local.business.yewuyingxiang.ImanDTO;
/*     */ import com.insigma.siis.local.business.yewuyingxiang.ImanListDTO;
/*     */ import com.insigma.siis.local.module.civilcheckmgmt.applyinfoaudit.ApplyInfoAuditFormDTO;
/*     */ import java.sql.Connection;
/*     */ import java.sql.PreparedStatement;
/*     */ import java.sql.SQLException;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Map;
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
/*     */ public class ApplyInfoAuditBS
/*     */ {
/*     */   public List<HK25DTO> takeInfo(Long aac001) throws AppException {
/*  43 */     HK25DTO dto = new HK25DTO();
/*  44 */     dto.setFunctionid("'58a58c619cb49c2e657e2797fe1fce18','6d08b47e354ade2512c25bd46888017c'");
/*     */     
/*  46 */     String filter = " and a.aae011 in (select username from sysuser where userid in(" + (new CivilUtil()).filterArea() + 
/*  47 */       ")) and (exists(select 1 from Hk20 where hkc001=a.hkc001 and hkc053='0') or (a.hkc312 ='1' " + 
/*  48 */       "and a.hkc313 ='0' and a.hkc314 ='1' and a.hkc184='2'))";
/*     */     
/*  50 */     return (new CivilUtil()).takeHK20(dto, filter);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(ApplyInfoAuditFormDTO dto) throws AppException {
/*  60 */     HBSession sess = HBUtil.getHBSession();
/*  61 */     Hk20 hk20 = (Hk20)sess.createQuery("from Hk20 where hkc001=" + dto.getHkc001()).uniqueResult();
/*  62 */     if (hk20 == null) {
/*  63 */       throw new AppException("鐢宠淇℃伅涓嶅瓨鍦紒");
/*     */     }
/*  65 */     hk20.setHkc053(dto.getHkc053());
/*  66 */     hk20.setHkc309("0");
/*  67 */     hk20.setHkc037(dto.getHkc037());
/*  68 */     sess.update(hk20);
/*     */     
/*  70 */     CivilUtil cu = new CivilUtil();
/*     */ 
/*     */     
/*  73 */     HK25DTO dto1 = new HK25DTO();
/*  74 */     dto1.setHkc001(dto.getHkc001());
/*  75 */     dto1.setAac001(dto.getAac001());
/*  76 */     dto1.setHkc310("3");
/*  77 */     dto1.setHkc037(dto.getHkc037());
/*  78 */     dto1.setHkc312("1");
/*  79 */     dto1.setHkc313("0");
/*  80 */     dto1.setHkc314("1");
/*  81 */     dto1.setHkc315("鏌ョ湅:queryinfo_z|鍒嗘祦:flowinfo|娴佺▼:loginfo");
/*  82 */     dto1.setHkc316("2");
/*  83 */     dto1.setHkc184(dto.getHkc053());
/*     */     
/*  85 */     HKC4DTO hkc4dto = new HKC4DTO();
/*  86 */     BeanUtil.propertyCopy(dto, hkc4dto);
/*  87 */     hkc4dto.setHkc051("H10001");
/*  88 */     hkc4dto.setHkc184("1");
/*     */ 
/*     */     
/*  91 */     if (dto.getHkc053().equals("3")) {
/*  92 */       String sql1 = "update hk01 set aae100='0' where hkc001=" + dto.getHkc001();
/*     */       
/*  94 */       PreparedStatement pstmt = null;
/*  95 */       Connection conn = sess.connection();
/*     */       try {
/*  97 */         pstmt = conn.prepareStatement(sql1);
/*  98 */         pstmt.execute();
/*  99 */       } catch (SQLException e) {
/* 100 */         throw new AppException(e.getMessage());
/*     */       } finally {
/*     */         try {
/* 103 */           if (pstmt != null) {
/* 104 */             pstmt.close();
/*     */           }
/* 106 */         } catch (Exception exception) {}
/*     */       } 
/*     */ 
/*     */       
/* 110 */       dto1.setHkc313("1");
/* 111 */       hkc4dto.setHkc184("3");
/*     */     } 
/*     */ 
/*     */     
/* 115 */     cu.saveHK25(dto1);
/*     */ 
/*     */     
/* 118 */     cu.changeHkc4(hkc4dto);
/*     */   }
/*     */ 
/*     */   
/*     */   public ImanDTO GetImageList(Long businessType, String acceptNO) {
/* 123 */     ImanDTO imandto = new ImanDTO();
/* 124 */     HBSession session = HBUtil.getHBSession();
/* 125 */     String queryString = "select aaa005 from aa01 where aaa001 = 'IMAN_SYS_ADDR'";
/* 126 */     String ImanSYSADD = (String)session.createSQLQuery(queryString)
/* 127 */       .uniqueResult();
/*     */     try {
/* 129 */       JSONObject js = new JSONObject();
/*     */       
/* 131 */       js.put("noType", "1");
/* 132 */       js.put("businessType", businessType.toString());
/* 133 */       js.put("number", "H1000100001234");
/* 134 */       js.put("operator", "admin");
/* 135 */       String param = js.toString();
/*     */       
/* 137 */       Map<String, String> params = new HashMap<String, String>();
/* 138 */       params.put("param", param);
/* 139 */       HttpConnection imageViewcon = new HttpConnection();
/* 140 */       imageViewcon.doPost(String.valueOf(ImanSYSADD) + "/ImageAction.do?method=imageView", params, "GBK");
/*     */       
/* 142 */       String res = imageViewcon.getResponseText("GBK");
/* 143 */       JSONObject jsObject = JSONObject.fromObject(res);
/* 144 */       JSONObject jSONObject1 = jsObject;
/* 145 */       String messageCode = jSONObject1.get("messageCode").toString();
/* 146 */       if ("1".equals(messageCode)) {
/* 147 */         imandto.setReturn_messageCode(jSONObject1.get("messageCode").toString());
/* 148 */         imandto.setReturn_mainMessage(jSONObject1.get("mainMessage").toString());
/* 149 */         imandto.setReturn_detailMessage(jSONObject1.get("detailMessage").toString());
/*     */       } 
/*     */       
/* 152 */       String resdata = jSONObject1.get("data").toString();
/* 153 */       imandto.setReturn_data(jSONObject1.get("data").toString());
/* 154 */       Map<String, String> m = new HashMap<String, String>();
/* 155 */       resdata.substring(1, resdata.length() - 1);
/* 156 */       String[] kvs = resdata.split(",");
/* 157 */       for (int i = 0; i < kvs.length - 1; i++) {
/* 158 */         m.put(kvs[i].substring(2, kvs[i].indexOf(":") - 1), kvs[i].substring(kvs[i].indexOf(":") + 2, kvs[i].length() - 2));
/*     */       }
/* 160 */       imandto.setReturn_ImageList(((String)m.get("list")).toString());
/* 161 */     } catch (Exception e) {
/* 162 */       imandto.setReturn_data("1");
/* 163 */       imandto.setReturn_detailMessage("鑾峰彇涓氬姟褰卞儚鍙楃悊鍙峰け璐ワ紒璇疯仈绯荤郴缁熷紑鍙戝晢锛?);
/*     */     } 
/* 165 */     return imandto;
/*     */   }
/*     */   
/*     */   public ImanDTO getImanAcceptNo(String businessType) {
/* 169 */     ImanDTO imandto = new ImanDTO();
/*     */     try {
/* 171 */       JSONObject js = new JSONObject();
/* 172 */       js.put("businessType", businessType);
/* 173 */       String param = js.toString();
/* 174 */       Map<String, String> params = new HashMap<String, String>();
/* 175 */       params.put("param", param);
/* 176 */       HBSession session = HBUtil.getHBSession();
/* 177 */       String queryString = "select aaa005 from aa01 where aaa001 = 'IMAN_SYS_ADDR'";
/* 178 */       String IMAN_SYS_ADDR = (String)session.createSQLQuery(queryString).uniqueResult();
/* 179 */       String url = String.valueOf(IMAN_SYS_ADDR) + "/BusinessAction.do?method=accept";
/* 180 */       HttpConnection con = new HttpConnection();
/* 181 */       imandto.setReturn_ImanSYSADD(IMAN_SYS_ADDR);
/* 182 */       con.doPost(url, params, "GBK");
/* 183 */       String res = con.getResponseText("GBK");
/* 184 */       JSONObject jsObject = JSONObject.fromObject(res);
/* 185 */       JSONObject jSONObject1 = jsObject;
/* 186 */       String messageCode = jSONObject1.get("messageCode").toString();
/* 187 */       if ("1".equals(messageCode)) {
/* 188 */         imandto.setReturn_messageCode(jSONObject1.get("messageCode").toString());
/* 189 */         imandto.setReturn_mainMessage(jSONObject1.get("mainMessage").toString());
/* 190 */         imandto.setReturn_detailMessage(jSONObject1.get("detailMessage").toString());
/*     */       } 
/*     */       
/* 193 */       String resdata = jSONObject1.get("data").toString();
/* 194 */       imandto.setReturn_data(jSONObject1.get("data").toString());
/* 195 */       Map<String, String> m = new HashMap<String, String>();
/* 196 */       resdata.substring(1, resdata.length() - 1);
/* 197 */       String[] kvs = resdata.split(",");
/* 198 */       m.put(kvs[0].substring(2, kvs[0].indexOf(":") - 1), kvs[0].substring(kvs[0].indexOf(":") + 2, kvs[0].length() - 2));
/* 199 */       imandto.setReturn_acceptNO(((String)m.get("acceptNO")).toString());
/*     */     }
/* 201 */     catch (Exception e) {
/* 202 */       imandto.setReturn_messageCode("1");
/* 203 */       imandto.setReturn_detailMessage("鑾峰彇涓氬姟褰卞儚鍙楃悊鍙峰け璐ワ紒璇疯仈绯荤郴缁熷紑鍙戝晢锛?);
/*     */     } 
/* 205 */     return imandto;
/*     */   }
/*     */   
/*     */   public List<ImanListDTO> getImanList(Long opseno, String aaa121) throws AppException {
/* 209 */     HBSession sess = HBUtil.getHBSession();
/* 210 */     StringBuffer sb = new StringBuffer();
/* 211 */     String ywyx = null;
/* 212 */     String ywyx1 = null;
/* 213 */     sb.append("select  a.eaz280, a.eaz281, a.eaz421,(select trim(aaa005) from aa01 where aaa001='IMAN_SYS_ADDR') ||  a.eaz348  eaz348 ,");
/* 214 */     sb.append(" c.eaz347 eaz347,b.eaz290 eaz290,c.eaz340 ");
/* 215 */     sb.append(" from ez28 a, ez29 b, ez34 c ");
/* 216 */     sb.append(" where a.eaz281 = b.eaz281 and b.eaz340 = c.eaz340 and c.eaz346 = '1' ");
/* 217 */     sb.append(" and b.eaz281 IN(select b.acceptno from  ");
/* 218 */     sb.append(" ea50 b where b.ekc001=" + opseno + ")");
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 223 */     List<?> list = sess.createSQLQuery(sb.toString()).list();
/* 224 */     List<ImanListDTO> imanlist = new ArrayList<ImanListDTO>();
/* 225 */     if (list.size() == 0) {
/* 226 */       throw new AppException("鏈煡璇㈠埌涓氬姟褰卞儚璁板綍锛?);
/*     */     }
/* 228 */     Iterator<?> it = list.iterator();
/* 229 */     while (it.hasNext()) {
/* 230 */       Object[] obj = (Object[])it.next();
/* 231 */       ImanListDTO ildto = new ImanListDTO();
/* 232 */       ildto.setEaz280(Long.valueOf(obj[0].toString()));
/* 233 */       ildto.setEaz281(obj[1].toString());
/* 234 */       ildto.setEaz421(obj[2].toString());
/* 235 */       ildto.setEaz348(obj[3].toString());
/* 236 */       ildto.setEaz347(obj[4].toString());
/* 237 */       ildto.setEaz290(Long.valueOf(obj[5].toString()));
/* 238 */       ildto.setEaz340(Long.valueOf(obj[6].toString()));
/* 239 */       imanlist.add(ildto);
/* 240 */       System.out.println(String.valueOf(ildto.getEaz348()) + ildto.getEaz347());
/* 241 */       if (ywyx == null) {
/* 242 */         ywyx = "../upload/mz" + ildto.getEaz348().substring(23) + ildto.getEaz347();
/* 243 */         ywyx1 = String.valueOf(ildto.getEaz348()) + ildto.getEaz347(); continue;
/*     */       } 
/* 245 */       ywyx = String.valueOf(ywyx) + "," + "../upload/mz" + ildto.getEaz348().substring(23) + ildto.getEaz347();
/* 246 */       ywyx1 = String.valueOf(ywyx1) + "," + ildto.getEaz348() + ildto.getEaz347();
/*     */     } 
/*     */     
/* 249 */     if (ywyx != null && ywyx1 != null) {
/* 250 */       Ywyxdz Ywyxdz = (Ywyxdz)sess.createQuery("from Ywyxdz a where ekc001=" + opseno).uniqueResult();
/* 251 */       if (Ywyxdz == null) {
/* 252 */         Ywyxdz ywyxdz = new Ywyxdz();
/* 253 */         ywyxdz.setEkc001(opseno);
/* 254 */         ywyxdz.setYwyx(ywyx);
/* 255 */         ywyxdz.setYwyxdz(ywyx1);
/* 256 */         sess.save(ywyxdz);
/* 257 */         sess.flush();
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 262 */     return imanlist;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\civilcheckmgmt\applyinfoaudit\ApplyInfoAuditBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
