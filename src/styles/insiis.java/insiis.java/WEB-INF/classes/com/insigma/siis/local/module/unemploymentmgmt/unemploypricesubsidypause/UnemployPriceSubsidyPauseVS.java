/*    */ package WEB.com.insigma.siis.local.module.unemploymentmgmt.unemploypricesubsidypause;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*    */ import com.insigma.siis.local.business.unemployment.bs.UnemployPriceSubsidyPauseBS;
/*    */ import com.insigma.siis.local.business.unemployment.bs.UnemployPriceSubsidyPauseDTO;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class UnemployPriceSubsidyPauseVS
/*    */   extends VSSupport
/*    */ {
/*    */   public String searchStreet(String aae011) throws AppException {
/* 35 */     return (new UnemployPriceSubsidyPauseBS()).searchStreet(aae011);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public List<UnemployPriceSubsidyPauseDTO> retrivePerson(Long aae002, String eab009, String eab030) throws AppException {
/* 45 */     return (new UnemployPriceSubsidyPauseBS()).retrivePerson(aae002, eab009, eab030);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(UnemployPriceSubsidyPauseDTO unemploypricesubsidypauseDTO1) throws AppException {
/* 55 */     Long aaz002 = BusinessLogBS.initializeBusLog("J10012", "2");
/*    */     
/* 57 */     List<UnemployPriceSubsidyPauseDTO> UnemployPriceSubsidyPauseDTOlist = new ArrayList<UnemployPriceSubsidyPauseDTO>();
/* 58 */     JSONArray jsonArray = JSONArray.fromObject(unemploypricesubsidypauseDTO1.getGridAac001Data());
/* 59 */     UnemployPriceSubsidyPauseBS bs = new UnemployPriceSubsidyPauseBS();
/* 60 */     for (int i = 0; i < jsonArray.size(); i++) {
/* 61 */       JSONObject jObj = jsonArray.getJSONObject(i);
/* 62 */       Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "JCB6");
/* 63 */       Long aac001 = Long.valueOf(jObj.getString("aac001"));
/* 64 */       Long aae002 = Long.valueOf(jObj.getString("aae002"));
/* 65 */       Long aaz159 = bs.retriveAaz159(aac001);
/* 66 */       UnemployPriceSubsidyPauseDTO unemploypricesubsidypauseDTO = new UnemployPriceSubsidyPauseDTO();
/* 67 */       unemploypricesubsidypauseDTO.setAac001(aac001);
/* 68 */       unemploypricesubsidypauseDTO.setAae002(aae002);
/* 69 */       unemploypricesubsidypauseDTO.setAaz002(aaz002);
/* 70 */       unemploypricesubsidypauseDTO.setAaz159(aaz159);
/* 71 */       unemploypricesubsidypauseDTO.setAaz308(aaz308);
/* 72 */       unemploypricesubsidypauseDTO.setEjc016("11");
/* 73 */       UnemployPriceSubsidyPauseDTOlist.add(unemploypricesubsidypauseDTO);
/*    */     } 
/* 75 */     bs.setUnemploypricesubsidypauseDTOlist(UnemployPriceSubsidyPauseDTOlist);
/* 76 */     bs.save();
/* 77 */     AuditManager.addAudit(aaz002);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {
/* 85 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/*    */ 
/*    */ 
/*    */     
/* 99 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\modul\\unemploymentmgm\\unemploypricesubsidypause\UnemployPriceSubsidyPauseVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
