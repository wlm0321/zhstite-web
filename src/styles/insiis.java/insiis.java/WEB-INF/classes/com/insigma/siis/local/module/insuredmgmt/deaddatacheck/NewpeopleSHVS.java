/*    */ package WEB.com.insigma.siis.local.module.insuredmgmt.deaddatacheck;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.FindJBPeopleDTO;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.NewPeopleJBBS;
/*    */ import com.insigma.siis.local.business.oldage.bs.JBnewpeopleBS;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class NewpeopleSHVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<FindJBPeopleDTO> queryJBMaster(FindJBPeopleDTO qemDTO) throws AppException {
/* 21 */     return (new JBnewpeopleBS()).queryJBMaster(qemDTO);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(FindJBPeopleDTO qemDTO) throws AppException {
/* 30 */     NewPeopleJBBS bs = new NewPeopleJBBS();
/* 31 */     if (qemDTO.getflag().equals("1"))
/* 32 */       bs.save(qemDTO); 
/* 33 */     if (qemDTO.getflag().equals("2"))
/* 34 */       bs.update(qemDTO); 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\deaddatacheck\NewpeopleSHVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
