/*    */ package WEB.com.insigma.siis.local.module.organizationmgmt.treatmentstop;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.archivesmgmt.abnormalunit.TreatmentstopBS;
/*    */ import com.insigma.siis.local.module.organizationmgmt.treatmentstop.TreatmentstopDTO;
/*    */ import java.util.List;
/*    */ 
/*    */ public class TreatmentstopVS extends VSSupport {
/*    */   public List<TreatmentstopDTO> checkUnitInsure(String ab01Data) throws AppException {
/* 11 */     TreatmentstopBS bs = new TreatmentstopBS();
/* 12 */     return bs.checkUnitInsure(ab01Data);
/*    */   }
/*    */   
/*    */   public void save(String aae035, TreatmentstopDTO ab01Data) throws AppException {
/* 16 */     TreatmentstopBS bs = new TreatmentstopBS();
/* 17 */     bs.save(aae035, ab01Data);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\organizationmgmt\treatmentstop\TreatmentstopVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
