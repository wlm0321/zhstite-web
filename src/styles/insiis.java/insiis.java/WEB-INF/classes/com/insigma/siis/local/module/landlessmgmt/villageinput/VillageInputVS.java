/*    */ package WEB.com.insigma.siis.local.module.landlessmgmt.villageinput;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.landlessmgmt.bs.VillageInputBS;
/*    */ import com.insigma.siis.local.business.landlessmgmt.bs.VillageInputDTO;
/*    */ import com.insigma.siis.local.util.KeyAndValueDTO;
/*    */ import java.util.List;
/*    */ 
/*    */ public class VillageInputVS
/*    */   extends VSSupport {
/*    */   public List<KeyAndValueDTO<String, String>> loadTownInfo() throws AppException {
/* 13 */     VillageInputBS bs = new VillageInputBS();
/* 14 */     return bs.loadTownInfo();
/*    */   }
/*    */   
/*    */   public List<VillageInputDTO> loadVillageInfo(String eab009) throws AppException {
/* 18 */     VillageInputBS bs = new VillageInputBS();
/* 19 */     return bs.loadVillageInfo(eab009);
/*    */   }
/*    */   
/*    */   public void save(VillageInputDTO VillDTO) throws AppException {
/* 23 */     VillageInputBS bs = new VillageInputBS();
/* 24 */     bs.save(VillDTO);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\landlessmgmt\villageinput\VillageInputVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
