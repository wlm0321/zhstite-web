/*    */ package WEB.com.insigma.siis.local.module.dependantmgmt.dependantremote;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.dependant.bs.DependantRemoteBS;
/*    */ import com.insigma.siis.local.business.dependant.bs.DependantRemoteDTO;
/*    */ import com.insigma.siis.local.module.dependantmgmt.dependantremote.DependantRemoteFormDTO;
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
/*    */ public class DependantRemoteVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<DependantRemoteDTO> findOldageInfo(Long aaz001, Long aae001) throws AppException {
/* 23 */     return (new DependantRemoteBS()).findOldageInfo(aaz001, aae001);
/*    */   }
/*    */ 
/*    */   
/*    */   public void save(DependantRemoteFormDTO formdto) throws AppException {
/* 28 */     DependantRemoteDTO dto1 = new DependantRemoteDTO();
/*    */ 
/*    */     
/* 31 */     Long aaz002 = BusinessLogBS.initializeBusLog("I20008", "2");
/* 32 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "LCA4");
/*    */     
/* 34 */     SysCal syscal = new SysCal();
/* 35 */     JSONArray jList = JSONArray.fromObject(formdto.getListData());
/* 36 */     List<DependantRemoteDTO> list_dto = new ArrayList<DependantRemoteDTO>();
/* 37 */     for (int i = 0; i < jList.size(); i++) {
/* 38 */       JSONObject jObj = jList.getJSONObject(i);
/* 39 */       DependantRemoteDTO saveDTO = new DependantRemoteDTO();
/* 40 */       saveDTO.setAaz002(aaz002);
/* 41 */       saveDTO.setAae002(syscal.getPyym());
/* 42 */       saveDTO.setAaz308(aaz308);
/* 43 */       saveDTO.setAac001(Long.valueOf(jObj.getString("aac001")));
/* 44 */       saveDTO.setAaz159(Long.valueOf(jObj.getString("aaz159")));
/* 45 */       saveDTO.setAaz001(Long.valueOf(jObj.getString("aaz001")));
/* 46 */       saveDTO.setEae003(jObj.getString("eae003"));
/* 47 */       list_dto.add(saveDTO);
/*    */     } 
/* 49 */     dto1.setAaz002(aaz002);
/* 50 */     dto1.setAae002(syscal.getPyym());
/* 51 */     dto1.setAaz308(aaz308);
/* 52 */     dto1.setAaz001(formdto.getAaz001());
/* 53 */     dto1.setEae003("90");
/* 54 */     dto1.setAae135("鏁戝姪鐢熷瓨璁よ瘉");
/* 55 */     dto1.setAae001(Long.valueOf(formdto.getAae001()));
/* 56 */     DependantRemoteBS bs = new DependantRemoteBS();
/* 57 */     bs.setList_dto1(list_dto);
/* 58 */     bs.setSavedto1(dto1);
/* 59 */     bs.save();
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\dependantmgmt\dependantremote\DependantRemoteVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
