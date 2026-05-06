/*    */ package WEB.com.insigma.siis.local.module.unemploymentmgmt.impartquery;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.unemployment.bs.ArchivesQueryEventBS;
/*    */ import com.insigma.siis.local.business.unemployment.bs.ImpartQueryBS;
/*    */ import com.insigma.siis.local.business.unemployment.bs.ImpartQueryDTO;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ImpartQueryVS
/*    */   extends VSSupport
/*    */ {
/*    */   public Long retriveAac001(String ejc001) throws AppException {
/* 16 */     return (new ArchivesQueryEventBS()).retriveAac001(ejc001);
/*    */   }
/*    */   public List<ImpartQueryDTO> personQuery(Long aac001, String eab036, String aac004, Long num, String aac011, String aac005, String aac033, String aac006, String aac006_1, String ejc016, Long aae002, Long aae002_1, String aae116, String ajc090, String ajc090_1) throws AppException {
/* 19 */     ImpartQueryBS bs = new ImpartQueryBS();
/* 20 */     return bs.personQuery(aac001, eab036, aac004, num, aac011, aac005, aac033, aac006, aac006_1, ejc016, aae002, aae002_1, aae116, ajc090, ajc090_1);
/*    */   }
/*    */   
/*    */   public Long CountQuery(Long aac001, String eab036, String aac004, Long num, String aac011, String aac005, String aac033, String aac006, String aac006_1, String ejc016, Long aae002, Long aae002_1, String aae116, String ajc090, String ajc090_1) throws AppException {
/* 24 */     ImpartQueryBS bs = new ImpartQueryBS();
/* 25 */     return bs.CountQuery(aac001, eab036, aac004, num, aac011, aac005, aac033, aac006, aac006_1, ejc016, aae002, aae002_1, aae116, ajc090, ajc090_1);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\modul\\unemploymentmgmt\impartquery\ImpartQueryVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
