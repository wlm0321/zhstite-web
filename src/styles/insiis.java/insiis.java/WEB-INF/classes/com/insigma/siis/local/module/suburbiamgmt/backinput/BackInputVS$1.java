/*    */ package WEB.com.insigma.siis.local.module.suburbiamgmt.backinput;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.siis.local.business.common.bs.Aa1aBS;
/*    */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*    */ import com.insigma.siis.local.business.suburbiamgmt.bs.BackInputBS;
/*    */ import com.insigma.siis.local.business.suburbiamgmt.bs.BackInputSaveDTO;
/*    */ import com.insigma.siis.local.module.suburbiamgmt.backinput.BackInputFormDTO;
/*    */ import com.insigma.siis.local.module.suburbiamgmt.backinput.BackInputVS;
/*    */ import com.insigma.siis.local.util.SysCal;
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
/*    */ final class null
/*    */   implements IEventAudit
/*    */ {
/*    */   public void eventAudit(Long aaz308, String aaz309) throws AppException {
/* 67 */     String jsonStr = Aa1aBS.getForm(aaz002, aaz308).getJson();
/* 68 */     BackInputFormDTO FormDTO = (BackInputFormDTO)JSONObject.toBean(JSONObject.fromObject(jsonStr), BackInputFormDTO.class);
/* 69 */     BackInputSaveDTO savedto = new BackInputSaveDTO();
/*    */     
/* 71 */     SysCal syscal = new SysCal();
/*    */     
/* 73 */     savedto.setAae002(syscal.getPyym());
/* 74 */     savedto.setAaz308(aaz308);
/* 75 */     savedto.setAac001(FormDTO.getAac001());
/* 76 */     savedto.setAae019(FormDTO.getAae019());
/* 77 */     savedto.setAae013(FormDTO.getAae013());
/*    */ 
/*    */     
/* 80 */     BackInputBS bs = new BackInputBS();
/*    */     
/* 82 */     bs.setSavedto(savedto);
/* 83 */     bs.save();
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\suburbiamgmt\backinput\BackInputVS$1.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
