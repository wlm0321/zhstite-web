/*    */ package WEB.com.insigma.siis.local.module.unemploymentmgmt.personquery;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.unemployment.bs.ArchivesQueryEventBS;
/*    */ import com.insigma.siis.local.business.unemployment.bs.PersonQueryBS;
/*    */ import com.insigma.siis.local.business.unemployment.bs.PersonQueryDTO;
/*    */ import java.util.List;
/*    */ 
/*    */ public class PersonQueryVS
/*    */   extends VSSupport
/*    */ {
/*    */   public Long retriveAac001(String ejc001) throws AppException {
/* 14 */     return (new ArchivesQueryEventBS()).retriveAac001(ejc001);
/*    */   }
/*    */   
/*    */   public List<PersonQueryDTO> personQuery(Long aac001, String ajc093, String eab036, String aac004, String aac011, String aac005, String aac033, String aab004, String aac006, String aac006_1, Long num, String ajc090, String ajc090_1, String ejc004) throws AppException {
/* 18 */     PersonQueryBS bs = new PersonQueryBS();
/* 19 */     return bs.personQuery(aac001, ajc093, eab036, aac004, aac011, aac005, aac033, aab004, aac006, aac006_1, num, ajc090, ajc090_1, ejc004);
/*    */   }
/*    */   
/*    */   public Long CountQuery(Long aac001, String ajc093, String eab036, String aac004, String aac011, String aac005, String aac033, String aab004, String aac006, String aac006_1, Long num, String ajc090, String ajc090_1, String ejc004) throws AppException {
/* 23 */     PersonQueryBS bs = new PersonQueryBS();
/* 24 */     return bs.CountQuery(aac001, ajc093, eab036, aac004, aac011, aac005, aac033, aab004, aac006, aac006_1, num, ajc090, ajc090_1, ejc004);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\modul\\unemploymentmgmt\personquery\PersonQueryVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
