/*    */ package WEB.com.insigma.siis.local.module.suburbiamgmt.suburbiainsure222;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.suburbiamgmt.bs.SuburbiaInsure222BS;
/*    */ import com.insigma.siis.local.business.suburbiamgmt.bs.SuburbiaInsure222DTO;
/*    */ import com.insigma.siis.local.module.suburbiamgmt.suburbiainsure222.SuburbiaInsure222FormDTO;
/*    */ import com.insigma.siis.local.util.DateUtil;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import net.sf.json.JSONArray;
/*    */ import net.sf.json.JSONObject;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class SuburbiaInsure222VS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<SuburbiaInsure222DTO> getins222Info(Long aac001) throws AppException {
/* 22 */     SuburbiaInsure222BS bs = new SuburbiaInsure222BS();
/* 23 */     return bs.getins222Info(aac001);
/*    */   }
/*    */   
/*    */   public int calc(Long aae007, Long aae008) throws AppException {
/* 27 */     if (aae007 != null && aae007.longValue() != 0L && aae008 != null && aae008.longValue() != 0L) {
/*    */       try {
/* 29 */         DateUtil.compactStringToDate(aae007 + "01");
/* 30 */       } catch (Exception e) {
/* 31 */         throw new AppException("寮€濮嬪勾鏈堣緭鍏ユ椂闂存湁璇紒");
/*    */       } 
/*    */       try {
/* 34 */         DateUtil.compactStringToDate(aae008 + "01");
/* 35 */       } catch (Exception e) {
/* 36 */         throw new AppException("缁撴潫骞存湀杈撳叆鏃堕棿鏈夎锛?);
/*    */       } 
/* 38 */       return DateUtil.monthsBetween(aae007.intValue(), aae008.intValue()) + 1;
/*    */     } 
/* 40 */     return 0;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(SuburbiaInsure222FormDTO dto) throws AppException {
/* 46 */     Long aaz002 = BusinessLogBS.initializeBusLog("T20024", "2");
/* 47 */     JSONArray jsonArray = JSONArray.fromObject(dto.getGridData());
/* 48 */     List<SuburbiaInsure222DTO> elementLst = new ArrayList<SuburbiaInsure222DTO>();
/* 49 */     for (int i = 0; i < jsonArray.size(); i++) {
/* 50 */       JSONObject jObj = jsonArray.getJSONObject(i);
/* 51 */       SuburbiaInsure222DTO ins222dto = new SuburbiaInsure222DTO();
/* 52 */       ins222dto.setAaz002(aaz002);
/* 53 */       Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ICN9");
/* 54 */       ins222dto.setAaz308(aaz308);
/* 55 */       ins222dto.setAac001(dto.getAac001());
/* 56 */       ins222dto.setAae007(jObj.getString("aae007"));
/* 57 */       ins222dto.setAae008(jObj.getString("aae008"));
/* 58 */       ins222dto.setEnc001(jObj.getString("enc001"));
/* 59 */       ins222dto.setAae009(Long.valueOf(jObj.getString("aae009")));
/* 60 */       elementLst.add(ins222dto);
/*    */     } 
/* 62 */     SuburbiaInsure222BS bs = new SuburbiaInsure222BS();
/* 63 */     bs.setList(elementLst);
/* 64 */     bs.setAac001(dto.getAac001());
/* 65 */     bs.save();
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\suburbiamgmt\suburbiainsure222\SuburbiaInsure222VS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
