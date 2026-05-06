/*    */ package WEB.com.insigma.siis.local.module.unemploymentmgmt.reemployment;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.unemployment.bs.ReEmploymentBS;
/*    */ import com.insigma.siis.local.business.unemployment.bs.ReEmploymentDTO;
/*    */ import com.insigma.siis.local.module.unemploymentmgmt.reemployment.ReEmploymentFormDTO;
/*    */ import com.insigma.siis.local.util.DateUtil;
/*    */ import com.insigma.siis.local.util.SysCal;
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
/*    */ public class ReEmploymentVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<ReEmploymentDTO> retrivePerson(String aae002) throws AppException {
/* 28 */     return (new ReEmploymentBS()).retrivePerson(aae002);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public Long save(ReEmploymentFormDTO dto) throws AppException {
/* 34 */     Long aaz002 = BusinessLogBS.initializeBusLog("J10018", "2");
/*    */     
/* 36 */     SysCal syscal = new SysCal();
/* 37 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "JCA8");
/*    */ 
/*    */     
/* 40 */     JSONArray jList = JSONArray.fromObject(dto.getGridItemData());
/* 41 */     List<ReEmploymentDTO> list_dto = new ArrayList<ReEmploymentDTO>();
/*    */     
/* 43 */     for (int i = 0; i < jList.size(); i++) {
/* 44 */       JSONObject jObj = jList.getJSONObject(i);
/* 45 */       ReEmploymentDTO dto1 = new ReEmploymentDTO();
/* 46 */       dto1.setAaz002(aaz002);
/* 47 */       dto1.setAae002(syscal.getPyym());
/* 48 */       dto1.setAaz308(aaz308);
/* 49 */       dto1.setAac001(Long.valueOf(jObj.getString("aac001")));
/* 50 */       dto1.setAaz159(Long.valueOf(jObj.getString("aaz159")));
/* 51 */       dto1.setAaz001(Long.valueOf(jObj.getString("aaz001")));
/* 52 */       dto1.setEjc001(jObj.getString("ejc001"));
/* 53 */       dto1.setEab036(jObj.getString("eab036"));
/* 54 */       dto1.setAjc097(Long.valueOf(jObj.getString("ajc097")));
/* 55 */       dto1.setAjc059(Long.valueOf(jObj.getString("ajc059")));
/* 56 */       dto1.setAab004(dto.getAab004());
/* 57 */       dto1.setEjc007(DateUtil.stringToDate(dto.getEjc007(), "yyyy-MM-dd"));
/* 58 */       dto1.setAae013(dto.getAae013());
/* 59 */       list_dto.add(dto1);
/*    */     } 
/*    */     
/* 62 */     ReEmploymentBS bs = new ReEmploymentBS();
/*    */     
/* 64 */     bs.setList(list_dto);
/* 65 */     bs.save();
/* 66 */     return aaz002;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\modul\\unemploymentmgmt\reemployment\ReEmploymentVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
