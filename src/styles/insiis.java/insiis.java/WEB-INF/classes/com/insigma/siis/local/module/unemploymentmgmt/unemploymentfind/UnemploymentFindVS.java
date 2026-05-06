/*    */ package WEB.com.insigma.siis.local.module.unemploymentmgmt.unemploymentfind;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.unemployment.bs.ArchivesQueryEventBS;
/*    */ import com.insigma.siis.local.business.unemployment.bs.BenefitBatchApplyRegBS;
/*    */ import com.insigma.siis.local.business.unemployment.bs.UnemploymentFindBS;
/*    */ import com.insigma.siis.local.business.unemployment.bs.UnemploymentFindDTO;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ public class UnemploymentFindVS
/*    */   extends VSSupport
/*    */ {
/*    */   public Long retriveAac001(String ejc001) throws AppException {
/* 16 */     return (new ArchivesQueryEventBS()).retriveAac001(ejc001);
/*    */   }
/*    */   
/*    */   public List<UnemploymentFindDTO> Search_person(Long aae002, String eab036, Long aac001, Long eae007, Long eae008) throws AppException {
/* 20 */     UnemploymentFindBS bs = new UnemploymentFindBS();
/* 21 */     return bs.Search_person(aae002, eab036, aac001, eae007, eae008);
/*    */   }
/*    */   
/*    */   public Long CountQuery(Long aae002, String eab036, Long aac001, Long eae007, Long eae008) throws AppException {
/* 25 */     UnemploymentFindBS bs = new UnemploymentFindBS();
/* 26 */     return bs.CountQuery(aae002, eab036, aac001, eae007, eae008);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public String searchStreet(String aae011) throws AppException {
/* 36 */     return (new BenefitBatchApplyRegBS()).searchStreet(aae011);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\modul\\unemploymentmgm\\unemploymentfind\UnemploymentFindVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
