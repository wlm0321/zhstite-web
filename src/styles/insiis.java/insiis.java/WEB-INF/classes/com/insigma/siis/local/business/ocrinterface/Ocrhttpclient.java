/*     */ package WEB.com.insigma.siis.local.business.ocrinterface;
/*     */ 
/*     */ import com.alibaba.fastjson.JSON;
/*     */ import com.alibaba.fastjson.JSONArray;
/*     */ import com.alibaba.fastjson.JSONObject;
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.siis.local.business.ocrinterface.HttpUtil;
/*     */ import com.insigma.siis.local.business.ocrinterface.MD5Helper;
/*     */ import com.insigma.siis.local.business.ocrinterface.OcrUtil;
/*     */ import com.insigma.siis.local.business.ocrinterface.ocrdto;
/*     */ import java.text.DecimalFormat;
/*     */ import java.util.ArrayList;
/*     */ 
/*     */ public class Ocrhttpclient {
/*     */   public ArrayList<ocrdto> getBedExpenseDetail(String zyffp, String pagesize) throws Exception {
/*  16 */     JSONObject paramJson = null;
/*  17 */     ArrayList<ocrdto> list = new ArrayList();
/*  18 */     JSONObject responseJson = null;
/*  19 */     String retJsonData = "";
/*  20 */     String sign = new String("");
/*  21 */     Integer totalpage = Integer.valueOf(0);
/*  22 */     paramJson = new JSONObject(true);
/*  23 */     paramJson.put("zyfph", zyffp);
/*  24 */     paramJson.put("pageNo", "1");
/*  25 */     paramJson.put("pageSize", pagesize);
/*  26 */     String postjson = paramJson.toString();
/*  27 */     System.out.println(postjson);
/*     */     
/*  29 */     sign = MD5Helper.getMD5(String.valueOf(OcrUtil.POST_URL) + postjson + OcrUtil.appSecret);
/*     */     
/*  31 */     retJsonData = (new HttpUtil()).postJson(OcrUtil.POST_URL, sign, OcrUtil.appKey, paramJson);
/*     */     
/*  33 */     System.out.println(retJsonData);
/*     */     
/*  35 */     responseJson = JSON.parseObject(retJsonData);
/*  36 */     String status = responseJson.getString("status");
/*  37 */     if ("1".equals(status)) {
/*  38 */       String data = responseJson.getString("data");
/*  39 */       JSONObject datajson = new JSONObject(true);
/*  40 */       datajson = JSON.parseObject(data);
/*  41 */       String listdata = datajson.getString("list");
/*  42 */       String totalcount = datajson.getString("totalCount");
/*  43 */       Double totalpage1 = Double.valueOf(Math.ceil(Double.parseDouble(totalcount) / Double.parseDouble(pagesize)));
/*     */       
/*  45 */       totalpage = Integer.valueOf(Integer.parseInt((new DecimalFormat("0")).format(totalpage1)));
/*     */       
/*  47 */       JSONArray jsonArray = JSONArray.parseArray(listdata);
/*  48 */       for (int j = 0; j < jsonArray.size(); j++) {
/*  49 */         JSONObject jsonObj = jsonArray.getJSONObject(j);
/*  50 */         ocrdto dto = new ocrdto();
/*  51 */         dto.setAke002(jsonObj.getString("ake002"));
/*  52 */         dto.setAke001(jsonObj.getString("ake001"));
/*  53 */         dto.setAka068(jsonObj.getString("aka068"));
/*  54 */         dto.setAkc226(jsonObj.getString("akc226"));
/*  55 */         dto.setAae019(jsonObj.getString("aae019"));
/*  56 */         dto.setZfbl(jsonObj.getString("zfbl"));
/*  57 */         dto.setAaz231(jsonObj.getString("aaz231"));
/*  58 */         dto.setAka063(jsonObj.getString("aka063"));
/*  59 */         dto.setAka065(jsonObj.getString("aka065"));
/*  60 */         dto.setAke003(jsonObj.getString("ake003"));
/*  61 */         dto.setXj(jsonObj.getString("xj"));
/*  62 */         list.add(dto);
/*     */       } 
/*     */     } else {
/*     */       
/*  66 */       String message = responseJson.getString("message");
/*  67 */       throw new AppException(message);
/*     */     } 
/*     */     
/*  70 */     for (int i = 2; i <= totalpage.intValue(); i++) {
/*  71 */       paramJson.remove("zyfph");
/*  72 */       paramJson.remove("pageNo");
/*  73 */       paramJson.remove("pageSize");
/*     */ 
/*     */       
/*  76 */       paramJson.put("zyfph", zyffp);
/*  77 */       paramJson.put("pageNo", Integer.valueOf(i));
/*  78 */       paramJson.put("pageSize", pagesize);
/*     */       
/*  80 */       System.out.println(paramJson.toString());
/*     */       
/*  82 */       sign = MD5Helper.getMD5(String.valueOf(OcrUtil.POST_URL) + paramJson.toString() + OcrUtil.appSecret);
/*     */       
/*  84 */       retJsonData = (new HttpUtil()).postJson(OcrUtil.POST_URL, sign, OcrUtil.appKey, paramJson);
/*     */       
/*  86 */       System.out.println(retJsonData);
/*     */       
/*  88 */       responseJson = JSON.parseObject(retJsonData);
/*  89 */       status = responseJson.getString("status");
/*  90 */       if ("1".equals(status)) {
/*  91 */         String data = responseJson.getString("data");
/*  92 */         JSONObject datajson = new JSONObject(true);
/*  93 */         datajson = JSON.parseObject(data);
/*  94 */         String listdata = datajson.getString("list");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 100 */         JSONArray jsonArray = JSONArray.parseArray(listdata);
/* 101 */         for (int j = 0; j < jsonArray.size(); j++) {
/* 102 */           JSONObject jsonObj = jsonArray.getJSONObject(j);
/* 103 */           ocrdto dto = new ocrdto();
/* 104 */           dto.setAke002(jsonObj.getString("ake002"));
/* 105 */           dto.setAke001(jsonObj.getString("ake001"));
/* 106 */           dto.setAka068(jsonObj.getString("aka068"));
/* 107 */           dto.setAkc226(jsonObj.getString("akc226"));
/* 108 */           dto.setAae019(jsonObj.getString("aae019"));
/* 109 */           dto.setZfbl(jsonObj.getString("zfbl"));
/* 110 */           dto.setAaz231(jsonObj.getString("aaz231"));
/* 111 */           dto.setAka063(jsonObj.getString("aka063"));
/* 112 */           dto.setAka065(jsonObj.getString("aka065"));
/* 113 */           dto.setAke003(jsonObj.getString("ake003"));
/* 114 */           dto.setXj(jsonObj.getString("xj"));
/* 115 */           list.add(dto);
/*     */         } 
/*     */       } else {
/*     */         
/* 119 */         String message = responseJson.getString("message");
/* 120 */         throw new AppException(message);
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 127 */     return list;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\ocrinterface\Ocrhttpclient.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
