/*    */ package WEB.com.insigma.siis.local.module.financemgmt.fundtransinalter;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.finance.bs.Ad54DTO;
/*    */ import com.insigma.siis.local.business.finance.bs.Ad55DTO;
/*    */ import com.insigma.siis.local.business.finance.bs.Ad91DTO;
/*    */ import com.insigma.siis.local.business.finance.bs.FundTransinAlterBS;
/*    */ import com.insigma.siis.local.business.finance.bs.FundTransinAlterDTO;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import net.sf.json.JSONArray;
/*    */ import net.sf.json.JSONObject;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class FundTransinAlterVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<Ad54DTO> getAd54Info(String aaa121, String sd, String ed, Double ead041, String aac003, String aae135, Double ead041new, String ead138) throws AppException {
/* 26 */     return (new FundTransinAlterBS()).getAd54Info(aaa121, sd, ed, ead041, aac003, aae135, ead041new, ead138);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public List<Ad55DTO> getAd55Info(Long aaz308) throws AppException {
/* 32 */     return (new FundTransinAlterBS()).getAd55Info(aaz308);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public List<Ad91DTO> getPersonName(String aae140, Long aaz001, Long ead014, Long aae002, String ead131, String ead138, String aae135, String aac003) throws AppException {
/* 45 */     return (new FundTransinAlterBS()).getAd91Name(aae140, aaz001, ead014, aae002, ead131, ead138, aae135, aac003);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(FundTransinAlterDTO dto) throws AppException {
/* 54 */     List<FundTransinAlterDTO> list = new ArrayList<FundTransinAlterDTO>();
/* 55 */     JSONArray jList = JSONArray.fromObject(dto.getAd55ListData());
/* 56 */     for (int i = 0; i < jList.size(); i++) {
/* 57 */       JSONObject jObj = jList.getJSONObject(i);
/* 58 */       FundTransinAlterDTO ad55dto = new FundTransinAlterDTO();
/* 59 */       Boolean checked = Boolean.valueOf(jObj.getBoolean("check"));
/* 60 */       if (checked.booleanValue()) {
/* 61 */         ad55dto.setEad137(Long.valueOf(jObj.getLong("ead137")));
/* 62 */         ad55dto.setAaz308(Long.valueOf(jObj.getLong("aaz308")));
/* 63 */         ad55dto.setAac003(jObj.getString("aac003"));
/* 64 */         ad55dto.setEad041(jObj.getDouble("ead041"));
/* 65 */         ad55dto.setAaa157(jObj.getString("aaa157"));
/* 66 */         ad55dto.setAae135(jObj.getString("aae135"));
/* 67 */         ad55dto.setEad164(jObj.getString("ead164"));
/* 68 */         list.add(ad55dto);
/*    */       } 
/*    */     } 
/* 71 */     FundTransinAlterBS bs = new FundTransinAlterBS();
/* 72 */     bs.setAd55List(list);
/* 73 */     FundTransinAlterDTO ad54dto = new FundTransinAlterDTO();
/* 74 */     ad54dto.setAaz308(dto.getAaz308_s());
/* 75 */     ad54dto.setEad041Ad54(dto.getEad041Ad54());
/* 76 */     bs.setFundTransinAlterDTO(ad54dto);
/* 77 */     bs.save();
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\financemgmt\fundtransinalter\FundTransinAlterVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
