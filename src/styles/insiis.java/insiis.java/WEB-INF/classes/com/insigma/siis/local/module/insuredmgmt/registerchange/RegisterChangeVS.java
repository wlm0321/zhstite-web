/*    */ package WEB.com.insigma.siis.local.module.insuredmgmt.registerchange;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.archivesmgmt.resourcesregister.bs.RegisterBS;
/*    */ import com.insigma.siis.local.module.insuredmgmt.resourcesregister.CheckDTO;
/*    */ import com.insigma.siis.local.module.insuredmgmt.resourcesregister.RegisterDTO;
/*    */ import com.insigma.siis.local.util.KeyAndValueDTO;
/*    */ import com.lbs.leaf.cp.util.SysUtil;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class RegisterChangeVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<KeyAndValueDTO<String, String>> checkUserArea(String area) {
/* 20 */     String aae011 = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 21 */     return (new RegisterBS()).checkUserArea(aae011, area);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public RegisterDTO getChangeMess(String aac002) throws AppException {
/* 32 */     return (new RegisterBS()).getChangeMess(aac002);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public RegisterDTO getUnCheckChange(String aac002) throws AppException {
/* 41 */     return (new RegisterBS()).getUnCheckChangeMess(aac002);
/*    */   }
/*    */   
/*    */   public void save(RegisterDTO dto) throws AppException {
/* 45 */     RegisterBS bs = new RegisterBS();
/* 46 */     bs.changeSave(dto);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void check(CheckDTO dto) {
/* 54 */     (new RegisterBS()).check(dto);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\registerchange\RegisterChangeVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
