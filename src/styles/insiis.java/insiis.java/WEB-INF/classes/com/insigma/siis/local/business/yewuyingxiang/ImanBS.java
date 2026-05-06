/*     */ package WEB.com.insigma.siis.local.business.yewuyingxiang;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.cap.businesssys.util.HttpConnection;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Ea50;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Ea51;
/*     */ import com.insigma.siis.local.business.yewuyingxiang.ImanDTO;
/*     */ import com.insigma.siis.local.business.yewuyingxiang.ImanListDTO;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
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
/*     */ public class ImanBS
/*     */ {
/*     */   public ImanDTO getImanAcceptNo(String businessType) {
/*  27 */     ImanDTO imandto = new ImanDTO();
/*     */     try {
/*  29 */       JSONObject js = new JSONObject();
/*  30 */       js.put("businessType", businessType);
/*  31 */       String param = js.toString();
/*  32 */       Map<String, String> params = new HashMap<String, String>();
/*  33 */       params.put("param", param);
/*  34 */       HBSession session = HBUtil.getHBSession();
/*  35 */       String queryString = "select aaa005 from aa01 where aaa001 = 'IMAN_SYS_ADDR'";
/*  36 */       String IMAN_SYS_ADDR = (String)session.createSQLQuery(queryString).uniqueResult();
/*  37 */       String url = String.valueOf(IMAN_SYS_ADDR) + "/BusinessAction.do?method=accept";
/*  38 */       HttpConnection con = new HttpConnection();
/*  39 */       imandto.setReturn_ImanSYSADD(IMAN_SYS_ADDR);
/*  40 */       con.doPost(url, params, "GBK");
/*  41 */       String res = con.getResponseText("GBK");
/*  42 */       JSONObject jsObject = JSONObject.fromObject(res);
/*  43 */       JSONObject jSONObject1 = jsObject;
/*  44 */       String messageCode = jSONObject1.get("messageCode").toString();
/*  45 */       if ("1".equals(messageCode)) {
/*  46 */         imandto.setReturn_messageCode(jSONObject1.get("messageCode").toString());
/*  47 */         imandto.setReturn_mainMessage(jSONObject1.get("mainMessage").toString());
/*  48 */         imandto.setReturn_detailMessage(jSONObject1.get("detailMessage").toString());
/*     */       } 
/*     */       
/*  51 */       String resdata = jSONObject1.get("data").toString();
/*  52 */       imandto.setReturn_data(jSONObject1.get("data").toString());
/*  53 */       Map<String, String> m = new HashMap<String, String>();
/*  54 */       resdata.substring(1, resdata.length() - 1);
/*  55 */       String[] kvs = resdata.split(",");
/*  56 */       m.put(kvs[0].substring(2, kvs[0].indexOf(":") - 1), kvs[0].substring(kvs[0].indexOf(":") + 2, kvs[0].length() - 2));
/*  57 */       imandto.setReturn_acceptNO(((String)m.get("acceptNO")).toString());
/*     */     }
/*  59 */     catch (Exception e) {
/*  60 */       imandto.setReturn_messageCode("1");
/*  61 */       imandto.setReturn_detailMessage("鑾峰彇涓氬姟褰卞儚鍙楃悊鍙峰け璐ワ紒璇疯仈绯荤郴缁熷紑鍙戝晢锛?);
/*     */     } 
/*  63 */     return imandto;
/*     */   }
/*     */ 
/*     */   
/*     */   public ImanDTO GetImageList(String businessType, String acceptNO) {
/*  68 */     ImanDTO imandto = new ImanDTO();
/*  69 */     HBSession session = HBUtil.getHBSession();
/*  70 */     String queryString = "select aaa005 from aa01 where aaa001 = 'IMAN_SYS_ADDR'";
/*  71 */     String ImanSYSADD = (String)session.createSQLQuery(queryString)
/*  72 */       .uniqueResult();
/*     */     try {
/*  74 */       JSONObject js = new JSONObject();
/*     */       
/*  76 */       js.put("noType", "1");
/*  77 */       js.put("businessType", businessType.toString());
/*  78 */       js.put("number", "'A2000100001378'");
/*  79 */       js.put("operator", "admin");
/*  80 */       String param = js.toString();
/*     */       
/*  82 */       Map<String, String> params = new HashMap<String, String>();
/*  83 */       params.put("param", param);
/*  84 */       HttpConnection imageViewcon = new HttpConnection();
/*  85 */       imageViewcon.doPost(String.valueOf(ImanSYSADD) + "/ImageAction.do?method=imageView", params, "GBK");
/*     */       
/*  87 */       String res = imageViewcon.getResponseText("GBK");
/*  88 */       JSONObject jsObject = JSONObject.fromObject(res);
/*  89 */       JSONObject jSONObject1 = jsObject;
/*  90 */       String messageCode = jSONObject1.get("messageCode").toString();
/*  91 */       if ("1".equals(messageCode)) {
/*  92 */         imandto.setReturn_messageCode(jSONObject1.get("messageCode").toString());
/*  93 */         imandto.setReturn_mainMessage(jSONObject1.get("mainMessage").toString());
/*  94 */         imandto.setReturn_detailMessage(jSONObject1.get("detailMessage").toString());
/*     */       } 
/*     */       
/*  97 */       String resdata = jSONObject1.get("data").toString();
/*  98 */       imandto.setReturn_data(jSONObject1.get("data").toString());
/*  99 */       Map<String, String> m = new HashMap<String, String>();
/* 100 */       resdata.substring(1, resdata.length() - 1);
/* 101 */       String[] kvs = resdata.split(",");
/* 102 */       for (int i = 0; i < kvs.length - 1; i++) {
/* 103 */         m.put(kvs[i].substring(2, kvs[i].indexOf(":") - 1), kvs[i].substring(kvs[i].indexOf(":") + 2, kvs[i].length() - 2));
/*     */       }
/* 105 */       imandto.setReturn_ImageList(((String)m.get("list")).toString());
/* 106 */     } catch (Exception e) {
/* 107 */       imandto.setReturn_data("1");
/* 108 */       imandto.setReturn_detailMessage("鑾峰彇涓氬姟褰卞儚鍙楃悊鍙峰け璐ワ紒璇疯仈绯荤郴缁熷紑鍙戝晢锛?);
/*     */     } 
/* 110 */     return imandto;
/*     */   }
/*     */   
/*     */   public List<ImanListDTO> getImanList(Long opseno, String aaa121) throws AppException {
/* 114 */     HBSession sess = HBUtil.getHBSession();
/* 115 */     StringBuffer sb = new StringBuffer();
/* 116 */     sb.append("select  a.eaz280, a.eaz281, a.eaz421,(select trim(aaa005) from aa01 where aaa001='IMAN_SYS_ADDR') ||  a.eaz348  eaz348 ,");
/* 117 */     sb.append(" c.eaz347 eaz347,b.eaz290 eaz290,c.eaz340 ");
/* 118 */     sb.append(" from ez28 a, ez29 b, ez34 c ");
/* 119 */     sb.append(" where a.eaz281 = b.eaz281 and b.eaz340 = c.eaz340 and c.eaz346 = '1' ");
/* 120 */     sb.append(" and b.eaz281 IN(select b.acceptno from  ");
/* 121 */     sb.append(" ea50 b where b.ekc001=" + opseno + ")");
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 126 */     List<?> list = sess.createSQLQuery(sb.toString()).list();
/* 127 */     List<ImanListDTO> imanlist = new ArrayList<ImanListDTO>();
/* 128 */     if (list.size() == 0) {
/* 129 */       throw new AppException("鏈煡璇㈠埌涓氬姟褰卞儚璁板綍锛?);
/*     */     }
/* 131 */     Iterator<?> it = list.iterator();
/* 132 */     while (it.hasNext()) {
/* 133 */       Object[] obj = (Object[])it.next();
/* 134 */       ImanListDTO ildto = new ImanListDTO();
/* 135 */       ildto.setEaz280(Long.valueOf(obj[0].toString()));
/* 136 */       ildto.setEaz281(obj[1].toString());
/* 137 */       ildto.setEaz421(obj[2].toString());
/* 138 */       ildto.setEaz348(obj[3].toString());
/* 139 */       ildto.setEaz347(obj[4].toString());
/* 140 */       ildto.setEaz290(Long.valueOf(obj[5].toString()));
/* 141 */       ildto.setEaz340(Long.valueOf(obj[6].toString()));
/* 142 */       imanlist.add(ildto);
/* 143 */       System.out.println(String.valueOf(ildto.getEaz348()) + ildto.getEaz347());
/*     */     } 
/*     */     
/* 146 */     return imanlist;
/*     */   }
/*     */ 
/*     */   
/*     */   public void saveEa51(HBSession sess, Long aaz308, Long aaz002, String aaa121, Long ekc001, Long aac001) throws AppException {
/* 151 */     Ea51 ea51 = new Ea51();
/* 152 */     ea51.setAaz308(aaz308);
/* 153 */     ea51.setAaz002(aaz002);
/* 154 */     ea51.setAaa121(aaa121);
/* 155 */     ea51.setEkc001(ekc001);
/* 156 */     ea51.setAae036(HBUtil.getSysdate());
/* 157 */     ea51.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 158 */     ea51.setAac001(aac001);
/* 159 */     sess.save(ea51);
/* 160 */     sess.flush();
/*     */   }
/*     */ 
/*     */   
/*     */   public void saveEa50(HBSession sess, Long ekc001, String acceptno) throws AppException {
/* 165 */     Ea50 ea50 = new Ea50();
/* 166 */     ea50.setEkc001(ekc001);
/* 167 */     ea50.setAcceptno(acceptno);
/* 168 */     sess.save(ea50);
/* 169 */     sess.flush();
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\yewuyingxiang\ImanBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
